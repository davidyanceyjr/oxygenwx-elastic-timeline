package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LunarPathProjectionTest {
    @Test fun `east west component maps east left and west right`() {
        val east = position(90.0, 0.0)
        val west = position(270.0, 0.0)

        assertNotNull(east)
        assertNotNull(west)
        assertEquals(LunarPathProjection.LEFT_X, east!!.first, .001f)
        assertEquals(LunarPathProjection.RIGHT_X, west!!.first, .001f)
        assertEquals(LunarPathProjection.SCENE_HORIZON_Y, east.second, .001f)
        assertEquals(LunarPathProjection.SCENE_HORIZON_Y, west.second, .001f)
    }

    @Test fun `moon projection continues below the geometric horizon`() {
        val justBelow = position(90.0, -.5)
        val fullyBelow = position(90.0, -6.0)

        assertNotNull(justBelow)
        assertNotNull(fullyBelow)
        assertEquals(LunarPathProjection.SCENE_HORIZON_Y + .5f / 90f * .38f, justBelow!!.second, .001f)
        assertTrue(justBelow.second > LunarPathProjection.SCENE_HORIZON_Y)
        assertTrue(fullyBelow!!.second > justBelow.second)
    }

    @Test fun `north and south transits map to the scene center`() {
        val north = position(0.0, 60.0)
        val south = position(180.0, 60.0)

        assertNotNull(north)
        assertNotNull(south)
        assertEquals(.5f, north!!.first, .001f)
        assertEquals(.5f, south!!.first, .001f)
        assertEquals(.16666667f, north.second, .001f)
        assertEquals(.16666667f, south.second, .001f)
    }

    @Test fun `azimuth mapping stays continuous through north and south wrap`() {
        val aroundNorth = listOf(position(359.0, 30.0), position(1.0, 30.0))
        val aroundSouth = listOf(position(179.0, 30.0), position(181.0, 30.0))

        assertNotNull(aroundNorth[0])
        assertNotNull(aroundNorth[1])
        assertNotNull(aroundSouth[0])
        assertNotNull(aroundSouth[1])
        assertEquals(aroundNorth[0]!!.first, aroundNorth[1]!!.first, .02f)
        assertEquals(aroundSouth[0]!!.first, aroundSouth[1]!!.first, .02f)
        assertEquals(aroundNorth[0]!!.second, aroundNorth[1]!!.second, .001f)
        assertEquals(aroundSouth[0]!!.second, aroundSouth[1]!!.second, .001f)
    }

    @Test fun `artistic scale decreases smoothly with elevation`() {
        val horizon = state(azimuth = 90.0, elevation = 0.0)
        val midSky = state(azimuth = 90.0, elevation = 30.0)
        val zenith = state(azimuth = 90.0, elevation = 90.0)

        assertEquals(1.28f, LunarPathProjection.scale(horizon), .001f)
        assertEquals(1.04f, LunarPathProjection.scale(midSky), .001f)
        assertEquals(.8f, LunarPathProjection.scale(zenith), .001f)
        assertTrue(LunarPathProjection.scale(horizon) > LunarPathProjection.scale(midSky))
        assertTrue(LunarPathProjection.scale(midSky) > LunarPathProjection.scale(zenith))
    }

    @Test fun `projection output depends only on supplied lunar state`() {
        val states = listOf(
            state(azimuth = 54.0, elevation = 12.0),
            state(azimuth = 180.0, elevation = 63.0),
            state(azimuth = 306.0, elevation = 8.0),
        )
        val expected = states.map { LunarPathProjection.position(it) }

        states.indices.reversed().forEach { index ->
            assertEquals(expected[index], LunarPathProjection.position(states[index]))
        }
    }

    @Test fun `calculated path stays continuous across local midnight and ignores scrub order`() {
        val zone = ZoneId.of("America/Chicago")
        val instants = listOf(
            Instant.parse("2026-10-28T04:55:00Z"), // 11:55 PM CDT
            Instant.parse("2026-10-28T05:05:00Z"), // 12:05 AM CDT
        )

        assertEquals(27, instants[0].atZone(zone).dayOfMonth)
        assertEquals(28, instants[1].atZone(zone).dayOfMonth)
        assertContinuousCalculatedPath(instants)
    }

    @Test fun `calculated path follows absolute instants through daylight saving rollback`() {
        val zone = ZoneId.of("America/Chicago")
        val instants = listOf(
            Instant.parse("2026-11-01T06:55:00Z"), // 1:55 AM CDT
            Instant.parse("2026-11-01T07:05:00Z"), // 1:05 AM CST
        )
        val before = instants[0].atZone(zone)
        val after = instants[1].atZone(zone)

        assertEquals(1, before.hour)
        assertEquals(55, before.minute)
        assertEquals(1, after.hour)
        assertEquals(5, after.minute)
        assertTrue(before.offset != after.offset)
        assertContinuousCalculatedPath(instants)
    }

    private fun assertContinuousCalculatedPath(instants: List<Instant>) {
        val observer = GeoCoordinates(41.8781, -87.6298)
        val states = instants.map { AstronomyEngineLunarModel.calculate(observer, it) }
        val paths = states.map { LunarPathProjection.position(it) }

        assertTrue(states.all { it.position.geometricElevationDegrees >= 0.0 })
        assertTrue(paths.all { it != null })
        val first = paths.first()!!
        val last = paths.last()!!
        assertTrue(kotlin.math.abs(first.first - last.first) < .15f)
        assertTrue(kotlin.math.abs(first.second - last.second) < .15f)

        val expected = instants.zip(paths).toMap()
        instants.asReversed().forEach { instant ->
            val state = AstronomyEngineLunarModel.calculate(observer, instant)
            assertEquals(expected[instant], LunarPathProjection.position(state))
        }
    }

    private fun position(azimuth: Double, elevation: Double) =
        LunarPathProjection.position(state(azimuth, elevation))

    private fun state(azimuth: Double, elevation: Double) = LunarAstronomicalState(
        position = LunarPosition(azimuth, elevation),
        phaseCycleFraction = .125,
        phaseAngleDegrees = 90.0,
        illuminatedFraction = .5,
        phaseTrend = LunarPhaseTrend.WAXING,
        brightLimbPositionAngleDegrees = null,
    )
}
