package com.oxygen.weather.timeline.presentation.scene

/** Scene-only lighting treatments derived from the existing selected-time solar reading. */
enum class SelectedTimeLightingMode {
    NIGHT,
    DAWN_BLUE_HOUR,
    SUNRISE_MORNING,
    DAYLIGHT,
    SUNSET_EVENING,
    DUSK_BLUE_HOUR,
}

/** Bounded scene appearance values for the selected-time sky and horizon tint. */
data class SelectedTimeSkyPalette(
    /** Packed ARGB channels are intrinsically bounded to 8 bits each. */
    val skyTint: Int,
    /** Packed ARGB channels are intrinsically bounded to 8 bits each. */
    val horizonTint: Int,
)

/** Selected-time semantic mode plus the appearance profile projected for that instant. */
data class SelectedTimeLightingFrame(
    val mode: SelectedTimeLightingMode,
    val skyPalette: SelectedTimeSkyPalette,
) {
    val skyTint: Int get() = skyPalette.skyTint
    val horizonTint: Int get() = skyPalette.horizonTint
}

/** Normalized legacy ambient darkness shared by state projection and the existing Park renderer. */
internal fun SelectedTimeLightingFrame.ambientDarkness(): Float {
    val skyAlpha = (skyTint ushr 24 and 0xFF) / 255f
    val horizonAlpha = (horizonTint ushr 24 and 0xFF) / 255f
    val alpha = (skyAlpha + horizonAlpha) * .5f
    val projectedDarkness = when (mode) {
        SelectedTimeLightingMode.NIGHT -> .58f + ((alpha - .57f) / .21f) * .12f
        SelectedTimeLightingMode.DAWN_BLUE_HOUR -> .15f + ((alpha - .47f) / .13f) * .44f
        SelectedTimeLightingMode.DUSK_BLUE_HOUR -> .20f + ((1f - alpha) / .40f) * .39f
        SelectedTimeLightingMode.SUNRISE_MORNING -> ((alpha - .38f) / .09f) * .15f
        SelectedTimeLightingMode.SUNSET_EVENING -> ((alpha - .38f) / .62f) * .20f
        SelectedTimeLightingMode.DAYLIGHT -> 0f
    }
    return projectedDarkness.coerceIn(0f, 1f)
}

/** Projects the approved six visual modes without changing OX-131 phase or event semantics. */
object SelectedTimeLightingProjection {
    private const val BLUE_HOUR_ELEVATION = -12.0

    fun project(reading: SceneReading): SelectedTimeLightingFrame? {
        val events = reading.solarEvents?.takeIf { it.hasCompleteDaylight } ?: return null
        val sunrise = requireNotNull(events.sunriseInstant)
        val sunset = requireNotNull(events.sunsetInstant)
        val elevation = reading.solarPosition?.geometricElevationDegrees ?: return null
        val instant = reading.selectedInstant

        if (instant < sunrise) {
            return if (elevation < BLUE_HOUR_ELEVATION) {
                night(elevation)
            } else {
                dawnBlueHour(((elevation - BLUE_HOUR_ELEVATION) / -BLUE_HOUR_ELEVATION).toFloat())
            }
        }
        if (instant > sunset) {
            return if (elevation < BLUE_HOUR_ELEVATION) {
                night(elevation)
            } else {
                duskBlueHour(((elevation - BLUE_HOUR_ELEVATION) / -BLUE_HOUR_ELEVATION).toFloat())
            }
        }

        val daylightSeconds = (sunset.epochSecond - sunrise.epochSecond).toDouble()
        if (daylightSeconds <= 0.0) return null
        val progress = ((instant.epochSecond - sunrise.epochSecond).toDouble() /
            daylightSeconds).coerceIn(0.0, 1.0)
        val daylight = daylightTints(elevation)
        return when {
            progress < .15 -> {
                val fraction = (progress / .15).toFloat()
                val dawn = dawnBlueHour(1f)
                frame(
                    SelectedTimeLightingMode.SUNRISE_MORNING,
                    blend(dawn.skyTint, daylight.first, fraction),
                    blend(dawn.horizonTint, daylight.second, fraction),
                )
            }
            progress < .70 -> frame(
                SelectedTimeLightingMode.DAYLIGHT,
                daylight.first,
                daylight.second,
            )
            else -> {
                val fraction = ((progress - .70) / .30).toFloat()
                frame(
                    SelectedTimeLightingMode.SUNSET_EVENING,
                    blend(daylight.first, SUNSET_SKY_TINT, fraction),
                    blend(daylight.second, SUNSET_HORIZON_TINT, fraction),
                )
            }
        }
    }

    private fun night(elevation: Double) = frame(
        SelectedTimeLightingMode.NIGHT,
        withAlpha(NIGHT_SKY, (.62 + ((BLUE_HOUR_ELEVATION - elevation) / 36.0).coerceIn(0.0, .22)).toFloat()),
        withAlpha(NIGHT_HORIZON, (.52 + ((BLUE_HOUR_ELEVATION - elevation) / 48.0).coerceIn(0.0, .20)).toFloat()),
    )

    private fun dawnBlueHour(progress: Float): SelectedTimeLightingFrame = frame(
        SelectedTimeLightingMode.DAWN_BLUE_HOUR,
        blend(withAlpha(TWILIGHT_SKY, .62f), withAlpha(DAWN_SKY, .30f), progress),
        blend(withAlpha(TWILIGHT_HORIZON, .58f), withAlpha(DAWN_HORIZON, .64f), progress),
    )

    private fun duskBlueHour(progress: Float): SelectedTimeLightingFrame = frame(
        SelectedTimeLightingMode.DUSK_BLUE_HOUR,
        blend(withAlpha(TWILIGHT_SKY, .62f), SUNSET_SKY_TINT, progress),
        blend(withAlpha(TWILIGHT_HORIZON, .58f), SUNSET_HORIZON_TINT, progress),
    )

    private fun frame(mode: SelectedTimeLightingMode, skyTint: Int, horizonTint: Int) =
        SelectedTimeLightingFrame(mode, SelectedTimeSkyPalette(skyTint, horizonTint))

    /** Lower Sun elevation warms the sky and lengthens the visible horizon glow continuously. */
    private fun daylightTints(elevation: Double): Pair<Int, Int> {
        val highSun = (elevation.coerceIn(0.0, 70.0) / 70.0).toFloat()
        val skyAlpha = .38f - .20f * highSun
        val horizonAlpha = .38f - .25f * highSun
        return withAlpha(DAYLIGHT_SKY, skyAlpha) to withAlpha(DAYLIGHT_HORIZON, horizonAlpha)
    }

    private fun withAlpha(rgb: Int, alpha: Float): Int =
        ((alpha.coerceIn(0f, 1f) * 255f).toInt() shl 24) or (rgb and 0x00FFFFFF)

    private fun blend(from: Int, to: Int, fraction: Float): Int {
        val amount = fraction.coerceIn(0f, 1f)
        fun channel(shift: Int): Int {
            val a = from ushr shift and 0xFF
            val b = to ushr shift and 0xFF
            return (a + (b - a) * amount).toInt().coerceIn(0, 255)
        }
        return (channel(24) shl 24) or (channel(16) shl 16) or
            (channel(8) shl 8) or channel(0)
    }

    private val NIGHT_SKY = 0xFF09172D.toInt()
    private val NIGHT_HORIZON = 0xFF101E34.toInt()
    private val TWILIGHT_SKY = 0xFF233858.toInt()
    private val TWILIGHT_HORIZON = 0xFF34425E.toInt()
    private val DAWN_SKY = 0xFF7299B3.toInt()
    private val DAWN_HORIZON = 0xFFE6A778.toInt()
    private val DAYLIGHT_SKY = 0xFF5FA2D1.toInt()
    private val DAYLIGHT_HORIZON = 0xFFF2DBB1.toInt()
    private val SUNSET_SKY_TINT = 0xFF51445F.toInt()
    private val SUNSET_HORIZON_TINT = 0xFFE85F48.toInt()
}
