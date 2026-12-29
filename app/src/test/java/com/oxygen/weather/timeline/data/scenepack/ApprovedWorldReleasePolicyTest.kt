package com.oxygen.weather.timeline.data.scenepack

import android.net.Uri
import java.io.File
import java.io.FileInputStream
import java.nio.file.Files
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class ApprovedWorldReleasePolicyTest {
    @Rule @JvmField val temporaryFolder = TemporaryFolder()

    @Test
    fun restoreAndResolveAcceptOnlyTheAllowlistedCompatibleCurrentV3Generation() = runBlocking {
        val service = installedFixtureService("policy-trusted")
        val entry = service.state.value.catalogEntries.single { it.id.value == APPROVED_RELEASE_FIXTURE.packId }

        val generation = service.resolveEligibleV3(entry)
        assertNotNull(generation)
        assertEquals(APPROVED_RELEASE_FIXTURE.contentIdentity, generation?.contentIdentity)
        assertEquals(APPROVED_RELEASE_FIXTURE.manifestVersion, generation?.manifest?.manifestVersion)
        assertEquals(APPROVED_RELEASE_FIXTURE.rendererPolicyVersion, generation?.manifest?.rendererPolicyVersion)
        assertEquals(APPROVED_RELEASE_FIXTURE.engineCompatibility, generation?.manifest?.engineCompatibility)

        assertNull(service.resolveEligibleV3(entry.copy(displayName = "Caller supplied name")))
        assertNull(service.resolveEligibleV3(entry.copy(version = InstalledThemeVersion("different-version"))))
        assertNull(service.resolveEligibleV3(entry.copy(validity = InstalledThemeValidity.DISABLED)))
        assertNull(service.resolveEligibleV3(entry.copy(origin = InstalledThemeOrigin.BUNDLED_FREE)))
    }

    @Test
    fun damagedCurrentGenerationFailsClosedDuringQueryRestoreAndResolve() = runBlocking {
        val appFiles = temporaryFolder.newFolder("damaged-app-files")
        val tempFiles = temporaryFolder.newFolder("damaged-import-tmp")
        val service = service(appFiles, tempFiles)
        val archive = fixtureArchive()
        service.importApprovedInput { FileInputStream(archive) }
        service.awaitImportCompletion()
        val entry = service.state.value.catalogEntries.single { it.id.value == APPROVED_RELEASE_FIXTURE.packId }
        val generations = File(appFiles, "installed-scene-packs/${APPROVED_RELEASE_FIXTURE.packId}/generations")
        val generationDirectory = generations.listFiles()!!.single()
        val resource = generationDirectory.walkTopDown().first { it.isFile && it.extension == "png" }
        Files.write(resource.toPath(), byteArrayOf(0, 1, 2, 3))

        assertNull(service.resolveEligibleV3(entry))
        assertFalse(service.queryEligibleCatalog().any { it.id.value == APPROVED_RELEASE_FIXTURE.packId })
        service.restoreEligibleCatalog().join()
        assertFalse(service.state.value.catalogEntries.any { it.id.value == APPROVED_RELEASE_FIXTURE.packId })
    }

    @Test
    fun identicalReimportWaitsUntilResolveToPublicationTransactionReleases() = runBlocking {
        val appFiles = temporaryFolder.newFolder("transaction-app-files")
        val tempFiles = temporaryFolder.newFolder("transaction-import-tmp")
        val service = service(appFiles, tempFiles)
        val archive = fixtureArchive()
        service.importApprovedInput { FileInputStream(archive) }
        service.awaitImportCompletion()
        val entry = service.state.value.catalogEntries.single { it.id.value == APPROVED_RELEASE_FIXTURE.packId }
        val generations = File(appFiles, "installed-scene-packs/${APPROVED_RELEASE_FIXTURE.packId}/generations")
        val before = generations.listFiles()!!.single().name
        val resolved = CompletableDeferred<String>()
        val allowPublication = CompletableDeferred<Unit>()

        val selection = async(Dispatchers.Default) {
            service.withEligibleV3Transaction(entry) { generation ->
                assertNotNull(generation)
                resolved.complete(generations.listFiles()!!.single().name)
                allowPublication.await()
                generation?.contentIdentity
            }
        }
        val selectedGenerationName = withTimeout(3_000) { resolved.await() }
        assertEquals(before, selectedGenerationName)
        assertTrue(service.importApprovedInput { FileInputStream(archive) })

        kotlinx.coroutines.delay(100)
        assertEquals("installer must wait through the publication handoff", listOf(before), generations.listFiles()!!.map { it.name })
        allowPublication.complete(Unit)
        assertEquals(APPROVED_RELEASE_FIXTURE.contentIdentity, selection.await())
        service.awaitImportCompletion()

        val after = generations.listFiles()!!.single().name
        assertTrue("identical content still replaced the generation after publication", after != before)
        assertEquals(APPROVED_RELEASE_FIXTURE.contentIdentity,
            service.resolveEligibleV3(service.state.value.catalogEntries.single { it.id.value == APPROVED_RELEASE_FIXTURE.packId })
                ?.contentIdentity,
        )
    }

    private fun installedFixtureService(label: String) = runBlocking {
        val service = service(
            temporaryFolder.newFolder("$label-app-files"),
            temporaryFolder.newFolder("$label-import-tmp"),
        )
        service.importApprovedInput { FileInputStream(fixtureArchive()) }
        service.awaitImportCompletion()
        service
    }

    private fun service(appFiles: File, tempFiles: File) = ApprovedWorldReleaseService(
        filesDirectory = appFiles,
        temporaryDirectory = tempFiles,
        openContentUri = { _: Uri -> error("URI provider must not be called in this test") },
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
}
