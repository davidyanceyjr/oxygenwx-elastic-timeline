package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.WindPathDisplacement
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WindDebrisRendererTest {
    private val expectedSprites = listOf(
        "park-wind-leaf-single",
        "park-wind-dust-wisp",
        "park-wind-leaf-cluster",
    )
    private val bands = WindDebrisDepthBand.entries

    @Test
    fun depthLayersStayAtOrBelowTheSkylineAndGrowLargerAndSlowerTowardGround() {
        val allPlacements = bands.flatMapIndexed { bandIndex, band ->
            val spriteId = windDebrisSpriteForBand(band)
            assertEquals(expectedSprites[bandIndex], spriteId)
            val placements = resolveWindDebrisPlacements(
                spriteId = spriteId,
                band = band,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = .75f,
                windSpeedKph = 50.0,
                windFromDegrees = 270.0,
                displacement = WindPathDisplacement(1.25, -.5),
            )
            val repeated = resolveWindDebrisPlacements(
                spriteId = spriteId,
                band = band,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = .75f,
                windSpeedKph = 50.0,
                windFromDegrees = 270.0,
                displacement = WindPathDisplacement(1.25, -.5),
            )
            assertEquals(listOf(3, 6, 6)[bandIndex], placements.size)
            assertEquals(placements, repeated)
            assertTrue(placements.all { it.maxWidthPx > 0f && it.maxWidthPx <= 400f * .09f })
            assertTrue(placements.all { it.alpha in 0f..1f })
            assertTrue(placements.all { it.rotationDegrees in -70f..70f })
            assertTrue(placements.all { it.verticalZone == listOf(
                WindDebrisVerticalZone.SKYLINE,
                WindDebrisVerticalZone.MIDGROUND,
                WindDebrisVerticalZone.GROUND,
            )[bandIndex] })
            val zone = placements.first().verticalZone
            assertTrue(placements.all {
                val rotatedRadius = kotlin.math.hypot(
                    it.maxWidthPx / 2f,
                    it.maxWidthPx * .75f / 2f,
                )
                it.centerY - rotatedRadius >= 800f * zone.topFraction - .01f &&
                    it.centerY + rotatedRadius <= 800f * zone.bottomFraction + .01f
            })
            placements
        }

        assertEquals(15, allPlacements.size)
        assertEquals(3, allPlacements.count { it.verticalZone == WindDebrisVerticalZone.SKYLINE })
        assertEquals(12, allPlacements.count {
            it.verticalZone == WindDebrisVerticalZone.MIDGROUND ||
                it.verticalZone == WindDebrisVerticalZone.GROUND
        })
        assertEquals(15, allPlacements.map { it.centerX to it.centerY }.toSet().size)
        val averageWidthByBand = bands.map { band ->
            resolveWindDebrisPlacements(
                spriteId = windDebrisSpriteForBand(band),
                band = band,
                viewportWidth = 400f,
                viewportHeight = 800f,
                spriteAspectRatio = .75f,
                windSpeedKph = 50.0,
                windFromDegrees = 270.0,
                displacement = WindPathDisplacement(1.25, -.5),
            ).map { it.maxWidthPx }.average()
        }
        assertTrue(averageWidthByBand[0] < averageWidthByBand[1])
        assertTrue(averageWidthByBand[1] < averageWidthByBand[2])
        assertTrue(windDebrisMotionMultiplier(bands[0]) > windDebrisMotionMultiplier(bands[1]))
        assertTrue(windDebrisMotionMultiplier(bands[1]) > windDebrisMotionMultiplier(bands[2]))
        assertEquals(15, windDebrisTotalParticleCount())
        assertEquals(.76f, WindDebrisVerticalZone.GROUND.bottomFraction, 0f)
    }

    @Test
    fun windProjectionReversesAcrossEastWestAndKeepsVerticalDriftSecondary() {
        val windFromEast = windDebrisFlowForDirection(90.0)!!
        val windFromWest = windDebrisFlowForDirection(270.0)!!
        val windFromNorth = windDebrisFlowForDirection(0.0)!!
        val windFromSouth = windDebrisFlowForDirection(180.0)!!

        assertEquals(-1, windFromEast.horizontalDirection)
        assertEquals(1, windFromWest.horizontalDirection)
        assertEquals(-1, windFromNorth.horizontalDirection)
        assertEquals(1, windFromSouth.horizontalDirection)
        listOf(windFromEast, windFromWest, windFromNorth, windFromSouth).forEach { flow ->
            assertTrue(kotlin.math.abs(flow.verticalStrength) < flow.horizontalStrength)
        }
    }

    @Test
    fun placementsMoveWithTheSelectedWindPathAndReverseWithTheWind() {
        fun placements(windFrom: Double, displacement: WindPathDisplacement) =
            resolveWindDebrisPlacements(
                spriteId = expectedSprites[0],
                band = WindDebrisDepthBand.BEHIND_MIDDLEGROUND,
                viewportWidth = 600f,
                viewportHeight = 1000f,
                spriteAspectRatio = 88f / 180f,
                windSpeedKph = 18.0,
                windFromDegrees = windFrom,
                displacement = displacement,
            )

        val baseline = placements(270.0, WindPathDisplacement.ZERO)
        val westward = placements(90.0, WindPathDisplacement(.12, 0.0))
        val eastward = placements(270.0, WindPathDisplacement(.12, 0.0))
        assertNotEquals(baseline, eastward)
        assertNotEquals(westward.first().centerX, eastward.first().centerX)
        assertEquals(3, eastward.size)
    }

    @Test
    fun eachParticleFollowsAStableButNonlinearFlutterPath() {
        fun placements(distance: Double) = resolveWindDebrisPlacements(
            spriteId = "park-wind-dust-wisp",
            band = WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
            viewportWidth = 400f,
            viewportHeight = 800f,
            spriteAspectRatio = .49f,
            windSpeedKph = 35.0,
            windFromDegrees = 270.0,
            displacement = WindPathDisplacement(distance, 0.0),
        )

        val start = placements(0.0)
        val firstScrub = placements(.10)
        val secondScrub = placements(.20)
        assertEquals(firstScrub, placements(.10))
        assertEquals(6, start.size)

        val firstLegY = start.zip(firstScrub).map { (from, to) -> to.centerY - from.centerY }
        val secondLegY = firstScrub.zip(secondScrub).map { (from, to) -> to.centerY - from.centerY }
        assertTrue(firstLegY.toSet().size >= 4)
        assertTrue(firstLegY.zip(secondLegY).count { (first, second) ->
            kotlin.math.abs(first - second) > .5f
        } >= 4)
    }

    @Test
    fun selectedTimelineDisplacementMovesParticlesAndUnchangedSelectionStaysStill() {
        fun placements(distance: Double) = resolveWindDebrisPlacements(
            spriteId = "park-wind-dust-wisp",
            band = WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
            viewportWidth = 800f,
            viewportHeight = 1200f,
            spriteAspectRatio = .49f,
            windSpeedKph = 19.3,
            windFromDegrees = 225.0,
            displacement = WindPathDisplacement(distance, -distance * .35),
        )

        val start = placements(0.0)
        val firstScrub = placements(.04)
        val secondScrub = placements(.08)

        assertEquals(start, placements(0.0))
        assertEquals(firstScrub, placements(.04))
        assertNotEquals(start, firstScrub)
        assertNotEquals(firstScrub, secondScrub)
        val verticalSteps = start.zip(firstScrub).map { (from, to) -> to.centerY - from.centerY }
        val horizontalSteps = start.zip(firstScrub).map { (from, to) -> to.centerX - from.centerX }
        assertTrue(verticalSteps.map { it.toInt() }.toSet().size >= 4)
        assertTrue(horizontalSteps.map { it.toInt() }.toSet().size >= 4)
        assertTrue(firstScrub.zip(secondScrub).any { (first, second) ->
            kotlin.math.abs(first.rotationDegrees - second.rotationDegrees) > 1f
        })
    }

    @Test
    fun highWindThresholdTriggersParticlesAndStrongerWindIncreasesTheirSizeAndVisibility() {
        fun placements(speedKph: Double) = resolveWindDebrisPlacements(
            spriteId = "park-wind-leaf-cluster",
            band = WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND,
            viewportWidth = 400f,
            viewportHeight = 800f,
            spriteAspectRatio = .76f,
            windSpeedKph = speedKph,
            windFromDegrees = 270.0,
            displacement = WindPathDisplacement(.10, 0.0),
        )

        val thresholdWind = placements(WIND_DEBRIS_EVENT_THRESHOLD_KPH)
        val strongWind = placements(42.0)
        assertTrue(placements(WIND_DEBRIS_EVENT_THRESHOLD_KPH - .01).isEmpty())
        assertTrue(windDebrisEventActive(WIND_DEBRIS_EVENT_THRESHOLD_KPH))
        assertTrue(windDebrisEventActive(19.3))
        assertFalse(windDebrisEventActive(WIND_DEBRIS_EVENT_THRESHOLD_KPH - .01))
        assertFalse(windDebrisEventActive(null))
        assertFalse(windDebrisEventActive(Double.NaN))
        assertEquals(0f, windDebrisWindActivity(0.0), 0f)
        assertTrue(windDebrisWindActivity(42.0) > windDebrisWindActivity(WIND_DEBRIS_EVENT_THRESHOLD_KPH))
        assertTrue(thresholdWind.isNotEmpty())
        assertTrue(thresholdWind.map { it.maxWidthPx }.average() < strongWind.map { it.maxWidthPx }.average())
        assertTrue(thresholdWind.map { it.alpha }.average() < strongWind.map { it.alpha }.average())
    }

    @Test
    fun rejectsUnknownMalformedCalmAndUnsupportedWindPlacements() {
        fun placements(
            spriteId: String = expectedSprites.first(),
            aspect: Float = 1f,
            speed: Double = 20.0,
            windFrom: Double = 270.0,
        ) = resolveWindDebrisPlacements(
            spriteId = spriteId,
            band = WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
            viewportWidth = 400f,
            viewportHeight = 800f,
            spriteAspectRatio = aspect,
            windSpeedKph = speed,
            windFromDegrees = windFrom,
            displacement = WindPathDisplacement.ZERO,
        )

        assertTrue(placements(spriteId = "unregistered").isEmpty())
        assertTrue(placements(aspect = 0f).isEmpty())
        assertTrue(placements(aspect = Float.NaN).isEmpty())
        assertTrue(placements(speed = 0.0).isEmpty())
        assertTrue(placements(speed = Double.NaN).isEmpty())
        assertTrue(placements(windFrom = Double.NaN).isEmpty())
        assertTrue(placements(windFrom = 360.0).isEmpty())
        assertTrue(resolveWindDebrisPlacements(
            spriteId = expectedSprites.first(),
            band = WindDebrisDepthBand.BEHIND_MIDDLEGROUND,
            viewportWidth = 400f,
            viewportHeight = 800f,
            spriteAspectRatio = 1f,
            windSpeedKph = 12.0,
            windFromDegrees = 270.0,
            displacement = WindPathDisplacement.ZERO,
        ).isEmpty())
    }

    @Test
    fun windDebrisPassRequiresSupportedActiveNonCalmWindAndMotionEnabled() {
        assertTrue(windDebrisPassEligible(19.3, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertTrue(windDebrisPassEligible(16.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(15.99, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(12.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(null, windActive = false, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(0.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(1.0, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(.5, windActive = true, reducedMotion = false, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(19.3, windActive = true, reducedMotion = true, registeredSpriteCount = 3))
        assertFalse(windDebrisPassEligible(19.3, windActive = true, reducedMotion = false, registeredSpriteCount = 2))
    }
}
