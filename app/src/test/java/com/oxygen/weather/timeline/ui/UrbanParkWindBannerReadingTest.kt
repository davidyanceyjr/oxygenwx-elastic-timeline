package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.CompassDirection
import org.junit.Assert.assertEquals
import org.junit.Test

class UrbanParkWindBannerReadingTest {
    @Test
    fun selectedBearingAndFormattedSpeedShareTheBannerLine() {
        val reading = UrbanParkWindBannerReading.from("7 mph", 45.0)

        assertEquals("NE 7 mph", reading.directionSpeedLabel)
        assertEquals("7 mph", reading.displaySpeed)
        assertEquals("Wind, from northeast, speed 7 mph", reading.contentDescription)
    }

    @Test
    fun supportedFieldsRemainVisibleWhenTheOtherFieldIsUnavailable() {
        val directionOnly = UrbanParkWindBannerReading(CompassDirection.SOUTH_WEST, null)
        val speedOnly = UrbanParkWindBannerReading.from("7 km/h", null)

        assertEquals("SW —", directionOnly.directionSpeedLabel)
        assertEquals("—", directionOnly.displaySpeed)
        assertEquals("Wind, from southwest, speed unavailable", directionOnly.contentDescription)
        assertEquals("— 7 km/h", speedOnly.directionSpeedLabel)
        assertEquals("7 km/h", speedOnly.displaySpeed)
        assertEquals("Wind, direction unavailable, speed 7 km/h", speedOnly.contentDescription)
    }

    @Test
    fun unsupportedWindFieldsStayUnavailable() {
        val reading = UrbanParkWindBannerReading.from(null, null)

        assertEquals("— —", reading.directionSpeedLabel)
        assertEquals("—", reading.displaySpeed)
        assertEquals("Wind, direction unavailable, speed unavailable", reading.contentDescription)
    }
}
