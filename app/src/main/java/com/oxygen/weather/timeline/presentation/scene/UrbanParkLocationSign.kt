package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** The selected place and present local clock shown on the tower beneath the forecast date. */
internal data class UrbanParkLocationSign(
    val locationLabel: String?,
    val currentInstant: Instant,
    val zone: ZoneId,
) {
    val locationText: String = locationLabel?.trim()?.replace(WHITESPACE, " ")
        ?.takeIf(String::isNotEmpty) ?: "Selected location"
    val currentTimeLabel: String = currentInstant.atZone(zone).format(TIME_FORMAT)
    val accessibleDescription: String =
        "Location on tower: $locationText. Local time: $currentTimeLabel."

    private companion object {
        val WHITESPACE = Regex("\\s+")
        val TIME_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.US)
    }
}
