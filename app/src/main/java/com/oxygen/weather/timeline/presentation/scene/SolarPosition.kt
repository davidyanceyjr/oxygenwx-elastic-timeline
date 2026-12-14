package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import java.time.Instant
import java.time.ZoneOffset
import net.e175.klaus.solarpositioning.SPA

/** Solar azimuth clockwise from true north and geometric elevation above the horizon. */
data class SolarPosition(
    val azimuthDegrees: Double,
    val geometricElevationDegrees: Double,
) {
    init {
        require(azimuthDegrees.isFinite() && azimuthDegrees in 0.0..360.0)
        require(geometricElevationDegrees.isFinite() && geometricElevationDegrees in -90.0..90.0)
    }
}

/** Azimuths calculated at the supplied sunrise and sunset instants for one local event date. */
data class SolarPathAnchors(
    val sunrise: SolarPosition,
    val sunset: SolarPosition,
)

/**
 * NREL SPA adapter for catalog coordinates and absolute instants.
 *
 * Catalog Instants are UTC and are treated as the UT1 approximation. SPA receives the fixed
 * current-catalog ΔT and derives TT from UT1 + ΔT. No atmospheric refraction is applied.
 */
object NrelSolarPositionModel {
    const val CATALOG_DELTA_T_SECONDS = 69.0

    fun calculate(
        coordinates: GeoCoordinates,
        instant: Instant,
        observerElevationMeters: Double = 0.0,
        deltaTSeconds: Double = CATALOG_DELTA_T_SECONDS,
    ): SolarPosition {
        require(observerElevationMeters.isFinite())
        require(deltaTSeconds.isFinite())
        val spa = SPA.calculateSolarPosition(
            instant.atZone(ZoneOffset.UTC),
            coordinates.latitudeDegrees,
            coordinates.longitudeDegrees,
            observerElevationMeters,
            deltaTSeconds,
        )
        return SolarPosition(
            azimuthDegrees = spa.azimuth(),
            geometricElevationDegrees = 90.0 - spa.zenithAngle(),
        )
    }
}

internal object SolarPhaseRules {
    const val CIVIL_TWILIGHT_ELEVATION_DEGREES = -6.0

    fun phaseAt(events: SolarDayEvents?, instant: Instant, geometricElevationDegrees: Double): LightPhase {
        if (events == null || !events.hasCompleteDaylight || !geometricElevationDegrees.isFinite()) {
            return LightPhase.UNAVAILABLE
        }
        val sunrise = requireNotNull(events.sunriseInstant)
        val sunset = requireNotNull(events.sunsetInstant)
        return when {
            instant >= sunrise && instant <= sunset -> LightPhase.DAY
            instant < sunrise && geometricElevationDegrees >= CIVIL_TWILIGHT_ELEVATION_DEGREES -> LightPhase.DAWN
            instant > sunset && geometricElevationDegrees >= CIVIL_TWILIGHT_ELEVATION_DEGREES -> LightPhase.DUSK
            else -> LightPhase.NIGHT
        }
    }
}

/** Left-to-right scene projection of the daily clockwise azimuth sweep. */
internal object SolarPathProjection {
    const val LEFT_X = .12f
    const val RIGHT_X = .88f
    const val SCENE_HORIZON_Y = .42f
    const val SKY_TOP_Y = .04f

    fun cuePosition(
        selectedInstant: Instant,
        events: SolarDayEvents?,
        selectedPosition: SolarPosition?,
        anchors: SolarPathAnchors?,
    ): Pair<Float, Float>? {
        if (events == null || !events.hasCompleteDaylight || selectedPosition == null || anchors == null) return null
        val sunrise = requireNotNull(events.sunriseInstant)
        val sunset = requireNotNull(events.sunsetInstant)
        val progress = sweepProgress(selectedInstant, events, selectedPosition, anchors) ?: return null
        val x = when (selectedInstant) {
            sunrise -> LEFT_X
            sunset -> RIGHT_X
            else -> {
                LEFT_X + (RIGHT_X - LEFT_X) * if (selectedInstant in sunrise..sunset) {
                    progress.coerceIn(0.0, 1.0).toFloat()
                } else {
                    progress.toFloat()
                }
            }
        }
        val y = SCENE_HORIZON_Y -
            (selectedPosition.geometricElevationDegrees / 90.0).toFloat() * (SCENE_HORIZON_Y - SKY_TOP_Y)
        return x to y
    }

    /**
     * Returns unbounded progress over the supplied sunrise-to-sunset azimuth sweep.
     * Values before sunrise are below 0 and values after sunset are above 1.
     */
    fun sweepProgress(
        selectedInstant: Instant,
        events: SolarDayEvents?,
        selectedPosition: SolarPosition?,
        anchors: SolarPathAnchors?,
    ): Double? {
        val azimuthDegrees = selectedPosition?.azimuthDegrees ?: return null
        return sweepProgress(selectedInstant, events, azimuthDegrees, anchors)
    }

    fun sweepProgress(
        selectedInstant: Instant,
        events: SolarDayEvents?,
        selectedAzimuthDegrees: Double,
        anchors: SolarPathAnchors?,
    ): Double? {
        if (events == null || !events.hasCompleteDaylight || anchors == null) {
            return null
        }
        if (!selectedAzimuthDegrees.isFinite() || selectedAzimuthDegrees !in 0.0..360.0) return null
        val sunrise = requireNotNull(events.sunriseInstant)
        val sweep = clockwiseDistance(anchors.sunrise.azimuthDegrees, anchors.sunset.azimuthDegrees)
        if (sweep <= 1e-9) return null
        val offset = if (selectedInstant < sunrise) {
            -clockwiseDistance(selectedAzimuthDegrees, anchors.sunrise.azimuthDegrees)
        } else {
            clockwiseDistance(anchors.sunrise.azimuthDegrees, selectedAzimuthDegrees)
        }
        return offset / sweep
    }

    private fun clockwiseDistance(fromDegrees: Double, toDegrees: Double): Double =
        ((toDegrees - fromDegrees) % 360.0 + 360.0) % 360.0
}
