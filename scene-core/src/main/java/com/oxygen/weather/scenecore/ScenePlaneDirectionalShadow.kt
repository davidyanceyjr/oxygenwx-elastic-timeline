package com.oxygen.weather.scenecore

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import kotlin.math.PI
import kotlin.math.sin
import kotlin.math.sqrt

/** Source-space translation for one bounded directional shadow. */
public data class ScenePlaneDirectionalShadowProjection(
    public val offsetX: Float,
    public val offsetY: Float,
    public val length: Float,
) {
    init {
        require(offsetX.isFinite() && offsetY.isFinite())
        require(length.isFinite() && length in 0f..MAX_DIRECTIONAL_SHADOW_LENGTH)
    }

    public companion object {
        public const val MAX_DIRECTIONAL_SHADOW_LENGTH: Float = 280f
    }
}

/** One caster contour mapped into a bounded silhouette that stays attached to a receiver anchor. */
public data class ScenePlaneDirectionalShadowFootprint(
    public val image: ImageBitmap,
    public val casterBounds: IntRect,
    public val anchorX: Float,
    public val anchorY: Float,
    public val width: Float,
) {
    init {
        require(casterBounds.left >= 0 && casterBounds.top >= 0)
        require(casterBounds.right <= image.width && casterBounds.bottom <= image.height)
        require(casterBounds.width > 0 && casterBounds.height > 0)
        require(anchorX.isFinite() && anchorY.isFinite())
        require(width.isFinite() && width > 0f)
    }
}

/** Projects opposite a source over one flat artwork plane, with a finite near-horizon cap. */
public fun projectScenePlaneDirectionalShadow(
    sourceHorizontalComponent: Float,
    sourceElevationDegrees: Float,
): ScenePlaneDirectionalShadowProjection {
    require(sourceHorizontalComponent.isFinite() && sourceHorizontalComponent in -1f..1f)
    require(sourceElevationDegrees.isFinite() && sourceElevationDegrees in 0f..90f)

    val elevation = sourceElevationDegrees * (PI.toFloat() / 180f)
    val length = (ScenePlaneDirectionalShadowProjection.MAX_DIRECTIONAL_SHADOW_LENGTH *
        (1f - sin(elevation))).coerceIn(0f, ScenePlaneDirectionalShadowProjection.MAX_DIRECTIONAL_SHADOW_LENGTH)
    val horizontal = -sourceHorizontalComponent
    val vertical = 1f
    val magnitude = sqrt(horizontal * horizontal + vertical * vertical)
    return ScenePlaneDirectionalShadowProjection(
        offsetX = horizontal / magnitude * length,
        offsetY = vertical / magnitude * length,
        length = length,
    )
}

/** A restrained, fixed footprint on a receiving plane. Radii are source-grid pixels. */
public data class ScenePlaneContactShadow(
    public val centerX: Float,
    public val centerY: Float,
    public val radiusX: Float,
    public val radiusY: Float,
    public val opacity: Float = 0.12f,
) {
    init {
        require(centerX.isFinite() && centerY.isFinite())
        require(radiusX.isFinite() && radiusX > 0f)
        require(radiusY.isFinite() && radiusY > 0f)
        require(opacity.isFinite() && opacity in 0f..0.12f)
    }
}

/**
 * Draws fixed contact footprints only where both the foreground and receiver masks overlap.
 * [featherRadiusPx] is expressed on the source art grid and is independent of selected time.
 */
public fun DrawScope.drawScenePlaneContactShadows(
    image: ImageBitmap,
    receiverMask: ImageBitmap,
    receiverBounds: IntRect,
    transform: ScenePlaneTransform,
    shadows: List<ScenePlaneContactShadow>,
    featherRadiusPx: Float = 4f,
) {
    require(receiverMask.width == image.width && receiverMask.height == image.height)
    require(featherRadiusPx.isFinite() && featherRadiusPx > 0f)
    require(receiverBounds.left >= 0 && receiverBounds.top >= 0)
    require(receiverBounds.right <= image.width && receiverBounds.bottom <= image.height)
    require(receiverBounds.width > 0 && receiverBounds.height > 0)
    if (shadows.isEmpty()) return

    val scaleX = transform.destinationSize.width.toFloat() / image.width
    val scaleY = transform.destinationSize.height.toFloat() / image.height
    val clip = receiverClipRect(size.width, size.height, receiverBounds, transform, scaleX, scaleY)
        ?: return
    val canvas = drawContext.canvas
    canvas.saveLayer(clip, Paint())
    try {
        shadows.forEach { shadow ->
            val center = Offset(
                transform.destinationOffset.x + shadow.centerX * scaleX,
                transform.destinationOffset.y + shadow.centerY * scaleY,
            )
            val radiusX = shadow.radiusX * scaleX
            val radiusY = shadow.radiusY * scaleY
            val feather = (featherRadiusPx * (scaleX + scaleY) * 0.5f).coerceAtMost(radiusY)
            val coreFraction = ((radiusY - feather) / radiusY).coerceIn(0f, 1f)
            withTransform({ scale(radiusX / radiusY, 1f, center) }) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colorStops = arrayOf(
                            0f to Color.Black.copy(alpha = shadow.opacity),
                            coreFraction to Color.Black.copy(alpha = shadow.opacity),
                            1f to Color.Transparent,
                        ),
                        center = center,
                        radius = radiusY,
                    ),
                    radius = radiusY,
                    center = center,
                )
            }
        }
        drawImage(
            image = receiverMask,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(receiverMask.width, receiverMask.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            filterQuality = androidx.compose.ui.graphics.FilterQuality.Medium,
            blendMode = BlendMode.DstIn,
        )
        drawImage(
            image = image,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(image.width, image.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            filterQuality = androidx.compose.ui.graphics.FilterQuality.Medium,
            blendMode = BlendMode.DstIn,
        )
    } finally {
        canvas.restore()
    }
}

internal fun receiverClipRect(
    viewportWidth: Float,
    viewportHeight: Float,
    receiverBounds: IntRect,
    transform: ScenePlaneTransform,
    scaleX: Float,
    scaleY: Float,
): Rect? {
    val left = maxOf(0f, transform.destinationOffset.x + receiverBounds.left * scaleX)
    val top = maxOf(0f, transform.destinationOffset.y + receiverBounds.top * scaleY)
    val right = minOf(viewportWidth, transform.destinationOffset.x + receiverBounds.right * scaleX)
    val bottom = minOf(viewportHeight, transform.destinationOffset.y + receiverBounds.bottom * scaleY)
    return if (right > left && bottom > top) Rect(left, top, right, bottom) else null
}
