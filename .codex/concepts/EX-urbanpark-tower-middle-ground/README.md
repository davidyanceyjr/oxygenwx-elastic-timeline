# Urban Park tower middle-ground experiment

This is an owner-directed workflow-order experiment. Implementation and verification came before board authoring. The regular cycle pointer remains `IDLE`; this package does not claim roadmap status or slice acceptance. The owner approved the displayed behavior and artwork boards.

## Scope

Replace only `app/src/main/res/drawable-nodpi/urban_park_middleground.png` with `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png`. Keep the existing resource ID, 887 × 1774 dimensions, and RGBA format. No application source or other app asset is part of the change.

The existing scene continues to load the resource in `CatalogUrbanParkScene`, place it in `ScenePlaneStack`, and use it as the pigment texture for dynamic placard text. See [behavior.dot](behavior.dot) and its SVG/PNG renders. The visual comparison and installed capture are in [ui-artwork.svg](ui-artwork.svg) and [ui-artwork.png](ui-artwork.png).

## Acceptance evidence

- Replacement and source SHA-256: `e3b5054eca841c7b734fb1da3b8af2e5895519f1f9fc9ea2066abca5d3caf741`.
- `python scripts/dev.py test`: 344 tests completed, 3 failed, 2 skipped. The failures are `DebugOx05AstronomySidecarTest` (assertion at line 57), `OpenMeteoCatalogSourceTest` (expected 1056, got 672), and `ScenePackResourceValidatorTest` (required `OX91_PACK_BASELINE_ARTIFACT` is unset).
- A control run of those three failing test classes with the original middle-ground bitmap restored produced the same three failures (20 tests total). The replacement asset does not change those outcomes.
- `python scripts/dev.py run --serial 8AKY0M32X`: debug build succeeded, streamed install succeeded, and `MainActivity` launched on the connected Pixel 3 XL.
- Before and after installed captures plus command details are stored in `.codex/test-artifacts/experiment-urbanpark-tower/`. The weather rendering differed between captures; they document the device state and do not claim an isolated interaction check.

## Workflow note

The requested sequence placed implementation and tests before board creation. The board package documents the changed bitmap and existing code path; it does not retroactively establish a formal cycle or pre-implementation board gate.

## Board review

The owner approved the displayed behavior and artwork boards on 2026-12-14. After re-installing the replacement build following the control test run, the installed screenshot was refreshed and the artwork board was re-rendered. Exact board and asset fingerprints are recorded in [board-fingerprints.sha256](board-fingerprints.sha256).
