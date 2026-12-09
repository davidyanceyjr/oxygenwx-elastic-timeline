package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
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
    ) = SceneReading(
        selectedInstant = instant,
        lightInterval = LightInterval(instant.minusSeconds(1), instant.plusSeconds(1), LightPhase.DAY),
        solarEvents = solarEvents,
        solarPosition = position,
        solarPathAnchors = pathAnchors,
    )

    @Test fun `exact supplied events anchor the scene endpoints`() {
        val atRise = FirstCityTheme.cuePosition(reading(sunrise, SolarPosition(350.0, -0.833)), zone, CityTreatment.DAY)
        val atSet = FirstCityTheme.cuePosition(reading(sunset, SolarPosition(10.0, -0.833)), zone, CityTreatment.DAY)

        assertEquals(.12f to .42f, atRise)
        assertEquals(.88f to .42f, atSet)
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

    @Test fun `sun path is not inferred outside a complete supplied event interval`() {
        assertNull(FirstCityTheme.cuePosition(
            reading(sunrise.minusSeconds(1), SolarPosition(349.0, 2.0)), zone, CityTreatment.MORNING,
        ))
        assertNull(FirstCityTheme.cuePosition(
            reading(sunset.plusSeconds(1), SolarPosition(11.0, -1.0)), zone, CityTreatment.DUSK,
        ))
        assertNull(FirstCityTheme.cuePosition(
            reading(sunrise, SolarPosition(350.0, 0.0), solarEvents = null), zone, CityTreatment.DAY,
        ))
        assertNull(FirstCityTheme.cuePosition(
            reading(sunrise, SolarPosition(350.0, 0.0), solarEvents = SolarDayEvents(date, sunset, sunrise)),
            zone,
            CityTreatment.DAY,
        ))
    }
}
