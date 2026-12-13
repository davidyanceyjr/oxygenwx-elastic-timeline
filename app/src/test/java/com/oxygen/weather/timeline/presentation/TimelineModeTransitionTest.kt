package com.oxygen.weather.timeline.presentation

import org.junit.Assert.assertEquals
import org.junit.Test

class TimelineModeTransitionTest {
    @Test
    fun unmeasuredViewportKeepsAnIdentityTransform() {
        val transform = TimelineModeTransition.expandTouchedDay(
            progress = 0.5,
            viewportWidth = 0.0,
            dailyDayWidth = 55.0,
            dailyDayCenterX = 0.0,
        )

        assertEquals(1.0, transform.scaleX, 1e-9)
        assertEquals(0.0, transform.translationX, 1e-9)
    }

    @Test
    fun dailyStateKeepsTheOriginalDayPositionAndWidth() {
        val transform = TimelineModeTransition.expandTouchedDay(
            progress = 0.0,
            viewportWidth = 400.0,
            dailyDayWidth = 55.0,
            dailyDayCenterX = 212.0,
        )

        assertEquals(1.0, transform.scaleX, 1e-9)
        assertEquals(0.0, transform.translationX, 1e-9)
        assertEquals(184.5, transform.mapX(184.5, 400.0), 1e-9)
        assertEquals(239.5, transform.mapX(239.5, 400.0), 1e-9)
    }

    @Test
    fun completedTransitionPlacesTouchedDayBoundariesAtViewportEdges() {
        val width = 400.0
        val dayWidth = 55.0
        val center = 212.0
        val transform = TimelineModeTransition.expandTouchedDay(
            progress = 1.0,
            viewportWidth = width,
            dailyDayWidth = dayWidth,
            dailyDayCenterX = center,
        )

        assertEquals(0.0, transform.mapX(center - dayWidth / 2.0, width), 1e-9)
        assertEquals(width, transform.mapX(center + dayWidth / 2.0, width), 1e-9)
    }

    @Test
    fun progressIsClampedToTheSettledModeBounds() {
        val before = TimelineModeTransition.expandTouchedDay(
            progress = -1.0,
            viewportWidth = 400.0,
            dailyDayWidth = 55.0,
            dailyDayCenterX = 212.0,
        )
        val after = TimelineModeTransition.expandTouchedDay(
            progress = 2.0,
            viewportWidth = 400.0,
            dailyDayWidth = 55.0,
            dailyDayCenterX = 212.0,
        )

        assertEquals(1.0, before.scaleX, 1e-9)
        assertEquals(0.0, before.translationX, 1e-9)
        assertEquals(0.0, after.mapX(184.5, 400.0), 1e-9)
        assertEquals(400.0, after.mapX(239.5, 400.0), 1e-9)
    }
}
