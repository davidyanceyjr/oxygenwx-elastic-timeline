# Cycle 201 — OX-130 POP readability on the Urban Park sign

**Outcome:** DONE — the optional POP line is substantially larger and centered within the sign's upper foreground face. It stays inside the face and follows the scene projection. Missing population still omits the line; the existing “Welcome To,” city, and state text remain in place.

**Owner-authorized sequence:** The owner authorized the experimental reverse workflow. Implementation and focused verification preceded board preparation. The owner approved the implementation, then approved the behavior and UI artwork boards before this evidence closeout. The workflow pointer remains IDLE; this retrospective record does not claim a standard pre-implementation plan or board gate.

**Implementation:** Expanded the population face and centered projected text region in `UrbanParkLocationSurface`; increased POP typography to 32/18 source-pixel max/min with `.82` horizontal glyph scaling in `AtmosphericScene`; extended focused geometry coverage for center, face bounds, width, and perspective slope. No population source, storage, or selection behavior changed.

**Approved boards:** `.codex/concepts/EXP-2026-12-pop-readability/`; package fingerprints are recorded in `docs/ROADMAP.md` under OX-130.

**Verification:** `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --console=plain` passed (6 tests). `python scripts/dev.py run --serial 8AKY0M32X` built, installed, and launched. After force-stop/relaunch, the Pixel 3 XL showed the larger centered Chicago `POP: 2664452`; before/after captures and the focused XML are in `.codex/test-artifacts/201-ox130-pop-readability/`. `git diff --check` passed.

**Limits:** One Pixel 3 XL and one location were used. No installed absent-population state, broad app/system matrix, RTL, or TalkBack check was run. No data, persistence, selection flow, forecast, weather fact, date/time, or other theme changes were included.

**Evidence:** `.codex/test-artifacts/201-ox130-pop-readability/README.md`; archived plan `.codex/history/plans/201-ox130-pop-readability.md`.

**Workflow state:** `.codex/current.md` remains IDLE. OX-129 remains DONE and unchanged.
