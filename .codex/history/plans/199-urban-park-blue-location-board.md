# Cycle 199 — OX-128 Urban Park blue location board

## Retrospective scope and sequence

The owner authorized the experimental reverse workflow for this slice. Implementation and focused verification happened first; the owner approved that implementation before board preparation. The complete behavior and UI artwork packages were then prepared, displayed, and approved by the owner on 2026-12-07. Evidence and retrospective closeout followed. This record does not claim pre-implementation plan or board approval.

## Objective

In Urban Park only, move the selected city and first available administrative area to two separate lines on the blue chalkboard sign beneath the lamp-post. Make the full board face open the existing Locations view. Keep selected date and local clock on the tower, and preserve the existing location-selection/return flow, selected forecast point, forecast facts, and other worlds.

Dependencies: OX-118 and OX-125.

## Acceptance and verification

- Focused `UrbanParkLocationSignTest` verifies the two-line location label, accessibility description, and board geometry.
- Debug build installed and launched on Pixel 3 XL (`8AKY0M32X`, 1440 × 2960).
- Pixel capture shows Florence and AL on the blue sign, with date and local time on the tower.
- Tapping an unlettered part of the sign opened Locations; returning restored the Florence forecast and selected point.
- Detailed commands, observations, screenshots, and limits are indexed in `.codex/test-artifacts/199-urban-park-blue-location-board/README.md`.

Commands:

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest` — passed (4 tests; an initial run exposed an unsupported JVM Android `Matrix.setPolyToPoly` stub, then the geometry was changed to direct interpolation and the rerun passed).
- `python scripts/dev.py run --serial 8AKY0M32X` — build, install, and launch succeeded.
- `python scripts/dev.py workflow` — workflow scaffold passed; the repository pointer remains IDLE.
- `git diff --check` — passed.

## Approved boards

The product owner approved both complete packages on 2026-12-07 after the implementation pass. The behavior package governs separate city/administrative-area lines, the full-board action target, selector/return flow, and unchanged tower date/time. The UI artwork package records before, installed, and selector states. Both package fingerprints are recorded on the OX-128 roadmap entry in `docs/ROADMAP.md`.

Package paths:

- Behavior: `.codex/concepts/OX-128-urban-park-location-blue-board/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`.
- UI artwork: `.codex/concepts/OX-128-urban-park-location-blue-board/ui-artwork.svg` and `.png`, plus embedded `before-reference.png`, `after-installed.png`, and `selector-open.png`.

## Evidence and limits

Actual Pixel captures and the accessibility hierarchy are retained in `.codex/test-artifacts/199-urban-park-blue-location-board/`. Only Florence, AL was exercised on one Pixel 3 XL. Alternate jurisdiction lengths, RTL, TalkBack, and broad system/accessibility acceptance were not checked. The Locations selector itself was not changed.

The global roadmap NEXT item and `.codex/current.md` remain unchanged. Cycle 199 is recorded retrospectively under the owner-authorized workflow experiment; the standard ordered cycle sequence was not enforced.
