# OX-LS.4 — Directional lunar response behavior

**Gate 2 package:** Implementation and source-derived behavior after the approved OX-LS.4 plan.
**Cycle:** `220-oxls4-directional-lunar-illumination` · **Scope:** OX-LS.4

The selected reading supplies `EnvironmentalLightingState.moon`, lunar illuminated fraction, selected-time lighting mode, supported cloud attenuation, and the existing `LightPhase`. A lunar surface response is eligible only when both selected-time mode and `LightPhase` are `NIGHT`, a calculated Moon direction is available and above the geometric horizon, and illumination is greater than `0.5%`.

The Park mapping reuses `LunarPathProjection`'s east-left/west-right basis. For azimuth `a` and geometric elevation `e`, the scene horizontal component is `-sin(a) × cos(e)` and the vertical component is `sin(e)`. The walkway-top descriptor receives the positive vertical component; the scene-left-facing blue wall descriptor receives the positive opposite horizontal component. These are authored Park art conventions, not surveyed surface normals.

Each eligible receiver uses blue lunar tint and `min(0.08, illumination × directional response × 0.08)`. The shared draw operation applies the supported cloud multiplier `0.35 + 0.65 × attenuation`. Null cloud evidence omits that additional multiplier and remains unavailable upstream. The response uses the existing receiver mask, source bounds, foreground transform, and source-alpha clip. It is drawn after the OX-LS.2 foreground plate grade and before later painted surfaces.

The existing Moon cue, phase renderer, terminator, body opacity and size, local sky fill, glow cutoff, and cloud ordering were not changed. Local sky fill remains a separate retained effect before the cloud layers. No lunar surface response is returned for day/non-night state, absent or below-horizon direction, or illumination at/below the cutoff.

Source-derived response values from the actual captured inputs show high/bright clear-night response above low/weak clear-night response for both the walkway and wall. The supported 82% hourly cloud fact produces a `0.467` multiplier for a fixed source input. These are calculated normalized contributions, not measured image luminance. Installed screenshots show a coherent night appearance and the captured lunar/cloud eligibility states; they do not isolate surface brightness. The near-new capture is daylight, and missing-direction/null-cloud states were not forced; those branches, mask confinement through the shared draw operation, continuity, and retained Moon/cloud ordering are established by source review and documented limitations.

The editable flow diagram is [behavior-board.svg](behavior-board.svg); its render is [behavior-board.png](behavior-board.png). Selected states, source-derived calculations, provenance, and limits are in the [cycle evidence record](../../test-artifacts/220-oxls4-directional-lunar-illumination/README.md). This package follows the revised Gate 1 evidence criteria approved on 2026-12-18 and is pending refreshed Gate 2 owner approval.
