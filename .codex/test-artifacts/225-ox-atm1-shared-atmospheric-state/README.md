# OX-ATM.1 implementation and evidence

**Cycle:** `225-ox-atm1-shared-atmospheric-state` · **Slice:** OX-ATM.1  
**Gate 1:** Owner approved the exact plan on 2026-12-21.  
**Implementation result:** Documentation only. Source tracing found no current Park role input or support-semantic defect, so production code was not changed.  
**Gate 2:** Owner approved the complete documentation package on 2026-12-21; exact artifact fingerprints are recorded in the cycle plan. **Gate 3:** Publication approval is pending.

## Result

The existing path supplies the Urban Park from one selected-time scene reading and the shared `SceneWeatherDecision`. The plan's required characterization is complete. No new projection fields, provider/catalog reads, weather classifier, Park role, or lighting owner are needed.

The canonical route is `CatalogTimelinePresentation.CatalogTimelinePresenter.scenePresentation(state)`: it clamps the active selected instant to the existing supported interval, evaluates the prebuilt `SemanticScenePlan` once, and passes that reading into `FirstCityTheme.compose`. On the Park route, `CatalogTimeLabScreen` obtains the same selected reading from the scene presentation and calls `SceneWeatherDecision.resolve(sceneReading, view.zone)` once for `LivingUrbanParkTheme.compose`. The Park composition stores that decision and the existing sorted role inventory. Source inspection found no provider or catalog read in Park composition or rendering.

## Source-mapped atmospheric contract

| Canonical field | Projection and support | Current Urban Park role use | Units and source-time meaning |
| --- | --- | --- | --- |
| `conditions` | Expected points, with source evidence retained; selected point may carry only through an eligible interior missing condition slot | Shared sky category and precipitation category; carried condition retains its older source time | Typed canonical condition categories; point valid time |
| `cloudCoverPercent` | Expected points; supplied values remain `SUPPLIED`, absent expected facts remain `EXPECTED_MISSING`; supported zero is numeric `0.0` | Shared cloud fraction is supplied percent divided by 100; visibility is true only above `.01` | Percent; point valid time, independently selected from conditions |
| `rainAmount` | Expected half-open accumulation intervals; exact interval bounds, valid time, value and evidence retained | Shared precipitation decision can identify rain when supplied interval amount is positive | Millimeters accumulated over `[start,end)`; source valid time is interval end |
| `snowfall` | Expected half-open accumulation intervals; exact interval bounds, valid time, value and evidence retained | Shared precipitation decision can identify snow when supplied interval amount is positive | Centimeters accumulated over `[start,end)`; source valid time is interval end |
| `phenomena` | Expected point field, retained in `SceneReading` | No current Park weather-role consumer | Canonical phenomenon set; point valid time |
| `precipitationChancePercent` | Expected point field, retained as probability-only evidence | No current Park weather-role consumer | Percent; point valid time; not a precipitation amount or event classification |
| `precipitationRate` | Expected point field, retained in `SceneReading` | No current Park weather-role consumer; not a Park rain intensity input | Millimeters/hour; a non-null mean interval is explicit, otherwise it is a point rate at the fact valid time |
| `totalPrecipitation` | Expected half-open accumulation intervals, retained separately from rain and snowfall | No current Park weather-role consumer | Millimeters accumulated over `[start,end)`; source valid time is interval end |

The decision also derives local-hour/daylight appearance from the unchanged exact selected instant and zone. A supported cloud value of zero is not missing: it resolves to `coverFraction = 0.0` and `visible = false`. Expected-missing cloud evidence yields `coverFraction = null` and `visible = false`; no numeric cloud cover is inferred. Conditions and accumulation fields keep independent evidence and valid times. `SceneWeatherDecision` does not consume precipitation probability or precipitation rate to classify Park precipitation.

### Fields inventoried for downstream slices

These are canonical source facts, not current Park role inputs. They do not justify projection expansion in OX-ATM.1. Also, `precipitationChancePercent` and `totalPrecipitation` are already projected in `SceneReading` but are not consumed by Park weather decisions.

| Field | Canonical unit/support | Current projection/availability | Boundary |
| --- | --- | --- | --- |
| Wind speed | km/h, expected point support | Not a `SceneReading` field; presenter has a separate supported-point projection for the forecast wind presentation | No Park wind effect or provider read |
| Wind direction | degrees in `[0,360)`, expected point support | Not a `SceneReading` field; separately projected for forecast presentation | No Park wind direction input |
| Visibility | km, expected point support | Canonical catalog fact and declared expected point support; not in `SceneReading` | No Park fog/haze inference from visibility |
| Snow depth | cm, expected point support | Canonical catalog fact and declared expected point support; not in `SceneReading` | Kept distinct from interval snowfall; no accumulation inference |
| Explicit fog/freezing-fog/haze | Canonical event/phenomenon facts where supplied; phenomena field has independent point support | `WeatherPhenomenon` contains `FOG` and `HAZE`; typed weather event identities also include `FREEZING_FOG` | No frost inference from temperature and no Park effect in this slice |

## Real cloud-cover trace cases

The three states below are existing catalog/replay states. They were traced from the debug fixture and SG.4 replay definitions; no data was manufactured. Times are stated in UTC and America/Chicago local time. Their point slots and representative cells follow `pointTrack`, `representativeCellForExpectedPoint`, and the exact selection rules in `SemanticScenePlan`.

| Case | Dataset and selected instant | Expected slot / representative cell | `SceneReading.cloudCoverPercent` | Existing cloud decision |
| --- | --- | --- | --- | --- |
| Supplied zero | OX-05 `ox05-depth-review-synthetic-astronomy-v1`; selected `2026-10-28T17:00:00Z` = noon CDT | Slot `17:00Z`; supported hourly neighbors yield cell `[16:30Z,17:30Z)`; selected instant is exact slot | value `0.0`, evidence `SUPPLIED`, source valid time `17:00Z` | cover fraction `0.0`; invisible |
| Expected-missing point | SG.4 `sg4-canonical-gaps-v8`; the shared decision test selects `2026-10-15T16:30:00Z` = 11:30 AM CDT | Missing expected point `16:00Z` = 11:00 AM CDT; neighbors at 10:00 and 12:00 local yield cell `[15:30Z,16:30Z)`. The selected half-hour is the exclusive cell end; the boundary rule assigns the preceding missing point. | value `null`, evidence `EXPECTED_MISSING`, source valid time `null` | cover fraction `null`; invisible |
| Supplied non-zero | OX-05 `ox05-depth-review-synthetic-astronomy-v1`; selected `2026-10-29T17:00:00Z` = noon CDT | Slot `17:00Z`; supported hourly neighbors yield cell `[16:30Z,17:30Z)`; selected instant is exact slot | value `88.0`, evidence `SUPPLIED`, source valid time `17:00Z` | cover fraction `0.88`; visible |

OX-05's fixture asserts the exact zero and 88% canonical facts at its fixed review instants. SG.4 uses the first non-boundary historical date: the replay anchor is October 28 minus 13 days (`CatalogWindow.HISTORICAL_DAYS = 14`), so the actual missing point is October 15 at 11:00 AM CDT. It removes that catalog fact while retaining expected hourly support. `SharedSceneWeatherDecisionTest` selects the 11:30 local cell boundary and confirms the selected reading retains missing cloud cover while its separate condition field carries eligible rain from `10:00 AM CDT` (`15:00Z`). This demonstrates independent field evidence and source time.

The representative cell controls where a supported point may be displayed; it never changes the source valid time. A supplied fact at an expected point keeps that point as source time. Missing facts have no source time. Rain and snowfall intervals use interval membership and preserve their exact half-open source bounds, rather than borrowing point support.

## Park role and visible behavior

`LivingUrbanParkSemanticInventory` remains at its existing nine role declarations. Park composition continues to receive one shared `SceneWeatherDecision`; its existing First City composition supplies the sky/cloud and precipitation visual roles. Clear, unknown, rain, snow, and storm resolution remain in `SceneWeatherDecision`. No production source changed, so the accepted OX-LS.7 installed baseline remains applicable and there is no intended visible change.

The existing OX-LS.7 clear-day and cloudy-day installed captures are references from the unchanged base revision `71b4989a95167a93d932ca3cdd414ce09ff25fe1`. Their matching baseline/candidate captures were made on a Pixel 3 XL and share the OX-LS.7 published build. Since OX-ATM.1 required no app delta, this package makes no new installed-state or before/after claim. The UI board uses the two actual OX-LS.7 candidate captures only as examples of the retained visible baseline. It does not represent OX-ATM.1 changes or claim that screenshots prove the three debug evidence cases.

First City source and lighting ownership are unchanged. No role count, clear/unknown behavior, artwork, cloud appearance, precipitation appearance, or lighting contribution was intentionally changed.

## Verification actually performed

| Command | Result |
| --- | --- |
| `python3 -B scripts/dev.py workflow` | PASS — workflow scaffold OK; output reports cycle 225 at REVIEW and publication pending |
| Source trace of the paths and fixtures listed below | PASS — current Park inputs and all three existing cloud evidence cases identified |
| `git diff --check` | PASS — no whitespace errors in the non-ignored worktree diff |
| `dot -Tsvg behavior-board.dot -o behavior-board.svg` | PASS — editable behavior diagram rendered |
| `dot -Tpng -Gdpi=150 behavior-board.dot -o behavior-board.png` | PASS — behavior board PNG rendered |
| `rsvg-convert -o ui-artwork-board.png ui-artwork-board.svg` | PASS — UI board rendered with actual embedded OX-LS.7 screenshots |
| `./gradlew :app:assembleDebug` | NOT RUN — source trace justified documentation-only work; plan authorizes build only for a production-code delta |
| Automated tests | NOT RUN — not authorized by the plan |
| Fresh installed capture | NOT RUN — no production code changed; accepted OX-LS.7 baseline remains applicable |

### Source paths reviewed

- `app/src/main/java/com/oxygen/weather/timeline/presentation/CatalogTimelinePresentation.kt` — presenter construction/evaluation and Park handoff (lines 229–293; 352–358).
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SemanticScenePlan.kt` — `SceneReading` types (62–96), exact selected evaluation (103–171), point/interval track and evidence mapping (260–369).
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SceneWeatherDecision.kt` — cloud, condition and positive accumulation resolution (26–109).
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/LivingUrbanParkComposition.kt` — existing nine-role inventory and composition handoff (165 onward; 302–315).
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt` — one Park decision construction at the catalog route (line 397).
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugOx05DepthOrderingFixture.kt` — fixed supported zero/non-zero review facts (24–33, 60–70, 95–109).
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/Sg4GapCatalogFixture.kt` — expected-supported missing-hour construction (22–42, 60–83).
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugOx18ReviewScenario.kt` and `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/SharedSceneWeatherDecisionTest.kt` — selected SG.4 instant and missing-cloud/carry evidence assertions (scenario 20–40; test 127–143, 187–215).
- `app/src/main/java/com/oxygen/weather/timeline/data/catalog/CanonicalWeatherFacts.kt` and `CatalogWindow.kt` — canonical units, value ranges, and declared expected-field support.
- `.codex/test-artifacts/223-oxls7-production-lighting-integration/{clear-day,cloudy-day}-baseline-metadata.json` and corresponding candidate metadata — accepted baseline device/build/state references.

## Limits and open issues

No provider or catalog expansion was needed. The named supplied-zero/non-zero and expected-missing cloud states exist and can be traced. Fresh installed evidence for those three exact points was not captured because this slice made no app change; source-derived traces establish the contract, and existing OX-LS.7 captures establish only that the visible baseline remains applicable. No automated tests were run. Gate 2 owner approval is recorded; publication remains pending and the cycle closeout package is being prepared for Gate 3 review.

## Documentation package

- Behavior board: `behavior-board.md`, editable `behavior-board.svg`, rendered `behavior-board.png`.
- UI artwork board: `ui-artwork-board.md`, editable `ui-artwork-board.svg`, rendered `ui-artwork-board.png`.
- OX-LS.7 visible baseline source captures: `.codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png` and `cloudy-day-candidate.png`.
