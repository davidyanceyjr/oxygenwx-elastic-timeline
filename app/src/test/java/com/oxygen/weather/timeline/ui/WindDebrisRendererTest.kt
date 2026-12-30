package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.WindPathDisplacement
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WindDebrisRendererTest {
    private val spriteIds = listOf(
        "park-wind-leaf-single",
        "park-wind-leaf-cluster",
        "park-wind-dust-wisp",
    )
    private val bands = WindDebrisDepthBand.entries

    @Test
    fun eachDepthBandUsesItsOneAssignedSpriteWithStablePlacementAndSizeCaps() {
        val expectedSprites = listOf(
            "park-wind-leaf-single",
            "park-wind-leaf-cluster",
            "park-wind-dust-wisp",
        )
        val placements = bands.mapIndexed { bandIndex, band ->
            val spriteId = windDebrisSpriteForBand(band)
            assertEquals(expectedSprites[bandIndex], spriteId)
            val first = resolveWindDebrisPlacement(
                spriteId = spriteId,
                band = band,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = .75f,
                windSpeedKph = 50.0,
                displacement = WindPathDisplacement(1.25, -.5),
            )
            val repeated = resolveWindDebrisPlacement(
                spriteId = spriteId,
                band = band,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = .75f,
                windSpeedKph = 50.0,
                displacement = WindPathDisplacement(1.25, -.5),
            )
            assertEquals(first, repeated)
            assertNotNull(first)
            assertTrue(first!!.maxWidthPx > 0f)
            assertTrue(first.maxWidthPx <= 60.01f) // Front-band cap is 15% of this viewport.
            assertTrue(first.alpha in 0f..1f)
            first
        }
        assertEquals(3, placements.size)
        assertEquals(3, placements.map { it.centerX to it.centerY }.toSet().size)
    }

    @Test
    fun phaseAndScaleChangeByDepthWhileSourceAspectRatioDoesNotChangeTheWidthCap() {
        val placementByBand = bands.map { band ->
            resolveWindDebrisPlacement(
                spriteId = windDebrisSpriteForBand(band),
                band = band,
                viewportWidth = 600f,
                viewportHeight = 1000f,
                spriteAspectRatio = 112f / 148f,
                windSpeedKph = 12.0,
                displacement = WindPathDisplacement.ZERO,
            )!!
        }
        assertTrue(placementByBand[0].maxWidthPx < placementByBand[1].maxWidthPx)
        assertTrue(placementByBand[1].maxWidthPx < placementByBand[2].maxWidthPx)
        assertEquals(.68f, placementByBand[0].alpha, 0f)
        assertEquals(.84f, placementByBand[1].alpha, 0f)
        assertEquals(.94f, placementByBand[2].alpha, 0f)
        assertEquals(600f * .115f * .82f, placementByBand[1].maxWidthPx, 1e-4f)
        assertTrue(placementByBand.map { it.centerX to it.centerY }.toSet().size == 3)
    }

    @Test
    fun rejectsUnknownMalformedAndCalmPlacements() {
        fun placement(spriteId: String = spriteIds.first(), aspect: Float = 1f, speed: Double = 10.0) =
            resolveWindDebrisPlacement(
                spriteId = spriteId,
                band = WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = aspect,
                windSpeedKph = speed,
                displacement = WindPathDisplacement.ZERO,
            )

        assertNull(placement(spriteId = "unregistered"))
        assertNull(placement(aspect = 0f))
        assertNull(placement(aspect = Float.NaN))
        assertNull(placement(speed = 0.0))
        assertNull(placement(speed = Double.NaN))
    }

    @Test
    fun windDebrisPassRequiresSupportedActiveNonCalmWindAndMotionEnabled() {
        assertTrue(windDebrisPassEligible(12.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(null, windActive = false, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(0.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(12.0, windActive = true, reducedMotion = true, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(12.0, windActive = true, reducedMotion = false, registeredSpriteCount = 2))
    }
}
