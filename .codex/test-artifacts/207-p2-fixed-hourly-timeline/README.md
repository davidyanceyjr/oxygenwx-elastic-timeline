# Cycle 207 — P.2.30 fixed hourly timeline

## Outcome

The active-catalog and fixture/debug timeline surfaces now use a stationary hourly axis for one selected local date. The date and selector position derive from the existing selected-time authority. A rightward LTR scrub advances later time while the date heading, ticks, and weather-event markers remain fixed. The catalog main-area return tap collapses hourly mode at the exact selected instant, including on Urban Park; the painted location sign remains an independent action. Sticky Now appears only in daily mode.

The active-catalog pre-implementation capture shows the daily timeline and Sticky Now presentation:

- [Pre-implementation daily reference](pre-daily.jpg)
- [Full-resolution pre-implementation capture](before-daily.png)
- [Catalog hourly entry at 7:00 AM](catalog-hourly-entry.jpg)
- [Catalog dense-event hourly scrub at 3:28 PM](catalog-hourly-dense.jpg)
- [Hourly timeline single-tap no-op](catalog-hourly-single-tap.jpg)
- [Catalog daily return at 3:28 PM](catalog-daily-return.jpg)
- [Urban Park location action remains available during hourly mode](catalog-location-action-hourly.jpg)
- [Fixture/debug hourly scrub at 4:00 PM](fixture-hourly.jpg)
- [Fixture/debug main-area return at 4:00 PM](fixture-daily-return.jpg)
- [Catalog stationary-hold capture before](catalog-hold-before.jpg) and [after](catalog-hold-after.jpg)
- [Fixture/debug stationary-hold capture before](fixture-hold-before.jpg) and [after](fixture-hold-after.jpg)

Full-resolution device captures were taken with `python scripts/dev.py screenshot --serial 8AKY0M32X` and remain in this ignored local evidence directory. The linked 720-pixel-wide JPEG copies are versioned for compact review; the pre-implementation and primary hourly states are also embedded in the UI board. The two stationary-hold comparisons are identical at full resolution. There is no installed DST capture.

## Installed checks

Device: Pixel 3 XL (`8AKY0M32X`, 1440×2960, 560 dpi), America/Chicago active catalog; fixture/debug used `RAIN_3_DAY`.

- Daily double-tap on Friday entered catalog hourly mode at 7:00 AM local. The date header and axis filled the timeline width; existing weather symbols appeared at their source-time changes.
- A rightward scrub moved the catalog selector from 7:00 AM to 3:28 PM while the tick axis and dense event markers stayed stationary. The main forecast followed the selected instant.
- One hourly timeline tap left the 7:00 AM selection and mode unchanged. Hourly double-tap returned to daily at 7:00 AM with the daily Sticky Now block restored.
- A main-area single tap returned the active-catalog Urban Park surface to daily at the exact selected 3:28 PM. The location sign still opened Locations when tapped during hourly mode.
- On the fixture/debug route, daily double-tap entered Saturday at 7:00 AM; rightward scrub moved the existing fractional selection to the 4:00 PM source-sample cue; main-area single tap returned to daily with 4:00 PM retained.
- A 1.2-second stationary hold at the timeline in hourly mode left the selected 7:00 AM and hourly mode unchanged on both catalog and fixture/debug surfaces. Each before/after full-resolution pair compared with `magick compare -metric AE <before.png> <after.png> null:` returned `0 (0)` changed pixels. Compact pairs are linked above.
- No hourly capture shows a Sticky Now fill. Source inspection confirms the Return to now custom action is added only in daily mode. No TalkBack/system acceptance is claimed.

## Verification

Passed after the final source changes:

```text
./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest --tests com.oxygen.weather.timeline.presentation.InstantTimeAxisTest --tests com.oxygen.weather.timeline.presentation.ElasticTimeAxisTest
BUILD SUCCESSFUL in 10s
```

```text
python scripts/dev.py run --serial 8AKY0M32X
BUILD SUCCESSFUL in 5s
Performing Streamed Install
Success
Starting: Intent { cmp=com.oxygen.weather.timeline/.MainActivity }
```

`python scripts/dev.py workflow` reported `Workflow scaffold: OK` while `.codex/current.md` remained `IDLE`. `git diff --check` passed. `python scripts/dev.py contract` failed on the existing debug manifest allowlist assertion for `.data.debug.DebugLunarPhaseExperimentActivity` at `app/src/debug/AndroidManifest.xml`; this activity belongs to unrelated OX-LUN.6 work in the shared worktree.

The full suite was run earlier in this experimental cycle with `python scripts/dev.py test`: 332 tests, 8 failed, and 2 skipped. Failures were outside this slice: `DebugOx05AstronomySidecarTest` assertion; `OpenMeteoCatalogSourceTest` expected 1056 but received 672; `ScenePackResourceValidatorTest` missing `OX91_PACK_BASELINE_ARTIFACT`; and five `SharedSceneWeatherDecisionTest` cases rejected dates outside their 28-day window. These are in unrelated existing OX/Open-Meteo/scene-pack work. The full suite was not rerun after the final Urban Park main-area tap hook; the final focused axis tests and device build/install were rerun.

DST, terminal-midnight, catalog support clamp, fixture fraction, event-change, and 7 AM entry/fallback coverage is in `FixedLocalDayAxisTest`. It verifies spring 23-hour and fall 25-hour dates, repeated fall-back ticks, the exclusive terminal boundary, partial-date clamp, earliest in-catalog 7 AM fallback, and missing-symbol marker behavior. No TalkBack, RTL, font-scale, or broad system/environment matrix was run.

## Boards and specifications

- Behavior: `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.dot`, `.svg`, `.png`, and `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-contract.md`.
- UI artwork: `.codex/concepts/P.2.30-fixed-hourly-timeline-ui-artwork-board.svg` and `.png`.
- Authority updates: `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`.
- Retained specification patch: `specification-diff.patch`.
- Roadmap outcome: `docs/ROADMAP.md`.

These boards were created after implementation and installed review as directed by the owner-authorized experimental sequence. They describe the implemented behavior and visible states; no pre-implementation board approval is claimed.
