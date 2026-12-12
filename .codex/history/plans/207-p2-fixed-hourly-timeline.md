# Experimental cycle record — 207-p2-fixed-hourly-timeline

State: CLOSED — owner-authorized experimental sequence

Roadmap item: P.2.30

Prior workflow pointer: `.codex/current.md` was `IDLE`; no standard plan was activated.

## Objective and scope

Replace the moving hourly tape on active-catalog and fixture/debug timelines with a stationary, full-width axis for one selected local date. Preserve daily navigation, artwork, tap travel, and existing selection behavior. Use actual 23-, 24-, or 25-hour local-day spans with an exclusive terminal midnight. Derive date and selector position from the existing catalog `Instant` or fixture fractional hour. Show only supported mapped weather-condition changes at their source times. Make the active-catalog Sticky Now block daily-only. Keep provider, scene engine, main-view, alert, and detailed weather display behavior outside scope.

Dependencies named by the owner: P.2.17, P.2.18, P.2.22, P.2.28, P.2.29, and TL-01f.

## Experimental sequence authorization

The owner explicitly authorized implementation and verification before preparing the behavior and UI boards, then requested documentation, commit, and push. This sequence intentionally reversed the regular board-before-implementation order. No pre-implementation board approval, standard plan review, or cycle activation is claimed. The resulting boards document the implemented behavior and installed states; they are retained as an as-built review package.

The proposed entry defaults were implemented as directed: 7:00 AM on the touched date; clamp inside a partially covered touched date with an adjustment cue; for a wholly out-of-window date use the earliest covered 7:00 AM, falling back to the earliest selectable instant if no covered date contains 7:00 AM. A date inside the catalog horizon remains enterable even when its facts are missing.

## Implementation and output

- Added `FixedLocalDayAxis.kt` for catalog date-axis projection, exclusive boundary selection, DST-aware ticks, fixture fractional mapping, entry resolution, and mapped event changes.
- Updated `CatalogTimelinePresentation.kt`, `CatalogTimeLabScreen.kt`, and `ElasticForecastTimeline.kt` for fixed hourly axes, selector-only scrubbing, source-time event markers, daily-only Sticky Now, and preserved fixture selection authority.
- Added `FixedLocalDayAxisTest.kt` for 23/25-hour dates, repeated fall-back ticks, exclusive terminal midnight, support clamping, fixture fractions, entry fallbacks, and marker change semantics.
- Updated `docs/SPECIFICATION.md`, `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`, and the P.2.30 record in `docs/ROADMAP.md`. The exact authority patch is retained in `.codex/test-artifacts/207-p2-fixed-hourly-timeline/specification-diff.patch`.
- Captured the pre-implementation daily state and installed active-catalog and fixture/debug behavior under `.codex/test-artifacts/207-p2-fixed-hourly-timeline/`.
- Prepared and displayed the behavior board and UI artwork board after implementation. File fingerprints below identify the as-built package; they are not approval fingerprints.

## Boards and artifact fingerprints

| Artifact | SHA-256 |
|---|---|
| `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.dot` | `34aa8c8680cacc0e28ed97f3ca1a94921ce4e01cbf74559a132a1a2cd48ff21f` |
| `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.svg` | `f80117d28be65f6eed2e56c3d91c04be4cfc72b343656336ac1f002193947c3d` |
| `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.png` | `723eca7e5f6415be7045883827bcecc79dbbd9ea067662e37fba6c07f6f700fb` |
| `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-contract.md` | `8911f97767de969c8b588ba6b2ac101cdd576360a02937dfd6dee33330917c1c` |
| `.codex/concepts/P.2.30-fixed-hourly-timeline-ui-artwork-board.svg` | `2e72975e7c596a79faa6da7d280ea12bd49ea2f593da901a6bd839f0ab0fd18b` |
| `.codex/concepts/P.2.30-fixed-hourly-timeline-ui-artwork-board.png` | `f19d0c7ceed14041aa6c200800dbd7f1c064f4c09244d8710466310cfd303c7f` |

## Verification and limitations

- Focused unit tests passed: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest --tests com.oxygen.weather.timeline.presentation.InstantTimeAxisTest --tests com.oxygen.weather.timeline.presentation.ElasticTimeAxisTest` (`BUILD SUCCESSFUL in 10s`).
- `python scripts/dev.py run --serial 8AKY0M32X` passed build, install, and launch (`BUILD SUCCESSFUL in 5s`, `Success`).
- Installed Pixel 3 XL checks covered daily entry at 7:00 AM, rightward later-time scrubbing with fixed ticks and event markers, hourly single-tap no-op, hourly double-tap return, exact-time main-area return, the Urban Park location action, fixture/debug fractional scrubbing, and Sticky Now restoration. A 1.2-second stationary hold at 7:00 AM left the mode and selection unchanged on both surfaces; both full-size before/after screenshot pairs had zero changed pixels.
- `python scripts/dev.py workflow`: `Workflow scaffold: OK`; `.codex/current.md` remains `IDLE` because this experiment did not activate the standard cycle tracker.
- `git diff --cached --check` and `git diff --check`: both passed after all P.2.30 artifacts were staged and immediately before commit.
- `python scripts/dev.py contract`: failed on the shared worktree's debug manifest allowlist assertion for `.data.debug.DebugLunarPhaseExperimentActivity` in `app/src/debug/AndroidManifest.xml`, part of unrelated OX-LUN.6 work.
- Earlier full run `python scripts/dev.py test`: 332 tests, 8 failed, 2 skipped. Failures were outside P.2.30: `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogSourceTest` (1056 expected, 672 received), `ScenePackResourceValidatorTest` (`OX91_PACK_BASELINE_ARTIFACT` absent), and five `SharedSceneWeatherDecisionTest` cases (dates outside the 28-day window). The full suite was not repeated after the final Urban Park main-area tap hook; focused axis tests and build/install were repeated.
- No installed DST capture, RTL, TalkBack, font-scale, broad system/environment matrix, or cross-cutting system acceptance is claimed. These boundaries match the slice scope.

## Closeout evidence

Primary evidence index: `.codex/test-artifacts/207-p2-fixed-hourly-timeline/README.md`. Closeout: `.codex/history/207-p2-fixed-hourly-timeline.md`.
