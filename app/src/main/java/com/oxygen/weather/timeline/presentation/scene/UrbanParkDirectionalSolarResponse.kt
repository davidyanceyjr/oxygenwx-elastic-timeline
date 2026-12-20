package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntRect
import com.oxygen.weather.scenecore.ScenePlaneDirectionalShadowProjection
import com.oxygen.weather.scenecore.projectScenePlaneDirectionalShadow
import kotlin.math.cos
import kotlin.math.sin

/** Park art descriptors use a scene-facing convention, not measured 3D surface normals. */
internal enum class UrbanParkSolarReceiver {
    WALKWAY_TOP_FACING,
    BLUE_WALL_SCENE_LEFT_FACING,
}

internal data class UrbanParkSolarResponse(
    val tint: Color,
    val intensity: Float,
    val shadowContrastStrength: Float = 0f,
)

/** Nonzero alpha bounds in the 887 × 1774 foreground matte's shared source-pixel grid. */
internal object UrbanParkSolarMaskBounds {
    val walkway = IntRect(298, 1208, 698, 1773)
    val blueWall = IntRect(6, 920, 382, 1291)
}

/** Resolves a bounded directional response from the accepted OX-LS.1 state and Park solar anchors. */
internal fun resolveUrbanParkSolarResponse(
    lighting: EnvironmentalLightingState,
    anchors: SolarPathAnchors?,
    receiver: UrbanParkSolarReceiver,
): UrbanParkSolarResponse? {
    val mode = lighting.selectedTimeMode ?: return null
    if (mode == SelectedTimeLightingMode.NIGHT) return null
    val source = lighting.sun.direction ?: return null
    if (source.geometricElevationDegrees <= 0.0) return null
    val solarAnchors = anchors ?: return null

    val sweep = clockwiseDistance(
        solarAnchors.sunrise.azimuthDegrees,
        solarAnchors.sunset.azimuthDegrees,
    )
    if (sweep <= 1e-9) return null
    // The approved Park camera convention maps the sunrise azimuth to scene-left and sunset to right.
    val progress = (clockwiseDistance(solarAnchors.sunrise.azimuthDegrees, source.azimuthDegrees) / sweep)
        .coerceIn(0.0, 1.0)
    val elevation = Math.toRadians(source.geometricElevationDegrees)
    val sceneHorizontal = (progress * 2.0 - 1.0) * cos(elevation)
    val vertical = sin(elevation)
    val response = when (receiver) {
        UrbanParkSolarReceiver.WALKWAY_TOP_FACING -> vertical
        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING -> -sceneHorizontal
    }.coerceIn(0.0, 1.0)
    if (response <= 0.0) return null

    val (tint, modeIntensity) = when (mode) {
        SelectedTimeLightingMode.NIGHT -> return null
        SelectedTimeLightingMode.DAWN_BLUE_HOUR -> Color(0xFF9CBDE8) to .12f
        SelectedTimeLightingMode.SUNRISE_MORNING -> Color(0xFFFFC47F) to .20f
        SelectedTimeLightingMode.DAYLIGHT -> Color(0xFFFFE5B2) to .18f
        SelectedTimeLightingMode.SUNSET_EVENING -> Color(0xFFFFA06A) to .20f
        SelectedTimeLightingMode.DUSK_BLUE_HOUR -> Color(0xFF9CBDE8) to .12f
    }
    return UrbanParkSolarResponse(
        tint = tint,
        intensity = modeIntensity * response.toFloat(),
        shadowContrastStrength = response.toFloat().coerceIn(.35f, 1f),
    )
}

/** Uses the accepted sunrise-left/sunset-right convention for walkway shadow projection. */
internal fun resolveUrbanParkSolarShadowProjection(
    lighting: EnvironmentalLightingState,
    anchors: SolarPathAnchors?,
): ScenePlaneDirectionalShadowProjection? {
    if (resolveUrbanParkSolarResponse(
            lighting,
            anchors,
            UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
        ) == null
    ) return null
    val source = lighting.sun.direction ?: return null
    val solarAnchors = anchors ?: return null
    val sweep = clockwiseDistance(
        solarAnchors.sunrise.azimuthDegrees,
        solarAnchors.sunset.azimuthDegrees,
    )
    if (sweep <= 1e-9) return null
    val progress = (clockwiseDistance(solarAnchors.sunrise.azimuthDegrees, source.azimuthDegrees) / sweep)
        .coerceIn(0.0, 1.0)
    val elevation = Math.toRadians(source.geometricElevationDegrees)
    val horizontal = (progress * 2.0 - 1.0) * cos(elevation)
    return projectScenePlaneDirectionalShadow(horizontal.toFloat(), source.geometricElevationDegrees.toFloat())
}

private fun clockwiseDistance(fromDegrees: Double, toDegrees: Double): Double =
    ((toDegrees - fromDegrees) % 360.0 + 360.0) % 360.0
