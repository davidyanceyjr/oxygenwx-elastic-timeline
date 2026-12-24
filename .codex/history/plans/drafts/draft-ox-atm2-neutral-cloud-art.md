# Superseded draft — OX-ATM.2 Neutral Cloud PNG Masters and Registered Illumination Masks

**Disposition:** Superseded by the approved and completed [OX-ATM.2 cycle plan](../226-ox-atm2-neutral-cloud-art.md). This pre-cycle draft was not approved as written and did not activate work.
**Status:** Historical draft; retained for planning provenance.
**Cycle ID:** None; this pre-cycle draft did not activate a cycle.
**Roadmap item:** OX-ATM.2
**Workflow profile:** Three-gate, as adopted for the OX integration workstreams.
**Dependency:** OX-ATM.1 — DONE.
**Plan maturity:** DRAFT

## Intended outcome

Create a small reusable set of neutral transparent cloud masters for the current Urban Park cloud roles and, if approved at Gate 1, matching registered masks. Record their artwork, registration, resource bounds, alpha/channel meaning, provenance, and reproducible preparation. Keep the current production renderer and rendered weather behavior unchanged; OX-ATM.3 owns runtime integration.

## Scope

- Inspect the current Park cloud definitions in `drawStorybookCloud`, `drawUrbanParkCloudTrack`, and `drawUrbanParkCloudLayer` in `AtmosphericScene.kt`, along with Park resource conventions and accepted OX-LS mask examples. Map the three stable roles and all 13 current cloud instances (3, 2, and 8 respectively) before choosing assets.
- At Gate 1, approve the asset unit and mapping: no more than three distinct masters, each used as either a reusable shape or a role composition, with every current instance mapped to a master and its existing normalized placement/size. If the three-master cap cannot preserve the current instance silhouettes and bounds, stop for an owner scope decision before authoring.
- Treat the existing `drawStorybookCloud` path geometry and variation parameter as the silhouette reference. At Gate 1, approve any permitted material/texture treatment against current Park art direction. Avoid baked day/night hues, fixed directional highlights, cast shadows, and physical claims about mask values. Record the source geometry, any transformation or texture sources, and the preparation method as provenance.
- At Gate 1, decide whether each master needs a companion mask and select one explicit mask contract: coverage only in alpha, authored response weights in a named channel, or separately identified coverage and response channels. State the channel range/meaning and how OX-ATM.3 is expected to consume it. Confirm the contract is compatible with the accepted OX-LS technique before creating masks; do not infer a physical quantity.
- At Gate 1, approve a pixel-dimension range for each asset unit, scale/density treatment, stable pivot/anchor, safe margins, wrap/seam behavior, and a total resource budget. Define the raster-to-instance mapping against the current normalized placement and the Park cloud clipping region. Calculate decoded image memory from actual dimensions and decoded pixel format; record encoded file bytes separately.
- Create only the approved neutral cloud PNG master(s) and any approved registered companion mask(s). Keep the current production renderer unchanged.
- Add assets only under the existing resource conventions, with any narrow metadata needed by those conventions. Document source/provenance, exact dimensions, bounds, pivot, alpha/channel meaning, and repeatable export/preparation steps.
- Inspect the actual masters and masks over contrasting backgrounds for edge halos, RGB/alpha leakage, registration, clipping, and intended track wrap/seam behavior. Prepare review materials showing actual assets and their placement against the existing Park sky band.

## Exclusions and invariants

- No runtime renderer, shading, lighting, cloud motion, distribution, or weather-role changes.
- No changes to scene-pack formats, asset-loading architecture, other worlds, or unrelated Park artwork.
- No frame atlas, day/night sprite duplicates, or additional resource scales without evidence and Gate 1 approval.
- Keep existing cloud track identities, role counts, placement, selected-time authority, clipping, and wrap behavior unchanged. OX-ATM.3 remains the first rendering integration slice.
- No automated tests, build, install, or device capture are planned for asset-only proof unless an actual rendered behavior/resource integration change is approved at Gate 1.

## Acceptance criteria

1. Owner-approved neutral cloud master(s), mapped to all 13 current cloud instances under the approved three-master maximum, and any required registered companion mask(s) are present under the approved project resource structure.
2. Actual master/mask dimensions, pixel bounds, orientation, pivot/anchor, raster-to-instance scale treatment, alpha convention, and any mask channel meaning are recorded and match the approved Gate 1 contract.
3. Actual asset inspection shows no unintended transparent-edge halos or RGB/alpha leakage; the raster-to-instance mapping preserves current role silhouettes and normalized bounds, and documents wrap/seam behavior against the OX-110 sky band and current 40% Park cloud clip.
4. Source geometry/material provenance and repeatable preparation/export steps are recorded. Encoded file bytes and decoded memory using the actual pixel format are measured for the actual assets and meet the owner-approved per-asset and total budgets.
5. No active renderer or visible product behavior changes are introduced; assets are ready for OX-ATM.3 integration.

## Verification and evidence

- Inspect actual PNG dimensions, color/alpha channels, opaque bounds, pivots, and mask registration with reproducible image metadata or small asset-inspection commands recorded in the evidence README.
- Review actual masters/masks over light and dark contrasting backgrounds and compare placement/extent against current cloud role bounds. Preserve the raw asset files and review captures/overlays as evidence; label static asset proof distinctly from installed behavior evidence.
- Check only the changed asset/documentation diff and whitespace. Build/install/device verification is not included for this asset-only slice; automated tests are not authorized by the current instructions.
- Evidence target after formal cycle intake: `.codex/test-artifacts/<cycle-id>/README.md` plus the actual masters, masks, and review artifacts. Closeout target: `.codex/history/<cycle-id>.md`; archive this plan under `.codex/history/plans/<cycle-id>.md`.

## Risks and unresolved Gate 1 decisions

- **Art direction:** Owner needs to approve the neutral cloud material/texture direction against the current Park art direction before asset creation.
- **Asset unit and mapping:** The roadmap caps initial masters at three, while the current renderer uses 13 instances across three stable roles. At Gate 1, choose reusable-shape versus role-composition masters and map every instance. No asset authoring can begin until the mapping demonstrates preservation of existing silhouettes and bounds.
- **Budget and raster scale:** Exact dimensions, scale/density treatment, and encoded/decoded resource limits are not specified. At Gate 1, approve measurable per-asset and aggregate limits and the raster-to-instance mapping. Do not create variants before those limits are approved.
- **Mask semantics:** At Gate 1, decide whether masks are needed and approve coverage-only alpha, authored response weights in a named channel, or separately identified coverage and response channels. Record exact channel meaning and confirm OX-ATM.3 can consume the contract through the accepted OX-LS technique. Do not author masks before this decision.
- **Silhouette and provenance:** The current path geometry and variation parameter are the source reference. At Gate 1, approve the permitted material/texture treatment and any source inputs; record the exact provenance and reproducible preparation method.
- **Review package:** As a three-gate cycle, behavior and UI/artwork documentation is prepared from actual implementation results at Gate 2. This plan does not treat future boards as preapproved inputs.

## Checkpoint

- **Cycle state:** No cycle was opened from this draft.
- **Disposition:** Superseded by the approved, completed cycle plan linked above; the final scope resolved the draft's open asset and mask decisions differently.
- **Open:** None for this historical draft.
- **Next action:** None. Refer to the archived OX-ATM.2 cycle plan for the approved scope and outcome.
