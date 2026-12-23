# OX-ATM.6 behavior board

**Cycle 232 · Gate 2 documentation candidate**  
**Evidence:** source review, debug build/install, and installed DEBUG comparison; no automated tests or performance benchmark.

![Selected-time event authorization and Park rendering path](behavior-board.png)

## Implemented policy

The selected scene reading carries supported visibility and, when the source hour has typed events, those event identities in separate fields. Event identities come from the source fact covering the exact selected instant. Visibility comes from its independent point track. A no-event hour has no event reading. Neither input is inferred from the other.

Only `FOG`, `FREEZING_FOG`, or `HAZE_SMOKE` authorizes the Park ridge veil. A finite supported visibility value from 0 through 500 km modifies blend strength using `0.30 - 0.24 * (visibilityKm / 500)`, clamped to 0–0.30. Lower visibility therefore gives a stronger blend. Missing, invalid, unsupported, or out-of-range visibility under an authorized event uses the positive event-only fallback 0.18. Visibility without an authorized event produces no veil. Event identities remain in the reading; freezing fog adds no frost or surface ice treatment.

The Park owns one background-plane band, from 45% to 56% of scene height. It is inserted after the background and before stars, clouds, precipitation, near planes, and inscriptions. It is not a full-scene tint. The draw path does not change cloud, precipitation, emitter, or OX-LS surface-lighting opacity. The date/location inscriptions and mural reader remain in later passes.

## Verification and limits

- `./gradlew installDebug` — PASS on Pixel 3 XL (`8AKY0M32X`).
- Installed DEBUG replay at `2026-10-28T14:00:00Z`: typed `FOG`, source code 45, `visibilityKm=0.3`; computed ridge blend 0.299856.
- Same replay at `2026-10-28T21:00:00Z`: no event and the same supported `visibilityKm=0.3`; no veil.
- The installed replay is labeled DEMO DATA / REPLAY captured from SIMULATED. It demonstrates rendering behavior, not a LIVE provider observation.
- The two installed screenshots show the veil only for FOG and keep the selected-time readout and forecast card legible.
- `git diff --check` — PASS.
- Automated mapping tests and performance/resource profiling — NOT RUN.
- The mapping source defines the full finite, clamped, monotonic curve and fallback. The installed comparison samples one visibility value and does not visually demonstrate every endpoint or boundary case.

## Source references

- [Selected-time event and visibility projection](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SemanticScenePlan.kt)
- [Park authorization, mapping, and pass order](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt)
- [Park background-plane draw](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt)
- [Cycle evidence and exact captures](README.md)
- [DEBUG replay fixture](../../../app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugSg11VisibilityWindCatalogFixture.kt)
