package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseTrend
import com.oxygen.weather.timeline.presentation.scene.LunarPosition
import kotlin.coroutines.EmptyCoroutineContext
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LunarPhaseCpuRasterizerTest {
    @Test
    fun `full and new phases preserve alpha and apply the accepted near-new floor`() {
        val pixels = texture()
        val renderer = LunarPhaseCpuRasterizer(SIZE, SIZE, pixels)
        val full = IntArray(pixels.size)
        val new = IntArray(pixels.size)

        renderer.render(state(angle = 0.0, positionAngle = null), full, EmptyCoroutineContext)
        renderer.render(state(angle = 180.0, positionAngle = null), new, EmptyCoroutineContext)

        val center = pixelIndex(4)
        assertEquals(0x81, full[center] ushr 24)
        assertEquals(200, full[center] ushr 16 and 0xff)
        assertEquals(0x81, new[center] ushr 24)
        assertEquals(11, new[center] ushr 16 and 0xff)
        assertEquals(0, full[0])
        assertEquals(0, new[0])
    }

    @Test
    fun `bright limb changes sides while source landmarks and alpha stay in place`() {
        val pixels = texture()
        val renderer = LunarPhaseCpuRasterizer(SIZE, SIZE, pixels)
        val waxing = IntArray(pixels.size)
        val waning = IntArray(pixels.size)

        renderer.render(state(angle = 90.0, positionAngle = 270.0), waxing, EmptyCoroutineContext)
        renderer.render(state(angle = 90.0, positionAngle = 90.0, trend = LunarPhaseTrend.WANING), waning,
            EmptyCoroutineContext)

        val left = pixelIndex(2)
        val right = pixelIndex(6)
        assertTrue((waxing[right] ushr 16 and 0xff) > (waxing[left] ushr 16 and 0xff))
        assertTrue((waning[left] ushr 16 and 0xff) > (waning[right] ushr 16 and 0xff))
        assertEquals(pixels[left] ushr 24, waxing[left] ushr 24)
        assertEquals(pixels[left] ushr 24, waning[left] ushr 24)
        assertEquals(pixels[right] ushr 24, waxing[right] ushr 24)
        assertEquals(pixels[right] ushr 24, waning[right] ushr 24)
        assertEquals(0x77, waxing[left] ushr 24)
        assertEquals(0x55, waxing[right] ushr 24)
    }

    @Test
    fun `cache identity follows lighting direction and ignores path position`() {
        val first = state(angle = 67.0, positionAngle = 255.0).copy(
            position = LunarPosition(azimuthDegrees = 72.0, geometricElevationDegrees = 10.0),
            phaseCycleFraction = .21,
        )
        val sameLighting = first.copy(
            position = LunarPosition(azimuthDegrees = 280.0, geometricElevationDegrees = 60.0),
            phaseCycleFraction = .79,
        )
        val otherLighting = sameLighting.copy(brightLimbPositionAngleDegrees = 75.0)

        assertEquals(LunarPhaseRenderKey.from(first), LunarPhaseRenderKey.from(sameLighting))
        assertNotEquals(LunarPhaseRenderKey.from(first), LunarPhaseRenderKey.from(otherLighting))
    }

    private fun texture(): IntArray = IntArray(SIZE * SIZE).also { pixels ->
        pixels[pixelIndex(2)] = 0x77641E05
        pixels[pixelIndex(4)] = 0x81C81432.toInt()
        pixels[pixelIndex(6)] = 0x55F03208
    }

    private fun state(
        angle: Double,
        positionAngle: Double?,
        trend: LunarPhaseTrend = LunarPhaseTrend.WAXING,
    ) = LunarAstronomicalState(
        position = LunarPosition(180.0, 30.0),
        phaseCycleFraction = if (trend == LunarPhaseTrend.WAXING) .25 else .75,
        phaseAngleDegrees = angle,
        illuminatedFraction = (1.0 + kotlin.math.cos(Math.toRadians(angle))) / 2.0,
        phaseTrend = trend,
        brightLimbPositionAngleDegrees = positionAngle,
    )

    private fun pixelIndex(x: Int) = 4 * SIZE + x

    private companion object {
        const val SIZE = 9
    }
}
