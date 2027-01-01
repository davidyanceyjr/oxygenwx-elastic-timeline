package com.oxygen.weather.timeline.data.scenepack

import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.ByteArrayInputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.util.UUID
import java.util.Collections

enum class ScenePackInstallOutcome {
    INSTALLED,
    REJECTED,
    LIMIT_EXCEEDED,
    INTERRUPTED,
    WRITE_FAILURE,
}

data class ScenePackInstallResult(
    val outcome: ScenePackInstallOutcome,
    val packId: String? = null,
    val contentIdentity: String? = null,
    val candidateVersion: String? = null,
    val currentRegistration: AppOwnedThemeRegistration? = null,
    val reason: String? = null,
    val supersededGenerationCleanupFailed: Boolean = false,
)

private fun ScenePackMultiPlaneManifest.expectedInstalledResourceCount(): Int? = when (manifestVersion) {
    3, 4 -> 4
    5, 6 -> if ("world.wind-debris.sprites-png" in optionalCapabilities) 7 else 4
    else -> null
}

/** One app-owned generation resolved from its current pointer and record in the live process. */
data class ScenePackCurrentGeneration(
    val registration: AppOwnedThemeRegistration,
    val manifest: ScenePackManifest,
    val contentIdentity: String,
    val assetBytes: ByteArray,
)

/** One complete persisted v3 generation, exposed as RUN.2's immutable loader input. */
class ScenePackCurrentGenerationV3 internal constructor(
    val registration: AppOwnedThemeRegistration,
    val manifest: ScenePackManifestV3,
    manifestBytes: ByteArray,
    val contentIdentity: String,
    resourcesByPath: Map<String, ByteArray>,
) {
    private val storedManifestBytes = manifestBytes.copyOf()
    // The installer transfers ownership of this private read result; callers only receive copies below.
    private val storedResourcesByPath = resourcesByPath
    private val storedResourceByteCountsByPath: Map<String, Long> = Collections.unmodifiableMap(
        resourcesByPath.mapValuesTo(LinkedHashMap(resourcesByPath.size)) { (_, bytes) -> bytes.size.toLong() },
    )

    val manifestBytes: ByteArray
        get() = storedManifestBytes.copyOf()

    val resourcesByPath: Map<String, ByteArray>
        get() = storedResourcesByPath.mapValues { (_, bytes) -> bytes.copyOf() }

    /** Exact sizes for admission before [resourcesByPath] makes its defensive byte-array copies. */
    internal val resourceByteCountsByPath: Map<String, Long>
        get() = storedResourceByteCountsByPath
}

/** One complete persisted multi-plane generation for the shared bounded candidate loader. */
class ScenePackCurrentGenerationMultiPlane internal constructor(
    val registration: AppOwnedThemeRegistration,
    val manifest: ScenePackMultiPlaneManifest,
    manifestBytes: ByteArray,
    val contentIdentity: String,
    resourcesByPath: Map<String, ByteArray>,
) {
    private val storedManifestBytes = manifestBytes.copyOf()
    private val storedResourcesByPath = resourcesByPath.mapValuesTo(LinkedHashMap()) { (_, bytes) -> bytes.copyOf() }
    private val storedResourceByteCountsByPath: Map<String, Long> = Collections.unmodifiableMap(
        storedResourcesByPath.mapValuesTo(LinkedHashMap(storedResourcesByPath.size)) { (_, bytes) -> bytes.size.toLong() },
    )

    val manifestBytes: ByteArray get() = storedManifestBytes.copyOf()
    val resourcesByPath: Map<String, ByteArray>
        get() = storedResourcesByPath.mapValues { (_, bytes) -> bytes.copyOf() }
    internal val resourceByteCountsByPath: Map<String, Long> get() = storedResourceByteCountsByPath
}

/** OX-57's finite filesystem and working-data limits, independent of OX-91 and OX-55. */
internal object ScenePackInstallLimits {
    const val MAX_GENERATION_NODES = 64L
    const val MAX_RECORD_BYTES = 32_768L
    const val MAX_RESOURCE_BYTES = ScenePackResourceValidator.MAX_RESOURCE_BYTES_AGGREGATE.toLong()
    const val MAX_GENERATION_BYTES = 1_605_632L
    const val MAX_POINTER_BYTES = 16_384L
    const val MAX_CANDIDATE_AND_COMMIT_BYTES = 1_638_400L
    const val MAX_REPLACEMENT_PEAK_BYTES = 3_244_032L
    const val WRITE_BUFFER_BYTES = 16_384L
    const val MAX_PACKAGE_WORKING_BYTES = 1_622_016L

    const val MAX_V3_GENERATION_NODES = 64L
    const val MAX_V3_RECORD_BYTES = 32_768L
    const val MAX_V3_RESOURCE_BYTES = ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES_AGGREGATE
    const val MAX_V3_GENERATION_BYTES = 8_421_376L
    const val MAX_V3_CANDIDATE_AND_COMMIT_BYTES = 8_454_144L
    const val MAX_V3_REPLACEMENT_PEAK_BYTES = 16_875_520L
    const val MAX_V3_PACKAGE_WORKING_BYTES = 8_437_760L

    data class Estimate(
        val materializedNodes: Long,
        val resourceBytes: Long,
        val recordBytes: Long,
        val generationBytes: Long,
        val candidateAndCommitBytes: Long,
        val replacementPeakBytes: Long,
        val workingBytes: Long,
    )

    fun estimate(
        materializedNodes: Long,
        resourceBytes: Long,
        recordBytes: Long,
        oldGenerationBytes: Long,
    ): Estimate {
        val generationBytes = saturatedAdd(resourceBytes, recordBytes)
        val commitReserve = 2L * MAX_POINTER_BYTES
        return Estimate(
            materializedNodes = materializedNodes,
            resourceBytes = resourceBytes,
            recordBytes = recordBytes,
            generationBytes = generationBytes,
            candidateAndCommitBytes = saturatedAdd(generationBytes, commitReserve),
            replacementPeakBytes = saturatedAdd(saturatedAdd(oldGenerationBytes, generationBytes), commitReserve),
            workingBytes = saturatedAdd(saturatedAdd(resourceBytes, recordBytes), WRITE_BUFFER_BYTES),
        )
    }

    fun estimateV3(
        materializedNodes: Long,
        resourceBytes: Long,
        recordBytes: Long,
        oldGenerationBytes: Long,
    ): Estimate {
        val generationBytes = saturatedAdd(resourceBytes, recordBytes)
        val commitReserve = 2L * MAX_POINTER_BYTES
        return Estimate(
            materializedNodes = materializedNodes,
            resourceBytes = resourceBytes,
            recordBytes = recordBytes,
            generationBytes = generationBytes,
            candidateAndCommitBytes = saturatedAdd(generationBytes, commitReserve),
            replacementPeakBytes = saturatedAdd(saturatedAdd(oldGenerationBytes, generationBytes), commitReserve),
            workingBytes = saturatedAdd(saturatedAdd(resourceBytes, recordBytes), WRITE_BUFFER_BYTES),
        )
    }

    fun violations(estimate: Estimate): List<String> = buildList {
        if (estimate.materializedNodes > MAX_GENERATION_NODES) add("materialized filesystem nodes")
        if (estimate.resourceBytes > MAX_RESOURCE_BYTES) add("accepted resource bytes")
        if (estimate.recordBytes > MAX_RECORD_BYTES) add("install record bytes")
        if (estimate.generationBytes > MAX_GENERATION_BYTES) add("expanded generation bytes")
        if (estimate.candidateAndCommitBytes > MAX_CANDIDATE_AND_COMMIT_BYTES) add("candidate plus commit bytes")
        if (estimate.replacementPeakBytes > MAX_REPLACEMENT_PEAK_BYTES) add("same-pack replacement peak bytes")
        if (estimate.workingBytes > MAX_PACKAGE_WORKING_BYTES) add("package working bytes")
    }

    fun v3Violations(estimate: Estimate): List<String> = buildList {
        if (estimate.materializedNodes > MAX_V3_GENERATION_NODES) add("materialized filesystem nodes")
        if (estimate.resourceBytes > MAX_V3_RESOURCE_BYTES) add("accepted resource bytes")
        if (estimate.recordBytes > MAX_V3_RECORD_BYTES) add("install record bytes")
        if (estimate.generationBytes > MAX_V3_GENERATION_BYTES) add("expanded generation bytes")
        if (estimate.candidateAndCommitBytes > MAX_V3_CANDIDATE_AND_COMMIT_BYTES) add("candidate plus commit bytes")
        if (estimate.replacementPeakBytes > MAX_V3_REPLACEMENT_PEAK_BYTES) add("same-pack replacement peak bytes")
        if (estimate.workingBytes > MAX_V3_PACKAGE_WORKING_BYTES) add("package working bytes")
    }

    fun replacementLimitBytes(oldSchemaVersion: Int?, candidateSchemaVersion: Int): Long =
        if (oldSchemaVersion == 1 && candidateSchemaVersion == 1) MAX_REPLACEMENT_PEAK_BYTES
        else MAX_V3_REPLACEMENT_PEAK_BYTES

    fun replacementBytes(oldGenerationBytes: Long, candidateGenerationBytes: Long): Long =
        saturatedAdd(saturatedAdd(oldGenerationBytes, candidateGenerationBytes), 2L * MAX_POINTER_BYTES)

    fun materializedNodeCount(assetPath: String): Long? {
        return materializedNodeCount(listOf(assetPath))
    }

    fun materializedNodeCount(assetPaths: Collection<String>): Long? {
        if (assetPaths.isEmpty() || assetPaths.size != assetPaths.toSet().size) return null
        val directories = linkedSetOf<String>()
        val files = assetPaths.toSet()
        assetPaths.forEach { path ->
            val segments = canonicalPathSegments(path) ?: return null
            for (index in 1 until segments.size) directories += segments.take(index).joinToString("/")
        }
        if (files.any { path -> files.any { other -> path != other && other.startsWith("$path/") } }) return null
        // Count the generation root, all distinct resource ancestors, resource files, and record file.
        return 1L + directories.size + files.size + 1L
    }

    private fun canonicalPathSegments(path: String): List<String>? {
        if (path.isEmpty() || path.startsWith('/') || path.contains('\\') || path.contains('\u0000')) return null
        if (DRIVE_PREFIX.containsMatchIn(path) || URI_SCHEME_PREFIX.containsMatchIn(path)) return null
        val segments = path.split('/')
        if (segments.any { it.isEmpty() || it == "." || it == ".." }) return null
        return segments
    }

    internal fun saturatedAdd(left: Long, right: Long): Long =
        if (Long.MAX_VALUE - left < right) Long.MAX_VALUE else left + right

    private val DRIVE_PREFIX = Regex("^[A-Za-z]:")
    private val URI_SCHEME_PREFIX = Regex("^[A-Za-z][A-Za-z0-9+.-]*:")
}

/**
 * Installs only complete OX-91 accepted values. The app-private per-pack current pointer is the
 * sole selector for a committed generation. OX-58 restores catalog registrations by enumerating
 * only direct pack roots in private storage and reading each committed pointer and record; it does
 * not discover registrations in staging or generation folders.
 */
class ScenePackInstaller(private val appFilesDirectory: File) {
    private val installLock = Any()
    private val knownPackIds = linkedSetOf<String>()
    private val storageRoot = File(appFilesDirectory, STORAGE_DIRECTORY)

    fun install(
        archiveFile: File,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean = false,
        failBeforeCurrentPointerReplacement: Boolean = false,
    ): ScenePackInstallResult = synchronized(installLock) {
        when (val validated = ScenePackResourceValidator.validate(archiveFile)) {
            is ScenePackResourceValidationResult.Rejected -> ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.REJECTED,
                reason = "OX91_${validated.reason.name}",
            )
            is ScenePackResourceValidationResult.Accepted -> installAcceptedV2(
                accepted = validated,
                displayName = displayName,
                version = version,
                interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
            )
            is ScenePackResourceValidationResult.AcceptedV3 -> installAcceptedV3(
                accepted = validated,
                displayName = displayName,
                version = version,
                interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
            )
            is ScenePackResourceValidationResult.AcceptedV4 -> installAcceptedV4(
                accepted = validated,
                displayName = displayName,
                version = version,
                interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
            )
            is ScenePackResourceValidationResult.AcceptedV5 -> installAcceptedV5(
                accepted = validated,
                displayName = displayName,
                version = version,
                interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
            )
            is ScenePackResourceValidationResult.AcceptedV6 -> installAcceptedV6(
                accepted = validated,
                displayName = displayName,
                version = version,
                interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
            )
        }
    }

    /** Query registrations known to this instance after install or restoreCatalog. */
    fun queryCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> =
        synchronized(installLock) {
            val registrations = knownPackIds.mapNotNull(::readCurrentRegistration)
            InstalledThemeCatalog.query(bundledFreeMetadata, registrations)
        }

    /** Restore only complete registrations selected by committed per-pack pointers. */
    fun restoreCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> =
        synchronized(installLock) {
            knownPackIds.clear()
            val registrations = mutableListOf<AppOwnedThemeRegistration>()
            storageRoot.listFiles().orEmpty().forEach { packRoot ->
                if (!packRoot.isDirectory || !PACK_ID.matches(packRoot.name) ||
                    Files.isSymbolicLink(packRoot.toPath()) ||
                    !ScenePackInstallPaths.isConfined(storageRoot, packRoot)
                ) return@forEach
                val registration = readCurrentRegistration(packRoot.name) ?: return@forEach
                knownPackIds += packRoot.name
                registrations += registration
            }
            InstalledThemeCatalog.query(bundledFreeMetadata, registrations)
        }

    /** Resolve the unchanged legacy v2 result shape. V3 has a distinct typed resolver below. */
    fun resolveCurrentGeneration(entry: InstalledThemeCatalogEntry): ScenePackCurrentGeneration? =
        synchronized(installLock) {
            val selected = selectedForEntry(entry) ?: return@synchronized null
            val record = selected.record as? PersistedScenePackRecordV2 ?: return@synchronized null
            try {
                val resource = resolveStoredResource(selected.generationDirectory, record.manifest.assetReference.path)
                    ?: return@synchronized null
                if (!resource.isFile || resource.length() > ScenePackInstallLimits.MAX_RESOURCE_BYTES) {
                    return@synchronized null
                }
                val bytes = readBounded(resource, ScenePackInstallLimits.MAX_RESOURCE_BYTES.toInt())
                if (sha256(bytes) != record.manifest.assetReference.sha256) return@synchronized null
                ScenePackCurrentGeneration(
                    registration = record.registration,
                    manifest = record.manifest,
                    contentIdentity = record.contentIdentity,
                    assetBytes = bytes,
                )
            } catch (_: IOException) {
                null
            }
        }

    /** Resolve an exact v3 generation for callers that keep the v3-specific API. */
    fun resolveCurrentGenerationV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? =
        resolveCurrentGenerationMultiPlane(entry)?.let { generation ->
            val manifest = generation.manifest as? ScenePackManifestV3 ?: return@let null
            ScenePackCurrentGenerationV3(
                registration = generation.registration,
                manifest = manifest,
                manifestBytes = generation.manifestBytes,
                contentIdentity = generation.contentIdentity,
                resourcesByPath = generation.resourcesByPath,
            )
        }

    /** Resolve a complete persisted v3-v6 generation for the shared world candidate loader. */
    fun resolveCurrentGenerationMultiPlane(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationMultiPlane? =
        synchronized(installLock) {
            val selected = selectedForEntry(entry) ?: return@synchronized null
            val record = selected.record as? PersistedScenePackRecordV3 ?: return@synchronized null
            try {
                val complete = verifyV3Generation(
                    selected.generationDirectory,
                    selected.pointer.recordFileName,
                    record,
                    materializeResources = true,
                ) ?: return@synchronized null
                ScenePackCurrentGenerationMultiPlane(
                    registration = record.registration,
                    manifest = record.manifest,
                    manifestBytes = record.manifestBytes,
                    contentIdentity = record.contentIdentity,
                    resourcesByPath = complete.resourceBytes.orEmpty(),
                )
            } catch (_: IOException) {
                null
            }
        }

    private fun installAcceptedV2(
        accepted: ScenePackResourceValidationResult.Accepted,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult {
        val manifest = accepted.manifest
        val packId = manifest.packId
        if (!PACK_ID.matches(packId)) return rejected(packId, version, "invalid OX-20 packId")
        val registration = createRegistration(packId, displayName, version)
            ?: return rejected(packId, version, "app-managed display name or version is empty")
        val resourcesByPath = accepted.assetsByPath
        val references = listOf(manifest.assetReference)
        if (resourcesByPath.keys != references.map { it.path }.toSet() || resourcesByPath.size != 1) {
            return rejected(packId, version, "accepted resource map does not match the supported v2 profile")
        }
        return installCandidate(
            record = PersistedScenePackRecordV2(manifest, accepted.contentIdentity, registration),
            resourcesByPath = resourcesByPath,
            interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
            failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
        )
    }

    private fun installAcceptedV3(
        accepted: ScenePackResourceValidationResult.AcceptedV3,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult {
        return installAcceptedMultiPlane(
            manifest = accepted.manifest,
            manifestBytes = accepted.manifestBytes,
            contentIdentity = accepted.contentIdentity,
            resourcesByPath = accepted.assetsByPath,
            displayName = displayName,
            version = version,
            interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
            failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
        )
    }

    private fun installAcceptedV4(
        accepted: ScenePackResourceValidationResult.AcceptedV4,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult = installAcceptedMultiPlane(
        manifest = accepted.manifest,
        manifestBytes = accepted.manifestBytes,
        contentIdentity = accepted.contentIdentity,
        resourcesByPath = accepted.assetsByPath,
        displayName = displayName,
        version = version,
        interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
        failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
    )

    private fun installAcceptedV5(
        accepted: ScenePackResourceValidationResult.AcceptedV5,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult = installAcceptedMultiPlane(
        manifest = accepted.manifest,
        manifestBytes = accepted.manifestBytes,
        contentIdentity = accepted.contentIdentity,
        resourcesByPath = accepted.assetsByPath,
        displayName = displayName,
        version = version,
        interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
        failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
    )

    private fun installAcceptedV6(
        accepted: ScenePackResourceValidationResult.AcceptedV6,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult = installAcceptedMultiPlane(
        manifest = accepted.manifest,
        manifestBytes = accepted.manifestBytes,
        contentIdentity = accepted.contentIdentity,
        resourcesByPath = accepted.assetsByPath,
        displayName = displayName,
        version = version,
        interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
        failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
    )

    private fun installAcceptedMultiPlane(
        manifest: ScenePackMultiPlaneManifest,
        manifestBytes: ByteArray,
        contentIdentity: String,
        resourcesByPath: Map<String, ByteArray>,
        displayName: String,
        version: String,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult {
        val packId = manifest.packId
        if (!PACK_ID.matches(packId)) return rejected(packId, version, "invalid OX-20 packId")
        val registration = createRegistration(packId, displayName, version)
            ?: return rejected(packId, version, "app-managed display name or version is empty")
        val ownedResourcesByPath = resourcesByPath // One defensive resource-map copy for this attempt.
        val references = manifest.assetReferences
        val expectedReferenceCount = manifest.expectedInstalledResourceCount()
            ?: return rejected(packId, version, "unsupported accepted multi-plane manifest")
        if (references.size != expectedReferenceCount || references.map { it.path }.toSet().size != expectedReferenceCount ||
            ownedResourcesByPath.keys != references.map { it.path }.toSet() || ownedResourcesByPath.size != expectedReferenceCount
        ) return rejected(packId, version, "accepted resource map does not match the declared multi-plane paths")
        val record = PersistedScenePackRecordV3(
            manifest = manifest,
            manifestBytes = manifestBytes,
            contentIdentity = contentIdentity,
            registration = registration,
            resourceReferences = references,
        )
        return installCandidate(
            record = record,
            resourcesByPath = ownedResourcesByPath,
            interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
            failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
        )
    }

    private fun installCandidate(
        record: PersistedScenePackRecord,
        resourcesByPath: Map<String, ByteArray>,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult {
        val packId = record.packId
        val version = record.registration.version.value
        val recordFileName = newRecordFileName(record.resourceReferences.map { it.path })
            ?: return rejected(packId, version, "could not choose an install-record path")
        val recordBytes = ScenePackInstallRecordCodec.encodedSize(record)
            ?: return limitExceeded(packId, record.contentIdentity, version, null, "install record bytes")
        val nodeCount = ScenePackInstallLimits.materializedNodeCount(record.resourceReferences.map { it.path })
            ?: return rejected(packId, version, "resource paths are not canonical and relative")
        val resourceBytes = try {
            resourcesByPath.values.fold(0L) { total, bytes -> Math.addExact(total, bytes.size.toLong()) }
        } catch (_: ArithmeticException) {
            return limitExceeded(packId, record.contentIdentity, version, null, "accepted resource bytes")
        }
        if (record.schemaVersion == 2 &&
            resourcesByPath.values.any { it.size > ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES }
        ) return limitExceeded(packId, record.contentIdentity, version, null, "per-resource byte limit")
        val packRoot = File(storageRoot, packId)
        val pointerFile = File(packRoot, CURRENT_POINTER_FILE)
        val oldPointer: CurrentGenerationPointer?
        val oldRecord: PersistedScenePackRecord?
        val oldGenerationDirectory: File?
        val oldGenerationBytes: Long
        try {
            if (storageRoot.exists() &&
                (!storageRoot.isDirectory || Files.isSymbolicLink(storageRoot.toPath()))
            ) throw IOException("Installed scene-pack root is not a regular private directory")
            if (packRoot.exists() && (!packRoot.isDirectory || Files.isSymbolicLink(packRoot.toPath()) ||
                    !ScenePackInstallPaths.isConfined(storageRoot, packRoot))
            ) throw IOException("Pack root is not a confined private directory")
            oldPointer = readPointer(pointerFile)
            if (oldPointer == null) {
                oldRecord = null
                oldGenerationDirectory = null
                oldGenerationBytes = 0L
            } else {
                val generationsRoot = File(packRoot, GENERATIONS_DIRECTORY)
                oldGenerationDirectory = File(generationsRoot, oldPointer.generationId)
                if (!generationsRoot.isDirectory || Files.isSymbolicLink(generationsRoot.toPath()) ||
                    Files.isSymbolicLink(oldGenerationDirectory.toPath()) ||
                    !ScenePackInstallPaths.isConfined(generationsRoot, oldGenerationDirectory)
                ) throw IOException("Current generation path is not confined")
                oldRecord = readRecord(oldGenerationDirectory, oldPointer.recordFileName)
                    ?: throw IOException("Current generation record is missing or unreadable")
                if (oldRecord.packId != packId || oldRecord.registration.packId != packId) {
                    throw IOException("Current generation packId mismatch")
                }
                oldGenerationBytes = generationBytes(oldGenerationDirectory, oldPointer.recordFileName, oldRecord)
            }
        } catch (error: Exception) {
            return ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.WRITE_FAILURE,
                packId = packId,
                contentIdentity = record.contentIdentity,
                candidateVersion = version,
                reason = error.message ?: "could not read current generation",
            )
        }

        val baseEstimate = if (record.schemaVersion == 1) {
            ScenePackInstallLimits.estimate(nodeCount, resourceBytes, recordBytes, 0L)
        } else {
            ScenePackInstallLimits.estimateV3(nodeCount, resourceBytes, recordBytes, 0L)
        }
        val violations = if (record.schemaVersion == 1) {
            ScenePackInstallLimits.violations(baseEstimate).filterNot { it == "same-pack replacement peak bytes" }
        } else {
            ScenePackInstallLimits.v3Violations(baseEstimate).filterNot { it == "same-pack replacement peak bytes" }
        }.toMutableList()
        val replacementBytes = ScenePackInstallLimits.replacementBytes(oldGenerationBytes, baseEstimate.generationBytes)
        if (replacementBytes > ScenePackInstallLimits.replacementLimitBytes(oldRecord?.schemaVersion, record.schemaVersion)) {
            violations += "same-pack replacement peak bytes"
        }
        if (violations.isNotEmpty()) {
            return limitExceeded(packId, record.contentIdentity, version, oldRecord?.registration, violations.joinToString(","))
        }

        return commitCandidate(
            record = record,
            resourcesByPath = resourcesByPath,
            recordFileName = recordFileName,
            nodeCount = nodeCount,
            oldPointer = oldPointer,
            oldRecord = oldRecord,
            oldGenerationDirectory = oldGenerationDirectory,
            packRoot = packRoot,
            pointerFile = pointerFile,
            interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
            failBeforeCurrentPointerReplacement = failBeforeCurrentPointerReplacement,
        )
    }

    private fun commitCandidate(
        record: PersistedScenePackRecord,
        resourcesByPath: Map<String, ByteArray>,
        recordFileName: String,
        nodeCount: Long,
        oldPointer: CurrentGenerationPointer?,
        oldRecord: PersistedScenePackRecord?,
        oldGenerationDirectory: File?,
        packRoot: File,
        pointerFile: File,
        interruptAfterFirstResourceWrite: Boolean,
        failBeforeCurrentPointerReplacement: Boolean,
    ): ScenePackInstallResult {
        val stagingRoot = File(packRoot, STAGING_DIRECTORY)
        val generationsRoot = File(packRoot, GENERATIONS_DIRECTORY)
        val pendingPointer = File(packRoot, PENDING_POINTER_FILE)
        var finalGeneration: File? = null
        var committed = false
        try {
            ensureStoreDirectory(storageRoot)
            ensureStoreDirectory(packRoot)
            ensureStoreDirectory(generationsRoot)
            if (!cleanupAbandoned(stagingRoot, generationsRoot, pendingPointer, oldPointer)) {
                throw IOException("Could not remove abandoned staging or commit files")
            }
            if (!stagingRoot.mkdirs() && !stagingRoot.isDirectory) throw IOException("Could not create staging generation")
            ensureConfinedDirectory(storageRoot, stagingRoot)
            record.resourceReferences.forEachIndexed { index, reference ->
                val stagedResource = ScenePackInstallPaths.resolveConfinedOutput(stagingRoot, reference.path)
                    ?: throw CandidateRejected("resource output escapes the private generation")
                val bytes = resourcesByPath[reference.path]
                    ?: throw CandidateRejected("accepted resource map is incomplete")
                createParentDirectories(stagingRoot, stagedResource.parentFile ?: stagingRoot)
                writeAsset(stagedResource, bytes)
                if (index == 0 && interruptAfterFirstResourceWrite) throw InjectedInstallInterruption("after first resource write")
            }
            val stagedRecordFile = File(stagingRoot, recordFileName)
            if (!ScenePackInstallPaths.isConfined(stagingRoot, stagedRecordFile)) {
                throw CandidateRejected("install record escapes the private generation")
            }
            writeInstallRecord(stagedRecordFile, record)
            if (stagedRecordFile.length() != ScenePackInstallRecordCodec.encodedSize(record)) {
                throw IOException("Staged install record length changed")
            }
            val stagedRoundTrip = readRecord(stagingRoot, recordFileName)
            if (stagedRoundTrip != record) throw IOException("Staged install record did not round-trip")
            val verified = when (record) {
                is PersistedScenePackRecordV2 -> verifyV2Generation(stagingRoot, recordFileName, record)
                is PersistedScenePackRecordV3 -> verifyV3Generation(stagingRoot, recordFileName, record, false) != null
            }
            if (!verified || generationNodeCount(stagingRoot, record.resourceReferences, recordFileName) != nodeCount) {
                throw IOException("Staged generation differs from its exact declarations or preflight inventory")
            }

            val final = File(generationsRoot, newGenerationId())
            finalGeneration = final
            moveAtomically(stagingRoot, final)
            val pointer = CurrentGenerationPointer(final.name, recordFileName)
            writePendingPointer(pendingPointer, pointer)
            if (failBeforeCurrentPointerReplacement) {
                throw InjectedInstallInterruption("immediately before current-pointer replacement")
            }
            moveAtomically(pendingPointer, pointerFile, replace = true)
            committed = true
            knownPackIds += record.packId
            val cleanupFailed = oldGenerationDirectory?.let { it != final && !deleteTree(it) } ?: false
            return ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.INSTALLED,
                packId = record.packId,
                contentIdentity = record.contentIdentity,
                candidateVersion = record.registration.version.value,
                currentRegistration = record.registration,
                supersededGenerationCleanupFailed = cleanupFailed,
            )
        } catch (interrupted: InjectedInstallInterruption) {
            val cleaned = cleanupCandidate(stagingRoot, pendingPointer, finalGeneration, committed)
            return ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.INTERRUPTED,
                packId = record.packId,
                contentIdentity = record.contentIdentity,
                candidateVersion = record.registration.version.value,
                currentRegistration = oldRecord?.registration,
                reason = if (cleaned) "injected ${interrupted.message}" else "injected interruption; candidate cleanup failed",
            )
        } catch (rejected: CandidateRejected) {
            val cleaned = cleanupCandidate(stagingRoot, pendingPointer, finalGeneration, committed)
            return ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.REJECTED,
                packId = record.packId,
                contentIdentity = record.contentIdentity,
                candidateVersion = record.registration.version.value,
                currentRegistration = oldRecord?.registration,
                reason = if (cleaned) rejected.message else "${rejected.message}; candidate cleanup failed",
            )
        } catch (error: Exception) {
            val cleaned = cleanupCandidate(stagingRoot, pendingPointer, finalGeneration, committed)
            return ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.WRITE_FAILURE,
                packId = record.packId,
                contentIdentity = record.contentIdentity,
                candidateVersion = record.registration.version.value,
                currentRegistration = oldRecord?.registration,
                reason = if (cleaned) error.message ?: "write failed" else "${error.message ?: "write failed"}; candidate cleanup failed",
            )
        }
    }

    private fun readCurrentRegistration(packId: String): AppOwnedThemeRegistration? {
        val selected = readSelectedGeneration(packId) ?: return null
        val record = selected.record
        if (record.packId != packId || record.registration.packId != packId) return null
        return when (record) {
            is PersistedScenePackRecordV2 -> record.registration
            is PersistedScenePackRecordV3 -> try {
                if (verifyV3Generation(selected.generationDirectory, selected.pointer.recordFileName, record, false) == null) null
                else record.registration
            } catch (_: IOException) {
                null
            }
        }
    }

    private fun selectedForEntry(entry: InstalledThemeCatalogEntry): SelectedGeneration? {
        val packId = entry.id.value
        if (entry.origin != InstalledThemeOrigin.APP_OWNED ||
            entry.validity != InstalledThemeValidity.COMPATIBLE ||
            !PACK_ID.matches(packId) || packId !in knownPackIds
        ) return null
        val selected = readSelectedGeneration(packId) ?: return null
        val registration = selected.record.registration
        if (registration.packId != packId || registration.displayName != entry.displayName ||
            registration.version != entry.version || registration.compatibility != AppOwnedThemeCompatibility.COMPATIBLE
        ) return null
        return selected
    }

    private fun readSelectedGeneration(packId: String): SelectedGeneration? = try {
        if (!storageRoot.isDirectory || Files.isSymbolicLink(storageRoot.toPath())) return null
        val packRoot = File(storageRoot, packId)
        val pointerFile = File(packRoot, CURRENT_POINTER_FILE)
        if (!packRoot.isDirectory || Files.isSymbolicLink(packRoot.toPath()) ||
            !ScenePackInstallPaths.isConfined(storageRoot, packRoot) ||
            !ScenePackInstallPaths.isConfined(packRoot, pointerFile)
        ) return null
        val pointer = readPointer(pointerFile) ?: return null
        val generationsRoot = File(packRoot, GENERATIONS_DIRECTORY)
        val generationDirectory = File(generationsRoot, pointer.generationId)
        if (!generationsRoot.isDirectory || Files.isSymbolicLink(generationsRoot.toPath()) ||
            Files.isSymbolicLink(generationDirectory.toPath()) ||
            !ScenePackInstallPaths.isConfined(generationsRoot, generationDirectory)
        ) return null
        val record = readRecord(generationDirectory, pointer.recordFileName) ?: return null
        if (record.packId != packId || record.registration.packId != packId) return null
        SelectedGeneration(pointer, generationDirectory, record)
    } catch (_: Exception) {
        null
    }

    private fun readPointer(file: File): CurrentGenerationPointer? {
        if (!file.exists()) return null
        if (Files.isSymbolicLink(file.toPath()) || !file.isFile || file.length() > ScenePackInstallLimits.MAX_POINTER_BYTES) {
            throw IOException("Current-generation pointer is not a bounded regular file")
        }
        return CurrentGenerationPointerCodec.decode(readBounded(file, ScenePackInstallLimits.MAX_POINTER_BYTES.toInt()))
    }

    private fun readRecord(generationDirectory: File, recordFileName: String): PersistedScenePackRecord? {
        if (!RECORD_FILE.matches(recordFileName)) return null
        val file = File(generationDirectory, recordFileName)
        if (Files.isSymbolicLink(file.toPath()) || !ScenePackInstallPaths.isConfined(generationDirectory, file) ||
            !file.isFile || file.length() > ScenePackInstallLimits.MAX_RECORD_BYTES
        ) return null
        return ScenePackInstallRecordCodec.decode(readBounded(file, ScenePackInstallLimits.MAX_RECORD_BYTES.toInt()))
    }

    private fun verifyV2Generation(
        directory: File,
        recordFileName: String,
        record: PersistedScenePackRecordV2,
    ): Boolean {
        if (record.resourceReferences.size != 1) return false
        val resource = resolveStoredResource(directory, record.manifest.assetReference.path) ?: return false
        if (!resource.isFile || Files.isSymbolicLink(resource.toPath()) ||
            resource.length() > ScenePackInstallLimits.MAX_RESOURCE_BYTES ||
            !verifyResourceDigest(resource, record.manifest.assetReference.sha256)
        ) return false
        val nodeCount = generationNodeCount(directory, record.resourceReferences, recordFileName) ?: return false
        return nodeCount <= ScenePackInstallLimits.MAX_GENERATION_NODES
    }

    private fun verifyV3Generation(
        directory: File,
        recordFileName: String,
        record: PersistedScenePackRecordV3,
        materializeResources: Boolean,
    ): VerifiedV3Generation? {
        if (record.resourceReferences.size != record.manifest.expectedInstalledResourceCount() ||
            record.resourceReferences != record.manifest.assetReferences ||
            record.registration.packId != record.packId || record.registration.compatibility != AppOwnedThemeCompatibility.COMPATIBLE
        ) return null
        val nodeCount = generationNodeCount(directory, record.resourceReferences, recordFileName) ?: return null
        if (nodeCount > ScenePackInstallLimits.MAX_V3_GENERATION_NODES) return null
        val resourceFiles = LinkedHashMap<String, File>(record.resourceReferences.size)
        val resourceBytes = if (materializeResources) LinkedHashMap<String, ByteArray>(record.resourceReferences.size) else null
        var totalBytes = 0L
        for (reference in record.resourceReferences) {
            val file = resolveStoredResource(directory, reference.path) ?: return null
            if (!file.isFile || Files.isSymbolicLink(file.toPath()) ||
                file.length() > ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES
            ) {
                return null
            }
            totalBytes = try {
                Math.addExact(totalBytes, file.length())
            } catch (_: ArithmeticException) {
                return null
            }
            if (totalBytes > ScenePackInstallLimits.MAX_V3_RESOURCE_BYTES ||
                !verifyResourceDigest(file, reference.sha256)
            ) return null
            resourceFiles[reference.path] = file
            if (resourceBytes != null) {
                resourceBytes[reference.path] = readBounded(file, ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES)
            }
        }
        val identity = ScenePackContentIdentity.calculateFromFiles(record.manifestBytes, resourceFiles)
        if (identity != record.contentIdentity) return null
        return VerifiedV3Generation(resourceFiles, resourceBytes)
    }

    private fun generationBytes(
        directory: File,
        recordFileName: String,
        record: PersistedScenePackRecord,
    ): Long = when (record) {
        is PersistedScenePackRecordV2 -> {
            if (!verifyV2Generation(directory, recordFileName, record)) throw IOException("Current v2 generation is incomplete")
            val resource = resolveStoredResource(directory, record.manifest.assetReference.path)
                ?: throw IOException("Current v2 resource escapes its generation")
            ScenePackInstallLimits.saturatedAdd(resource.length(), File(directory, recordFileName).length())
        }
        is PersistedScenePackRecordV3 -> {
            if (verifyV3Generation(directory, recordFileName, record, false) == null) {
                throw IOException("Current multi-plane generation is incomplete or corrupt")
            }
            val totalResources = record.resourceReferences.fold(0L) { total, reference ->
                val file = resolveStoredResource(directory, reference.path)
                    ?: throw IOException("Current v3 resource escapes its generation")
                ScenePackInstallLimits.saturatedAdd(total, file.length())
            }
            ScenePackInstallLimits.saturatedAdd(totalResources, File(directory, recordFileName).length())
        }
    }

    private fun generationNodeCount(
        root: File,
        references: List<ScenePackAssetReference>,
        recordFileName: String,
    ): Long? {
        if (!root.isDirectory || Files.isSymbolicLink(root.toPath())) return null
        val expectedFiles = references.map { it.path }.toSet() + recordFileName
        val expectedDirectories = linkedSetOf<String>()
        references.forEach { reference ->
            val segments = reference.path.split('/')
            if (segments.any { it.isEmpty() || it == "." || it == ".." }) return null
            for (index in 1 until segments.size) expectedDirectories += segments.take(index).joinToString("/")
        }
        val actualFiles = linkedSetOf<String>()
        val actualDirectories = linkedSetOf<String>()
        fun visit(directory: File, relative: String): Boolean {
            val children = directory.listFiles() ?: return false
            for (child in children) {
                if (Files.isSymbolicLink(child.toPath()) || !ScenePackInstallPaths.isConfined(root, child)) return false
                val path = if (relative.isEmpty()) child.name else "$relative/${child.name}"
                when {
                    child.isDirectory -> {
                        actualDirectories += path
                        if (!visit(child, path)) return false
                    }
                    child.isFile -> actualFiles += path
                    else -> return false
                }
            }
            return true
        }
        if (!visit(root, "") || actualFiles != expectedFiles || actualDirectories != expectedDirectories) return null
        return 1L + actualFiles.size + actualDirectories.size
    }

    private fun cleanupAbandoned(
        stagingRoot: File,
        generationsRoot: File,
        pendingPointer: File,
        currentPointer: CurrentGenerationPointer?,
    ): Boolean {
        if (stagingRoot.exists() && !deleteTree(stagingRoot)) return false
        if (pendingPointer.exists() && !deleteTree(pendingPointer)) return false
        if (!generationsRoot.exists()) return true
        val children = generationsRoot.listFiles() ?: return false
        children.forEach { child ->
            if (child.name != currentPointer?.generationId && !deleteTree(child)) return false
        }
        return true
    }

    private fun cleanupCandidate(stagingRoot: File, pendingPointer: File, finalGeneration: File?, committed: Boolean): Boolean {
        if (committed) return true
        var cleaned = true
        if (stagingRoot.exists() && !deleteTree(stagingRoot)) cleaned = false
        if (pendingPointer.exists() && !deleteTree(pendingPointer)) cleaned = false
        if (finalGeneration?.exists() == true && !deleteTree(finalGeneration)) cleaned = false
        return cleaned
    }

    private fun writeAsset(file: File, bytes: ByteArray) {
        FileOutputStream(file, false).use { raw ->
            BufferedOutputStream(raw, ScenePackInstallLimits.WRITE_BUFFER_BYTES.toInt()).use { buffered ->
                buffered.write(bytes)
                buffered.flush()
                raw.fd.sync()
            }
        }
    }

    private fun writeInstallRecord(file: File, record: PersistedScenePackRecord) {
        FileOutputStream(file, false).use { raw ->
            BufferedOutputStream(raw, ScenePackInstallLimits.WRITE_BUFFER_BYTES.toInt()).use { buffered ->
                val output = DataOutputStream(buffered)
                ScenePackInstallRecordCodec.write(output, record)
                output.flush()
                raw.fd.sync()
            }
        }
    }

    private fun writePendingPointer(file: File, pointer: CurrentGenerationPointer) {
        FileOutputStream(file, false).use { raw ->
            BufferedOutputStream(raw, ScenePackInstallLimits.WRITE_BUFFER_BYTES.toInt()).use { buffered ->
                val output = DataOutputStream(buffered)
                CurrentGenerationPointerCodec.write(output, pointer)
                output.flush()
                raw.fd.sync()
            }
        }
        if (file.length() > ScenePackInstallLimits.MAX_POINTER_BYTES) throw IOException("Current pointer exceeds its cap")
    }

    private fun moveAtomically(source: File, destination: File, replace: Boolean = false) {
        val options = if (replace) arrayOf(StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING)
        else arrayOf(StandardCopyOption.ATOMIC_MOVE)
        try {
            Files.move(source.toPath(), destination.toPath(), *options)
        } catch (error: AtomicMoveNotSupportedException) {
            throw IOException("Filesystem does not support the required atomic rename", error)
        }
    }

    private fun createParentDirectories(root: File, parent: File) {
        val rootPath = root.canonicalFile.toPath()
        val parentPath = parent.canonicalFile.toPath()
        if (!parentPath.startsWith(rootPath)) throw CandidateRejected("resource parent escapes its generation")
        var current = root
        for (part in rootPath.relativize(parentPath)) {
            current = File(current, part.toString())
            if (!current.exists() && !current.mkdir()) throw IOException("Could not create resource directory")
            ensureConfinedDirectory(root, current)
        }
    }

    private fun ensureStoreDirectory(directory: File) {
        if (!directory.exists() && !directory.mkdirs() && !directory.isDirectory) {
            throw IOException("Could not create app-owned pack directory")
        }
        if (!directory.isDirectory || Files.isSymbolicLink(directory.toPath())) {
            throw IOException("App-owned pack path is not a regular directory")
        }
    }

    private fun ensureConfinedDirectory(root: File, directory: File) {
        if (Files.isSymbolicLink(directory.toPath()) || !ScenePackInstallPaths.isConfined(root, directory)) {
            throw CandidateRejected("directory escaped its private root")
        }
    }

    private fun verifyResourceDigest(file: File, expectedHex: String): Boolean {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buffered = BufferedInputStream(input, ScenePackInstallLimits.WRITE_BUFFER_BYTES.toInt())
            val bytes = ByteArray(ScenePackInstallLimits.WRITE_BUFFER_BYTES.toInt())
            while (true) {
                val count = buffered.read(bytes)
                if (count < 0) break
                digest.update(bytes, 0, count)
            }
        }
        return digest.digest().toHex() == expectedHex
    }

    private fun resolveStoredResource(root: File, path: String): File? =
        ScenePackInstallPaths.resolveConfinedOutput(root, path)

    private fun newRecordFileName(resourcePaths: Collection<String>): String? {
        repeat(16) {
            val name = "install-${UUID.randomUUID().toString().replace("-", "")}.bin"
            if (resourcePaths.none { assetPathConflictsWithRecord(it, name) }) return name
        }
        return null
    }

    private fun createRegistration(packId: String, displayName: String, version: String): AppOwnedThemeRegistration? {
        if (displayName.isEmpty()) return null
        val installedVersion = try {
            InstalledThemeVersion(version)
        } catch (_: IllegalArgumentException) {
            return null
        }
        return AppOwnedThemeRegistration(
            packId = packId,
            version = installedVersion,
            displayName = displayName,
            compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
        )
    }

    private fun rejected(packId: String, version: String, reason: String) = ScenePackInstallResult(
        outcome = ScenePackInstallOutcome.REJECTED,
        packId = packId,
        candidateVersion = version,
        reason = reason,
    )

    private fun limitExceeded(
        packId: String,
        contentIdentity: String,
        version: String,
        current: AppOwnedThemeRegistration?,
        reason: String,
    ) = ScenePackInstallResult(
        outcome = ScenePackInstallOutcome.LIMIT_EXCEEDED,
        packId = packId,
        contentIdentity = contentIdentity,
        candidateVersion = version,
        currentRegistration = current,
        reason = reason,
    )

    private fun deleteTree(file: File): Boolean {
        if (!file.exists()) return true
        return try {
            if (Files.isSymbolicLink(file.toPath())) return Files.deleteIfExists(file.toPath())
            if (file.isDirectory) {
                val children = file.listFiles() ?: return false
                if (children.any { !deleteTree(it) }) return false
            }
            file.delete()
        } catch (_: IOException) {
            false
        } catch (_: SecurityException) {
            false
        }
    }

    private fun readBounded(file: File, limit: Int): ByteArray {
        val length = file.length()
        if (length < 0L || length > limit.toLong()) throw IOException("Stored file exceeds its byte cap")
        val bytes = ByteArray(length.toInt())
        var offset = 0
        FileInputStream(file).use { input ->
            while (offset < bytes.size) {
                val count = input.read(bytes, offset, bytes.size - offset)
                if (count < 0) throw IOException("Stored file changed while being read")
                offset += count
            }
            if (input.read() != -1) throw IOException("Stored file exceeds its byte cap")
        }
        return bytes
    }

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256").digest(bytes).toHex()

    private fun newGenerationId(): String = buildString {
        append("g-")
        append(UUID.randomUUID().toString().replace("-", ""))
    }

    private data class SelectedGeneration(
        val pointer: CurrentGenerationPointer,
        val generationDirectory: File,
        val record: PersistedScenePackRecord,
    )

    private data class VerifiedV3Generation(
        val resourceFiles: Map<String, File>,
        val resourceBytes: Map<String, ByteArray>?,
    )

    private class InjectedInstallInterruption(message: String) : IOException(message)
    private class CandidateRejected(message: String) : IOException(message)

    companion object {
        private const val STORAGE_DIRECTORY = "installed-scene-packs"
        private const val GENERATIONS_DIRECTORY = "generations"
        private const val STAGING_DIRECTORY = "staging"
        private const val CURRENT_POINTER_FILE = "current-generation"
        private const val PENDING_POINTER_FILE = "current-generation.pending"
        private val PACK_ID = Regex("[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?")
        private val RECORD_FILE = Regex("install-[a-f0-9]{32}\\.bin")
    }
}

internal object ScenePackInstallPaths {
    fun resolveConfinedOutput(root: File, relativePath: String): File? {
        if (ScenePackInstallLimits.materializedNodeCount(relativePath) == null) return null
        val canonicalRoot = root.canonicalFile.toPath()
        val output = File(root, relativePath).canonicalFile
        if (output.toPath() == canonicalRoot || !output.toPath().startsWith(canonicalRoot)) return null
        return output
    }

    fun isConfined(root: File, target: File): Boolean {
        val canonicalRoot = root.canonicalFile.toPath()
        val canonicalTarget = target.canonicalFile.toPath()
        return canonicalTarget != canonicalRoot && canonicalTarget.startsWith(canonicalRoot)
    }
}

internal sealed interface PersistedScenePackRecord {
    val packId: String
    val contentIdentity: String
    val registration: AppOwnedThemeRegistration
    val resourceReferences: List<ScenePackAssetReference>
    val schemaVersion: Int
}

internal data class PersistedScenePackRecordV2(
    val manifest: ScenePackManifest,
    override val contentIdentity: String,
    override val registration: AppOwnedThemeRegistration,
) : PersistedScenePackRecord {
    override val packId: String get() = manifest.packId
    override val resourceReferences: List<ScenePackAssetReference> get() = listOf(manifest.assetReference)
    override val schemaVersion: Int get() = 1
}

internal class PersistedScenePackRecordV3(
    val manifest: ScenePackMultiPlaneManifest,
    manifestBytes: ByteArray,
    override val contentIdentity: String,
    override val registration: AppOwnedThemeRegistration,
    resourceReferences: List<ScenePackAssetReference>,
) : PersistedScenePackRecord {
    private val storedManifestBytes = manifestBytes.copyOf()
    override val packId: String get() = manifest.packId
    override val resourceReferences: List<ScenePackAssetReference> =
        Collections.unmodifiableList(resourceReferences.toList())
    override val schemaVersion: Int get() = 2

    val manifestBytes: ByteArray
        get() = storedManifestBytes.copyOf()

    override fun equals(other: Any?): Boolean = other is PersistedScenePackRecordV3 &&
        manifest == other.manifest && storedManifestBytes.contentEquals(other.storedManifestBytes) &&
        contentIdentity == other.contentIdentity && registration == other.registration &&
        resourceReferences == other.resourceReferences

    override fun hashCode(): Int {
        var result = manifest.hashCode()
        result = 31 * result + storedManifestBytes.contentHashCode()
        result = 31 * result + contentIdentity.hashCode()
        result = 31 * result + registration.hashCode()
        result = 31 * result + resourceReferences.hashCode()
        return result
    }
}

private data class CurrentGenerationPointer(
    val generationId: String,
    val recordFileName: String,
)

internal object ScenePackInstallRecordCodec {
    private const val MAGIC = 0x4f583537 // OX57
    private const val V2_SCHEMA_VERSION = 1
    private const val V3_SCHEMA_VERSION = 2
    private const val COMPATIBLE = 1

    fun encodedSize(record: PersistedScenePackRecord): Long? = when (record) {
        is PersistedScenePackRecordV2 -> encodedSizeV2(record)
        is PersistedScenePackRecordV3 -> encodedSizeV3(record)
    }

    private fun encodedSizeV2(record: PersistedScenePackRecordV2): Long? {
        var size = 8L // magic and schema version
        size = addStringSize(size, record.manifest.packId) ?: return null
        size += 4L
        size = addStringSize(size, record.manifest.worldDefinitionRef) ?: return null
        size += 12L // engine compatibility, renderer policy version, capability count
        record.manifest.requiredCapabilities.forEach { size = addStringSize(size, it) ?: return null }
        size = addStringSize(size, record.manifest.assetReference.refId) ?: return null
        size = addStringSize(size, record.manifest.assetReference.path) ?: return null
        size = addStringSize(size, record.manifest.assetReference.mediaType) ?: return null
        size = addStringSize(size, record.manifest.assetReference.sha256) ?: return null
        size = addStringSize(size, record.contentIdentity) ?: return null
        size = addStringSize(size, record.registration.displayName) ?: return null
        size = addStringSize(size, record.registration.version.value) ?: return null
        size += 1L // compatibility disposition
        return size.takeIf { it <= ScenePackInstallLimits.MAX_RECORD_BYTES }
    }

    private fun encodedSizeV3(record: PersistedScenePackRecordV3): Long? {
        if (record.manifestBytes.size > ScenePackManifestDecoder.MAX_MANIFEST_BYTES ||
            record.resourceReferences.size != record.manifest.expectedInstalledResourceCount() ||
            record.resourceReferences != record.manifest.assetReferences ||
            !CONTENT_IDENTITY.matches(record.contentIdentity) || record.registration.packId != record.packId ||
            record.registration.displayName.isEmpty() ||
            record.registration.compatibility != AppOwnedThemeCompatibility.COMPATIBLE
        ) return null
        var size = 8L + 4L + record.manifestBytes.size + 1L + 4L // header, manifest bytes, disposition, reference count
        size = addStringSize(size, record.contentIdentity) ?: return null
        size = addStringSize(size, record.registration.displayName) ?: return null
        size = addStringSize(size, record.registration.version.value) ?: return null
        record.resourceReferences.forEach { reference ->
            size = addStringSize(size, reference.refId) ?: return null
            size = addStringSize(size, reference.path) ?: return null
            size = addStringSize(size, reference.mediaType) ?: return null
            size = addStringSize(size, reference.sha256) ?: return null
        }
        return size.takeIf { it <= ScenePackInstallLimits.MAX_V3_RECORD_BYTES }
    }

    fun write(output: DataOutputStream, record: PersistedScenePackRecord) {
        when (record) {
            is PersistedScenePackRecordV2 -> writeV2(output, record)
            is PersistedScenePackRecordV3 -> writeV3(output, record)
        }
    }

    private fun writeV2(output: DataOutputStream, record: PersistedScenePackRecordV2) {
        output.writeInt(MAGIC)
        output.writeInt(V2_SCHEMA_VERSION)
        output.writeUTF(record.manifest.packId)
        output.writeInt(record.manifest.manifestVersion)
        output.writeUTF(record.manifest.worldDefinitionRef)
        output.writeInt(record.manifest.engineCompatibility)
        output.writeInt(record.manifest.rendererPolicyVersion)
        output.writeInt(record.manifest.requiredCapabilities.size)
        record.manifest.requiredCapabilities.forEach(output::writeUTF)
        output.writeUTF(record.manifest.assetReference.refId)
        output.writeUTF(record.manifest.assetReference.path)
        output.writeUTF(record.manifest.assetReference.mediaType)
        output.writeUTF(record.manifest.assetReference.sha256)
        output.writeUTF(record.contentIdentity)
        output.writeUTF(record.registration.displayName)
        output.writeUTF(record.registration.version.value)
        output.writeByte(COMPATIBLE)
    }

    private fun writeV3(output: DataOutputStream, record: PersistedScenePackRecordV3) {
        if (encodedSizeV3(record) == null) throw IOException("V3 install record exceeds its format or byte limit")
        output.writeInt(MAGIC)
        output.writeInt(V3_SCHEMA_VERSION)
        val exactManifestBytes = record.manifestBytes
        output.writeInt(exactManifestBytes.size)
        output.write(exactManifestBytes)
        output.writeUTF(record.contentIdentity)
        output.writeUTF(record.registration.displayName)
        output.writeUTF(record.registration.version.value)
        output.writeByte(COMPATIBLE)
        output.writeInt(record.resourceReferences.size)
        record.resourceReferences.forEach { reference ->
            output.writeUTF(reference.refId)
            output.writeUTF(reference.path)
            output.writeUTF(reference.mediaType)
            output.writeUTF(reference.sha256)
        }
    }

    fun decode(bytes: ByteArray): PersistedScenePackRecord? = try {
        DataInputStream(bytes.inputStream()).use { input ->
            if (input.readInt() != MAGIC) return null
            when (input.readInt()) {
                V2_SCHEMA_VERSION -> decodeV2(input)
                V3_SCHEMA_VERSION -> decodeV3(input)
                else -> null
            }
        }
    } catch (_: Exception) {
        null
    }

    private fun decodeV2(input: DataInputStream): PersistedScenePackRecordV2? {
            val packId = input.readUTF()
            val manifestVersion = input.readInt()
            val worldDefinitionRef = input.readUTF()
            val engineCompatibility = input.readInt()
            val rendererPolicyVersion = input.readInt()
            val capabilityCount = input.readInt()
            if (capabilityCount !in 0..16) return null
            val capabilities = List(capabilityCount) { input.readUTF() }
            val reference = ScenePackAssetReference(
                refId = input.readUTF(),
                path = input.readUTF(),
                mediaType = input.readUTF(),
                sha256 = input.readUTF(),
            )
            val contentIdentity = input.readUTF()
            val displayName = input.readUTF()
            val version = input.readUTF()
            val compatibility = input.readUnsignedByte()
            if (compatibility != COMPATIBLE || input.read() != -1) return null
            val manifest = ScenePackManifest(
                packId = packId,
                manifestVersion = manifestVersion,
                worldDefinitionRef = worldDefinitionRef,
                engineCompatibility = engineCompatibility,
                rendererPolicyVersion = rendererPolicyVersion,
                requiredCapabilities = capabilities,
                assetReference = reference,
            )
            return PersistedScenePackRecordV2(
                manifest = manifest,
                contentIdentity = contentIdentity,
                registration = AppOwnedThemeRegistration(
                    packId = packId,
                    version = InstalledThemeVersion(version),
                    displayName = displayName,
                    compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
                ),
            )
    }

    private fun decodeV3(input: DataInputStream): PersistedScenePackRecordV3? {
        val manifestBytesLength = input.readInt()
        if (manifestBytesLength !in 1..ScenePackManifestDecoder.MAX_MANIFEST_BYTES) return null
        val manifestBytes = ByteArray(manifestBytesLength)
        input.readFully(manifestBytes)
        val contentIdentity = input.readUTF()
        val displayName = input.readUTF()
        val version = input.readUTF()
        if (displayName.isEmpty() || input.readUnsignedByte() != COMPATIBLE) return null
        val referenceCount = input.readInt()
        if (referenceCount !in setOf(4, 6, 7)) return null
        val references = List(referenceCount) {
            ScenePackAssetReference(
                refId = input.readUTF(),
                path = input.readUTF(),
                mediaType = input.readUTF(),
                sha256 = input.readUTF(),
            )
        }
        if (input.read() != -1 || !CONTENT_IDENTITY.matches(contentIdentity)) return null
        val manifest = when (val decoded = ScenePackManifestDecoder.decode(ByteArrayInputStream(manifestBytes))) {
            is ScenePackManifestDecodeResult.AcceptedV3 -> decoded.manifest
            is ScenePackManifestDecodeResult.AcceptedV4 -> decoded.manifest
            is ScenePackManifestDecodeResult.AcceptedV5 -> decoded.manifest
            is ScenePackManifestDecodeResult.AcceptedV6 -> decoded.manifest
            else -> return null
        }
        if (manifest.assetReferences != references) return null
        val registration = AppOwnedThemeRegistration(
            packId = manifest.packId,
            version = InstalledThemeVersion(version),
            displayName = displayName,
            compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
        )
        val record = PersistedScenePackRecordV3(
            manifest = manifest,
            manifestBytes = manifestBytes,
            contentIdentity = contentIdentity,
            registration = registration,
            resourceReferences = references,
        )
        if (encodedSizeV3(record) == null) return null
        return record
    }

    private fun addStringSize(current: Long, value: String): Long? {
        val length = modifiedUtfLength(value) ?: return null
        val updated = current + 2L + length
        return updated.takeIf { it <= ScenePackInstallLimits.MAX_RECORD_BYTES }
    }

    private fun modifiedUtfLength(value: String): Long? {
        var size = 0L
        value.forEach { char ->
            size += when {
                char.code in 0x0001..0x007f -> 1L
                char.code <= 0x07ff -> 2L
                else -> 3L
            }
            if (size > ScenePackInstallLimits.MAX_RECORD_BYTES) return null
        }
        return size
    }

    private val CONTENT_IDENTITY = Regex("sha256:[0-9a-f]{64}")
}

private object CurrentGenerationPointerCodec {
    private const val MAGIC = 0x4f583537 // OX57
    private const val SCHEMA_VERSION = 1

    fun write(output: DataOutputStream, pointer: CurrentGenerationPointer) {
        output.writeInt(MAGIC)
        output.writeInt(SCHEMA_VERSION)
        output.writeUTF(pointer.generationId)
        output.writeUTF(pointer.recordFileName)
    }

    fun decode(bytes: ByteArray): CurrentGenerationPointer {
        DataInputStream(bytes.inputStream()).use { input ->
            if (input.readInt() != MAGIC || input.readInt() != SCHEMA_VERSION) throw IOException("Unsupported current-generation pointer")
            val generationId = input.readUTF()
            val recordFileName = input.readUTF()
            if (input.read() != -1 || !Regex("g-[a-f0-9]{32}").matches(generationId) ||
                !Regex("install-[a-f0-9]{32}\\.bin").matches(recordFileName)
            ) {
                throw IOException("Invalid current-generation pointer")
            }
            return CurrentGenerationPointer(generationId, recordFileName)
        }
    }
}

private fun assetPathConflictsWithRecord(assetPath: String, recordFileName: String): Boolean =
    assetPath == recordFileName || assetPath.startsWith("$recordFileName/") || recordFileName.startsWith("$assetPath/")

private fun ByteArray.toHex(): String = joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
