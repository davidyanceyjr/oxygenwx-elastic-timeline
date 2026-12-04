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
        assertEquals("Tuesday", sign.weekdayLabel)
        assertEquals("JANUARY 28", sign.monthDayLabel)
        assertEquals("Tuesday JANUARY 28", sign.displayText)
        assertEquals("Date on sign: Tuesday, January 28.", sign.accessibleDescription)
    }

    @Test
    fun spellsOutTheEntireMonthName() {
        val sign = UrbanParkDateSign(
            selectedInstant = Instant.parse("2025-09-30T12:00:00Z"),
            zone = ZoneId.of("UTC"),
        )

        assertEquals("Tuesday", sign.weekdayLabel)
        assertEquals("SEPTEMBER 30", sign.monthDayLabel)
    }

    @Test
    fun showsSaturdayAsTheFullWeekdayName() {
        val sign = UrbanParkDateSign(
            selectedInstant = Instant.parse("2025-01-04T12:00:00Z"),
            zone = ZoneId.of("UTC"),
        )

        assertEquals("Saturday", sign.weekdayLabel)
        assertEquals("Saturday JANUARY 4", sign.displayText)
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

        assertEquals("Tuesday JANUARY 28", beforeMidnight.displayText)
        assertEquals("Wednesday JANUARY 29", afterMidnight.displayText)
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

        assertEquals("Wednesday DECEMBER 31", beforeNewYear.displayText)
        assertEquals("Thursday JANUARY 1", afterNewYear.displayText)
    }

    @Test
    fun positionsFullWeekdayLeftAndMatchesCrossboardTextPerspective() {
        val weekday = UrbanParkDateSignSurface.weekdayGeometry
        val monthDay = UrbanParkDateSignSurface.monthDayGeometry
        val board = monthDay.face

        assertEquals(
            -9f,
            (centerX(weekday.textRegion) - centerX(monthDay.textRegion)) * 1440f,
            0.001f,
        )
        assertEquals(11f, (weekday.textRegion.topLeft.y - .4778f) * 2960f, 0.001f)
        assertEquals(centerX(board), centerX(monthDay.textRegion), 0.0001f)
        assertTrue(width(weekday.textRegion) > width(weekday.face) * .75f)
        assertEquals(
            .0349f,
            (weekday.textRegion.topLeft.y - weekday.textRegion.topRight.y) /
                (weekday.textRegion.topRight.x - weekday.textRegion.topLeft.x),
            0.0001f,
        )
        assertTrue(width(monthDay.textRegion) > width(board) * .9f)
        assertTrue(height(monthDay.textRegion) > height(board) * .8f)
        assertTrue(weekday.textRegion.topRight.y < weekday.textRegion.topLeft.y)
        assertTrue(weekday.textRegion.bottomRight.y < weekday.textRegion.bottomLeft.y)
        assertTrue(monthDay.textRegion.topRight.y < monthDay.textRegion.topLeft.y)
        assertTrue(monthDay.textRegion.bottomRight.y < monthDay.textRegion.bottomLeft.y)
        assertTrue(weekday.textRegion.topLeft.x > weekday.face.topLeft.x)
        assertTrue(weekday.textRegion.topRight.x < weekday.face.topRight.x)
        assertTrue(monthDay.textRegion.topLeft.x > board.topLeft.x)
        assertTrue(monthDay.textRegion.topRight.x < board.topRight.x)
        assertTrue(monthDay.textRegion.topLeft.y > board.topLeft.y)
        assertTrue(monthDay.textRegion.topRight.y > board.topRight.y)
        assertTrue(monthDay.textRegion.bottomLeft.y < board.bottomLeft.y)
        assertTrue(monthDay.textRegion.bottomRight.y < board.bottomRight.y)
    }

    private fun centerX(quad: ScenePlaneQuadrilateral): Float =
        (quad.topLeft.x + quad.topRight.x + quad.bottomRight.x + quad.bottomLeft.x) / 4f

    private fun width(quad: ScenePlaneQuadrilateral): Float =
        (quad.topRight.x - quad.topLeft.x + quad.bottomRight.x - quad.bottomLeft.x) / 2f

    private fun height(quad: ScenePlaneQuadrilateral): Float =
        (quad.bottomLeft.y - quad.topLeft.y + quad.bottomRight.y - quad.topRight.y) / 2f
}
