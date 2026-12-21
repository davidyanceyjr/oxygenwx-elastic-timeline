package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePlane
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UrbanParkLocationSignTest {
    @Test
    fun presentClockUsesTheSelectedLocationsZone() {
        val now = Instant.parse("2026-12-04T19:04:00Z")

        val florence = UrbanParkLocationSign("Florence, Tuscany, Italy", now, ZoneId.of("Europe/Rome"))
        val newYork = UrbanParkLocationSign("New York, New York, United States", now, ZoneId.of("America/New_York"))

        assertEquals("8:04 PM", florence.currentTimeLabel)
        assertEquals("2:04 PM", newYork.currentTimeLabel)
    }

    @Test
    fun locationLabelIsNormalizedAndKeptWithItsAdministrativeContext() {
        val sign = UrbanParkLocationSign(
            "  San Cristóbal   de La Laguna, Canarias, Spain  ",
            Instant.parse("2026-12-04T19:04:00Z"),
            ZoneId.of("Atlantic/Canary"),
        )

        assertEquals("San Cristóbal de La Laguna, Canarias, Spain", sign.locationText)
        assertEquals("San Cristóbal de La Laguna", sign.cityText)
        assertEquals("Canarias, Spain", sign.administrativeAreaText)
        assertTrue(sign.accessibleDescription.contains("Location on sign: San Cristóbal de La Laguna, Canarias, Spain"))
        assertTrue(sign.accessibleDescription.contains("Local time on mural: 7:04 PM"))
    }

    @Test
    fun optionalPopulationAppearsAsACompactSignLineAndUpdatesWithTheSelectedLocation() {
        val florence = UrbanParkLocationSign(
            "Florence, AL",
            Instant.parse("2026-12-04T19:04:00Z"),
            ZoneId.of("America/Chicago"),
            population = 40026,
            precipitationChancePercent = 74.6,
        )
        val anotherLocation = florence.copy(
            locationLabel = "Smalltown, AL", population = 1200, precipitationChancePercent = 0.0,
        )
        val unknownValues = florence.copy(population = null, precipitationChancePercent = null)

        assertEquals("Pop. 40026", florence.populationText)
        assertEquals("Pop. 1200", anotherLocation.populationText)
        assertEquals("Precip. 75%", florence.precipitationChanceText)
        assertEquals("Precip. 0%", anotherLocation.precipitationChanceText)
        assertEquals(null, unknownValues.populationText)
        assertEquals(null, unknownValues.precipitationChanceText)
        assertTrue(florence.accessibleDescription.contains("Population: 40026."))
        assertTrue(florence.accessibleDescription.contains("Precip. 75%."))
        assertTrue(!unknownValues.accessibleDescription.contains("Population:"))
        assertTrue(!unknownValues.accessibleDescription.contains("Precip."))
    }

    @Test
    fun locationSignKeepsTheFullLabelAndShowsCityAndStateAsOneCrosspieceLine() {
        val sign = UrbanParkLocationSign(
            "Chicago, IL",
            Instant.parse("2026-12-04T19:04:00Z"),
            ZoneId.of("America/Chicago"),
        )

        assertEquals("Chicago, IL", sign.locationText)
        assertEquals("Chicago", sign.cityText)
        assertEquals("IL", sign.administrativeAreaText)
        assertEquals(ScenePlane.MIDDLEGROUND, UrbanParkLocationSurface.locationValue.plane)
    }

    @Test
    fun welcomeAndLocationFixturesFitTogetherInsideTheWhiteKioskPlacard() {
        val board = UrbanParkLocationSurface.board
        val surfaces = listOf(
            UrbanParkLocationSurface.welcome,
            UrbanParkLocationSurface.locationValue,
            UrbanParkLocationSurface.populationValue,
            UrbanParkLocationSurface.precipitationValue,
        )

        assertEquals("Welcome", UrbanParkLocationSurface.WELCOME_LABEL)
        assertEquals(0xFF334A61, UrbanParkLocationSurface.DAY_TEXT_COLOR)
        assertEquals(0xFFFFE6AC, UrbanParkLocationSurface.NIGHT_TEXT_COLOR)
        assertEquals(.618f, board.topLeft.x, 0.0001f)
        assertEquals(.754f, board.topRight.x, 0.0001f)
        assertTrue(board.topRight.x < .768f)
        assertEquals(.636f, board.bottomLeft.y, 0.0001f)
        assertTrue(surfaces.all { it.plane == ScenePlane.MIDDLEGROUND })
        assertTrue(surfaces.all { surface ->
            val region = surface.textRegion
            region.topLeft.x > board.topLeft.x && region.topRight.x < board.topRight.x &&
                region.bottomLeft.x > board.bottomLeft.x && region.bottomRight.x < board.bottomRight.x &&
                region.topLeft.y > board.topLeft.y && region.topRight.y > board.topRight.y &&
                region.bottomLeft.y < board.bottomLeft.y && region.bottomRight.y < board.bottomRight.y
        })
        val regions = surfaces.map { it.textRegion }
        assertTrue(regions.zipWithNext().all { (upper, lower) ->
            upper.bottomLeft.y < lower.topLeft.y && upper.bottomRight.y < lower.topRight.y
        })
    }
}
