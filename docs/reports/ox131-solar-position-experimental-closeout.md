# OX-131 — Solar position and civil twilight closeout

**Cycle:** `202-ox131-solar-position`
**Roadmap slice:** OX-131
**Outcome:** Completed within the approved behavior and UI artwork boards.

## Delivered behavior

- Added a pure NREL SPA adapter that accepts canonical coordinates and the absolute selected `Instant`, and returns azimuth clockwise from true north plus geometric elevation. Catalog Instants are treated as UTC/UT1 approximations; TT is derived with a fixed ΔT of 69 seconds for current catalog dates. Production applies no atmospheric refraction and uses the catalog's available latitude/longitude only.
- Carried canonical coordinates, selected-time solar position, and daily rise/set path anchors in the shared scene reading. Rise/set records are selected by the selected Instant's local date and the catalog IANA timezone.
- Replaced fixed dawn/dusk durations with the approved geometric −6° boundaries while keeping supplied sunrise/sunset as exact DAY boundaries and Sun visibility endpoints. Missing or invalid event pairs remain unavailable and produce no inferred Sun path.
- Mapped the selected Sun along the approved left-to-right azimuth sweep, including 0° wrap handling, and mapped geometric elevation from the horizon toward the sky top.

## Reference resolution

The product owner accepted the recommended resolution on 2026-12-09: retain geometric production elevation and phase rules, check the published azimuth and un-refracted geometric elevation, and verify the worked example's apparent elevation separately using its sample atmosphere.

For the [NREL SPA example](https://docs.nrel.gov/docs/fy08osti/34302.pdf) at `2003-10-17T19:30:30Z`, latitude `39.742476°`, longitude `−105.1786°`, observer elevation `1830.14 m`, and ΔT `67 s`, the adapter returns azimuth `194.34024°` and un-refracted geometric elevation `39.8720459°`. The report's published `39.888378°` apparent elevation uses 820 hPa and 11°C; the focused test exercises that separately through the SPA atmosphere inputs. No apparent value feeds production phase rules.

## Verification results

- Focused unit command: `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.SolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest'` — passed, 18 tests across four classes, zero failures or errors. This includes reference values, ΔT convention, phase boundaries, local-date/DST selection, exact event endpoints, unavailable events, and path mapping.
- Build command: `python scripts/dev.py build` — passed.
- Installed review: debug APK installed and launched on Pixel 3 XL serial `8AKY0M32X`; the review captures and selected-time labels are listed in `.codex/test-artifacts/202-ox131-solar-position/README.md`.
- Case-insensitive scan of `.codex/concepts/OX-131-solar-position` for `pending`, `proposed`, and `approval` — no matches.
- `git diff --check` and `python scripts/dev.py workflow` — passed at closeout.

## Evidence and limitations

Actual Pixel captures show the selected Killen, Alabama forecast on Friday, December 11, 2026, in the Urban Park scene at dawn (6:20 AM CST), a clear midday/afternoon Sun cue (1:57 PM CST), dusk (4:44 PM CST), and night (6:33 PM CST). The timeline's accessibility description confirms each selected time and the displayed forecast fact. The clear daytime capture shows the Sun cue off the tower's centerline. The dawn, dusk, and night captures show no visible Sun; focused logic checks verify its exact supplied-event visibility boundaries.

No installed route in the available main/debug catalog flow can supply a day with missing solar events. Missing-event appearance is therefore **not installed-verified**; focused tests verify the unavailable/no-inferred-Sun behavior. This design slice did not check TalkBack interaction, RTL, alternate font scales, additional devices, or a broad system/environment matrix. The device stayed in portrait, LTR, default font scale, and default animation scale. The tower clock continues to show the current local clock while the forecast time is shown on the timeline; this existing behavior was outside OX-131.

The workspace also contained an unrelated pre-existing edit in `app/src/main/java/com/oxygen/weather/timeline/ui/ElasticForecastTimeline.kt`; it was left untouched.
