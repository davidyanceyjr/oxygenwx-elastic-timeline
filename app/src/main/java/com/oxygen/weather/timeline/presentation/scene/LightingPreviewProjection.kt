package com.oxygen.weather.timeline.presentation.scene

/** Deterministic controls for the isolated Urban Park lighting experiment. */
internal object LightingPreviewProjection {
    data class SunDirection(val x: Float, val y: Float)

    /** Angle is an artistic scene direction: 0/180 are low, 90 is high. */
    fun sunDirection(angleDegrees: Float): SunDirection {
        require(angleDegrees.isFinite() && angleDegrees in 0f..180f)
        val radians = Math.toRadians(angleDegrees.toDouble())
        return SunDirection(
            x = kotlin.math.cos(radians).toFloat(),
            y = kotlin.math.sin(radians).toFloat(),
        )
    }

    /** Ground-shadow travel is opposite the horizontal incident-light direction. */
    fun shadowEndX(casterX: Float, direction: SunDirection, length: Float): Float {
        require(casterX.isFinite() && casterX in 0f..1f)
        require(length.isFinite() && length >= 0f)
        return (casterX - direction.x * length).coerceIn(0f, 1f)
    }
}
