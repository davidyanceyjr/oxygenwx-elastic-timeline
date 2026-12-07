package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** The selected place on the blue sign and present local clock shown on the tower. */
internal data class UrbanParkLocationSign(
    val locationLabel: String?,
    val currentInstant: Instant,
    val zone: ZoneId,
) {
    val locationText: String = locationLabel?.trim()?.replace(WHITESPACE, " ")
        ?.takeIf(String::isNotEmpty) ?: "Selected location"
    val cityText: String = locationText.substringBefore(",").trim()
    val administrativeAreaText: String = locationText.substringAfter(",", "").trim()
    val currentTimeLabel: String = currentInstant.atZone(zone).format(TIME_FORMAT)
    val accessibleDescription: String =
        "Location on blue sign: $locationText. Local time on tower: $currentTimeLabel."

    private companion object {
        val WHITESPACE = Regex("\\s+")
        val TIME_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.US)
    }
}
