package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePlane
import java.time.Instant
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UrbanParkLightingGeometryTest {
    @Test
    fun registeredAssetsUseAuditedDimensionsAndDepthOrder() {
        assertEquals(887, UrbanParkLightingGeometry.REFERENCE_WIDTH_PIXELS)
        assertEquals(1774, UrbanParkLightingGeometry.REFERENCE_HEIGHT_PIXELS)
        assertEquals(
            listOf(ScenePlane.BACKGROUND, ScenePlane.MIDDLEGROUND, ScenePlane.FOREGROUND),
            UrbanParkLightingGeometry.assets.sortedBy(UrbanParkPlaneAsset::depthOrder).map(UrbanParkPlaneAsset::plane),
        )
        assertEquals(3, UrbanParkLightingGeometry.assets.map(UrbanParkPlaneAsset::depthOrder).distinct().size)
    }

    @Test
    fun receiverMasksAndCasterProxiesStayWithinNormalizedSourcePlanes() {
        val regions = UrbanParkLightingGeometry.receiverRegions
        assertEquals(
            setOf("grass", "kiosk-sign", "kiosk-front", "kiosk-side", "mural-wall", "pathway", "water", "banner"),
            regions.map(UrbanParkReceiverRegion::id).toSet(),
        )
        assertTrue(regions.all { region -> region.polygons.all { it.points.size >= 3 } })
        assertTrue(UrbanParkLightingGeometry.fixtureAnchors.all {
            it.source.x in 0f..1f && it.source.y in 0f..1f && it.ground.x in 0f..1f && it.ground.y in 0f..1f
        })
        assertEquals(
            setOf("mural-vines", "kiosk-planters", "left-path-grasses", "waterside-planting"),
            UrbanParkLightingGeometry.vegetationAnchors.map(UrbanParkFeatureAnchor::id).toSet(),
        )
        assertTrue(UrbanParkLightingGeometry.vegetationAnchors.all { it.source.x in 0f..1f && it.source.y in 0f..1f })
        assertTrue(UrbanParkLightingGeometry.casterProxies.all { proxy ->
            proxy.polygons.isNotEmpty() && proxy.polygons.all { polygon -> polygon.points.size >= 3 } &&
                proxy.base.x in 0f..1f && proxy.base.y in 0f..1f
        })
    }

    @Test
    fun virtualSunDirectionMapsEndpointsAndExtendsOffscreen() {
        val sunrise = Instant.parse("2026-11-01T12:24:00Z")
        val sunset = Instant.parse("2026-11-01T22:44:00Z")
        val events = SolarDayEvents(LocalDate.parse("2026-11-01"), sunrise, sunset)
        val anchors = SolarPathAnchors(SolarPosition(100.0, 0.0), SolarPosition(260.0, 0.0))

        val atRise = UrbanParkDirectionMapping.fromSolarPath(sunrise, events, SolarPosition(100.0, 0.0), anchors)
        val atNoon = UrbanParkDirectionMapping.fromSolarPath(
            sunrise.plusSeconds(5 * 60 * 60), events, SolarPosition(180.0, 35.0), anchors,
        )
        val atSet = UrbanParkDirectionMapping.fromSolarPath(sunset, events, SolarPosition(260.0, 0.0), anchors)
        val beforeRise = UrbanParkDirectionMapping.fromSolarPath(
            sunrise.minusSeconds(60 * 60), events, SolarPosition(84.0, -8.0), anchors,
        )
        val afterSet = UrbanParkDirectionMapping.fromSolarPath(
            sunset.plusSeconds(60 * 60), events, SolarPosition(276.0, -8.0), anchors,
        )
        val moonAtNoon = UrbanParkDirectionMapping.fromLunarPath(
            sunrise.plusSeconds(5 * 60 * 60), events, LunarPosition(180.0, 35.0), anchors,
        )

        assertEquals(-1.0, requireNotNull(atRise).horizontal, .001)
        assertTrue(requireNotNull(atNoon).horizontal > -1.0 && atNoon.horizontal < 1.0)
        assertEquals(1.0, requireNotNull(atSet).horizontal, .001)
        assertTrue(requireNotNull(beforeRise).unboundedSweepProgress < 0.0)
        assertTrue(requireNotNull(beforeRise).horizontal < -1.0)
        assertTrue(requireNotNull(afterSet).unboundedSweepProgress > 1.0)
        assertTrue(requireNotNull(afterSet).horizontal > 1.0)
        assertEquals(requireNotNull(atNoon), moonAtNoon)
        assertEquals(kotlin.math.sin(Math.toRadians(35.0)), requireNotNull(atNoon).vertical, .001)
        assertEquals(kotlin.math.cos(Math.toRadians(35.0)), requireNotNull(atNoon).depth, .001)
    }

    @Test
    fun directionMappingReturnsUnavailableWhenAstronomyInputsAreMissing() {
        val instant = Instant.parse("2026-11-01T12:24:00Z")
        val anchors = SolarPathAnchors(SolarPosition(100.0, 0.0), SolarPosition(260.0, 0.0))
        assertEquals(null, UrbanParkDirectionMapping.fromSolarPath(instant, null, SolarPosition(100.0, 0.0), anchors))
        assertEquals(null, UrbanParkDirectionMapping.fromSolarPath(instant, null, null, anchors))
        assertNotNull(UrbanParkDirectionMapping.map(.5, -6.0))
    }
}
