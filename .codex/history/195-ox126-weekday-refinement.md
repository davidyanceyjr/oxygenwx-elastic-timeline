# Cycle 195 — OX-126 Urban Park weekday refinement

**Outcome:** DONE — the Urban Park sign now shows the full title-case weekday above its uppercase month/day line. The weekday follows the sign perspective and the final requested placement.

**Owner-authorized sequence:** The owner authorized the experiment in reverse workflow order: implementation and focused verification, explicit implementation approval, behavior/UI board preparation and approval, evidence documentation, then commit and push. This closeout records that sequence; it does not claim plan or board approval preceded implementation.

**Implementation:** `UrbanParkDateSign` formats the weekday with `EEEE` and preserves title case. The weekday text geometry is centered over the month/day line with a cumulative 9 px left and 11 px down adjustment from the reference position and a 2-degree counterclockwise slope. Selected-instant/local-zone date derivation and accessible date description remain intact.

**Approved boards:** `.codex/concepts/OX-126-urban-park-weekday-refinement/` contains the behavior and UI artwork packages. The owner approved the implementation before boards, then approved the final embedded-capture board package on 2026-12-03. SHA-256 fingerprints are recorded in the OX-126 roadmap entry.

**Verification:** `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` — passed. `python scripts/dev.py run --serial 8AKY0M32X` — build succeeded, app installed and launched on Pixel 3 XL serial `8AKY0M32X`. `git diff --check` — passed.

**Evidence:** `.codex/test-artifacts/195-ox126-weekday-refinement/README.md`; report `docs/reports/ox126-urban-park-weekday-refinement.md`.

**Limits:** Final installed capture shows Thursday / December 3. Before capture shows Saturday / December 5; the captures are not the same selected forecast state. Focused local-date/formatting/geometry tests passed, but daily/hourly scrubbing was not repeated after the final placement. No broad system or accessibility matrix was run.
