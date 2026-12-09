package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Location lettering and its touch surface on the Urban Park sign beneath the lamp-post. */
internal object UrbanParkLocationSurface {
    const val WELCOME_TO_LABEL = "Welcome To"

    private val upperWoodenFace = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.768f, .481f),
        topRight = ScenePlanePoint(.928f, .480f),
        bottomRight = ScenePlanePoint(.939f, .504f),
        bottomLeft = ScenePlanePoint(.768f, .505f),
    )

    private val woodenCrosspiece = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.744f, .505f),
        topRight = ScenePlanePoint(.955f, .502f),
        bottomRight = ScenePlanePoint(.947f, .520f),
        bottomLeft = ScenePlanePoint(.752f, .522f),
    )

    val welcomeTo = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = upperWoodenFace,
        textRegion = inset(upperWoodenFace, left = .06f, top = .06f, right = .94f, bottom = .94f),
    )

    val locationValue = ScenePaintedSurfaceGeometry(
        plane = ScenePlane.FOREGROUND,
        face = woodenCrosspiece,
        textRegion = inset(woodenCrosspiece, left = .06f, top = .08f, right = .94f, bottom = .92f),
    )

    val board = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.775f, .522f),
        topRight = ScenePlanePoint(.919f, .520f),
        bottomRight = ScenePlanePoint(.920f, .591f),
        bottomLeft = ScenePlanePoint(.778f, .591f),
    )

    val populationValue = text(top = .10f, bottom = .43f)
    val precipitationValue = text(top = .57f, bottom = .90f)
    val timeValue by lazy(LazyThreadSafetyMode.NONE) {
        UrbanParkTowerPanel.text(top = -.045f, bottom = .30f)
    }

    private fun text(top: Float, bottom: Float): ScenePaintedSurfaceGeometry {
        return ScenePaintedSurfaceGeometry(
            plane = ScenePlane.FOREGROUND,
            face = board,
            textRegion = inset(board, left = .08f, top = top, right = .92f, bottom = bottom),
        )
    }

    private fun inset(
        face: ScenePlaneQuadrilateral,
        left: Float,
        top: Float,
        right: Float,
        bottom: Float,
    ): ScenePlaneQuadrilateral {
        fun point(x: Float, y: Float): ScenePlanePoint {
            val topX = face.topLeft.x + (face.topRight.x - face.topLeft.x) * x
            val topY = face.topLeft.y + (face.topRight.y - face.topLeft.y) * x
            val bottomX = face.bottomLeft.x + (face.bottomRight.x - face.bottomLeft.x) * x
            val bottomY = face.bottomLeft.y + (face.bottomRight.y - face.bottomLeft.y) * x
            return ScenePlanePoint(
                x = topX + (bottomX - topX) * y,
                y = topY + (bottomY - topY) * y,
            )
        }
        return ScenePlaneQuadrilateral(
            topLeft = point(left, top),
            topRight = point(right, top),
            bottomRight = point(right, bottom),
            bottomLeft = point(left, bottom),
        )
    }
}
