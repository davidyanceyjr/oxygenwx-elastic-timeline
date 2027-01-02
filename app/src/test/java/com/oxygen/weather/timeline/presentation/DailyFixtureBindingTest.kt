package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.CatalogProvenance
import com.oxygen.weather.timeline.data.catalog.CatalogProductKind
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CatalogWindowResult
import com.oxygen.weather.timeline.data.catalog.DailyCatalogField
import com.oxygen.weather.timeline.data.catalog.DailyValueOrigin
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.ProviderDailySummary
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyFixtureBindingTest {
    @Test
    fun selectedInstantUsesCatalogTimezoneDateAndKeepsSunMoonTimeMeaningsSeparate() {
        val zone = ZoneId.of("America/Los_Angeles")
        val firstDate = LocalDate.parse("2026-01-01")
        val secondDate = firstDate.plusDays(1)
        val firstSummary = summary(
            firstDate,
            zone,
            maximum = 7.0,
            minimum = 0.0,
            sunrise = Instant.parse("2026-01-01T15:00:00Z"),
            sunset = Instant.parse("2026-01-02T01:00:00Z"),
            moonrise = Instant.parse("2026-01-02T09:15:00Z"),
            moonPhase = 0.0,
        )
        val secondSummary = summary(
            secondDate,
            zone,
            maximum = 18.0,
            minimum = 4.0,
            sunrise = Instant.parse("2026-01-02T15:00:00Z"),
            sunset = Instant.parse("2026-01-03T01:00:00Z"),
            moonrise = Instant.parse("2026-01-03T09:15:00Z"),
            moonPhase = 0.25,
        )
        val (catalog, window) = snapshot(
            zone,
            firstDate,
            listOf(firstSummary, secondSummary),
            dailySupport = mapOf(firstDate to DailyCatalogField.entries.toSet(), secondDate to DailyCatalogField.entries.toSet()),
        )
        val resolver = DailyFixtureBindingResolver(catalog, window)

        val beforeLocalMidnight = resolver.resolveSelected(Instant.parse("2026-01-02T07:59:59Z"))
        val atLocalMidnight = resolver.resolveSelected(Instant.parse("2026-01-02T08:00:00Z"))

        assertEquals(firstDate, beforeLocalMidnight.sourceDate)
        assertEquals(zone, beforeLocalMidnight.locationTimeZone)
        assertEquals(7.0, beforeLocalMidnight.temperatureMaxC.suppliedValueOrNull()!!, 0.0)
        assertEquals(0.0, beforeLocalMidnight.temperatureMinC.suppliedValueOrNull()!!, 0.0)
        assertEquals(
            AccumulationInterval(firstDate.atStartOfDay(zone).toInstant(), secondDate.atStartOfDay(zone).toInstant()),
            beforeLocalMidnight.temperatureMaxC.localDateSupport,
        )
        assertEquals(DailyCatalogField.TEMPERATURE_MAX_C, beforeLocalMidnight.temperatureMaxC.field.id)

        val sunrise = beforeLocalMidnight.sunrise.resolution as DailyFixtureResolution.Supplied
        assertEquals(Instant.parse("2026-01-01T15:00:00Z"), sunrise.value)
        assertEquals(sunrise.value, sunrise.validInstant)
        assertEquals(DailyValueOrigin.PROVIDER_SUPPLIED, sunrise.origin)
        assertNull(beforeLocalMidnight.sunrise.localDateSupport)

        val moonrise = beforeLocalMidnight.moonrise.resolution as DailyFixtureResolution.Supplied
        assertEquals(firstDate, beforeLocalMidnight.moonrise.sourceDate)
        assertEquals(Instant.parse("2026-01-02T09:15:00Z"), moonrise.validInstant)
        assertEquals(moonrise.validInstant, moonrise.value)
        assertNull(beforeLocalMidnight.moonrise.localDateSupport)
        assertEquals(0.0, beforeLocalMidnight.moonPhase.suppliedValueOrNull()!!, 0.0)
        assertNull((beforeLocalMidnight.moonPhase.resolution as DailyFixtureResolution.Supplied).validInstant)

        assertEquals(secondDate, atLocalMidnight.sourceDate)
        assertEquals(18.0, atLocalMidnight.temperatureMaxC.suppliedValueOrNull()!!, 0.0)
    }

    @Test
    fun missingDailyExtremeDerivesOnlyFromCompleteHourlySupportAndKeepsBothSupports() {
        val zone = ZoneId.of("America/Chicago")
        val date = LocalDate.parse("2026-10-28")
        val start = date.atStartOfDay(zone).toInstant()
        val hours = (0..2).map { start.plusSeconds(it * 3600L) }
        val facts = listOf(2.0, 8.0, 5.0).mapIndexed { index, value ->
            CanonicalWeatherFacts(hours[index], temperatureC = value)
        }
        val summary = summary(date, zone, maximum = null, minimum = 1.0)
        val (catalog, window) = snapshot(
            zone,
            date,
            listOf(summary),
            facts = facts,
            hourlySupport = mapOf(date to mapOf(
                CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(hours.toSet()),
            )),
            dailySupport = mapOf(date to setOf(DailyCatalogField.TEMPERATURE_MAX_C, DailyCatalogField.TEMPERATURE_MIN_C)),
        )

        val bindings = DailyFixtureBindingResolver(catalog, window).resolveDate(date)
        val maximum = bindings.temperatureMaxC.resolution as DailyFixtureResolution.Supplied
        val minimum = bindings.temperatureMinC.resolution as DailyFixtureResolution.Supplied

        assertEquals(8.0, maximum.value, 0.0)
        assertEquals(DailyValueOrigin.DERIVED, maximum.origin)
        assertEquals(hours.toSet(), (maximum.derivationSupport as ExpectedFieldSupport.Points).instants)
        assertEquals(1.0, minimum.value, 0.0)
        assertEquals(DailyValueOrigin.PROVIDER_SUPPLIED, minimum.origin)
        assertNull(minimum.derivationSupport)
        val fullLocalDay = AccumulationInterval(start, date.plusDays(1).atStartOfDay(zone).toInstant())
        assertEquals(fullLocalDay, bindings.temperatureMaxC.localDateSupport)
        assertEquals(fullLocalDay, bindings.temperatureMinC.localDateSupport)
        assertFalse(maximum.derivationSupport == bindings.temperatureMaxC.localDateSupport)

        val incompleteFacts = facts.dropLast(1)
        val (incompleteCatalog, incompleteWindow) = snapshot(
            zone,
            date,
            listOf(summary),
            facts = incompleteFacts,
            hourlySupport = mapOf(date to mapOf(
                CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(hours.toSet()),
            )),
            dailySupport = mapOf(date to setOf(DailyCatalogField.TEMPERATURE_MAX_C, DailyCatalogField.TEMPERATURE_MIN_C)),
        )
        val missing = DailyFixtureBindingResolver(incompleteCatalog, incompleteWindow)
            .resolveDate(date).temperatureMaxC.resolution
        assertTrue(missing is DailyFixtureResolution.Missing)
        assertNull(DailyFixtureBindingResolver(incompleteCatalog, incompleteWindow)
            .resolveDate(date).temperatureMaxC.suppliedValueOrNull())
    }

    @Test
    fun missingSummaryFieldAndUnsupportedFieldStayDistinct() {
        val zone = ZoneId.of("Pacific/Auckland")
        val date = LocalDate.parse("2026-04-10")
        val start = date.atStartOfDay(zone).toInstant()
        val summary = ProviderDailySummary(
            date = date,
            support = AccumulationInterval(start, date.plusDays(1).atStartOfDay(zone).toInstant()),
            sunriseInstant = Instant.parse("2026-04-10T06:00:00Z"),
            moonPhase = 0.0,
        )
        val (catalog, window) = snapshot(
            zone,
            date,
            listOf(summary),
            dailySupport = mapOf(date to setOf(
                DailyCatalogField.TEMPERATURE_MAX_C,
                DailyCatalogField.SUNRISE,
                DailyCatalogField.SUNSET,
                DailyCatalogField.MOON_PHASE,
            )),
        )
        val bindings = DailyFixtureBindingResolver(catalog, window).resolveDate(date)

        assertTrue(bindings.temperatureMaxC.resolution is DailyFixtureResolution.Missing)
        assertTrue(bindings.sunrise.resolution is DailyFixtureResolution.Supplied)
        assertTrue(bindings.sunset.resolution is DailyFixtureResolution.Missing)
        assertTrue(bindings.moonrise.resolution is DailyFixtureResolution.Unsupported)
        assertEquals(0.0, bindings.moonPhase.suppliedValueOrNull()!!, 0.0)

        val absentDateBindings = DailyFixtureBindingResolver(catalog, window).resolveDate(date.plusDays(30))
        assertEquals(
            DailyBindingMissingReason.SOURCE_DATE_OUTSIDE_WINDOW,
            (absentDateBindings.sunrise.resolution as DailyFixtureResolution.Missing).reason,
        )
    }

    private fun snapshot(
        zone: ZoneId,
        anchor: LocalDate,
        summaries: List<ProviderDailySummary>,
        facts: List<CanonicalWeatherFacts> = emptyList(),
        hourlySupport: Map<LocalDate, Map<CatalogField, ExpectedFieldSupport>> = emptyMap(),
        dailySupport: Map<LocalDate, Set<DailyCatalogField>> = emptyMap(),
    ): Pair<CanonicalCatalog, CatalogWindow> {
        val catalog = CanonicalCatalog(
            location = CatalogLocation(LocationId("daily-binding-test"), GeoCoordinates(-41.0, 174.0), zone),
            datasetId = DatasetId("daily-binding-$anchor"),
            provenance = CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST),
            asOf = anchor.atTime(12, 0).atZone(zone).toInstant(),
            facts = facts,
            dailySummaries = summaries,
        )
        val expectedDaily = dailySupport + summaries.associate { it.date to dailySupport[it.date].orEmpty() }
        val window = when (val result = CatalogWindow.create(
            catalog = catalog,
            expectedSupport = hourlySupport,
            dailyExpectedSupport = expectedDaily,
        )) {
            is CatalogWindowResult.Success -> result.window
            is CatalogWindowResult.Failure -> error("Daily binding test catalog window failed: ${result.error}")
        }
        return catalog to window
    }

    private fun summary(
        date: LocalDate,
        zone: ZoneId,
        maximum: Double?,
        minimum: Double? = null,
        sunrise: Instant? = null,
        sunset: Instant? = null,
        moonrise: Instant? = null,
        moonset: Instant? = null,
        moonPhase: Double? = null,
    ) = ProviderDailySummary(
        date = date,
        support = AccumulationInterval(date.atStartOfDay(zone).toInstant(), date.plusDays(1).atStartOfDay(zone).toInstant()),
        temperatureMaxC = maximum,
        temperatureMinC = minimum,
        sunriseInstant = sunrise,
        sunsetInstant = sunset,
        moonriseInstant = moonrise,
        moonsetInstant = moonset,
        moonPhase = moonPhase,
    )
}
