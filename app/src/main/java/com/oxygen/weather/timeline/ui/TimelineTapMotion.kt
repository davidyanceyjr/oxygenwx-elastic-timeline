package com.oxygen.weather.timeline.ui

import java.time.Instant
import kotlin.math.abs
import kotlin.math.roundToLong
import kotlin.math.roundToInt

/** Motion timing for a daily timeline tap: one viewport half (3.5 days) takes seven seconds. */
internal object TimelineTapMotion {
    const val HALF_VIEWPORT_HOURS = 84.0
    const val HALF_VIEWPORT_MILLIS = 7_000

    fun durationMillis(distanceHours: Double): Int =
        if (distanceHours == 0.0) 0 else
            (abs(distanceHours) / HALF_VIEWPORT_HOURS * HALF_VIEWPORT_MILLIS)
                .roundToInt()
                .coerceAtLeast(180)

    fun instantAtFraction(start: Instant, target: Instant, fraction: Float): Instant {
        val elapsedNanos = java.time.Duration.between(start, target).toNanos()
        return start.plusNanos(
            (elapsedNanos.toDouble() * fraction.coerceIn(0f, 1f).toDouble()).roundToLong(),
        )
    }

    fun hourAtFraction(start: Double, target: Double, fraction: Float): Double =
        start + (target - start) * fraction.coerceIn(0f, 1f)
}
