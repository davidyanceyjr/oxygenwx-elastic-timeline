package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Data regions painted into the blue slate panel beneath the Urban Park date boards. */
internal object UrbanParkLocationSurface {
    private val panel = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.744f, .526f),
        topRight = ScenePlanePoint(.957f, .522f),
        bottomRight = ScenePlanePoint(.957f, .611f),
        bottomLeft = ScenePlanePoint(.744f, .611f),
    )

    private const val THREE_PIXELS_AT_REFERENCE_HEIGHT = 3f / 2960f

    val locationValue = geometry(
        ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.744f, .530f),
            topRight = ScenePlanePoint(.957f, .526f),
            bottomRight = ScenePlanePoint(.957f, .568f - THREE_PIXELS_AT_REFERENCE_HEIGHT),
            bottomLeft = ScenePlanePoint(.744f, .568f - THREE_PIXELS_AT_REFERENCE_HEIGHT),
        ),
    )
    val timeValue = geometry(.758f, .568f, .943f, .594f)

    private fun geometry(textRegion: ScenePlaneQuadrilateral) =
        ScenePaintedSurfaceGeometry(
            plane = ScenePlane.FOREGROUND,
            face = panel,
            textRegion = textRegion,
        )

    private fun geometry(left: Float, top: Float, right: Float, bottom: Float) = geometry(
        ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(left, top),
            topRight = ScenePlanePoint(right, top),
            bottomRight = ScenePlanePoint(right, bottom),
            bottomLeft = ScenePlanePoint(left, bottom),
        ),
    )
}
