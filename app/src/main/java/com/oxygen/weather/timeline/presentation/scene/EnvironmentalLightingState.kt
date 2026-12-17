package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant

/** Normalized scene contribution: 0 is supported absence and 1 is the full contribution. */
@JvmInline
value class SceneLightIntensity(val value: Double) {
    init {
        require(value.isFinite() && value in 0.0..1.0)
    }
}

/** A selected-time direction in world coordinates, independent of where a cue is drawn. */
data class SceneLightDirection(
    val azimuthDegrees: Double,
    val geometricElevationDegrees: Double,
) {
    init {
        require(azimuthDegrees.isFinite() && azimuthDegrees in 0.0..360.0)
        require(geometricElevationDegrees.isFinite() && geometricElevationDegrees in -90.0..90.0)
    }
}

enum class SceneLightAvailability {
    AVAILABLE,
    MISSING_INPUT,
    INCOMPLETE_SOLAR_EVENTS,
    BELOW_HORIZON,
}

/** Direction is present exactly when the source is eligible to contribute direct scene light. */
data class DirectionalSceneLight(
    val availability: SceneLightAvailability,
    val direction: SceneLightDirection?,
) {
    init {
        require((availability == SceneLightAvailability.AVAILABLE) == (direction != null))
    }
}

/** Shared selected-time lighting inputs. This model has no theme or drawing dependencies. */
data class EnvironmentalLightingState(
    val selectedInstant: Instant,
    val selectedTimeMode: SelectedTimeLightingMode?,
    val ambientIntensity: SceneLightIntensity?,
    val sun: DirectionalSceneLight,
    val moon: DirectionalSceneLight,
    val lunarIlluminatedFraction: SceneLightIntensity?,
    val cloudAttenuation: SceneLightIntensity?,
    val cloudCoverEvidence: SceneEvidence?,
) {
    companion object {
        fun resolve(
            reading: SceneReading,
            clouds: SceneCloudDecision,
        ): EnvironmentalLightingState {
            val selectedLighting = SelectedTimeLightingProjection.project(reading)
            val cloudEvidence = reading.cloudCoverPercent?.evidence
            val supportedCloudCover = clouds.coverFraction?.takeIf { fraction ->
                cloudEvidence == SceneEvidence.SUPPLIED && fraction.isFinite() && fraction in 0.0..1.0
            }
            val lunarState = reading.calculatedLunarState

            return EnvironmentalLightingState(
                selectedInstant = reading.selectedInstant,
                selectedTimeMode = selectedLighting?.mode,
                ambientIntensity = selectedLighting?.let {
                    SceneLightIntensity((1f - it.ambientDarkness()).toDouble())
                },
                sun = solarLight(reading),
                moon = lunarLight(lunarState),
                lunarIlluminatedFraction = lunarState?.illuminatedFraction?.let(::SceneLightIntensity),
                cloudAttenuation = supportedCloudCover?.let { SceneLightIntensity(1.0 - it) },
                cloudCoverEvidence = cloudEvidence,
            )
        }

        private fun solarLight(reading: SceneReading): DirectionalSceneLight {
            val events = reading.solarEvents
            if (events == null || !events.hasCompleteDaylight) {
                return unavailable(SceneLightAvailability.INCOMPLETE_SOLAR_EVENTS)
            }
            val position = reading.solarPosition ?: return unavailable(SceneLightAvailability.MISSING_INPUT)
            if (position.geometricElevationDegrees <= 0.0) {
                return unavailable(SceneLightAvailability.BELOW_HORIZON)
            }
            return available(position.azimuthDegrees, position.geometricElevationDegrees)
        }

        private fun lunarLight(state: LunarAstronomicalState?): DirectionalSceneLight {
            val position = state?.position ?: return unavailable(SceneLightAvailability.MISSING_INPUT)
            if (position.geometricElevationDegrees <= 0.0) {
                return unavailable(SceneLightAvailability.BELOW_HORIZON)
            }
            return available(position.azimuthDegrees, position.geometricElevationDegrees)
        }

        private fun available(azimuth: Double, elevation: Double) = DirectionalSceneLight(
            availability = SceneLightAvailability.AVAILABLE,
            direction = SceneLightDirection(azimuth, elevation),
        )

        private fun unavailable(availability: SceneLightAvailability) = DirectionalSceneLight(
            availability = availability,
            direction = null,
        )
    }
}
