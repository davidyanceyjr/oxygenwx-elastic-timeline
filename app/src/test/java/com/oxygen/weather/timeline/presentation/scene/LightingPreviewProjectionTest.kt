package com.oxygen.weather.timeline.presentation.scene

import org.junit.Assert.assertEquals
import org.junit.Test

class LightingPreviewProjectionTest {
    @Test
    fun lowSunCastsLongShadowOppositeItsHorizontalDirection() {
        val direction = LightingPreviewProjection.sunDirection(0f)
        assertEquals(1f, direction.x, .0001f)
        assertEquals(.18f, LightingPreviewProjection.shadowEndX(.72f, direction, .54f), .0001f)
    }

    @Test
    fun highSunCastsShorterShadow() {
        val low = LightingPreviewProjection.shadowEndX(
            .72f, LightingPreviewProjection.sunDirection(0f), .54f,
        )
        val high = LightingPreviewProjection.shadowEndX(
            .72f, LightingPreviewProjection.sunDirection(75f), .16f,
        )
        assert(high > low)
    }

    @Test
    fun oppositeSceneDirectionsCastShadowsOppositeWaysAndClampAtEdges() {
        val rightwardSun = LightingPreviewProjection.sunDirection(0f)
        val leftwardSun = LightingPreviewProjection.sunDirection(180f)
        assertEquals(0f, LightingPreviewProjection.shadowEndX(.2f, rightwardSun, .5f), .0001f)
        assertEquals(1f, LightingPreviewProjection.shadowEndX(.8f, leftwardSun, .5f), .0001f)
    }
}
