package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.IntRect
import com.oxygen.weather.scenecore.ScenePlane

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
 * Park-specific admission of the neutral receiver. The exact bounds identity stays here, while
 * dimensions, mask grid, and in-image bounds are checked by [RegisteredSceneReceiver].
 */
/** Validated Park resources needed before any candidate draw entry can be submitted. */
internal class UrbanParkSceneResources private constructor(
    val planes: RegisteredWorldPlanes,
    val background: UrbanParkBackgroundDeclaration,
    val walkwayReceiver: RegisteredSceneReceiver,
) {
    companion object {
        fun register(
            background: ImageBitmap,
            middleground: ImageBitmap,
            foreground: ImageBitmap,
            walkwayMask: ImageBitmap,
            walkwayBounds: IntRect,
        ): UrbanParkSceneResources? {
            if (walkwayBounds != UrbanParkSolarMaskBounds.walkway) return null
            val planes = RegisteredWorldPlanes.register(background, middleground, foreground) ?: return null
            val receiver = RegisteredSceneReceiver.register(
                planes = planes,
                plane = ScenePlane.FOREGROUND,
                mask = walkwayMask,
                bounds = walkwayBounds,
            ) ?: return null
            val backgroundDeclaration = UrbanParkBackgroundDeclaration(background)

            return UrbanParkSceneResources(
                planes = planes,
                background = backgroundDeclaration,
                walkwayReceiver = receiver,
            )
        }
    }
}
