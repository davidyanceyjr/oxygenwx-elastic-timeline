package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FixedLocalDayAxisTest {
    private val chicago = ZoneId.of("America/Chicago")

    private enum class MarkerEvent { CLEAR, NIGHT, RAIN }

    @Test
    fun normalDayUsesFullWidthAndExcludesTerminalMidnightFromSelection() {
        val date = LocalDate.parse("2026-06-15")
        val bounds = InstantTimeAxis.localDayBounds(date, chicago)
        val supported = SupportedTimeInterval(bounds.startInclusive, bounds.endExclusive.minusNanos(1))
        val noon = date.atTime(12, 0).atZone(chicago).toInstant()

        assertEquals(0.0, FixedLocalDayAxis.xForInstant(bounds.startInclusive, bounds, 360.0), 0.0)
        assertEquals(180.0, FixedLocalDayAxis.xForInstant(noon, bounds, 360.0), 0.0)
        assertEquals(360.0, FixedLocalDayAxis.xForInstant(bounds.endExclusive, bounds, 360.0), 0.0)
        assertEquals(bounds.endExclusive.minusNanos(1), FixedLocalDayAxis.instantAtX(360.0, bounds, 360.0, supported))
        val before = FixedLocalDayAxis.instantAtX(160.0, bounds, 360.0, supported)
        val after = FixedLocalDayAxis.instantAtX(200.0, bounds, 360.0, supported)
        assertTrue(after.isAfter(before))
    }

    @Test
    fun catalogCoverageClampsSelectionWithinTheDisplayedDate() {
        val bounds = InstantTimeAxis.localDayBounds(LocalDate.parse("2026-06-15"), chicago)
        val coverageStart = bounds.startInclusive.plusSeconds(8 * 3600L)
        val coverageEnd = bounds.startInclusive.plusSeconds(20 * 3600L)
        val supported = SupportedTimeInterval(coverageStart, coverageEnd)

        assertEquals(coverageStart, FixedLocalDayAxis.instantAtX(0.0, bounds, 360.0, supported))
        assertEquals(coverageEnd, FixedLocalDayAxis.instantAtX(360.0, bounds, 360.0, supported))
    }

    @Test
    fun springForwardAndFallBackDaysUseTheirTrueElapsedWidthsAndRealHourTicks() {
        val springDate = LocalDate.parse("2026-03-08")
        val fallDate = LocalDate.parse("2026-11-01")
        val spring = InstantTimeAxis.localDayBounds(springDate, chicago)
        val fall = InstantTimeAxis.localDayBounds(fallDate, chicago)
        val springTicks = FixedLocalDayAxis.hourlyTicks(springDate, chicago)
        val fallTicks = FixedLocalDayAxis.hourlyTicks(fallDate, chicago)

        assertEquals(23 * 3600.0, InstantTimeAxis.elapsedSecondsBetween(spring.startInclusive, spring.endExclusive), 0.0)
        assertEquals(25 * 3600.0, InstantTimeAxis.elapsedSecondsBetween(fall.startInclusive, fall.endExclusive), 0.0)
        assertEquals(23, springTicks.size)
        assertFalse(springTicks.any { it.localDateTime.hour == 2 })
        val repeated = fallTicks.filter { it.localDateTime.hour == 1 }
        assertEquals(2, repeated.size)
        assertTrue(repeated.all { it.ambiguous })
        assertNotEquals(repeated[0].offset, repeated[1].offset)
        assertTrue(repeated[0].instant < repeated[1].instant)
        assertEquals(11.0 / 23.0 * 360.0,
            FixedLocalDayAxis.xForInstant(springDate.atTime(12, 0).atZone(chicago).toInstant(), spring, 360.0),
            0.0001)
    }

    @Test
    fun fixtureCoordinatesStayInsideTheSelectedFixedDay() {
        assertEquals(90.0, FixedLocalDayAxis.xForFixtureHour(42.0, 36.0, 360.0), 0.0)
        assertEquals(42.0, FixedLocalDayAxis.fixtureHourAtX(90.0, 36.0, 360.0, 47.0), 0.0)
        assertTrue(
            FixedLocalDayAxis.fixtureHourAtX(100.0, 36.0, 360.0, 47.0) >
                FixedLocalDayAxis.fixtureHourAtX(90.0, 36.0, 360.0, 47.0),
        )
        assertEquals(47.0, FixedLocalDayAxis.fixtureHourAtX(360.0, 24.0, 360.0, 47.0), 0.0)
        assertEquals(24.0, FixedLocalDayAxis.fixtureDayStart(47.75), 0.0)
        assertEquals(
            24.0 + 8.0 + 15.0 / 60.0 + 30.0 / 3600.0,
            FixedLocalDayAxis.fixtureHourForDayAndTime(24.0, LocalTime.of(8, 15, 30)),
            0.0000001,
        )
    }

    @Test
    fun eventMarkersRestartAfterMissingSamplesAndCompareEventIdentity() {
        val candidates = listOf(
            HourlyWeatherCandidate(0, MarkerEvent.CLEAR, WeatherSymbolId.SUNNY),
            HourlyWeatherCandidate(1, MarkerEvent.CLEAR, WeatherSymbolId.SUNNY),
            HourlyWeatherCandidate<Int, MarkerEvent>(2, null, null),
            HourlyWeatherCandidate(3, MarkerEvent.CLEAR, WeatherSymbolId.SUNNY),
            // Distinct source events remain distinct even when their rendered glyph is shared.
            HourlyWeatherCandidate(4, MarkerEvent.NIGHT, WeatherSymbolId.SUNNY),
            HourlyWeatherCandidate(5, MarkerEvent.NIGHT, WeatherSymbolId.SUNNY),
            HourlyWeatherCandidate(6, MarkerEvent.RAIN, WeatherSymbolId.RAIN, startsNewSequence = true),
        )

        assertEquals(
            listOf(
                HourlyWeatherMarker(0, MarkerEvent.CLEAR, WeatherSymbolId.SUNNY),
                HourlyWeatherMarker(3, MarkerEvent.CLEAR, WeatherSymbolId.SUNNY),
                HourlyWeatherMarker(4, MarkerEvent.NIGHT, WeatherSymbolId.SUNNY),
                HourlyWeatherMarker(6, MarkerEvent.RAIN, WeatherSymbolId.RAIN),
            ),
            hourlyWeatherChangeMarkers(candidates),
        )
    }

    @Test
    fun fixtureMarkersRetainSourceHourAndOnlyMarkConditionChanges() {
        val source = ForecastSource.sample
        val expected = source.hours.mapIndexedNotNull { index, hour ->
            if (index == 0 || hour.condition != source.hours[index - 1].condition) {
                hour.time to hour.condition
            } else null
        }

        val markers = fixtureHourlyWeatherChangeMarkers(source)

        assertEquals(expected, markers.map { it.time to it.eventIdentity })
        assertTrue(markers.all { marker -> source.hours.any { it.time == marker.time } })
    }

    @Test
    fun hourlyEntryTargetsCurrentLocalTimeAndClampsOrFallsBackWithinCoverage() {
        val date = LocalDate.parse("2026-06-15")
        val bounds = InstantTimeAxis.localDayBounds(date, chicago)
        val now = date.atTime(10, 30).atZone(chicago).toInstant()
        val coverageStart = date.atTime(11, 0).atZone(chicago).toInstant()
        val coverageEnd = date.plusDays(1).atStartOfDay(chicago).toInstant().minusNanos(1)
        val interval = SupportedTimeInterval(coverageStart, coverageEnd)

        val completeDay = InstantTimeAxis.localDayBounds(date, chicago)
        val fullDateSelection = resolveCatalogHourlyEntry(
            date, now, chicago, listOf(date),
            SupportedTimeInterval(completeDay.startInclusive, completeDay.endExclusive.minusNanos(1)),
        )
        assertEquals(now, fullDateSelection.instant)
        assertEquals(null, fullDateSelection.notice)

        val partialDate = resolveCatalogHourlyEntry(date, now, chicago, listOf(date), interval)
        assertEquals(coverageStart, partialDate.instant)
        assertEquals(CatalogHourlyEntryNotice.COVERAGE_CLAMPED, partialDate.notice)
        assertEquals(now, partialDate.requestedInstant)

        val nextDate = date.plusDays(1)
        val fallbackInterval = SupportedTimeInterval(
            date.atTime(6, 0).atZone(chicago).toInstant(), coverageEnd,
        )
        val fallback = resolveCatalogHourlyEntry(nextDate, now, chicago, listOf(date), fallbackInterval)
        assertEquals(date.atTime(10, 30).atZone(chicago).toInstant(), fallback.instant)
        assertEquals(CatalogHourlyEntryNotice.OUT_OF_WINDOW_FALLBACK, fallback.notice)
        assertTrue(fallback.requestedInstant > bounds.endExclusive)

        val noTargetTime = resolveCatalogHourlyEntry(nextDate, now, chicago, listOf(date), interval)
        assertEquals(coverageStart, noTargetTime.instant)
        assertEquals(CatalogHourlyEntryNotice.NO_IN_CATALOG_TARGET_TIME, noTargetTime.notice)
    }
}
