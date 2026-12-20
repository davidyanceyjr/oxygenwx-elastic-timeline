package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.Color
import com.oxygen.weather.scenecore.ScenePlaneDirectionalShadowProjection
import com.oxygen.weather.scenecore.projectScenePlaneDirectionalShadow
import kotlin.math.cos
import kotlin.math.sin

/** Resolves the bounded Park lunar contribution from the selected-time lighting state. */
internal fun resolveUrbanParkLunarResponse(
    lighting: EnvironmentalLightingState,
    lightPhase: LightPhase,
    receiver: UrbanParkSolarReceiver,
): UrbanParkSolarResponse? {
    if (lighting.selectedTimeMode != SelectedTimeLightingMode.NIGHT) return null
    if (lightPhase != LightPhase.NIGHT) return null

    val source = lighting.moon.direction ?: return null
    if (source.geometricElevationDegrees <= 0.0) return null
    val illumination = lighting.lunarIlluminatedFraction?.value ?: return null
    if (!illumination.isFinite() || illumination <= LOW_MOON_ILLUMINATION_CUTOFF) return null

    // Match LunarPathProjection: east maps scene-left and west maps scene-right.
    val elevation = Math.toRadians(source.geometricElevationDegrees)
    val azimuth = Math.toRadians(source.azimuthDegrees)
    val sceneHorizontal = -sin(azimuth) * cos(elevation)
    val vertical = sin(elevation)
    val directionalResponse = when (receiver) {
        UrbanParkSolarReceiver.WALKWAY_TOP_FACING -> vertical
        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING -> -sceneHorizontal
    }.coerceIn(0.0, 1.0)
    if (directionalResponse <= 0.0) return null

    return UrbanParkSolarResponse(
        tint = MOONLIGHT_TINT,
        intensity = (illumination * directionalResponse * MAX_LUNAR_INTENSITY)
            .coerceIn(0.0, MAX_LUNAR_INTENSITY)
            .toFloat(),
        shadowContrastStrength = (illumination * directionalResponse.coerceAtLeast(.35))
            .coerceIn(0.0, 1.0)
            .toFloat(),
    )
}

/** Uses the accepted east-left/west-right convention for eligible walkway Moon shadows. */
internal fun resolveUrbanParkLunarShadowProjection(
    lighting: EnvironmentalLightingState,
    lightPhase: LightPhase,
): ScenePlaneDirectionalShadowProjection? {
    if (resolveUrbanParkLunarResponse(
            lighting,
            lightPhase,
            UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
        ) == null
    ) return null
    val source = lighting.moon.direction ?: return null
    val elevation = Math.toRadians(source.geometricElevationDegrees)
    val azimuth = Math.toRadians(source.azimuthDegrees)
    val horizontal = -sin(azimuth) * cos(elevation)
    return projectScenePlaneDirectionalShadow(horizontal.toFloat(), source.geometricElevationDegrees.toFloat())
}

private const val LOW_MOON_ILLUMINATION_CUTOFF = 0.005
private const val MAX_LUNAR_INTENSITY = 0.08
private val MOONLIGHT_TINT = Color(0xFF9DB7E2)
