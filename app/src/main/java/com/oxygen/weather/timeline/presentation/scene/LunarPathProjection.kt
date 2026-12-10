package com.oxygen.weather.timeline.presentation.scene

import kotlin.math.sin

/** Projects calculated lunar horizontal coordinates into the First City sky. */
internal object LunarPathProjection {
    const val LEFT_X = .12f
    const val RIGHT_X = .88f
    const val SCENE_HORIZON_Y = .42f
    const val SKY_TOP_Y = .04f

    /** East is left, west is right; the east-west component stays continuous at azimuth wrap. */
    fun position(state: LunarAstronomicalState?): Pair<Float, Float>? {
        val position = state?.position ?: return null
        val elevation = position.geometricElevationDegrees
        if (elevation < 0.0) return null

        val azimuthRadians = Math.toRadians(position.azimuthDegrees)
        val eastWestComponent = sin(azimuthRadians)
        val x = .5 - .38 * eastWestComponent
        val y = SCENE_HORIZON_Y -
            (elevation / 90.0).toFloat() * (SCENE_HORIZON_Y - SKY_TOP_Y)
        return x.toFloat() to y
    }

    /** Artistic depth cue only: preserve larger apparent scale near the scene horizon. */
    fun scale(state: LunarAstronomicalState?): Float {
        val elevation = state?.position?.geometricElevationDegrees?.coerceIn(0.0, 90.0) ?: 0.0
        return 1.28f - .48f * sin(Math.toRadians(elevation)).toFloat()
    }
}
