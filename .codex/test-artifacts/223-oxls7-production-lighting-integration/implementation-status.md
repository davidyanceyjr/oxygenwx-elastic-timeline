# OX-LS.7 implementation status

Date: 2026-12-20  
Cycle: `223-oxls7-production-lighting-integration`  
Baseline revision: `71b4989a95167a93d932ca3cdd414ce09ff25fe1`  
Owner-approved Gate 1 revision SHA-256: `0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2`

## Implemented source changes

- Removed the legacy Park city-glow pass. Its source comment said it awaited OX-LS.5 review; OX-LS.5 supplies accepted local air glow, bulbs, and receiver pools.
- Removed the full-viewport Park `NIGHT_FALLOFF` pass. Selected-time plate grades remain active on all three authored planes; sky and celestial effects remain in their existing passes.
- Moved Park precipitation before the date, location/readout, and mural data passes so painted surfaces draw above precipitation wash and particles.
- Left First City, OX-LS.1–6 lighting/shadow/emitter logic, OX-LUN.10 Moon-local sky fill, cloud and celestial rendering, and scene-core source unchanged.

The final source-derived contributions and pass order are in [contribution-inventory.md](contribution-inventory.md). The neutral shared boundary is recorded in [common-api-boundary.md](common-api-boundary.md).

## Commands and actual results

- Candidate `./gradlew :app:assembleDebug` — **PASS** (57 actionable tasks; 5 executed, 52 up-to-date). Candidate APK SHA-256: `6f1bb6daa5f6340793b50c13fdd4e8378570018db39712fe9717ee48f53cca54`.
- Baseline `./gradlew :app:assembleDebug` in a temporary worktree at `71b4989a95167a93d932ca3cdd414ce09ff25fe1` — **PASS**. Baseline APK SHA-256: `f77d12caead9cb0a8a26adad1e0c36629214f3a1ff0b60e532f75d551f8e0aaf`.
- `git diff --check` — **PASS**.
- `rg -n "NIGHT_FALLOFF|drawUrbanParkCityGlow|drawUrbanParkNightFalloff" app/src/main/java/com/oxygen/weather/timeline` — **PASS**, no remaining references.
- Focused unit classes, each run individually with a Gradle test-class filter — **PASS**: `UrbanParkLocationSignTest` (5 tests), `FirstCityThemeTest` (10), `FirstCityThemeSolarPathTest` (4). Total: 19 tests; no system-wide test task was selected.

The actual three filtered test invocations were:

```text
./gradlew --no-daemon --no-configuration-cache --no-build-cache -Pksp.incremental=false -Pkotlin.incremental=false :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest
./gradlew --no-daemon --no-configuration-cache --no-build-cache -Pksp.incremental=false -Pkotlin.incremental=false :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest
./gradlew --no-daemon --no-configuration-cache --no-build-cache -Pksp.incremental=false -Pkotlin.incremental=false :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest
```

## Existing installed evidence

The three exact-anchor baseline/candidate pairs are retained as qualitative UI documentation evidence: Phoenix clear day (Dec 18, 10:07:55 AM MST), Chicago cloudy day (Dec 17, 10:19:01 AM CST), and Phoenix bright Moon (Dec 17, 7:02:13 PM MST). Their metadata and accessibility hierarchies confirm matched selected instants, location, and available condition facts. Visual comparison found the two daylight scenes near baseline. The bright-Moon candidate is brighter overall after both broad Park treatments were removed, while remaining visibly nocturnal; the Moon/cloud presentation, lamp visibility, and painted data remain visible. A natural caster silhouette is not clearly distinguishable at full-screen scale, consistent with the inherited OX-LS.6 evidence limit.

The candidate-only Chicago near-anchor capture is retained as historical supporting evidence and is not part of the exact matched pair or acceptance claim. No new captures are required by the approved plan. Device and performance results are not acceptance claims.

## Build interruption and focused test repair

An unexpected laptop power-off interrupted a build. The initial focused test attempt hit a truncated Gradle configuration-cache entry (`EOFException`, Kryo buffer underflow); later attempts bypassing configuration cache reached `:app:kspDebugUnitTestKotlin` and failed with `Unexpected lock protocol found in lock file. Expected 3, found 0.` An app-level `:app:clean` passed but did not repair the cache state.

A read-only scan and daemon logs identified four malformed 17-byte Gradle 9.7 artifact-transform cache lock files with a zeroed protocol header under `/home/opsman/.gradle/caches/9.7.0/transforms/.internal/locks/`. `./gradlew --stop` stopped one idle daemon. The four malformed files were moved intact to `/home/opsman/.gradle/oxls7-gradle-lock-recovery-2026-12-20-les0_k16/` as `.corrupt-backup` files; Gradle regenerated valid lock state with protocol `3`.

The next focused retry found a stale assertion in `UrbanParkLocationSignTest.kt:88`: it named removed `CITYSCAPE_TEXT_COLOR`, while production exposes `DAY_TEXT_COLOR` and `NIGHT_TEXT_COLOR`. The assertion was updated to check those current public/internal constants. The three filtered test runs above then passed one class at a time.

## Owner-directed scope and current gate

The owner clarified that device and performance tests are outside OX-LS.7. The approved plan therefore excludes additional device interaction, installation, screenshot capture, timeline scrub, world/location switch, First City installed capture, and frame-time/PSS sampling. A previously viewed dark-night UI selection had no saved screenshot or hierarchy and is not an acceptance item.

The owner approved Gate 1 for the exact fingerprint listed above and approved the complete behavior and UI-artwork documentation package on 2026-12-20, bound to package SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`. The owner approved the exact Gate 3 publication candidate, and commit `e7db9b7a79a71f860d11c592068b5f5547bccc4e` is verified on `origin/main`. OX-LS.7 is closed.

The approved OX-LS.6 shadow geometry and contrast remain unchanged in OX-LS.7. Its full-screen caster-visibility limitation remains explicitly documented and unresolved only as an inherited visual-evidence limit, not a new OX-LS.7 defect.
