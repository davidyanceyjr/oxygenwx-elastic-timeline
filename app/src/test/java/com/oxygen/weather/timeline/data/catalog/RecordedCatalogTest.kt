package com.oxygen.weather.timeline.data.catalog

import java.time.Instant
import java.time.ZoneId
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class RecordedCatalogTest {
    private val request = CatalogLoadRequest(
        CatalogLocation(LocationId("wx11-chicago-synthetic"), GeoCoordinates(41.8781, -87.6298), ZoneId.of("America/Chicago")),
        DatasetId("wx11-full-sequence-v1"), Instant.parse("2026-03-08T12:00:00.123456789Z"),
    )

    private fun captured(): CatalogRecording = runBlocking {
        val result = SimulatedCatalogSource().load(request) as CatalogLoadResult.Success
        CatalogRecording(result.catalog, result.expectedSupport)
    }

    private fun fixture(): ByteArray = javaClass.getResourceAsStream("/catalog/wx11-full-sequence-v1.json")!!.readBytes()

    @Test fun apparentTemperatureAndSupportRoundTripInVersionSix() {
        val original = captured()
        val first = original.catalog.facts.first()
        val changed = CanonicalWeatherFacts(first.validTime, temperatureC = first.temperatureC,
            apparentTemperatureC = 0.0)
        val catalog = CanonicalCatalog(original.catalog.location, original.catalog.datasetId,
            original.catalog.provenance, original.catalog.asOf,
            listOf(changed) + original.catalog.facts.drop(1))
        val date = first.validTime.atZone(request.location.timeZone).toLocalDate()
        val support = original.expectedSupport.toMutableMap()
        support[date] = original.expectedSupport.getValue(date) +
            (CatalogField.APPARENT_TEMPERATURE_C to ExpectedFieldSupport.Points(setOf(first.validTime)))
        val encoded = RecordedCatalogCodec.encode(CatalogRecording(catalog, support))
        assertEquals(6, com.fasterxml.jackson.databind.ObjectMapper().readTree(encoded).path("schemaVersion").intValue())
        val decoded = (RecordedCatalogCodec.decode(encoded) as RecordingDecodeResult.Success).recording
        assertEquals(0.0, decoded.catalog.facts.first().apparentTemperatureC!!, 0.0)
        assertEquals(setOf(first.validTime),
            (decoded.expectedSupport.getValue(date).getValue(CatalogField.APPARENT_TEMPERATURE_C)
                as ExpectedFieldSupport.Points).instants)
        assertNull((RecordedCatalogCodec.decode(fixture()) as RecordingDecodeResult.Success)
            .recording.catalog.facts.first().apparentTemperatureC)
    }

    @Test fun fixtureRoundTripsAndReplays() = runBlocking {
        val original = captured()
        val encoded = RecordedCatalogCodec.encode(original)
        val decodedCurrent = RecordedCatalogCodec.decode(encoded) as RecordingDecodeResult.Success
        assertEquals(original.catalog, decodedCurrent.recording.catalog)
        assertEquals(encoded.toList(), RecordedCatalogCodec.encode(decodedCurrent.recording).toList())
        val legacyBytes = fixture()
        val decoded = RecordedCatalogCodec.decode(legacyBytes) as RecordingDecodeResult.Success
        val upgradedBytes = RecordedCatalogCodec.encode(decoded.recording)
        assertEquals(6, com.fasterxml.jackson.databind.ObjectMapper().readTree(upgradedBytes).path("schemaVersion").intValue())
        assertTrue(decoded.recording.catalog.facts.all {
            it.events.isEmpty() && it.primaryEventIndex == null && it.sourceWeatherCode == null
        })
        val replay = CatalogSourceRegistry(listOf(RecordedCatalogSource(legacyBytes))).load(CatalogOrigin.REPLAY, request)
        assertTrue(replay is CatalogLoadResult.Success)
        replay as CatalogLoadResult.Success
        assertEquals(CatalogOrigin.REPLAY, replay.catalog.provenance.origin)
        assertEquals(CatalogOrigin.SIMULATED, replay.metadata.replayOriginalOrigin)
        assertEquals(decoded.recording.catalog.facts, replay.catalog.facts)
        assertTrue(decoded.recording.catalog.facts.any { it.thunderstormProbabilityPercent != null })
        assertTrue(decoded.recording.catalog.facts.any { it.rainAmountMillimeters?.valueMillimeters == 0.0 })
        assertTrue(decoded.recording.catalog.facts.any { it.rainAmountMillimeters == null })
    }

    @Test fun badVersionShapeAndIdentityFail() = runBlocking {
        val source = String(fixture(), Charsets.UTF_8)
        fun failure(json: String) = RecordedCatalogCodec.decode(json.toByteArray()) as RecordingDecodeResult.Failure
        assertEquals(RecordingError.UNSUPPORTED_VERSION, failure(source.replace("\"schemaVersion\":1", "\"schemaVersion\":0")).kind)
        assertEquals(RecordingError.MALFORMED, failure(source.replace("\"schemaVersion\":1", "\"schemaVersion\":1,\"schemaVersion\":1")).kind)
        assertEquals(RecordingError.INVALID_VALUE, failure(source.replace("\"timeZone\":\"America/Chicago\"", "\"timeZone\":\"UTC\"")).kind)
        val mismatched = RecordedCatalogSource(fixture()).load(request.copy(asOf = request.asOf.plusSeconds(1)))
        assertEquals("replay:identity_mismatch", (mismatched as CatalogLoadResult.TransportFailure).metadata.detail)
        assertTrue(RecordedCatalogSource(null).load(request) is CatalogLoadResult.NoData)
    }

    @Test fun partialSupportDoesNotBecomeComplete() = runBlocking {
        val original = captured()
        val date = request.asOf.atZone(request.location.timeZone).toLocalDate()
        val fields = original.expectedSupport[date]!!.toMutableMap()
        val selected = original.catalog.facts.first { it.validTime.atZone(request.location.timeZone).toLocalDate() == date }
        fields[CatalogField.VISIBILITY_KM] = ExpectedFieldSupport.Points(setOf(selected.validTime))
        val support = original.expectedSupport.toMutableMap().apply { put(date, fields) }
        val bytes = RecordedCatalogCodec.encode(CatalogRecording(original.catalog, support))
        val outcome = CatalogSourceRegistry(listOf(RecordedCatalogSource(bytes))).load(CatalogOrigin.REPLAY, request)
        assertTrue(outcome is CatalogLoadResult.Partial)
    }

    @Test fun archivedModelMeaningAndPrecisionSurviveReplay() = runBlocking {
        val original = captured()
        val archived = CanonicalCatalog(original.catalog.location, original.catalog.datasetId,
            CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.ARCHIVED_MODEL_FORECAST,
                "provider-model", "archived-run", Instant.parse("2026-03-08T09:00:00.987654321Z")),
            original.catalog.asOf, original.catalog.facts)
        val bytes = RecordedCatalogCodec.encode(CatalogRecording(archived, original.expectedSupport))
        val decoded = (RecordedCatalogCodec.decode(bytes) as RecordingDecodeResult.Success).recording.catalog
        assertEquals(archived, decoded)
        val replay = RecordedCatalogSource(bytes).load(request) as CatalogLoadResult.Success
        assertEquals(CatalogProductKind.ARCHIVED_MODEL_FORECAST, replay.catalog.provenance.productKind)
        assertEquals(CatalogOrigin.LIVE, replay.metadata.replayOriginalOrigin)
        assertEquals(archived.provenance.issuedAt, replay.catalog.provenance.issuedAt)
        assertEquals(123456789, replay.catalog.asOf.nano)
    }

    @Test fun unknownsAndHugeVersionFail() {
        val source = String(fixture(), Charsets.UTF_8)
        fun kind(json: String) = (RecordedCatalogCodec.decode(json.toByteArray()) as RecordingDecodeResult.Failure).kind
        assertEquals(RecordingError.UNSUPPORTED_VERSION,
            kind(source.replace("\"schemaVersion\":1", "\"schemaVersion\":4294967297")))
        assertEquals(RecordingError.INVALID_VALUE,
            kind(source.replace("\"datasetId\":\"wx11-full-sequence-v1\"", "\"datasetId\":\"wx11-full-sequence-v1\",\"futureField\":1")))
        assertEquals(RecordingError.INVALID_VALUE,
            kind(source.replace("\"origin\":\"SIMULATED\"", "\"origin\":\"FUTURE\"")))
        assertEquals(RecordingError.MALFORMED, kind(source + "{}"))
    }
}
