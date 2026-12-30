package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlaneContactShadow
import com.oxygen.weather.scenecore.ScenePlaneDirectionalShadowFootprint
import com.oxygen.weather.scenecore.ScenePlaneDirectionalShadowProjection
import com.oxygen.weather.scenecore.ScenePlaneStack
import com.oxygen.weather.scenecore.ScenePlaneTransform
import com.oxygen.weather.scenecore.drawScenePlane
import com.oxygen.weather.scenecore.drawScenePlaneContactShadows
import com.oxygen.weather.scenecore.drawScenePlaneDirectionalResponse
import com.oxygen.weather.scenecore.drawScenePlaneWithGrade

/** Positive, equal-grid plane images admitted before a world builds any draw entries. */
internal class RegisteredWorldPlanes private constructor(
    internal val stack: ScenePlaneStack,
) {
    fun image(plane: ScenePlane): ImageBitmap = when (plane) {
        ScenePlane.BACKGROUND -> stack.background
        ScenePlane.MIDDLEGROUND -> stack.middleground
        ScenePlane.FOREGROUND -> stack.foreground
    }

    companion object {
        fun register(
            background: ImageBitmap,
            middleground: ImageBitmap,
            foreground: ImageBitmap,
        ): RegisteredWorldPlanes? {
            if (background.width <= 0 || background.height <= 0) return null
            if (middleground.width <= 0 || middleground.height <= 0) return null
            if (foreground.width <= 0 || foreground.height <= 0) return null
            if (middleground.width != background.width || middleground.height != background.height) return null
            if (foreground.width != background.width || foreground.height != background.height) return null
            return RegisteredWorldPlanes(ScenePlaneStack(background, middleground, foreground))
        }
    }
}

/** A receiver tied to one registered plane image, mask grid, and in-image bounds. */
internal class RegisteredSceneReceiver private constructor(
    val plane: ScenePlane,
    val image: ImageBitmap,
    val mask: ImageBitmap,
    val bounds: IntRect,
) {
    companion object {
        fun register(
            planes: RegisteredWorldPlanes,
            plane: ScenePlane,
            mask: ImageBitmap,
            bounds: IntRect,
        ): RegisteredSceneReceiver? {
            val image = planes.image(plane)
            if (image.width <= 0 || image.height <= 0) return null
            if (mask.width <= 0 || mask.height <= 0) return null
            if (mask.width != image.width || mask.height != image.height) return null
            if (bounds.left < 0 || bounds.top < 0) return null
            if (bounds.right > image.width || bounds.bottom > image.height) return null
            if (bounds.width <= 0 || bounds.height <= 0) return null
            return RegisteredSceneReceiver(plane, image, mask, bounds)
        }
    }
}

/** Draws one declared plane through its registered stack and shared viewport transform. */
internal fun DrawScope.drawRegisteredPlanePass(
    planes: RegisteredWorldPlanes,
    plane: ScenePlane,
    transform: ScenePlaneTransform,
    grade: Brush? = null,
) {
    if (grade == null) {
        drawScenePlane(planes.stack, plane, transform)
    } else {
        drawScenePlaneWithGrade(planes.image(plane), transform, grade)
    }
}

/** Draws an admitted transparent effect sprite at a capped viewport width. */
internal fun DrawScope.drawRegisteredWindDebrisSprite(
    image: ImageBitmap,
    center: Offset,
    maxWidthPx: Float,
    alpha: Float,
) {
    if (image.width <= 0 || image.height <= 0 || maxWidthPx <= 0f || alpha <= 0f) return
    val drawWidth = maxWidthPx
    val drawHeight = image.height * (drawWidth / image.width)
    clipRect {
        drawImage(
            image = image,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(image.width, image.height),
            dstOffset = IntOffset((center.x - drawWidth / 2f).toInt(), (center.y - drawHeight / 2f).toInt()),
            dstSize = IntSize(drawWidth.toInt().coerceAtLeast(1), drawHeight.toInt().coerceAtLeast(1)),
            alpha = alpha.coerceIn(0f, 1f),
            filterQuality = FilterQuality.Medium,
        )
    }
}

/** Draws an already eligible directional response over one admitted receiver. */
internal fun DrawScope.drawRegisteredDirectionalReceiverPass(
    receiver: RegisteredSceneReceiver,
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
    drawScenePlaneDirectionalResponse(
        image = receiver.image,
        receiverMask = receiver.mask,
        receiverBounds = receiver.bounds,
        transform = transform,
        tint = tint,
        intensity = intensity,
        cloudAttenuation = cloudAttenuation,
        shadowFootprints = shadowFootprints,
        shadowProjection = shadowProjection,
        shadowContrastOpacityCap = shadowContrastOpacityCap,
        shadowContrastSourceStrength = shadowContrastSourceStrength,
        shadowFeatherRadiusPx = shadowFeatherRadiusPx,
    )
}

/** Draws fixed contact art over the same admitted receiver used by directional operations. */
internal fun DrawScope.drawRegisteredContactPass(
    receiver: RegisteredSceneReceiver,
    transform: ScenePlaneTransform,
    shadows: List<ScenePlaneContactShadow>,
    featherRadiusPx: Float = 4f,
) {
    drawScenePlaneContactShadows(
        image = receiver.image,
        receiverMask = receiver.mask,
        receiverBounds = receiver.bounds,
        transform = transform,
        shadows = shadows,
        featherRadiusPx = featherRadiusPx,
    )
}
