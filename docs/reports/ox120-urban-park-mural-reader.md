# OX-120 Urban Park mural reader — implementation and finish report

**Roadmap slice:** OX-120 — DONE
**Cycle:** 189-ox120-park-mural-reader-hierarchy — closed 2026-12-01
**Report type:** implementation summary with owner-approved post-completion paint-finish review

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
