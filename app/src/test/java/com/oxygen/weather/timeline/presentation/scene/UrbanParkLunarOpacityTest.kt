package com.oxygen.weather.timeline.presentation.scene

import org.junit.Assert.assertEquals
import org.junit.Test

class UrbanParkLunarOpacityTest {
    @Test
    fun daylightOpacityRangesFromFiveToFifteenPercentWithPhase() {
        assertEquals(.05f, UrbanParkLunarOpacity.daylightAlpha(0.0), 0.0001f)
        assertEquals(.0547f, UrbanParkLunarOpacity.daylightAlpha(.047), 0.0001f)
        assertEquals(.10f, UrbanParkLunarOpacity.daylightAlpha(.5), 0.0001f)
        assertEquals(.15f, UrbanParkLunarOpacity.daylightAlpha(1.0), 0.0001f)
    }

    @Test
    fun daylightOpacityClampsPhaseToSupportedFraction() {
        assertEquals(.05f, UrbanParkLunarOpacity.daylightAlpha(-.25), 0.0001f)
        assertEquals(.15f, UrbanParkLunarOpacity.daylightAlpha(1.25), 0.0001f)
    }

    @Test
    fun missingOrNonFinitePhaseUsesTheFaintEndOfTheRange() {
        assertEquals(.05f, UrbanParkLunarOpacity.daylightAlpha(null), 0.0001f)
        assertEquals(.05f, UrbanParkLunarOpacity.daylightAlpha(Double.NaN), 0.0001f)
    }
}
