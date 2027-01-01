# OX-FIX.1 boards

These boards document the implemented registered three-plane path, current
Urban Park screen evidence, and the proposed ownership boundary for reusable
scene data fixtures. The dashed amber treatment marks the documented contract
that does not yet have a runtime registry.

## Behavior board

- Editable source: [`behavior-board.dot`](behavior-board.dot)
- Rendered SVG: [`behavior-board.svg`](behavior-board.svg)
- Rendered PNG: [`behavior-board.png`](behavior-board.png)

The diagram follows `ScenePlaneStack`, `RegisteredWorldComposition`, and
`WorldPackCompositionPolicy`: three positive equal-grid images, one shared
center-crop destination, fixed base order, and supplementary plane-bound
receivers. It separates the current app-owned Park readouts from the general
unplaced data-fixture ownership contract. The v2, v3–v5, and generic callback
boundaries are shown as preserved contracts.

## Visual board

- Editable vector source: [`ui-artwork-board.svg`](ui-artwork-board.svg)
- Rendered PNG: [`ui-artwork-board.png`](ui-artwork-board.png)
- Installed screen source: [`urban-park-current-screen.png`](../../../docs/evidence/urban-park-current-screen-2026-12-30/urban-park-current-screen.png)
- Plane source and installed identity: [cycle 251 evidence](../../test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md)

The screen is the original 2026-12-30 Pixel 3 XL capture at 1440 × 2960. It is
scaled proportionally and not cropped or edited. The three plane panels show
the checked-in 887 × 1774 PNG sources with transparency exposed over a
checkerboard; they are asset samples, not an additional installed capture or
a claim that the composition was freshly rendered. Cycle 251 evidence maps
the installed APK's compact ZIP entries with AAPT2 and verifies each extracted
plane against its bundled counterpart (AE = 0). The design-draft Background
and Foreground differ from installed pixels.

The currently visible mural, Welcome placard, and wind banner are existing
Park-specific app surfaces. The board does not imply that those surfaces use
the proposed general data-fixture type.

## Source map

- [`ScenePlaneStack.kt`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt) — positive dimensions, exact shared grid, center-crop transform, and plane draw helper.
- [`RegisteredWorldComposition.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/RegisteredWorldComposition.kt) — plane and receiver registration, bounds, and shared-transform draw passes.
- [`WorldPackCompositionPolicy.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt) — app-owned pass ordering around the three base planes.
- [`ScenePackManifestDecoder.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt) — closed versioned pack contracts.
- [`SceneDescription.kt`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/SceneDescription.kt) — generic theme-owned callbacks in supplied order.
- [cycle 251 history](../../history/251-ox-fix1-three-layer-fixture-registration.md) and this board — the completed definition/placement ownership and source/limit record. The former `docs/SCENE_DATA_FIXTURE_ROADMAP.md` was removed in the roadmap restart; the current follow-up slices are in the [root roadmap](../../../ROADMAP.md).
- [`park-plane-identity.md`](../../test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md) — connected APK identity, AAPT2 resource mapping, ZIP extraction, hashes, and pixel comparisons.

## Render commands

```sh
dot -Tsvg behavior-board.dot -o behavior-board.svg
dot -Tpng -Gdpi=144 behavior-board.dot -o behavior-board.png
python3 render_ui_board.py
```
