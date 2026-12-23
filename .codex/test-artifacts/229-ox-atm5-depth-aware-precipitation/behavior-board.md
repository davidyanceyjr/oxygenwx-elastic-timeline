# OX-ATM.5 behavior board

**Cycle 229 historical board · Gate 2 approved**
**Evidence status at cycle 229:** source and focused policy test verified; installed visual coverage was incomplete. Cycle 230 supplied final-source installed evidence; see its [behavior board](../230-ox-atm5-installed-evidence-closeout/behavior-board.md).

![Implemented Park precipitation routes, depth positions, field policy, and evidence limits](behavior-board.png)

## Implemented route

`FirstCityComposition.precipitation` remains the one semantic decision. The Park visits FAR and NEAR precipitation passes and calls the matching Park renderer for RAIN or SNOW. Each call uses the same selected instant and cloud placement input. NONE and STORM return without drawing a precipitation field. The Park-only full-scene rain wash is gone. Non-Park renderer calls remain on their existing path.

The Park depth coordinate is unique and ascending: cloud passes 30–38, FAR precipitation 50, Middleground 100, Foreground 200, scene effects 210–222, NEAR precipitation 250, and data-bearing UI 300–304. This places FAR between the background and middleground and NEAR after foreground effects while keeping signs and mural data in front.

Rain uses 400 marks per field and snow 240. FAR uses 0.68 scale, 0.50 opacity, and speed 1.0; NEAR uses 1.0 scale/opacity and speed 1.35. Pose is analytic from the stable seed and selected instant with a 480,000 ms base cycle. Reduced motion holds the seed pose. Visible cloud layers supply one shared cloud-base source region; without visible clouds, rain starts in the 22–34% band and snow in the 18–30% band. Both fields of a type use the same region.

## Verification and installed evidence

- PASS — focused JVM policy test: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkPrecipitationPolicyTest` (3 tests: field budget/treatment/source bands, depth positions, and deterministic/reduced-motion phase).
- PASS — final debug build and Pixel 3 XL install after the test seam was added.
- PASS — workflow check and `git diff --check`.
- Source inspection supports the dispatch, unchanged NONE/STORM route, fixed work counts, shared cloud source selection, pass ownership, and absence of the Park wash.
- The available `rain.png` is an earlier installed capture from before the final cloud-source/taper refinement. Its image visibly labels RAIN, but its sidecar says the replay state was not independently verified. It is retained only as historical visual context and does not verify the final installed rendering.
- No final-build installed snow or dry/unknown capture is available. The current package does not claim those visual states were observed.

## Source references

- [Park depth and precipitation policy](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt)
- [Park pass dispatch and field rendering](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt)
- [Focused policy test](../../../app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkPrecipitationPolicyTest.kt)
- [Installed evidence note and capture metadata](README.md)

This board records the cycle 229 evidence state and its Gate 2 approval. The installed visual evidence gap was resolved in cycle 230.
