package com.oxygen.weather.timeline.ui.lighting

import androidx.compose.ui.graphics.drawscope.DrawScope
import com.oxygen.weather.timeline.presentation.lighting.SceneLightingState

/**
 * Rendering seam for the Compose Canvas baseline and any later optional backend.
 *
 * The theme owns when and where this backend is called, including its receiver clip and scene
 * transform. A backend consumes only the resolved state; it does not select themes, read forecast
 * inputs, or calculate astronomy. Per-source occlusion stays keyed by source identity.
 */
fun interface SceneLightingBackend {
    fun draw(drawScope: DrawScope, state: SceneLightingState)
}
