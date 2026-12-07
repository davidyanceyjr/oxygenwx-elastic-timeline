package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Location lettering and its touch surface on the blue board beneath the Urban Park lamp-post. */
internal object UrbanParkLocationSurface {
    val board = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.775f, .522f),
        topRight = ScenePlanePoint(.919f, .520f),
        bottomRight = ScenePlanePoint(.920f, .591f),
        bottomLeft = ScenePlanePoint(.778f, .591f),
    )

    val cityValue = text(top = .10f, bottom = .48f)
    val administrativeAreaValue = text(top = .52f, bottom = .90f)
    val timeValue by lazy(LazyThreadSafetyMode.NONE) {
        UrbanParkTowerPanel.text(top = .3077f, bottom = .4957f)
    }

    private fun text(top: Float, bottom: Float): ScenePaintedSurfaceGeometry {
        return ScenePaintedSurfaceGeometry(
            plane = ScenePlane.FOREGROUND,
            face = board,
            textRegion = ScenePlaneQuadrilateral(
                topLeft = point(.08f, top),
                topRight = point(.92f, top),
                bottomRight = point(.92f, bottom),
                bottomLeft = point(.08f, bottom),
            ),
        )
    }

    private fun point(x: Float, y: Float): ScenePlanePoint {
        val topX = board.topLeft.x + (board.topRight.x - board.topLeft.x) * x
        val topY = board.topLeft.y + (board.topRight.y - board.topLeft.y) * x
        val bottomX = board.bottomLeft.x + (board.bottomRight.x - board.bottomLeft.x) * x
        val bottomY = board.bottomLeft.y + (board.bottomRight.y - board.bottomLeft.y) * x
        return ScenePlanePoint(
            x = topX + (bottomX - topX) * y,
            y = topY + (bottomY - topY) * y,
        )
    }
}
