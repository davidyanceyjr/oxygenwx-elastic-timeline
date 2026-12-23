# OX-ATM.5 installed evidence closeout — cycle 230

**Gate 2 documentation approved · cycle 230 published**
**Scope:** evidence-only follow-up for the already published OX-ATM.5 implementation. No application source, debug fixture, test, or test source was changed in this cycle.

## Installed build and capture method

- Source: published commit `f1d438949c61e56658dcc992e0e2ba5985026e40`.
- Device: Pixel 3 XL, serial `8AKY0M32X`, Android build fingerprint `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`.
- Debug APK SHA-256: `8e2f8717dc38a333757ac52ba39d2270a9a87f2cffbaec34da1014bb7aa795ec`.
- Existing labeled debug REPLAY datasets were activated through the production catalog and Park rendering path. All states identify `Chicago` and `REPLAY · captured from SIMULATED` in the captured accessibility hierarchy. These are deterministic debug replays, not live provider observations.
- Each original screenshot is paired with its unedited Android accessibility XML and JSON capture sidecar. The hierarchy confirms the selected local time and visible condition/support status. Sidecars bind each capture to the dataset, UTC/local instant, device, source commit, and APK hash.

## Installed states

| State | Replay and selected time | Observed installed result | Raw evidence |
|---|---|---|---|
| Rain | `sg11-rain-ice-typed-v2`, 2026-10-28 09:00 CDT (`2026-10-28T14:00:00Z`) | `RAIN · Rain`, source code 61 “Slight rain”; 25% precipitation chance. | [rain.png](rain.png), [rain-ui.xml](rain-ui.xml), [rain.json](rain.json) |
| Snow | `sg11-snow-mixed-typed-v2`, 2026-10-28 09:00 CDT (`2026-10-28T14:00:00Z`) | `SNOW · Snow`, source code 71 “Slight snowfall”; 25% precipitation chance. | [snow.png](snow.png), [snow-ui.xml](snow-ui.xml), [snow.json](snow.json) |
| Dry tie | `sg4-canonical-gaps-v8`, 2026-10-15 19:30 CDT (`2026-10-16T00:30:00Z`) | Exact 19:00 CLEAR / 20:00 RAIN tie resolves to the earlier source value per fixture; displayed precipitation is 0%. The app also visibly labels its scene condition “Fog”; this is recorded as shown and is not described as clear sky. | [dry.png](dry.png), [dry-ui.xml](dry-ui.xml), [dry.json](dry.json) |
| Unknown midpoint | `sg4-canonical-gaps-v8`, 2026-10-15 11:30 CDT (`2026-10-15T16:30:00Z`) | Fixture removes the 11:00 hourly record. The app reports temperature unavailable and “Condition from 10:00 AM CDT; selected hour unavailable.” The scene shows its fallback Fog label; no precipitation amount is shown. | [unknown.png](unknown.png), [unknown-ui.xml](unknown-ui.xml), [unknown.json](unknown.json) |

The SG4 inspection target is derived from the selected Chicago replay date: the fixture’s fixed 2026-10-28 as-of date and its 14-day historical window place the tested historical day on 2026-10-15. The precise UI selection and displayed support state were checked in the captured hierarchy.

## Source-derived behavior documented on the boards

The published implementation keeps the shared `FirstCityComposition.precipitation` decision. For rain and snow, the Park owns FAR and NEAR fields at distinct depth passes. The FAR pass is at depth 50, between clouds and Middleground; the NEAR pass is at depth 250, after foreground effects and before data-bearing UI at depth 300+. Each field uses bounded analytic marks and a shared cloud-source placement when cloud placements are visible; cloudless source bands remain the approved fallback. The Park precipitation wash is absent. NONE and STORM do not call the Park field renderer. These statements are source-derived; the installed screens show the combined two-depth field and do not display FAR/NEAR labels.

## Verification record

- PASS — `python -B scripts/dev.py build` after the evidence cycle began; build was up to date for the published source.
- PASS — `python -B scripts/dev.py run --serial 8AKY0M32X`; streamed install succeeded and MainActivity launched.
- PASS — four installed screenshots and matching accessibility hierarchies captured from the connected Pixel 3 XL.
- NOT RUN — automated tests in cycle 230, as authorized. Cycle 229 recorded the focused `UrbanParkPrecipitationPolicyTest` run as PASS (3 tests); no test was rerun here.
- The source commit and APK digest above match the already published implementation. This cycle makes documentation/evidence changes only.

## Board package

- [Behavior board](behavior-board.md), with [editable SVG](behavior-board.svg) and [rendered PNG](behavior-board.png).
- [UI-artwork board](ui-artwork-board.md), with [editable SVG](ui-artwork-board.svg) and [rendered PNG](ui-artwork-board.png). Product screenshots in the board are scaled placements of the raw captures; the original files above remain unmodified. FAR/NEAR annotations sit outside product screenshots and identify the combined field only.

The owner approved this Gate 2 package. Gate 3 was approved and published as `0c522297fa0419ee6d80239bb47ae72d85c56dd5` on `origin/main`.
