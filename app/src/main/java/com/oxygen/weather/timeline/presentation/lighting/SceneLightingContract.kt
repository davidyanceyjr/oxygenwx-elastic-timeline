package com.oxygen.weather.timeline.presentation.lighting

import com.oxygen.weather.timeline.presentation.atmosphere.SceneVisualState
import com.oxygen.weather.timeline.presentation.atmosphere.AtmospherePreview
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LightPhase
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.SolarDayEvents
import java.time.Instant
import java.util.Collections

/** A stable source namespace that keeps astronomical and theme-owned lights independent. */
sealed interface LightingSourceIdentity {
    data class Natural(val body: NaturalLightBody) : LightingSourceIdentity

    data class ThemeLocal(val themeId: String, val lightId: String) : LightingSourceIdentity {
        init {
            require(themeId.isNotBlank())
            require(lightId.isNotBlank())
        }
    }
}

enum class NaturalLightBody { SUN, MOON }

/** Theme-owned source declaration. Geometry, color, and activation rules remain theme inputs. */
data class ThemeLightDeclaration(
    val identity: LightingSourceIdentity.ThemeLocal,
    val kind: ThemeLightKind = ThemeLightKind.LOCAL,
)

enum class ThemeLightKind { LOCAL }

/** Astronomical azimuth clockwise from true north and geometric elevation above the horizon. */
data class LightingDirection(
    val azimuthDegrees: Double,
    val geometricElevationDegrees: Double,
) {
    init {
        require(azimuthDegrees.isFinite() && azimuthDegrees >= 0.0 && azimuthDegrees < 360.0)
        require(geometricElevationDegrees.isFinite() && geometricElevationDegrees in -90.0..90.0)
    }
}

/** A natural source is present even when its selected-instant direction is unavailable. */
data class DirectionalLightSourceState(
    val identity: LightingSourceIdentity.Natural,
    val direction: LightingDirection?,
) {
    val isAvailable: Boolean get() = direction != null
}

/** Cloud cover is a fraction in [0, 1]; unavailable remains distinct from clear (0). */
sealed interface LightingCloudCover {
    data class Available(val fraction: Double) : LightingCloudCover {
        init { require(fraction.isFinite() && fraction in 0.0..1.0) }
    }

    data object Unavailable : LightingCloudCover

    companion object {
        fun fromFraction(fraction: Double?): LightingCloudCover =
            fraction
                ?.takeIf { it.isFinite() && it in 0.0..1.0 }
                ?.let(::Available)
                ?: Unavailable
    }
}

/**
 * Backend-neutral lighting inputs for one selected catalog instant.
 *
 * Angles stay in the astronomy frame; each theme owns its later mapping into scene coordinates.
 * The state carries no derived illumination, weather inference, or rendering output.
 */
class SceneLightingState internal constructor(
    val selectedInstant: Instant,
    val sun: DirectionalLightSourceState,
    val moon: DirectionalLightSourceState,
    val solarPhase: LightPhase,
    /** Exact existing event pair, including null or incomplete values; no anchors are inferred. */
    val solarEvents: SolarDayEvents?,
    /** Selected-instant lunar result; phase and illumination retain OX-LUN.1 conventions. */
    val lunarAstronomy: LunarAstronomicalState?,
    val cloudCover: LightingCloudCover,
    /** Keeps explicit renderer-only atmosphere previews labeled at the lighting boundary. */
    val atmospherePreview: AtmospherePreview,
    themeLights: List<ThemeLightDeclaration>,
) {
    /** Read-only defensive copy; later caller mutation cannot change this resolved state. */
    val themeLights: List<ThemeLightDeclaration> = Collections.unmodifiableList(themeLights.toList())

    override fun equals(other: Any?): Boolean = other is SceneLightingState &&
        selectedInstant == other.selectedInstant &&
        sun == other.sun &&
        moon == other.moon &&
        solarPhase == other.solarPhase &&
        solarEvents == other.solarEvents &&
        lunarAstronomy == other.lunarAstronomy &&
        cloudCover == other.cloudCover &&
        atmospherePreview == other.atmospherePreview &&
        themeLights == other.themeLights

    override fun hashCode(): Int {
        var result = selectedInstant.hashCode()
        result = 31 * result + sun.hashCode()
        result = 31 * result + moon.hashCode()
        result = 31 * result + solarPhase.hashCode()
        result = 31 * result + (solarEvents?.hashCode() ?: 0)
        result = 31 * result + (lunarAstronomy?.hashCode() ?: 0)
        result = 31 * result + cloudCover.hashCode()
        result = 31 * result + atmospherePreview.hashCode()
        result = 31 * result + themeLights.hashCode()
        return result
    }

    override fun toString(): String = "SceneLightingState(" +
        "selectedInstant=$selectedInstant, sun=$sun, moon=$moon, solarPhase=$solarPhase, " +
        "solarEvents=$solarEvents, lunarAstronomy=$lunarAstronomy, cloudCover=$cloudCover, " +
        "atmospherePreview=$atmospherePreview, themeLights=$themeLights)"
}

/** Adapts existing selected-time presentation values without performing astronomy or weather math. */
object SceneLightingStateAdapter {
    fun resolve(
        reading: SceneReading,
        atmosphere: SceneVisualState,
        themeLights: List<ThemeLightDeclaration> = emptyList(),
    ): SceneLightingState {
        require(themeLights.map { it.identity }.distinct().size == themeLights.size) {
            "Theme light identities must be unique within a lighting state."
        }

        val lunar = reading.calculatedLunarState
        return SceneLightingState(
            selectedInstant = reading.selectedInstant,
            sun = DirectionalLightSourceState(
                identity = LightingSourceIdentity.Natural(NaturalLightBody.SUN),
                direction = reading.solarPosition?.let {
                    LightingDirection(
                        azimuthDegrees = it.azimuthDegrees % 360.0,
                        geometricElevationDegrees = it.geometricElevationDegrees,
                    )
                },
            ),
            moon = DirectionalLightSourceState(
                identity = LightingSourceIdentity.Natural(NaturalLightBody.MOON),
                direction = lunar?.position?.let {
                    LightingDirection(
                        azimuthDegrees = it.azimuthDegrees,
                        geometricElevationDegrees = it.geometricElevationDegrees,
                    )
                },
            ),
            solarPhase = reading.lightPhase,
            solarEvents = reading.solarEvents,
            lunarAstronomy = lunar,
            cloudCover = LightingCloudCover.fromFraction(atmosphere.cloudFraction),
            atmospherePreview = atmosphere.preview,
            themeLights = themeLights,
        )
    }
}
