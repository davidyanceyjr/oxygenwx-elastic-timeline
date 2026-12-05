package com.oxygen.weather.timeline.ui

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Duration
import java.time.Instant

class TimelineTapMotionTest {
    @Test
    fun halfViewportTravelTakesSevenSecondsAndScalesWithDistance() {
        assertEquals(7_000, TimelineTapMotion.durationMillis(84.0))
        assertEquals(3_500, TimelineTapMotion.durationMillis(42.0))
        assertEquals(180, TimelineTapMotion.durationMillis(0.1))
        assertEquals(14_000, TimelineTapMotion.durationMillis(168.0))
        assertEquals(0, TimelineTapMotion.durationMillis(0.0))
    }

    @Test
    fun instantAndFixtureHourInterpolationReachTheTargetAtTheEnd() {
        val start = Instant.parse("2026-12-05T18:00:00Z")
        val target = start.plus(Duration.ofHours(84))

        assertEquals(start.plus(Duration.ofHours(42)), TimelineTapMotion.instantAtFraction(start, target, .5f))
        assertEquals(target, TimelineTapMotion.instantAtFraction(start, target, 1f))
        assertEquals(42.0, TimelineTapMotion.hourAtFraction(0.0, 84.0, .5f), 0.0)
        assertEquals(84.0, TimelineTapMotion.hourAtFraction(0.0, 84.0, 1f), 0.0)
    }
}
