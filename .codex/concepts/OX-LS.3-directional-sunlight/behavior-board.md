# OX-LS.3 — Directional solar response behavior

**Gate 2 documentation package:** approved by owner on 2026-12-17.<br>
**Cycle:** `219-oxls3-directional-solar-illumination` · **Scope:** OX-LS.3

The diagram describes the current implementation. `EnvironmentalLightingState` supplies selected-time solar direction and cloud evidence; the app combines it with the Park sunrise/sunset azimuth anchors and an authored receiver descriptor. `ScenePlaneDirectionalResponse.kt` applies a neutral mask through the foreground plane's source alpha and restores the tint with `SrcAtop`.

The Park mapping is deliberately illustrative. Sunrise maps to scene-left, sunset to scene-right, elevation supplies the vertical component, the walkway receives from above, and the blue wall face receives from scene-left. The code does not derive surface normals from artwork or use the Sun cue position. Supported cloud attenuation uses `0.35 + 0.65 × attenuation`; null remains null and omits that multiplier. Night or unavailable/ineligible solar state returns no response.

The OX-LS.2 foreground grade remains the only ambient contribution on that plate. The direct response runs after it at the foreground branch, once per receiver, before later painted readouts. Each temporary layer is limited to the nonzero source bounds of its mask and uses the same full-plane transform.

The editable diagram is [behavior-board.svg](behavior-board.svg); the rendered board is [behavior-board.png](behavior-board.png). Exact source/mask hashes, commands, installed states, and limitations are in the [cycle evidence record](../../test-artifacts/219-oxls3-directional-solar-illumination/README.md). The cloudy matched state and exact installed solar/cloud metadata remain unresolved; these limits are recorded for the approved documentation package.
