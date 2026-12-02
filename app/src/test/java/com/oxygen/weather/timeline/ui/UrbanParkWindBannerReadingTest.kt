package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.CompassDirection
import org.junit.Assert.assertEquals
import org.junit.Test

class UrbanParkWindBannerReadingTest {
    @Test
    fun selectedBearingFeelsLikeTemperatureAndSpeedKeepTheirLineOrder() {
        val reading = UrbanParkWindBannerReading.from("7 mph", 315.0, "−34°")

        assertEquals("NW (-34)", reading.directionTemperatureLabel)
        assertEquals("7 mph", reading.displaySpeed)
        assertEquals("Wind, from northwest, feels like −34°, speed 7 mph", reading.contentDescription)
    }

    @Test
    fun supportedFieldsRemainVisibleWhenTheOtherFieldIsUnavailable() {
        val directionOnly = UrbanParkWindBannerReading(CompassDirection.SOUTH_WEST, null, null)
        val speedOnly = UrbanParkWindBannerReading.from("7 km/h", null, null)

        assertEquals("SW (—)", directionOnly.directionTemperatureLabel)
        assertEquals("—", directionOnly.displaySpeed)
        assertEquals("Wind, from southwest, feels-like temperature unavailable, speed unavailable", directionOnly.contentDescription)
        assertEquals("— (—)", speedOnly.directionTemperatureLabel)
        assertEquals("7 km/h", speedOnly.displaySpeed)
        assertEquals("Wind, direction unavailable, feels-like temperature unavailable, speed 7 km/h", speedOnly.contentDescription)
    }

    @Test
    fun unsupportedWindFieldsStayUnavailable() {
        val reading = UrbanParkWindBannerReading.from(null, null, null)

        assertEquals("— (—)", reading.directionTemperatureLabel)
        assertEquals("—", reading.displaySpeed)
        assertEquals("Wind, direction unavailable, feels-like temperature unavailable, speed unavailable", reading.contentDescription)
    }
}
