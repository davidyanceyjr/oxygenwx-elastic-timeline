# Gate 1 plan — OX-ATM.5 — Depth-Aware Rain and Snow Composition

**Gate 1 owner approval:** APPROVED on 2026-12-23. The owner explicitly approved this plan and instructed implementation to begin. Cycle: `229-ox-atm5-depth-aware-precipitation`; the cycle plan and approval fingerprint are recorded in `.codex/plans/229-ox-atm5-depth-aware-precipitation.md`.

State: APPROVED — IMPLEMENTATION ACTIVE
Roadmap status: ACTIVE
Cycle ID: `229-ox-atm5-depth-aware-precipitation`
Dependency: OX-ATM.4 (DONE and published in f61cc7116ae94853d3e2a09edd1ff064f4910484 on origin/main)

## Intended outcome

Give supported Urban Park rain and snow a bounded, depth-aware visual composition using the shared atmosphere decision and new Park-specific precipitation art and mechanics. Each supported type has at most one far field and one near field, each with an explicit Park pass owner, with clear/dry, unknown, unsupported, and storm behavior preserved. Depth reads consistently against the ordered Park scene stack and keeps forecast facts and timeline readable.

## Scope

- Trace the complete Urban Park precipitation decision and draw path, including the shared precipitation kind/amount semantics, `FirstCityComposition` field inputs, `UrbanParkLayer.PRECIPITATION`, the accepted Park layer order and `ScenePlaneStack`, and existing rain/snow field geometry and decorative animation.
- Define at most one near and one far field for each supported type. Treat the current Park rain and snow art and mechanics as placeholders, not acceptance baselines; new Park-specific art and mechanics may replace them. Specify field identity, deterministic selected-time behavior, bounded work, depth placement, scale/density/opacity ranges, motion policy, and occlusion ownership before implementation. Preserve the shared weather decision and non-Park routes.
- Treat the near/far split as a supersession of the OX-05 owner direction that placed one scene-wide field in Foreground in front of near buildings and explicitly rejected near/distant particle splitting. The owner approved the revised depth direction and field-placement rule below on 2026-12-22.
- **Owner-approved depth coordinates and insertion positions (2026-12-23):** Use one ascending integer depth coordinate, with higher values drawn in front. Assign Background 0; sky/celestial/cloud passes 10–42 in their established order; FAR precipitation 50; Middleground 100; Foreground 200; contact shadows and emitter passes 210–222 in their established order; NEAR precipitation 250; and data-bearing UI passes 300 or higher in their established order. This puts FAR above Background and behind Middleground, and NEAR above Foreground and applicable scene effects while leaving UI in front. Every pass has a unique stable coordinate; no ties are permitted. The depth order controls occlusion against intervening layers. Both fields use the same source region and weather decision.
- When visible clouds exist, both fields must visibly connect to the same cloud-base source region. Depth changes their occlusion and bounded appearance, not the shared source region. When visible clouds are absent, use an explicitly defined type-appropriate upper-sky fallback source band and do not infer clouds. Gate 2 evidence must show the implemented cloud-base connection and fallback behavior.
- **Owner-approved mechanics (2026-12-22; fixed values selected 2026-12-23):** Use analytic falling depth fields: calculate each mark's position from a stable seed and the exact selected instant, without per-frame particle-object creation. Derive phase as the fractional part of `(selectedInstant epoch milliseconds / 480,000) × depth speed + stable seed phase`; use speed 1.0 for FAR and 1.35 for NEAR. Rain uses straight, connected falling streaks from the shared cloud-base source region and has no wind-driven direction. Snow uses more slowly falling flakes with smooth side-to-side drift of ±8 dp at the 1× design scale, scaled with the scene transform and independent of wind data. Stagger stable seed phase offsets across each bounded field. Reselecting the same instant reproduces the same pose, and advancing selected time advances the fields deterministically. Reduced motion uses the stable seed phase with no falling or lateral movement.
- **Owner-approved fixed field budgets and treatment (2026-12-23):** Use 400 rain marks and 240 snowflakes in each field. Maximum work per selected type is therefore 800 rain marks or 480 snowflakes. Near scale and opacity are the 1.0× type-specific reference; FAR uses 0.68× near scale and 0.50× near opacity. Use a fixed pale blue-white palette: thin tapered connected streaks for rain; mostly small flakes with sparse simple six-arm flakes for snow. Keep type palettes independent of selected light and supported precipitation amount/rate. These art choices replace the placeholder style without introducing new weather meaning.
- **Owner-approved source placement (2026-12-23):** When visible Park clouds exist, use the lower visible silhouette of the rendered cloud artwork as the shared source region for both fields; do not use a separate source for each depth. Without visible clouds, use a rain fallback band from 22% to 34% of canvas height and a snow fallback band from 18% to 30%. These bands are type-specific, independent of depth, and must not imply cloud cover.
- Remove the existing full-scene vertical dark wash from the Park precipitation route. Give each Park precipitation field one declared owner. Preserve existing non-Park routes and do not alter shared weather inference.
- Preserve selected-time type determinism and exact selected-time/timeline authority. Use fixed, bounded artistic treatment parameters for each selected type; do not map precipitation amount or rate to field density or intensity in this slice. Define new Park-specific art and mechanics rather than carrying forward placeholder appearance or motion. Reuse accepted wind or lighting projections only if an explicitly reviewed artistic relationship is needed.
- Keep one shared precipitation semantic declaration and decision. Create stable Park-specific FAR and NEAR draw-pass identities and call both from that same selected-time decision; do not duplicate weather inference or change the shared declaration or any non-Park invocation.
- Replace only the corresponding flat legacy Park draw route once the new path covers the same behavior.

## Exclusions

- Lightning, hail, freezing-rain simulation, puddles, wet-surface reflection, accumulation, collision or physics systems, new weather modes, provider changes, and changes to other worlds.
- A whole-scene depth buffer, generalized particle engine, additional light sources, changes to cloud roles/coverage, or edits to OX-LS attenuation/shadows.
- Whole-app testing, unrelated timeline/UI changes, and automated tests beyond the owner-approved focused Park precipitation policy test.

## Source-backed facts and interfaces

- The canonical scene decision distinguishes `CityPrecipitation.RAIN`, `SNOW`, `NONE`, and `STORM`. The current precipitation draw branch renders fields only for RAIN and SNOW; NONE and STORM draw no field.
- In the Urban Park `CatalogLivingUrbanParkScene` path, `UrbanParkLayer.PRECIPITATION` currently draws a full-scene vertical dark wash, then dispatches one shared rain or snow renderer. Rain starts at the existing visible cloud base when the shared cloud decision is visible; otherwise it uses its established default start.
- `drawCityRainField` and `drawCitySnowField` are current deterministic placeholder implementations, with repeat counts of 1,800 rain marks and 2,300 snow marks. Rain accepts a visible-cloud-base origin; snow currently uses a fixed vertical range and has no cloud-base input. These implementation details describe the starting code only and do not constrain the new Park art, mechanics, counts, geometry, or cloud-base connection. The shared weather decision remains authoritative.
- `ScenePlaneStack(background, middleground, foreground)` and `composition.layerOrder` define the current Park scene composition. The current single precipitation layer is a top-level layer rather than a depth pass explicitly attached to an individual plane. The new Park route needs an ordered depth representation that can insert precipitation at positions between or beyond the reference scene layers and define occlusion against intervening scene layers.
- The same field helpers have consumers outside the Urban Park route. Keep those routes unchanged; any change to shared helpers must preserve their current invocation behavior or use a Park-specific wrapper.
- The selected-time precipitation decision comes from the shared semantic weather path. Precipitation chance is separately displayed and must not activate a field by itself. This slice uses fixed artistic parameters per selected type; typed amounts and rates do not alter field density or intensity, and no intensity claim is made from those facts. When visible clouds exist, both rain and snow fields visibly connect to the visible cloud base. Without visible clouds, use a defined type-appropriate upper-sky fallback source band and do not infer cloud cover.
- Preserve the existing shared decision outcomes without changing inference: supplied categorical conditions retain precedence; otherwise, one positive supported typed rain amount or snowfall amount may select its corresponding type, while simultaneous positive rain and snowfall amounts do not select a unique amount event. Explicit zero or missing amounts do not activate a field. STORM remains a semantic outcome but draws no rain or snow field. Unsupported or mixed cases retain the current shared decision result and do not receive an inferred rain/snow field.
- The OX-ATM.4 feature commit is present in `origin/main`, its deterministic wind projection policies are approved, and cycle 228 is closed. The owner selected OX-ATM.5 as the sole NEXT slice and approved this plan at Gate 1 on 2026-12-23.

## Proposed acceptance criteria

1. Only supported rain and snow semantic types activate their matching Park field. A precipitation probability alone does not activate a field. Clear/dry, unknown, unsupported, mixed, and STORM outcomes do not gain inferred precipitation. STORM retains its current no-rain/no-snow-field behavior; mixed or unsupported inputs retain the existing shared decision result, with no inferred type.
2. Near/far distinction is perceptible and bounded for each supported type, uses no more than two field passes per type, and follows the approved ordered depth direction: the far field is above the background plane; the near field is above the foreground plane and above the far field. Their selected depth coordinates determine occlusion against all intervening scene layers. When clouds are visible, both fields visibly connect to the same cloud-base source region; absent clouds are not inferred and use the specified fallback source placement. Foreground scene information and forecast/timeline quiet zones remain readable.
3. The shared semantic decision and exact selected instant remain authoritative. Repeated selection of the same input yields the same selected-time field identity and type, with the same fixed artistic parameters for that type. Amount and rate do not change field density or intensity in this slice. Any new decorative motion is bounded, deterministic for the selected-time input, follows the applicable reduced-motion convention, and does not change semantic weather state. The placeholder implementation's static appearance or mechanics are not acceptance requirements.
4. The full-scene vertical dark wash is absent from the Park precipitation route. The new Park route has one owner for each precipitation field, and the superseded flat Park route does not also draw the same field. Non-Park invocations remain behaviorally unchanged.
5. Field/pass count and draw work are explicitly bounded; no per-frame particle-object or collection creation is added, and no unrelated lighting, shadow, forecast, or timeline behavior changes. New Park field identities and pass ownership are explicit and distinct while shared weather selection and non-Park invocations remain unchanged.
6. Installed evidence demonstrates rain and snow near/far placement plus dry/unknown handling. If a condition cannot be observed with available supported data or an owner-approved labeled fixture, report that limitation accurately.

## Verification proposal

- By source inspection, trace supported type inputs, confirm that amount and rate do not alter field intensity/density in this slice, document unknown/unsupported/mixed/STORM outcomes, and inspect Park pass ordering, wash removal, quiet-zone behavior, and existing renderer consumers. Document the rationale for any field count or budget change before implementation.
- After Gate 1 approval and dependency closure, build and install the app on the established review device. Capture a compact matched set: supported rain, supported snow, and dry/unknown or approved labeled fallback. Record selected instant and actual supported semantic inputs. Annotate near/far roles outside the product UI.
- Inspect STORM, mixed/unsupported routes, and wash removal by source. Record actual field/pass counts and relevant resource/allocation behavior by source inspection; this is not a performance benchmark. If a mixed or unsupported case cannot be observed in installed data, qualify that limitation and use source evidence for its unchanged decision path.
- **Owner-approved revision (2026-12-23):** Add and run the focused JVM test `UrbanParkPrecipitationPolicyTest` for the approved Park precipitation policy. It must cover fixed rain/snow field budgets and FAR/NEAR treatment, cloudless source bands, unique ordered depth positions, deterministic selected-time phase, and reduced-motion phase stability. The test may extract the small pure policy values used by the renderer so the assertions exercise production policy. Run only `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkPrecipitationPolicyTest`; do not run the broader test suite.
- At Gate 2, document actual behavior and applicable visible results from installed evidence in the required editable/rendered boards. Do not treat inferred or mocked visuals as installed evidence.

## Evidence targets

- Future `.codex/test-artifacts/<allocated-cycle-id>/README.md` and raw installed captures/metadata for rain, snow, and dry/unknown outcomes.
- Source-derived record of the depth order, supported semantic inputs, wash removal, unchanged non-Park consumers, stable identities, and bounded draw/pass counts.
- Future cycle history and archived plan after the owner establishes a cycle and the work reaches its verified exit.

## Gate 1 owner decisions required

1. Approve, reject, or revise this exact bounded scope and its acceptance/verification criteria.
2. **Decided by owner (2026-12-22 and 2026-12-23):** Supersede OX-05's single Foreground field direction. Use the exact ordered positions and unique tie-free rule recorded in Scope.
3. **Decided by owner (2026-12-22):** Remove the existing full-scene vertical dark wash. This avoids retaining an unassigned full-screen attenuation contribution alongside OX-LS and future OX-ATM.6 effects.
4. **Decided by owner (2026-12-22 and 2026-12-23):** Use at most two fields per supported type and the exact analytic mechanics, motion formula and values, field counts, depth treatment, fallback bands, and artwork direction recorded in Scope. Existing placeholder primitives and their budgets are not presumptive defaults. This plan does not map supported amount or rate to field density or intensity and assumes no synthetic rate.
5. **Default recorded:** Do not couple precipitation motion or appearance to wind or light in this slice. The roadmap permits reuse of accepted projections but does not require it; any later coupling would require an explicit bounded Gate 1 revision.

### New Park art and depth parameters — DECIDED BY OWNER (2026-12-23)

No field counts, coordinates, scale, density, opacity, or fall-cycle values are carried forward from the placeholder implementations. The exact choices approved for this plan are recorded in Scope. The invariants remain: at most one near and one far field per supported type; the far field above Background; the near field above Foreground and the far field; a shared cloud-base source when visible clouds exist; type-appropriate fallback bands when clouds are absent; and unchanged semantic weather selection and non-Park routes.

## Findings to carry forward for the next session

The original review findings are resolved for this plan by the owner-approved decisions recorded above. The first three findings were pass ownership, a testable definition of cloud-base connection, and an unclear motion contract; the owner approved the analytic field direction and bounded treatment, then selected the exact parameters and art direction on 2026-12-23.

| ID | Open issue | Why it matters | Recommended next-session resolution |
| --- | --- | --- | --- |
| F1 | **Resolved 2026-12-23.** | Exact unique ordered positions now define scene and precipitation occlusion. | Use the Scope depth coordinates; no ties. |
| F2 | **Resolved 2026-12-23.** | Park needs two render owners while the shared weather decision remains singular. | Use stable Park FAR and NEAR pass identities, called from one semantic declaration and decision. |
| F3 | **Resolved 2026-12-23.** | Exact deterministic motion parameters are now specified. | Use the 8-minute base phase, 1.35 NEAR speed multiplier, ±8 dp scaled snow drift, stable seed offsets, and seed-only still arrangement under reduced motion. |
| F4 | **Resolved 2026-12-23.** | Cloud and cloudless source placement are now tied to visible artwork and explicit normalized bands. | Use the visible cloud lower silhouette or the specified rain/snow fallback bands. |
| F5 | **Resolved 2026-12-23.** | Fixed values make per-type work and treatment reviewable. | Use 400 rain marks and 240 snowflakes per field; FAR scale 0.68× and opacity 0.50×. |
| F6 | **Resolved 2026-12-23.** | The new art target is specified independently of placeholder renderers. | Use tapered pale blue-white rain streaks and mostly small snowflakes with sparse simple six-arm forms; no light or amount/rate coupling. |

These findings are resolved as plan decisions, not implementation authorization. The current cycle ID remains unallocated and Gate 1 remains incomplete pending owner review of the complete revised plan.

## Workflow status and next action

**Gate 1 status:** APPROVED by the owner on 2026-12-23. The owner approved the bounded direction, acceptance/verification approach, far/near depth direction, shared visible-cloud-base source region, removal of the full-scene vertical dark wash, exact depth coordinates, Park pass ownership, motion formula and values, fallback bands, field budgets and treatment multipliers, and visual targets recorded above. The no wind/light coupling default is recorded above. The owner later approved a focused test revision covering Park field budgets/treatment, cloudless bands, pass order, deterministic phase, and reduced-motion phase. Cycle `229-ox-atm5-depth-aware-precipitation` is allocated; implementation is authorized within this revised scope. OX-ATM.4 is DONE and published. OX-ATM.5 remains the sole active slice.
