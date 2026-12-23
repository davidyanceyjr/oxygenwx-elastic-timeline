# OX-ATM.5 behavior board — cycle 230

**Gate 2 documentation candidate · owner approval pending**  
**Evidence boundary:** installed captures verify four selected outcomes on the published debug app. Pass coordinates, particle counts, source-band rules, and NONE/STORM dispatch below are source-derived facts from the published implementation and its prior focused test.

![Depth-owned precipitation behavior and installed replay evidence](behavior-board.png)

## Shared decision and Park depth ownership

`FirstCityComposition.precipitation` remains authoritative. The Park dispatches RAIN or SNOW through two separate field owners:

- **FAR · depth 50:** behind Middleground and Foreground, in front of cloud passes (30–38).
- **NEAR · depth 250:** after Foreground and scene effects (200–222), before data-bearing UI (300–304).

Each type uses the same selected instant and shared cloud placement input in both passes. NONE and STORM do not draw either Park precipitation field. The Park-only full-scene wash was removed. The product has no text label for FAR or NEAR; the UI board annotates the combined field outside the screenshots.

## Bounded field behavior (source-derived)

| Field | Marks per depth | FAR treatment | NEAR treatment | Source placement |
|---|---:|---|---|---|
| Rain | 400 | 0.68 scale, 0.50 opacity, 1.0 speed | 1.0 scale/opacity, 1.35 speed | Shared visible cloud source region; when no clouds are visible, 22–34% canvas-height fallback band |
| Snow | 240 | 0.68 scale, 0.50 opacity, 1.0 speed | 1.0 scale/opacity, 1.35 speed | Shared visible cloud source region; when no clouds are visible, 18–30% canvas-height fallback band |

Pose is analytic from a stable seed and exact selected instant with a 480,000 ms base cycle. Reduced motion holds seed phase and disables lateral drift. Snow lateral drift is bounded to ±8 dp. These rules describe implementation; the installed screenshots show the combined scene and do not independently expose individual marks or label pass identity.

## Installed replay evidence

Four Pixel 3 XL screenshots and accessibility captures verify the selected state, exact time, location, and replay origin. Rain and snow show typed source codes 61 and 71. The SG4 tie shows 0% precipitation while its visible condition is Fog. The SG4 missing midpoint shows the selected hour unavailable. Dataset details and build identity are recorded in each JSON sidecar; this is labeled debug replay data, not live provider output. See [evidence README](README.md) and [UI-artwork board](ui-artwork-board.md).

## Verification and source references

- PASS — prior focused `UrbanParkPrecipitationPolicyTest` in cycle 229 (3 tests); no automated tests were run in this evidence-only cycle.
- PASS — published debug build/install and four installed state captures in cycle 230.
- [Park depth and precipitation policy](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt)
- [Park pass dispatch and field rendering](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt)
- [SG4 replay and inspection targets](../../../app/src/debug/java/com/oxygen/weather/timeline/data/debug/Sg4GapCatalogFixture.kt) and [catalog picker](../../../app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugCatalogActivity.kt)
- [Cycle 229 focused policy test](../../../app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkPrecipitationPolicyTest.kt)
