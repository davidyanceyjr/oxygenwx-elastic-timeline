# Cycle 195 — OX-126 Urban Park weekday refinement

## Retrospective scope and sequence

The owner requested a reverse experimental pass for the selected-date weekday on the Urban Park wooden sign. The implementation and focused tests were completed first. The owner explicitly approved the implementation stage before board creation. Behavior and UI artwork boards were then prepared, displayed, corrected to embed screenshots, and approved by the owner on 2026-12-03. Evidence and closeout followed.

This archived record is retrospective. It does not claim a pre-implementation plan review, or board approval before implementation.

## Objective

Replace the abbreviated uppercase weekday on the Urban Park arch with the full title-case weekday, center it over the existing uppercase month/day crossboard, and match the sign's counterclockwise perspective. Preserve selected-instant and selected-location-time-zone date derivation, accessible date text, sign art, timeline behavior, forecast facts, and other worlds.

## Acceptance and verification

- Full weekday, uppercase month/day, and accessible date description verified in focused unit tests.
- Weekday geometry verified at 9 px left and 11 px down from the reference position with a 2-degree counterclockwise slope.
- Debug app rebuilt, installed, and launched on Pixel 3 XL serial `8AKY0M32X`; final capture inspected.
- Exact verification commands and limits are recorded in `docs/reports/ox126-urban-park-weekday-refinement.md`.

## Approved package

Behavior: `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.dot` and its SVG/PNG renders plus contract.

UI artwork: `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.svg` and PNG render plus contract and detail captures. The final UI board embeds the captures and was displayed on `DISPLAY=:0` before owner approval.

Complete SHA-256 fingerprints are recorded in the OX-126 entry in `docs/ROADMAP.md`.

## Evidence

`.codex/test-artifacts/195-ox126-weekday-refinement/README.md` and local Pixel captures; report and cycle closeout are linked from `docs/ROADMAP.md`.
