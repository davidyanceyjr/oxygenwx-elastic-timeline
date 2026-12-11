package com.oxygen.weather.timeline.data.debug

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseTrend
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin
import kotlin.math.pow
import kotlin.math.roundToInt

/** Pure geometry shared by the debug-only lunar phase candidates. */
internal object LunarPhaseExperimentMath {
    fun sequenceFrameIndex(phaseCycleFraction: Double, frameCount: Int): Int {
        require(phaseCycleFraction.isFinite() && phaseCycleFraction in 0.0..<1.0)
        require(frameCount > 0)
        return (phaseCycleFraction * frameCount + 0.5).toInt() % frameCount
    }

    fun illuminatedFraction(phaseAngleDegrees: Double): Double =
        (1.0 + cos(Math.toRadians(phaseAngleDegrees))) / 2.0

    data class IlluminationDirection(val sunX: Double, val sunY: Double, val sunZ: Double)

    /** Canvas rotation that turns the sequence's canonical bright limb onto the calculated PA. */
    fun sequenceRotationDegrees(state: LunarAstronomicalState): Float {
        val positionAngle = state.brightLimbPositionAngleDegrees ?: return 0f
        val canonicalPositionAngle = if (state.phaseCycleFraction < 0.5) 270.0 else 90.0
        return ((canonicalPositionAngle - positionAngle + 360.0) % 360.0).toFloat()
    }

    /**
     * Returns relative surface brightness for a unit-sphere pixel. x and y point right and up;
     * celestial east is left, so the calculated position angle maps to (-sin(PA), cos(PA)).
     */
    fun illuminationDirection(state: LunarAstronomicalState): IlluminationDirection {
        val fallbackPositionAngle = when (state.phaseTrend) {
            LunarPhaseTrend.WAXING -> 270.0
            LunarPhaseTrend.WANING -> 90.0
        }
        val positionAngle = Math.toRadians(state.brightLimbPositionAngleDegrees ?: fallbackPositionAngle)
        val phaseAngle = Math.toRadians(state.phaseAngleDegrees)
        return IlluminationDirection(
            sunX = -sin(positionAngle) * sin(phaseAngle),
            sunY = cos(positionAngle) * sin(phaseAngle),
            sunZ = cos(phaseAngle),
        )
    }

    fun illumination(
        normalX: Double,
        normalY: Double,
        normalZ: Double,
        state: LunarAstronomicalState,
    ): Double = illumination(normalX, normalY, normalZ, illuminationDirection(state))

    fun illumination(
        normalX: Double,
        normalY: Double,
        normalZ: Double,
        direction: IlluminationDirection,
    ): Double {
        val cosine = normalX * direction.sunX + normalY * direction.sunY + normalZ * direction.sunZ
        return illumination(cosine)
    }

    fun illumination(cosine: Double): Double {
        val transition = smoothstep(-0.012, 0.012, cosine)
        val direct = max(0.0, cosine).pow(0.72)
        return 0.055 * (1.0 - transition) + (0.055 + 0.945 * direct) * transition
    }

    fun illuminationLookupIndex(cosine: Double, tableSize: Int): Int {
        require(tableSize > 1)
        return ((cosine.coerceIn(-1.0, 1.0) + 1.0) * 0.5 * (tableSize - 1)).roundToInt()
    }

    fun makeIlluminationLookup(tableSize: Int = ILLUMINATION_TABLE_SIZE): FloatArray =
        FloatArray(tableSize) { index ->
            val cosine = index * 2.0 / (tableSize - 1) - 1.0
            illumination(cosine).toFloat()
        }

    fun illuminationFromLookup(cosine: Double, table: FloatArray): Double =
        table[illuminationLookupIndex(cosine, table.size)].toDouble()

    fun phaseTargetIndex(states: List<LunarAstronomicalState>, targetFraction: Double): Int {
        require(states.isNotEmpty())
        require(targetFraction in 0.0..<1.0)
        return states.indices.minBy { index ->
            val distance = kotlin.math.abs(states[index].phaseCycleFraction - targetFraction)
            minOf(distance, 1.0 - distance)
        }
    }

    private fun smoothstep(edge0: Double, edge1: Double, value: Double): Double {
        val t = ((value - edge0) / (edge1 - edge0)).coerceIn(0.0, 1.0)
        return t * t * (3.0 - 2.0 * t)
    }

    private fun Double.pow(exponent: Double): Double = Math.pow(this, exponent)

    private const val ILLUMINATION_TABLE_SIZE = 4097
}
