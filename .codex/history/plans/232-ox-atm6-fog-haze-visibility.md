# Cycle plan — 232-ox-atm6-fog-haze-visibility

State: CLOSED · PUBLISHED
Plan maturity: FINAL
Cycle ID: `232-ox-atm6-fog-haze-visibility`
Roadmap items: OX-ATM.6
Objective: Render bounded Park fog or haze only when selected-time source facts explicitly authorize obscuration, with visibility used only under an owner-approved interpretation.

## Cycle roster and approval records

Edit the structured roster below. For the legacy profile, retain the existing
board-first record requirements. The three_gate profile binds Gate 1 to this
plan, records boards after implementation at Gate 2, and binds publication at
Gate 3. It does not require board inputs to draft or approve a plan.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "232-ox-atm6-fog-haze-visibility",
  "plan_maturity": "FINAL",
  "active_slice": "OX-ATM.6",
  "slices": [
    {
      "id": "OX-ATM.6",
      "depends_on": [
        "OX-ATM.5"
      ],
      "status": "DONE",
      "exit": "Supported fog/haze or approved visibility treatment activates only under its documented input policy; unknown and clear states remain neutral; bounded depth treatment preserves scene hierarchy and mandatory text/readout; accepted cloud, precipitation and OX-LS lighting remain coherent without duplicate attenuation; render resources remain bounded and responsiveness impact is documented.",
      "outcome": "Implemented and published OX-ATM.6 source-authorized Urban Park fog/haze rendering. The owner approved the Gate 2 behavior and UI-artwork package and then approved the exact 17-path Gate 3 candidate, commit message, origin remote, and main branch. Commit 5e3f1a53c8d771d1c5b137fcebcc887ba1056c50 was pushed and verified on origin/main. Installed DEBUG replay evidence demonstrates the FOG treatment at 0.3 km visibility and a same-visibility no-event control. The evidence is labeled synthetic SIMULATED replay, not a LIVE provider observation. Automated mapping tests and performance/resource profiling were not run; visual evidence covers one supported visibility value and does not demonstrate every curve endpoint.",
      "evidence": [
        ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/README.md",
        ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.md",
        ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.md",
        ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/captures/debug-catalog-fog-2026-10-28-0900.png",
        ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/captures/debug-catalog-neutral-2026-10-28-1600.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-23",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.md",
            "sha256": "491d3dcd6c483c6c7b53fb764788188d68aea310d7ec5c0a645ee30563a79a1d"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.dot",
            "sha256": "3b27f68af6950958a9aa6bf2d6873ac159bcbea079d5139ee5d108cc2746d979"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.svg",
            "sha256": "b40bfd089f37bc46f4d69ebab13707be6811b1b6c2d6637b1ea6f7673c32c3b6"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.png",
            "sha256": "fcf0bcb305a866bca0eddacaaf119bd6c9c77c2e005630840cae1bfcf79eda3b"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.md",
            "sha256": "6a98bce74c0143e86cafc75ad18a8bef1025ae1694602705f3fcc245f3b251a0"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.svg",
            "sha256": "4251404186676567effbc16480e17ce88761336d3cdc7a771cc9b58a362ee857"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.png",
            "sha256": "6b657edd20bc0d8fa66228cf58ee7a8f5e36724d951475f48f6449ba3696057f"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/captures/debug-catalog-fog-2026-10-28-0900.png",
            "sha256": "41e131df03de6ceda73745ee04e7d2d5c3f82f656cde1ff620bf51386e6afd51"
          },
          {
            "path": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/captures/debug-catalog-neutral-2026-10-28-1600.png",
            "sha256": "1b62d9e2f0805d50cb4d5f664cecb2746dca3a82757765a4b5c3d638bf4d9869"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-23",
      "message": "feat(scene): render source-authorized Park fog and haze veil",
      "remote": "origin",
      "branch": "main",
      "commit": "5e3f1a53c8d771d1c5b137fcebcc887ba1056c50",
      "base": "e307b0685780b2e83852f9c2ff23fdf0282df43b",
      "tree": "d462acbc42d236e3459d7a5ec5410b68e7ea356f",
      "staged_diff_sha256": "5e05f8949ea8fdf890aa76ce64c6840185ab693286a57fd90806cf44d923043b",
      "remote_ref_verified": true,
      "provenance_note": "Owner approval was given in conversation after the exact candidate was presented. The approved message does not contain the repository validator’s Gate3 provenance trailers; no commit rewrite was authorized."
    }
  },
  "closeout": {
    "closed_on": "2026-12-23",
    "summary": "Implemented and published OX-ATM.6 source-authorized Urban Park fog/haze rendering. The owner approved the Gate 2 behavior and UI-artwork package and then approved the exact 17-path Gate 3 candidate, commit message, origin remote, and main branch. Commit 5e3f1a53c8d771d1c5b137fcebcc887ba1056c50 was pushed and verified on origin/main. Installed DEBUG replay evidence demonstrates the FOG treatment at 0.3 km visibility and a same-visibility no-event control. The evidence is labeled synthetic SIMULATED replay, not a LIVE provider observation. Automated mapping tests and performance/resource profiling were not run; visual evidence covers one supported visibility value and does not demonstrate every curve endpoint.",
    "verification": [
      "PASS — ./gradlew installDebug; installed on Pixel 3 XL serial 8AKY0M32X.",
      "PASS — installed DEBUG replay FOG state at 2026-10-28T14:00:00Z and same-visibility no-event control at 2026-10-28T21:00:00Z captured and reviewed.",
      "PASS — Graphviz behavior board and rsvg-convert UI artwork board rendered; both displayed with feh on DISPLAY=:0 and owner approved.",
      "PASS — git commit 5e3f1a53c8d771d1c5b137fcebcc887ba1056c50 uses the owner-approved exact message and candidate tree; origin/main resolves to the same commit.",
      "NOT RUN — automated mapping tests; the approved plan required separate explicit authorization.",
      "NOT RUN — performance/resource profiling; source uses one bounded background-plane draw and the installed interaction had no obvious interruption.",
      "LIMIT — installed visual comparison is labeled DEMO DATA / REPLAY captured from SIMULATED, not LIVE provider evidence; only 0.3 km is shown visually."
    ],
    "evidence_directory": ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "232-ox-atm6-fog-haze-visibility",
  "slice_ids": [
    "OX-ATM.6"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.md",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.dot",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.svg",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.png",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.md",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.svg",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate1_implementation_authorized",
    "gate2_documentation_prepared",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_approved",
    "gate3_publication_approved",
    "gate3_published",
    "slice_done",
    "cycle_closed"
  ],
  "decisions": [
    "Owner approved the final OX-ATM.6 plan and authorized implementation within scope on 2026-12-23.",
    "Owner directed proceeding to Gate 2 on 2026-12-23 and approved the complete behavior and UI-artwork documentation package on 2026-12-23.",
    "Owner selected OX-ATM.6 as the sole NEXT slice for Gate 1 planning on 2026-12-23; this does not authorize implementation.",
    "Owner decided on 2026-12-23 that HAZE_SMOKE authorizes the same veil as FOG/FREEZING_FOG, and visibilityKm is a modifier only when one of those explicit events is present.",
    "HAZE_SMOKE activates the same veil as FOG/FREEZING_FOG; visibilityKm modifies strength only after an explicit event.",
    "The current Park distant ridge haze blend is capped at 0.30. OX-ATM.6 may use no greater blend strength; its exact monotonic curve and positive event-only fallback must be proposed in implementation and accepted through Gate 2 installed evidence.",
    "Owner approved the exact staged Gate 3 candidate, commit message, origin remote, and main branch on 2026-12-23; the matching commit was pushed and verified on origin/main."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented selected-time source event and independent visibility projection with bounded Park fog/haze mapping and one background-plane draw.",
    "Extended the #DEBUG typed replay with matching 0.3 km visibility for a FOG hour and no-event control; installed and captured both states on Pixel 3 XL.",
    "Prepared behavior and UI-artwork board packages from source and installed DEBUG evidence; owner approved both complete packages on 2026-12-23.",
    "Inspected typed WeatherEventFact and visibilityKm source fields, existing preview-only haze strength, Park/scene draw entry points, and prior atmospheric specification boundaries.",
    "Confirmed SceneReading does not currently carry canonical weather events or visibilityKm; selected-time projection work is in scope and must preserve each field's independent support/evidence.",
    "Prepared bounded Gate 1 proposal for source-authorized Urban Park fog/haze with one primary depth treatment and a second treatment only if the installed comparison justifies it.",
    "Owner decided on 2026-12-23 that HAZE_SMOKE authorizes the same veil as FOG/FREEZING_FOG, and visibilityKm is a modifier only when one of those explicit events is present.",
    "Bounded OX-ATM.6 plan records source authorization, exclusions, invariants, acceptance evidence and proposed verification.",
    "Gate 1 input policy decisions are recorded; no board artifacts are required before planning review.",
    "Revised plan makes selected-time event/visibility projection work explicit, bounds the Park blend at 0.30 pending Gate 2 review of the proposed mapping/fallback, and makes missing installed-event evidence a visual acceptance blocker.",
    "Gate 3 owner approval recorded for commit 5e3f1a53c8d771d1c5b137fcebcc887ba1056c50, message, origin, and main; remote branch verified.",
    "OX-ATM.6 recorded DONE with the documented synthetic DEBUG evidence and verification limitations.",
    "Cycle 232 closed and archived after publication."
  ],
  "evidence": [
    "./gradlew installDebug: PASS",
    "dot -Tsvg and dot -Tpng behavior board renders: PASS",
    "rsvg-convert UI artwork board render: PASS",
    "Embedded plan JSON parsing: PASS",
    "git diff --check: PASS",
    "Focused pure mapping tests: NOT RUN",
    "Performance/resource profiling: NOT RUN",
    "PASS — commit 5e3f1a53c8d771d1c5b137fcebcc887ba1056c50 is the verified origin/main tip.",
    ".codex/history/232-ox-atm6-fog-haze-visibility.md"
  ],
  "next_stage_read_set": [],
  "next_action": "Cycle closed; no subsequent slice was activated."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Objective

Make a selected-time fog or haze depiction in the Urban Park scene respond to supported typed source facts while keeping visibility and weather-event evidence unchanged. Only explicit approved fog/haze event evidence may activate obscuration. A visibility value may shape artistic strength only when the accepted event policy authorizes an effect; a low visibility value by itself must not be treated as fog.

## Scope

- Extend the selected-time scene-reading projection to carry canonical event facts and independent `visibilityKm` evidence, since `SceneReading` does not currently expose either field. Preserve each input's existing support/evidence and exact selection authority; do not add provider reads or mutate/relabel canonical records.
- Add a small pure scene mapping for the accepted explicit fog/haze event policy and optional bounded visibility response. Preserve distinct event identities and source evidence in their existing data slots.
- Replace the Park's dependence on the synthetic debug haze profile with the approved source-aware state. Keep debug previews labeled and behaviorally separate.
- Reuse the existing haze/landscape primitive and Park plane ownership. Use one depth treatment by default; allow a second only when it materially serves a distinct bounded scene plane and Gate 1 approval records that need.
- Coordinate opacity ownership with existing cloud lighting, rain/snow wash and OX-LS surface lighting so the new veil attenuates only its intended scene contribution once.
- Keep readable forecast facts, location text, controls and timeline interaction outside the atmospheric attenuation path.

## Owner-approved source policy (2026-12-23)

1. Explicit `FOG` and `FREEZING_FOG` events authorize a fog depiction. Freezing fog does not imply frost or surface ice.
2. `visibilityKm` alone does not activate fog or haze. If an explicit event authorizes the depiction, use supported visibility only as an artistic strength modifier with a documented monotonic, finite, clamped mapping. Do not describe it as physical fog density or optical extinction. The current Park distant ridge haze blend is capped at 0.30; this is the OX-ATM.6 maximum blend strength. The implementation must propose the exact curve and a positive event-only fallback no greater than 0.30, then demonstrate and document them for Gate 2 owner review. Do not reuse the synthetic preview profile.
3. The combined `HAZE_SMOKE` event authorizes the same veil. Preserve the source identity and do not infer smoke, air quality or a new weather condition.
4. Missing or invalid visibility under an authorized event uses the documented positive event-only fallback proposed during implementation and capped at 0.30; absent fog/haze events, clear conditions and unknown inputs retain neutral production rendering. Zero and the supported visibility endpoints must produce finite strengths within the same cap, with lower visibility never producing weaker treatment than higher visibility.

## Exclusions

- No provider request, schema change, weather classifier, inference from low visibility, air-quality/smoke claim, or change to weather labels, event evidence or selected-time authority.
- No broad conversion of other worlds or scenes, new scene pack, new asset family, full-screen tint, volumetric ray marching, true atmospheric transport, lighting retuning or OX-LS surface double attenuation.
- No new weather category or behavior for rain, snow, storm, cloud, wind or celestial roles. Reuse accepted predecessor behavior and evidence where unchanged.
- No automated tests, broad suite, lint, benchmark or unrelated contract checks without explicit owner authorization.

## Dependencies and invariants

- OX-ATM.5 and OX-ATM.5a are DONE and published. Their precipitation semantics, Park depth fields and cloud visibility remain unchanged.
- Existing canonical records independently retain event lists, selected event identity, visibility values and evidence. Renderer mapping cannot mutate or relabel those facts.
- `AtmospherePreviewStrengthProfile` is explicitly synthetic and preview-only. Production strength must not silently reuse its selected-hour curve.
- Keep exact selected-instant ownership in the screen; derive scene values from the selected reading, not wall-clock or draw-loop timing.
- Preserve reduced-motion behavior and bounded draw allocations. Do not introduce per-frame object creation or extra source reads.

## Acceptance criteria

1. An owner-approved explicit source event activates only its documented scenic treatment; visibility-only low values do not activate it.
2. Missing, invalid, zero and boundary visibility values remain finite and within the 0.30 maximum blend cap. Missing/invalid visibility follows the positive event-only fallback; visibility strength is monotonic non-increasing as visibility increases. Raw source facts remain unchanged.
3. The veil has a named depth/plane owner and never covers mandatory UI or duplicates cloud, precipitation or OX-LS attenuation.
4. Clear, unknown, non-fog and unsupported states retain the accepted neutral production path. Existing rain/snow, cloud tracks/lighting, selected-time behavior and preview labeling remain intact.
5. Installed supported-event and neutral comparisons demonstrate the accepted depth, hierarchy and text readability. A source-derived logic check or an unobserved-event note does not satisfy visual acceptance. If no actual supported event can be installed, stop and return the exact evidence gap for owner direction; do not claim the slice's visual exit or close it as done until the owner resolves the fixture/evidence gap.
6. Record actual rendering/resource and responsiveness observations; add no unbounded pass or per-frame allocation.

## Authorized verification proposal

- Source review of event/visibility evidence projection, Park call sites, pass ownership and unchanged shared consumers.
- Focused pure mapping tests for event authorization, visibility boundaries, missing/invalid input and neutral states. **Not yet authorized**; owner must explicitly authorize the exact command before running automated tests.
- Build and install an approved release candidate and capture one supported fog/haze state plus a neutral control in Urban Park, with actual selected instant and source evidence. This installed verification is proposed for Gate 1 approval; do not substitute a debug mockup for installed evidence.
- The installed supported-event comparison is required for visual acceptance. If no actual supported release event is available, record the attempted source/fixture and exact gap, then stop for owner direction; synthetic production inputs or preview-only captures cannot satisfy this criterion.
- Reuse valid OX-ATM.4/.5/.5a and OX-LS evidence for unchanged behavior. No broad matrix, general performance benchmark or unrelated lint/test run.

## Evidence targets

- `.codex/test-artifacts/232-ox-atm6-fog-haze-visibility/README.md` with exact selected time, source event and visibility values/evidence, capture identifiers, verification commands and outcomes.
- Raw installed supported/neutral captures where the supported release fixture makes them available; state unavailable event cases explicitly.
- Source-linked selected-time projection and mapping notes, including preserved support/evidence, the exact curve and fallback proposal, the 0.30 cap, and single attenuation ownership; plus focused test output only if authorized.
- After implementation, Gate 2 behavior and UI-artwork documentation must reflect actual source and installed results. No boards are required for drafting or approving Gate 1.

## Risks and boundaries

- The combined source event `HAZE_SMOKE` does not distinguish haze from smoke in its stable identity. Its approved visual use does not imply a smoke claim.
- Source data may not provide a stable installed fog/haze replay on the target build. If no actual supported event can be installed, do not claim installed visual acceptance or synthesize a production source state; return with the exact evidence gap for owner direction.
- A one-plane veil may be sufficient. Do not add a second depth treatment unless source and installed evidence show a meaningful separate plane need and Gate 1 explicitly includes it.

**Context target:** 45–60%. Keep this cycle within the OX-ATM.6 Park fog/haze boundary; material scope expansion returns to Gate 1.


## Post-publication closeout (2026-12-23)

Gate 3 owner approval and publication outcome: commit `5e3f1a53c8d771d1c5b137fcebcc887ba1056c50` on `origin/main`, verified after push. Approved message: `feat(scene): render source-authorized Park fog and haze veil`. The owner approved the exact candidate, message, remote, and branch in conversation. That message has no Gate3 provenance trailers, so the repository’s portable Git-trailer recovery cannot independently reconstruct the approval; the commit was not rewritten because that would change the approved message. The owner decision and observed remote result are recorded in `.codex/approvals/232-ox-atm6-fog-haze-visibility-publication-decision.md`. No automated tests or performance/resource profiling were run. The installed comparison uses labeled SIMULATED DEBUG replay data and visually samples 0.3 km visibility only.
