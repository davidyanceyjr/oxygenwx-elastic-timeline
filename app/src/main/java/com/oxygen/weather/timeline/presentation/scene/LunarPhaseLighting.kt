package com.oxygen.weather.timeline.presentation.scene

import kotlin.math.cos
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.sin

/** Shared CPU-light geometry used by the production renderer and its debug comparison. */
internal object LunarPhaseLighting {
    data class Direction(val sunX: Double, val sunY: Double, val sunZ: Double)

    /** x points right and y points up; celestial east is left in the rendered Moon. */
    fun direction(state: LunarAstronomicalState): Direction {
        val fallbackPositionAngle = when (state.phaseTrend) {
            LunarPhaseTrend.WAXING -> 270.0
            LunarPhaseTrend.WANING -> 90.0
        }
        val positionAngle = Math.toRadians(state.brightLimbPositionAngleDegrees ?: fallbackPositionAngle)
        val phaseAngle = Math.toRadians(state.phaseAngleDegrees)
        return Direction(
            sunX = -sin(positionAngle) * sin(phaseAngle),
            sunY = cos(positionAngle) * sin(phaseAngle),
            sunZ = cos(phaseAngle),
        )
    }

    fun illumination(
        normalX: Double,
        normalY: Double,
        normalZ: Double,
        direction: Direction,
    ): Double {
        val cosine = normalX * direction.sunX + normalY * direction.sunY + normalZ * direction.sunZ
        return illumination(cosine)
    }

    fun illumination(cosine: Double): Double {
        val transition = smoothstep(-0.012, 0.012, cosine)
        val direct = max(0.0, cosine).pow(0.72)
        return 0.055 * (1.0 - transition) + (0.055 + 0.945 * direct) * transition
    }

    fun lookupIndex(cosine: Double, tableSize: Int): Int {
        require(tableSize > 1)
        return (((cosine.coerceIn(-1.0, 1.0) + 1.0) * 0.5 * (tableSize - 1)) + 0.5).toInt()
    }

    fun makeLookup(tableSize: Int = ILLUMINATION_TABLE_SIZE): FloatArray {
        require(tableSize > 1)
        return FloatArray(tableSize) { index ->
            val cosine = index * 2.0 / (tableSize - 1) - 1.0
            illumination(cosine).toFloat()
        }
    }

    fun illuminationFromLookup(cosine: Double, table: FloatArray): Double =
        table[lookupIndex(cosine, table.size)].toDouble()

    private fun smoothstep(edge0: Double, edge1: Double, value: Double): Double {
        val t = ((value - edge0) / (edge1 - edge0)).coerceIn(0.0, 1.0)
        return t * t * (3.0 - 2.0 * t)
    }

    private const val ILLUMINATION_TABLE_SIZE = 4097
}
