package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import io.github.cosinekitty.astronomy.Aberration
import io.github.cosinekitty.astronomy.Body
import io.github.cosinekitty.astronomy.EquatorEpoch
import io.github.cosinekitty.astronomy.Observer
import io.github.cosinekitty.astronomy.Refraction
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.equator
import io.github.cosinekitty.astronomy.horizon
import io.github.cosinekitty.astronomy.moonPhase
import java.time.Instant
import java.time.ZoneOffset
import kotlin.math.acos
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/** Lunar azimuth is clockwise from true north; elevation is geometric, above the horizon. */
data class LunarPosition(
    val azimuthDegrees: Double,
    val geometricElevationDegrees: Double,
) {
    init {
        require(azimuthDegrees.isFinite() && azimuthDegrees in 0.0..<360.0)
        require(geometricElevationDegrees.isFinite() && geometricElevationDegrees in -90.0..90.0)
    }
}

enum class LunarPhaseTrend { WAXING, WANING }

/**
 * Selected-instant lunar astronomy, independent from provider-supplied daily lunar facts.
 * The geocentric phase cycle is 0 at new Moon, increases through 0.5 at full Moon, and wraps to 0.
 * The phase angle and illumination are calculated topocentrically for the catalog observer.
 * Bright-limb position angle is measured from celestial north toward east in degrees.
 */
data class LunarAstronomicalState(
    val position: LunarPosition,
    val phaseCycleFraction: Double,
    /** Sun-Moon-observer angle: 0 degrees is full Moon, 180 degrees is new Moon. */
    val phaseAngleDegrees: Double,
    val illuminatedFraction: Double,
    val phaseTrend: LunarPhaseTrend,
    val brightLimbPositionAngleDegrees: Double?,
) {
    init {
        require(phaseCycleFraction.isFinite() && phaseCycleFraction in 0.0..<1.0)
        require(phaseAngleDegrees.isFinite() && phaseAngleDegrees in 0.0..180.0)
        require(illuminatedFraction.isFinite() && illuminatedFraction in 0.0..1.0)
        require(brightLimbPositionAngleDegrees == null ||
            brightLimbPositionAngleDegrees.isFinite() && brightLimbPositionAngleDegrees in 0.0..<360.0)
    }
}

/**
 * Astronomy Engine adapter for a catalog observer and an absolute selected instant.
 * UTC calendar fields are passed to its [Time] model, which supplies its internal UT1/UTC and TT
 * handling. Catalog elevation is intentionally assumed to be 0 m, and refraction is disabled.
 */
object AstronomyEngineLunarModel {
    const val VERSION = "astronomy-engine-2.1.19-lunar-v1"
    const val OBSERVER_ELEVATION_METERS = 0.0
    /** Suppress unstable limb bearings within one degree of conjunction or opposition. */
    const val BRIGHT_LIMB_MIN_SEPARATION_DEGREES = 1.0

    fun calculate(coordinates: GeoCoordinates, instant: Instant): LunarAstronomicalState {
        val utc = instant.atZone(ZoneOffset.UTC)
        val time = Time(
            utc.year,
            utc.monthValue,
            utc.dayOfMonth,
            utc.hour,
            utc.minute,
            utc.second + utc.nano / 1_000_000_000.0,
        )
        val observer = Observer(
            coordinates.latitudeDegrees,
            coordinates.longitudeDegrees,
            OBSERVER_ELEVATION_METERS,
        )
        val moon = equator(Body.Moon, time, observer, EquatorEpoch.OfDate, Aberration.Corrected)
        val sun = equator(Body.Sun, time, observer, EquatorEpoch.OfDate, Aberration.Corrected)
        val horizontalMoon = horizon(time, observer, moon.ra, moon.dec, Refraction.None)
        val phaseCycleAngle = normalizeDegrees(moonPhase(time))
        val moonPosition = equatorialVector(moon.ra, moon.dec, moon.dist)
        val sunPosition = equatorialVector(sun.ra, sun.dec, sun.dist)
        val phaseAngle = angleBetween(sunPosition - moonPosition, moonPosition * -1.0)
        val illumination = (1.0 + cos(Math.toRadians(phaseAngle))) / 2.0

        return LunarAstronomicalState(
            position = LunarPosition(
                azimuthDegrees = normalizeDegrees(horizontalMoon.azimuth),
                geometricElevationDegrees = horizontalMoon.altitude,
            ),
            phaseCycleFraction = phaseCycleAngle / 360.0,
            phaseAngleDegrees = phaseAngle,
            illuminatedFraction = illumination,
            phaseTrend = if (phaseCycleAngle < 180.0) LunarPhaseTrend.WAXING else LunarPhaseTrend.WANING,
            brightLimbPositionAngleDegrees = brightLimbPositionAngle(sun.ra, sun.dec, moon.ra, moon.dec),
        )
    }

    private fun equatorialVector(rightAscensionHours: Double, declinationDegrees: Double, distanceAu: Double): Vector3 {
        val rightAscension = rightAscensionHours * Math.PI / 12.0
        val declination = Math.toRadians(declinationDegrees)
        val cosDeclination = cos(declination)
        return Vector3(
            x = distanceAu * cosDeclination * cos(rightAscension),
            y = distanceAu * cosDeclination * sin(rightAscension),
            z = distanceAu * sin(declination),
        )
    }

    private fun angleBetween(first: Vector3, second: Vector3): Double {
        val cosine = (first dot second) / (first.magnitude() * second.magnitude())
        return Math.toDegrees(acos(cosine.coerceIn(-1.0, 1.0)))
    }

    internal fun brightLimbPositionAngle(
        sunRightAscensionHours: Double,
        sunDeclinationDegrees: Double,
        moonRightAscensionHours: Double,
        moonDeclinationDegrees: Double,
    ): Double? {
        val deltaRa = (sunRightAscensionHours - moonRightAscensionHours) * Math.PI / 12.0
        val sunDec = Math.toRadians(sunDeclinationDegrees)
        val moonDec = Math.toRadians(moonDeclinationDegrees)
        val east = cos(sunDec) * sin(deltaRa)
        val north = sin(sunDec) * cos(moonDec) - cos(sunDec) * sin(moonDec) * cos(deltaRa)
        val separationSine = hypot(east, north)
        if (separationSine <= sin(Math.toRadians(BRIGHT_LIMB_MIN_SEPARATION_DEGREES))) return null
        return normalizeDegrees(Math.toDegrees(atan2(east, north)))
    }

    private fun normalizeDegrees(degrees: Double): Double = (degrees % 360.0 + 360.0) % 360.0

    private data class Vector3(val x: Double, val y: Double, val z: Double) {
        infix fun dot(other: Vector3): Double = x * other.x + y * other.y + z * other.z
        operator fun minus(other: Vector3) = Vector3(x - other.x, y - other.y, z - other.z)
        operator fun times(scale: Double) = Vector3(x * scale, y * scale, z * scale)
        fun magnitude() = kotlin.math.sqrt(this dot this)
    }
}
