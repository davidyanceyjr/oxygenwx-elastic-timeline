package com.oxygen.weather.timeline.data.catalog

import java.time.Clock
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset
import java.security.MessageDigest
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Test

open class CatalogCoordinatorTestSupport {
    protected val time = Instant.parse("2026-03-08T15:00:00Z")
    protected val a = CatalogLocation(LocationId("a"), GeoCoordinates(41.0, -87.0), ZoneId.of("America/Chicago"))
    protected val b = CatalogLocation(LocationId("b"), GeoCoordinates(40.0, -74.0), ZoneId.of("America/New_York"))
    protected val dataset = DatasetId("forecast-28d")

    protected fun payloadSha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes)
        .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    protected class FixedClock(private val value: Instant) : Clock() {
        override fun getZone() = ZoneOffset.UTC
        override fun withZone(zone: ZoneId): Clock = this
        override fun instant() = value
    }

    protected class MemoryDao : CatalogDatasetDao {
        protected val rows = mutableListOf<CatalogDatasetRow>()
        var reads = 0
        var writes = 0
        var beforeFind: suspend () -> Unit = {}
        override suspend fun replace(row: CatalogDatasetRow) {
            writes++
            rows.removeAll { it.locationId == row.locationId && it.storageNamespace == row.storageNamespace && it.datasetId == row.datasetId && it.asOfEpochSecond == row.asOfEpochSecond && it.asOfNano == row.asOfNano }
            rows += row
        }
        override suspend fun findCandidates(locationId: String, namespace: String, datasetId: String): List<CatalogDatasetRow> {
            reads++
            beforeFind()
            return rows.filter { it.locationId == locationId && it.storageNamespace == namespace && it.datasetId == datasetId }
                .sortedWith(compareByDescending<CatalogDatasetRow> { it.asOfEpochSecond }.thenByDescending { it.asOfNano })
        }
        override suspend fun history(locationId: String, namespace: String) = rows.filter { it.locationId == locationId && it.storageNamespace == namespace }
        override suspend fun liveRetentionOrder(locationId: String) = rows.filter { it.locationId == locationId && it.storageNamespace == "LIVE" }
            .sortedByDescending { it.storedAtEpochSecond ?: Long.MIN_VALUE }
        override suspend fun deleteWindow(locationId: String, datasetId: String, asOfSecond: Long, asOfNano: Int): Int =
            rows.removeAll { it.locationId == locationId && it.storageNamespace == "LIVE" && it.datasetId == datasetId && it.asOfEpochSecond == asOfSecond && it.asOfNano == asOfNano }.let { if (it) 1 else 0 }
        override suspend fun deleteDataset(locationId: String, namespace: String, datasetId: String): Int =
            rows.removeAll { it.locationId == locationId && it.storageNamespace == namespace && it.datasetId == datasetId }.let { if (it) 1 else 0 }
        override suspend fun deleteLocation(locationId: String): Int = rows.removeAll { it.locationId == locationId }.let { if (it) 1 else 0 }
        fun corrupt(locationId: String, namespace: String, datasetId: String) {
            val index = rows.indexOfFirst {
                it.locationId == locationId && it.storageNamespace == namespace && it.datasetId == datasetId
            }
            check(index >= 0)
            rows[index] = rows[index].copy(payload = byteArrayOf(0, 1, 2))
        }
        override suspend fun persistLive(row: CatalogDatasetRow, retentionLimit: Int): Boolean {
            replace(row)
            liveRetentionOrder(row.locationId).drop(retentionLimit).forEach { deleteWindow(it.locationId, it.datasetId, it.asOfEpochSecond, it.asOfNano) }
            return true
        }
    }

    protected class FakeSource(
        override val origin: CatalogOrigin,
        var respond: suspend (CatalogLoadRequest) -> CatalogLoadResult,
    ) : WeatherCatalogSource {
        val requests = mutableListOf<CatalogLoadRequest>()
        override suspend fun load(request: CatalogLoadRequest): CatalogLoadResult {
            requests += request
            return respond(request)
        }
    }

    protected class FakeRestorer(var selection: SavedLocationResult = SavedLocationResult.Selected(null)) : StartupLocationRestorer {
        override suspend fun restore() = selection
    }

    protected suspend fun result(request: CatalogLoadRequest, origin: CatalogOrigin, originalOrigin: CatalogOrigin? = null): CatalogLoadResult {
        val base = SimulatedCatalogSource().load(request) as CatalogLoadResult.Success
        val provenanceOrigin = if (origin == CatalogOrigin.REPLAY) CatalogOrigin.REPLAY else origin
        val catalog = CanonicalCatalog(request.location, request.datasetId,
            CatalogProvenance(provenanceOrigin,
                if (provenanceOrigin == CatalogOrigin.SIMULATED) CatalogProductKind.SYNTHETIC_METEOROLOGICAL_PRODUCT else CatalogProductKind.FORECAST,
                sourceId = if (origin == CatalogOrigin.REPLAY) "live-test" else "${origin.name.lowercase()}-test",
                productId = "whole", issuedAt = request.asOf),
            request.asOf, base.catalog.facts.map { fact ->
                fact.withTemperature(when (origin) {
                    CatalogOrigin.LIVE -> 20.0
                    CatalogOrigin.SIMULATED -> 10.0
                    CatalogOrigin.REPLAY -> 5.0
                })
            })
        return CatalogLoadResult.Success(catalog, base.expectedSupport,
            metadata = CatalogLoadMetadata(replayOriginalOrigin = originalOrigin))
    }

    protected fun harness(
        dao: MemoryDao = MemoryDao(),
        live: FakeSource = FakeSource(CatalogOrigin.LIVE) { result(it, CatalogOrigin.LIVE) },
        simulated: FakeSource = FakeSource(CatalogOrigin.SIMULATED) { result(it, CatalogOrigin.SIMULATED) },
        replay: FakeSource = FakeSource(CatalogOrigin.REPLAY) { result(it, CatalogOrigin.REPLAY, CatalogOrigin.LIVE) },
        restorer: FakeRestorer = FakeRestorer(),
        clockInstant: Instant = time,
    ): Harness {
        val storage = CatalogDatasetStorage(dao)
        val sources = CatalogSourceRegistry(listOf(live, simulated, replay))
        val clock = FixedClock(clockInstant)
        val liveRepository = LiveCatalogRepository(sources, storage, clock)
        return Harness(dao, storage, live, simulated, replay, restorer, clock, liveRepository, sources)
    }

    protected data class Harness(
        val dao: MemoryDao,
        val storage: CatalogDatasetStorage,
        val live: FakeSource,
        val simulated: FakeSource,
        val replay: FakeSource,
        val restorer: FakeRestorer,
        val clock: Clock,
        val liveRepository: LiveCatalogRepository,
        val sources: CatalogSourceRegistry,
    ) {
        fun coordinator(scope: kotlinx.coroutines.CoroutineScope) = CatalogActivationCoordinator(
            scope, restorer, storage, liveRepository, sources, clock,
        )
    }

    protected suspend fun awaitState(predicate: () -> Boolean) = withTimeout(3_000) {
        while (!predicate()) delay(1)
    }

    protected fun CanonicalWeatherFacts.withTemperature(value: Double) = CanonicalWeatherFacts(
        validTime = validTime,
        conditions = conditions,
        phenomena = phenomena,
        temperatureC = value,
        precipitationProbabilityPercent = precipitationProbabilityPercent,
        thunderstormProbabilityPercent = thunderstormProbabilityPercent,
        relativeHumidityPercent = relativeHumidityPercent,
        cloudCoverPercent = cloudCoverPercent,
        windSpeedKph = windSpeedKph,
        windGustKph = windGustKph,
        windDirectionDegrees = windDirectionDegrees,
        rainAmountMillimeters = rainAmountMillimeters,
        totalPrecipitationMillimeters = totalPrecipitationMillimeters,
        precipitationRate = precipitationRate,
        snowfallCentimeters = snowfallCentimeters,
        snowDepthCentimeters = snowDepthCentimeters,
        surfacePressureHpa = surfacePressureHpa,
        meanSeaLevelPressureHpa = meanSeaLevelPressureHpa,
        visibilityKm = visibilityKm,
    )

}

class CatalogActivationCoordinatorTest : CatalogCoordinatorTestSupport() {
    @Test fun debugActivationCarriesSavedPlaceLabelsAndKeepsDefaultCallSemantics() = runBlocking {
        val normal = harness().coordinator(this)
        val normalCompletion = normal.requestDebugCatalog(
            CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("debug-label")),
            locationName = "Chicago",
            locationDisplayLabel = "Chicago, IL",
        )
        assertEquals("Chicago", normal.state.value.selectedLocationName)
        assertEquals("Chicago, IL", normal.state.value.selectedLocationDisplayLabel)
        assertTrue(normalCompletion.await() is DebugActivationResult.Success)
        assertEquals("Chicago", normal.state.value.selectedLocationName)
        assertEquals("Chicago, IL", normal.state.value.selectedLocationDisplayLabel)

        val alternate = harness().coordinator(this)
        val participant = alternate.beginAlternateStartup()
        val alternateCompletion = alternate.requestAlternateStartupCatalog(
            participant,
            CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("alternate-debug-label")),
            locationName = "Chicago",
            locationDisplayLabel = "Chicago, IL",
        )
        assertNotNull(alternateCompletion)
        assertEquals("Chicago", alternate.state.value.selectedLocationName)
        assertEquals("Chicago, IL", alternate.state.value.selectedLocationDisplayLabel)
        assertTrue(alternateCompletion!!.await() is DebugActivationResult.Success)
        assertEquals("Chicago", alternate.state.value.selectedLocationName)
        assertEquals("Chicago, IL", alternate.state.value.selectedLocationDisplayLabel)

        val defaults = harness().coordinator(this)
        defaults.committedLocationSelection(a, "Chicago", "Chicago, IL")
        awaitState { defaults.state.value.active?.location == a && !defaults.state.value.loading }
        val defaultCompletion = defaults.requestDebugCatalog(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, DatasetId("debug-default-label")),
        )
        assertEquals("Chicago", defaults.state.value.selectedLocationName)
        assertEquals("Chicago, IL", defaults.state.value.selectedLocationDisplayLabel)
        assertTrue(defaultCompletion.await() is DebugActivationResult.Success)
    }

    @Test fun startupPublishesStaleCacheBeforeSlowRefreshAndReplacesItWhenRefreshCompletes() = runBlocking {
        val entered = CompletableDeferred<Unit>()
        val release = CompletableDeferred<CatalogLoadResult>()
        val live = FakeSource(CatalogOrigin.LIVE) { entered.complete(Unit); release.await() }
        val saved = SavedLocation(a, PlaceSearchCandidate(
            name = "A", countryName = "United States", countryCode = "US", administrativeAreas = emptyList(),
            coordinates = a.coordinates, timeZone = a.timeZone, sourceReference = "test",
            attribution = PlaceSearchAttribution("Test", java.net.URI("https://example.org"), "Test", java.net.URI("https://example.org"), null),
        ))
        val h = harness(live = live, restorer = FakeRestorer(SavedLocationResult.Selected(saved)))
        val cached = (result(CatalogLoadRequest(a, dataset, time.minusSeconds(86_400)), CatalogOrigin.LIVE) as CatalogLoadResult.Success).let {
            CatalogRecording(it.catalog, it.expectedSupport, it.dailyExpectedSupport)
        }
        h.storage.save(CatalogStorageNamespace.LIVE, cached, time.minusSeconds(3_600))

        val coordinator = h.coordinator(this)
        coordinator.restoreStartup()
        entered.await()
        awaitState { coordinator.state.value.active?.location == a }

        val preview = coordinator.state.value
        assertTrue(preview.loading)
        assertEquals(CatalogActivationDelivery.CACHE, preview.active?.delivery)
        assertEquals(CatalogFreshness.STALE, preview.active?.freshness)
        assertEquals(cached.catalog.asOf, preview.active?.recording?.catalog?.asOf)

        release.complete(result(CatalogLoadRequest(a, dataset, time), CatalogOrigin.LIVE))
        awaitState { !coordinator.state.value.loading && coordinator.state.value.active?.delivery == CatalogActivationDelivery.SOURCE }
        assertEquals(time, coordinator.state.value.active?.recording?.catalog?.asOf)
    }

    @Test fun transientViewAndRefreshNeverWriteAndRestartRestoresPersistedChoice() = runBlocking {
        val h = harness()
        val saved = SavedLocation(a, com.oxygen.weather.timeline.data.catalog.PlaceSearchCandidate(
            "Chicago", "United States", "US", emptyList(), a.coordinates, a.timeZone,
            null, PlaceSearchAttribution("test", java.net.URI("https://example.com"), "test", java.net.URI("https://example.com"), null),
            CanonicalPlaceId.geonames(1)))
        h.restorer.selection = SavedLocationResult.Selected(saved)
        val coordinator = h.coordinator(this)
        coordinator.restoreStartup()
        awaitState { coordinator.state.value.active?.location == a }
        val initialWrites = h.dao.writes
        val initialReads = h.dao.reads
        val first = coordinator.requestTransientLive(b, "New York").await()
        assertTrue(first is DebugActivationResult.Success)
        assertEquals(b, coordinator.state.value.selectedLocation)
        assertTrue(coordinator.isTransientSelection())
        coordinator.refreshCurrent()
        awaitState { !coordinator.state.value.loading && coordinator.state.value.active?.location == b }
        assertEquals(initialWrites, h.dao.writes)
        assertEquals(initialReads, h.dao.reads)
        val restarted = h.coordinator(this)
        restarted.restoreStartup()
        awaitState { restarted.state.value.active?.location == a }
        assertEquals(a, restarted.state.value.selectedLocation)
        coordinator.committedLocationSelection(a, "Chicago")
        awaitState { coordinator.state.value.active?.location == a && !coordinator.state.value.loading }
        assertFalse(coordinator.isTransientSelection())
    }

    @Test fun failedAndSupersededTransientViewsRetainPreviousPublication() = runBlocking {
        val gate = CompletableDeferred<Unit>()
        val live = FakeSource(CatalogOrigin.LIVE) { request ->
            if (request.location == b) { gate.await(); result(request, CatalogOrigin.LIVE) }
            else result(request, CatalogOrigin.LIVE)
        }
        val h = harness(live = live)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a, "Chicago")
        awaitState { coordinator.state.value.active?.location == a }
        val initialWrites = h.dao.writes
        val pending = coordinator.requestTransientLive(b, "New York")
        awaitState { coordinator.state.value.loading }
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals(a, coordinator.state.value.active?.location)
        val newer = coordinator.requestTransientLive(a, "Chicago").await()
        assertTrue(newer is DebugActivationResult.Success)
        gate.complete(Unit)
        assertEquals(DebugActivationResult.Superseded, pending.await())
        assertEquals(a, coordinator.state.value.active?.location)
        assertEquals(initialWrites, h.dao.writes)

        h.live.respond = { CatalogLoadResult.TransportFailure(TransportFailureReason.UNAVAILABLE) }
        val failed = coordinator.requestTransientLive(b, "New York").await()
        assertTrue(failed is DebugActivationResult.Failure)
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals(a, coordinator.state.value.active?.location)
        assertEquals(initialWrites, h.dao.writes)

        h.live.respond = { request -> result(request.copy(location = a), CatalogOrigin.LIVE) }
        val mismatched = coordinator.requestTransientLive(b, "New York").await()
        assertTrue(mismatched is DebugActivationResult.Failure)
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals(a, coordinator.state.value.active?.location)
        assertEquals(initialWrites, h.dao.writes)
    }

    @Test fun savedPreviewForAnotherLocationRetainsPublishedSelectionUntilAtomicCommit() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a, "Alpha")
        awaitState { coordinator.state.value.active != null }
        val old = coordinator.state.value.active!!
        coordinator.selectInstant(old.selectedInstant.plusSeconds(3600), old.viewGeneration)
        val before = coordinator.state.value

        val savedId = DatasetId("saved-b")
        val savedAsOf = time.minusSeconds(5 * 24 * 60 * 60L)
        val loaded = result(CatalogLoadRequest(b, savedId, savedAsOf), CatalogOrigin.SIMULATED)
            as CatalogLoadResult.Success
        h.storage.save(CatalogStorageNamespace.SIMULATED,
            CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport))
        val writesBeforePreview = h.dao.writes
        val sourceLoadsBeforePreview = h.simulated.requests.size

        val readStarted = CompletableDeferred<Unit>()
        val releaseRead = CompletableDeferred<Unit>()
        h.dao.beforeFind = {
            readStarted.complete(Unit)
            withContext(NonCancellable) { releaseRead.await() }
        }
        val preview = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, savedId),
        ) { true }
        readStarted.await()

        val pending = coordinator.state.value
        assertTrue(pending.loading)
        assertEquals(a, pending.selectedLocation)
        assertEquals("Alpha", pending.selectedLocationName)
        assertEquals(before.active, pending.active)
        assertEquals(before.active?.selectedInstant, pending.active?.selectedInstant)

        releaseRead.complete(Unit)
        val activated = withTimeout(3000) { preview.await() } as DebugActivationResult.Success
        assertEquals(b, coordinator.state.value.selectedLocation)
        assertEquals(b, activated.selection.location)
        assertEquals(savedId, activated.selection.datasetId)
        assertEquals(savedAsOf, activated.selection.selectedInstant)
        assertEquals(CatalogActivationDelivery.CACHE, activated.selection.delivery)
        assertNull(coordinator.state.value.selectedLocationName)
        assertEquals(writesBeforePreview, h.dao.writes)
        assertEquals(sourceLoadsBeforePreview, h.simulated.requests.size)
    }

    @Test fun savedReplayPreviewProjectsReplayWithoutChangingCapturedRecording() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null }

        val replayId = DatasetId("saved-replay-b")
        val captured = result(CatalogLoadRequest(b, replayId, time), CatalogOrigin.SIMULATED)
            as CatalogLoadResult.Success
        val recording = CatalogRecording(captured.catalog, captured.expectedSupport, captured.dailyExpectedSupport)
        h.storage.save(CatalogStorageNamespace.REPLAY, recording)
        val writesBeforePreview = h.dao.writes
        val sourceLoadsBeforePreview = h.replay.requests.size

        val preview = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.REPLAY, replayId, replayId),
        ) { true }.await() as DebugActivationResult.Success
        val stored = h.storage.load(b, CatalogStorageNamespace.REPLAY, replayId) as StoredCatalogResult.Found

        assertEquals(b, preview.selection.location)
        assertEquals(CatalogOrigin.REPLAY, preview.selection.origin)
        assertEquals(CatalogOrigin.REPLAY, preview.selection.recording.catalog.provenance.origin)
        assertEquals(CatalogOrigin.SIMULATED, stored.recording.catalog.provenance.origin)
        assertArrayEquals(RecordedCatalogCodec.encode(recording), RecordedCatalogCodec.encode(stored.recording))
        assertEquals(writesBeforePreview, h.dao.writes)
        assertEquals(sourceLoadsBeforePreview, h.replay.requests.size)
    }

    @Test fun missingAndInvalidSavedPreviewsKeepPriorSelectionAndDoNoFallbackWrites() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a, "Alpha")
        awaitState { coordinator.state.value.active != null }
        val before = coordinator.state.value
        val liveCalls = h.live.requests.size
        val simulatedCalls = h.simulated.requests.size
        val writes = h.dao.writes

        val missing = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, DatasetId("missing-b")),
        ) { true }.await() as DebugActivationResult.Failure
        assertTrue(missing.message.contains("not found"))
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals("Alpha", coordinator.state.value.selectedLocationName)
        assertEquals(before.active, coordinator.state.value.active)
        assertEquals(before.active?.selectedInstant, coordinator.state.value.active?.selectedInstant)
        assertEquals(before.active?.viewGeneration, coordinator.state.value.active?.viewGeneration)
        assertEquals(liveCalls, h.live.requests.size)
        assertEquals(simulatedCalls, h.simulated.requests.size)
        assertEquals(writes, h.dao.writes)

        val invalidId = DatasetId("invalid-b")
        val loaded = result(CatalogLoadRequest(b, invalidId, time), CatalogOrigin.SIMULATED)
            as CatalogLoadResult.Success
        h.storage.save(CatalogStorageNamespace.SIMULATED,
            CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport))
        h.dao.corrupt(b.id.value, CatalogStorageNamespace.SIMULATED.name, invalidId.value)
        val writesBeforeInvalidPreview = h.dao.writes
        val liveCallsBeforeInvalidPreview = h.live.requests.size
        val simulatedCallsBeforeInvalidPreview = h.simulated.requests.size
        val invalidBefore = coordinator.state.value.active

        val invalid = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, invalidId),
        ) { true }.await() as DebugActivationResult.Failure
        assertTrue(invalid.message.contains("invalid"))
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals("Alpha", coordinator.state.value.selectedLocationName)
        assertEquals(invalidBefore, coordinator.state.value.active)
        assertEquals(invalidBefore?.selectedInstant, coordinator.state.value.active?.selectedInstant)
        assertEquals(liveCallsBeforeInvalidPreview, h.live.requests.size)
        assertEquals(simulatedCallsBeforeInvalidPreview, h.simulated.requests.size)
        assertEquals(writesBeforeInvalidPreview, h.dao.writes)
    }

    @Test fun cacheOnlyLiveActivationReadsStaleRecordWithoutProviderOrStorageWrites() = runBlocking {
        val h = harness()
        val request = CatalogActivationRequest(b, CatalogOrigin.LIVE, dataset)
        val olderAsOf = time.minusSeconds(60 * 60)
        val olderLoaded = result(CatalogLoadRequest(b, dataset, olderAsOf), CatalogOrigin.LIVE) as CatalogLoadResult.Success
        val olderRecording = CatalogRecording(olderLoaded.catalog, olderLoaded.expectedSupport, olderLoaded.dailyExpectedSupport)
        val storedAt = olderAsOf.plusSeconds(10)
        h.storage.save(CatalogStorageNamespace.LIVE, olderRecording, storedAt)
        val newerLoaded = result(CatalogLoadRequest(b, dataset, time), CatalogOrigin.LIVE) as CatalogLoadResult.Success
        val newerRecording = CatalogRecording(newerLoaded.catalog, newerLoaded.expectedSupport, newerLoaded.dailyExpectedSupport)
        h.storage.save(CatalogStorageNamespace.LIVE, newerRecording, time.plusSeconds(10))
        val expectedSha256 = payloadSha256(RecordedCatalogCodec.encode(olderRecording))
        val stored = h.storage.loadExactLive(b, dataset, olderAsOf, expectedSha256) as StoredCatalogResult.Found
        val writes = h.dao.writes
        var storageWriteAttempts = 0
        h.storage.onSaveAttempt = { storageWriteAttempts++ }
        val sourceLoads = h.live.requests.size + h.simulated.requests.size + h.replay.requests.size

        val coordinator = h.coordinator(this)
        val activated = coordinator.requestCacheOnlyLiveCatalog(
            request,
            CacheOnlyLiveCatalogIdentity(olderAsOf, expectedSha256),
            locationName = "Beta",
            locationDisplayLabel = "Beta Display",
        ).await() as DebugActivationResult.Success

        assertEquals(CatalogActivationDelivery.CACHE, activated.selection.delivery)
        assertEquals(storedAt, activated.selection.storedAt)
        assertEquals(olderAsOf, activated.selection.recording.catalog.asOf)
        assertEquals(expectedSha256, activated.selection.storedPayloadSha256)
        assertArrayEquals(RecordedCatalogCodec.encode(stored.recording),
            RecordedCatalogCodec.encode(activated.selection.recording))
        assertEquals(0, storageWriteAttempts)
        assertEquals("Beta", coordinator.state.value.selectedLocationName)
        assertEquals("Beta Display", coordinator.state.value.selectedLocationDisplayLabel)
        assertEquals(sourceLoads, h.live.requests.size + h.simulated.requests.size + h.replay.requests.size)
        assertEquals(writes, h.dao.writes)
    }

    @Test fun cacheOnlyLiveMissAndInvalidRecordPreservePriorSelectionWithoutFallback() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a, "Alpha", "Alpha Display")
        awaitState { coordinator.state.value.active != null }
        val prior = coordinator.state.value
        val sourceLoads = h.live.requests.size + h.simulated.requests.size + h.replay.requests.size
        val writes = h.dao.writes

        val missing = coordinator.requestCacheOnlyLiveCatalog(
            CatalogActivationRequest(b, CatalogOrigin.LIVE, DatasetId("missing-live")),
            CacheOnlyLiveCatalogIdentity(time, "0".repeat(64)),
            locationName = "Beta",
            locationDisplayLabel = "Beta Display",
        ).await() as DebugActivationResult.Failure
        assertTrue(missing.message.contains("not found"))
        assertEquals(prior.selectedLocation, coordinator.state.value.selectedLocation)
        assertEquals(prior.selectedLocationName, coordinator.state.value.selectedLocationName)
        assertEquals(prior.selectedLocationDisplayLabel, coordinator.state.value.selectedLocationDisplayLabel)
        assertEquals(prior.active, coordinator.state.value.active)
        assertEquals(sourceLoads, h.live.requests.size + h.simulated.requests.size + h.replay.requests.size)
        assertEquals(writes, h.dao.writes)

        val invalidId = DatasetId("invalid-live")
        val loaded = result(CatalogLoadRequest(b, invalidId, time), CatalogOrigin.LIVE) as CatalogLoadResult.Success
        h.storage.save(CatalogStorageNamespace.LIVE,
            CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport), time)
        val invalidPayloadSha256 = payloadSha256(
            RecordedCatalogCodec.encode(CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport)),
        )
        h.dao.corrupt(b.id.value, CatalogStorageNamespace.LIVE.name, invalidId.value)
        val writesBeforeInvalid = h.dao.writes
        val sourceLoadsBeforeInvalid = h.live.requests.size + h.simulated.requests.size + h.replay.requests.size
        val invalid = coordinator.requestCacheOnlyLiveCatalog(
            CatalogActivationRequest(b, CatalogOrigin.LIVE, invalidId),
            CacheOnlyLiveCatalogIdentity(time, invalidPayloadSha256),
            locationName = "Beta",
            locationDisplayLabel = "Beta Display",
        ).await() as DebugActivationResult.Failure
        assertTrue(invalid.message.contains("invalid"))
        assertEquals(prior.selectedLocation, coordinator.state.value.selectedLocation)
        assertEquals(prior.active, coordinator.state.value.active)
        assertEquals(sourceLoadsBeforeInvalid, h.live.requests.size + h.simulated.requests.size + h.replay.requests.size)
        assertEquals(writesBeforeInvalid, h.dao.writes)
    }

    @Test fun cacheOnlyLiveRejectsRefreshAndNonLiveRequestsBeforeStarting() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        val sourceLoads = h.live.requests.size + h.simulated.requests.size + h.replay.requests.size
        val writes = h.dao.writes

        assertThrows(IllegalArgumentException::class.java) {
            coordinator.requestCacheOnlyLiveCatalog(
                CatalogActivationRequest(a, CatalogOrigin.LIVE, dataset, forceLiveRefresh = true),
                CacheOnlyLiveCatalogIdentity(time, "0".repeat(64)),
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            coordinator.requestCacheOnlyLiveCatalog(
                CatalogActivationRequest(a, CatalogOrigin.SIMULATED, dataset),
                CacheOnlyLiveCatalogIdentity(time, "0".repeat(64)),
            )
        }
        assertEquals(sourceLoads, h.live.requests.size + h.simulated.requests.size + h.replay.requests.size)
        assertEquals(writes, h.dao.writes)
    }

    @Test fun savedPreviewMetadataValidatorRunsAfterCoordinatorLoadAndFailsClosed() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a, "Alpha")
        awaitState { coordinator.state.value.active != null }
        val prior = coordinator.state.value
        val id = DatasetId("saved-metadata-check")
        val loaded = result(CatalogLoadRequest(b, id, time), CatalogOrigin.SIMULATED) as CatalogLoadResult.Success
        val recording = CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport)
        h.storage.save(CatalogStorageNamespace.SIMULATED, recording)
        val sourceCalls = h.simulated.requests.size
        val writes = h.dao.writes
        var validatorRecording: CatalogRecording? = null

        val result = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, id),
        ) { candidate -> validatorRecording = candidate; false }.await() as DebugActivationResult.Failure

        assertTrue(result.message.contains("metadata"))
        assertEquals(recording.catalog, validatorRecording?.catalog)
        assertEquals(a, coordinator.state.value.selectedLocation)
        assertEquals(prior.active, coordinator.state.value.active)
        assertEquals(prior.active?.selectedInstant, coordinator.state.value.active?.selectedInstant)
        assertEquals(sourceCalls, h.simulated.requests.size)
        assertEquals(writes, h.dao.writes)
    }

    @Test fun supersededSavedPreviewCannotPublishOrRestoreOverNewerRequest() = runBlocking {
        val h = harness()
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null }

        val savedId = DatasetId("saved-b-pending")
        val loaded = result(CatalogLoadRequest(b, savedId, time), CatalogOrigin.SIMULATED)
            as CatalogLoadResult.Success
        h.storage.save(CatalogStorageNamespace.SIMULATED,
            CatalogRecording(loaded.catalog, loaded.expectedSupport, loaded.dailyExpectedSupport))
        val readStarted = CompletableDeferred<Unit>()
        val releaseRead = CompletableDeferred<Unit>()
        var blockedFirstRead = false
        h.dao.beforeFind = {
            if (!blockedFirstRead) {
                blockedFirstRead = true
                readStarted.complete(Unit)
                withContext(NonCancellable) { releaseRead.await() }
            }
        }
        val preview = coordinator.requestSavedCatalogPreview(
            CatalogActivationRequest(b, CatalogOrigin.SIMULATED, savedId),
        ) { true }
        readStarted.await()

        val replacement = coordinator.requestDebugCatalog(
            CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("newer-a")),
        )
        val replacementResult = withTimeout(3000) { replacement.await() } as DebugActivationResult.Success
        val replacementState = coordinator.state.value
        assertEquals(a, replacementResult.selection.location)

        releaseRead.complete(Unit)
        assertEquals(DebugActivationResult.Superseded, withTimeout(3000) { preview.await() })
        assertEquals(replacementState, coordinator.state.value)
    }

    @Test fun aToBToARaceOnlyPublishesNewestMatchingLocationRequest() = runBlocking {
        val firstA = CompletableDeferred<CatalogLoadResult>()
        var aCalls = 0
        val live = FakeSource(CatalogOrigin.LIVE) { request ->
            if (request.location == a && ++aCalls == 1) withContext(NonCancellable) { firstA.await() }
            else result(request, CatalogOrigin.LIVE)
        }
        val h = harness(live = live)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { live.requests.size == 1 }
        coordinator.committedLocationSelection(b)
        awaitState { coordinator.state.value.active?.location == b }
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active?.location == a && coordinator.state.value.active?.viewGeneration == 2L }
        firstA.complete(result(live.requests.first(), CatalogOrigin.LIVE))
        delay(5)
        assertEquals(a, coordinator.state.value.active?.location)
        assertEquals(2L, coordinator.state.value.active?.viewGeneration)
    }

    @Test fun repeatedSameLocationRequestRejectsCanceledLateCompletion() = runBlocking {
        val firstResult = CompletableDeferred<CatalogLoadResult>()
        var calls = 0
        val live = FakeSource(CatalogOrigin.LIVE) { request ->
            if (++calls == 1) withContext(NonCancellable) { firstResult.await() }
            else result(request, CatalogOrigin.LIVE)
        }
        val coordinator = harness(live = live).coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { live.requests.size == 1 }
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null && live.requests.size == 2 }
        val published = coordinator.state.value.active
        firstResult.complete(result(live.requests.first(), CatalogOrigin.LIVE))
        delay(5)
        assertEquals(published, coordinator.state.value.active)
        assertEquals(1L, coordinator.state.value.active?.viewGeneration)
    }

    @Test fun originSwitchesUseIsolatedWholeRecordingsAndRetainLiveCache() = runBlocking {
        val h = harness()
        val otherLocationDataset = DatasetId("other-location")
        val otherLocationLoad = CatalogLoadRequest(b, otherLocationDataset, time)
        val otherLocationResult = result(otherLocationLoad, CatalogOrigin.SIMULATED) as CatalogLoadResult.Success
        val otherLocationRecording = CatalogRecording(
            otherLocationResult.catalog,
            otherLocationResult.expectedSupport,
            otherLocationResult.dailyExpectedSupport,
        )
        h.storage.save(CatalogStorageNamespace.SIMULATED, otherLocationRecording)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null }
        val selected = coordinator.state.value.active!!.selectedInstant
        assertEquals("live-test", coordinator.state.value.active?.recording?.catalog?.provenance?.sourceId)
        assertEquals(20.0, coordinator.state.value.active!!.recording.catalog.facts.first().temperatureC!!, 0.0)
        coordinator.requestCatalog(CatalogOrigin.SIMULATED, DatasetId("sim-v1"))
        awaitState { coordinator.state.value.active?.origin == CatalogOrigin.SIMULATED }
        assertEquals("simulated-test", coordinator.state.value.active?.recording?.catalog?.provenance?.sourceId)
        assertEquals(10.0, coordinator.state.value.active!!.recording.catalog.facts.first().temperatureC!!, 0.0)
        assertEquals(selected, coordinator.state.value.active?.selectedInstant)
        coordinator.requestCatalog(CatalogOrigin.REPLAY, DatasetId("recording-v1"), DatasetId("recording-v1"))
        awaitState { coordinator.state.value.active?.origin == CatalogOrigin.REPLAY }

        val active = coordinator.state.value.active!!
        assertEquals(CatalogOrigin.REPLAY, active.recording.catalog.provenance.origin)
        assertEquals("live-test", active.recording.catalog.provenance.sourceId)
        assertEquals(5.0, active.recording.catalog.facts.first().temperatureC!!, 0.0)
        assertEquals(a, active.location)
        assertEquals(CatalogOrigin.LIVE,
            (h.storage.load(a, CatalogStorageNamespace.REPLAY, DatasetId("recording-v1")) as StoredCatalogResult.Found)
                .recording.catalog.provenance.origin)
        assertTrue(h.storage.load(a, CatalogStorageNamespace.LIVE, dataset) is StoredCatalogResult.Found)
        assertTrue(h.storage.load(a, CatalogStorageNamespace.SIMULATED, DatasetId("sim-v1")) is StoredCatalogResult.Found)
        val unchangedOtherLocation = (h.storage.load(b, CatalogStorageNamespace.SIMULATED, otherLocationDataset) as StoredCatalogResult.Found).recording
        assertEquals(otherLocationRecording.catalog, unchangedOtherLocation.catalog)
        assertEquals(otherLocationRecording.expectedSupport.keys, unchangedOtherLocation.expectedSupport.keys)
        coordinator.requestCatalog(CatalogOrigin.LIVE, dataset)
        awaitState { coordinator.state.value.active?.origin == CatalogOrigin.LIVE && coordinator.state.value.active?.viewGeneration == 4L }
        assertEquals(CatalogActivationDelivery.CACHE, coordinator.state.value.active?.delivery)
        assertEquals(20.0, coordinator.state.value.active!!.recording.catalog.facts.first().temperatureC!!, 0.0)
        assertEquals(1, h.live.requests.size)
    }

    @Test fun failedReplacementPreservesActiveAndRefreshAdvancesGeneration() = runBlocking {
        val live = FakeSource(CatalogOrigin.LIVE) { result(it, CatalogOrigin.LIVE) }
        val simulated = FakeSource(CatalogOrigin.SIMULATED) { CatalogLoadResult.NoData(NoDataReason.EMPTY_SOURCE) }
        val h = harness(live = live, simulated = simulated)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null }
        coordinator.refreshCurrent()
        awaitState { !coordinator.state.value.loading && coordinator.state.value.active?.viewGeneration == 2L }
        val previous = coordinator.state.value.active
        coordinator.requestCatalog(CatalogOrigin.SIMULATED, DatasetId("missing"))
        awaitState { !coordinator.state.value.loading && coordinator.state.value.lastError != null }
        assertEquals(previous, coordinator.state.value.active)
        assertNotNull(coordinator.state.value.lastError)

        simulated.respond = { request -> result(request.copy(location = b), CatalogOrigin.SIMULATED) }
        coordinator.requestCatalog(CatalogOrigin.SIMULATED, DatasetId("invalid-identity"))
        awaitState { !coordinator.state.value.loading && coordinator.state.value.lastError != null }
        assertEquals(previous, coordinator.state.value.active)
    }

    @Test fun incompleteForecastIsReportedAsAnApplicationError() = runBlocking {
        val live = FakeSource(CatalogOrigin.LIVE) { request ->
            val complete = result(request, CatalogOrigin.LIVE) as CatalogLoadResult.Success
            val support = complete.expectedSupport.toMutableMap()
            val (date, fields) = support.entries.first { it.value[CatalogField.TEMPERATURE_C] is ExpectedFieldSupport.Points }
            val changed = fields.toMutableMap()
            val points = changed.getValue(CatalogField.TEMPERATURE_C) as ExpectedFieldSupport.Points
            changed[CatalogField.TEMPERATURE_C] = ExpectedFieldSupport.Points(
                points.instants + points.instants.first().plusSeconds(1800),
            )
            support[date] = changed
            CatalogLoadResult.Partial(complete.catalog, support)
        }
        val h = harness(live = live)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)

        awaitState { !coordinator.state.value.loading && coordinator.state.value.lastError != null }
        assertEquals(CatalogRefreshStatus.INCOMPLETE_DATA, coordinator.state.value.refreshStatus)
        assertEquals("Forecast data is incomplete.", coordinator.state.value.lastError)
        assertNull(coordinator.state.value.active)
    }

    @Test fun startupRestorationRunsWithoutSelectorAndUsesCacheAfterRecreation() = runBlocking {
        val dao = MemoryDao()
        val saved = FakeRestorer(SavedLocationResult.Selected(null))
        val first = harness(dao = dao, restorer = saved)
        val request = CatalogLoadRequest(a, dataset, time)
        val recording = (result(request, CatalogOrigin.LIVE) as CatalogLoadResult.Success).let {
            CatalogRecording(it.catalog, it.expectedSupport, it.dailyExpectedSupport)
        }
        first.storage.save(CatalogStorageNamespace.LIVE, recording, time)
        saved.selection = SavedLocationResult.Selected(SavedLocation(a, PlaceSearchCandidate(
            name = "A", countryName = "United States", countryCode = "US", administrativeAreas = emptyList(),
            coordinates = a.coordinates, timeZone = a.timeZone, sourceReference = "test",
            attribution = PlaceSearchAttribution("Test", java.net.URI("https://example.org"), "Test", java.net.URI("https://example.org"), null),
        )))
        val coordinator = first.coordinator(this)
        coordinator.restoreStartup()
        awaitState { coordinator.state.value.active != null }
        assertEquals(CatalogActivationDelivery.CACHE, coordinator.state.value.active?.delivery)
        assertTrue(first.live.requests.isEmpty())
        assertEquals(a, coordinator.state.value.active?.location)
    }

    @Test fun checkpointWaitsForStartupReadAndRestoresSettledEmptyState() = runBlocking {
        val h = harness()
        val read = CompletableDeferred<SavedLocationResult>()
        val coordinator = CatalogActivationCoordinator(this, StartupLocationRestorer { read.await() },
            h.storage, h.liveRepository, h.sources, h.clock)
        coordinator.restoreStartup()
        val checkpoint = async { coordinator.captureSettledCheckpoint() }
        delay(30)
        assertFalse(coordinator.state.value.loading)
        assertFalse(checkpoint.isCompleted)
        read.complete(SavedLocationResult.Selected(null))
        val saved = withTimeout(3000) { checkpoint.await() }
        val savedState = coordinator.state.value
        val result = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("test-preview")))
        assertTrue(withTimeout(3000) { result.await() } is DebugActivationResult.Success)
        coordinator.restoreCheckpoint(saved)
        assertEquals(savedState, coordinator.state.value)
        val next = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("after-empty")))
        val success = withTimeout(3000) { next.await() } as DebugActivationResult.Success
        assertEquals(2L, success.selection.viewGeneration)
    }

    @Test fun overlappingStartupAndFallbackRemainPendingUntilCurrentReadFinishes() = runBlocking {
        val h = harness()
        val reads = listOf(CompletableDeferred<SavedLocationResult>(), CompletableDeferred())
        var calls = 0
        val coordinator = CatalogActivationCoordinator(this, StartupLocationRestorer { reads[calls++].await() },
            h.storage, h.liveRepository, h.sources, h.clock)
        coordinator.restoreStartup()
        kotlinx.coroutines.yield()
        val alternate = coordinator.beginAlternateStartup()
        val capture = async { coordinator.captureSettledCheckpoint() }
        kotlinx.coroutines.yield()
        reads[0].complete(SavedLocationResult.Selected(null))
        kotlinx.coroutines.yield()
        assertFalse(capture.isCompleted)
        assertTrue(coordinator.fallbackStartup(alternate))
        kotlinx.coroutines.yield()
        assertFalse(capture.isCompleted)
        reads[1].complete(SavedLocationResult.Selected(null))
        withTimeout(3000) { capture.await() }
        Unit
    }

    @Test fun activeCheckpointRestoreInvalidatesGenerationAndSupersedesPreview() = runBlocking {
        val blocked = CompletableDeferred<CatalogLoadResult>()
        val started = CompletableDeferred<Unit>()
        val finished = CompletableDeferred<Unit>()
        val simulated = FakeSource(CatalogOrigin.SIMULATED) {
            started.complete(Unit)
            try { withContext(NonCancellable) { blocked.await() } } finally { finished.complete(Unit) }
        }
        val h = harness(simulated = simulated)
        val coordinator = h.coordinator(this)
        coordinator.restoreStartup()
        coordinator.captureSettledCheckpoint()
        val initial = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.LIVE, dataset))
        assertTrue(withTimeout(3000) { initial.await() } is DebugActivationResult.Success)
        val before = coordinator.state.value
        val ioBeforeCapture = listOf(h.dao.reads, h.dao.writes, h.live.requests.size, h.simulated.requests.size)
        val checkpoint = coordinator.captureSettledCheckpoint()
        assertEquals(ioBeforeCapture, listOf(h.dao.reads, h.dao.writes, h.live.requests.size, h.simulated.requests.size))
        val preview = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("blocked")))
        started.await()
        val ioBeforeRestore = listOf(h.dao.reads, h.dao.writes, h.live.requests.size, h.simulated.requests.size)
        coordinator.restoreCheckpoint(checkpoint)
        assertEquals(ioBeforeRestore, listOf(h.dao.reads, h.dao.writes, h.live.requests.size, h.simulated.requests.size))
        assertEquals(DebugActivationResult.Superseded, preview.await())
        val restored = coordinator.state.value
        val old = before.active!!
        val fresh = restored.active!!
        assertTrue(fresh.viewGeneration > old.viewGeneration)
        assertEquals(before.copy(active = old.copy(viewGeneration = fresh.viewGeneration)), restored)
        val other = old.selectedInstant.plusSeconds(3600)
        coordinator.selectInstant(other, old.viewGeneration)
        assertEquals(old.selectedInstant, coordinator.state.value.active!!.selectedInstant)
        coordinator.selectInstant(other, fresh.viewGeneration)
        assertEquals(other, coordinator.state.value.active!!.selectedInstant)
        val afterSelection = coordinator.state.value
        blocked.complete(result(simulated.requests.first(), CatalogOrigin.SIMULATED))
        finished.await()
        kotlinx.coroutines.yield()
        assertEquals(afterSelection, coordinator.state.value)
        Unit
    }


    @Test fun captureWaitsForReplacementActivationAndRequestHandlesResolve() = runBlocking {
        val entered = CompletableDeferred<Unit>()
        val release = CompletableDeferred<CatalogLoadResult>()
        val source = FakeSource(CatalogOrigin.SIMULATED) { request ->
            if (request.datasetId.value == "hold") {
                entered.complete(Unit)
                withContext(NonCancellable) { release.await() }
            } else CatalogLoadResult.NoData(NoDataReason.EMPTY_SOURCE)
        }
        val coordinator = harness(simulated = source).coordinator(this)
        val participant = coordinator.beginAlternateStartup()
        val first = coordinator.requestAlternateStartupCatalog(participant,
            CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("hold")))!!
        entered.await()
        coordinator.finishAlternateStartup(participant)
        val capture = async { coordinator.captureSettledCheckpoint() }
        kotlinx.coroutines.yield()
        assertFalse(capture.isCompleted)
        val second = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("failure")))
        assertEquals(DebugActivationResult.Superseded, first.await())
        assertTrue(second.await() is DebugActivationResult.Failure)
        withTimeout(3000) { capture.await() }
        val failed = coordinator.state.value
        val checkpoint = coordinator.captureSettledCheckpoint()
        coordinator.restoreCheckpoint(checkpoint)
        assertEquals(failed, coordinator.state.value)
        release.complete(result(source.requests.first(), CatalogOrigin.SIMULATED))
        Unit
    }

    @Test fun startupReadAndActivationBothDelayCapture() = runBlocking {
        val selected = SavedLocation(a, PlaceSearchCandidate(
            name = "A", countryName = "United States", countryCode = "US", administrativeAreas = emptyList(),
            coordinates = a.coordinates, timeZone = a.timeZone, sourceReference = "test",
            attribution = PlaceSearchAttribution("Test", java.net.URI("https://example.org"), "Test", java.net.URI("https://example.org"), null),
        ))
        val read = CompletableDeferred<SavedLocationResult>()
        val entered = CompletableDeferred<Unit>()
        val release = CompletableDeferred<CatalogLoadResult>()
        val live = FakeSource(CatalogOrigin.LIVE) { entered.complete(Unit); release.await() }
        val h = harness(live = live)
        val coordinator = CatalogActivationCoordinator(this, StartupLocationRestorer { read.await() },
            h.storage, h.liveRepository, h.sources, h.clock)
        coordinator.restoreStartup()
        val capture = async { coordinator.captureSettledCheckpoint() }
        kotlinx.coroutines.yield()
        assertFalse(coordinator.state.value.loading)
        assertFalse(capture.isCompleted)
        read.complete(SavedLocationResult.Selected(selected))
        entered.await()
        assertFalse(capture.isCompleted)
        release.complete(result(live.requests.single(), CatalogOrigin.LIVE))
        withTimeout(3000) { capture.await() }
        assertEquals(a, coordinator.state.value.active?.location)
        Unit
    }


    @Test fun invalidAndFailedSavedReadsSettleAndRestoreErrorState() = runBlocking {
        val h = harness()
        for (restorer in listOf(
            StartupLocationRestorer { SavedLocationResult.MalformedRecord },
            StartupLocationRestorer { throw IllegalStateException("read failed") },
        )) {
            val coordinator = CatalogActivationCoordinator(this, restorer, h.storage, h.liveRepository, h.sources, h.clock)
            coordinator.restoreStartup()
            val saved = withTimeout(3000) { coordinator.captureSettledCheckpoint() }
            val state = coordinator.state.value
            assertNull(state.active)
            assertNotNull(state.lastError)
            coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("error-roundtrip"))).await()
            coordinator.restoreCheckpoint(saved)
            assertEquals(state, coordinator.state.value)
        }
    }

    @Test fun startupActivationFailureSettlesAndCapturesError() = runBlocking {
        val location = SavedLocation(a, PlaceSearchCandidate(
            name = "A", countryName = "United States", countryCode = "US", administrativeAreas = emptyList(),
            coordinates = a.coordinates, timeZone = a.timeZone, sourceReference = "test",
            attribution = PlaceSearchAttribution("Test", java.net.URI("https://example.org"), "Test", java.net.URI("https://example.org"), null),
        ))
        val entered = CompletableDeferred<Unit>()
        val release = CompletableDeferred<Unit>()
        val live = FakeSource(CatalogOrigin.LIVE) { entered.complete(Unit); release.await(); CatalogLoadResult.NoData(NoDataReason.EMPTY_SOURCE) }
        val h = harness(live = live, restorer = FakeRestorer(SavedLocationResult.Selected(location)))
        val coordinator = h.coordinator(this)
        coordinator.restoreStartup()
        entered.await()
        val capture = async { coordinator.captureSettledCheckpoint() }
        kotlinx.coroutines.yield()
        assertFalse(capture.isCompleted)
        release.complete(Unit)
        withTimeout(3000) { capture.await() }
        assertNotNull(coordinator.state.value.lastError)
        assertNull(coordinator.state.value.active)
        Unit
    }

    @Test fun captureRechecksAfterReadyNotificationWhenActivationStarts() = runBlocking {
        val entered = CompletableDeferred<Unit>()
        val release = CompletableDeferred<CatalogLoadResult>()
        val simulated = FakeSource(CatalogOrigin.SIMULATED) { entered.complete(Unit); release.await() }
        val coordinator = harness(simulated = simulated).coordinator(this)
        val participant = coordinator.beginAlternateStartup()
        val capture = async { coordinator.captureSettledCheckpoint() }
        kotlinx.coroutines.yield()
        coordinator.finishAlternateStartup(participant)
        val completion = coordinator.requestDebugCatalog(CatalogActivationRequest(a, CatalogOrigin.SIMULATED, DatasetId("later")))
        entered.await()
        assertFalse(capture.isCompleted)
        release.complete(result(simulated.requests.single(), CatalogOrigin.SIMULATED))
        assertTrue(completion.await() is DebugActivationResult.Success)
        withTimeout(3000) { capture.await() }
        assertNotNull(coordinator.state.value.active)
        Unit
    }




    @Test fun exactSelectionAtSampleTieAndReplayIdentityIsExplicit() = runBlocking {
        val tieInstant = Instant.parse("2026-03-08T20:30:00Z")
        val h = harness(clockInstant = tieInstant)
        val coordinator = h.coordinator(this)
        coordinator.committedLocationSelection(a)
        awaitState { coordinator.state.value.active != null }
        val facts = coordinator.state.value.active!!.recording.catalog.facts.map { it.validTime }.distinct().sorted()
        val earlier = facts.last { it.isBefore(tieInstant) }
        val later = facts.first { it.isAfter(tieInstant) }
        assertEquals(30L, java.time.Duration.between(earlier, tieInstant).toMinutes())
        assertEquals(30L, java.time.Duration.between(tieInstant, later).toMinutes())
        assertEquals(tieInstant, coordinator.state.value.active?.selectedInstant)
        try {
            CatalogActivationRequest(a, CatalogOrigin.REPLAY, DatasetId("r"))
            fail("Replay must name its recording")
        } catch (_: IllegalArgumentException) { }
    }

}
