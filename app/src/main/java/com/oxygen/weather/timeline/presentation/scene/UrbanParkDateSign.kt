package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Local selected-date text painted into the Urban Park tower's existing black panel. */
internal data class UrbanParkDateSign(
    val selectedInstant: Instant,
    val zone: ZoneId,
) {
    val selectedDate = selectedInstant.atZone(zone).toLocalDate()
    val weekdayLabel: String = selectedDate.format(WEEKDAY_FORMAT)
    val monthDayLabel: String = selectedDate.format(MONTH_DAY_FORMAT).uppercase(Locale.US)
    val displayText: String = "$weekdayLabel $monthDayLabel"
    val accessibleDescription: String =
        "Date on tower: ${selectedDate.format(ACCESSIBLE_DATE_FORMAT)}."

    private companion object {
        val WEEKDAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("EEEE", Locale.US)
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}

/** Weekday and month/date rows inset on the tower panel, in Foreground plane coordinates. */
internal object UrbanParkDateSignSurface {
    private val towerPanel = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.477f, .228f),
        topRight = ScenePlanePoint(.676f, .230f),
        bottomRight = ScenePlanePoint(.674f, .345f),
        bottomLeft = ScenePlanePoint(.478f, .345f),
    )

    val weekdayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = towerPanel,
        textRegion = row(.287f, .309f),
    )

    val monthDayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = towerPanel,
        textRegion = row(.310f, .333f),
    )

    private fun row(top: Float, bottom: Float) = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.493f, top),
        topRight = ScenePlanePoint(.660f, top + .002f),
        bottomRight = ScenePlanePoint(.660f, bottom + .002f),
        bottomLeft = ScenePlanePoint(.493f, bottom),
    )
}
