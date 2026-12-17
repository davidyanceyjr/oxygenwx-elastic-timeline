# OX-LS.2 — Isolated Urban Park plate grading

**Gate 2 documentation package:** ready for owner review; approval is pending.<br>
**Cycle:** `218-oxls2-isolated-plate-lighting` · **Scope:** OX-LS.2

## Actual draw path

The Park layer branches select the existing background, middleground, or foreground bitmap and pass the already shared `ScenePlaneTransform` to the new scene-core operation. When selected-time lighting is present, the app builds the existing depth-specific vertical grade and draws that one bitmap into a bounded layer. `BlendMode.SrcAtop` applies the brush over the isolated plane's alpha, then the layer is restored to the scene. Without a lighting frame, the existing `drawScenePlane` path remains in use.

The three planes keep the shared center-crop destination and `FilterQuality.Medium`. The layer bounds are the plane destination intersected with the active viewport. Each plane is graded and restored at its existing Park draw branch; the scene does not keep three intermediate layers alive together.

The synthetic instrumentation verifies two cases: a nonidentity grade leaves fully transparent pixels unchanged, preserves alpha on half-transparent pixels, and grades opaque pixels; a transparent grade produces the same sampled result as the original plane draw.

## Preserved composition

- The background plane grade precedes the retained full-scene sky/horizon gradient.
- The low warm city glow stays separate and follows the sky/horizon gradient.
- The existing night falloff, stars, Moonlight, weather and precipitation operations remain in their prior paths.
- Middleground and foreground grading stays at the matching Park depth branches. Other worlds continue through their existing draw path.
- The painted mural readouts and selected-time overlays remain above the plate draws.

## Asset alpha facts

The installed stack uses three `887 × 1774` RGBA PNGs. The background is fully opaque (1,573,538 opaque pixels). The middleground contains 800,086 transparent, 691,665 partially transparent, and 81,787 opaque pixels. The foreground matte contains 823,090 transparent, 749,972 partially transparent, and 476 opaque pixels. Thus the source-alpha mask is directly material for the two cutout planes; the registered background plate itself has no transparent pixels. This corrects the plan's tentative background-alpha assumption without changing the approved scope.

## Source map and evidence

- [ScenePlaneGrade.kt](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneGrade.kt) — clipped layer, image draw, `SrcAtop` grade, restore.
- [ScenePlaneStack.kt](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt) — shared center-crop transform and original plane draw.
- [AtmosphericScene.kt](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) — Park plane selection, depth coefficients, retained lighting order.
- [ScenePlateLightingTest.kt](../../../app/src/androidTest/java/com/oxygen/weather/timeline/scenecore/ScenePlateLightingTest.kt) — focused alpha and identity instrumentation.
- [Installed UI comparison](ui-artwork-board.png) — downscaled Pixel 3 XL captures arranged by state; the full-resolution screenshots and hierarchy dumps remain in the cycle evidence directory.
- [Cycle evidence and verification record](../../test-artifacts/218-oxls2-isolated-plate-lighting/README.md).

The installed scene node reports bounds of `1440 × 2215` pixels. Using those bounds as the viewport, the shared transform for the registered assets is destination `1440 × 2880` at offset `(0, -332)`; its viewport intersection is `1440 × 2215`. A four-byte-per-pixel RGBA estimate is 12,758,400 bytes (12.17 MiB) for one clipped intermediate. The draw operation handles planes sequentially. This is a pixel-storage estimate, not a measurement of backend allocation; backend alignment and compositor overhead were not measured.

The editable behavior diagram is [behavior-board.svg](behavior-board.svg); the rendered board is [behavior-board.png](behavior-board.png). Owner approval remains pending.
