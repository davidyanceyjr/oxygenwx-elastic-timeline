package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeAvailability
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeCompatibility
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeRegistration
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalog
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeVersion
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.yield
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class ReleaseWorldSelectionTest {
    @Test
    fun newestBundledChoiceReplacesQueuedInstalledChoiceAndInvalidatesItsRequest() {
        var sequence = 0L
        val requests = ReleaseWorldSelectionRequests { ++sequence }
        val installed = requests.submit(
            ReleaseWorldSelectionAction.Installed(entry("release-fixture"), ReleaseSelectionSource.SETTINGS),
        )
        val bundled = requests.submit(ReleaseWorldSelectionAction.Bundled(CatalogWorld.FIRST_CITY))

        assertFalse(requests.isCurrent(installed.requestId))
        assertTrue(requests.isCurrent(bundled.requestId))
        assertEquals(ReleaseWorldSelectionAction.Bundled(CatalogWorld.FIRST_CITY), requests.latest.value?.action)
        assertEquals(2L, bundled.requestId)
    }

    @Test
    fun unavailableStartupIdKeepsFallbackAndLaterImportRequiresExplicitSelection() {
        var savedPackId: String? = "release-fixture"
        val savedId = requireNotNull(savedPackId)
        val restoreGate = ReleaseStartupRestoreGate()
        val requests = ReleaseWorldSelectionRequests { 41L }

        assertNull(restoreGate.chooseOnce(savedId, emptyList()))
        val newlyImported = entry(savedId)
        assertNull("catalog refresh must not replay the saved key", restoreGate.chooseOnce(savedId, listOf(newlyImported)))
        assertNull(requests.latest.value)
        assertEquals(savedId, savedPackId)

        requests.submit(ReleaseWorldSelectionAction.Installed(newlyImported, ReleaseSelectionSource.SETTINGS))
        assertEquals(ReleaseSelectionSource.SETTINGS, (requests.latest.value?.action as ReleaseWorldSelectionAction.Installed).source)
    }

    @Test
    fun installedPublicationCommitsWorldThenPersistsSelectionAndRetainsPriorOwnerUntilDetach() {
        val events = mutableListOf<String>()
        val choice = CatalogWorldChoice<String>()
        val host = WorldPackHostOwnership<String>(events::add)
        val oldOwner = TestOwner()
        val oldRequest = host.beginRequest()!!
        assertTrue(host.publish(oldRequest, oldOwner, "old-scene", "old-pack", "old-identity"))
        val oldOwnerId = host.visible!!.ownerId
        choice.commitInstalledEntry(entry("old-pack"))

        val selectedEntry = entry("release-fixture")
        val selectedOwner = TestOwner()
        val selectedRequest = host.beginRequest()!!
        val committed = commitReleaseInstalledSelection(
            entry = selectedEntry,
            worldChoice = choice,
            publish = {
                events += "candidate-published"
                host.publish(selectedRequest, selectedOwner, "new-scene", selectedEntry.id.value, "new-identity")
            },
            persist = { persisted ->
                assertEquals(selectedEntry.id, choice.committed.installedTheme?.id)
                events += "preference-saved:${persisted.id.value}"
            },
        )

        assertTrue(committed)
        val publicationIndex = events.indexOf("candidate-published")
        val persistenceIndex = events.indexOf("preference-saved:release-fixture")
        assertTrue("candidate should publish before persistence", publicationIndex >= 0 && persistenceIndex > publicationIndex)
        assertSame(selectedOwner, host.visible?.candidate)
        assertEquals(oldOwnerId, host.retiringOwnerId)
        assertTrue(oldOwner.isOpen)
        host.drawNodeDetached(oldOwnerId)
        assertFalse(oldOwner.isOpen)
        assertTrue(selectedOwner.isOpen)
        assertTrue(events.any { it.contains("closed:detached:$oldOwnerId") })
    }

    @Test
    fun bundledWorldCommitsAndClearsKeyBeforeRetiringInstalledOwner() {
        val choice = CatalogWorldChoice<String>()
        choice.commitInstalledEntry(entry("release-fixture"))
        val events = mutableListOf<String>()

        commitReleaseBundledSelection(
            world = CatalogWorld.URBAN_PARK,
            worldChoice = choice,
            clearSavedPackId = {
                assertEquals(CatalogWorld.URBAN_PARK, choice.committed.world)
                events += "key-cleared"
            },
            retireVisibleOwner = {
                assertEquals(CatalogWorld.URBAN_PARK, choice.committed.world)
                events += "owner-retired"
            },
        )

        assertEquals(listOf("key-cleared", "owner-retired"), events)
        assertNull(choice.committed.installedTheme)
    }

    @Test
    fun recreatedHostWaitsForDepartingWorkerCleanupAndDrawDetachment() = runBlocking {
        val registry = ReleaseWorldHostRegistry()
        val oldHost = registry.registerHost()
        val oldWork = oldHost.beginWork()
        oldHost.setRetainedDrawOwnerCount(1)
        oldHost.markLeaving()
        val newHost = registry.registerHost()
        val waiting = async(Dispatchers.Default) { registry.awaitOtherHosts(newHost) }
        yield()

        assertFalse(waiting.isCompleted)
        oldWork.close()
        yield()
        assertFalse("draw owner still retains resources", waiting.isCompleted)
        oldHost.setRetainedDrawOwnerCount(0)
        withTimeout(2_000) { waiting.await() }
    }

    @Test
    fun cancellationWaitsForLoaderCleanupBeforeReleasingSelectionAdmission() = runBlocking {
        val workerEntered = CompletableDeferred<Unit>()
        val cleanupCompleted = CompletableDeferred<Unit>()
        val caller = launch {
            runCatching {
                dispatchOwnedResult(Dispatchers.Default) {
                    try {
                        workerEntered.complete(Unit)
                        awaitCancellation()
                    } finally {
                        withContext(NonCancellable) { cleanupCompleted.complete(Unit) }
                    }
                    TestOwner()
                }
            }
        }
        workerEntered.await()

        caller.cancelAndJoin()

        assertTrue(cleanupCompleted.isCompleted)
    }

    private fun entry(id: String): InstalledThemeCatalogEntry = InstalledThemeCatalog.query(
        InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA,
        listOf(
            AppOwnedThemeRegistration(
                packId = id,
                version = InstalledThemeVersion("release-test-v1"),
                displayName = if (id == "release-fixture") "Registered Park Fixture v3" else id,
                compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
                availability = AppOwnedThemeAvailability.ENABLED,
            ),
        ),
    ).single { it.id.value == id }

    private class TestOwner : WorldPackCandidateOwner {
        var closeCalls = 0
        private var open = true
        override val isOpen: Boolean get() = open
        override fun close() {
            if (isOpen) {
                open = false
                closeCalls++
            }
        }
    }
}
