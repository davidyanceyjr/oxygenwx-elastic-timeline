# Experimental Urban Park welcome crosspiece

**Date:** 2026-12-07
**Workflow:** The owner authorized the implementation-first experimental sequence, approved implementation, then approved both behavior and UI artwork boards. The work remained outside a roadmap cycle: the workflow pointer was `IDLE`, and no `NEXT` slice was selected. No roadmap status or cycle pointer was changed.

## Outcome

The Urban Park wooden crosspiece above the blue location sign now reads `Welcome To`. The single-line inscription uses UnifrakturCook Bold like the `Wind` banner, is enlarged to span most of the crosspiece, follows the sign's perspective, and uses charcoal black sampled from the nearby trash can. The existing Florence location text and blue-board location action remain as before. The greeting is visual-only.

## Implementation

- `UrbanParkLocationSurface.kt` defines the projected wooden crosspiece and a 6% inset text region, interpolated along the face to preserve its perspective.
- `AtmosphericScene.kt` paints `Welcome To` on the foreground sign plane after that plane is drawn. The style uses UnifrakturCook Bold, charcoal pigment `#292B2D`, a 1.12 horizontal scale, and a single line.
- `UrbanParkLocationSignTest.kt` checks the label and projected geometry, including its foreground plane, width, inset, slope, and position above the location board.

## Verification and installed evidence

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest` — passed, 5 tests.
- `python scripts/dev.py run --serial 8AKY0M32X` — build, install, and launch passed on the connected Pixel 3 XL.
- `python scripts/dev.py workflow` — `Workflow scaffold: OK`; pointer remains `IDLE`.
- `git diff --check` — passed.
- The full installed capture, detail crop, before/after reference, and color samples are in `.codex/test-artifacts/experimental-welcome-to/README.md`.

The behavior and UI artwork board package is `.codex/concepts/urban-park-welcome-crosspiece/`. Both boards were approved by the product owner on 2026-12-07; exact fingerprints are in that package's `approval.md`.

## Limits

Only the Florence, AL scene on one Pixel 3 XL was captured. No new interaction was introduced or checked. No alternate-location, RTL, TalkBack, broad accessibility, or broad system/environment acceptance is claimed. The artifact package records an experimental visual change and does not assign a roadmap slice or cycle.
