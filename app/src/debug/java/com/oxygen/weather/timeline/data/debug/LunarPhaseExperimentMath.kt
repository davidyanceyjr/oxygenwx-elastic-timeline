package com.oxygen.weather.timeline.data.debug

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseLighting
import kotlin.math.cos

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
        val direction = LunarPhaseLighting.direction(state)
        return IlluminationDirection(
            sunX = direction.sunX,
            sunY = direction.sunY,
            sunZ = direction.sunZ,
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
    ): Double = LunarPhaseLighting.illumination(
        normalX,
        normalY,
        normalZ,
        LunarPhaseLighting.Direction(direction.sunX, direction.sunY, direction.sunZ),
    )

    fun illumination(cosine: Double): Double = LunarPhaseLighting.illumination(cosine)

    fun illuminationLookupIndex(cosine: Double, tableSize: Int): Int =
        LunarPhaseLighting.lookupIndex(cosine, tableSize)

    fun makeIlluminationLookup(tableSize: Int = ILLUMINATION_TABLE_SIZE): FloatArray =
        LunarPhaseLighting.makeLookup(tableSize)

    fun illuminationFromLookup(cosine: Double, table: FloatArray): Double =
        LunarPhaseLighting.illuminationFromLookup(cosine, table)

    fun phaseTargetIndex(states: List<LunarAstronomicalState>, targetFraction: Double): Int {
        require(states.isNotEmpty())
        require(targetFraction in 0.0..<1.0)
        return states.indices.minBy { index ->
            val distance = kotlin.math.abs(states[index].phaseCycleFraction - targetFraction)
            minOf(distance, 1.0 - distance)
        }
    }

    private const val ILLUMINATION_TABLE_SIZE = 4097
}
