# Cycle 199 — OX-128 Urban Park blue location board

**Outcome:** DONE — the selected city and administrative area appear on separate lines on the blue chalkboard sign beneath the lamp-post. Touching an unlettered area of the blue face opens Locations. Date and local time remain on the tower.

**Owner-authorized sequence:** The owner authorized implementation and focused verification before board preparation, approved the implementation, then approved both the behavior and UI artwork boards on 2026-12-07. Evidence and retrospective closeout followed. This record does not imply that plan review or board approval preceded implementation.

**Implementation:** `UrbanParkLocationSign` splits the compact location label into city and first administrative-area lines. `UrbanParkLocationSurface` defines board and text regions in the scene plane. `AtmosphericScene` renders the two lines on the sign and uses the full blue board face as the existing location action target. The local date and clock remain on the tower.

**Approved boards:** `.codex/concepts/OX-128-urban-park-location-blue-board/` contains the owner-approved behavior and UI artwork packages; complete SHA-256 fingerprints are recorded in `docs/ROADMAP.md`.

**Verification:** `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest` — passed (4 tests). `python scripts/dev.py run --serial 8AKY0M32X` — build succeeded, app installed and launched on Pixel 3 XL. A tap within an unlettered part of the board opened Locations; returning restored the same selected Florence forecast. `python scripts/dev.py workflow` — passed with the existing pointer IDLE. `git diff --check` — passed.

**Evidence:** `.codex/test-artifacts/199-urban-park-blue-location-board/README.md` and captures.

**Limits:** Only Florence, AL was exercised on one Pixel 3 XL. Alternate jurisdiction lengths, RTL, TalkBack, and broad system/accessibility acceptance were not checked. The location selector itself was not changed. The existing global roadmap NEXT item remains unchanged.
