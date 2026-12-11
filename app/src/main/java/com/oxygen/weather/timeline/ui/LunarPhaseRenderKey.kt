package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseLighting

/** Cache identity is only the actual lighting vector; position and timeline zoom cannot affect it. */
internal data class LunarPhaseRenderKey(
    val sunX: Long,
    val sunY: Long,
    val sunZ: Long,
) {
    companion object {
        fun from(state: LunarAstronomicalState): LunarPhaseRenderKey {
            val direction = LunarPhaseLighting.direction(state)
            return LunarPhaseRenderKey(
                sunX = direction.sunX.toBits(),
                sunY = direction.sunY.toBits(),
                sunZ = direction.sunZ.toBits(),
            )
        }
    }
}
