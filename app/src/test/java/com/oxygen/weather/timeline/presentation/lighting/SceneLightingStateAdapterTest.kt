package com.oxygen.weather.timeline.presentation.lighting

import com.oxygen.weather.timeline.data.SkyCondition
import com.oxygen.weather.timeline.presentation.atmosphere.AtmospherePreview
import com.oxygen.weather.timeline.presentation.atmosphere.DepictionKind
import com.oxygen.weather.timeline.presentation.atmosphere.EffectsLevel
import com.oxygen.weather.timeline.presentation.atmosphere.EnvironmentId
import com.oxygen.weather.timeline.presentation.atmosphere.PrecipitationKind
import com.oxygen.weather.timeline.presentation.atmosphere.PreviewEffectStrengths
import com.oxygen.weather.timeline.presentation.atmosphere.SceneVisualState
import com.oxygen.weather.timeline.presentation.scene.LightInterval
import com.oxygen.weather.timeline.presentation.scene.LightPhase
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseTrend
import com.oxygen.weather.timeline.presentation.scene.LunarPosition
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.SolarDayEvents
import com.oxygen.weather.timeline.presentation.scene.SolarPosition
import java.time.Instant
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class SceneLightingStateAdapterTest {
    @Test
    fun `same selected inputs resolve to equal states after an intervening selection`() {
        val selected = reading(Instant.parse("2026-06-21T17:00:00Z"))
        val other = reading(Instant.parse("2026-06-21T20:00:00Z"))
        val atmosphere = atmosphere(cloudFraction = .42)
        val lamps = listOf(lamp("park", "wall"), lamp("park", "post"))

        val first = SceneLightingStateAdapter.resolve(selected, atmosphere, lamps)
        SceneLightingStateAdapter.resolve(other, atmosphere(cloudFraction = .9), emptyList())
        val repeated = SceneLightingStateAdapter.resolve(selected, atmosphere, lamps)

        assertEquals(first, repeated)
        assertEquals(selected.selectedInstant, repeated.selectedInstant)
        assertEquals(.42, (repeated.cloudCover as LightingCloudCover.Available).fraction, 0.0)
    }

    @Test
    fun `missing solar events stay unavailable without discarding a supplied calculated direction`() {
        val selected = reading(
            instant = Instant.parse("2026-06-21T03:00:00Z"),
            phase = LightPhase.UNAVAILABLE,
            events = SolarDayEvents(date = LocalDate.parse("2026-06-20"), sunriseInstant = null, sunsetInstant = null),
            solar = SolarPosition(359.5, -7.0),
        )

        val state = SceneLightingStateAdapter.resolve(selected, atmosphere(cloudFraction = null))

        assertEquals(LightPhase.UNAVAILABLE, state.solarPhase)
        assertEquals(selected.solarEvents, state.solarEvents)
        assertTrue(state.sun.isAvailable)
        assertEquals(359.5, state.sun.direction?.azimuthDegrees ?: -1.0, 0.0)
        assertEquals(-7.0, state.sun.direction?.geometricElevationDegrees ?: 0.0, 0.0)
        assertEquals(LightingCloudCover.Unavailable, state.cloudCover)
    }

    @Test
    fun `missing astronomy remains unavailable and does not synthesize a natural source`() {
        val selected = reading(
            instant = Instant.parse("2026-06-21T12:00:00Z"),
            phase = LightPhase.UNAVAILABLE,
            events = null,
            solar = null,
            lunar = null,
        )

        val state = SceneLightingStateAdapter.resolve(selected, atmosphere(cloudFraction = .0))

        assertFalse(state.sun.isAvailable)
        assertFalse(state.moon.isAvailable)
        assertNull(state.lunarAstronomy)
        assertEquals(LightPhase.UNAVAILABLE, state.solarPhase)
        assertEquals(LightingCloudCover.Available(0.0), state.cloudCover)
    }

    @Test
    fun `solar azimuth endpoint 360 normalizes to the canonical zero endpoint`() {
        val selected = reading(
            instant = Instant.parse("2026-06-21T12:00:00Z"),
            solar = SolarPosition(360.0, 0.0),
        )

        val state = SceneLightingStateAdapter.resolve(selected, atmosphere(cloudFraction = .2))

        assertEquals(0.0, state.sun.direction?.azimuthDegrees ?: -1.0, 0.0)
    }

    @Test
    fun `lunar phase input and natural identity pass through independently of theme sources`() {
        val lunar = LunarAstronomicalState(
            position = LunarPosition(181.25, 23.5),
            phaseCycleFraction = .5,
            phaseAngleDegrees = 4.0,
            illuminatedFraction = .997,
            phaseTrend = LunarPhaseTrend.WANING,
            brightLimbPositionAngleDegrees = 92.0,
        )
        val themeLamp = lamp("park", "moon")

        val state = SceneLightingStateAdapter.resolve(
            reading(Instant.parse("2026-06-21T12:00:00Z"), lunar = lunar),
            atmosphere(cloudFraction = .25),
            listOf(themeLamp),
        )

        assertEquals(lunar, state.lunarAstronomy)
        assertEquals(181.25, state.moon.direction?.azimuthDegrees ?: -1.0, 0.0)
        assertNotEquals(state.moon.identity, themeLamp.identity)
        assertNotEquals(state.sun.identity, themeLamp.identity)
        assertEquals(listOf(themeLamp), state.themeLights)
    }

    @Test
    fun `theme light list is copied and duplicate artificial identities are rejected`() {
        val lights = mutableListOf(lamp("park", "wall"), lamp("park", "post"))

        val state = SceneLightingStateAdapter.resolve(
            reading(Instant.parse("2026-06-21T12:00:00Z")),
            atmosphere(cloudFraction = .5),
            lights,
        )
        lights.clear()

        assertEquals(2, state.themeLights.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (state.themeLights as MutableList<ThemeLightDeclaration>).clear()
        }
        assertThrows(IllegalArgumentException::class.java) {
            SceneLightingStateAdapter.resolve(
                reading(Instant.parse("2026-06-21T12:00:00Z")),
                atmosphere(cloudFraction = .5),
                listOf(lamp("park", "wall"), lamp("park", "wall")),
            )
        }
    }

    @Test
    fun `invalid cloud fraction stays unavailable rather than becoming clear or overcast`() {
        assertEquals(LightingCloudCover.Unavailable, LightingCloudCover.fromFraction(null))
        assertEquals(LightingCloudCover.Unavailable, LightingCloudCover.fromFraction(Double.NaN))
        assertEquals(LightingCloudCover.Unavailable, LightingCloudCover.fromFraction(1.01))
        assertEquals(LightingCloudCover.Available(0.0), LightingCloudCover.fromFraction(0.0))
        assertEquals(LightingCloudCover.Available(1.0), LightingCloudCover.fromFraction(1.0))
    }

    @Test
    fun `explicit atmosphere preview identity stays labeled in lighting state`() {
        val state = SceneLightingStateAdapter.resolve(
            reading(Instant.parse("2026-06-21T02:00:00Z")),
            atmosphere(cloudFraction = 0.0, preview = AtmospherePreview.ILLUSTRATIVE_CLEAR_NIGHT),
        )

        assertEquals(AtmospherePreview.ILLUSTRATIVE_CLEAR_NIGHT, state.atmospherePreview)
        assertEquals(LightingCloudCover.Available(0.0), state.cloudCover)
    }

    private fun reading(
        instant: Instant,
        phase: LightPhase = LightPhase.DAY,
        events: SolarDayEvents? = SolarDayEvents(
            date = LocalDate.parse("2026-06-21"),
            sunriseInstant = Instant.parse("2026-06-21T10:00:00Z"),
            sunsetInstant = Instant.parse("2026-06-21T23:00:00Z"),
        ),
        solar: SolarPosition? = SolarPosition(180.0, 45.0),
        lunar: LunarAstronomicalState? = defaultLunarState(),
    ) = SceneReading(
        selectedInstant = instant,
        lightInterval = LightInterval(instant.minusSeconds(1), instant.plusSeconds(1), phase),
        solarEvents = events,
        solarPosition = solar,
        calculatedLunarState = lunar,
    )

    private fun defaultLunarState() = LunarAstronomicalState(
        position = LunarPosition(90.0, -4.0),
        phaseCycleFraction = .25,
        phaseAngleDegrees = 90.0,
        illuminatedFraction = .5,
        phaseTrend = LunarPhaseTrend.WAXING,
        brightLimbPositionAngleDegrees = null,
    )

    private fun atmosphere(
        cloudFraction: Double?,
        preview: AtmospherePreview = AtmospherePreview.NONE,
    ) = SceneVisualState(
        condition = SkyCondition.CLEAR,
        precipitation = PrecipitationKind.NONE,
        depiction = DepictionKind.NONE,
        precipitationChancePercent = 0.0,
        precipitationAmount = null,
        cloudFraction = cloudFraction,
        daylight = null,
        precisionMode = true,
        environment = EnvironmentId.NEUTRAL,
        effects = EffectsLevel.NONE,
        preview = preview,
        previewStrengths = PreviewEffectStrengths(0.0, 0.0),
    )

    private fun lamp(themeId: String, lightId: String) = ThemeLightDeclaration(
        LightingSourceIdentity.ThemeLocal(themeId, lightId),
    )
}
