package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import java.time.Instant
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LunarPositionTest {
    private val chicago = GeoCoordinates(41.8781, -87.6298)

    /** Independent DE441/Horizons topocentric references; azimuth/elevation are airless. */
    private val references = listOf(
        Reference(
            instant = "2024-04-12T03:00:00Z",
            azimuthDegrees = 291.294462,
            elevationDegrees = 14.217091,
            illumination = .1457668,
            phaseAngleDegrees = 135.1142,
            cycleFraction = .12468278,
            phaseTrend = LunarPhaseTrend.WAXING,
            brightLimbPositionAngle = 256.4865,
        ),
        Reference(
            instant = "2024-04-15T18:00:00Z",
            azimuthDegrees = 68.780173,
            elevationDegrees = 14.829576,
            illumination = .5031372,
            phaseAngleDegrees = 89.6404,
            cycleFraction = .25099889,
            phaseTrend = LunarPhaseTrend.WAXING,
            brightLimbPositionAngle = 281.3469,
        ),
        Reference(
            instant = "2024-04-26T03:00:00Z",
            azimuthDegrees = 123.555296,
            elevationDegrees = -.437931,
            illumination = .9517343,
            phaseAngleDegrees = 25.3872,
            cycleFraction = .57052,
            phaseTrend = LunarPhaseTrend.WANING,
            brightLimbPositionAngle = 111.0527,
        ),
        Reference(
            instant = "2024-05-01T18:00:00Z",
            azimuthDegrees = 250.197434,
            elevationDegrees = -9.736465,
            illumination = .4781762,
            phaseAngleDegrees = 92.5013,
            cycleFraction = .75694806,
            phaseTrend = LunarPhaseTrend.WANING,
            brightLimbPositionAngle = 72.3764,
        ),
    )

    @Test fun `matches independent JPL Horizons position and phase references`() {
        references.forEach { reference ->
            val state = AstronomyEngineLunarModel.calculate(chicago, Instant.parse(reference.instant))
            val label = reference.instant

            assertEquals("azimuth $label", 0.0, angleDistance(
                reference.azimuthDegrees,
                state.position.azimuthDegrees,
            ), POSITION_TOLERANCE_DEGREES)
            assertEquals("elevation $label", reference.elevationDegrees,
                state.position.geometricElevationDegrees, POSITION_TOLERANCE_DEGREES)
            assertEquals("illumination $label", reference.illumination,
                state.illuminatedFraction, ILLUMINATION_TOLERANCE)
            assertEquals("phase angle $label", reference.phaseAngleDegrees,
                state.phaseAngleDegrees, PHASE_ANGLE_TOLERANCE_DEGREES)
            assertEquals("phase cycle $label", reference.cycleFraction,
                state.phaseCycleFraction, PHASE_CYCLE_TOLERANCE)
            assertEquals("waxing/waning $label", reference.phaseTrend, state.phaseTrend)
            val actualLimbAngle = state.brightLimbPositionAngleDegrees
            if (reference.brightLimbPositionAngle == null) {
                assertNull("bright-limb angle $label", actualLimbAngle)
            } else {
                assertEquals("bright-limb angle $label", 0.0,
                    angleDistance(reference.brightLimbPositionAngle, requireNotNull(actualLimbAngle)),
                    BRIGHT_LIMB_TOLERANCE_DEGREES)
            }
        }
    }

    @Test fun `same coordinates and instant produce identical state regardless of evaluation order`() {
        val instants = listOf(
            Instant.parse("2024-04-12T03:00:00Z"),
            Instant.parse("2024-04-15T18:00:00Z"),
            Instant.parse("2024-05-01T18:00:00Z"),
        )
        val expected = AstronomyEngineLunarModel.calculate(chicago, instants[1])

        instants.reversed().forEach { AstronomyEngineLunarModel.calculate(chicago, it) }

        assertEquals(expected, AstronomyEngineLunarModel.calculate(chicago, instants[1]))
    }

    @Test fun `observer coordinates affect topocentric Moon position at the same instant`() {
        val instant = Instant.parse("2024-04-15T18:00:00Z")
        val sydney = GeoCoordinates(-33.8688, 151.2093)

        val chicagoState = AstronomyEngineLunarModel.calculate(chicago, instant)
        val sydneyState = AstronomyEngineLunarModel.calculate(sydney, instant)

        assertNotEquals(chicagoState.position, sydneyState.position)
    }

    @Test fun `bright limb position angle is north through east and undefined near alignment`() {
        assertEquals(90.0, requireNotNull(AstronomyEngineLunarModel.brightLimbPositionAngle(
            sunRightAscensionHours = 6.0,
            sunDeclinationDegrees = 0.0,
            moonRightAscensionHours = 0.0,
            moonDeclinationDegrees = 0.0,
        )), 1e-9)
        assertEquals(0.0, requireNotNull(AstronomyEngineLunarModel.brightLimbPositionAngle(
            sunRightAscensionHours = 0.0,
            sunDeclinationDegrees = 2.0,
            moonRightAscensionHours = 0.0,
            moonDeclinationDegrees = 0.0,
        )), 1e-9)
        assertNull(AstronomyEngineLunarModel.brightLimbPositionAngle(
            sunRightAscensionHours = .5 / 15.0,
            sunDeclinationDegrees = 0.0,
            moonRightAscensionHours = 0.0,
            moonDeclinationDegrees = 0.0,
        ))
        assertNull(AstronomyEngineLunarModel.brightLimbPositionAngle(
            sunRightAscensionHours = 12.0,
            sunDeclinationDegrees = 0.0,
            moonRightAscensionHours = 0.0,
            moonDeclinationDegrees = 0.0,
        ))
    }

    private fun angleDistance(first: Double, second: Double): Double =
        kotlin.math.abs(((first - second + 540.0) % 360.0) - 180.0)

    private data class Reference(
        val instant: String,
        val azimuthDegrees: Double,
        val elevationDegrees: Double,
        val illumination: Double,
        val phaseAngleDegrees: Double,
        val cycleFraction: Double,
        val phaseTrend: LunarPhaseTrend,
        val brightLimbPositionAngle: Double?,
    )

    private companion object {
        const val POSITION_TOLERANCE_DEGREES = .1
        const val ILLUMINATION_TOLERANCE = .005
        const val PHASE_ANGLE_TOLERANCE_DEGREES = .25
        const val PHASE_CYCLE_TOLERANCE = .01
        const val BRIGHT_LIMB_TOLERANCE_DEGREES = 1.0
    }
}
