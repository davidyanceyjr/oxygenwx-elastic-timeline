package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlaneStack

/** The Background plane is graded normally and has no receiver mask or receiver operation. */
internal data class UrbanParkBackgroundDeclaration(
    val image: ImageBitmap,
) {
    val plane: ScenePlane = ScenePlane.BACKGROUND
    val role: UrbanParkSurfaceRole = UrbanParkSurfaceRole.NON_RECEIVER
}

internal enum class UrbanParkSurfaceRole {
    NON_RECEIVER,
    WALKWAY_RECEIVER,
}

/**
 * One full-plane registered Park receiver. Registration comes from matching source dimensions,
 * the measured receiver bounds, and the shared ScenePlaneTransform; the walkway has no separate
 * point anchor. Shadow/contact anchors remain owned by their existing caster declarations.
 */
internal class UrbanParkWalkwayReceiverDeclaration private constructor(
    val image: ImageBitmap,
    val mask: ImageBitmap,
    val bounds: IntRect,
) {
    val plane: ScenePlane = ScenePlane.FOREGROUND
    val role: UrbanParkSurfaceRole = UrbanParkSurfaceRole.WALKWAY_RECEIVER
    val sourceSize: IntSize = IntSize(image.width, image.height)

    companion object {
        fun register(
            image: ImageBitmap,
            mask: ImageBitmap,
            bounds: IntRect,
        ): UrbanParkWalkwayReceiverDeclaration? {
            if (image.width <= 0 || image.height <= 0) return null
            if (mask.width <= 0 || mask.height <= 0) return null
            if (mask.width != image.width || mask.height != image.height) return null
            if (bounds != UrbanParkSolarMaskBounds.walkway) return null
            if (bounds.left < 0 || bounds.top < 0) return null
            if (bounds.right > image.width || bounds.bottom > image.height) return null
            if (bounds.width <= 0 || bounds.height <= 0) return null

            return UrbanParkWalkwayReceiverDeclaration(image, mask, bounds)
        }
    }
}

/** Validated Park resources needed before any candidate draw entry can be submitted. */
internal class UrbanParkSceneResources private constructor(
    val planes: ScenePlaneStack,
    val background: UrbanParkBackgroundDeclaration,
    val walkwayReceiver: UrbanParkWalkwayReceiverDeclaration,
) {
    companion object {
        fun register(
            background: ImageBitmap,
            middleground: ImageBitmap,
            foreground: ImageBitmap,
            walkwayMask: ImageBitmap,
            walkwayBounds: IntRect,
        ): UrbanParkSceneResources? {
            if (background.width <= 0 || background.height <= 0) return null
            if (middleground.width <= 0 || middleground.height <= 0) return null
            if (foreground.width <= 0 || foreground.height <= 0) return null
            if (middleground.width != background.width || middleground.height != background.height) return null
            if (foreground.width != background.width || foreground.height != background.height) return null

            val receiver = UrbanParkWalkwayReceiverDeclaration.register(
                image = foreground,
                mask = walkwayMask,
                bounds = walkwayBounds,
            ) ?: return null
            val backgroundDeclaration = UrbanParkBackgroundDeclaration(background)

            return UrbanParkSceneResources(
                planes = ScenePlaneStack(backgroundDeclaration.image, middleground, foreground),
                background = backgroundDeclaration,
                walkwayReceiver = receiver,
            )
        }
    }
}
