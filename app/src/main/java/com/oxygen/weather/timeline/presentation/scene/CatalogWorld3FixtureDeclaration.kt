package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.IntRect
import com.oxygen.weather.timeline.R
import com.oxygen.weather.scenecore.ScenePlane

/** Trusted same-art declaration used only by the debug world-composition proof fixture. */
internal class CatalogWorld3FixtureDeclaration private constructor(
    val planes: RegisteredWorldPlanes,
    val walkwayReceiver: RegisteredSceneReceiver,
    val skyPalette: SelectedTimeSkyPalette,
) {
    companion object {
        val backgroundResourceId: Int = R.drawable.urban_park_background
        val middlegroundResourceId: Int = R.drawable.urban_park_middleground
        val foregroundResourceId: Int = R.drawable.urban_park_foreground_matte
        val walkwayMaskResourceId: Int = R.drawable.urban_park_walkway_solar_mask

        val walkwayBounds: IntRect = IntRect(298, 1208, 698, 1773)
        val acceptedSkyPalette = SelectedTimeSkyPalette(
            skyTint = 0x663D638E,
            horizonTint = 0x66C28368,
        )

        fun register(
            background: ImageBitmap,
            middleground: ImageBitmap,
            foreground: ImageBitmap,
            walkwayMask: ImageBitmap,
            skyPalette: SelectedTimeSkyPalette = acceptedSkyPalette,
        ): CatalogWorld3FixtureDeclaration? {
            if (skyPalette != acceptedSkyPalette) return null
            val planes = RegisteredWorldPlanes.register(background, middleground, foreground) ?: return null
            val receiver = RegisteredSceneReceiver.register(
                planes = planes,
                plane = ScenePlane.FOREGROUND,
                mask = walkwayMask,
                bounds = walkwayBounds,
            ) ?: return null
            return CatalogWorld3FixtureDeclaration(planes, receiver, skyPalette)
        }
    }
}
