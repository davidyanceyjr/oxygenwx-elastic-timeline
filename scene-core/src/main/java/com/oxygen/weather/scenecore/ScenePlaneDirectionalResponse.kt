package com.oxygen.weather.scenecore

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.graphics.Brush
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.roundToInt

/** Applies one registered neutral receiver mask as a directional tint on an isolated scene plane. */
public fun DrawScope.drawScenePlaneDirectionalResponse(
    image: ImageBitmap,
    receiverMask: ImageBitmap,
    receiverBounds: IntRect,
    transform: ScenePlaneTransform,
    tint: Color,
    intensity: Float,
    cloudAttenuation: Float?,
    shadowFootprints: List<ScenePlaneDirectionalShadowFootprint> = emptyList(),
    shadowProjection: ScenePlaneDirectionalShadowProjection? = null,
    shadowContrastOpacityCap: Float? = null,
    shadowContrastSourceStrength: Float? = null,
    shadowFeatherRadiusPx: Float = 12f,
) {
    require(intensity.isFinite() && intensity in 0f..1f)
    require(cloudAttenuation == null || cloudAttenuation.isFinite() && cloudAttenuation in 0f..1f)
    require(receiverMask.width == image.width && receiverMask.height == image.height)
    require(receiverBounds.left >= 0 && receiverBounds.top >= 0)
    require(receiverBounds.right <= image.width && receiverBounds.bottom <= image.height)
    require(receiverBounds.width > 0 && receiverBounds.height > 0)
    require(shadowFootprints.isEmpty() || shadowProjection != null)
    require(shadowFeatherRadiusPx.isFinite() && shadowFeatherRadiusPx > 0f)
    require((shadowContrastOpacityCap == null) == (shadowContrastSourceStrength == null))
    require(shadowContrastOpacityCap == null || shadowContrastOpacityCap.isFinite() && shadowContrastOpacityCap in 0f..1f)
    require(shadowContrastSourceStrength == null || shadowContrastSourceStrength.isFinite() && shadowContrastSourceStrength in 0f..1f)
    shadowFootprints.forEach { footprint ->
        require(footprint.image.width == image.width && footprint.image.height == image.height)
    }
    if (intensity <= 0f) return

    val scaleX = transform.destinationSize.width.toFloat() / image.width
    val scaleY = transform.destinationSize.height.toFloat() / image.height
    val clip = receiverClipRect(size.width, size.height, receiverBounds, transform, scaleX, scaleY)
        ?: return

    // Missing cloud evidence omits only the extra multiplier; it remains unavailable upstream.
    val cloudMultiplier = cloudAttenuation?.let { .35f + .65f * it } ?: 1f
    val responseTint = tint.copy(alpha = tint.alpha * intensity * cloudMultiplier)
    val canvas = drawContext.canvas
    canvas.saveLayer(clip, Paint().apply { blendMode = BlendMode.SrcAtop })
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
        val projection = shadowProjection
        if (projection != null && projection.length > 0f) {
            shadowFootprints.forEach { footprint ->
                drawDirectionalFootprint(
                    footprint = footprint,
                    projection = projection,
                    transform = transform,
                    scaleX = scaleX,
                    scaleY = scaleY,
                    featherRadiusPx = shadowFeatherRadiusPx,
                    removeResponse = true,
                )
            }
            val contrastOpacity = shadowContrastOpacityCap?.let { cap ->
                val strength = requireNotNull(shadowContrastSourceStrength)
                (cap * strength * cloudMultiplier).coerceIn(0f, cap)
            }
            if (contrastOpacity != null && contrastOpacity > 0f && shadowFootprints.isNotEmpty()) {
                // Build the feathered silhouette union first, then apply the source-conditioned
                // opacity once. This preserves full strength in separated interiors and guarantees
                // that even overlapping footprints cannot exceed the solar/lunar opacity cap.
                canvas.saveLayer(clip, Paint().apply { alpha = contrastOpacity })
                try {
                    shadowFootprints.forEach { footprint ->
                        drawDirectionalFootprint(
                            footprint = footprint,
                            projection = projection,
                            transform = transform,
                            scaleX = scaleX,
                            scaleY = scaleY,
                            featherRadiusPx = shadowFeatherRadiusPx,
                            removeResponse = false,
                        )
                    }
                } finally {
                    canvas.restore()
                }
            }
        }
        // Clip both the directional response and contrast silhouette to the walkway and source alpha.
        drawImage(
            image = receiverMask,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(receiverMask.width, receiverMask.height),
            dstOffset = transform.destinationOffset,
            dstSize = transform.destinationSize,
            blendMode = BlendMode.DstIn,
            filterQuality = FilterQuality.Medium,
        )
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

/** Draws a caster contour as a feathered receiver-plane footprint whose near edge remains anchored. */
private fun DrawScope.drawDirectionalFootprint(
    footprint: ScenePlaneDirectionalShadowFootprint,
    projection: ScenePlaneDirectionalShadowProjection,
    transform: ScenePlaneTransform,
    scaleX: Float,
    scaleY: Float,
    featherRadiusPx: Float,
    removeResponse: Boolean,
) {
    val screenOffsetX = projection.offsetX * scaleX
    val screenOffsetY = projection.offsetY * scaleY
    val length = hypot(screenOffsetX.toDouble(), screenOffsetY.toDouble()).toFloat()
    if (length <= 0f) return

    val anchorX = transform.destinationOffset.x + footprint.anchorX * scaleX
    val anchorY = transform.destinationOffset.y + footprint.anchorY * scaleY
    val width = footprint.width * ((scaleX + scaleY) * .5f)
    val rotationDegrees = (atan2(screenOffsetX, -screenOffsetY) * 180f / PI.toFloat())
    val sourceBounds = footprint.casterBounds
    val sourceOffset = IntOffset(sourceBounds.left, sourceBounds.top)
    val sourceSize = IntSize(sourceBounds.width, sourceBounds.height)
    val feather = featherRadiusPx * ((scaleX + scaleY) * .5f)
    val passes = listOf(
        (feather to .14f),
        (feather * .5f to .30f),
        (0f to 1f),
    )
    withTransform({ rotate(rotationDegrees, Offset(anchorX, anchorY)) }) {
        passes.forEach { (spread, alpha) ->
            drawImage(
                image = footprint.image,
                srcOffset = sourceOffset,
                srcSize = sourceSize,
                dstOffset = IntOffset(
                    (anchorX - width * .5f - spread).roundToInt(),
                    (anchorY - length - spread).roundToInt(),
                ),
                dstSize = IntSize(
                    (width + spread * 2f).roundToInt().coerceAtLeast(1),
                    (length + spread * 2f).roundToInt().coerceAtLeast(1),
                ),
                alpha = alpha,
                colorFilter = if (removeResponse) null else ColorFilter.tint(Color.Black),
                filterQuality = FilterQuality.Medium,
                blendMode = if (removeResponse) BlendMode.DstOut else BlendMode.SrcOver,
            )
        }
    }
}

/**
 * Draws one local emitter and a projected, surface-directed light field over a registered plane.
 * The pool uses an inverse-square and incidence falloff on an authored elliptical receiver plane;
 * the receiver mask and source alpha retain the artwork's surface shape and texture.
 */
public fun DrawScope.drawScenePlaneLocalEmitter(
    image: ImageBitmap,
    receiverMask: ImageBitmap,
    glassMask: ImageBitmap,
    receiverBounds: IntRect,
    glassBounds: IntRect,
    transform: ScenePlaneTransform,
    anchorX: Float,
    anchorY: Float,
    tint: Color,
    bulbIntensity: Float,
    glowIntensity: Float,
    poolIntensity: Float,
    filamentLength: Float,
    filamentWidth: Float,
    filamentAngleDegrees: Float,
    bulbGlowRadiusX: Float,
    bulbGlowRadiusY: Float,
    airGlowRadiusX: Float,
    airGlowRadiusY: Float,
    poolCenterX: Float,
    poolCenterY: Float,
    poolRadiusX: Float,
    poolRadiusY: Float,
    poolRotationDegrees: Float,
    poolFalloffHeightFraction: Float,
    poolPeakAlpha: Float,
    drawAirGlow: Boolean = true,
    drawBulb: Boolean = true,
    drawReceiverPool: Boolean = true,
) {
    require(anchorX.isFinite() && anchorX in 0f..image.width.toFloat())
    require(anchorY.isFinite() && anchorY in 0f..image.height.toFloat())
    require(listOf(bulbIntensity, glowIntensity, poolIntensity).all { it.isFinite() && it in 0f..1f })
    require(filamentLength.isFinite() && filamentLength > 0f)
    require(filamentWidth.isFinite() && filamentWidth > 0f)
    require(listOf(bulbGlowRadiusX, bulbGlowRadiusY, airGlowRadiusX, airGlowRadiusY).all { it.isFinite() && it > 0f })
    require(poolCenterX.isFinite() && poolCenterX in 0f..image.width.toFloat())
    require(poolCenterY.isFinite() && poolCenterY in 0f..image.height.toFloat())
    require(poolRadiusX.isFinite() && poolRadiusX > 0f)
    require(poolRadiusY.isFinite() && poolRadiusY > 0f)
    require(poolRotationDegrees.isFinite() && filamentAngleDegrees.isFinite())
    require(poolFalloffHeightFraction.isFinite() && poolFalloffHeightFraction > 0f)
    require(poolPeakAlpha.isFinite() && poolPeakAlpha in 0f..1f)
    require(receiverMask.width == image.width && receiverMask.height == image.height)
    require(glassMask.width == image.width && glassMask.height == image.height)
    require(receiverBounds.left >= 0 && receiverBounds.top >= 0)
    require(receiverBounds.right <= image.width && receiverBounds.bottom <= image.height)
    require(receiverBounds.width > 0 && receiverBounds.height > 0)
    require(glassBounds.left >= 0 && glassBounds.top >= 0)
    require(glassBounds.right <= image.width && glassBounds.bottom <= image.height)
    require(glassBounds.width > 0 && glassBounds.height > 0)

    val scaleX = transform.destinationSize.width.toFloat() / image.width
    val scaleY = transform.destinationSize.height.toFloat() / image.height
    val anchor = androidx.compose.ui.geometry.Offset(
        transform.destinationOffset.x + anchorX * scaleX,
        transform.destinationOffset.y + anchorY * scaleY,
    )
    if (drawAirGlow && glowIntensity > 0f) {
        val radiusX = airGlowRadiusX * scaleX
        val radiusY = airGlowRadiusY * scaleY
        val radius = radiusY
        val glowBounds = Rect(anchor.x - radiusX, anchor.y - radiusY, anchor.x + radiusX, anchor.y + radiusY)
        val canvas = drawContext.canvas
        canvas.saveLayer(glowBounds, Paint().apply { blendMode = BlendMode.Screen })
        try {
            withTransform({ scale(radiusX / radiusY, 1f, anchor) }) {
                drawCircle(
                    brush = Brush.radialGradient(
                        0f to tint.copy(alpha = tint.alpha * glowIntensity * .045f),
                        .35f to tint.copy(alpha = tint.alpha * glowIntensity * .022f),
                        .72f to tint.copy(alpha = tint.alpha * glowIntensity * .006f),
                        1f to Color.Transparent,
                        center = anchor,
                        radius = radius,
                    ),
                    radius = radius,
                    center = anchor,
                )
            }
        } finally {
            canvas.restore()
        }
    }
    if (drawReceiverPool && poolIntensity > 0f) {
        val left = maxOf(0f, transform.destinationOffset.x + receiverBounds.left * scaleX)
        val top = maxOf(0f, transform.destinationOffset.y + receiverBounds.top * scaleY)
        val right = minOf(size.width, transform.destinationOffset.x + receiverBounds.right * scaleX)
        val bottom = minOf(size.height, transform.destinationOffset.y + receiverBounds.bottom * scaleY)
        if (right > left && bottom > top) {
            val poolCenter = Offset(
                transform.destinationOffset.x + poolCenterX * scaleX,
                transform.destinationOffset.y + poolCenterY * scaleY,
            )
            val radiusX = poolRadiusX * scaleX
            val radiusY = poolRadiusY * scaleY
            val canvas = drawContext.canvas
            canvas.saveLayer(Rect(left, top, right, bottom), Paint().apply { blendMode = BlendMode.Screen })
            try {
                withTransform({
                    rotate(poolRotationDegrees, poolCenter)
                    scale(radiusX / radiusY, 1f, poolCenter)
                }) {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colorStops = pointLightFalloffStops(
                                tint = tint,
                                intensity = poolIntensity,
                                peakAlpha = poolPeakAlpha,
                                heightFraction = poolFalloffHeightFraction,
                            ),
                            center = poolCenter,
                            radius = radiusY,
                        ),
                        radius = radiusY,
                        center = poolCenter,
                    )
                }
                drawImage(
                    image = receiverMask,
                    srcOffset = IntOffset.Zero,
                    srcSize = IntSize(receiverMask.width, receiverMask.height),
                    dstOffset = transform.destinationOffset,
                    dstSize = transform.destinationSize,
                    filterQuality = FilterQuality.Medium,
                    blendMode = BlendMode.DstIn,
                )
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
    }
    if (drawBulb && bulbIntensity > 0f) {
        val radiusX = bulbGlowRadiusX * scaleX
        val radiusY = bulbGlowRadiusY * scaleY
        val radius = radiusY
        val left = maxOf(0f, transform.destinationOffset.x + glassBounds.left * scaleX)
        val top = maxOf(0f, transform.destinationOffset.y + glassBounds.top * scaleY)
        val right = minOf(size.width, transform.destinationOffset.x + glassBounds.right * scaleX)
        val bottom = minOf(size.height, transform.destinationOffset.y + glassBounds.bottom * scaleY)
        if (right > left && bottom > top) {
            val canvas = drawContext.canvas
            canvas.saveLayer(Rect(left, top, right, bottom), Paint().apply { blendMode = BlendMode.Screen })
            try {
                withTransform({ scale(radiusX / radiusY, 1f, anchor) }) {
                    drawCircle(
                        brush = Brush.radialGradient(
                            0f to Color(0xFFFFE9B9).copy(alpha = tint.alpha * bulbIntensity * .72f),
                            .24f to tint.copy(alpha = tint.alpha * bulbIntensity * .54f),
                            .62f to tint.copy(alpha = tint.alpha * bulbIntensity * .2f),
                            1f to Color.Transparent,
                            center = anchor,
                            radius = radius,
                        ),
                        radius = radius,
                        center = anchor,
                    )
                }
                drawImage(
                    image = glassMask,
                    srcOffset = IntOffset.Zero,
                    srcSize = IntSize(glassMask.width, glassMask.height),
                    dstOffset = transform.destinationOffset,
                    dstSize = transform.destinationSize,
                    filterQuality = FilterQuality.Medium,
                    blendMode = BlendMode.DstIn,
                )
                drawImage(
                    image = image,
                    srcOffset = IntOffset.Zero,
                    srcSize = IntSize(image.width, image.height),
                    dstOffset = transform.destinationOffset,
                    dstSize = transform.destinationSize,
                    filterQuality = FilterQuality.Medium,
                    blendMode = BlendMode.DstIn,
                )
                val filamentLengthPx = filamentLength * (scaleX + scaleY) * .5f
                val filamentWidthPx = (filamentWidth * (scaleX + scaleY) * .5f).coerceAtLeast(.7f)
                withTransform({ rotate(filamentAngleDegrees, anchor) }) {
                    drawLine(
                        color = Color(0xFFFFF1C8).copy(alpha = bulbIntensity * .98f),
                        start = Offset(anchor.x, anchor.y - filamentLengthPx * .5f),
                        end = Offset(anchor.x, anchor.y + filamentLengthPx * .5f),
                        strokeWidth = filamentWidthPx,
                        cap = StrokeCap.Round,
                        blendMode = BlendMode.Screen,
                    )
                }
            } finally {
                canvas.restore()
            }
        }
    }
}

/** Samples inverse-square distance and cosine-of-incidence falloff for a virtual flat receiver. */
private fun pointLightFalloffStops(
    tint: Color,
    intensity: Float,
    peakAlpha: Float,
    heightFraction: Float,
): Array<Pair<Float, Color>> {
    val distances = floatArrayOf(0f, .1f, .2f, .3f, .42f, .55f, .68f, .8f, .9f)
    val heightSquared = heightFraction * heightFraction
    val colors = distances.map { distance ->
        val attenuation = (heightSquared / (heightSquared + distance * distance)).pow(1.5f)
        val alpha = (tint.alpha * intensity * peakAlpha * attenuation).coerceIn(0f, 1f)
        distance to tint.copy(alpha = alpha)
    }
    return (colors + (1f to Color.Transparent)).toTypedArray()
}
