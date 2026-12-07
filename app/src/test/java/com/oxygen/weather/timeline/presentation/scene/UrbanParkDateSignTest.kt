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
        assertEquals("Date on tower: Tuesday, January 28.", sign.accessibleDescription)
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
    fun positionsWeekdayAndMonthDateOnTheThirdAndFourthTowerRows() {
        val weekday = UrbanParkDateSignSurface.weekdayGeometry
        val monthDay = UrbanParkDateSignSurface.monthDayGeometry
        val board = monthDay.face

        assertEquals(.287f, weekday.textRegion.topLeft.y, 0.0001f)
        assertEquals(.310f, monthDay.textRegion.topLeft.y, 0.0001f)
        assertTrue(weekday.textRegion.bottomLeft.y < monthDay.textRegion.topLeft.y)
        assertTrue(width(weekday.textRegion) > width(weekday.face) * .75f)
        assertTrue(width(monthDay.textRegion) > width(board) * .75f)
        assertTrue(height(weekday.textRegion) > 0f)
        assertTrue(height(monthDay.textRegion) > 0f)
        assertEquals(.477f, board.topLeft.x, 0.0001f)
        assertEquals(.676f, board.topRight.x, 0.0001f)
        listOf(weekday.textRegion, monthDay.textRegion).forEach { region ->
            assertTrue(region.topLeft.x > board.topLeft.x)
            assertTrue(region.topRight.x < board.topRight.x)
            assertTrue(region.topLeft.y > board.topLeft.y)
            assertTrue(region.topRight.y > board.topRight.y)
            assertTrue(region.bottomLeft.y < board.bottomLeft.y)
            assertTrue(region.bottomRight.y < board.bottomRight.y)
        }
    }

    private fun centerX(quad: ScenePlaneQuadrilateral): Float =
        (quad.topLeft.x + quad.topRight.x + quad.bottomRight.x + quad.bottomLeft.x) / 4f

    private fun width(quad: ScenePlaneQuadrilateral): Float =
        (quad.topRight.x - quad.topLeft.x + quad.bottomRight.x - quad.bottomLeft.x) / 2f

    private fun height(quad: ScenePlaneQuadrilateral): Float =
        (quad.bottomLeft.y - quad.topLeft.y + quad.bottomRight.y - quad.topRight.y) / 2f
}
