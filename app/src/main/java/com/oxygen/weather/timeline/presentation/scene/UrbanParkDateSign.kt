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
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}

/** The date's two wooden faces and their inset glyph regions, in Foreground plane coordinates. */
internal object UrbanParkDateSignSurface {
    private const val WEEKDAY_PREVIOUS_OPTICAL_CENTER_OFFSET_X = .004f
    private const val WEEKDAY_REFERENCE_VIEWPORT_WIDTH_PX = 1440f
    private const val WEEKDAY_LEFT_SHIFT_PX = 7f
    private const val WEEKDAY_OPTICAL_CENTER_OFFSET_X =
        WEEKDAY_PREVIOUS_OPTICAL_CENTER_OFFSET_X -
            WEEKDAY_LEFT_SHIFT_PX / WEEKDAY_REFERENCE_VIEWPORT_WIDTH_PX

    private val archFace = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.744f, .455f),
        topRight = ScenePlanePoint(.958f, .474f),
        bottomRight = ScenePlanePoint(.958f, .526f),
        bottomLeft = ScenePlanePoint(.744f, .522f),
    )

    private val monthDayBoardFace = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.737f, .504f),
        topRight = ScenePlanePoint(.963f, .499f),
        bottomRight = ScenePlanePoint(.963f, .521f),
        bottomLeft = ScenePlanePoint(.737f, .524f),
    )

    val weekdayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = archFace,
        textRegion = ScenePlaneQuadrilateral(
            // Keep the prior correction, then move the weekday 7 px left at the 1440 px reference width.
            topLeft = ScenePlanePoint(.7995f + WEEKDAY_OPTICAL_CENTER_OFFSET_X, .4735f),
            topRight = ScenePlanePoint(.9025f + WEEKDAY_OPTICAL_CENTER_OFFSET_X, .4705f),
            bottomRight = ScenePlanePoint(.9025f + WEEKDAY_OPTICAL_CENTER_OFFSET_X, .4925f),
            bottomLeft = ScenePlanePoint(.7995f + WEEKDAY_OPTICAL_CENTER_OFFSET_X, .4955f),
        ),
    )

    val monthDayGeometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = monthDayBoardFace,
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.744f, .5048f),
            topRight = ScenePlanePoint(.956f, .5001f),
            bottomRight = ScenePlanePoint(.956f, .5201f),
            bottomLeft = ScenePlanePoint(.744f, .523f),
        ),
    )
}
