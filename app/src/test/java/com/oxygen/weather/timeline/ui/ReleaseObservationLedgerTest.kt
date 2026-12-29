package com.oxygen.weather.timeline.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertSame
import org.junit.Test

class ReleaseObservationLedgerTest {
    @Test
    fun eventAndRequestSequencesAndBothCountersSurviveObserverRecreation() {
        val processLedger = ReleaseWorldObservationCounter()
        val firstObserver = processLedger
        assertEquals(1L, firstObserver.nextEventId())
        assertEquals(1L, firstObserver.nextRequestId())
        firstObserver.recordSourceLoadAttempt()
        firstObserver.recordCatalogStorageSaveAttempt()

        val recreatedObserver = processLedger
        assertSame(firstObserver, recreatedObserver)
        assertEquals(2L, recreatedObserver.nextEventId())
        assertEquals(2L, recreatedObserver.nextRequestId())
        assertEquals(1L, recreatedObserver.sourceLoadCalls())
        assertEquals(1L, recreatedObserver.catalogStorageSaveAttempts())
    }

    @Test
    fun newProcessStartsFreshLedgerAndPendingRequestPairsWithPrePublicationSnapshot() {
        val oldProcess = ReleaseWorldObservationCounter().apply {
            nextEventId()
            nextRequestId()
            recordSourceLoadAttempt()
            recordCatalogStorageSaveAttempt()
        }
        val newProcess = ReleaseWorldObservationCounter()
        val requestId = newProcess.nextRequestId()
        val request = ReleaseWorldObservation(
            event = "selection-request:settings",
            requestId = requestId,
            requestedPackId = "registered-park-fixture-v3",
            pendingPackId = "registered-park-fixture-v3",
            packId = "registered-park-fixture-v3",
            contentIdentity = "sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e",
            committedPackId = null,
        )
        val beforePublication = ReleaseWorldObservation(
            event = "theme-action-before",
            requestId = requestId,
            requestedPackId = request.requestedPackId,
            pendingPackId = request.pendingPackId,
            committedPackId = request.committedPackId,
        )

        assertEquals(1L, oldProcess.currentEventSequence())
        assertEquals(0L, newProcess.currentEventSequence())
        assertEquals(1L, newProcess.nextEventId())
        assertEquals(1L, newProcess.currentRequestSequence())
        assertEquals(0L, newProcess.sourceLoadCalls())
        assertEquals(0L, newProcess.catalogStorageSaveAttempts())
        assertEquals(request.requestId, beforePublication.requestId)
        assertNotNull(beforePublication.pendingPackId)
        assertEquals(request.pendingPackId, beforePublication.pendingPackId)
    }
}
