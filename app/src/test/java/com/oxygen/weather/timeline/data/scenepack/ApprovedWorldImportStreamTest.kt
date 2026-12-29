package com.oxygen.weather.timeline.data.scenepack

import android.net.Uri
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException

class ApprovedWorldImportStreamTest {
    @Rule @JvmField val temporaryFolder = TemporaryFolder()

    @Test
    fun exactApprovedArchiveIsHashedBeforeInstallerAndBecomesEligibleAfterVerification() = runBlocking {
        val archive = fixtureArchive()
        val appFiles = temporaryFolder.newFolder("accepted-app-files")
        val tempFiles = temporaryFolder.newFolder("accepted-import-tmp")
        val service = ApprovedWorldReleaseService(
            filesDirectory = appFiles,
            temporaryDirectory = tempFiles,
            openContentUri = { _: Uri -> error("URI provider must not be called in this test") },
        )

        assertTrue(service.importApprovedInput { FileInputStream(archive) })
        service.awaitImportCompletion()

        val state = service.state.value
        assertTrue("$state", state.importResult?.accepted == true)
        assertEquals(APPROVED_RELEASE_FIXTURE.packId, state.importResult?.packId)
        assertEquals(APPROVED_RELEASE_FIXTURE.contentIdentity, state.importResult?.contentIdentity)
        val entry = state.catalogEntries.single { it.id.value == APPROVED_RELEASE_FIXTURE.packId }
        assertEquals(APPROVED_RELEASE_FIXTURE.displayName, entry.displayName)
        assertEquals(APPROVED_RELEASE_FIXTURE.version, entry.version?.value)
        assertEquals(InstalledThemeValidity.COMPATIBLE, entry.validity)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())
    }

    @Test
    fun alteredHashAndArchiveOverTheInclusiveCapNeverEnterInstallerAndCleanTemporaryFiles() = runBlocking {
        val appFiles = temporaryFolder.newFolder("rejected-app-files")
        val tempFiles = temporaryFolder.newFolder("rejected-import-tmp")
        val installer = CountingInstaller()
        val service = service(appFiles, tempFiles, installer)
        val altered = fixtureArchive().readBytes().also { bytes -> bytes[bytes.lastIndex] = (bytes.last().toInt() xor 0x01).toByte() }

        service.importApprovedInput { ByteArrayInputStream(altered) }
        service.awaitImportCompletion()

        assertFalse(service.state.value.importResult?.accepted ?: true)
        assertEquals(0, installer.installCalls)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())

        val oversized = ByteArray((ApprovedWorldReleaseService.APPROVED_ARCHIVE_MAX_BYTES + 1L).toInt())
        service.importApprovedInput { ByteArrayInputStream(oversized) }
        service.awaitImportCompletion()

        assertTrue(service.state.value.importResult?.reason?.contains("size limit") == true)
        assertEquals(0, installer.installCalls)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())
    }

    @Test
    fun exactlyAtCapIsNotRejectedAsOversized() = runBlocking {
        val appFiles = temporaryFolder.newFolder("at-cap-app-files")
        val tempFiles = temporaryFolder.newFolder("at-cap-import-tmp")
        val installer = CountingInstaller()
        val service = service(appFiles, tempFiles, installer)
        val atLimit = ByteArray(ApprovedWorldReleaseService.APPROVED_ARCHIVE_MAX_BYTES.toInt())

        service.importApprovedInput { ByteArrayInputStream(atLimit) }
        service.awaitImportCompletion()

        assertTrue(service.state.value.importResult?.reason?.contains("size limit") == false)
        assertEquals(0, installer.installCalls)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())
    }

    @Test
    fun cancellationAndProviderFailureCloseStreamRemoveTemporaryFileAndSkipInstaller() = runBlocking {
        val appFiles = temporaryFolder.newFolder("stream-failure-app-files")
        val tempFiles = temporaryFolder.newFolder("stream-failure-import-tmp")
        val installer = CountingInstaller()
        val service = service(appFiles, tempFiles, installer)
        var cancelledStreamClosed = false
        val cancelledStream = object : InputStream() {
            private var reads = 0
            override fun read(): Int {
                if (reads++ > 64) throw CancellationException("test cancellation")
                return 0x31
            }
            override fun close() { cancelledStreamClosed = true }
        }

        service.importApprovedInput { cancelledStream }
        service.awaitImportCompletion()
        assertTrue(cancelledStreamClosed)
        assertEquals(0, installer.installCalls)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())

        var failedStreamClosed = false
        val failedStream = object : InputStream() {
            private var reads = 0
            override fun read(): Int {
                if (reads++ > 64) throw IOException("provider read failed")
                return 0x31
            }
            override fun close() { failedStreamClosed = true }
        }
        service.importApprovedInput { failedStream }
        service.awaitImportCompletion()
        assertTrue(failedStreamClosed)
        assertEquals(0, installer.installCalls)
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())
    }

    @Test
    fun recreatedObserversShareAnAcceptedImportAndStorageOperationsStaySerialized() = runBlocking {
        val appFiles = temporaryFolder.newFolder("serialized-app-files")
        val tempFiles = temporaryFolder.newFolder("serialized-import-tmp")
        val enteredInstall = CountDownLatch(1)
        val releaseInstall = CountDownLatch(1)
        val installer = CountingInstaller(
            onInstall = {
                enteredInstall.countDown()
                assertTrue(releaseInstall.await(3, TimeUnit.SECONDS))
            },
        )
        val service = service(appFiles, tempFiles, installer)
        val firstObserver = service.state
        val recreatedObserver = service.state
        val archive = fixtureArchive()

        assertTrue(service.importApprovedInput { FileInputStream(archive) })
        assertTrue(enteredInstall.await(3, TimeUnit.SECONDS))
        assertSame(firstObserver, recreatedObserver)
        assertTrue(recreatedObserver.value.importInProgress)
        assertFalse(service.importApprovedInput { FileInputStream(archive) })

        val query = launch(Dispatchers.Default) { service.queryEligibleCatalog() }
        delay(80)
        assertFalse("query must wait behind the synchronous installer", query.isCompleted)
        assertEquals(1, installer.maximumConcurrentStorageCalls.get())
        releaseInstall.countDown()
        service.awaitImportCompletion()
        query.join()
        assertTrue(service.state.value.importResult?.accepted == true)
        assertEquals(1, installer.maximumConcurrentStorageCalls.get())
    }

    @Test
    fun abandonedGatewayTemporaryFilesAreRemovedBeforeNewStorageWork() = runBlocking {
        val appFiles = temporaryFolder.newFolder("restart-app-files")
        val tempFiles = temporaryFolder.newFolder("restart-import-tmp")
        val abandoned = File(tempFiles, "approved-world-abandoned.zip").apply { writeBytes(byteArrayOf(1, 2, 3)) }
        val service = service(appFiles, tempFiles, CountingInstaller())

        service.queryEligibleCatalog()

        assertFalse(abandoned.exists())
        assertTrue(tempFiles.listFiles().orEmpty().isEmpty())
    }

    private fun service(
        appFiles: File,
        tempFiles: File,
        installer: ApprovedWorldReleaseInstaller,
    ) = ApprovedWorldReleaseService(
        filesDirectory = appFiles,
        temporaryDirectory = tempFiles,
        openContentUri = { _: Uri -> error("URI provider must not be called in this test") },
        installer = installer,
    )

    private fun fixtureArchive(): File {
        var directory = File(System.getProperty("user.dir")).absoluteFile
        repeat(8) {
            val candidate = File(directory, ".codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip")
            if (candidate.isFile) return candidate
            directory = directory.parentFile ?: return@repeat
        }
        throw AssertionError("PACK.5 checked-in fixture archive was not found")
    }

    private class CountingInstaller(
        private val onInstall: () -> Unit = {},
    ) : ApprovedWorldReleaseInstaller {
        var installCalls = 0
        private val activeStorageCalls = AtomicInteger()
        val maximumConcurrentStorageCalls = AtomicInteger()
        private var registration: AppOwnedThemeRegistration? = null

        private inline fun <T> storage(block: () -> T): T {
            val now = activeStorageCalls.incrementAndGet()
            maximumConcurrentStorageCalls.updateAndGet { maxOf(it, now) }
            return try { block() } finally { activeStorageCalls.decrementAndGet() }
        }

        override fun install(archiveFile: File, displayName: String, version: String): ScenePackInstallResult = storage {
            installCalls++
            onInstall()
            registration = AppOwnedThemeRegistration(
                packId = APPROVED_RELEASE_FIXTURE.packId,
                version = InstalledThemeVersion(version),
                displayName = displayName,
                compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
            )
            ScenePackInstallResult(
                outcome = ScenePackInstallOutcome.INSTALLED,
                packId = APPROVED_RELEASE_FIXTURE.packId,
                contentIdentity = APPROVED_RELEASE_FIXTURE.contentIdentity,
            )
        }

        override fun queryCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> = storage {
            InstalledThemeCatalog.query(bundledFreeMetadata, listOfNotNull(registration))
        }

        override fun restoreCatalog(bundledFreeMetadata: BundledFreeThemeMetadata): List<InstalledThemeCatalogEntry> = storage {
            InstalledThemeCatalog.query(bundledFreeMetadata, listOfNotNull(registration))
        }

        override fun resolveCurrentGenerationV3(entry: InstalledThemeCatalogEntry): ScenePackCurrentGenerationV3? = storage { null }
    }
}
