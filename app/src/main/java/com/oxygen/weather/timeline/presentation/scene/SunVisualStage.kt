package com.oxygen.weather.timeline.presentation.scene

/** Selected-time-only art stages; these do not alter OX-131 light phases or solar geometry. */
enum class SunVisualStage { BLUE_HOUR, DAWN, SUNRISE, MIDDAY, EVENING, SUNSET }

/** The two neighboring in-interval treatments and their linear cross-fade weight. */
data class SunVisualFrame(
    val lower: SunVisualStage,
    val upper: SunVisualStage,
    val upperWeight: Float,
    val skyTint: Int,
) {
    fun weight(stage: SunVisualStage): Float = when (stage) {
        lower -> 1f - upperWeight
        upper -> upperWeight
        else -> 0f
    }
}

/** Pure OX-132 projection from OX-131's selected reading and supplied event pair. */
object SunVisualStageProjection {
    private const val BLEND_HALF_WIDTH = .02
    fun project(reading: SceneReading): SunVisualFrame? {
        val events = reading.solarEvents?.takeIf { it.hasCompleteDaylight } ?: return null
        val sunrise = requireNotNull(events.sunriseInstant)
        val sunset = requireNotNull(events.sunsetInstant)
        val instant = reading.selectedInstant
        val elevation = reading.solarPosition?.geometricElevationDegrees ?: return null

        if (instant < sunrise || instant > sunset) {
            val stage = if (instant < sunrise) {
                when {
                    elevation >= -6.0 && elevation <= 0.0 -> SunVisualStage.DAWN
                    elevation >= -12.0 && elevation < -6.0 -> SunVisualStage.BLUE_HOUR
                    else -> return null
                }
            } else if (elevation >= -12.0 && elevation < 0.0) {
                // After sunset Blue Hour extends through the full geometric [−12°, 0°) range.
                SunVisualStage.BLUE_HOUR
            } else return null
            return frame(stage, stage, 0f)
        }

        val daylightSeconds = (sunset.epochSecond - sunrise.epochSecond).toDouble()
        if (daylightSeconds <= 0.0) return null
        val progress = ((instant.epochSecond - sunrise.epochSecond).toDouble() /
            daylightSeconds).coerceIn(0.0, 1.0)
        val transition = listOf(
            Triple(.15, SunVisualStage.SUNRISE, SunVisualStage.MIDDAY),
            Triple(.70, SunVisualStage.MIDDAY, SunVisualStage.EVENING),
            Triple(.90, SunVisualStage.EVENING, SunVisualStage.SUNSET),
        ).firstOrNull { (boundary, _, _) ->
            progress >= boundary - BLEND_HALF_WIDTH - 1e-9 &&
                progress <= boundary + BLEND_HALF_WIDTH + 1e-9
        }
        val lower: SunVisualStage
        val upper: SunVisualStage
        val weight: Double
        if (transition != null) {
            val (boundary, before, after) = transition
            lower = before
            upper = after
            weight = ((progress - (boundary - BLEND_HALF_WIDTH)) /
                (2.0 * BLEND_HALF_WIDTH)).coerceIn(0.0, 1.0)
        } else {
            lower = when {
                progress < .15 -> SunVisualStage.SUNRISE
                progress < .70 -> SunVisualStage.MIDDAY
                progress < .90 -> SunVisualStage.EVENING
                else -> SunVisualStage.SUNSET
            }
            upper = lower
            weight = 0.0
        }
        return frame(lower, upper, weight.toFloat())
    }

    private fun frame(
        lower: SunVisualStage,
        upper: SunVisualStage,
        weight: Float,
    ): SunVisualFrame {
        val tint = lerpColor(tintFor(lower), tintFor(upper), weight)
        return SunVisualFrame(lower, upper, weight, tint)
    }

    private fun tintFor(stage: SunVisualStage): Int = when (stage) {
        SunVisualStage.BLUE_HOUR -> 0x263D526D
        SunVisualStage.DAWN -> 0x28EEA879
        SunVisualStage.SUNRISE -> 0x2CF3A265
        SunVisualStage.MIDDAY -> 0x083F91C5
        SunVisualStage.EVENING -> 0x30D98262
        SunVisualStage.SUNSET -> 0x38E85F48
    }

    private fun lerpColor(from: Int, to: Int, fraction: Float): Int {
        fun channel(shift: Int): Int {
            val a = from ushr shift and 0xFF
            val b = to ushr shift and 0xFF
            return (a + (b - a) * fraction).toInt().coerceIn(0, 255)
        }
        return (channel(24) shl 24) or (channel(16) shl 16) or
            (channel(8) shl 8) or channel(0)
    }
}
