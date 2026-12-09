package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import java.time.Instant
import java.time.ZoneOffset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import net.e175.klaus.solarpositioning.SPA

class SolarPositionTest {
    @Test fun `matches the NREL SPA geometric worked example with UTC UT1 and TT delta T`() {
        val position = NrelSolarPositionModel.calculate(
            coordinates = GeoCoordinates(39.742476, -105.1786),
            instant = Instant.parse("2003-10-17T19:30:30Z"),
            observerElevationMeters = 1830.14,
            deltaTSeconds = 67.0,
        )

        assertEquals(194.34024, position.azimuthDegrees, .0001)
        assertEquals(39.8720459, position.geometricElevationDegrees, .0001)
        assertTrue(position.azimuthDegrees in 0.0..<360.0)
    }

    @Test fun `NREL example atmosphere separately reproduces its apparent elevation`() {
        val apparent = SPA.calculateSolarPosition(
            Instant.parse("2003-10-17T19:30:30Z").atZone(ZoneOffset.UTC),
            39.742476,
            -105.1786,
            1830.14,
            67.0,
            820.0,
            11.0,
        )

        assertEquals(39.888378, 90.0 - apparent.zenithAngle(), .0001)
    }

    @Test fun `catalog calculation supplies the documented current delta T`() {
        assertEquals(69.0, NrelSolarPositionModel.CATALOG_DELTA_T_SECONDS, 0.0)
    }
}
