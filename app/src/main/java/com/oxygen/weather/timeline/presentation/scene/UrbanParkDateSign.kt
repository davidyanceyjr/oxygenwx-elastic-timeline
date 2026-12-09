package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Local current-date text painted into the Urban Park tower's existing black panel. */
internal data class UrbanParkDateSign(
    val currentInstant: Instant,
    val zone: ZoneId,
) {
    val currentDate = currentInstant.atZone(zone).toLocalDate()
    val weekdayLabel: String = currentDate.format(WEEKDAY_FORMAT)
    val monthDayLabel: String = currentDate.format(MONTH_DAY_FORMAT).uppercase(Locale.US)
    val displayText: String = "$weekdayLabel $monthDayLabel"
    val accessibleDescription: String =
        "Current date on tower: ${currentDate.format(ACCESSIBLE_DATE_FORMAT)}."

    private companion object {
        val WEEKDAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("EEEE", Locale.US)
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}

/** Weekday and month/date rows inset on the tower panel, in Foreground plane coordinates. */
internal object UrbanParkDateSignSurface {
    val weekdayGeometry = UrbanParkTowerPanel.text(top = .35f, bottom = .63f)
    val monthDayGeometry = UrbanParkTowerPanel.text(top = .77f, bottom = 1.035f)
}
