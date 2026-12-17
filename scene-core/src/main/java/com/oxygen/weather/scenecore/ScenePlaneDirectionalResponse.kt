package com.oxygen.weather.scenecore

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize

/** Applies one registered neutral receiver mask as a directional tint on an isolated scene plane. */
public fun DrawScope.drawScenePlaneDirectionalResponse(
    image: ImageBitmap,
    receiverMask: ImageBitmap,
    receiverBounds: IntRect,
    transform: ScenePlaneTransform,
    tint: Color,
    intensity: Float,
    cloudAttenuation: Float?,
) {
    require(intensity.isFinite() && intensity in 0f..1f)
    require(cloudAttenuation == null || cloudAttenuation.isFinite() && cloudAttenuation in 0f..1f)
    require(receiverMask.width == image.width && receiverMask.height == image.height)
    require(receiverBounds.left >= 0 && receiverBounds.top >= 0)
    require(receiverBounds.right <= image.width && receiverBounds.bottom <= image.height)
    require(receiverBounds.width > 0 && receiverBounds.height > 0)
    if (intensity <= 0f) return

    val scaleX = transform.destinationSize.width.toFloat() / image.width
    val scaleY = transform.destinationSize.height.toFloat() / image.height
    val left = maxOf(0f, transform.destinationOffset.x + receiverBounds.left * scaleX)
    val top = maxOf(0f, transform.destinationOffset.y + receiverBounds.top * scaleY)
    val right = minOf(
        size.width,
        transform.destinationOffset.x + receiverBounds.right * scaleX,
    )
    val bottom = minOf(
        size.height,
        transform.destinationOffset.y + receiverBounds.bottom * scaleY,
    )
    if (right <= left || bottom <= top) return

    // Missing cloud evidence omits only the extra multiplier; it remains unavailable upstream.
    val cloudMultiplier = cloudAttenuation?.let { .35f + .65f * it } ?: 1f
    val responseTint = tint.copy(alpha = tint.alpha * intensity * cloudMultiplier)
    val canvas = drawContext.canvas
    canvas.saveLayer(Rect(left, top, right, bottom), Paint().apply { blendMode = BlendMode.SrcAtop })
    try {
        drawImage(
            image = receiverMask,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(receiverMask.width, receiverMask.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            colorFilter = ColorFilter.tint(responseTint),
            filterQuality = FilterQuality.Medium,
        )
        // Clip the response to the source plane's alpha before SrcAtop composites it.
        drawImage(
            image = image,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(image.width, image.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            blendMode = BlendMode.DstIn,
            filterQuality = FilterQuality.Medium,
        )
    } finally {
        canvas.restore()
    }
}
