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
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SemanticScenePlanSolarPositionTest {
    private val zone = ZoneId.of("America/Chicago")
    private val date = LocalDate.parse("2026-11-01")
    private val coordinates = GeoCoordinates(41.8781, -87.6298)
    private val sunrise = Instant.parse("2026-11-01T12:24:00Z")
    private val sunset = Instant.parse("2026-11-01T22:44:00Z")

    @Test fun `selected reading keeps its instant coordinates and event date through the DST fold`() {
        val previousDate = date.minusDays(1)
        val plan = plan(
            summary(previousDate, Instant.parse("2026-10-31T12:27:00Z"), Instant.parse("2026-10-31T22:42:00Z")),
            summary(date, sunrise, sunset),
        )
        val firstOneThirty = Instant.parse("2026-11-01T06:30:00Z")
        val secondOneThirty = Instant.parse("2026-11-01T07:30:00Z")
        val first = plan.evaluate(firstOneThirty)
        val second = plan.evaluate(secondOneThirty)

        assertEquals(firstOneThirty.atZone(zone).toLocalTime(), secondOneThirty.atZone(zone).toLocalTime())
        assertEquals(date, firstOneThirty.atZone(zone).toLocalDate())
        assertEquals(firstOneThirty, first.selectedInstant)
        assertEquals(secondOneThirty, second.selectedInstant)
        assertEquals(coordinates, second.coordinates)
        assertNotNull(second.solarPosition)
        assertEquals(SolarDayEvents(date, sunrise, sunset), second.solarEvents)
        assertEquals(date, second.dailyBindings?.sourceDate)
        assertEquals(zone, second.dailyBindings?.locationTimeZone)
        assertEquals(
            sunrise,
            (second.dailyBindings?.sunrise?.resolution as DailyFixtureResolution.Supplied).validInstant,
        )
        assertEquals(NrelSolarPositionModel.calculate(coordinates, sunrise), second.solarPathAnchors?.sunrise)
        assertEquals(NrelSolarPositionModel.calculate(coordinates, sunset), second.solarPathAnchors?.sunset)
        assertEquals(LightPhase.NIGHT, second.lightPhase)
    }

    @Test fun `phase rules use exact events and the inclusive minus six degree threshold`() {
        val events = SolarDayEvents(date, sunrise, sunset)
        val beforeSunrise = sunrise.minusSeconds(1)
        val afterSunset = sunset.plusSeconds(1)

        assertEquals(LightPhase.DAY, SolarPhaseRules.phaseAt(events, sunrise, -30.0))
        assertEquals(LightPhase.DAY, SolarPhaseRules.phaseAt(events, sunset, -30.0))
        assertEquals(LightPhase.DAWN, SolarPhaseRules.phaseAt(events, beforeSunrise, -5.999999))
        assertEquals(LightPhase.DAWN, SolarPhaseRules.phaseAt(events, beforeSunrise, -6.0))
        assertEquals(LightPhase.NIGHT, SolarPhaseRules.phaseAt(events, beforeSunrise, -6.000001))
        assertEquals(LightPhase.DUSK, SolarPhaseRules.phaseAt(events, afterSunset, -5.999999))
        assertEquals(LightPhase.DUSK, SolarPhaseRules.phaseAt(events, afterSunset, -6.0))
        assertEquals(LightPhase.NIGHT, SolarPhaseRules.phaseAt(events, afterSunset, -6.000001))
        assertEquals(LightPhase.UNAVAILABLE, SolarPhaseRules.phaseAt(null, beforeSunrise, 10.0))
        assertEquals(
            LightPhase.UNAVAILABLE,
            SolarPhaseRules.phaseAt(SolarDayEvents(date, sunset, sunrise), beforeSunrise, 10.0),
        )
    }

    @Test fun `phase intervals begin and end at calculated geometric twilight crossings`() {
        val plan = plan(summary(date, sunrise, sunset))
        val dawnSelection = sunrise.minusSeconds(10 * 60L)
        val dawn = plan.evaluate(dawnSelection)
        assertEquals(LightPhase.DAWN, dawn.lightPhase)
        assertEquals(sunrise, dawn.lightInterval.endExclusive)
        val dawnCrossingElevation = NrelSolarPositionModel.calculate(coordinates, dawn.lightInterval.startInclusive)
            .geometricElevationDegrees
        val beforeDawnElevation = NrelSolarPositionModel.calculate(
            coordinates,
            dawn.lightInterval.startInclusive.minusSeconds(1),
        ).geometricElevationDegrees
        assertTrue(kotlin.math.abs(dawnCrossingElevation - (-6.0)) < .01)
        assertTrue(beforeDawnElevation < -6.0)

        val duskSelection = sunset.plusSeconds(10 * 60L)
        val dusk = plan.evaluate(duskSelection)
        assertEquals(LightPhase.DUSK, dusk.lightPhase)
        assertEquals(sunset.plusNanos(1), dusk.lightInterval.startInclusive)
        val afterDuskElevation = NrelSolarPositionModel.calculate(coordinates, dusk.lightInterval.endExclusive)
            .geometricElevationDegrees
        val beforeDuskElevation = NrelSolarPositionModel.calculate(
            coordinates,
            dusk.lightInterval.endExclusive.minusSeconds(1),
        ).geometricElevationDegrees
        assertTrue(afterDuskElevation < -6.0)
        assertTrue(beforeDuskElevation >= -6.0)
    }

    @Test fun `missing events leave phase and path unavailable while retaining calculated position`() {
        val plan = plan(summary(date, sunrise = null, sunset = null))
        val selected = Instant.parse("2026-11-01T18:00:00Z")
        val reading = plan.evaluate(selected)

        assertEquals(LightPhase.UNAVAILABLE, reading.lightPhase)
        assertNotNull(reading.solarPosition)
        assertNull(reading.solarPathAnchors)
        assertNull(FirstCityTheme.cuePosition(reading, zone, CityTreatment.UNAVAILABLE))
    }

    private fun plan(vararg summaries: ProviderDailySummary): SemanticScenePlan {
        val catalog = CanonicalCatalog(
            location = CatalogLocation(LocationId("solar-test"), coordinates, zone),
            datasetId = DatasetId("solar-test-${summaries.size}"),
            provenance = CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST),
            asOf = date.atTime(12, 0).atZone(zone).toInstant(),
            facts = emptyList(),
            dailySummaries = summaries.toList(),
        )
        val dailySupport = summaries.associate { summary ->
            summary.date to setOf(DailyCatalogField.SUNRISE, DailyCatalogField.SUNSET)
        }
        val window = when (val result = CatalogWindow.create(
            catalog = catalog,
            expectedSupport = emptyMap(),
            dailyExpectedSupport = dailySupport,
        )) {
            is CatalogWindowResult.Success -> result.window
            is CatalogWindowResult.Failure -> error("Solar test catalog window failed: ${result.error}")
        }
        return SemanticSceneGenerator.generate(catalog, window, window.startInclusive, window.endExclusive)
    }

    private fun summary(date: LocalDate, sunrise: Instant?, sunset: Instant?): ProviderDailySummary {
        val start = date.atStartOfDay(zone).toInstant()
        val end = date.plusDays(1).atStartOfDay(zone).toInstant()
        return ProviderDailySummary(
            date = date,
            support = AccumulationInterval(start, end),
            sunriseInstant = sunrise,
            sunsetInstant = sunset,
        )
    }
}
