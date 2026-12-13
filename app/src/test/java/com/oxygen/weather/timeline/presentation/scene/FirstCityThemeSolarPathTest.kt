package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FirstCityThemeSolarPathTest {
    private val zone = ZoneId.of("America/Chicago")
    private val date = LocalDate.parse("2026-11-01")
    private val sunrise = Instant.parse("2026-11-01T12:24:00Z")
    private val sunset = Instant.parse("2026-11-01T22:44:00Z")
    private val events = SolarDayEvents(date, sunrise, sunset)
    private val anchors = SolarPathAnchors(
        sunrise = SolarPosition(350.0, 90.0),
        sunset = SolarPosition(10.0, 90.0),
    )

    private fun reading(
        instant: Instant,
        position: SolarPosition,
        solarEvents: SolarDayEvents? = events,
        pathAnchors: SolarPathAnchors? = anchors,
        phase: LightPhase = LightPhase.DAY,
    ) = SceneReading(
        selectedInstant = instant,
        lightInterval = LightInterval(instant.minusSeconds(1), instant.plusSeconds(1), phase),
        solarEvents = solarEvents,
        solarPosition = position,
        solarPathAnchors = pathAnchors,
    )

    @Test fun `exact supplied events anchor the scene endpoints`() {
        val atRise = FirstCityTheme.cuePosition(reading(sunrise, SolarPosition(350.0, -0.833)), zone, CityTreatment.DAY)
        val atSet = FirstCityTheme.cuePosition(reading(sunset, SolarPosition(10.0, -0.833)), zone, CityTreatment.DAY)

        assertEquals(.12f, requireNotNull(atRise).first, .001f)
        assertEquals(.88f, requireNotNull(atSet).first, .001f)
        assertTrue(requireNotNull(atRise).second > SolarPathProjection.SCENE_HORIZON_Y)
        assertTrue(requireNotNull(atSet).second > SolarPathProjection.SCENE_HORIZON_Y)
    }

    @Test fun `azimuth sweep unwraps across north and elevation maps linearly`() {
        val midpoint = FirstCityTheme.cuePosition(
            reading(sunrise.plusSeconds(1800), SolarPosition(0.0, 45.0)),
            zone,
            CityTreatment.DAY,
        )

        assertEquals(.5f, requireNotNull(midpoint).first, .001f)
        assertEquals(.23f, requireNotNull(midpoint).second, .001f)
    }

    @Test fun `sun path continues through both horizon crossings`() {
        val beforeRise = FirstCityTheme.cuePosition(
            reading(sunrise.minusSeconds(1), SolarPosition(349.0, -.1)), zone, CityTreatment.MORNING,
        )
        val afterSet = FirstCityTheme.cuePosition(
            reading(sunset.plusSeconds(1), SolarPosition(11.0, -.1)), zone, CityTreatment.DUSK,
        )

        assertTrue(requireNotNull(beforeRise).first < SolarPathProjection.LEFT_X)
        assertTrue(requireNotNull(afterSet).first > SolarPathProjection.RIGHT_X)
        assertTrue(requireNotNull(beforeRise).second > SolarPathProjection.SCENE_HORIZON_Y)
        assertTrue(requireNotNull(afterSet).second > SolarPathProjection.SCENE_HORIZON_Y)
        assertNull(FirstCityTheme.cuePosition(
            reading(sunrise, SolarPosition(350.0, 0.0), solarEvents = null), zone, CityTreatment.DAY,
        ))
        assertNull(FirstCityTheme.cuePosition(
            reading(sunrise, SolarPosition(350.0, 0.0), solarEvents = SolarDayEvents(date, sunset, sunrise)),
            zone,
            CityTreatment.DAY,
        ))
    }

    @Test fun `Urban Park retains the Sun cue in the selected night layer`() {
        val selected = sunset.plusSeconds(60)
        val reading = reading(
            selected,
            SolarPosition(11.2, -1.2),
            phase = LightPhase.NIGHT,
        )
        val firstCity = FirstCityTheme.compose(reading, zone)
        val park = UrbanParkComposition(
            firstCity = firstCity,
            selectedWeatherSymbolId = null,
            wallReader = UrbanParkWallReader(selected, null, null, null, null),
        )

        assertFalse(firstCity.cue.visible)
        assertTrue(firstCity.sunCue.visible)
        assertTrue(firstCity.sunCue.position!!.second > SolarPathProjection.SCENE_HORIZON_Y)
        assertTrue(UrbanParkLayer.SUN in park.layerOrder)
    }
}
