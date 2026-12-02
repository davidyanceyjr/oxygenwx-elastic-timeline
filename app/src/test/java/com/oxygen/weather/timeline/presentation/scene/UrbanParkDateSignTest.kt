package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral
import org.junit.Assert.assertEquals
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
    fun centersBothDateLinesOnTheWoodenArch() {
        val signCenter = centerX(UrbanParkDateSignSurface.weekdayGeometry.face)

        assertEquals(signCenter, centerX(UrbanParkDateSignSurface.weekdayGeometry.textRegion), 0.0001f)
        assertEquals(signCenter, centerX(UrbanParkDateSignSurface.monthDayGeometry.textRegion), 0.0001f)
    }

    private fun centerX(quad: ScenePlaneQuadrilateral): Float =
        (quad.topLeft.x + quad.topRight.x + quad.bottomRight.x + quad.bottomLeft.x) / 4f
}
