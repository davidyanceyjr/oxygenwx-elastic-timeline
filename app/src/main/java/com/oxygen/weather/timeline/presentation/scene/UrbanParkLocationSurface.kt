package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Location lettering and its touch surface on the Urban Park sign beneath the lamp-post. */
internal object UrbanParkLocationSurface {
    const val WELCOME_TO_LABEL = "Welcome To"

    private val woodenCrosspiece = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.744f, .505f),
        topRight = ScenePlanePoint(.955f, .502f),
        bottomRight = ScenePlanePoint(.947f, .520f),
        bottomLeft = ScenePlanePoint(.752f, .522f),
    )

    val welcomeTo = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = woodenCrosspiece,
        textRegion = headerTextRegion(),
    )

    val populationValue = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.793f, .481f),
            topRight = ScenePlanePoint(.913f, .480f),
            bottomRight = ScenePlanePoint(.939f, .504f),
            bottomLeft = ScenePlanePoint(.768f, .505f),
        ),
        textRegion = ScenePlaneQuadrilateral(
            topLeft = ScenePlanePoint(.799f, .486f),
            topRight = ScenePlanePoint(.908f, .485f),
            bottomRight = ScenePlanePoint(.925f, .500f),
            bottomLeft = ScenePlanePoint(.781f, .501f),
        ),
    )

    val board = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.775f, .522f),
        topRight = ScenePlanePoint(.919f, .520f),
        bottomRight = ScenePlanePoint(.920f, .591f),
        bottomLeft = ScenePlanePoint(.778f, .591f),
    )

    val cityValue = text(top = .10f, bottom = .48f)
    val administrativeAreaValue = text(top = .52f, bottom = .90f)
    val timeValue by lazy(LazyThreadSafetyMode.NONE) {
        UrbanParkTowerPanel.text(top = -.045f, bottom = .30f)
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

    private fun headerTextRegion(): ScenePlaneQuadrilateral {
        fun point(x: Float, y: Float): ScenePlanePoint {
            val topX = woodenCrosspiece.topLeft.x + (woodenCrosspiece.topRight.x - woodenCrosspiece.topLeft.x) * x
            val topY = woodenCrosspiece.topLeft.y + (woodenCrosspiece.topRight.y - woodenCrosspiece.topLeft.y) * x
            val bottomX = woodenCrosspiece.bottomLeft.x + (woodenCrosspiece.bottomRight.x - woodenCrosspiece.bottomLeft.x) * x
            val bottomY = woodenCrosspiece.bottomLeft.y + (woodenCrosspiece.bottomRight.y - woodenCrosspiece.bottomLeft.y) * x
            return ScenePlanePoint(
                x = topX + (bottomX - topX) * y,
                y = topY + (bottomY - topY) * y,
            )
        }

        val left = .06f
        val right = .94f
        val top = .06f
        val bottom = .94f
        return ScenePlaneQuadrilateral(
            topLeft = point(left, top),
            topRight = point(right, top),
            bottomRight = point(right, bottom),
            bottomLeft = point(left, bottom),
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
