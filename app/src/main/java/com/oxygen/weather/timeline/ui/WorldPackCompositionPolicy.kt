package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.SelectedTimeSkyPalette

internal enum class TrustedWorldCompositionRole {
    BACKGROUND,
    WEATHER_SKY,
    FOG_HAZE,
    STARS,
    SUN,
    MOON,
    MIDDLEGROUND,
    FOREGROUND,
    EMITTER_AIR_GLOW,
    EMITTER_BULBS,
    EMITTER_POOLS,
    WALKWAY_RESPONSE,
}

/** This order comes from app-owned weather eligibility, never from pack manifest array order. */
internal fun trustedWorldCompositionRoleOrder(
    fogEligible: Boolean,
    sunVisible: Boolean,
    moonVisible: Boolean,
    walkwayResponseEligible: Boolean,
    fixtureEmitterEligible: Boolean = false,
): List<TrustedWorldCompositionRole> = buildList {
    add(TrustedWorldCompositionRole.BACKGROUND)
    add(TrustedWorldCompositionRole.WEATHER_SKY)
    if (fogEligible) add(TrustedWorldCompositionRole.FOG_HAZE)
    add(TrustedWorldCompositionRole.STARS)
    if (sunVisible) add(TrustedWorldCompositionRole.SUN)
    if (moonVisible) add(TrustedWorldCompositionRole.MOON)
    add(TrustedWorldCompositionRole.MIDDLEGROUND)
    add(TrustedWorldCompositionRole.FOREGROUND)
    if (fixtureEmitterEligible) {
        add(TrustedWorldCompositionRole.EMITTER_AIR_GLOW)
        add(TrustedWorldCompositionRole.EMITTER_BULBS)
        add(TrustedWorldCompositionRole.EMITTER_POOLS)
    }
    if (walkwayResponseEligible) add(TrustedWorldCompositionRole.WALKWAY_RESPONSE)
}

internal fun trustedWorldSkyPaletteOverlay(
    skyPresent: Boolean,
    skyDataAvailable: Boolean,
    selectedTimeFrameAvailable: Boolean,
    palette: SelectedTimeSkyPalette?,
): SelectedTimeSkyPalette? =
    palette.takeIf { skyPresent && skyDataAvailable && selectedTimeFrameAvailable }
