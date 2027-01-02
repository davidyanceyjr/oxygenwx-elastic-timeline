package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.CatalogProvenance
import com.oxygen.weather.timeline.data.catalog.CatalogProductKind
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CatalogWindowResult
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.DailyCatalogField
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.ProviderDailySummary
import com.oxygen.weather.timeline.presentation.DailyFixtureResolution
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class SemanticScenePlanLunarModelTest {
    private val zone = ZoneId.of("America/Chicago")
    private val date = LocalDate.parse("2024-04-15")
    private val coordinates = GeoCoordinates(41.8781, -87.6298)

    @Test fun `selected lunar calculation is separate from provider daily phase and events`() {
        val providerPhase = .125
        val rise = Instant.parse("2024-04-15T12:00:00Z")
        val set = Instant.parse("2024-04-16T01:00:00Z")
        val plan = plan(providerPhase, rise, set)
        val firstInstant = Instant.parse("2024-04-15T18:00:00Z")
        val secondInstant = firstInstant.plusSeconds(3_600)

        val first = plan.evaluate(firstInstant)
        val later = plan.evaluate(secondInstant)
        val again = plan.evaluate(firstInstant)

        assertEquals(LunarDayFacts(date, providerPhase, rise, set), first.lunarDay)
        assertEquals(listOf(LunarEvent(date, LunarEventKind.RISE, rise), LunarEvent(date, LunarEventKind.SET, set)),
            first.lunarEvents)
        val dailyBindings = requireNotNull(first.dailyBindings)
        assertEquals(date, dailyBindings.sourceDate)
        assertEquals(providerPhase, (dailyBindings.moonPhase.resolution as DailyFixtureResolution.Supplied).value, 0.0)
        assertEquals(rise, (dailyBindings.moonrise.resolution as DailyFixtureResolution.Supplied).validInstant)
        assertNotNull(first.calculatedLunarState)
        assertEquals(AstronomyEngineLunarModel.calculate(coordinates, firstInstant), first.calculatedLunarState)
        assertEquals(first.calculatedLunarState, again.calculatedLunarState)
        assertEquals(AstronomyEngineLunarModel.calculate(coordinates, secondInstant), later.calculatedLunarState)
    }

    private fun plan(phase: Double, rise: Instant?, set: Instant?): SemanticScenePlan {
        val start = date.atStartOfDay(zone).toInstant()
        val end = date.plusDays(1).atStartOfDay(zone).toInstant()
        val summary = ProviderDailySummary(
            date = date,
            support = AccumulationInterval(start, end),
            moonriseInstant = rise,
            moonsetInstant = set,
            moonPhase = phase,
        )
        val catalog = CanonicalCatalog(
            location = CatalogLocation(LocationId("lunar-test"), coordinates, zone),
            datasetId = DatasetId("lunar-test"),
            provenance = CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST),
            asOf = date.atTime(12, 0).atZone(zone).toInstant(),
            facts = emptyList(),
            dailySummaries = listOf(summary),
        )
        val window = when (val result = CatalogWindow.create(
            catalog = catalog,
            expectedSupport = emptyMap(),
            dailyExpectedSupport = mapOf(date to setOf(
                DailyCatalogField.MOONRISE,
                DailyCatalogField.MOONSET,
                DailyCatalogField.MOON_PHASE,
            )),
        )) {
            is CatalogWindowResult.Success -> result.window
            is CatalogWindowResult.Failure -> error("Lunar test catalog window failed: ${result.error}")
        }
        return SemanticSceneGenerator.generate(catalog, window, window.startInclusive, window.endExclusive)
    }
}
