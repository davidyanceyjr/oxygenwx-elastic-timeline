# OX-LS.1 behavior contract

**Status:** Gate 2 documentation candidate; owner approval pending.  
**Cycle:** `217-oxls1-shared-lighting-state`  
**Scope:** Theme-independent selected-time lighting inputs derived from existing scene/weather data.

## Contract

`SceneWeatherDecision.resolve(reading, zone)` now exposes `environmentalLighting`, resolved from the same `SceneReading` and the already-supported shared cloud decision. The new `EnvironmentalLightingState` has no theme or drawing dependency.

All normalized contributions use `SceneLightIntensity` on `[0, 1]`. `null` means the source is unsupported or unavailable; `0.0` is a supported zero. `selectedInstant` and the cloud `SceneEvidence` are carried through the projection.

Sun direction uses calculated azimuth and geometric elevation and is available only when the reading has complete solar events and elevation is above zero. Moon direction uses calculated lunar azimuth/elevation and is available only above the horizon. Lunar illuminated fraction is preserved separately, including when the Moon is below the horizon. No cue position or wall-clock time participates.

Cloud attenuation is `1 - supplied cloud-cover fraction`. Only `SUPPLIED`, finite fractions in `[0, 1]` produce attenuation. A supplied 100% cover therefore produces supported zero attenuation; an unsupported or invalid cloud value remains null and keeps its evidence tag.

The selected-time mode comes from the existing six-mode projection. Ambient intensity is the normalized inverse of the existing Park ambient-darkness projection. That equation was moved to the presentation layer and is still used by the current Park draw helpers. This slice changes the shared state contract and performs no new draw operation.

## Source map

- `EnvironmentalLightingState.kt`: intensity bounds, direction types, explicit availability, supported cloud mapping, and pure resolver.
- `SceneWeatherDecision.kt`: shared attachment point.
- `SelectedTimeLighting.kt`: existing selected-time projection and shared ambient-darkness equation.
- `AtmosphericScene.kt`: current renderer still uses that equation for the existing plane gradient and night falloff; no new visual output is introduced.
- `README.md` in the cycle evidence directory: source-derived cases, contribution ownership, exact commands, and limitations.

## Visual evidence status

No UI artwork board is applicable because the approved scope is nonvisual. No installed before/after capture was authorized or produced. The no-pixel-change claim is supported by the source-level transfer-equation reuse and build result, not by a device screenshot.
