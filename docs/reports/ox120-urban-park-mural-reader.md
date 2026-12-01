# OX-120 Urban Park mural reader — implementation and finish report

**Roadmap slice:** OX-120 — DONE
**Cycle:** 189-ox120-park-mural-reader-hierarchy — closed 2026-12-01
**Report type:** implementation summary with owner-approved post-completion paint-finish and description/icon-treatment reviews

## Purpose

Make the Urban Park mural reader's selected-time temperature the dominant element, pair it with its matching weather icon, and keep the condition description below them. Keep all three values within the blue brick wall and preserve the wall's perspective, masonry texture, selected-time behavior, and neighboring forecast facts. The follow-on finish refinement makes the complete reader group look painted into a less glossy mural surface.

## Changes

- Reworked `UrbanParkWallReader.kt` into separate temperature, description, and weather-symbol paths in one shared projected surface. The temperature text-size cap changed from 250 to 420; the description cap/minimum changed from 96/64 to 72/54. The weather-vector local scale/position changed from `.38` at `(0, 65)` to `.864` at `(480, 30)`, placing the icon beside the larger temperature path and the description below. The accepted target is about three times the OX-119 temperature display, with the icon about 34% of the temperature display size; those display-size targets are assessed from the installed comparison evidence, not inferred from these local values alone.
- Applied the parchment pigment (`#F0E7CB`) and foreground pigment texture to the temperature, icon, and description. The shared style uses `pigmentAlpha = 0.76`, source-over compositing, and transparent shadow/highlight settings so the texture remains visible without raised lettering effects.
- Added optional per-path pigment, opacity, texture, blend-mode, and stroke-width controls to `ScenePaintedPathSurface` in `ScenePaintedDataSurface.kt`, while preserving shared projection and clipping. The Park reader uses the textured parchment treatment and the default source-over blend.
- Switched `AtmosphericScene.kt` to the new `urban_park_foreground_matte.png` asset for the Park foreground and pigment source. The mural composition and transparent canvas remain intact while the blue wall highlights are reduced.

## Results

The installed OX-120 evidence records the temperature/icon hierarchy, complete long description, existing unavailable handling, and a focused selected-time scrub that updates the reader values together. The reader remained within the blue masonry, retained its perspective and texture, and stayed clear of the fixed precipitation marker and neighboring facts.

The approved paint-finish comparison uses installed Pixel 3 XL captures at 1440 × 2960 of the same `33°` / `FOG` state. Before, the temperature is orange at 0.80 opacity, the icon keeps its authored colors, and the blue wall highlights are stronger. After, the temperature, icon, and description share the textured parchment pigment and the blue-brick foreground appears less glossy. The captured reader placement and surrounding screen remain the comparison context.

## Verification and limits

The closed cycle evidence records these results:

- `python scripts/dev.py workflow` — passed.
- `python scripts/dev.py contract` — passed.
- `python scripts/dev.py build` — `BUILD SUCCESSFUL`.
- `python scripts/dev.py run` — `BUILD SUCCESSFUL`; install succeeded and `MainActivity` launched.
- `python scripts/dev.py screenshot --output <capture-path>` — produced the named installed captures.
- `adb shell uiautomator dump /sdcard/window.xml` — confirmed the long-description accessible reading and its temperature.
- `git diff --check` — passed; it is rerun for this report and roadmap update before commit.

For the paint-finish capture, `python scripts/dev.py run --serial 8AKY0M32X` completed successfully before the current-state screenshot was captured. The before and after captures and their detail crops are retained alongside the approved UI board. The behavior and UI board renders were generated from their DOT/SVG sources and displayed for owner review.

No automated tests were added or run. No broad RTL, TalkBack, font-scale, reduced-motion, or system/device matrix was performed. These results are limited to the scoped Urban Park reader and the installed states named above.

## Approved review package and source records

The owner approved the complete retrospective behavior and UI board packages on 2026-12-01. The package paths and file fingerprints are recorded on the OX-120 roadmap entry. The closed cycle report and evidence remain at `.codex/history/189-ox120-park-mural-reader-hierarchy.md` and `.codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md`; this report supplements them without rewriting the closed cycle record.

## Owner-approved description, icon, and blend experiment — 2026-12-01

This one-off experiment continues the OX-120 mural-reader outcome after cycle 189 closed. It improves forecast-description legibility and alignment, restores the weather icon's per-layer colors, and explores how the text and icon can read as painted into the brick. The owner approved the behavior and UI artwork boards on 2026-12-01. This addendum records the experiment without reopening OX-120, changing its exit, or creating a new cycle.

### Source changes

In `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt`:

- Replaced the small cursive bold-italic description with a larger sans-serif-medium regular path. The source-plane text-size range changed from 72/54 to 112/70, the layout permits two lines, and the description is horizontally centered in the open wall area below the temperature/icon pair.
- Increased the description path region height from 150 to 170 source-plane units and moved its wall-local origin upward from 280 to 260. Applied a 3° counter-clockwise rotation around the start of the lower line so its glyphs follow the wall's brick course while keeping the `O` anchor in place.
- Restored per-path weather-symbol palette colors (gold, cream, cloud, aqua, and ice) instead of tinting every icon path parchment. The symbol paths sample the same wall pigment texture at a layer alpha of 0.82.
- Kept the default source-over compositing. The textured text and icon share the foreground pigment source and the existing wall projection/clipping pipeline.

### Results and evidence

The current installed capture shows the larger centered description beneath the temperature/icon pair, with the rotated line following the brick direction. The weather symbol is drawn with its native path palette, and the textured treatment leaves brick detail visible through the reader. The result capture shows a Clear Night moment; the saved before capture and blend trials show other selected moments, so their numeric values and symbols are not a controlled before/after weather comparison.

- Installed result capture: `.codex/test-artifacts/mural-description-discussion/paint-texture-results-evidence.png`
- Saved before capture: `.codex/test-artifacts/mural-description-discussion/urban-park-current-screen.png`
- Blend comparisons: `paint-texture-multiply.png`, `paint-texture-overlay.png`, and `paint-texture-screen.png` in the same local evidence directory.
- Approved review boards: `.codex/concepts/mural-painted-forecast-reader/behavior.dot` with its SVG/PNG renders, and `.codex/concepts/mural-painted-forecast-reader/ui-artwork.svg` with its PNG render. The UI board embeds crops from the before and result captures.

MULTIPLY made the textured paths too dark; OVERLAY dulled the icon; SCREEN washed it out. Source-over kept the icon color and text readable while retaining visible brick grain, so it remains the selected method.

### Verification and limits

- `python scripts/dev.py workflow` — `Workflow scaffold: OK`; current state remains `IDLE`.
- `python scripts/dev.py build` — `BUILD SUCCESSFUL`.
- `python scripts/dev.py run --serial 8AKY0M32X` — build and install succeeded for the final source state before this report update.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/mural-description-discussion/paint-texture-results-evidence.png` — captured the installed screen.
- `dot -Tsvg`, `dot -Tpng`, and `rsvg-convert` generated the approved board renders; both boards were displayed with `DISPLAY=:0 feh --auto-zoom` before approval.
- `git diff --check` — passed after this report and roadmap update.

No automated tests or focused selected-time scrub/unavailable-state checks were run specifically for this one-off. Existing cycle 189 evidence remains the source for those OX-120 checks. The device screenshots under `.codex/test-artifacts/mural-description-discussion/` are local ignored evidence; the committed UI artwork board preserves the visual comparison crops.
