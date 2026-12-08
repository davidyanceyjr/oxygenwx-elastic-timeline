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
        assertTrue(sign.accessibleDescription.contains("Location on blue sign: San Cristóbal de La Laguna, Canarias, Spain"))
        assertTrue(sign.accessibleDescription.contains("Local time on tower: 7:04 PM"))
    }

    @Test
    fun optionalPopulationAppearsAsACompactSignLineAndUpdatesWithTheSelectedLocation() {
        val florence = UrbanParkLocationSign(
            "Florence, AL",
            Instant.parse("2026-12-04T19:04:00Z"),
            ZoneId.of("America/Chicago"),
            population = 40026,
        )
        val anotherLocation = florence.copy(locationLabel = "Smalltown, AL", population = 1200)
        val unknownPopulation = florence.copy(population = null)

        assertEquals("POP: 40026", florence.populationText)
        assertEquals("POP: 1200", anotherLocation.populationText)
        assertEquals(null, unknownPopulation.populationText)
        assertTrue(florence.accessibleDescription.contains("Population: 40026."))
        assertTrue(!unknownPopulation.accessibleDescription.contains("Population:"))
    }

    @Test
    fun locationLinesStackOnTheBlueSign() {
        val regions = listOf(
            UrbanParkLocationSurface.cityValue,
            UrbanParkLocationSurface.administrativeAreaValue,
        )

        assertTrue(regions.all { it.plane == ScenePlane.FOREGROUND })
        assertTrue(regions.zipWithNext().all { (upper, lower) ->
            upper.textRegion.bottomLeft.y <= lower.textRegion.topLeft.y
        })
    }

    @Test
    fun welcomeHeadingUsesTheProjectedWoodenHeaderAboveTheLocation() {
        val heading = UrbanParkLocationSurface.welcomeTo
        val population = UrbanParkLocationSurface.populationValue
        val location = UrbanParkLocationSurface.cityValue
        val board = UrbanParkLocationSurface.board

        assertEquals("Welcome To", UrbanParkLocationSurface.WELCOME_TO_LABEL)
        assertEquals(ScenePlane.FOREGROUND, heading.plane)
        assertEquals(location.plane, heading.plane)
        assertTrue(heading.textRegion.topLeft.x > heading.face.topLeft.x)
        assertTrue(heading.textRegion.topRight.x < heading.face.topRight.x)
        assertTrue(heading.textRegion.topRight.x - heading.textRegion.topLeft.x > .18f)
        assertTrue(heading.textRegion.bottomLeft.y < board.topLeft.y)
        assertTrue(heading.textRegion.topLeft.y < location.textRegion.topLeft.y)
        assertTrue(heading.textRegion.topLeft.y > heading.textRegion.topRight.y)
        assertTrue(population.textRegion.bottomLeft.y < heading.textRegion.topLeft.y)
        assertTrue(population.textRegion.topRight.x - population.textRegion.topLeft.x > .10f)
        assertTrue(population.textRegion.bottomRight.x - population.textRegion.bottomLeft.x > .13f)
        assertEquals(
            (population.textRegion.topLeft.x + population.textRegion.topRight.x) / 2f,
            (population.textRegion.bottomLeft.x + population.textRegion.bottomRight.x) / 2f,
            .002f,
        )
        assertTrue(population.textRegion.topLeft.y > population.textRegion.topRight.y)
        assertTrue(population.textRegion.bottomLeft.y > population.textRegion.bottomRight.y)
        assertTrue(population.textRegion.topLeft.x > population.face.topLeft.x)
        assertTrue(population.textRegion.topRight.x < population.face.topRight.x)
        assertTrue(population.textRegion.bottomLeft.x > population.face.bottomLeft.x)
        assertTrue(population.textRegion.bottomRight.x < population.face.bottomRight.x)
    }

    @Test
    fun locationTextRegionsStayInsideTheBlueBoardUsedAsTheTapSurface() {
        val board = UrbanParkLocationSurface.board
        val regions = listOf(
            UrbanParkLocationSurface.cityValue.textRegion,
            UrbanParkLocationSurface.administrativeAreaValue.textRegion,
        )

        assertEquals(.775f, board.topLeft.x, 0.0001f)
        assertEquals(.919f, board.topRight.x, 0.0001f)
        assertEquals(.920f, board.bottomRight.x, 0.0001f)
        assertEquals(.591f, board.bottomLeft.y, 0.0001f)
        assertTrue(regions.all { region ->
            region.topLeft.x > board.topLeft.x && region.topRight.x < board.topRight.x &&
                region.bottomLeft.y < board.bottomLeft.y
        })
    }
}
