# Prepared closeout 215-oxlun9-moon-contrast-night-sky

Date: 2026-12-16
Roadmap items: OX-LUN.10

## Outcome

Implemented the approved Urban Park Moon contrast and local night-fill scope as OX-LUN.10. Deterministic artwork generation and check passed; the final app built and installed on the connected Pixel 3 XL; installed before/after, daylight, canonical-phase, and intermediate-phase evidence was captured. Owner approved the complete Gate 2 behavior and UI artwork packages. This is a prepared closeout only; Gate 3 publication approval and publication remain pending.

## Slice outcomes

- **OX-LUN.10 — DONE:** Implemented and verified OX-LUN.10 within the approved scope; owner approved both Gate 2 board packages. Artwork generation/check, final build/install, and workflow validation passed. Installed below-horizon and cloud-specific frames were not captured; those behaviors are source-derived. The near-7:12 before/after captures are 41 seconds apart. Automated tests were not authorized or run. Gate 3 publication remains pending. Evidence: .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/README.md, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.png, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.xml, .codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.xml, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.svg, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.svg, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/after-night.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/before-night.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/daylight-10-51am.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-after-crop.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-before-crop.png, .codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/phase-reference-park.png.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- PASS — python scripts/lunar_artwork.py
- PASS — python scripts/lunar_artwork.py --check-only
- PASS — python scripts/dev.py run --serial 8AKY0M32X --activity com.oxygen.weather.timeline.data.debug.DebugLunarProductionSceneActivity (Gradle BUILD SUCCESSFUL; streamed install Success; activity launched)
- PASS — python scripts/dev.py workflow at DOCUMENT and again at PUBLISH
- CAPTURED — adb exec-out screencap -p primitives produced 1440x2960 installed main-scene and phase screenshots with matching UI hierarchy XML; requested states and times are in JSON metadata
- PASS — rsvg-convert rendered the final behavior board; the UI artwork board and all linked crops/reference assets were rendered and visually reviewed
- NOT RUN — automated tests were not authorized
- NOT CAPTURED — dedicated installed below-horizon and cloud-occlusion frames; corresponding guards and layer order are source-derived
- NOT RUN — commit and push; Gate 3 owner approval is pending

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`. Archived plan: `.codex/history/plans/215-oxlun9-moon-contrast-night-sky.md`. See the plan for stage checkpoints and exact boundaries.
