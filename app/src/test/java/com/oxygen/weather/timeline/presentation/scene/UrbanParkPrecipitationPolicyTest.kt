package com.oxygen.weather.timeline.presentation.scene

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UrbanParkPrecipitationPolicyTest {
    @Test
    fun `rain and snow field budgets and depth treatments stay bounded`() {
        val rainFar = urbanParkPrecipitationFieldSpec(CityPrecipitation.RAIN, near = false)
        val rainNear = urbanParkPrecipitationFieldSpec(CityPrecipitation.RAIN, near = true)
        val snowFar = urbanParkPrecipitationFieldSpec(CityPrecipitation.SNOW, near = false)
        val snowNear = urbanParkPrecipitationFieldSpec(CityPrecipitation.SNOW, near = true)

        assertEquals(400, rainFar.markCount)
        assertEquals(400, rainNear.markCount)
        assertEquals(240, snowFar.markCount)
        assertEquals(240, snowNear.markCount)
        listOf(rainFar, snowFar).forEach {
            assertEquals(.68f, it.scale)
            assertEquals(.50f, it.opacity)
            assertEquals(1.0, it.speed, 0.0)
        }
        listOf(rainNear, snowNear).forEach {
            assertEquals(1f, it.scale)
            assertEquals(1f, it.opacity)
            assertEquals(1.35, it.speed, 0.0)
        }
        assertEquals(.22f, rainFar.cloudlessSourceTop)
        assertEquals(.34f, rainFar.cloudlessSourceBottom)
        assertEquals(.18f, snowFar.cloudlessSourceTop)
        assertEquals(.30f, snowFar.cloudlessSourceBottom)
    }

    @Test
    fun `park depth positions are unique and put far and near fields around scene planes`() {
        val positions = UrbanParkLayer.entries.map { it.backToFrontPosition }
        assertEquals(positions.sorted(), positions)
        assertEquals(positions.size, positions.toSet().size)
        assertTrue(
            UrbanParkLayer.PRECIPITATION_FAR.backToFrontPosition <
                UrbanParkLayer.MIDDLEGROUND.backToFrontPosition,
        )
        assertTrue(
            UrbanParkLayer.FOREGROUND.backToFrontPosition <
                UrbanParkLayer.PRECIPITATION_NEAR.backToFrontPosition,
        )
        assertTrue(
            UrbanParkLayer.ARTIFICIAL_EMITTER_POOLS.backToFrontPosition <
                UrbanParkLayer.PRECIPITATION_NEAR.backToFrontPosition,
        )
        assertTrue(
            UrbanParkLayer.PRECIPITATION_NEAR.backToFrontPosition <
                UrbanParkLayer.DATE_SIGN.backToFrontPosition,
        )
    }

    @Test
    fun `analytic pose is stable for a selected instant and reduced motion freezes its seed`() {
        val selectedInstantMillis = 1_798_042_800_000L
        val repeated = urbanParkPrecipitationPhase(
            index = 37,
            instantMillis = selectedInstantMillis,
            speed = 1.35,
            reducedMotion = false,
        )
        assertEquals(
            repeated,
            urbanParkPrecipitationPhase(37, selectedInstantMillis, 1.35, reducedMotion = false),
            0.0,
        )
        assertNotEquals(
            repeated,
            urbanParkPrecipitationPhase(37, selectedInstantMillis + 480_000L, 1.35, reducedMotion = false),
        )

        val frozen = urbanParkPrecipitationPhase(37, selectedInstantMillis, 1.35, reducedMotion = true)
        assertEquals(
            frozen,
            urbanParkPrecipitationPhase(37, selectedInstantMillis + 480_000L, 1.35, reducedMotion = true),
            0.0,
        )
        assertNotEquals(frozen, repeated)
    }
}
