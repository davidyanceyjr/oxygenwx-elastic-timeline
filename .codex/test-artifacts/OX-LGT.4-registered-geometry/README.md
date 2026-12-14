# OX-LGT.4 — Registered Urban Park geometry

**Date:** 2026-12-14
**Status:** Implementation, verification, and owner-approved board package complete.
**Workflow:** Owner-directed experimental order. Implementation and tests preceded board creation. No conventional cycle was opened; .codex/current.md remains IDLE.

## Outcome

Added a Park-local normalized geometry manifest for the actual Background, Middleground, and Foreground-matte plates; receiver polygons for grass, kiosk sign/front/side, mural wall, path, water, and banner; coarse kiosk and fixture caster proxies; fixture source/base anchors; and foliage landmark anchors.

Defined a virtual Sun/Moon direction mapping from the existing sunrise-to-sunset azimuth progress. Progress stays unbounded outside the event endpoints. The geometric elevation supplies the vertical component. This is a theme-local frame, not a compass-aligned camera model.

Added a debug-only installed registration screen. It uses the same ScenePlaneStack center-crop transform as the Urban Park renderer and does not add a production call site, lighting effect, or interaction target.

## Geometry contract

- Active source plates are all 887 × 1774 RGBA images. See asset-validation.txt for exact hashes and the pixel comparison against the pre-existing Middleground worktree edit.
- Source points use normalized top-left coordinates: x right, y down, each within 0 to 1.
- Artwork depth is Background 0, Middleground 1, Foreground 2; later planes are nearer. All planes and overlays share one center-crop transform.
- Surface/direction coordinates are separate: x right, y up, positive z away from camera. Ground, path, and water normals point up; wall, sign face, and banner face the camera; the kiosk side has its own slanted normal.
- The sky plate has no receiver mask. The banner mask is intentionally on the cloth above the skyline.
- Foliage has four named landmark anchors, not receiver masks. The simple proxies are not pixel mattes.
- Mapping is raw artistic input and is not used to calculate illumination. Missing solar events or path anchors keep geometry mapping unavailable.
- Existing Sun cue placement remains on the shared sweep-progress helper and is covered by the focused solar-path tests.

## Verification

Command:

    ./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLightingGeometryTest --tests com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest :app:assembleDebug

Result: BUILD SUCCESSFUL. UrbanParkLightingGeometryTest: 4 tests, 0 failures/errors/skips. FirstCityThemeSolarPathTest: 4 tests, 0 failures/errors/skips. Debug APK assembly passed.

- Installed APK SHA-256 matched the local debug APK: fd2b4b1404da1a2cc65e9e2e3c96059805ba1e0c111dc7472cf85e3e143f8675.
- Installed debug activity launched successfully on Pixel 3 XL, Android API 31, serial 8AKY0M32X.
- Captured the reference display at 1440 × 2960 and the same device with the approved temporary 1080 × 1920 override. The original 1440 × 2960 size was restored and confirmed.
- Manual visual inspection showed the receiver outlines following the relevant source art at both crops. No receiver outline is placed on the sky plate; near-plane artwork covers earlier plane geometry. No source plate is stretched.
- No production UI, hit target, gesture, or scene drawing call site was changed. No interaction acceptance is claimed for the debug-only review activity.
- python scripts/dev.py workflow returned “Workflow scaffold: OK” while the experimental work remained outside the canonical roadmap and cycle tracker.
- git diff --check passed before board review.

## Evidence files

- reference-1440x2960.png — installed reference screenshot.
- alternate-1080x1920.png — installed alternate portrait crop.
- asset-validation.txt — source dimensions and hashes, APK hash, and capture hashes.
- behavior.dot, behavior.svg, behavior.png are in .codex/concepts/OX-LGT.4-registered-geometry/.
- ui-artwork.svg and ui-artwork.png show the installed reference and alternate crops with the overlay key.
- contract.md records coordinate axes, plane order, normals, mapping, bounds, and exclusions.

## Limits

The polygon masks and plane normals are coarse, hand-authored geometry. The preview establishes their image-plane registration; it does not establish material response, production lighting quality, per-pixel occlusion, or shadow accuracy. Source plates retain their baked highlights and shading. RTL, TalkBack, and broad device/system matrices were not run.

## Board approval

The owner approved the complete behavior and UI artwork package on 2026-12-14. SHA-256 fingerprints at approval:

    behavior.dot       34b2c381bcc659e8aac60ab9495f2ca44734d36031cad5fdd1c58c17545a9e7b
    behavior.svg       f0dbeaaf2776e2e539d479fcffbfae62e4a7c766299e42ab8eb0ce7ee05d42a9
    behavior.png       bba5bf2dd5ce6606f6031aa4a994761d1453614d141d748ddee97df99ed2320f
    contract.md        f2c0a67bd87d288a0c954b844721eb8886200c5504209a43a2f63c108df1dc71
    ui-artwork.svg     1c73d91831a61e3b23ea3196388b1ca77da8ce39d1a7c92f4622fefc27eb20c8
    ui-artwork.png     817fb1ca7ed70102bba706713075317c04019cad75c7357dc88f0e37709a883e

After approval, contract.md's board-state label was updated and its Markdown trailing spaces were removed. Scope, acceptance, and the displayed behavior and UI artwork did not change. Final packaged contract.md SHA-256:

    f9634d61e4b465683e68138578229884d45603ec9f8fd0ea3e92845d22766878
