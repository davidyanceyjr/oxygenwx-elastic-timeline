package com.oxygen.weather.timeline.presentation.scene

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntRect

/** Fixture shapes are reusable declarations; anchors and contribution strengths belong to instances. */
internal enum class UrbanParkEmitterType(
    val bulbOffset: Pair<Float, Float>,
    val filamentLength: Float,
    val filamentWidth: Float,
    val filamentAngleDegrees: Float,
    val bulbGlowRadiusX: Float,
    val bulbGlowRadiusY: Float,
    val airGlowRadiusX: Float,
    val airGlowRadiusY: Float,
    val glassBounds: IntRect,
    val receiverBounds: IntRect,
    val glassMaskRes: Int,
    val poolCenterX: Float,
    val poolCenterY: Float,
    val poolRadiusX: Float,
    val poolRadiusY: Float,
    val poolRotationDegrees: Float,
    val poolFalloffHeightFraction: Float,
    val poolPeakAlpha: Float,
    val tint: Color,
) {
    STREETLAMP(
        bulbOffset = 0f to 0f,
        filamentLength = 8f,
        filamentWidth = 1.1f,
        filamentAngleDegrees = 0f,
        bulbGlowRadiusX = 37f,
        bulbGlowRadiusY = 34f,
        airGlowRadiusX = 18f,
        airGlowRadiusY = 25f,
        glassBounds = IntRect(700, 405, 800, 480),
        receiverBounds = IntRect(380, 1190, 680, 1480),
        glassMaskRes = com.oxygen.weather.timeline.R.drawable.urban_park_streetlamp_glass_mask,
        // Project the hood's downward beam onto the path plane in the foreground artwork.
        poolCenterX = 535f,
        poolCenterY = 1325f,
        poolRadiusX = 116f,
        poolRadiusY = 184f,
        poolRotationDegrees = 16f,
        poolFalloffHeightFraction = .5f,
        poolPeakAlpha = .84f,
        tint = Color(0xFFFFBC62),
    ),
    WALL_SCONCE(
        bulbOffset = 0f to 0f,
        filamentLength = 4.5f,
        filamentWidth = .8f,
        filamentAngleDegrees = 0f,
        bulbGlowRadiusX = 11f,
        bulbGlowRadiusY = 7f,
        airGlowRadiusX = 10f,
        airGlowRadiusY = 11f,
        glassBounds = IntRect(192, 862, 229, 878),
        receiverBounds = IntRect(120, 890, 345, 975),
        glassMaskRes = com.oxygen.weather.timeline.R.drawable.urban_park_wall_sconce_glass_mask,
        // The shade throws a short, downward wash across the brick directly below it.
        poolCenterX = 230f,
        poolCenterY = 922f,
        poolRadiusX = 104f,
        poolRadiusY = 64f,
        poolRotationDegrees = 4f,
        poolFalloffHeightFraction = .48f,
        poolPeakAlpha = .7f,
        tint = Color(0xFFFFBC62),
    ),
}

internal data class UrbanParkEmitterInstance(
    val id: String,
    val type: UrbanParkEmitterType,
    val anchorX: Float,
    val anchorY: Float,
    val receiverMaskRes: Int,
    val bulbStrength: Float = .86f,
    val glowStrength: Float = .9f,
    val poolStrength: Float = .7f,
) {
    init {
        require(id.isNotBlank())
        require(anchorX.isFinite() && anchorY.isFinite())
        require(listOf(bulbStrength, glowStrength, poolStrength).all { it.isFinite() && it in 0f..1f })
    }
}

internal object UrbanParkArtificialEmitters {
    val instances = listOf(
        UrbanParkEmitterInstance(
            id = "streetlamp-east",
            type = UrbanParkEmitterType.STREETLAMP,
            // Centered on the visible glass filament in the active 887 x 1774 source matte.
            anchorX = 760f,
            anchorY = 435f,
            receiverMaskRes = com.oxygen.weather.timeline.R.drawable.urban_park_streetlamp_pool_mask,
            poolStrength = .78f,
        ),
        UrbanParkEmitterInstance(
            id = "wall-sconce-west",
            type = UrbanParkEmitterType.WALL_SCONCE,
            // Centered on the small bulb beneath the sconce shade in source-matte coordinates.
            anchorX = 211f,
            anchorY = 870f,
            receiverMaskRes = com.oxygen.weather.timeline.R.drawable.urban_park_wall_sconce_pool_mask,
            poolStrength = .7f,
        ),
    )
}

internal data class UrbanParkResolvedEmitter(
    val instance: UrbanParkEmitterInstance,
    val bulb: Float,
    val glow: Float,
    val pool: Float,
)

/** Proposed OX-LS.5 selected-time policy: both blue hours and night are eligible; missing is off. */
internal fun resolveUrbanParkEmitters(
    mode: SelectedTimeLightingMode?,
    debugDisabledEmitterIds: Set<String> = emptySet(),
    anchorOverrides: Map<String, Pair<Float, Float>> = emptyMap(),
): List<UrbanParkResolvedEmitter> {
    val eligible = when (mode) {
        SelectedTimeLightingMode.NIGHT,
        SelectedTimeLightingMode.DAWN_BLUE_HOUR,
        SelectedTimeLightingMode.DUSK_BLUE_HOUR -> true
        SelectedTimeLightingMode.DAYLIGHT,
        SelectedTimeLightingMode.SUNRISE_MORNING,
        SelectedTimeLightingMode.SUNSET_EVENING,
        null -> false
    }
    return UrbanParkArtificialEmitters.instances.map { instance ->
        val resolvedInstance = anchorOverrides[instance.id]?.let { (x, y) ->
            instance.copy(anchorX = x, anchorY = y)
        } ?: instance
        UrbanParkResolvedEmitter(
            resolvedInstance,
            if (eligible && instance.id !in debugDisabledEmitterIds) instance.bulbStrength else 0f,
            if (eligible && instance.id !in debugDisabledEmitterIds) instance.glowStrength else 0f,
            if (eligible && instance.id !in debugDisabledEmitterIds) instance.poolStrength else 0f,
        )
    }
}
