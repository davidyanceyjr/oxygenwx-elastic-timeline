package com.oxygen.weather.timeline.data.scenepack

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.security.MessageDigest
import java.util.concurrent.atomic.AtomicBoolean

internal data class ApprovedWorldReleaseState(
    val initialized: Boolean = false,
    val importInProgress: Boolean = false,
    val importMessage: String? = null,
    val importResult: ApprovedWorldImportResult? = null,
    val importSequence: Long = 0L,
    val catalogEntries: List<InstalledThemeCatalogEntry> =
        InstalledThemeCatalog.query(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA, emptyList()),
    val catalogRevision: Long = 0L,
)

internal data class ApprovedWorldImportResult(
    val accepted: Boolean,
    val packId: String? = null,
    val contentIdentity: String? = null,
    val reason: String? = null,
)

/** Process-owned local import boundary for the one owner-approved release fixture. */
internal class ApprovedWorldReleaseGateway private constructor(context: Context) {
    private val appContext = context.applicationContext
    private val service = ApprovedWorldReleaseService(
        filesDirectory = appContext.filesDir,
        temporaryDirectory = File(appContext.cacheDir, "approved-world-imports"),
        openContentUri = { uri -> appContext.contentResolver.openInputStream(uri) },
    )

    val state: StateFlow<ApprovedWorldReleaseState> get() = service.state

    fun restoreEligibleCatalog() = service.restoreEligibleCatalog()

    suspend fun queryEligibleCatalog(): List<InstalledThemeCatalogEntry> = service.queryEligibleCatalog()

    suspend fun resolveEligibleV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? =
        service.resolveEligibleV3(entry)

    suspend fun resolveEligibleMultiPlane(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationMultiPlane? =
        service.resolveEligibleMultiPlane(entry)

    /** Keeps storage exclusion until [publishOrReject] has completed its UI handoff. */
    suspend fun <T> withEligibleV3Transaction(
        entry: InstalledThemeCatalogEntry,
        publishOrReject: suspend (ScenePackCurrentGenerationV3?) -> T,
    ): T = service.withEligibleV3Transaction(entry, publishOrReject)

    suspend fun <T> withEligibleMultiPlaneTransaction(
        entry: InstalledThemeCatalogEntry,
        publishOrReject: suspend (ScenePackCurrentGenerationMultiPlane?) -> T,
    ): T = service.withEligibleMultiPlaneTransaction(entry, publishOrReject)

    fun importApproved(contentUri: Uri): Boolean = service.importApproved(contentUri)

    companion object {
        @Volatile private var processInstance: ApprovedWorldReleaseGateway? = null

        fun process(context: Context): ApprovedWorldReleaseGateway = processInstance ?: synchronized(this) {
            processInstance ?: ApprovedWorldReleaseGateway(context).also { processInstance = it }
        }
    }
}

/** Storage and stream behavior kept injectable so the release boundary can be tested without UI. */
internal class ApprovedWorldReleaseService(
    private val filesDirectory: File,
    private val temporaryDirectory: File,
    private val openContentUri: (Uri) -> InputStream?,
    private val installer: ApprovedWorldReleaseInstaller = ScenePackReleaseInstaller(ScenePackInstaller(filesDirectory)),
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
) {
    private val storageMutex = Mutex()
    private val initialized = kotlinx.coroutines.CompletableDeferred<Unit>()
    private val importActive = AtomicBoolean(false)
    private var importJob: Job? = null
    private val mutableState = MutableStateFlow(ApprovedWorldReleaseState())
    val state: StateFlow<ApprovedWorldReleaseState> = mutableState.asStateFlow()

    init {
        scope.launch(Dispatchers.IO) {
            try {
                clearAbandonedTemporaryFiles()
            } finally {
                initialized.complete(Unit)
            }
        }
    }

    fun restoreEligibleCatalog(): Job = scope.launch {
            initialized.await()
            storageMutex.withLock {
                val entries = withContext(Dispatchers.IO) { restoreEligibleCatalogUnlocked() }
                mutableState.value = mutableState.value.copy(
                    initialized = true,
                    catalogEntries = entries,
                    catalogRevision = mutableState.value.catalogRevision + 1L,
                )
            }
    }

    internal suspend fun awaitImportCompletion() {
        initialized.await()
        importJob?.join()
    }

    suspend fun queryEligibleCatalog(): List<InstalledThemeCatalogEntry> {
        initialized.await()
        return storageMutex.withLock {
            withContext(Dispatchers.IO) { eligibleEntries(installer.queryCatalog(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA)) }
        }
    }

    suspend fun resolveEligibleV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? {
        initialized.await()
        return storageMutex.withLock {
            withContext(Dispatchers.IO) { resolveEligibleV3Unlocked(entry) }
        }
    }

    suspend fun <T> withEligibleV3Transaction(
        entry: InstalledThemeCatalogEntry,
        publishOrReject: suspend (ScenePackCurrentGenerationV3?) -> T,
    ): T {
        initialized.await()
        return storageMutex.withLock {
            val generation = withContext(Dispatchers.IO) { resolveEligibleV3Unlocked(entry) }
            publishOrReject(generation)
        }
    }

    fun importApproved(contentUri: Uri): Boolean = importApprovedInput { openContentUri(contentUri) }

    internal fun importApprovedInput(openInput: () -> InputStream?): Boolean {
        if (!importActive.compareAndSet(false, true)) return false
        mutableState.value = mutableState.value.copy(
            importInProgress = true,
            importMessage = "Importing approved world…",
            importResult = null,
        )
        importJob = scope.launch {
            var result: ApprovedWorldImportResult
            try {
                initialized.await()
                result = storageMutex.withLock {
                    withContext(Dispatchers.IO) { importApprovedUnlocked(openInput) }
                }
                if (result.accepted) {
                    val entries = storageMutex.withLock {
                        withContext(Dispatchers.IO) { restoreEligibleCatalogUnlocked() }
                    }
                    mutableState.value = mutableState.value.copy(
                        catalogEntries = entries,
                        catalogRevision = mutableState.value.catalogRevision + 1L,
                    )
                }
            } catch (cancelled: CancellationException) {
                result = ApprovedWorldImportResult(false, reason = "Import cancelled before installation")
            } catch (failure: Exception) {
                result = ApprovedWorldImportResult(
                    accepted = false,
                    reason = failure.message ?: failure::class.java.simpleName,
                )
            } finally {
                importActive.set(false)
            }
            mutableState.value = mutableState.value.copy(
                initialized = true,
                importInProgress = false,
                importMessage = if (result.accepted) "Approved world imported. Select it to activate."
                    else "Import rejected: ${result.reason ?: "archive unavailable"}",
                importResult = result,
                importSequence = mutableState.value.importSequence + 1L,
            )
        }
        return true
    }

    private suspend fun importApprovedUnlocked(openInput: () -> InputStream?): ApprovedWorldImportResult {
        if (!temporaryDirectory.exists() && !temporaryDirectory.mkdirs()) {
            return ApprovedWorldImportResult(false, reason = "Could not create private import storage")
        }
        val temporaryFile = File.createTempFile("approved-world-", ".zip", temporaryDirectory)
        try {
            val digest = MessageDigest.getInstance("SHA-256")
            var copied = 0L
            val input = openInput()
                ?: return ApprovedWorldImportResult(false, reason = "The selected document could not be opened")
            input.use { source ->
                FileOutputStream(temporaryFile).use { output ->
                    val buffer = ByteArray(32 * 1024)
                    while (true) {
                        currentCoroutineContext().ensureActive()
                        val count = source.read(buffer)
                        if (count < 0) break
                        if (count == 0) continue
                        copied += count
                        if (copied > APPROVED_ARCHIVE_MAX_BYTES) {
                            return ApprovedWorldImportResult(false, reason = "Archive exceeds the approved size limit")
                        }
                        digest.update(buffer, 0, count)
                        output.write(buffer, 0, count)
                    }
                    output.flush()
                }
            }
            val archiveIdentity = digest.digest().toLowerHex()
            val fixture = APPROVED_RELEASE_FIXTURES.firstOrNull { it.archiveSha256 == archiveIdentity }
            if (copied == 0L || fixture == null) {
                return ApprovedWorldImportResult(false, reason = "Archive SHA-256 does not match the approved fixture")
            }

            // Installation is synchronous and deliberately completes once entered, independent of an Activity.
            currentCoroutineContext().ensureActive()
            val installed = withContext(NonCancellable + Dispatchers.IO) {
                installer.install(
                    archiveFile = temporaryFile,
                    displayName = fixture.displayName,
                    version = fixture.version,
                )
            }
            if (installed.outcome != ScenePackInstallOutcome.INSTALLED ||
                installed.packId != fixture.packId ||
                installed.contentIdentity != fixture.contentIdentity
            ) return ApprovedWorldImportResult(
                accepted = false,
                packId = installed.packId,
                contentIdentity = installed.contentIdentity,
                reason = installed.reason ?: "Installer did not register the approved fixture",
            )
            return ApprovedWorldImportResult(
                accepted = true,
                packId = installed.packId,
                contentIdentity = installed.contentIdentity,
            )
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            return ApprovedWorldImportResult(
                accepted = false,
                reason = failure.message ?: failure::class.java.simpleName,
            )
        } finally {
            temporaryFile.delete()
        }
    }

    private fun restoreEligibleCatalogUnlocked(): List<InstalledThemeCatalogEntry> = eligibleEntries(
        installer.restoreCatalog(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA),
    )

    private fun eligibleEntries(entries: List<InstalledThemeCatalogEntry>): List<InstalledThemeCatalogEntry> =
        entries.filter { entry ->
            entry.origin == InstalledThemeOrigin.APP_OWNED &&
                approvedFixtureFor(entry) != null &&
                entry.validity == InstalledThemeValidity.COMPATIBLE &&
                resolveEligibleMultiPlaneUnlocked(entry) != null
        } + entries.filter { it.origin != InstalledThemeOrigin.APP_OWNED }

    private fun approvedFixtureFor(entry: InstalledThemeCatalogEntry): ApprovedReleaseFixture? =
        APPROVED_RELEASE_FIXTURES.firstOrNull { fixture ->
            entry.id.value == fixture.packId && entry.displayName == fixture.displayName &&
                entry.version?.value == fixture.version
        }

    private fun resolveEligibleV3Unlocked(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? {
        val generation = resolveEligibleMultiPlaneUnlocked(entry) ?: return null
        val manifest = generation.manifest as? ScenePackManifestV3 ?: return null
        return ScenePackCurrentGenerationV3(
            registration = generation.registration,
            manifest = manifest,
            manifestBytes = generation.manifestBytes,
            contentIdentity = generation.contentIdentity,
            resourcesByPath = generation.resourcesByPath,
        )
    }

    suspend fun resolveEligibleMultiPlane(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationMultiPlane? {
        initialized.await()
        return storageMutex.withLock {
            withContext(Dispatchers.IO) { resolveEligibleMultiPlaneUnlocked(entry) }
        }
    }

    suspend fun <T> withEligibleMultiPlaneTransaction(
        entry: InstalledThemeCatalogEntry,
        publishOrReject: suspend (ScenePackCurrentGenerationMultiPlane?) -> T,
    ): T {
        initialized.await()
        return storageMutex.withLock {
            val generation = withContext(Dispatchers.IO) { resolveEligibleMultiPlaneUnlocked(entry) }
            publishOrReject(generation)
        }
    }

    private fun resolveEligibleMultiPlaneUnlocked(
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGenerationMultiPlane? {
        val fixture = approvedFixtureFor(entry) ?: return null
        if (entry.origin != InstalledThemeOrigin.APP_OWNED || entry.validity != InstalledThemeValidity.COMPATIBLE) return null
        val generation = installer.resolveCurrentGenerationMultiPlane(entry) ?: return null
        val registration = generation.registration
        val manifest = generation.manifest
        if (registration.packId != fixture.packId ||
            registration.displayName != fixture.displayName ||
            registration.version.value != fixture.version ||
            registration.compatibility != AppOwnedThemeCompatibility.COMPATIBLE ||
            registration.availability != AppOwnedThemeAvailability.ENABLED ||
            generation.contentIdentity != fixture.contentIdentity ||
            manifest.packId != fixture.packId ||
            manifest.manifestVersion != fixture.manifestVersion ||
            manifest.rendererPolicyVersion != fixture.rendererPolicyVersion ||
            manifest.engineCompatibility != fixture.engineCompatibility
        ) return null
        return generation
    }

    private fun clearAbandonedTemporaryFiles() {
        if (!temporaryDirectory.exists()) return
        temporaryDirectory.listFiles().orEmpty().forEach { file -> file.deleteRecursively() }
        temporaryDirectory.delete()
    }

    internal companion object {
        const val APPROVED_ARCHIVE_MAX_BYTES = 8_429_568L
    }
}

internal interface ApprovedWorldReleaseInstaller {
    fun install(archiveFile: File, displayName: String, version: String): ScenePackInstallResult
    fun queryCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry>
    fun restoreCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry>
    fun resolveCurrentGenerationV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3?
    fun resolveCurrentGenerationMultiPlane(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationMultiPlane? =
        resolveCurrentGenerationV3(entry)?.let { generation ->
            ScenePackCurrentGenerationMultiPlane(
                registration = generation.registration,
                manifest = generation.manifest,
                manifestBytes = generation.manifestBytes,
                contentIdentity = generation.contentIdentity,
                resourcesByPath = generation.resourcesByPath,
            )
        }
}

private class ScenePackReleaseInstaller(
    private val installer: ScenePackInstaller,
) : ApprovedWorldReleaseInstaller {
    override fun install(archiveFile: File, displayName: String, version: String): ScenePackInstallResult =
        installer.install(archiveFile, displayName, version)

    override fun queryCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> =
        installer.queryCatalog(bundledFreeMetadata)

    override fun restoreCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> =
        installer.restoreCatalog(bundledFreeMetadata)

    override fun resolveCurrentGenerationV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? =
        installer.resolveCurrentGenerationV3(entry)

    override fun resolveCurrentGenerationMultiPlane(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationMultiPlane? =
        installer.resolveCurrentGenerationMultiPlane(entry)
}

internal data class ApprovedReleaseFixture(
    val packId: String,
    val archiveSha256: String,
    val contentIdentity: String,
    val displayName: String,
    val version: String,
    val manifestVersion: Int,
    val rendererPolicyVersion: Int,
    val engineCompatibility: Int,
)

internal val APPROVED_RELEASE_FIXTURE = ApprovedReleaseFixture(
    packId = "registered-park-fixture-v3",
    archiveSha256 = "e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075",
    contentIdentity = "sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e",
    displayName = "Registered Park Fixture v3",
    version = "pack5-accepted-v1",
    manifestVersion = 3,
    rendererPolicyVersion = 2,
    engineCompatibility = 1,
)

internal val APPROVED_RELEASE_FIXTURES = listOf(
    APPROVED_RELEASE_FIXTURE,
    ApprovedReleaseFixture(
        packId = "registered-park-sconce-anchor-v4",
        archiveSha256 = "23236887a84cdafae1962949858af67c9085ff24db05cc4b534f555624cd106e",
        contentIdentity = "sha256:b307a66597a3551ce13f1ded37b153f7ed11dfd195f9fb4ce34ca4bd76e48e2e",
        displayName = "Registered Park Sconce Anchor v4",
        version = "pack1-anchor-v1",
        manifestVersion = 4,
        rendererPolicyVersion = 3,
        engineCompatibility = 1,
    ),
    ApprovedReleaseFixture(
        packId = "registered-park-wind-debris-v5",
        archiveSha256 = "f3c4ab8b4634995d9019e0e39cc7d59bc0e11bd197a7f11d784199c83c956a2b",
        contentIdentity = "sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203",
        displayName = "Registered Park Wind Debris v5",
        version = "obj2-debris-v1",
        manifestVersion = 5,
        rendererPolicyVersion = 4,
        engineCompatibility = 1,
    ),
)

private fun ByteArray.toLowerHex(): String = joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
