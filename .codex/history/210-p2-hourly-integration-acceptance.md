# Cycle 210 — P.2.36 fixed hourly integration acceptance

**Date:** 2026-12-13

**Outcome:** INCOMPLETE

**Owner decision:** Approved both acceptance boards on 2026-12-13; authorized tests and the experimental workflow order.

## Results

Installed active-catalog checks passed for hourly entry, single-tap no-op, rightward LTR scrubbing with a stationary axis, stationary hold, and return to daily at the selected time. Fixture/debug checks passed after adding the missing debug application-clock provider: profile entry, DEMO DATA disclosure, fractional hourly selection, external day change while remaining hourly, storm-day selection, directional LTR scrub, and daily navigation. RTL drag direction, reduced-motion settling, narrow width, landscape, larger-font readability, and day/night visual readability were observed on the Pixel 3 XL.

The focused timeline/debug unit command passed. The debug app rebuilt, installed, and started. The complete unit suite reported **339 tests completed, 8 failed, 2 skipped**. The contract command exited 1 on the debug manifest's `DebugLunarPhaseExperimentActivity` entry. The exact commands, test names, logs, device configuration, screenshots, and observations are indexed in `.codex/test-artifacts/210-p2-hourly-integration-acceptance/README.md`.

## Incomplete obligations

The catalog picker crashed in `RecordedCatalogCodec.encode` while `DebugCatalogActivity` prepared its SG.4 gap replay. `sg4GapRecording` names dates 24 and 23 days before the anchor, while `CatalogWindow` starts 14 days before the anchor. This prevents the picker from reaching LIVE, SIMULATED, and REPLAY replacement controls. The failure log is preserved as `debug-catalog-crash.log`.

TalkBack traversal and accessibility action invocation were not established by ADB automation. A DST date was covered by focused geometry tests but not by an installed capture. Source-origin replacement and a complete browser/scale accessibility walk therefore remain unverified. P.2.36 is not marked DONE.

## Changes and retained artifacts

- Debug-only `LocalAppClock` provider added to `DebugForecastActivity`, removing the demonstrated fixture profile startup crash.
- Owner-approved behavior and UI artwork boards plus complete package fingerprints are in the archived plan `210-p2-hourly-integration-acceptance.md`.
- UI board captures are copied under `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/`; unmodified installed originals remain in the evidence directory.
- No provider, catalog-storage, main-view, scene, weather-artwork, or alert behavior was changed.
- The current pointer remains `IDLE`; `docs/ROADMAP.md` was not changed by this experimental record.

## Follow-up

Proposed next work: correct the SG.4 replay fixture's out-of-window dates, then resume the blocked P.2.36 catalog replacement checks and remaining accessibility/DST acceptance. This proposal is not an approved slice or code-change authorization.

## Owner scope update (2026-12-13)

The owner removed TalkBack traversal and accessibility-action invocation from this hourly-timeline roadmap's acceptance scope. The failed/unverified attempt above remains an accurate record of Cycle 210, but it is not a remaining P.2.36 obligation. Cycle 211 corrected the SG.4 replay fixture and verified SIMULATED ↔ REPLAY replacement. Remaining installed acceptance is the full LIVE/SIMULATED/REPLAY replacement matrix and a DST-transition date capture. P.2.36 remains INCOMPLETE pending those checks or an explicit disposition.
