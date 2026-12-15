# P.2.36 fixed hourly integration acceptance

**Cycle:** 210 (`210-p2-hourly-integration-acceptance`)

**Date:** 2026-12-13

**Device:** Pixel 3 XL (`8AKY0M32X`), Android, 1440×2960 physical display, density 560, `America/Chicago`

**Outcome:** **INCOMPLETE**. The active and fixture hourly interactions exercised here passed, but source-replacement checks were blocked before they could run. P.2.36 is not marked DONE. The owner later excluded TalkBack traversal and accessibility-action invocation from this roadmap's acceptance; the recorded attempt below is retained as historical evidence, not an open requirement.

## Scope and owner decisions

This experimental acceptance run covers the active-catalog and fixture/debug hourly surfaces after P.2.30, P.2.32, and P.2.35. The owner authorized the experimental order, implementation, and testing; the owner approved both P.2.36 boards on 2026-12-13. The current `.codex/current.md` pointer remains `IDLE`; no standard cycle activation was performed.

The retained product contract uses the current local time for daily double-tap entry, retains the selected `Instant` or fixture fractional hour as authority, keeps the hourly date axis stationary, follows external selection to another date, mirrors drag direction in RTL, gates timeline taps/drags during transitions, and keeps Sticky Now daily-only through hourly entry and exit. P.2.35 evidence remains the source for transition retargeting, hourly continuity through a catalog context replacement, and Sticky Now lifecycle details.

## Changes made for acceptance

`app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugForecastActivity.kt` now supplies `LocalAppClock` in the fixture Activity, matching the active-catalog route. Before the change, selecting a profile crashed with `IllegalStateException: App clock was not supplied` at `TimeLabScreen.kt:508`. The captured pre-fix trace is `debug-forecast-crash.log`. After rebuild and reinstall, the profile opened and the fixture hourly interactions below ran. The fix is debug-entry setup only; it does not change the selected-time or main-view behavior.

The debug catalog picker revealed a separate blocker described below. It remains unfixed in this acceptance slice.

## Installed interaction results

| Area | Result | Evidence and observation |
| --- | --- | --- |
| Active-catalog baseline and hourly entry | Pass | `active-catalog-baseline.png/xml`, `active-hourly-ltr.png/xml`; Sunday, Dec 13 selected at 9:21 AM in the captured hourly state. |
| Active hourly single tap | Pass | `active-hourly-single-tap.png/xml`; selected time remains unchanged. |
| Active hourly LTR drag | Pass | `active-hourly-drag-right.png/xml`; selection moves from 9:21 AM to 2:15 PM while date, ticks, and markers remain stationary. |
| Active stationary hold | Pass | `active-hourly-stationary-hold.png`; hold does not change mode. |
| Active hourly double-tap return | Pass | `active-daily-after-hourly-double-tap.png/xml`; daily view returns with 2:15 PM selected. |
| Active main-area single-tap return | Pass | `active-daily-after-main-tap.png/xml`; daily view returns with 9:23 AM selected. |
| Fixture profile entry | Pass after debug clock fix | `fixture-storm-daily-after-fix.png/xml`; profile opens with `DEMO DATA` disclosure. `fixture-profile-picker.png/xml` records the picker. The earlier failed capture `fixture-storm-daily.png` is not used as passing evidence. |
| Fixture hourly fraction and external date selection | Pass | `fixture-storm-hourly.png/xml`, `fixture-hourly-next-day.png/xml`, and `fixture-hourly-storm-day.png/xml`; main-view date selection changes the hourly date while hourly mode remains active. The displayed fixture selection retains fractional time. |
| Fixture storm-day LTR drag | Pass | `fixture-hourly-storm-drag.png/xml`; selection moves from 9:27 AM to 11:49 AM and remains on Tue, Oct 6. |
| Fixture daily return/navigation | Pass with disclosure | `fixture-daily-after-hourly-double-tap.png/xml` and `fixture-daily-next-day.png/xml`. The daily view uses its existing representative-noon summary, so that screen alone is not evidence of the retained fractional selector value. |
| RTL chronology and drag | Pass for observed gestures | `fixture-rtl-pseudolocale-active.png/xml`, `fixture-rtl-hourly.xml`, `fixture-rtl-after-drag.xml`; a physical rightward drag moves selection earlier (9:40 AM to 6:45 AM), as expected in RTL. `fixture-rtl-storm-night-late.png/xml` shows readable storm-night content at 9:40 PM. |
| Narrow, landscape, and larger font | Pass for visible fit/readability | `fixture-narrow-rtl-hourly.png/xml` at 1080×2960 effective size; `fixture-landscape-rtl-hourly.png/xml`; `fixture-fontscale-rtl-hourly-entered.png/xml` at font scale 1.3. |
| Reduced motion | Pass for direct settling | `fixture-reduced-motion-daily.png`, `fixture-reduced-motion-hourly.png/xml`, captured with animator duration scale 0.0. P.2.35 has additional transition-level reduced-motion evidence. |
| Day/night readability | Qualitative observation only | Daytime active/fixture screenshots and `fixture-rtl-storm-night-late.png` are readable at the captured sizes. No formal contrast ratio measurement was made. |
| TalkBack | Excluded from roadmap acceptance by owner direction | The historical attempt is preserved: TalkBack was enabled and its tutorial completed; `fixture-talkback-finished.png`, `fixture-talkback-hourly-focus.png/xml`, `fixture-talkback-next-focus.png`, and `talkback-welcome.xml` are retained. ADB synthetic touch did not establish TalkBack focus traversal or action invocation. TalkBack was disabled afterward. |
| Browser / scale accessibility actions | Not tested; excluded from TalkBack verification scope | Existing semantics are visible in the hierarchy. TalkBack traversal/action invocation is outside this roadmap's acceptance. |
| DST installed date | Not run | Focused `FixedLocalDayAxisTest` passed, including local day-boundary geometry; no installed 23-hour or 25-hour date was forced on the device. |
| Marker source-time and independent fact selection | Partial | Focused projection tests passed and prior P.2.32 evidence remains available in cycle 208. This run did not separately record a source-event-to-marker timestamp trace or a TalkBack/browser selection walk. |
| LIVE / SIMULATED / REPLAY replacement | Blocked in installed flow | The debug catalog picker crashes during automatic SG.4 replay preparation before a source can be selected. Prior P.2.35 evidence covers hourly continuity during a location/catalog-context replacement, but it does not complete this source-origin matrix. |

## Debug catalog blocker

After opening the in-app `#DEBUG` session and choosing the catalog picker, the installed app crashed in `RecordedCatalogCodec.encode` (`RecordedCatalog.kt:89`) while `DebugCatalogActivity.reloadLocations` prepared the SG.4 gap replay. The trace is in `debug-catalog-crash.log`. The call path is `prepareSg4GapReplay` → `sg4GapRecording` → `CatalogDatasetStorage.save`.

The fixture helper names `anchor.minusDays(24)` and `anchor.minusDays(23)` in daily summaries and support, while `CatalogWindow` begins at `anchor.minusDays(14)`. Its generated recording therefore fails the required canonical-window validation before the picker can expose LIVE, SIMULATED, or REPLAY choices. This is a reproducible debug-fixture defect, not evidence of a production hourly-axis failure. It is a bounded follow-up before the blocked source-replacement checks can be resumed.

## Verification commands

Focused timeline/debug unit checks after the debug clock fix:

```text
./gradlew :app:testDebugUnitTest \
  --tests 'com.oxygen.weather.timeline.data.debug.DebugForecastProfilesTest' \
  --tests 'com.oxygen.weather.timeline.data.debug.DebugFixtureCatalogAdapterTest' \
  --tests 'com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest' \
  --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest' \
  --tests 'com.oxygen.weather.timeline.presentation.TimelineModeTransitionTest' \
  --tests 'com.oxygen.weather.timeline.presentation.TimelineTapMotionTest'
```

Result: `BUILD SUCCESSFUL`; log `focused-acceptance-tests.log`.

```text
python3 scripts/dev.py run --serial 8AKY0M32X
```

Result: `BUILD SUCCESSFUL`, streamed install `Success`, activity started; log `device-run-after-fix.log`.

```text
python3 scripts/dev.py test
```

Result: **339 tests completed, 8 failed, 2 skipped**; log `unit-tests.log`. Failures reported:

- `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states` — assertion at line 57.
- `OpenMeteoCatalogSourceTest.captured response is published as partial catalog` — assertion at line 32.
- `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity` — assertion at line 389; the required `OX91_PACK_BASELINE_ARTIFACT` environment value was not supplied.
- Five `SharedSceneWeatherDecisionTest` cases — `INVALID_EXPECTED_SUPPORT`; their trace points to the out-of-window SG.4 fixture dates described above.

These failures do not establish a regression in the fixed hourly axis. The SG.4 fixture failure does block this slice's installed replay-source replacement check.

```text
python3 scripts/dev.py contract
```

Result: exit 1. `contract-rerun.log` records the assertion that `.data.debug.DebugLunarPhaseExperimentActivity` in `app/src/debug/AndroidManifest.xml` is not in the allowed activity set. This is outside the hourly timeline scope.

`python3 scripts/dev.py workflow` reported `Workflow scaffold: OK` with state `IDLE` before this experimental record. `git diff --check` and a final workflow check are recorded at closeout.

## Device settings restored

After the matrix, the device was returned to physical 1440×2960 at density 560; `font_scale=1.0`; `animator_duration_scale=1.0`; locale list `en-US,ar-XB` with `en-US` current; forced RTL off; auto-rotation on with user rotation 0; and no enabled accessibility service. Temporary RTL, narrow viewport, landscape, larger-font, reduced-motion, and TalkBack settings were restored.

## Boards and outcome

- Behavior board: `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-board.dot` with SVG and PNG renders, plus `P.2.36-hourly-integration-acceptance-behavior-contract.md`.
- UI artwork board: `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-artwork-board.svg` and PNG render, with original installed captures under `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/`.
- The owner approved both boards on 2026-12-13. The rendered boards were also opened on the shared `DISPLAY=:0` with `feh` for inspection.
- Earlier hourly transition/context evidence is in `.codex/test-artifacts/209-p2-fixed-day-transition/README.md`; prior event projection evidence is in cycle 208.

**Terminal disposition:** INCOMPLETE. Keep the demonstrated active and fixture interaction passes. At the time of this run, the replay-fixture defect blocked the installed source-replacement matrix and no installed DST date was captured. The owner subsequently excluded TalkBack traversal and accessibility-action invocation from P.2.36; those unverified results are not exit obligations. Cycle 211 corrected the replay fixture and verified SIMULATED ↔ REPLAY replacement. Remaining P.2.36 installed acceptance is completion of the LIVE/SIMULATED/REPLAY matrix and a DST-transition date capture, or an explicit owner disposition.
