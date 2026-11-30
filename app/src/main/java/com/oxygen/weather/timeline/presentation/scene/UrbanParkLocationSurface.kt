package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Urban Park's tower face and its inset lettering area, measured in the Middleground plane. */
internal object UrbanParkLocationSurface {
    val geometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.MIDDLEGROUND,
        face = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.546f, .343f),
            topRight = ScenePlanePoint(.689f, .343f),
            bottomRight = ScenePlanePoint(.697f, .392f),
            bottomLeft = ScenePlanePoint(.548f, .392f),
        ),
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.557f, .353f),
            topRight = ScenePlanePoint(.678f, .353f),
            bottomRight = ScenePlanePoint(.685f, .381f),
            bottomLeft = ScenePlanePoint(.559f, .381f),
        ),
    )
}
