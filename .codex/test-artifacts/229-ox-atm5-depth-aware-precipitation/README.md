# OX-ATM.5 implementation and Gate 2 evidence — cycle 229

Historical cycle 229 record: Gate 1 and Gate 2 were approved, and cycle 229 was published as `f1d438949c61e56658dcc992e0e2ba5985026e40` on `origin/main`. The installed-evidence blocker described below was resolved in cycle 230; see the [final installed evidence](../230-ox-atm5-installed-evidence-closeout/README.md).

## Implementation

- Park now orders every scene pass by the approved unique depth coordinate. FAR precipitation is at 50, after sky/cloud passes and before Middleground; NEAR precipitation is at 250, after Foreground and scene effects and before data-bearing UI passes.
- The shared `FirstCityComposition` precipitation decision remains authoritative. RAIN and SNOW each call one FAR and one NEAR Park owner; NONE and STORM draw nothing. The Park-only full-scene precipitation wash was removed. Non-Park renderer functions and routes were not changed.
- Each rain field draws 400 analytic marks; each snow field draws 240 analytic marks. Identity and phase derive from a stable seed and exact selected instant. FAR uses 0.68 scale, 0.50 opacity, and 1.0 speed; NEAR uses 1.0 scale/opacity and 1.35 speed. Reduced motion uses seed phase and no lateral drift. Snow drift is bounded at ±8 dp.
- Visible cloud placements are shared with cloud rendering and supply the same selected-time source regions to both depths. When clouds are not visible, rain uses 22–34% canvas height and snow uses 18–30%.

## Installed observation

`rain.png` is a Pixel 3 XL capture from the installed debug build. The visible header identifies a RAIN decision (`Rain`, source code 61, “Slight rain”), the mural shows 9:00 AM on October 28, and the sign shows 25% precipitation chance. No Park cloud silhouettes are visible in this capture, so the route used the approved rain cloudless source band. The screenshot shows the combined bounded field; FAR/NEAR labels are not added to product UI.

The capture was made before the final source-base refinement and tapered-streak adjustment. The source after those changes built successfully and was reinstalled. A post-refinement rain capture is still needed for the review package.

The attempted SNOW replay selection did not yield a verified installed snow state; no snow capture is claimed or retained. A dry/unknown installed capture also remains outstanding. The source paths for NONE and STORM retain no-field behavior, but installed observations are not available for those outcomes here.

## Verification record

- PASS — `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkPrecipitationPolicyTest` (3 tests covering field counts/treatment/source bands, pass ordering, and deterministic/reduced-motion phase). Existing compiler warnings were emitted from unrelated test files.
- PASS — `python scripts/dev.py build` (debug build after the focused-test policy seam was added).
- PASS — `python scripts/dev.py run --serial 8AKY0M32X` (Pixel 3 XL `8AKY0M32X`, model Pixel 3 XL; streamed install succeeded and MainActivity launched).
- PASS — `git diff --check`.
- PASS — `python scripts/dev.py workflow` (workflow scaffold OK; cycle 229 active at EXECUTE).

At the time of cycle 229, this evidence did not complete installed visual acceptance: the rain capture was pre-final and replay-unverified, and snow and dry/unknown were not captured. The owner approved the boards with those limits documented. Cycle 230 later supplied and verified final-source installed evidence for all four states.

## Gate 2 approved boards

- [Behavior board source](behavior-board.md) and [rendered behavior board](behavior-board.png), with [editable SVG](behavior-board.svg).
- [UI-artwork board source](ui-artwork-board.md) and [rendered UI-artwork board](ui-artwork-board.png), with [editable SVG](ui-artwork-board.svg).
- The UI board shows the original rain image as historical pre-final context only. It labels the metadata limitation and does not claim a verified final-build rain state. Snow and dry/unknown have no installed captures and are explicitly left unillustrated.
- The behavior board records source-derived NONE/STORM behavior and the focused test result. The required installed visual coverage remains incomplete; Gate 2 approval accepts this documentation package, not completion of the slice exit criteria.
