# Cycle 251 — OX-FIX.1 three-plane composition and data-fixture ownership

Date: 2026-12-30
Cycle ID: `251-ox-fix1-three-layer-fixture-registration`
Roadmap item: OX-FIX.1
Plan: `.codex/plans/drafts/ox-fix1-three-layer-fixture-registration.md`

## Outcome

OX-FIX.1's documentation outcome is complete. The scene-data roadmap now defines three equal-grid base planes sharing one viewport transform and fixed Background → Middleground → Foreground order, with masks and receivers as supplementary inputs. It separates a proposed unplaced data-fixture definition from scene/view-owned selection and placement, keeps exact data and accessible meaning app-owned, and names the current gap without claiming a runtime registry. The source-and-limits table distinguishes v2, v3–v5, generic callbacks, Park-specific surfaces, and the proposed general data-fixture contract.

The connected Pixel 3 XL installed APK was inspected read-only. AAPT2 mapped the compiled resource names before extraction. The three installed plane images match the checked-in app resources at AE 0; the draft Middleground also matches, while the draft Background and Foreground differ. Exact package/APK identity, commands, dimensions, hashes, and comparison results are in `.codex/test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md`.

Behavior and Visual boards were added under `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/`. The behavior board distinguishes the implemented plane stack and current Park data surfaces from the documented, not-yet-implemented general fixture ownership contract. The Visual Board uses the existing uncropped Pixel 3 XL capture and the checked-in plane PNGs; it does not claim a new app render. Both rendered PNG boards were opened together in `feh` on display `:0` and the two windows were confirmed on screen.

No application, scene-core, pack, schema, renderer, test, image resource, or installed release behavior changed. Runtime omission, rejection, compatibility, and public data-fixture capability remain OX-FIX.3 or later reviewed work.

## Exact paths reviewed

- `.codex/plans/drafts/ox-fix1-three-layer-fixture-registration.md`
- `.codex/plans/drafts/ox-obj1-object-declaration.md`
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md`
- `.codex/concepts/OX-OBJ.2-bounded-wind-debris/README.md`
- `.codex/history/ox-obj3-water-scope-disposition.md`
- `docs/ROADMAP_SPECIFICATION.md`
- `docs/ROADMAP.md` (owner-selected OX-FIX.1 context)
- `docs/SCENE_DATA_FIXTURE_ROADMAP.md`
- `docs/WEATHER_ELEMENT_PRODUCTION_ROADMAP.md`
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt`
- `scene-core/src/main/java/com/oxygen/weather/scenecore/SceneDescription.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/RegisteredWorldComposition.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/CatalogWorld3FixtureDeclaration.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionAdapter.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`
- `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSign.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/UrbanParkWindBannerReading.kt`
- `app/src/main/res/drawable-nodpi/urban_park_background.png`
- `app/src/main/res/drawable-nodpi/urban_park_middleground.png`
- `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png`
- `design_draft/UrbanPark-Background-Layer.png`
- `design_draft/UrbanPark-MiddleGround-Layer.png`
- `design_draft/UrbanPark-Foreground-Layer.png`
- `.codex/test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/README.md`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/behavior-board.dot`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/behavior-board.svg`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/behavior-board.png`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/ui-artwork-board.svg`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/ui-artwork-board.png`
- `.codex/concepts/OX-FIX.1-three-layer-fixture-registration/render_ui_board.py`
- `docs/evidence/urban-park-current-screen-2026-12-30/urban-park-current-screen.png`

## Verification performed

- Focused source search `rg -n -i 'data.?fixture|fixture.*registration|unplaced' app/src/main/java scene-core/src/main/java`: no matches; the reviewed code roots contain no general data-fixture type or registry.
- Installed APK resource mapping and extraction: PASS using the exact commands recorded in `park-plane-identity.md`.
- Three installed-vs-bundled pixel comparisons: PASS, AE `0 (0)` for Background, Middleground, and Foreground.
- Installed-vs-design-draft comparisons: Middleground AE `0 (0)`; Background AE `330952 (0.210323)`; Foreground AE `79755.6 (0.0506855)`.
- `git diff --check`: PASS (exit 0, no diagnostics).
- Untracked plan, roadmap, evidence, and history files were also checked with `git diff --no-index --check /dev/null <path>`; each emitted no whitespace diagnostics and returned 1 because the file differs from `/dev/null`.
- Board rendering: PASS with `dot -Tsvg behavior-board.dot -o behavior-board.svg`, `dot -Tpng -Gdpi=144 behavior-board.dot -o behavior-board.png`, and `python3 render_ui_board.py` from the board directory. Both PNGs were visually inspected after rendering.
- `feh` display: PASS; both boards visible on `:0` in separate 942 × 1008 windows at x=10 and x=970 on the 1920 × 1080 display.
- Automated tests, builds, app installation, and new visual captures: NOT RUN, excluded by the approved documentation-only plan.
