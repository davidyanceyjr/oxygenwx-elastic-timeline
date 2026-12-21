# OX-LS.7 production lighting integration

Cycle `223-oxls7-production-lighting-integration` · Date 2026-12-20 · Baseline `71b4989a95167a93d932ca3cdd414ce09ff25fe1`

## Implemented outcome

The Park production path removes the legacy city-glow and full-viewport `NIGHT_FALLOFF` operations, retains selected-time grades and accepted lighting contracts, and draws precipitation before the date sign, location inscription, and mural reader. First City and retained non-Park seams are unchanged. The source-derived [contribution inventory](contribution-inventory.md) and [scene-core boundary review](common-api-boundary.md) document the final pass order and API boundary.

Gate 1 is approved for the exact plan revision SHA-256 `0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2`. The owner excluded device and performance testing. The candidate debug build and three individually filtered focused test classes passed. The owner approved the complete behavior and UI-artwork documentation package on 2026-12-20, bound to package SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`. The owner approved publication candidate `ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252`; commit `e7db9b7a79a71f860d11c592068b5f5547bccc4e` is verified on `origin/main`.

## Build and source verification

- Candidate `./gradlew :app:assembleDebug` — **PASS**. APK SHA-256 `6f1bb6daa5f6340793b50c13fdd4e8378570018db39712fe9717ee48f53cca54`.
- Baseline `./gradlew :app:assembleDebug` at published revision `71b4989a95167a93d932ca3cdd414ce09ff25fe1` — **PASS**. APK SHA-256 `f77d12caead9cb0a8a26adad1e0c36629214f3a1ff0b60e532f75d551f8e0aaf`.
- `git diff --check` — **PASS**.
- Source search for `NIGHT_FALLOFF`, `drawUrbanParkCityGlow`, and `drawUrbanParkNightFalloff` under `app/src/main/java/com/oxygen/weather/timeline` — **PASS**, no remaining references.
- Common scene-core API and dependency review — **PASS**; see [common-api-boundary.md](common-api-boundary.md).

## Slice-focused unit tests

Each class was run separately with this command template (the final class filter changed for each invocation):

```text
./gradlew --no-daemon --no-configuration-cache --no-build-cache -Pksp.incremental=false -Pkotlin.incremental=false :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.<Class>
```

- `UrbanParkLocationSignTest` — **PASS**, 5 tests.
- `FirstCityThemeTest` — **PASS**, 10 tests.
- `FirstCityThemeSolarPathTest` — **PASS**, 4 tests.

Total: 19 tests in three class-filtered runs. No system-wide test task was selected. These focused tests are the only automated test results required by this slice.

## Existing installed pairs used for qualitative documentation

All six originals are full-resolution Pixel 3 XL debug screenshots captured at exact matching selected instants. Their accessibility hierarchies and metadata are retained beside them.

| State | Baseline | Candidate | Observation |
|---|---|---|---|
| Clear daylight · Phoenix · Dec 18 2026, 10:07:55 AM MST | [PNG](clear-day-baseline.png) · [metadata](clear-day-baseline-metadata.json) · [UI](clear-day-baseline-ui.xml) | [PNG](clear-day-candidate.png) · [metadata](clear-day-candidate-metadata.json) · [UI](clear-day-candidate-ui.xml) | Nearly identical appearance; painted data readable. |
| Cloudy daylight · Chicago · Dec 17 2026, 10:19:01 AM CST | [PNG](cloudy-day-baseline.png) · [metadata](cloudy-day-baseline-metadata.json) · [UI](cloudy-day-baseline-ui.xml) | [PNG](cloudy-day-candidate.png) · [metadata](cloudy-day-candidate-metadata.json) · [UI](cloudy-day-candidate-ui.xml) | Overall scene remains near baseline; cloud, precipitation, and painted data remain visible. |
| Bright Moon · Phoenix · Dec 17 2026, 7:02:13 PM MST | [PNG](bright-moon-baseline.png) · [metadata](bright-moon-baseline-metadata.json) · [UI](bright-moon-baseline-ui.xml) | [PNG](bright-moon-candidate.png) · [metadata](bright-moon-candidate-metadata.json) · [UI](bright-moon-candidate-ui.xml) | Candidate is brighter overall and remains visibly nocturnal; lamp and painted data remain visible. |

The [UI artwork board](../../concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.png) contains downscaled full-frame previews embedded from these originals. It does not crop or retouch them. The [behavior board](../../concepts/OX-LS.7-production-lighting-integration/behavior-board.png) summarizes the actual source order and dispositions. Image comparisons are qualitative evidence, not scene-only metrics or performance results. The inherited OX-LS.6 limit remains: a natural caster silhouette is not clearly distinguishable at full-screen scale.

## Environment recovery and test fix

An unexpected power-off during the earlier build left four 17-byte Gradle transform-cache lock files with a zero protocol header. They were preserved under `/home/opsman/.gradle/oxls7-gradle-lock-recovery-2026-12-20-les0_k16/`, and Gradle recreated valid locks after one idle daemon was stopped with `./gradlew --stop`. The stale `CITYSCAPE_TEXT_COLOR` test assertion was updated to check the current `DAY_TEXT_COLOR` and `NIGHT_TEXT_COLOR` constants. Full command history and outcomes are in [implementation-status.md](implementation-status.md).

No device interaction or performance work is outstanding: those activities are explicitly excluded by the approved plan. Gate 2 approval and Gate 3 publication are recorded; OX-LS.7 is closed.
