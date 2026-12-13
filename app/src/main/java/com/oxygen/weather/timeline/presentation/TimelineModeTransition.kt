package com.oxygen.weather.timeline.presentation

/** Pixel transform used to expand the selected daily date into the hourly viewport. */
data class DayExpansionTransform(
    val scaleX: Double,
    val translationX: Double,
) {
    fun mapX(x: Double, viewportWidth: Double): Double =
        scaleX * (x - viewportWidth / 2.0) + viewportWidth / 2.0 + translationX
}

object TimelineModeTransition {
    const val DURATION_MILLIS = 260

    /** Interpolates the selected date from its daily position and width to the full viewport. */
    fun expandTouchedDay(
        progress: Double,
        viewportWidth: Double,
        dailyDayWidth: Double,
        dailyDayCenterX: Double,
    ): DayExpansionTransform {
        require(viewportWidth.isFinite() && viewportWidth >= 0.0)
        require(dailyDayWidth.isFinite() && dailyDayWidth > 0.0)
        require(dailyDayCenterX.isFinite())

        // Compose can evaluate a graphics-layer transform before the first measure pass.
        if (viewportWidth == 0.0) return DayExpansionTransform(1.0, 0.0)

        val fraction = progress.coerceIn(0.0, 1.0)
        val targetScale = viewportWidth / dailyDayWidth
        val scale = 1.0 + (targetScale - 1.0) * fraction
        val translation = fraction * scale * (viewportWidth / 2.0 - dailyDayCenterX)
        return DayExpansionTransform(scale, translation)
    }
}
