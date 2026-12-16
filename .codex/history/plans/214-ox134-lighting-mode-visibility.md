# Cycle plan — 214-ox134-lighting-mode-visibility

State: CLOSED
Plan maturity: FINAL
Cycle ID: `214-ox134-lighting-mode-visibility`
Roadmap items: OX-134
Objective: Make six selected-time lighting modes clearly visible in Urban Park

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
  "cycle_id": "214-ox134-lighting-mode-visibility",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-134",
      "depends_on": [
        "OX-131",
        "OX-132"
      ],
      "status": "DONE",
      "exit": "On the installed Urban Park scene, captures at representative selected instants show all six modes as clearly distinguishable while preserving smooth transitions during timeline scrubbing. Daylight varies continuously through morning, noon, and afternoon. Lighting follows the selected instant without wall-clock drift; OX-131 location, event, phase, and missing-event behavior remain unchanged; weather meaning, readable forecast facts, and timeline interaction are preserved. Approved behavior and UI artwork documentation describe the actual implementation and installed results.",
      "outcome": "Implemented the six selected-time lighting modes in Urban Park. Installed Pixel 3 XL captures show dawn, sunrise, morning, midday, afternoon, sunset, dusk, and night with selected-time verification; behavior and UI artwork boards received Gate 2 approval. Gate 3 publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md",
        ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
        ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md",
        ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-dawn-final.png",
        ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-night-final.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-15",
      "sha256": "5d413485ad513b3608118a07f93487d491876425a114a9018a632113173d53a6",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-15",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
            "sha256": "cf54b54de097a69ad0813ddf7bd54fd1fcdd4cf21984d0a130991de2b6604de2"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-15",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md",
            "sha256": "2a9a2fe42f1c7c44eeda1b441b950e229e601ad54d7935028b7894fe231286e1"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "pending"
    }
  },
  "closeout": {
    "closed_on": "2026-12-15",
    "summary": "Prepared OX-134 closeout after the installed lighting implementation and Gate 2 board approval. Eight selected-time captures cover dawn, sunrise, three daylight positions, sunset, dusk, and night. Gate 3 publication remains pending; this record does not claim successful publication.",
    "verification": [
      "PASS — python scripts/dev.py run --serial 8AKY0M32X (build, install, launch).\\nPASS — git diff --check.\\nPASS — installed Pixel 3 XL selected-time captures and UI hierarchy evidence.\\nNOT RUN — automated tests, per the approved plan."
    ],
    "evidence_directory": ".codex/test-artifacts/214-ox134-lighting-mode-visibility/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "214-ox134-lighting-mode-visibility",
  "slice_ids": [
    "OX-134"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
    ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_documentation_review_pending_owner_approval",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner approved the six-mode direction and Urban Park target; owner selected OX-134 as sole NEXT on 2026-12-15."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed OX-131 and OX-132 source, contracts, installed evidence, and their dependency boundary; no new preimplementation boards are required under the three_gate profile.",
    "Completed the bounded draft with six mode definitions, scope, exclusions, dependencies, acceptance, installed evidence, and authorized verification. Automated tests remain unauthorized.",
    "Final plan approved at Gate 1 on 2026-12-15.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-134 after Gate 1.",
    "Implemented selected-time lighting modes and verified a successful build/install/launch on the connected Pixel 3 XL; automated tests were not run.",
    "Captured final installed lighting states with matching UI hierarchy evidence and prepared behavior/UI artwork boards for Gate 2 owner review.",
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.dot",
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.svg",
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.png",
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
    ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.svg",
    ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.png",
    ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 2 behavior and UI artwork approved by owner on 2026-12-15.",
    "Closed slice OX-134 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-dawn-final.png and selection XML",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-sunrise-final.png and selection XML",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-daylight-morning-final.png, after-daylight-midday-final.png, after-daylight-afternoon-final.png and selection XML",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-sunset-final.png, after-dusk-final.png, after-night-final.png and selection XML",
    "python scripts/dev.py run --serial 8AKY0M32X: PASS; git diff --check: PASS; automated tests: NOT RUN",
    "Installed Pixel 3 XL captures and selection XMLs verify dawn, sunrise, morning, midday, afternoon, sunset, dusk, and night; build/install/launch and git diff --check pass; automated tests not run.",
    "Candidate includes only OX-134 implementation, roadmap/cycle records, approved board source/render files, and final installed evidence; existing user deletions remain outside the candidate.",
    ".codex/concepts/OX-134-lighting-mode-visibility/behavior.md",
    ".codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.md",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-dawn-final.png",
    ".codex/test-artifacts/214-ox134-lighting-mode-visibility/after-night-final.png",
    ".codex/history/214-ox134-lighting-mode-visibility.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/214-ox134-lighting-mode-visibility.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Readiness and authority

- The owner approved the six-mode direction and Urban Park target, then selected OX-134 as the sole `NEXT` item on 2026-12-15. This opens the planning cycle only; implementation requires Gate 1 approval of this exact plan.
- OX-131 and OX-132 are complete dependencies. OX-131 supplies the selected-instant solar reading and existing phase/event semantics. OX-132 supplies six selected-time sky tints in Urban Park and preserves OX-131 behavior. Their installed references are `.codex/test-artifacts/202-ox131-solar-position/` and `.codex/test-artifacts/203-ox132-sun-stage-visuals/`.
- The current screen capture mentioned in discussion was not attached. Plan against the main Urban Park scene and compare actual installed states against the OX-132 evidence at execution.

### Bounded outcome

Make the main Urban Park scene's time-of-day lighting visibly legible through six modes:

1. **Night** — deep, cool sky using the existing restrained night treatment.
2. **Dawn / blue hour** — cool, dim sky beginning to lighten near the horizon.
3. **Sunrise / warm morning** — warm horizon and soft morning light.
4. **Daylight** — brighter, clearer scene; morning, noon, and afternoon vary gradually with solar position.
5. **Sunset / warm evening** — warm light shifting toward deeper sunset color.
6. **Dusk / blue hour** — cooling, dimming sky fading toward night.

The mode names describe visual treatments, not new forecast categories or hard clock switches. Reuse OX-131's selected `Instant`, solar position, and supplied event pair, and OX-132's visual stage projection where it supports the agreed modes. Preserve smooth interpolation while scrubbing. Dawn and dusk may share the blue-hour palette family while retaining their opposite lightening/darkening direction.

### Scope and exclusions

- Limit behavior and rendering changes to the main Urban Park selected-time sky/lighting presentation and its focused presentation mapping.
- Keep selected-time authority, canonical location, solar event selection, OX-131 `DAY`/`DAWN`/`DUSK`/`NIGHT`/`UNAVAILABLE` semantics, Sun/Moon paths and scene depth, weather interpretation, forecast facts, and timeline gestures unchanged.
- Treat tint and lighting as illustrative artwork, not a forecast or measured atmospheric observation.
- Do not add provider fields, event-time inference, new controls or labels, or changes to other themes, lunar/weather artwork, location handling, or timeline layout.

### Acceptance and evidence

- Actual installed Urban Park captures at representative instants show the six modes clearly enough to distinguish adjacent states.
- Daylight examples show gradual morning-to-noon-to-afternoon variation without adding discrete modes.
- Direct selected-time scrubbing across dawn, daylight, sunset, dusk, and night follows the selected instant and transitions smoothly, without wall-clock drift.
- OX-131 solar semantics, weather meaning, readable forecast facts, and existing timeline interaction remain intact.
- Record screenshots, device/selection details, source observations, actual commands and results, and any unreachable state under `.codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md`. Closeout target: `.codex/history/214-ox134-lighting-mode-visibility.md`.
- After implementation, prepare behavior and UI artwork boards from the actual installed result for Gate 2. Proposed directory: `.codex/concepts/OX-134-lighting-mode-visibility/`.

### Verification authorization

- Authorized for this slice: focused source review; `python scripts/dev.py run --serial 8AKY0M32X` to build, install, and launch on the Pixel 3 XL if it is available; actual screenshot capture and direct timeline scrubbing of the listed states; `git diff --check`.
- Automated tests are **not authorized** by the current plan and must not be run. Broad RTL, TalkBack, accessibility, performance, and system/environment matrices are out of scope.
- If the device or a representative state is unavailable, record the exact command/state as NOT RUN and why; do not substitute a mockup for installed evidence.

### Risks and unresolved items

- OX-132 already records six visible sky-tint stages. The implementation review must show how the agreed six-mode grouping improves perceptibility and includes night/dusk while reusing that work, rather than duplicating it.
- Recheck device availability at execution. No installed before/after capture for the newly discussed screenshot is available in this workspace.
- No other owner decision is open for this bounded plan. Gate 1 approval remains pending for this exact plan file and verification scope.
