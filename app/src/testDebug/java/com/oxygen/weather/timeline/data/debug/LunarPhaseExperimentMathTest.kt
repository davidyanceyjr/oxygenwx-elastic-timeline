package com.oxygen.weather.timeline.data.debug

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseTrend
import com.oxygen.weather.timeline.presentation.scene.LunarPosition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LunarPhaseExperimentMathTest {
    @Test
    fun sequenceFrameSelectionRoundsAndWrapsAtNewMoon() {
        assertEquals(16, LunarPhaseExperimentMath.sequenceFrameIndex(0.25, 64))
        assertEquals(32, LunarPhaseExperimentMath.sequenceFrameIndex(0.25, 128))
        assertEquals(0, LunarPhaseExperimentMath.sequenceFrameIndex(0.999, 64))
    }

    @Test
    fun sequenceRotationMapsCanonicalWaxingAndWaningLimbsToCalculatedPositionAngle() {
        assertEquals(0f, LunarPhaseExperimentMath.sequenceRotationDegrees(state(phase = 0.25, pa = 270.0)), 0.001f)
        assertEquals(180f, LunarPhaseExperimentMath.sequenceRotationDegrees(state(phase = 0.25, pa = 90.0)), 0.001f)
        assertEquals(0f, LunarPhaseExperimentMath.sequenceRotationDegrees(state(phase = 0.75, pa = 90.0)), 0.001f)
        assertEquals(0f, LunarPhaseExperimentMath.sequenceRotationDegrees(state(phase = 0.25, pa = null)), 0.001f)
    }

    @Test
    fun cpuIlluminationCoversFullNewWaxingAndWaningDirections() {
        val full = state(phase = 0.5, angle = 0.0, pa = null)
        val new = state(phase = 0.0, angle = 180.0, pa = null)
        val waxingQuarter = state(phase = 0.25, angle = 90.0, pa = 270.0)
        val waningQuarter = state(phase = 0.75, angle = 90.0, pa = 90.0)

        assertEquals(1.0, LunarPhaseExperimentMath.illumination(0.0, 0.0, 1.0, full), 0.001)
        assertEquals(0.055, LunarPhaseExperimentMath.illumination(0.0, 0.0, 1.0, new), 0.001)
        assertTrue(LunarPhaseExperimentMath.illumination(1.0, 0.0, 0.0, waxingQuarter) > 0.99)
        assertTrue(LunarPhaseExperimentMath.illumination(-1.0, 0.0, 0.0, waxingQuarter) < 0.06)
        assertTrue(LunarPhaseExperimentMath.illumination(-1.0, 0.0, 0.0, waningQuarter) > 0.99)
        assertTrue(LunarPhaseExperimentMath.illumination(1.0, 0.0, 0.0, waningQuarter) < 0.06)
    }

    @Test
    fun illuminatedFractionMatchesPhaseAngleConventions() {
        assertEquals(1.0, LunarPhaseExperimentMath.illuminatedFraction(0.0), 0.0001)
        assertEquals(0.5, LunarPhaseExperimentMath.illuminatedFraction(90.0), 0.0001)
        assertEquals(0.0, LunarPhaseExperimentMath.illuminatedFraction(180.0), 0.0001)
    }

    @Test
    fun illuminationLookupTracksDirectGeometryWithinTheTableStep() {
        val lookup = LunarPhaseExperimentMath.makeIlluminationLookup()
        for (index in 0..1000) {
            val cosine = index * 2.0 / 1000.0 - 1.0
            assertEquals(
                LunarPhaseExperimentMath.illumination(cosine),
                LunarPhaseExperimentMath.illuminationFromLookup(cosine, lookup),
                0.002,
            )
        }
    }

    @Test
    fun phaseTargetSelectionUsesWrapDistanceAtNewMoon() {
        val states = listOf(
            state(phase = 0.98),
            state(phase = 0.23),
            state(phase = 0.51),
            state(phase = 0.74),
        )
        assertEquals(0, LunarPhaseExperimentMath.phaseTargetIndex(states, 0.0))
        assertEquals(1, LunarPhaseExperimentMath.phaseTargetIndex(states, 0.25))
        assertEquals(2, LunarPhaseExperimentMath.phaseTargetIndex(states, 0.5))
        assertEquals(3, LunarPhaseExperimentMath.phaseTargetIndex(states, 0.75))
    }

    private fun state(
        phase: Double,
        angle: Double = 90.0,
        pa: Double? = 270.0,
    ) = LunarAstronomicalState(
        position = LunarPosition(azimuthDegrees = 180.0, geometricElevationDegrees = 30.0),
        phaseCycleFraction = phase,
        phaseAngleDegrees = angle,
        illuminatedFraction = (1.0 + kotlin.math.cos(Math.toRadians(angle))) / 2.0,
        phaseTrend = if (phase < 0.5) LunarPhaseTrend.WAXING else LunarPhaseTrend.WANING,
        brightLimbPositionAngleDegrees = pa,
    )
}
