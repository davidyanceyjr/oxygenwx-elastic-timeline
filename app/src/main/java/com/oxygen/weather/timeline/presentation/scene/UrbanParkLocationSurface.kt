package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Urban Park's mural location-label area, measured in the Foreground plane. */
internal object UrbanParkLocationSurface {
    val geometry = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.090f, .320f),
            topRight = ScenePlanePoint(.405f, .385f),
            bottomRight = ScenePlanePoint(.405f, .660f),
            bottomLeft = ScenePlanePoint(.090f, .595f),
        ),
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.123f, .355f),
            topRight = ScenePlanePoint(.343f, .386f),
            bottomRight = ScenePlanePoint(.343f, .476f),
            bottomLeft = ScenePlanePoint(.123f, .445f),
        ),
    )
}
