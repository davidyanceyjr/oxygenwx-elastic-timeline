package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** The location fixture group painted inside the Urban Park kiosk's white placard. */
internal object UrbanParkLocationSurface {
    const val WELCOME_LABEL = "Welcome"
    const val DAY_TEXT_COLOR = 0xFF334A61
    const val NIGHT_TEXT_COLOR = 0xFFFFE6AC

    // Inner white writing area of the kiosk placard in the middleground source image.
    val board = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.618f, .560f),
        topRight = ScenePlanePoint(.754f, .559f),
        bottomRight = ScenePlanePoint(.754f, .635f),
        bottomLeft = ScenePlanePoint(.618f, .636f),
    )

    val welcome = text(top = .04f, bottom = .23f)
    val locationValue = text(top = .26f, bottom = .47f)
    val populationValue = text(top = .50f, bottom = .69f)
    val precipitationValue = text(top = .72f, bottom = .94f)

    private fun text(top: Float, bottom: Float): ScenePaintedSurfaceGeometry =
        ScenePaintedSurfaceGeometry(
            plane = ScenePlane.MIDDLEGROUND,
            face = board,
            textRegion = inset(board, left = .06f, top = top, right = .94f, bottom = bottom),
        )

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
