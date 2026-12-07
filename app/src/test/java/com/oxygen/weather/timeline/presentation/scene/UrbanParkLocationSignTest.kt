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
        assertTrue(sign.accessibleDescription.contains("Location on tower: San Cristóbal de La Laguna, Canarias, Spain"))
        assertTrue(sign.accessibleDescription.contains("Local time: 7:04 PM"))
    }

    @Test
    fun locationAndClockRegionsStackOnTheTowerPanel() {
        val regions = listOf(
            UrbanParkLocationSurface.locationValue,
            UrbanParkLocationSurface.timeValue,
        )

        assertTrue(regions.all { it.plane == ScenePlane.FOREGROUND })
        assertTrue(regions.zipWithNext().all { (upper, lower) ->
            upper.textRegion.bottomLeft.y <= lower.textRegion.topLeft.y
        })
    }

    @Test
    fun locationAndClockUseTheFirstTwoTowerRows() {
        val locationRegion = UrbanParkLocationSurface.locationValue.textRegion
        val clockRegion = UrbanParkLocationSurface.timeValue.textRegion

        assertEquals(.240f, locationRegion.topLeft.y, 0.0001f)
        assertEquals(.242f, locationRegion.topRight.y, 0.0001f)
        assertEquals(.493f, locationRegion.topLeft.x, 0.0001f)
        assertEquals(.660f, locationRegion.topRight.x, 0.0001f)
        assertTrue(locationRegion.bottomLeft.y < clockRegion.topLeft.y)
        assertEquals(.264f, clockRegion.topLeft.y, 0.0001f)
        assertEquals(.266f, clockRegion.topRight.y, 0.0001f)
    }

    @Test
    fun locationTextIsInsetWithinTheTowerPanel() {
        val locationRegion = UrbanParkLocationSurface.locationValue.textRegion
        val panel = UrbanParkLocationSurface.locationValue.face

        assertEquals(.493f, locationRegion.topLeft.x, 0.0001f)
        assertEquals(.660f, locationRegion.topRight.x, 0.0001f)
        assertEquals(.493f, locationRegion.bottomLeft.x, 0.0001f)
        assertEquals(.660f, locationRegion.bottomRight.x, 0.0001f)
        assertTrue(locationRegion.topLeft.x > panel.topLeft.x)
        assertTrue(locationRegion.topRight.x < panel.topRight.x)
        assertEquals(.477f, panel.topLeft.x, 0.0001f)
        assertEquals(.676f, panel.topRight.x, 0.0001f)
    }
}
