package com.oxygen.weather.timeline.presentation.scene

import android.graphics.Matrix
import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral

/** Invisible geometry for fitting every clock-tower inscription to the same four-corner face. */
internal object UrbanParkTowerPanel {
    val face = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.4814f, .2289f),
        topRight = ScenePlanePoint(.6685f, .2356f),
        bottomRight = ScenePlanePoint(.6685f, .3426f),
        bottomLeft = ScenePlanePoint(.4814f, .3405f),
    )

    fun text(top: Float, bottom: Float): ScenePaintedSurfaceGeometry {
        val panelToPlane = Matrix()
        val panelCorners = floatArrayOf(
            0f, 0f,
            1f, 0f,
            1f, 1f,
            0f, 1f,
        )
        val planeCorners = floatArrayOf(
            face.topLeft.x, face.topLeft.y,
            face.topRight.x, face.topRight.y,
            face.bottomRight.x, face.bottomRight.y,
            face.bottomLeft.x, face.bottomLeft.y,
        )
        check(panelToPlane.setPolyToPoly(panelCorners, 0, planeCorners, 0, 4))

        val insetLeft = .035f
        val insetRight = .965f
        val points = floatArrayOf(
            insetLeft, top,
            insetRight, top,
            insetRight, bottom,
            insetLeft, bottom,
        )
        panelToPlane.mapPoints(points)
        return ScenePaintedSurfaceGeometry(
            plane = ScenePlane.FOREGROUND,
            face = face,
            textRegion = ScenePlaneQuadrilateral(
                topLeft = ScenePlanePoint(points[0], points[1]),
                topRight = ScenePlanePoint(points[2], points[3]),
                bottomRight = ScenePlanePoint(points[4], points[5]),
                bottomLeft = ScenePlanePoint(points[6], points[7]),
            ),
        )
    }
}
