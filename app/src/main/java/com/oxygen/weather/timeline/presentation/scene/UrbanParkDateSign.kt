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
    val weekdayLabel: String = selectedDate.format(WEEKDAY_FORMAT)
    val monthDayLabel: String = selectedDate.format(MONTH_DAY_FORMAT).uppercase(Locale.US)
    val displayText: String = "$weekdayLabel $monthDayLabel"
    val accessibleDescription: String =
        "Date on sign: ${selectedDate.format(ACCESSIBLE_DATE_FORMAT)}."

    private companion object {
        val WEEKDAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("EEEE", Locale.US)
        val MONTH_DAY_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.US)
        val ACCESSIBLE_DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
    }
}

/** The date's two wooden faces and their inset glyph regions, in Foreground plane coordinates. */
internal object UrbanParkDateSignSurface {
    private const val WEEKDAY_REFERENCE_WIDTH_PX = 1440f
    private const val WEEKDAY_REFERENCE_HEIGHT_PX = 2960f
    private const val WEEKDAY_LEFT_ADJUSTMENT_PX = 9f
    private const val WEEKDAY_DOWN_ADJUSTMENT_PX = 11f
    private const val WEEKDAY_CENTER_X =
        .85f - WEEKDAY_LEFT_ADJUSTMENT_PX / WEEKDAY_REFERENCE_WIDTH_PX
    private const val WEEKDAY_TEXT_HALF_WIDTH = .085f
    private const val WEEKDAY_CCW_SLOPE = .0349f
    private const val WEEKDAY_LEFT_X = WEEKDAY_CENTER_X - WEEKDAY_TEXT_HALF_WIDTH
    private const val WEEKDAY_RIGHT_X = WEEKDAY_CENTER_X + WEEKDAY_TEXT_HALF_WIDTH
    private const val WEEKDAY_VERTICAL_ADJUSTMENT =
        WEEKDAY_DOWN_ADJUSTMENT_PX / WEEKDAY_REFERENCE_HEIGHT_PX
    private const val WEEKDAY_TOP_LEFT_Y = .4778f + WEEKDAY_VERTICAL_ADJUSTMENT
    private const val WEEKDAY_TOP_RIGHT_Y =
        WEEKDAY_TOP_LEFT_Y - 2f * WEEKDAY_TEXT_HALF_WIDTH * WEEKDAY_CCW_SLOPE
    private const val WEEKDAY_BOTTOM_LEFT_Y = .4998f + WEEKDAY_VERTICAL_ADJUSTMENT
    private const val WEEKDAY_BOTTOM_RIGHT_Y =
        WEEKDAY_BOTTOM_LEFT_Y - 2f * WEEKDAY_TEXT_HALF_WIDTH * WEEKDAY_CCW_SLOPE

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
            // Center over the month/day label with the requested Pixel offsets and 2-degree angle.
            topLeft = ScenePlanePoint(WEEKDAY_LEFT_X, WEEKDAY_TOP_LEFT_Y),
            topRight = ScenePlanePoint(WEEKDAY_RIGHT_X, WEEKDAY_TOP_RIGHT_Y),
            bottomRight = ScenePlanePoint(WEEKDAY_RIGHT_X, WEEKDAY_BOTTOM_RIGHT_Y),
            bottomLeft = ScenePlanePoint(WEEKDAY_LEFT_X, WEEKDAY_BOTTOM_LEFT_Y),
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
