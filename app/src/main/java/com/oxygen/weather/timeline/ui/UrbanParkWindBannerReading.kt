package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.CompassDirection

/** Wind facts already projected for the selected instant and current display units. */
internal data class UrbanParkWindBannerReading(
    val direction: CompassDirection?,
    val speedLabel: String?,
) {
    val displaySpeed: String
        get() = speedLabel?.trim()?.takeIf(String::isNotEmpty) ?: "—"

    val directionSpeedLabel: String
        get() = "${direction?.abbreviation ?: "—"} $displaySpeed"

    val contentDescription: String
        get() = buildString {
            append("Wind")
            append(direction?.let { ", from ${it.spokenName}" } ?: ", direction unavailable")
            append(speedLabel?.trim()?.takeIf(String::isNotEmpty)?.let { ", speed $it" } ?: ", speed unavailable")
        }

    companion object {
        fun from(
            speedLabel: String?,
            directionDegrees: Double?,
        ): UrbanParkWindBannerReading =
            UrbanParkWindBannerReading(
                direction = CompassDirection.fromBearing(directionDegrees),
                speedLabel = speedLabel?.trim()?.takeIf(String::isNotEmpty),
            )
    }
}
