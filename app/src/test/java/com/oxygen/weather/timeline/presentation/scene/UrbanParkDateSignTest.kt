package com.oxygen.weather.timeline.presentation.scene

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

internal class UrbanParkDateSignTest {
    @Test
    fun formatsTheCurrentLocationDateInTheReferenceStyle() {
        val sign = UrbanParkDateSign(
            currentInstant = Instant.parse("2025-01-29T05:30:00Z"),
            zone = ZoneId.of("America/Chicago"),
        )

        assertEquals(LocalDate.parse("2025-01-28"), sign.currentDate)
        assertEquals("JANUARY 28", sign.monthDayLabel)
        assertEquals("Current date on mural: Tuesday, January 28.", sign.accessibleDescription)
    }

    @Test
    fun spellsOutTheMonthOnTheMuralLine() {
        val sign = UrbanParkDateSign(
            currentInstant = Instant.parse("2025-09-30T12:00:00Z"),
            zone = ZoneId.of("UTC"),
        )

        assertEquals("SEPTEMBER 30", sign.monthDayLabel)
    }

    @Test
    fun formatsMonthAndDateWithoutAWeekday() {
        val sign = UrbanParkDateSign(
            currentInstant = Instant.parse("2025-01-04T12:00:00Z"),
            zone = ZoneId.of("UTC"),
        )

        assertEquals("JANUARY 4", sign.monthDayLabel)
    }

    @Test
    fun changesWhenTheCurrentInstantCrossesLocalMidnight() {
        val zone = ZoneId.of("America/Chicago")
        val beforeMidnight = UrbanParkDateSign(
            currentInstant = Instant.parse("2025-01-29T05:59:00Z"),
            zone = zone,
        )
        val afterMidnight = UrbanParkDateSign(
            currentInstant = Instant.parse("2025-01-29T06:01:00Z"),
            zone = zone,
        )

        assertEquals("JANUARY 28", beforeMidnight.monthDayLabel)
        assertEquals("JANUARY 29", afterMidnight.monthDayLabel)
    }

    @Test
    fun muralDateAndClockCanBothReflectTheFocusedInstantAcrossLocalMidnight() {
        val zone = ZoneId.of("America/Chicago")
        val focused = Instant.parse("2025-01-29T06:30:00Z")
        val date = UrbanParkDateSign(focused, zone)
        val clock = UrbanParkLocationSign("Chicago, IL", focused, zone)

        assertEquals("JANUARY 29", date.monthDayLabel)
        assertEquals("12:30 AM", clock.currentTimeLabel)
    }

    @Test
    fun followsTheCurrentLocationZoneAcrossMonthAndYearBoundary() {
        val zone = ZoneId.of("America/Chicago")
        val beforeNewYear = UrbanParkDateSign(
            currentInstant = Instant.parse("2026-01-01T05:59:00Z"),
            zone = zone,
        )
        val afterNewYear = UrbanParkDateSign(
            currentInstant = Instant.parse("2026-01-01T06:01:00Z"),
            zone = zone,
        )

        assertEquals("DECEMBER 31", beforeNewYear.monthDayLabel)
        assertEquals("JANUARY 1", afterNewYear.monthDayLabel)
    }

}
