# Retrospective plan — Cycle 205 / WX.31

**State:** Closed — DONE
**Slice ID:** WX.31
**Cycle ID:** 205-wx31-catalog-horizon-28d
**Objective:** Reduce the canonical location-scoped catalog from 44 dates to 28 dates (14 historical, 14 forecast), retaining supported coverage and accumulation semantics.
**Dependencies:** WX.15, WX.16, WX.20, WX.25, WX.26 (all complete).

## Scope and exit

Change the shared catalog window, Open-Meteo request/mapping, deterministic SIMULATED product, legacy-recording decode boundary, current LIVE dataset identity, relevant debug-authored catalog fixtures, and the controlling date-window documentation. Keep the horizon D−14 through D+13, anchored to `asOf` in the location timezone. Preserve D+14 solely as the precipitation accumulation boundary tail. Exit requires focused tests of the window, source/request/mapping, replay trimming, persistence and activation identity to pass, the approved board package to be recorded, and the exact results to be archived.

No scene redesign, timeline interaction change, broad system/accessibility matrix, app build, installed acceptance, or screen capture is in scope.

## Board gate and owner decisions

The owner authorized an experimental implementation-before-boards sequence. The implementation and focused verification were completed first. On 2026-12-10 the owner approved the implementation and then explicitly approved both behavior and UI artwork boards. Complete artifact fingerprints, exact verification, limits, and closeout are in `.codex/history/205-wx31-catalog-horizon-28d.md`.

## Verification

`./gradlew :app:testDebugUnitTest` with the nine class selectors recorded in `.codex/test-artifacts/205-wx31-catalog-horizon-28d/README.md`: BUILD SUCCESSFUL; 94 tests, 1 skipped, 0 failures. No broad/full-suite/device verification claimed.
