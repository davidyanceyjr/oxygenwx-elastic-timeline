# Draft plan — OX-ATM.7 Production Integration and Legacy Retirement

**Status:** Draft for owner Gate 1 review  
**Cycle ID:** Not assigned; assign at formal cycle intake after the draft is accepted.  
**Roadmap item:** OX-ATM.7  
**Workflow profile:** Three-gate, as adopted for the OX integration workstreams.  
**Dependencies:** OX-ATM.4, OX-ATM.5, OX-ATM.6, and OX-LS.7 — reported DONE; verify their recorded outcomes and evidence at intake.  
**Plan maturity:** DRAFT

## Intended outcome

Integrate the accepted OX-ATM.1–.6 behavior into one authoritative Urban Park production atmosphere route, prove the final post-cutover candidate in a bounded installed comparison, and retire only Park-specific code or resources whose ownership audit proves they have no remaining consumer. Preserve accepted shared behavior and leave a concise handoff of the reusable runtime contract for later WORLD/SKY work.

This draft prepares Gate 1 review only. It does not select OX-ATM.7 as `NEXT`, assign a cycle ID, activate a cycle, or authorize implementation.

## Scope

- Review the accepted OX-ATM.1–.6 contracts, implementation outcomes, actual verification, limitations, and evidence. Start with the current roadmap entries and compact cycle records; follow only the source and evidence references needed to resolve a real integration question. Record which claims are installed evidence, source-derived evidence, synthetic/debug evidence, or unverified.
- Trace the Urban Park selected reading from `CatalogTimeLabScreen.kt`'s `UrbanParkComposition` construction into `CatalogUrbanParkScene` and its `composition.layerOrder` dispatch in `AtmosphericScene.kt`. Map cloud masters/masks, cloud illumination/motion, rain/snow depth fields, fog/haze, accepted OX-LS natural and artificial lighting/shadows, and their owning passes. Identify duplicate role ownership, adapters, caches, temporary comparison plumbing, and older Park-only routes. This composition-to-render boundary is the proposed cutover seam; revise it only if the scoped owner/caller audit shows the actual superseded branch crosses a different boundary.
- Use the already installed OX-ATM.6 `sg11-visibility-wind-typed-v2` replay as the representative same-input comparison: FOG at `2026-10-28T14:00:00Z` (9:00 a.m. CDT) and its no-event, same-0.3-km-visibility control at `2026-10-28T21:00:00Z` (4:00 p.m. CDT). The existing baseline captures are `.codex/test-artifacts/232-ox-atm6-fog-haze-visibility/captures/debug-catalog-fog-2026-10-28-0900.png` and `debug-catalog-neutral-2026-10-28-1600.png`, with provenance in that directory's README. Repeat those exact replay selections before and after cutover on the final candidate. Expected result: the explicit-event veil remains present only for FOG, the same-visibility no-event state stays neutral, and all retained roles/text remain visually equivalent. Only a duplicate contribution explicitly named in the approved retirement inventory may disappear; no broader artwork change is expected. This is labeled SIMULATED DEBUG replay evidence through the production Park scene route; it is not LIVE-provider or release-only evidence. If the saved replay cannot be selected on the target, stop and report the exact gap rather than inventing a replacement state.
- Reuse OX-ATM.2/.3/.4/.5/.5a and OX-LS.7 evidence for unchanged cloud, motion, rain/snow, and lighting roles. In particular, the OX-ATM.5 installed rain/snow states are available in cycle 230 and OX-LS.7 matched captures are qualitative. Do not imply the two-state OX-ATM.6 replay retests those unchanged roles or that OX-LS comparisons are measured performance baselines.
- At Gate 1, approve the inventory and disposition for each candidate legacy branch/resource: remove only when a scoped reference/ownership search confirms no remaining consumer; retain and document any shared primitive, other-world caller, or explicitly supported fallback. If the production cutover comparison fails, preserve the proven route and stop for owner reconciliation rather than deleting rollback behavior.
- Wire one production Park atmosphere route using the accepted shared decisions and existing resource ownership. Preserve exact selected-time authority, source facts/evidence, deterministic selection and motion, bounded pass/resource behavior, and established scene order. Keep all non-Park callers and accepted OX-LS behavior intact.
- After the cutover passes its comparison, remove only the approved, proven-superseded Park-only draw branches, resources, and temporary comparison plumbing. Re-run the agreed focused smoke/build check on the final post-removal candidate and inspect retained shared consumers.
- Record a compact runtime handoff for future WORLD/SKY work: cloud role and master identities; mask, depth, and art-versus-source semantics; motion, precipitation, and veil ownership; accepted fallbacks and caps; current call sites; and known limits. This is documentation of the actual integration contract, not a pack schema or a cross-world migration.

## Exclusions and invariants

- No broad optimization redesign, renderer architecture rewrite, general shader migration, mass asset repackaging, new weather semantics, or cross-world atmospheric conversion.
- No changes to provider inputs, canonical weather facts, selected-time authority, timeline behavior, accepted cloud/precipitation/fog semantics, or the OX-LS lighting/shadow contract.
- No deletion based only on naming or apparent duplication. Shared primitives and any Park or non-Park consumer with a current supported role remain owned and documented.
- No broad automated/regression suite, benchmark, or unrelated lint/contract checks without separate explicit authorization. A bounded build/install and smoke review may be proposed for Gate 1.
- Do not claim finite resource bounds or responsiveness beyond the evidence actually captured. Broad performance measurement belongs to separately authorized TEST work if the audit finds a material unresolved need.
- Do not create an eighth OX-ATM leaf or imply that other worlds have been migrated. OX-ATM.7 closes only its accepted Park integration and handoff outcome.
- Preserve readable forecast facts, location text, controls, and timeline interaction outside atmospheric attenuation. Preserve accessibility and reduced-motion behavior already accepted by predecessor work.

## Acceptance criteria

1. A source-linked ownership/data-flow map identifies one authoritative production Urban Park atmosphere route and each integrated role's selected-time input, pass/draw owner, and resource/cache owner.
2. A scoped call-site audit proves every retired branch/resource has no remaining supported consumer, or records why an actively supported fallback remains. Shared/non-Park consumers still resolve to their accepted implementation.
3. On the same two selected instants and replay inputs as the baseline, the final post-cleanup candidate preserves the authorized FOG veil only for the explicit FOG event, keeps the same-visibility no-event control neutral, and keeps mandatory text readable. Source/call-site evidence proves the single route and retired ownership. Evidence states the SIMULATED DEBUG provenance; it makes no LIVE-provider or release-only claim.
4. Existing .1–.6 and OX-LS.7 evidence is referenced for unchanged behavior; only affected cutover behavior is rechecked. The package distinguishes actual installed observations from source review and inherited qualitative evidence.
5. The focused Park atmosphere integration tests pass against the final post-cleanup source. Source review confirms accepted deterministic selection, pass ownership, and existing asset/cache bounds. The installed smoke sequence returns the scene matching each selected instant without stale selected-time output. It makes no timing, smoothness, or quantitative responsiveness claim; broad measurements are excluded.
6. A compact WORLD/SKY runtime handoff records the reusable contract, current call sites, fallbacks, caps, and limitations without introducing a schema or migration.
7. Gate 2 documentation describes actual final-candidate behavior, retired/retained ownership, installed evidence and limitations. The slice is not marked DONE or published until its documentation and publication gates complete.

## Proposed verification for Gate 1 approval

- Source review: inspect the selected-time composition and Park renderer path, predecessor contract boundaries, candidate old/new call sites, shared consumers, and final removed/retained references. Record exact paths and the audit method.
- Pre/post install: use the attached Pixel 3 XL, serial `8AKY0M32X`, confirmed present during planning. Install the unchanged baseline and final post-removal candidate with `./gradlew installDebug`; launch each on that device with `python -B scripts/dev.py run --serial 8AKY0M32X`. Do not build/install a release artifact in this proposal: OX-ATM.6 records that `assembleRelease` produced an unsigned APK that could not be installed through the configured route. Any release-only claim requires a separately resolved installation route and owner-approved plan revision.
- Installed comparison: on baseline and final candidates, use the existing `sg11-visibility-wind-typed-v2` replay and select `2026-10-28T14:00:00Z` (explicit FOG, 0.3 km) then `2026-10-28T21:00:00Z` (no event, same 0.3 km). Capture both with the existing capture workflow and record actual selected instants, dataset/source label, device, APK/source revision, and result. Compare paired states qualitatively: preserve the FOG-only veil, neutral control and readability; visually retain accepted roles; remove only any duplicate contribution listed in the approved retirement inventory. Treat this as SIMULATED DEBUG evidence only. If the replay is unavailable, stop for owner direction; no substituted state is authorized here.
- Correctness smoke: verify that each selection displays its matching event/no-event scene and that returning to either instant restores that selected state. Record pass/fail from the observed state; do not claim a timing threshold, animation smoothness, performance, or responsiveness measurement.
- Post-removal checks: run the focused test command below after final source cleanup; repeat the install/launch and two-state capture sequence above against the final candidate; inspect the approved retained shared callers. No additional weather matrix or performance benchmark.
- Add one focused JVM test class, `UrbanParkAtmosphereIntegrationTest`, for the changed Park production composition seam. Cover single ownership/no duplicate role entries, supported-event fog/haze inclusion versus neutral omission, conditional near/far precipitation placement and ordering, and selected-instant consistency across the composition inputs. Keep rendering/call-site retirement proof in source review and installed evidence; do not claim a unit test proves pixels or absence of external consumers.
- Run the new focused integration class and the directly affected existing Park depth policy class after the final source cleanup: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkAtmosphereIntegrationTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkPrecipitationPolicyTest`. Add/update only assertions directly needed for the approved cutover contract; do not run the broad suite or unrelated tests.
- This command is proposed for Gate 1 approval and is not yet authorized to execute. Gate 1 approval must bind the exact command and test scope; do not run tests before that approval.

## Evidence targets

- After formal cycle intake: `.codex/test-artifacts/<cycle-id>/README.md`, raw final-candidate installed capture(s) and metadata, exact commands/results, a source-linked retired/retained call-site inventory, and the runtime handoff.
- Gate 2 behavior and UI-artwork documentation based on actual source and final installed evidence, with OX-LS qualitative evidence correctly labeled. Do not prepare or claim these boards as preapproved Gate 1 inputs.
- At closeout: `.codex/history/<cycle-id>.md` and archived plan `.codex/history/plans/<cycle-id>.md`, recording actual checks, limitations, owner approvals, and publication result.

## Risks and unresolved Gate 1 decisions

- **Cutover seam and representative state:** The proposed seam is the `UrbanParkComposition` handoff into the `CatalogUrbanParkScene` ordered layer dispatch. The named comparison uses the exact existing OX-ATM.6 SIMULATED DEBUG FOG/no-event pair. Gate 1 should confirm this source-linked seam and debug-evidence limitation; a request for LIVE-provider or release-only proof needs an available state/installation route and a revised verification authorization.
- **Evidence strength:** OX-LS.7's cited comparisons are qualitative. OX-ATM.6's installed comparison is labeled SIMULATED DEBUG replay, not live provider data, and its automated mapping tests and profiling were not run. Reuse those only for the claims they support; do not let them substitute for the required final production cutover evidence.
- **Legacy ownership:** A branch that appears Park-specific may still expose shared primitives or retained fallbacks. Removal requires an exact scoped caller/resource inventory and final-candidate verification.
- **Performance/resource claims:** The roadmap asks for bounded pass/asset/cache and responsiveness contracts but excludes broad measurement. This plan checks pass/asset/cache bounds by source review and selected-time correctness by smoke observation; it makes no responsiveness timing claim. Any quantitative guarantee needs separately authorized verification.
- **Future handoff:** Keep the WORLD/SKY handoff descriptive and compact. Any request to migrate another scene, alter a shared schema, or introduce an eighth leaf returns to owner scope review.
- **Test scope:** The proposed new test class validates the pure Park composition contract, while source/call-site review and installed evidence validate renderer wiring and actual visible behavior. If the cutover seam does not expose a stable pure composition contract, revise the test target at Gate 1 rather than adding brittle source-text assertions.

**Context target:** 55–65%. Use compact predecessor handoffs and targeted source/caller searches. Reserve at least 30% for owner corrections; do not expand into major optimization or another scene.

## Checkpoint

- **Cycle state:** No cycle opened; `.codex/current.md` remains IDLE.
- **Roadmap state:** OX-ATM.7 remains PLANNED; no `NEXT` selection was made.
- **Stage:** Draft prepared for Gate 1 review; not approved or activated.
- **Completed:** Read the workflow instructions, OX-ATM.7 roadmap scope, OX-ATM.6 outcome/plan, draft-plan convention, and targeted Park composition/source anchors. Confirmed the connected Pixel 3 XL, inspected the existing OX-ATM.6 replay captures/provenance and prior rain/snow and OX-LS.7 evidence. Existing unrelated working-tree changes were left untouched.
- **Owner decision:** On 2026-12-23, the owner authorized adding slice-focused tests to this plan. This authorizes planning the tests, not implementing or running them.
- **Open:** Owner review of the bounded scope, proposed composition-to-render seam, SIMULATED DEBUG comparison limitation, and exact verification commands. Confirm dependency publication/evidence at formal intake. Any request for LIVE-provider or release-only acceptance needs a supported evidence/device route and explicit plan revision.
- **Next action:** Revise this draft for owner feedback. Only after explicit owner sequencing and Gate 1 approval should formal cycle intake assign a chronological cycle ID and bind the approved plan fingerprint and verification authorization.
