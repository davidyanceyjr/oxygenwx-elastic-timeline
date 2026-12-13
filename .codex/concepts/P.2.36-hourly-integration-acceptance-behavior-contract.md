# P.2.36 behavior and acceptance contract

**Purpose:** Verify the integrated fixed-day hourly timeline on both the active-catalog and fixture/debug surfaces. This is a cross-cutting acceptance slice; it does not introduce a new product interaction or redraw the main view.

## Governing behavior

- Selection remains authoritative. The active catalog uses its selected Instant; the fixture/debug route preserves its fractional selected hour. Date, hourly axis, and selector are projections of that selection.
- The hourly axis is stationary for one local date. Scrubbing moves only the selector. It cannot scroll the date, snap to event symbols, or create minute-resolution weather facts. Markers retain the supported source event time. The terminal midnight is a boundary, not a selectable instant in the displayed day.
- A local day uses its true 23, 24, or 25 elapsed hours. External selection routes can move the hourly display to another date while keeping hourly mode.
- The current-time entry focus follows the P.2.35 owner decision: today on the active catalog uses the current Instant; another touched date maps current local wall time into that date. Fixture entry maps current local wall time to its touched date and keeps fractional selection.
- Hourly single tap and stationary hold do not change mode. Directional drag changes selection toward later local time when moved right in LTR and mirrors in RTL. Hourly double-tap or main-area single tap returns to daily at the exact selection.
- Sticky Now is daily-only, including rendering, docking, hit targets, callbacks, and its block-specific accessibility action. It resumes after daily ownership returns. Independent main-view return-to-now keeps its existing behavior.
- The forecast browser and scale accessibility action use the same selected-time authority. Original forecast facts remain independently selectable. No provider, scene-engine, alert, weather-artwork, or detail-dashboard behavior is part of this acceptance.

## Required acceptance dimensions

Exercise both routes against quiet and changing conditions; missing/unsupported gaps and partial coverage; midnight and DST; LTR and RTL; narrow and landscape viewports; larger fonts; readable bright and dark states; TalkBack; browser and scale actions; reduced motion; interrupted transitions; daily navigation and Sticky Now; and LIVE, SIMULATED, and REPLAY context replacement. For each check retain the actual device/configuration, screenshot or hierarchy, exact interaction/command, observation, and outcome. Unit evidence may support geometry and data contracts but does not replace installed evidence where the slice calls for it.

## Cycle 210 observed disposition

- **Pass:** Installed active-catalog and fixture/debug hourly screens; stationary timeline under selection movement; LTR and RTL directional movement; main-view date change while hourly; hourly-to-daily return; reduced-motion settling; narrow, landscape, and 1.3× font captures. Exact files and selected-time observations are in `.codex/test-artifacts/210-p2-hourly-integration-acceptance/README.md`.
- **Correction applied:** The debug fixture Activity now supplies the same required application clock as the active entry route. The fixture profile opened and ran after reinstall; focused debug and timeline tests passed.
- **Blocked:** Opening the debug catalog picker crashes while building the SG.4 replay because its expected support names dates outside the canonical catalog window. The crash occurs before selecting LIVE, SIMULATED, or REPLAY for replacement. Full details are in `debug-catalog-crash.log`.
- **Unverified:** TalkBack action traversal was not established using ADB input; DST has focused unit coverage but no installed DST-date capture; source replacement was not completed in the installed app; contrast was reviewed only through the captured light/day and dark/night states, not a separate contrast measurement.
- **Verification limits:** The full unit suite reports 339 tests, 8 failures, and 2 skips. `scripts/dev.py contract` fails on the untracked debug manifest entry for `DebugLunarPhaseExperimentActivity`. Exact outputs and failure names are in the evidence README and logs.

**Outcome:** P.2.36 remains incomplete. Do not mark it DONE until the bounded replay-fixture blocker is corrected, the unmet installed/accessibility checks are performed, and the applicable verification results are dispositioned.
