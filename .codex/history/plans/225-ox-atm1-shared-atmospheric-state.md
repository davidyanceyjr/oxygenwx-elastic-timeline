# Cycle plan — 225-ox-atm1-shared-atmospheric-state

State: CLOSED
Plan maturity: FINAL
Cycle ID: `225-ox-atm1-shared-atmospheric-state`
Roadmap items: OX-ATM.1
Objective: Define and project supported selected-time atmospheric inputs into existing Urban Park weather roles without changing visible behavior.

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
  "cycle_id": "225-ox-atm1-shared-atmospheric-state",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.1",
      "depends_on": [
        "OX-LS.7"
      ],
      "status": "DONE",
      "exit": "One documented, traceable atmospheric projection supplies Urban Park's existing weather roles. Supported zero and unknown remain distinguishable, and selected-time/source validity is preserved. Park role counts, clear/unknown behavior, and visible baseline remain unchanged. No additional provider reads, parallel weather classification, or lighting-state ownership is introduced. Subsequent leaves can consume the contract without reading provider implementation.",
      "outcome": "Documented the existing selected-time atmospheric projection and shared Park weather decision; source tracing found no production defect or code delta. Existing supported zero, missing and non-zero cloud evidence and the unchanged visible baseline are recorded.",
      "evidence": [
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.md",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.dot",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.svg",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.png",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.md",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.svg",
        ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Owner",
      "approved_on": "2026-12-21",
      "sha256": "08455540aa21b91059b14d20b92bab97f6c0def67b2a699069bc6c6cb41df019",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
            "sha256": "7b72778ace08f7f2f611fb1db5658d8e04d9c38cae2cb1305b7343e9e1bfeada"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.md",
            "sha256": "13bd0b20fa322c34a70eeb71189a384327710bfc75163434cd874a4f44d3c04d"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.dot",
            "sha256": "a5670d24ae0d6776d01493199b9d5c0c8a9363b22cea1b10efa230939b935da4"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.svg",
            "sha256": "ceec2f6aeafba1ce9b610c8ea6e09a59a9714c04693bd292e8ff148f1611b0a7"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.png",
            "sha256": "0305057f1fbc60f3bb9ad307c4b549094be0dfaeb99366e25ba76b80c081f7ec"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
            "sha256": "7b72778ace08f7f2f611fb1db5658d8e04d9c38cae2cb1305b7343e9e1bfeada"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.md",
            "sha256": "860668764776fae38c1f46639608f84172dc4127e0bc66eda1a8cad084bbb75e"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.svg",
            "sha256": "99a3b47670161089185ccca8f3629d1d59ac6ed25332d2ef619798a38dece5b2"
          },
          {
            "path": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.png",
            "sha256": "3074409bb3a410fd5827879e4ffefefae003c1b5fa7917f2315639800dfc9711"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "Owner",
      "approved_on": "2026-12-21",
      "approved_candidate_sha256": "d8f9ca0509bd9b4d623af9a7b67ca61ea6b51bc886118a085212ca36173cb52c",
      "base_commit": "05f0753487089613f463d6a66bdb68bea016bbed",
      "remote": "origin",
      "branch": "main",
      "commit_message": "docs(scene): record shared Park atmospheric contract",
      "commit_sha": "0790b242c42a8ee78e60bc9c402e52ec5f9ff304",
      "remote_branch_verified_sha": "0790b242c42a8ee78e60bc9c402e52ec5f9ff304",
      "verified_on": "2026-12-21"
    }
  },
  "closeout": {
    "closed_on": "2026-12-21",
    "summary": "OX-ATM.1 characterized and documented the existing selected-time atmospheric projection for Urban Park. Conditions, supplied cloud cover, rain and snowfall intervals already flow through one SceneReading and SceneWeatherDecision. OX-05 supplied zero/non-zero facts and the SG.4 expected-missing point remain distinguishable with correct valid-time evidence. No production code or visible behavior changed; the accepted OX-LS.7 baseline remains applicable. Gate 2 behavior and UI documentation is owner-approved. The approved documentation candidate is published on origin/main as 0790b242c42a8ee78e60bc9c402e52ec5f9ff304.",
    "verification": [
      "python3 -B scripts/dev.py workflow — PASS; cycle workflow scaffold validated at DOCUMENT and PUBLISH transitions.",
      "git diff --check — PASS; no whitespace errors in the non-ignored worktree diff.",
      "git diff --cached --check — FAIL only on three intentional trailing spaces for Markdown hard breaks in the cycle evidence README; no other whitespace findings.",
      "dot -Tsvg behavior-board.dot -o behavior-board.svg — PASS; editable behavior diagram rendered.",
      "dot -Tpng -Gdpi=150 behavior-board.dot -o behavior-board.png — PASS; behavior board PNG rendered.",
      "rsvg-convert -o ui-artwork-board.png ui-artwork-board.svg — PASS; UI board rendered with actual OX-LS.7 captures.",
      "./gradlew :app:assembleDebug — NOT RUN; no production source delta.",
      "Automated tests — NOT RUN; not authorized by the plan.",
      "Fresh installed capture — NOT RUN; no production source delta; accepted OX-LS.7 baseline remains applicable.",
      "Gate 3 commit and push — PASS; origin/main verified at 0790b242c42a8ee78e60bc9c402e52ec5f9ff304 on 2026-12-21."
    ],
    "evidence_directory": ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "225-ox-atm1-shared-atmospheric-state",
  "slice_ids": [
    "OX-ATM.1"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.dot",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.svg",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.png",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.svg",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Documentation package owner-approved on 2026-12-21; visible baseline remains applicable and no production code changed."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Selected OX-ATM.1 as the sole NEXT slice and recorded the owner sequencing decision.",
    "Reviewed the roadmap, controlling authorities, existing selected-time projection path, and OX-LS.7 predecessor evidence.",
    "Prepared the final bounded OX-ATM.1 plan for Gate 1 owner review.",
    "Revised the plan to state its delta against the existing SceneReading projection and specify cloud-cover support evidence.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-ATM.1 after Gate 1.",
    "Traced the existing SceneReading and Park weather decision path; no production projection defect or code delta was found.",
    "Documented the supported zero, expected-missing and supported non-zero cloud-cover cases from existing OX-05 and SG.4 fixtures.",
    "Rendered the behavior and UI baseline documentation package with source-mapped evidence and limitations.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved the complete Gate 2 behavior and UI artwork package; workflow manifest records both artifact fingerprint sets.",
    "Closed slice OX-ATM.1 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.dot",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.svg",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.png",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.svg",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.png",
    ".codex/history/225-ox-atm1-shared-atmospheric-state.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/history/plans/225-ox-atm1-shared-atmospheric-state.md",
    ".codex/history/225-ox-atm1-shared-atmospheric-state.md",
    ".codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Owner reviews the exact Gate 3 Git candidate, commit message, origin remote, and main branch; do not commit or push before explicit approval."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Outcome

Establish and document one typed, selected-time atmospheric input contract for
the existing Urban Park weather roles. The current `SceneReading` already
projects conditions, cloud cover, rain amount, and snowfall with their support
and source-time metadata; `SceneWeatherDecision` already resolves the shared
weather meaning consumed by Park composition. OX-ATM.1 therefore first
characterizes and records this existing contract. It adds or changes
production projection code only if source tracing identifies a specific
current Park role input or support-semantic defect. Wind, visibility, snow
depth, and explicit fog/haze source facts are documented for later consumers;
they do not justify new Park projection fields in this slice without a current
consumer. Keep catalog facts as the source of truth and presentation and
lighting ownership at their established boundaries.

### Scope

- Trace the current path from `CatalogTimelinePresentation` through
  `SemanticSceneGenerator` / `SemanticScenePlan.evaluate`, `SceneReading`,
  `SceneWeatherDecision.resolve`, and `LivingUrbanParkTheme.compose`.
- Trace the actual current role inputs separately from fields that are only
  inventoried for later work. Record that current Park weather decisions
  consume supported conditions, supplied cloud cover, and supported rain and
  snowfall intervals; document phenomena and precipitation rate as existing
  selected-time fields without treating them as current Park role inputs.
  Record units, point or interval support, source-valid time, carried versus
  supplied evidence, and missing versus supported zero.
- Do not add projection fields unless the source trace identifies a specific
  current Park role input missing from the existing projection. Keep source
  facts distinct from artistic controls. Preserve the existing
  one/two/three cloud-role decision and current clear, unknown, rain, snow, and
  storm outcomes.
- Trace supported wind speed and direction, visibility, supplied snow depth,
  and explicit fog/freezing-fog/haze categories as canonical source facts;
  document their availability and valid-time semantics for downstream slices.
  Do not add a Park effect or extend the projection for a field with no current
  consumer. Keep forecast snow depth distinct from snowfall and do not infer
  frost from temperature.
- Preserve exact selected-instant authority and source provenance. Any new
  selected-time lookup must use the existing supported-point/interval path and
  must not introduce another provider read.
- Document the final atmospheric contract and evidence in the cycle evidence
  directory.

### Exclusions

- No artwork, color, cloud movement, precipitation, fog, haze, wind, or other
  visible-effect changes. No role-count changes.
- No provider/API/query, catalog schema, source-adapter, or timeline changes.
- No parallel weather classifier, provider DTO access from presentation,
  formatted-label parsing, inferred normalized physical values, or new
  lighting-state ownership.
- No First City migration or other-world changes; no OX-ATM.2 or later slice.
- No automated tests in this plan. Automated tests require separate explicit
  owner authorization under `AGENTS.md`.

### Interfaces and invariants

- `SemanticScenePlan.evaluate(selectedInstant)` remains the only selection
  boundary for typed catalog scene readings; it does not move or interpolate
  the selected instant.
- `SceneReading` retains each field's independent evidence and source-valid
  time. A supplied zero stays distinct from expected-missing, unsupported,
  and carried evidence.
- `SceneWeatherDecision.resolve` remains the shared weather decision point;
  lighting continues to consume the same selected reading and cloud decision.
- The existing Park composition receives the decision without new provider
  dependencies. Existing semantics for supported clear/partly-cloudy/cloudy
  dry states and unknown states remain intact.

### Acceptance

1. A source-mapped note identifies the fields already projected for current
   Park roles, any trace-proven production delta (or explicitly records that
   none is needed), units, support kind, source-valid-time behavior, and
   supported/missing/zero cases. It separately lists inventoried fields with
   no current Park consumer.
2. Source tracing shows Park atmospheric roles consume one selected-time
   projection and do not make additional provider or catalog reads.
3. For `cloudCoverPercent` as a supported point field, the evidence note traces
   (a) a supplied zero, (b) an expected point with no supplied value, and (c) a
   supplied non-zero value through `SceneReading` and the existing cloud
   decision. Record each point's expected slot, source-valid time, evidence,
   and representative-cell status. Existing candidate source states are the
   zero and non-zero cloud-cover facts in
   `DebugOx05DepthOrderingFixture`, and the expected-missing cloud-cover point
   in the SG4 gap replay used by `SharedSceneWeatherDecisionTest`; confirm the
   actual catalog/fixture facts and selected instants during source tracing.
   Do not manufacture a state. Preserve the independent source-valid-time and
   representative-cell rules for other mapped fields as applicable.
4. Existing Park role count and clear/unknown/rain/snow/storm decisions are
   unchanged, and First City composition/lighting ownership is not modified.
5. The final visible comparison records no intended change and confirms the
   accepted baseline remains applicable. If implementation changes a visible
   result, stop and return to Gate 1 for scope review.

### Verification authorized by this plan

- Review source paths and mappings against canonical catalog facts, field
  support, and existing decisions. Record the concrete source paths and line
  references used in the evidence note.
- If the source trace justifies a production code change, build the debug
  candidate with `./gradlew :app:assembleDebug` and record pass/fail/not-run
  with the exact command. If the accepted delta is documentation only, record
  the build as not run. This plan authorizes the build only; it does not
  authorize automated tests.
- Compare before/after installed states for representative supported and
  missing/unknown atmospheric inputs when the installed route can set those
  states. Reuse accepted cycle 223 clear/cloudy/bright-Moon pairs only where
  the exact state and app revision make them applicable. Capture fresh actual
  installed evidence for any required state that is not covered. Do not use a
  mockup or source inference as visual evidence.
- Run `python3 -B scripts/dev.py workflow` and `git diff --check` at the
  appropriate stage boundaries. These validate workflow and patch formatting;
  they do not replace product acceptance.

### Evidence and documentation

- Evidence target: `.codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md`, with source mapping, verification commands/results, applicable installed before/after evidence, and limitations.
- Closeout target: `.codex/history/225-ox-atm1-shared-atmospheric-state.md`.
- Archived plan target: `.codex/history/plans/225-ox-atm1-shared-atmospheric-state.md`.
- At Gate 2, document actual implemented behavior and applicable visible
  results. Obtain owner approval for the complete documentation package before
  publication preparation.

### Risks and unresolved owner decisions

- If a required value is not available through the current canonical catalog
  and selected-time support boundary, stop; provider or catalog expansion is
  outside this slice.
- The installed debug route may not expose every cloud-cover evidence state.
  First check existing catalog/fixture records for a supplied zero, an
  expected-missing point, and a supplied non-zero point. Use source-derived
  traces for these acceptance cases when installed states are unavailable;
  any case with no existing real catalog/fixture evidence remains an explicit
  gap for bounded owner direction rather than invented data.
- No unresolved product decision is assumed by this plan. Gate 1 approval must
  bind to this exact plan content and its authorized verification.
- Context target is 40–55% for implementation. Stop if resolving missing data
  requires provider expansion; return that requirement for owner direction.
