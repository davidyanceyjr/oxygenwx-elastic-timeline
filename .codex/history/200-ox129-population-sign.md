# Cycle 200 — OX-129 selected-location population on the Urban Park sign

**Outcome:** DONE — optional Open-Meteo population now follows the selected location through saved-location persistence and appears above “Welcome To” on the Urban Park sign. The label follows the sign's foreground perspective plane; absent population leaves the line out.

**Owner-authorized sequence:** Implementation and focused verification preceded board preparation. The owner approved the implementation before board creation and approved the behavior and UI artwork package before evidence closeout. This was the authorized experimental sequence and does not imply pre-implementation plan or board approval.

**Implementation:** Added nullable population to `PlaceSearchCandidate` and the Open-Meteo parser, nullable Room storage with v3-to-v4 migration, selected-location propagation, and conditional sign text painted on its projected foreground geometry. Existing saved locations load with population absent. Selection, forecast selection, weather facts, date/time, and other themes were not changed.

**Approved boards:** `.codex/concepts/EXP-2026-12-population-sign-*`; package file fingerprints are recorded in `docs/ROADMAP.md` under OX-129 and in the archived plan.

**Verification:** The four focused unit-test classes passed (43 tests); focused Room instrumentation passed (11 tests) on Pixel 3 XL / Android 12. `python scripts/dev.py run --serial 8AKY0M32X` built, installed, and launched. Device selection changed the sign from Florence `POP: 40026` to Chicago `POP: 2664452`, then back to Florence `POP: 40026`. `python scripts/dev.py workflow` passed with the existing pointer IDLE. `git diff --check` passed. Details and retained XML/captures: `.codex/test-artifacts/200-ox129-population-sign/README.md`.

**Limits:** One Pixel 3 XL and two U.S. locations were exercised. Population-absent rendering and legacy null persistence were covered in focused tests, but a separate installed no-population location was not checked. No broad app/system/accessibility matrix was run.

**Evidence:** `.codex/test-artifacts/200-ox129-population-sign/README.md`; archived plan `.codex/history/plans/200-ox129-population-sign.md`.

**Workflow state:** `.codex/current.md` remains `IDLE`; no prior open cycle or roadmap NEXT status was replaced.
