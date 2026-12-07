package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Location and current time regions painted into the Urban Park tower's black face. */
internal object UrbanParkLocationSurface {
    private val towerPanel = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.477f, .228f),
        topRight = ScenePlanePoint(.676f, .230f),
        bottomRight = ScenePlanePoint(.674f, .345f),
        bottomLeft = ScenePlanePoint(.478f, .345f),
    )

    val locationValue = geometry(
        row(.240f, .263f),
    )
    val timeValue = geometry(row(.264f, .286f))

    private fun geometry(textRegion: ScenePlaneQuadrilateral) =
        ScenePaintedSurfaceGeometry(
            plane = ScenePlane.FOREGROUND,
            face = towerPanel,
            textRegion = textRegion,
        )

    private fun row(top: Float, bottom: Float) =
        ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.493f, top),
            topRight = ScenePlanePoint(.660f, top + .002f),
            bottomRight = ScenePlanePoint(.660f, bottom + .002f),
            bottomLeft = ScenePlanePoint(.493f, bottom),
        )
}
