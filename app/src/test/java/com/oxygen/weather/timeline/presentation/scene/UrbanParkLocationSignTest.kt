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
        assertTrue(sign.accessibleDescription.contains("Location: San Cristóbal de La Laguna, Canarias, Spain"))
        assertTrue(sign.accessibleDescription.contains("Local time: 7:04 PM"))
    }

    @Test
    fun locationAndClockRegionsStackOnTheBlueSlate() {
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
    fun locationIsRaisedToFollowTheSlateTopWhileClockStaysInPlace() {
        val locationRegion = UrbanParkLocationSurface.locationValue.textRegion
        val clockRegion = UrbanParkLocationSurface.timeValue.textRegion

        assertEquals(.530f, locationRegion.topLeft.y, 0.0001f)
        assertEquals(.526f, locationRegion.topRight.y, 0.0001f)
        assertTrue(locationRegion.topRight.y < locationRegion.topLeft.y)
        assertEquals(.774f, locationRegion.topLeft.x, 0.0001f)
        assertEquals(.927f, locationRegion.topRight.x, 0.0001f)
        assertEquals(3f, (clockRegion.topLeft.y - locationRegion.bottomLeft.y) * 2960f, 0.1f)
        assertEquals(.568f, clockRegion.topLeft.y, 0.0001f)
        assertEquals(.568f, clockRegion.topRight.y, 0.0001f)
    }

    @Test
    fun locationTextHasBalancedHorizontalInsetWithinTheSlate() {
        val locationRegion = UrbanParkLocationSurface.locationValue.textRegion
        val panel = UrbanParkLocationSurface.locationValue.face

        assertEquals(.774f, locationRegion.topLeft.x, 0.0001f)
        assertEquals(.927f, locationRegion.topRight.x, 0.0001f)
        assertEquals(.774f, locationRegion.bottomLeft.x, 0.0001f)
        assertEquals(.927f, locationRegion.bottomRight.x, 0.0001f)
        assertTrue(locationRegion.topLeft.x > panel.topLeft.x)
        assertTrue(locationRegion.topRight.x < panel.topRight.x)
    }
}
