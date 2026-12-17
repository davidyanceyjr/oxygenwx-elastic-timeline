package com.oxygen.weather.scenecore

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

/** Draws a plane and applies a brush only where the source image has alpha. */
public fun DrawScope.drawScenePlaneWithGrade(
    image: ImageBitmap,
    transform: ScenePlaneTransform,
    grade: Brush,
) {
    val left = maxOf(0f, transform.destinationOffset.x.toFloat())
    val top = maxOf(0f, transform.destinationOffset.y.toFloat())
    val right = minOf(size.width, transform.destinationOffset.x + transform.destinationSize.width.toFloat())
    val bottom = minOf(size.height, transform.destinationOffset.y + transform.destinationSize.height.toFloat())
    if (right <= left || bottom <= top) return

    val canvas = drawContext.canvas
    canvas.saveLayer(Rect(left, top, right, bottom), Paint())
    try {
        drawImage(
            image = image,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(image.width, image.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            filterQuality = FilterQuality.Medium,
        )
        // SrcAtop retains the plane layer's alpha and cannot affect prior scene content.
        drawRect(brush = grade, blendMode = BlendMode.SrcAtop)
    } finally {
        canvas.restore()
    }
}
