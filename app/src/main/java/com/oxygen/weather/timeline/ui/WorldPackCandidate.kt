package com.oxygen.weather.timeline.ui

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationMultiPlane
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationV3
import com.oxygen.weather.timeline.data.scenepack.ScenePackEmitterAnchor
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.data.scenepack.ScenePackSkyProfile
import com.oxygen.weather.timeline.data.scenepack.ScenePackWindDebrisSprite
import com.oxygen.weather.timeline.presentation.ScenePackHourlyFixtureRuntime
import com.oxygen.weather.timeline.presentation.ScenePackHourlyFixtureView
import java.time.Instant
import java.util.Collections
import java.util.zip.CRC32
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

internal data class WorldPackCandidateResource(
    val referenceId: String,
    val path: String,
    val planeRole: ScenePackPlaneRole?,
    val isReceiver: Boolean,
    val encodedBytes: Long,
    val decodedAllocationBytes: Long,
)

internal data class WorldPackCandidateWindDebrisSprite(
    val declaration: ScenePackWindDebrisSprite,
    val bitmap: Bitmap,
)

/** Complete, immutable multi-plane world resources. Borrowed Bitmaps become invalid at [close]. */
internal class WorldPackCandidate internal constructor(
    private val definition: WorldPackDefinitionSnapshot,
    resources: List<WorldPackCandidateResource>,
    private val resourceOwner: WorldPackResourceOwner<Bitmap>,
    val encodedBytesTotal: Long,
    val decodedAllocationBytesTotal: Long,
    val reservedWorstCaseBytes: Long,
    val refinedPeakBytes: Long,
    val accountedPeakBytes: Long,
) : WorldPackCandidateOwner {
    val packId: String get() = definition.registration.packId
    val displayName: String get() = definition.registration.displayName
    val contentVersion: String get() = definition.registration.version.value
    val contentIdentity: String get() = definition.contentIdentity
    val canvasWidth: Int get() = definition.canvas.width
    val canvasHeight: Int get() = definition.canvas.height
    val planeRoles: Set<ScenePackPlaneRole> = Collections.unmodifiableSet(
        LinkedHashSet(definition.planesByRole.keys),
    )
    val planeReferenceIds: Map<ScenePackPlaneRole, String> = Collections.unmodifiableMap(
        LinkedHashMap(definition.planesByRole),
    )
    val receiverReferenceId: String get() = definition.receiverReferenceId
    val receiverBounds get() = definition.receiverBounds
    val skyDisposition: WorldPackSkyDisposition get() = definition.skyDisposition
    val skyProfile: ScenePackSkyProfile? get() = definition.skyProfile
    val emitterAnchors: List<ScenePackEmitterAnchor> get() = definition.emitterAnchors
    val windDebrisSprites: List<ScenePackWindDebrisSprite> get() = definition.windDebrisSprites
    /** App-owned, validated field subset declared by the optional hourly data-fixture capability. */
    val dataFixtureFields get() = definition.dataFixtureFields

    /** Resolve only this pack's validated field subset against the currently selected catalog and time. */
    fun hourlyFixtureView(
        catalog: CanonicalCatalog,
        window: CatalogWindow,
        selectedInstant: Instant,
    ): ScenePackHourlyFixtureView? = ScenePackHourlyFixtureRuntime.resolve(
        declaredFields = dataFixtureFields,
        catalog = catalog,
        window = window,
        selectedInstant = selectedInstant,
    )
    val resources: List<WorldPackCandidateResource> = Collections.unmodifiableList(ArrayList(resources))
    override val isOpen: Boolean get() = resourceOwner.isOpen

    fun plane(role: ScenePackPlaneRole): Bitmap {
        val referenceId = definition.planesByRole[role]
            ?: throw NoSuchElementException("No registered world plane: $role")
        return resourceOwner.get(referenceId)
    }

    val receiverMask: Bitmap get() = resourceOwner.get(definition.receiverReferenceId)

    fun windDebrisSprite(id: String): WorldPackCandidateWindDebrisSprite {
        val declaration = definition.windDebrisSprites.firstOrNull { it.id == id }
            ?: throw NoSuchElementException("No registered wind-debris sprite: $id")
        return WorldPackCandidateWindDebrisSprite(
            declaration = declaration,
            bitmap = resourceOwner.get(declaration.assetRef),
        )
    }

    override fun close() = resourceOwner.close()
}

internal enum class WorldPackLoadFailureReason {
    INELIGIBLE_CATALOG_ENTRY,
    ADMISSION_REJECTED,
    RESOLUTION_FAILED,
    REGISTRATION_MISMATCH,
    UNSUPPORTED_DEFINITION,
    RESOURCE_SIZE_MISMATCH,
    RESOURCE_SET_MISMATCH,
    PNG_HEADER_REJECTED,
    RESOURCE_BUDGET_EXCEEDED,
    BITMAP_DECODE_FAILED,
    BITMAP_PROPERTIES_REJECTED,
    RESOURCE_ALLOCATION_EXCEEDED,
}

internal sealed class WorldPackLoadResult : AutoCloseable {
    class Success(val candidate: WorldPackCandidate) : WorldPackLoadResult() {
        override fun close() = candidate.close()
    }

    class Failure(val reason: WorldPackLoadFailureReason) : WorldPackLoadResult() {
        override fun close() = Unit
    }
}

/** Debug proof hook; it receives no path or caller-controlled input. */
internal data class WorldPackDecodeProgress(
    val index: Int,
    val planeRole: ScenePackPlaneRole?,
    val isReceiver: Boolean,
    val width: Int,
    val height: Int,
    val config: String?,
    val hasAlpha: Boolean,
    val allocationBytes: Long,
    val bitmap: Bitmap,
)

internal object WorldPackCandidateLoader {
    private val admission = WorldPackAdmissionController()

    fun admissionSnapshot(): WorldPackAdmissionSnapshot = admission.snapshot()

    suspend fun load(
        entry: InstalledThemeCatalogEntry,
        resolve: (InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationV3?,
        onResourceDecoded: ((WorldPackDecodeProgress) -> Unit)? = null,
    ): WorldPackLoadResult = loadMultiPlane(
        entry = entry,
        resolve = { selected ->
            resolve(selected)?.let { generation ->
                ScenePackCurrentGenerationMultiPlane(
                    registration = generation.registration,
                    manifest = generation.manifest,
                    manifestBytes = generation.manifestBytes,
                    contentIdentity = generation.contentIdentity,
                    resourcesByPath = generation.resourcesByPath,
                )
            }
        },
        onResourceDecoded = onResourceDecoded,
    )

    suspend fun loadMultiPlane(
        entry: InstalledThemeCatalogEntry,
        resolve: (InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationMultiPlane?,
        onResourceDecoded: ((WorldPackDecodeProgress) -> Unit)? = null,
    ): WorldPackLoadResult {
        if (!WorldPackDefinitionAdmission.eligibleCatalogEntry(entry)) {
            return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.INELIGIBLE_CATALOG_ENTRY)
        }
        // Reserve on the caller before dispatch so concurrent requests cannot queue behind a decode.
        val reservation = admission.reserve()
            ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.ADMISSION_REJECTED)
        return try {
            dispatchOwnedResult(Dispatchers.IO) {
                loadOnWorker(entry, resolve, onResourceDecoded, reservation)
            }
        } catch (cancelled: CancellationException) {
            reservation.close()
            throw cancelled
        } catch (failure: Throwable) {
            reservation.close()
            throw failure
        }
    }

    private suspend fun loadOnWorker(
        entry: InstalledThemeCatalogEntry,
        resolve: (InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationMultiPlane?,
        onResourceDecoded: ((WorldPackDecodeProgress) -> Unit)?,
        reservation: WorldPackAdmissionReservation,
    ): WorldPackLoadResult {
        val acquisition = WorldPackResourceAcquisition<Bitmap> { bitmap -> bitmap.recycle() }
        var owner: WorldPackResourceOwner<Bitmap>? = null
        var transferred = false
        try {
            currentCoroutineContext().ensureActive()
            val generation = try {
                resolve(entry)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                null
            } ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOLUTION_FAILED)

            val definition = WorldPackDefinitionAdmission.snapshot(
                entry = entry,
                registration = generation.registration,
                manifest = generation.manifest,
                contentIdentity = generation.contentIdentity,
            ) ?: return WorldPackLoadResult.Failure(
                if (generation.registration.packId != entry.id.value ||
                    generation.registration.displayName != entry.displayName ||
                    generation.registration.version != entry.version
                ) WorldPackLoadFailureReason.REGISTRATION_MISMATCH
                else WorldPackLoadFailureReason.UNSUPPORTED_DEFINITION,
            )

            // This metadata is immutable and exact. The byte-array getter below is the sole defensive copy.
            val encodedByteCounts = generation.resourceByteCountsByPath
            val expectedPaths = definition.resources.mapTo(LinkedHashSet()) { it.reference.path }
            if (encodedByteCounts.keys != expectedPaths) {
                return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_SET_MISMATCH)
            }
            var encodedBytesTotal = 0L
            for (resource in definition.resources) {
                val size = encodedByteCounts[resource.reference.path]
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_SET_MISMATCH)
                if (size <= 0L || size > WorldPackMemoryPolicy.MAX_ENCODED_RESOURCE_BYTES) {
                    return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
                }
                encodedBytesTotal = WorldPackMemoryPolicy.checkedAdd(encodedBytesTotal, size)
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            }
            if (encodedBytesTotal > WorldPackMemoryPolicy.MAX_ENCODED_TOTAL_BYTES) {
                return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            }
            val preCopyPeak = WorldPackMemoryPolicy.preCopyPeak(
                oldRetainedDecodedBytes = reservation.oldRetainedDecodedBytes,
                encodedBytesTotal = encodedBytesTotal,
            ) ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            if (!reservation.refine(preCopyPeak)) {
                return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            }

            val encodedResources = generation.resourcesByPath
            if (encodedResources.keys != expectedPaths || encodedResources.any { (path, bytes) ->
                    encodedByteCounts[path] != bytes.size.toLong()
                }
            ) return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_SIZE_MISMATCH)

            val dimensionsByPath = LinkedHashMap<String, Pair<Int, Int>>(WorldPackMemoryPolicy.MAX_RESOURCE_COUNT)
            for (resource in definition.resources) {
                val bytes = encodedResources[resource.reference.path]
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_SET_MISMATCH)
                val dimensions = readPngDimensions(bytes)
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.PNG_HEADER_REJECTED)
                if ((resource.expectedWidth > 0 && dimensions.first != resource.expectedWidth) ||
                    (resource.expectedHeight > 0 && dimensions.second != resource.expectedHeight)
                ) {
                    return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.PNG_HEADER_REJECTED)
                }
                dimensionsByPath[resource.reference.path] = dimensions
            }

            val estimate = WorldPackMemoryPolicy.estimate(
                oldRetainedDecodedBytes = reservation.oldRetainedDecodedBytes,
                encodedSizesByPath = encodedByteCounts,
                dimensionsByPath = dimensionsByPath,
            ) ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            if (!reservation.refine(estimate.accountedPeakBytes)) {
                return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_BUDGET_EXCEEDED)
            }

            val decodeOrder = ArrayList<WorldPackResourceDeclaration>(WorldPackMemoryPolicy.MAX_RESOURCE_COUNT)
            for (role in ScenePackPlaneRole.entries) {
                val referenceId = definition.planesByRole[role]
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.UNSUPPORTED_DEFINITION)
                decodeOrder += definition.resourcesByReferenceId.getValue(referenceId)
            }
            decodeOrder += definition.resourcesByReferenceId.getValue(definition.receiverReferenceId)
            definition.windDebrisSprites.forEach { sprite ->
                decodeOrder += definition.resourcesByReferenceId.getValue(sprite.assetRef)
            }
            val actualAllocations = LinkedHashMap<String, Long>(WorldPackMemoryPolicy.MAX_RESOURCE_COUNT)
            var actualDecodedTotal = 0L
            val decodedResources = ArrayList<WorldPackCandidateResource>(WorldPackMemoryPolicy.MAX_RESOURCE_COUNT)
            for ((index, declaration) in decodeOrder.withIndex()) {
                currentCoroutineContext().ensureActive()
                val encoded = encodedResources[declaration.reference.path]
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_SET_MISMATCH)
                val bitmap = try {
                    BitmapFactory.decodeByteArray(encoded, 0, encoded.size, decodeOptions())
                } catch (_: RuntimeException) {
                    null
                } ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.BITMAP_DECODE_FAILED)

                acquisition.register(declaration.reference.refId, bitmap)
                val allocationBytes = try {
                    bitmap.allocationByteCount.toLong()
                } catch (_: RuntimeException) {
                    -1L
                }
                onResourceDecoded?.invoke(
                    WorldPackDecodeProgress(
                        index = index + 1,
                        planeRole = declaration.planeRole,
                        isReceiver = declaration.isReceiver,
                        width = bitmap.width,
                        height = bitmap.height,
                        config = bitmap.config?.name,
                        hasAlpha = bitmap.hasAlpha(),
                        allocationBytes = allocationBytes,
                        bitmap = bitmap,
                    ),
                )
                currentCoroutineContext().ensureActive()

                val properties = WorldPackDecodedProperties(
                    width = bitmap.width,
                    height = bitmap.height,
                    isArgb8888 = bitmap.config == Bitmap.Config.ARGB_8888,
                    hasAlpha = bitmap.hasAlpha(),
                    isMutable = bitmap.isMutable,
                    isPremultiplied = bitmap.isPremultiplied,
                    allocationBytes = allocationBytes,
                )
                if (!WorldPackDecodedAdmission.accepted(
                        properties,
                        declaration.expectedWidth,
                        declaration.expectedHeight,
                        declaration.isReceiver,
                        requiresAlpha = declaration.isReceiver || declaration.windDebrisSprite != null,
                    )
                ) return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.BITMAP_PROPERTIES_REJECTED)

                actualAllocations[declaration.reference.path] = allocationBytes
                actualDecodedTotal = WorldPackMemoryPolicy.checkedAdd(actualDecodedTotal, allocationBytes)
                    ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
                if (actualDecodedTotal > WorldPackMemoryPolicy.MAX_DECODED_CANDIDATE_BYTES) {
                    return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
                }
                val actualPeak = WorldPackMemoryPolicy.actualPeak(
                    reservation.oldRetainedDecodedBytes,
                    encodedBytesTotal,
                    actualAllocations,
                ) ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
                if (!reservation.recordActualPeak(actualPeak)) {
                    return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
                }
                decodedResources += WorldPackCandidateResource(
                    referenceId = declaration.reference.refId,
                    path = declaration.reference.path,
                    planeRole = declaration.planeRole,
                    isReceiver = declaration.isReceiver,
                    encodedBytes = encodedByteCounts.getValue(declaration.reference.path),
                    decodedAllocationBytes = allocationBytes,
                )
            }

            currentCoroutineContext().ensureActive()
            val finalActualPeak = WorldPackMemoryPolicy.actualPeak(
                reservation.oldRetainedDecodedBytes,
                encodedBytesTotal,
                actualAllocations,
            ) ?: return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
            if (!reservation.complete(actualDecodedTotal, finalActualPeak)) {
                return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.RESOURCE_ALLOCATION_EXCEEDED)
            }
            val acquiredOwner = acquisition.transfer { reservation.close() }
            owner = acquiredOwner
            val candidate = WorldPackCandidate(
                definition = definition,
                resources = decodedResources,
                resourceOwner = acquiredOwner,
                encodedBytesTotal = estimate.encodedBytesTotal,
                decodedAllocationBytesTotal = actualDecodedTotal,
                reservedWorstCaseBytes = reservation.reservedWorstCaseBytes,
                refinedPeakBytes = estimate.accountedPeakBytes,
                accountedPeakBytes = reservation.actualPeakBytes,
            )
            owner = null
            transferred = true
            return WorldPackLoadResult.Success(candidate)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            return WorldPackLoadResult.Failure(WorldPackLoadFailureReason.BITMAP_DECODE_FAILED)
        } finally {
            if (!transferred) {
                try {
                    owner?.close()
                } finally {
                    try {
                        acquisition.close()
                    } finally {
                        reservation.close()
                    }
                }
            }
        }
    }

    private fun decodeOptions() = BitmapFactory.Options().apply {
        inPreferredConfig = Bitmap.Config.ARGB_8888
        inScaled = false
        inMutable = false
        inPremultiplied = true
    }

    private fun readPngDimensions(bytes: ByteArray): Pair<Int, Int>? {
        val signature = byteArrayOf(0x89.toByte(), 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a)
        if (bytes.size < 33 || !bytes.copyOfRange(0, signature.size).contentEquals(signature) ||
            pngUInt32(bytes, 8) != 13L || bytes[12] != 0x49.toByte() || bytes[13] != 0x48.toByte() ||
            bytes[14] != 0x44.toByte() || bytes[15] != 0x52.toByte()
        ) return null
        val expectedCrc = pngUInt32(bytes, 29)
        val actualCrc = CRC32().apply { update(bytes, 12, 17) }.value
        if (expectedCrc != actualCrc) return null
        val width = pngUInt32(bytes, 16)
        val height = pngUInt32(bytes, 20)
        if (width !in 1..Int.MAX_VALUE.toLong() || height !in 1..Int.MAX_VALUE.toLong()) return null
        return width.toInt() to height.toInt()
    }

    private fun pngUInt32(bytes: ByteArray, offset: Int): Long =
        ((bytes[offset].toLong() and 0xffL) shl 24) or
            ((bytes[offset + 1].toLong() and 0xffL) shl 16) or
            ((bytes[offset + 2].toLong() and 0xffL) shl 8) or
            (bytes[offset + 3].toLong() and 0xffL)
}
