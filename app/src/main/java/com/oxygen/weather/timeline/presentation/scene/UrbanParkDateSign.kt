package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Local current-date text painted along the Urban Park mural's upper edge. */
internal data class UrbanParkDateSign(
    val currentInstant: Instant,
    val zone: ZoneId,
) {
    val currentDate = currentInstant.atZone(zone).toLocalDate()
    val monthDayLabel: String = currentDate.format(MONTH_DAY_FORMAT).uppercase(Locale.US)
    val accessibleDescription: String =
        "Current date on mural: ${currentDate.format(ACCESSIBLE_DATE_FORMAT)}."

    private companion object {
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}
