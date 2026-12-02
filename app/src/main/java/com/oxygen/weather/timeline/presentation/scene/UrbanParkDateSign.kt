package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Local selected-date text painted into the Urban Park sign's existing wooden header. */
internal data class UrbanParkDateSign(
    val selectedInstant: Instant,
    val zone: ZoneId,
) {
    val selectedDate = selectedInstant.atZone(zone).toLocalDate()
    val weekdayLabel: String = selectedDate.format(WEEKDAY_FORMAT).uppercase(Locale.US)
    val monthDayLabel: String = selectedDate.format(MONTH_DAY_FORMAT).uppercase(Locale.US)
    val displayText: String = "$weekdayLabel $monthDayLabel"
    val accessibleDescription: String =
        "Date on sign: ${selectedDate.format(ACCESSIBLE_DATE_FORMAT)}."

    private companion object {
        val WEEKDAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("EEE", Locale.US)
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}

/** The wooden arch and its inset glyph region, in Foreground plane coordinates. */
internal object UrbanParkDateSignSurface {
    private val face = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.744f, .455f),
        topRight = ScenePlanePoint(.958f, .474f),
        bottomRight = ScenePlanePoint(.958f, .526f),
        bottomLeft = ScenePlanePoint(.744f, .522f),
    )

    val weekdayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = face,
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.7995f, .462f),
            topRight = ScenePlanePoint(.9025f, .473f),
            bottomRight = ScenePlanePoint(.9025f, .495f),
            bottomLeft = ScenePlanePoint(.7995f, .484f),
        ),
    )

    val monthDayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = face,
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.7995f, .487f),
            topRight = ScenePlanePoint(.9025f, .498f),
            bottomRight = ScenePlanePoint(.9025f, .520f),
            bottomLeft = ScenePlanePoint(.7995f, .509f),
        ),
    )
}
