package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.CompassDirection

/** Wind facts already projected for the selected instant and current display units. */
internal data class UrbanParkWindBannerReading(
    val direction: CompassDirection?,
    val speedLabel: String?,
    val feelsLikeTemperatureLabel: String?,
) {
    val directionTemperatureLabel: String
        get() {
            val directionLabel = direction?.abbreviation
            val feelsLike = feelsLikeTemperatureLabel?.trim()?.takeIf(String::isNotEmpty)
                ?.removeSuffix("°")
                ?.replace('−', '-')
            return "${directionLabel ?: "—"} (${feelsLike ?: "—"})"
        }

    val displaySpeed: String
        get() = speedLabel?.trim()?.takeIf(String::isNotEmpty) ?: "—"

    val contentDescription: String
        get() = buildString {
            append("Wind")
            append(direction?.let { ", from ${it.spokenName}" } ?: ", direction unavailable")
            append(
                feelsLikeTemperatureLabel?.trim()?.takeIf(String::isNotEmpty)
                    ?.let { ", feels like $it" } ?: ", feels-like temperature unavailable",
            )
            append(speedLabel?.trim()?.takeIf(String::isNotEmpty)?.let { ", speed $it" } ?: ", speed unavailable")
        }

    companion object {
        fun from(
            speedLabel: String?,
            directionDegrees: Double?,
            feelsLikeTemperatureLabel: String?,
        ): UrbanParkWindBannerReading =
            UrbanParkWindBannerReading(
                direction = CompassDirection.fromBearing(directionDegrees),
                speedLabel = speedLabel?.trim()?.takeIf(String::isNotEmpty),
                feelsLikeTemperatureLabel = feelsLikeTemperatureLabel?.trim()?.takeIf(String::isNotEmpty),
            )
    }
}
