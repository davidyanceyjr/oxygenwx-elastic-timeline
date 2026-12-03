package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Urban Park's water-tower inscription area, measured in the Middleground plane. */
internal object UrbanParkLocationSurface {
    val geometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.MIDDLEGROUND,
        face = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.300f, .175f),
            topRight = ScenePlanePoint(.665f, .175f),
            bottomRight = ScenePlanePoint(.665f, .310f),
            bottomLeft = ScenePlanePoint(.300f, .310f),
        ),
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.345f, .185f),
            topRight = ScenePlanePoint(.620f, .185f),
            bottomRight = ScenePlanePoint(.620f, .250f),
            bottomLeft = ScenePlanePoint(.345f, .250f),
        ),
    )
}
