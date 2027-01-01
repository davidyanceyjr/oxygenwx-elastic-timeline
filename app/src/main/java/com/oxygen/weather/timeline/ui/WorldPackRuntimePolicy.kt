package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeAvailability
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeCompatibility
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeRegistration
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeOrigin
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeValidity
import com.oxygen.weather.timeline.data.scenepack.ScenePackAssetReference
import com.oxygen.weather.timeline.data.scenepack.ScenePackDataFixtureField
import com.oxygen.weather.timeline.data.scenepack.ScenePackBounds
import com.oxygen.weather.timeline.data.scenepack.ScenePackCanvas
import com.oxygen.weather.timeline.data.scenepack.ScenePackEmitterAnchor
import com.oxygen.weather.timeline.data.scenepack.ScenePackMultiPlaneManifest
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.data.scenepack.ScenePackSkyProfile
import com.oxygen.weather.timeline.data.scenepack.ScenePackWindDebrisSprite
import java.util.Collections
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal const val WORLD_PLANES_CAPABILITY = "world.planes.image-png"
internal const val WORLD_RECEIVER_CAPABILITY = "world.receiver.mask-png"
internal const val WORLD_SKY_CAPABILITY = "world.sky.fixed-tint"
internal const val WORLD_FIXTURE_EMITTER_ANCHOR_CAPABILITY = "world.fixture.emitter-anchor"
internal const val WORLD_WIND_DEBRIS_SPRITES_CAPABILITY = "world.wind-debris.sprites-png"
internal const val WORLD_DATA_FIXTURES_HOURLY_CAPABILITY = "world.data-fixtures.hourly"

internal enum class WorldPackSkyDisposition { PRESENT, ABSENT }

internal data class WorldPackResourceDeclaration(
    val reference: ScenePackAssetReference,
    val planeRole: ScenePackPlaneRole?,
    val isReceiver: Boolean,
    val expectedWidth: Int = 0,
    val expectedHeight: Int = 0,
    val windDebrisSprite: ScenePackWindDebrisSprite? = null,
)

/** Immutable, minimal definition retained by a complete candidate. */
internal class WorldPackDefinitionSnapshot internal constructor(
    val registration: AppOwnedThemeRegistration,
    val contentIdentity: String,
    val canvas: ScenePackCanvas,
    resources: List<WorldPackResourceDeclaration>,
    planesByRole: Map<ScenePackPlaneRole, String>,
    val receiverReferenceId: String,
    val receiverBounds: ScenePackBounds,
    val skyDisposition: WorldPackSkyDisposition,
    val skyProfile: ScenePackSkyProfile?,
    emitterAnchors: List<ScenePackEmitterAnchor> = emptyList(),
    windDebrisSprites: List<ScenePackWindDebrisSprite> = emptyList(),
    dataFixtureFields: List<ScenePackDataFixtureField> = emptyList(),
) {
    val resources: List<WorldPackResourceDeclaration> = immutableList(resources)
    val planesByRole: Map<ScenePackPlaneRole, String> = immutableMap(planesByRole)
    val resourcesByReferenceId: Map<String, WorldPackResourceDeclaration> =
        immutableMap(this.resources.associateBy { it.reference.refId })
    val emitterAnchors: List<ScenePackEmitterAnchor> = immutableList(
        emitterAnchors.map { it.copy(anchor = it.anchor.copy()) },
    )
    val windDebrisSprites: List<ScenePackWindDebrisSprite> = immutableList(windDebrisSprites.map { it.copy() })
    val dataFixtureFields: List<ScenePackDataFixtureField> = immutableList(dataFixtureFields.toList())
}

internal object WorldPackDefinitionAdmission {
    private const val DEFINITION_REF = "registered-multi-plane"
    private const val IDENTITY_PATTERN = "sha256:[0-9a-f]{64}"
    private val requiredCapabilities = setOf(WORLD_PLANES_CAPABILITY, WORLD_RECEIVER_CAPABILITY)

    fun eligibleCatalogEntry(entry: InstalledThemeCatalogEntry): Boolean =
        entry.origin == InstalledThemeOrigin.APP_OWNED &&
            entry.validity == InstalledThemeValidity.COMPATIBLE &&
            entry.version != null && entry.id.value.isNotBlank() && entry.displayName.isNotBlank()

    fun snapshot(
        entry: InstalledThemeCatalogEntry,
        registration: AppOwnedThemeRegistration,
        manifest: ScenePackMultiPlaneManifest,
        contentIdentity: String,
    ): WorldPackDefinitionSnapshot? {
        if (!eligibleCatalogEntry(entry) ||
            registration.packId != entry.id.value ||
            registration.displayName != entry.displayName ||
            registration.version != entry.version ||
            registration.compatibility != AppOwnedThemeCompatibility.COMPATIBLE ||
            registration.availability != AppOwnedThemeAvailability.ENABLED ||
            manifest.packId != registration.packId ||
            !supportsManifestTuple(manifest) ||
            manifest.engineCompatibility != 1 ||
            manifest.worldDefinitionRef != DEFINITION_REF ||
            !IDENTITY_PATTERN.toRegex().matches(contentIdentity)
        ) return null

        if (manifest.requiredCapabilities.size != requiredCapabilities.size ||
            manifest.requiredCapabilities.toSet() != requiredCapabilities ||
            manifest.optionalCapabilities.size > when (manifest.manifestVersion) { 4 -> 2; 5 -> 3; 6 -> 4; else -> 1 } ||
            manifest.optionalCapabilities.distinct().size != manifest.optionalCapabilities.size ||
            manifest.optionalCapabilities.any {
                it != WORLD_SKY_CAPABILITY &&
                    !(manifest.manifestVersion in 4..6 && it == WORLD_FIXTURE_EMITTER_ANCHOR_CAPABILITY) &&
                    !(manifest.manifestVersion in 5..6 && it == WORLD_WIND_DEBRIS_SPRITES_CAPABILITY) &&
                    !(manifest.manifestVersion == 6 && it == WORLD_DATA_FIXTURES_HOURLY_CAPABILITY)
            }
        ) return null
        val hasDataFixtures = WORLD_DATA_FIXTURES_HOURLY_CAPABILITY in manifest.optionalCapabilities
        if (hasDataFixtures != manifest.dataFixtureFields.isNotEmpty() ||
            manifest.dataFixtureFields.size > ScenePackDataFixtureField.entries.size ||
            manifest.dataFixtureFields.distinct().size != manifest.dataFixtureFields.size ||
            manifest.dataFixtureFields.any { it !in ScenePackDataFixtureField.entries }
        ) return null
        val hasSky = WORLD_SKY_CAPABILITY in manifest.optionalCapabilities
        if (hasSky != (manifest.skyProfile != null)) return null
        val hasEmitterAnchors = WORLD_FIXTURE_EMITTER_ANCHOR_CAPABILITY in manifest.optionalCapabilities
        if (hasEmitterAnchors != (manifest.emitterAnchors.size == 1) ||
            (manifest.manifestVersion == 3 && manifest.emitterAnchors.isNotEmpty()) ||
            manifest.emitterAnchors.any { anchor ->
                anchor.id.isBlank() || anchor.anchor.x !in 0 until manifest.canvas.width ||
                    anchor.anchor.y !in 0 until manifest.canvas.height
            }
        ) return null
        val hasWindDebris = WORLD_WIND_DEBRIS_SPRITES_CAPABILITY in manifest.optionalCapabilities
        if ((hasWindDebris && manifest.windDebrisSprites.size != 3) ||
            (!hasWindDebris && manifest.windDebrisSprites.isNotEmpty()) ||
            (manifest.manifestVersion !in 5..6 && manifest.windDebrisSprites.isNotEmpty())
        ) return null

        val canvas = manifest.canvas
        val expectedResourceCount = if (hasWindDebris) 7 else 4
        if (!validGrid(canvas.width, canvas.height) ||
            manifest.assetReferences.size != expectedResourceCount ||
            manifest.planes.size != 3
        ) return null

        val refsById = LinkedHashMap<String, ScenePackAssetReference>(manifest.assetReferences.size)
        val paths = HashSet<String>(manifest.assetReferences.size)
        for (reference in manifest.assetReferences) {
            if (reference.refId.isBlank() || reference.path.isBlank() ||
                reference.mediaType != "image/png" || !paths.add(reference.path) ||
                refsById.put(reference.refId, reference) != null
            ) return null
        }

        val planesByRole = LinkedHashMap<ScenePackPlaneRole, String>(manifest.planes.size)
        val usedReferenceIds = HashSet<String>(manifest.assetReferences.size)
        for (plane in manifest.planes) {
            if (refsById[plane.assetRef] == null ||
                planesByRole.put(plane.role, plane.assetRef) != null ||
                !usedReferenceIds.add(plane.assetRef)
            ) return null
        }
        if (planesByRole.keys != ScenePackPlaneRole.entries.toSet()) return null

        val receiver = manifest.receiver
        if (receiver.planeRole != ScenePackPlaneRole.Foreground ||
            refsById[receiver.assetRef] == null ||
            !usedReferenceIds.add(receiver.assetRef)
        ) return null
        val bounds = receiver.bounds
        if (bounds.left < 0 || bounds.top < 0 || bounds.left >= bounds.right ||
            bounds.top >= bounds.bottom || bounds.right > canvas.width || bounds.bottom > canvas.height
        ) return null

        val spritesByReference = LinkedHashMap<String, ScenePackWindDebrisSprite>()
        if (hasWindDebris) {
            val expectedSprites = listOf(
                "park-wind-leaf-single" to "wind-debris-leaf-single",
                "park-wind-leaf-cluster" to "wind-debris-leaf-cluster",
                "park-wind-dust-wisp" to "wind-debris-dust-wisp",
            )
            if (manifest.windDebrisSprites.map { it.id } != expectedSprites.map { it.first } ||
                manifest.windDebrisSprites.map { it.assetRef } != expectedSprites.map { it.second } ||
                manifest.windDebrisSprites.size != expectedSprites.size
            ) return null
            for ((index, sprite) in manifest.windDebrisSprites.withIndex()) {
                val expected = expectedSprites[index]
                if (refsById[sprite.assetRef] == null || !usedReferenceIds.add(sprite.assetRef) ||
                    spritesByReference.containsKey(sprite.assetRef)
                ) return null
                spritesByReference[sprite.assetRef] = sprite
            }
        }
        if (usedReferenceIds != refsById.keys) return null

        val resources = manifest.assetReferences.map { reference ->
            val sprite = spritesByReference[reference.refId]
            WorldPackResourceDeclaration(
                reference = reference.copy(),
                planeRole = planesByRole.entries.firstOrNull { it.value == reference.refId }?.key,
                isReceiver = reference.refId == receiver.assetRef,
                expectedWidth = if (sprite == null) canvas.width else 0,
                expectedHeight = if (sprite == null) canvas.height else 0,
                windDebrisSprite = sprite?.copy(),
            )
        }
        return WorldPackDefinitionSnapshot(
            registration = registration.copy(),
            contentIdentity = contentIdentity,
            canvas = canvas.copy(),
            resources = resources,
            planesByRole = planesByRole,
            receiverReferenceId = receiver.assetRef,
            receiverBounds = bounds.copy(),
            skyDisposition = if (hasSky) WorldPackSkyDisposition.PRESENT else WorldPackSkyDisposition.ABSENT,
            skyProfile = manifest.skyProfile?.copy(),
            emitterAnchors = manifest.emitterAnchors,
            windDebrisSprites = manifest.windDebrisSprites,
            dataFixtureFields = manifest.dataFixtureFields,
        )
    }

    private fun supportsManifestTuple(manifest: ScenePackMultiPlaneManifest): Boolean = when {
        manifest.manifestVersion == 3 -> manifest.rendererPolicyVersion == 2
        manifest.manifestVersion == 4 -> manifest.rendererPolicyVersion == 3
        manifest.manifestVersion == 5 -> manifest.rendererPolicyVersion == 4
        manifest.manifestVersion == 6 -> manifest.rendererPolicyVersion == 5
        else -> false
    }

    private fun validGrid(width: Int, height: Int): Boolean {
        if (width <= 0 || height <= 0 || width > WorldPackMemoryPolicy.MAX_AXIS ||
            height > WorldPackMemoryPolicy.MAX_AXIS
        ) return false
        val pixels = WorldPackMemoryPolicy.checkedMultiply(width.toLong(), height.toLong()) ?: return false
        return pixels <= WorldPackMemoryPolicy.MAX_PIXELS
    }
}

internal data class WorldPackMemoryEstimate(
    val encodedBytesByPath: Map<String, Long>,
    val estimatedDecodedBytesByPath: Map<String, Long>,
    val encodedBytesTotal: Long,
    val estimatedDecodedBytesTotal: Long,
    val decodeScratchReserveBytes: Long,
    val accountedPeakBytes: Long,
)

internal object WorldPackMemoryPolicy {
    const val RESOURCE_COUNT = 4
    const val MAX_RESOURCE_COUNT = 7
    const val MAX_AXIS = 2048
    const val MAX_PIXELS = 2_097_152L
    const val BYTES_PER_PIXEL = 4L
    const val MAX_ENCODED_RESOURCE_BYTES = 2_097_152L
    const val MAX_ENCODED_TOTAL_BYTES = 8_388_608L
    const val MAX_DECODED_RESOURCE_BYTES = 8_388_608L
    const val MAX_DECODED_CANDIDATE_BYTES = 33_554_432L
    const val MAX_ADMISSION_BYTES = 100_663_296L
    const val METADATA_RESERVE_BYTES = 1_048_576L
    const val MAX_CANDIDATE_SLOTS = 2

    fun checkedAdd(left: Long, right: Long): Long? =
        if (left < 0L || right < 0L) null else try {
            Math.addExact(left, right)
        } catch (_: ArithmeticException) {
            null
        }

    fun checkedMultiply(left: Long, right: Long): Long? =
        if (left < 0L || right < 0L) null else try {
            Math.multiplyExact(left, right)
        } catch (_: ArithmeticException) {
            null
        }

    fun decodedEstimate(width: Int, height: Int): Long? {
        if (width <= 0 || height <= 0 || width > MAX_AXIS || height > MAX_AXIS) return null
        val pixels = checkedMultiply(width.toLong(), height.toLong()) ?: return null
        if (pixels > MAX_PIXELS) return null
        val bytes = checkedMultiply(pixels, BYTES_PER_PIXEL) ?: return null
        return bytes.takeIf { it <= MAX_DECODED_RESOURCE_BYTES }
    }

    fun preCopyPeak(oldRetainedDecodedBytes: Long, encodedBytesTotal: Long): Long? {
        if (oldRetainedDecodedBytes < 0L || encodedBytesTotal < 0L ||
            encodedBytesTotal > MAX_ENCODED_TOTAL_BYTES
        ) return null
        val encodedCopies = checkedMultiply(encodedBytesTotal, 2L) ?: return null
        return checkedSum(
            oldRetainedDecodedBytes,
            MAX_DECODED_CANDIDATE_BYTES,
            encodedCopies,
            MAX_DECODED_RESOURCE_BYTES,
            METADATA_RESERVE_BYTES,
        )?.takeIf { it <= MAX_ADMISSION_BYTES }
    }

    fun estimate(
        oldRetainedDecodedBytes: Long,
        encodedSizesByPath: Map<String, Long>,
        dimensionsByPath: Map<String, Pair<Int, Int>>,
    ): WorldPackMemoryEstimate? {
        if (oldRetainedDecodedBytes < 0L || encodedSizesByPath.size !in setOf(RESOURCE_COUNT, MAX_RESOURCE_COUNT) ||
            dimensionsByPath.size != encodedSizesByPath.size || encodedSizesByPath.keys != dimensionsByPath.keys
        ) return null

        val copiedEncodedSizes = LinkedHashMap<String, Long>(RESOURCE_COUNT)
        var encodedTotal = 0L
        for ((path, bytes) in encodedSizesByPath) {
            if (path.isBlank() || bytes <= 0L || bytes > MAX_ENCODED_RESOURCE_BYTES) return null
            encodedTotal = checkedAdd(encodedTotal, bytes) ?: return null
            if (encodedTotal > MAX_ENCODED_TOTAL_BYTES) return null
            copiedEncodedSizes[path] = bytes
        }

        val decodedByPath = LinkedHashMap<String, Long>(RESOURCE_COUNT)
        var decodedTotal = 0L
        var largest = 0L
        for ((path, grid) in dimensionsByPath) {
            val bytes = decodedEstimate(grid.first, grid.second) ?: return null
            decodedTotal = checkedAdd(decodedTotal, bytes) ?: return null
            if (decodedTotal > MAX_DECODED_CANDIDATE_BYTES) return null
            largest = maxOf(largest, bytes)
            decodedByPath[path] = bytes
        }

        val encodedCopies = checkedMultiply(encodedTotal, 2L) ?: return null
        val peak = checkedSum(
            oldRetainedDecodedBytes,
            decodedTotal,
            encodedCopies,
            largest,
            METADATA_RESERVE_BYTES,
        )?.takeIf { it <= MAX_ADMISSION_BYTES } ?: return null
        return WorldPackMemoryEstimate(
            encodedBytesByPath = immutableMap(copiedEncodedSizes),
            estimatedDecodedBytesByPath = immutableMap(decodedByPath),
            encodedBytesTotal = encodedTotal,
            estimatedDecodedBytesTotal = decodedTotal,
            decodeScratchReserveBytes = largest,
            accountedPeakBytes = peak,
        )
    }

    fun actualPeak(
        oldRetainedDecodedBytes: Long,
        encodedBytesTotal: Long,
        actualDecodedBytesByPath: Map<String, Long>,
    ): Long? {
        if (oldRetainedDecodedBytes < 0L || encodedBytesTotal < 0L ||
            encodedBytesTotal > MAX_ENCODED_TOTAL_BYTES ||
            actualDecodedBytesByPath.size !in 1..MAX_RESOURCE_COUNT
        ) return null
        var total = 0L
        var largest = 0L
        for ((path, bytes) in actualDecodedBytesByPath) {
            if (path.isBlank() || bytes <= 0L || bytes > MAX_DECODED_RESOURCE_BYTES) return null
            total = checkedAdd(total, bytes) ?: return null
            if (total > MAX_DECODED_CANDIDATE_BYTES) return null
            largest = maxOf(largest, bytes)
        }
        val encodedCopies = checkedMultiply(encodedBytesTotal, 2L) ?: return null
        return checkedSum(oldRetainedDecodedBytes, total, encodedCopies, largest, METADATA_RESERVE_BYTES)
            ?.takeIf { it <= MAX_ADMISSION_BYTES }
    }

    fun maximumLedger(): Long? = preCopyPeak(0L, MAX_ENCODED_TOTAL_BYTES)

    private fun checkedSum(vararg values: Long): Long? {
        var result = 0L
        for (value in values) result = checkedAdd(result, value) ?: return null
        return result
    }
}

internal data class WorldPackDecodedProperties(
    val width: Int,
    val height: Int,
    val isArgb8888: Boolean,
    val hasAlpha: Boolean,
    val isMutable: Boolean,
    val isPremultiplied: Boolean,
    val allocationBytes: Long,
)

internal object WorldPackDecodedAdmission {
    fun accepted(
        properties: WorldPackDecodedProperties,
        width: Int,
        height: Int,
        isReceiver: Boolean,
        requiresAlpha: Boolean = isReceiver,
    ): Boolean {
        val expectedBytes = WorldPackMemoryPolicy.decodedEstimate(properties.width, properties.height) ?: return false
        return (width <= 0 || properties.width == width) && (height <= 0 || properties.height == height) &&
            properties.isArgb8888 &&
            !properties.isMutable && (!properties.hasAlpha || properties.isPremultiplied) &&
            (!requiresAlpha || properties.hasAlpha) && properties.allocationBytes >= expectedBytes &&
            properties.allocationBytes <= WorldPackMemoryPolicy.MAX_DECODED_RESOURCE_BYTES
    }
}

internal data class WorldPackAdmissionSnapshot(
    val liveCandidateSlots: Int,
    val retainedDecodedBytes: Long,
    val decodeInFlight: Boolean,
)

internal class WorldPackAdmissionController {
    private data class Slot(
        var inFlight: Boolean = true,
        var retainedDecodedBytes: Long = 0L,
        var refinedPeakBytes: Long? = null,
        var actualPeakBytes: Long = 0L,
    )

    private val lock = Any()
    private val slots = LinkedHashMap<Long, Slot>()
    private var nextId = 1L

    fun reserve(): WorldPackAdmissionReservation? = synchronized(lock) {
        if (slots.size >= WorldPackMemoryPolicy.MAX_CANDIDATE_SLOTS || slots.values.any { it.inFlight }) {
            return@synchronized null
        }
        var oldBytes = 0L
        for (slot in slots.values) oldBytes = WorldPackMemoryPolicy.checkedAdd(oldBytes, slot.retainedDecodedBytes)
            ?: return@synchronized null
        val worstCase = WorldPackMemoryPolicy.preCopyPeak(
            oldRetainedDecodedBytes = oldBytes,
            encodedBytesTotal = WorldPackMemoryPolicy.MAX_ENCODED_TOTAL_BYTES,
        ) ?: return@synchronized null
        val id = nextId++
        slots[id] = Slot()
        WorldPackAdmissionReservation(this, id, oldBytes, worstCase)
    }

    fun snapshot(): WorldPackAdmissionSnapshot = synchronized(lock) {
        var retained = 0L
        for (slot in slots.values) {
            if (!slot.inFlight) retained = WorldPackMemoryPolicy.checkedAdd(retained, slot.retainedDecodedBytes)
                ?: Long.MAX_VALUE
        }
        WorldPackAdmissionSnapshot(
            liveCandidateSlots = slots.size,
            retainedDecodedBytes = retained,
            decodeInFlight = slots.values.any { it.inFlight },
        )
    }

    internal fun refinedPeak(id: Long): Long? = synchronized(lock) { slots[id]?.refinedPeakBytes }
    internal fun actualPeak(id: Long): Long = synchronized(lock) { slots[id]?.actualPeakBytes ?: 0L }

    internal fun refine(id: Long, peakBytes: Long): Boolean = synchronized(lock) {
        val slot = slots[id] ?: return@synchronized false
        if (!slot.inFlight || peakBytes < 0L || peakBytes > WorldPackMemoryPolicy.MAX_ADMISSION_BYTES) {
            return@synchronized false
        }
        slot.refinedPeakBytes = peakBytes
        true
    }

    internal fun recordActualPeak(id: Long, peakBytes: Long): Boolean = synchronized(lock) {
        val slot = slots[id] ?: return@synchronized false
        if (!slot.inFlight || peakBytes < 0L || peakBytes > WorldPackMemoryPolicy.MAX_ADMISSION_BYTES) {
            return@synchronized false
        }
        slot.actualPeakBytes = maxOf(slot.actualPeakBytes, peakBytes)
        true
    }

    internal fun complete(id: Long, actualDecodedBytes: Long, actualPeakBytes: Long): Boolean = synchronized(lock) {
        val slot = slots[id] ?: return@synchronized false
        if (!slot.inFlight || actualDecodedBytes < 0L ||
            actualDecodedBytes > WorldPackMemoryPolicy.MAX_DECODED_CANDIDATE_BYTES ||
            actualPeakBytes < 0L || actualPeakBytes > WorldPackMemoryPolicy.MAX_ADMISSION_BYTES
        ) return@synchronized false
        slot.inFlight = false
        slot.retainedDecodedBytes = actualDecodedBytes
        slot.actualPeakBytes = maxOf(slot.actualPeakBytes, actualPeakBytes)
        true
    }

    internal fun release(id: Long) {
        synchronized(lock) { slots.remove(id) }
    }
}

internal class WorldPackAdmissionReservation internal constructor(
    private val controller: WorldPackAdmissionController,
    private val id: Long,
    val oldRetainedDecodedBytes: Long,
    val reservedWorstCaseBytes: Long,
) : AutoCloseable {
    val refinedPeakBytes: Long? get() = controller.refinedPeak(id)
    val actualPeakBytes: Long get() = controller.actualPeak(id)

    fun refine(peakBytes: Long): Boolean = controller.refine(id, peakBytes)
    fun recordActualPeak(peakBytes: Long): Boolean = controller.recordActualPeak(id, peakBytes)
    fun complete(actualDecodedBytes: Long, actualPeakBytes: Long): Boolean =
        controller.complete(id, actualDecodedBytes, actualPeakBytes)

    override fun close() = controller.release(id)
}

/** Generic owner keeps lifecycle behavior testable without Android Bitmap stubs. */
internal class WorldPackResourceOwner<T> internal constructor(
    resources: Map<String, T>,
    private val releaseResource: (T) -> Unit,
    private val onClosed: () -> Unit,
) : AutoCloseable {
    private val lock = Any()
    private var ownedResources: Map<String, T>? = immutableMap(resources)

    val isOpen: Boolean get() = synchronized(lock) { ownedResources != null }

    fun get(referenceId: String): T = synchronized(lock) {
        val current = ownedResources ?: throw IllegalStateException("World pack candidate is closed")
        current[referenceId] ?: throw NoSuchElementException("No registered world resource: $referenceId")
    }

    override fun close() {
        val resources = synchronized(lock) {
            val current = ownedResources ?: return
            ownedResources = null
            current
        }
        var failure: Throwable? = null
        for (resource in resources.values) {
            try {
                releaseResource(resource)
            } catch (thrown: Throwable) {
                if (failure == null) failure = thrown
            }
        }
        try {
            onClosed()
        } catch (thrown: Throwable) {
            if (failure == null) failure = thrown
        }
        failure?.let { throw it }
    }
}

internal class WorldPackResourceAcquisition<T>(
    private val releaseResource: (T) -> Unit,
) : AutoCloseable {
    private val resources = LinkedHashMap<String, T>()
    private var transferred = false
    private var closed = false

    fun register(referenceId: String, resource: T) {
        check(!transferred && !closed) { "Resource acquisition is no longer open" }
        require(referenceId.isNotBlank())
        if (resources.containsKey(referenceId)) {
            releaseResource(resource)
            error("Duplicate acquired resource")
        }
        resources[referenceId] = resource
    }

    fun transfer(onClosed: () -> Unit): WorldPackResourceOwner<T> {
        check(!transferred && !closed) { "Resource acquisition is no longer open" }
        val owner = WorldPackResourceOwner(resources, releaseResource, onClosed)
        resources.clear()
        transferred = true
        return owner
    }

    override fun close() {
        if (transferred || closed) return
        closed = true
        val pending = resources.values.toList()
        resources.clear()
        var failure: Throwable? = null
        for (resource in pending) {
            try {
                releaseResource(resource)
            } catch (thrown: Throwable) {
                if (failure == null) failure = thrown
            }
        }
        failure?.let { throw it }
    }
}

internal suspend fun <T : AutoCloseable> dispatchOwnedResult(
    dispatcher: CoroutineDispatcher,
    block: suspend () -> T,
): T {
    var worker: Job? = null
    return try {
        suspendCancellableCoroutine { continuation ->
            val launched = CoroutineScope(continuation.context).launch(dispatcher) {
                try {
                    val result = block()
                    continuation.resume(result) { _, undelivered, _ ->
                        runCatching { undelivered.close() }
                    }
                } catch (cancelled: CancellationException) {
                    continuation.cancel(cancelled)
                } catch (failure: Throwable) {
                    continuation.resumeWithException(failure)
                }
            }
            worker = launched
            continuation.invokeOnCancellation { launched.cancel() }
        }
    } finally {
        // Cancellation must not release a gateway generation lease before bitmap and admission cleanup ends.
        withContext(NonCancellable) {
            worker?.cancel()
            worker?.join()
        }
    }
}

private fun <T> immutableList(source: Collection<T>): List<T> =
    Collections.unmodifiableList(ArrayList(source))

private fun <K, V> immutableMap(source: Map<K, V>): Map<K, V> =
    Collections.unmodifiableMap(LinkedHashMap(source))
