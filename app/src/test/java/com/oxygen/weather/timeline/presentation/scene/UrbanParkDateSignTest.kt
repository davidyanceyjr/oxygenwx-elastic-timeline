package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

internal class UrbanParkDateSignTest {
    @Test
    fun formatsTheSelectedLocationDateInTheReferenceStyle() {
        val sign = UrbanParkDateSign(
            selectedInstant = Instant.parse("2025-01-29T05:30:00Z"),
            zone = ZoneId.of("America/Chicago"),
        )

        assertEquals(LocalDate.parse("2025-01-28"), sign.selectedDate)
        assertEquals("TUE", sign.weekdayLabel)
        assertEquals("JAN 28", sign.monthDayLabel)
        assertEquals("TUE JAN 28", sign.displayText)
        assertEquals("Date on sign: Tuesday, January 28.", sign.accessibleDescription)
    }

    @Test
    fun changesWhenTheSelectedInstantCrossesLocalMidnight() {
        val zone = ZoneId.of("America/Chicago")
        val beforeMidnight = UrbanParkDateSign(
            selectedInstant = Instant.parse("2025-01-29T05:59:00Z"),
            zone = zone,
        )
        val afterMidnight = UrbanParkDateSign(
            selectedInstant = Instant.parse("2025-01-29T06:01:00Z"),
            zone = zone,
        )

        assertEquals("TUE JAN 28", beforeMidnight.displayText)
        assertEquals("WED JAN 29", afterMidnight.displayText)
    }

    @Test
    fun followsTheSelectedLocationZoneAcrossMonthAndYearBoundary() {
        val zone = ZoneId.of("America/Chicago")
        val beforeNewYear = UrbanParkDateSign(
            selectedInstant = Instant.parse("2026-01-01T05:59:00Z"),
            zone = zone,
        )
        val afterNewYear = UrbanParkDateSign(
            selectedInstant = Instant.parse("2026-01-01T06:01:00Z"),
            zone = zone,
        )

        assertEquals("WED DEC 31", beforeNewYear.displayText)
        assertEquals("THU JAN 1", afterNewYear.displayText)
    }

    @Test
    fun alignsWeekdayToArchAndMonthDayToCounterclockwiseSlantedBoard() {
        val weekday = UrbanParkDateSignSurface.weekdayGeometry
        val monthDay = UrbanParkDateSignSurface.monthDayGeometry
        val board = monthDay.face

        assertEquals(centerX(weekday.face), centerX(weekday.textRegion), 0.0001f)
        assertEquals(centerX(board), centerX(monthDay.textRegion), 0.0001f)
        assertTrue(weekday.textRegion.topRight.y < weekday.textRegion.topLeft.y)
        assertTrue(weekday.textRegion.bottomRight.y < weekday.textRegion.bottomLeft.y)
        assertTrue(monthDay.textRegion.topRight.y < monthDay.textRegion.topLeft.y)
        assertTrue(monthDay.textRegion.bottomRight.y < monthDay.textRegion.bottomLeft.y)
        assertTrue(monthDay.textRegion.topLeft.x > board.topLeft.x)
        assertTrue(monthDay.textRegion.topRight.x < board.topRight.x)
        assertTrue(monthDay.textRegion.topLeft.y > board.topLeft.y)
        assertTrue(monthDay.textRegion.topRight.y > board.topRight.y)
        assertTrue(monthDay.textRegion.bottomLeft.y < board.bottomLeft.y)
        assertTrue(monthDay.textRegion.bottomRight.y < board.bottomRight.y)
    }

    private fun centerX(quad: ScenePlaneQuadrilateral): Float =
        (quad.topLeft.x + quad.topRight.x + quad.bottomRight.x + quad.bottomLeft.x) / 4f
}
