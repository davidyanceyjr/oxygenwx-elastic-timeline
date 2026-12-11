package com.oxygen.weather.timeline.presentation.scene

/** Daytime Moon opacity is a restrained art-direction cue scaled by illuminated fraction. */
internal object UrbanParkLunarOpacity {
    const val MIN_DAY_ALPHA = 0.05f
    const val MAX_DAY_ALPHA = 0.15f

    fun daylightAlpha(illuminatedFraction: Double?): Float {
        val phase = illuminatedFraction
            ?.takeIf(Double::isFinite)
            ?.coerceIn(0.0, 1.0)
            ?.toFloat()
            ?: 0f
        return MIN_DAY_ALPHA + (MAX_DAY_ALPHA - MIN_DAY_ALPHA) * phase
    }
}
