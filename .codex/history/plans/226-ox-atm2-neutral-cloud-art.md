# Cycle plan — 226-ox-atm2-neutral-cloud-art

State: CLOSED
Plan maturity: FINAL
Cycle ID: `226-ox-atm2-neutral-cloud-art`
Roadmap items: OX-ATM.2
Objective: Create four neutral reusable cloud masters for the existing Urban Park instances while preserving current normalized placement, track identities, clipping, wrap, and renderer behavior.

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
  "cycle_id": "226-ox-atm2-neutral-cloud-art",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.2",
      "depends_on": [
        "OX-ATM.1"
      ],
      "status": "DONE",
      "exit": "Four owner-approved neutral cloud masters for source variations 0–3 are stored under Park resources. All 13 existing instances retain their current role, normalized position, nominal size, source silhouette and track wrap/clipping behavior through a documented raster registration. Alpha expresses coverage only; no response masks are added without an approved OX-ATM.3 consumer. Actual dimensions, bounds, encoded sizes, RGBA_8888 decoded memory, provenance and reproducible preparation are recorded. Production renderer and visible behavior are unchanged.",
      "outcome": "Created and verified four neutral reusable cloud masters for source variations 0–3, mapped to all 13 existing Urban Park instances with current registration, role, normalized placement, track repeat, clipping, and renderer behavior unchanged. Static source and actual-asset review documentation is complete; Gate 2 behavior and UI/artwork packages are owner-approved. Publication remains pending Gate 3.",
      "evidence": [
        ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
        ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.md",
        ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/ui-artwork-board.md",
        ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/asset-compositing-placement-review.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Owner",
      "approved_on": "2026-12-21",
      "sha256": "1d4a1960c77f905b4b11287cd04eb2979550e179881f4ef1ee66efedc6a87656",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
            "sha256": "1440cbacc91deea94d8b31515f0ec1bc50043d64764193d83859cc6e7066b97f"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.md",
            "sha256": "4960d07ff04b0c6d9dbb337b88bf687db1b049d4ec462e7cb91a43da7dd6e753"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.svg",
            "sha256": "d9973a68a314ac86e3b3d6723da14f2438d3726bbed5b0fd8c34d5a2ae20f831"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.png",
            "sha256": "4245c87381e44bb2d7bbd3b60a2461be6af0f9ccb170e15c67b7f06ecfaf6b2c"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
            "sha256": "1440cbacc91deea94d8b31515f0ec1bc50043d64764193d83859cc6e7066b97f"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/ui-artwork-board.md",
            "sha256": "963ca193fd63ff549f8f9ffb074e5785e1776f26b015359871c05d6bd52f33fa"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/asset-compositing-placement-review.svg",
            "sha256": "0b3e25980d0fb9c9881c85fefca53b18b763d713696c44f48678a333a8f2fbe9"
          },
          {
            "path": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/asset-compositing-placement-review.png",
            "sha256": "d021c2731272a718a51759a7bec294bd2ba164279961798870bee6d6180fbb5a"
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
    "closed_on": "2026-12-21",
    "summary": "Completed the approved OX-ATM.2 asset-only scope: four neutral reusable cloud masters for source variations 0–3, with source geometry, all 13 existing instance mappings, raster registration, alpha coverage, resource budgets, and reproducible source recorded. Gate 2 behavior and UI/artwork documentation packages were shown on DISPLAY=:0 and approved by the Owner. No renderer or runtime code changed. The prepared closeout does not claim publication; Gate 3 remains pending.",
    "verification": [
      "PASS — python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/prepare_cloud_masters.py; generated all four raster masters from editable SVG sources.",
      "PASS — python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/inspect_cloud_masters.py; dimensions, RGBA data, alpha bounds, transparent RGB, and encoded/decoded budgets meet the approved contract.",
      "PASS — python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/render_review.py; actual masters rendered over contrasting fields and the actual Park plate with source placement, track repeats, and top-40% clip.",
      "PASS — repeated preparation reproduced the captured PNG SHA-256 values.",
      "PASS — python3 -B scripts/dev.py workflow after Gate 2 approval; three-gate workflow validates.",
      "PASS — git diff --check on the publication candidate preparation.",
      "PASS — behavior and UI/artwork boards shown with feh on DISPLAY=:0 and approved by Owner on 2026-12-21.",
      "NOT RUN — automated tests, build, install, and device capture; excluded by the approved plan."
    ],
    "evidence_directory": ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "226-ox-atm2-neutral-cloud-art",
  "slice_ids": [
    "OX-ATM.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.png",
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/asset-compositing-placement-review.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner approved the four-master exception for source variations 0–3; current instance placement, role and rendering behavior remain unchanged.",
    "Use 1024 × 320 RGBA_8888 PNGs in drawable-nodpi; cap encoded size at 350 KiB each and 1.4 MiB total, decoded size at 1.25 MiB each and 5 MiB total.",
    "Use neutral pale-gray cloud material with restrained non-directional texture; alpha 0–255 denotes shape coverage only. Do not create separate response masks.",
    "Register the nominal source rectangle within each padded master and preserve the source path overhang, stable nominal top-left/baseline, track wrap and 40% cloud clip.",
    "Owner approved the four-master exception and recommended artwork, coverage-alpha, registration, and budget contract.",
    "Gate 2 approval records fingerprint the complete behavior and UI/artwork documentation packages; owner and approval date remain unchanged."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Final bounded plan prepared from the owner's approved recommendations.",
    "Finalized OX-ATM.2 plan with four source-variation masters and exact resource/alpha limits.",
    "Reviewed OX-ATM.2 slice scope and implementation boundary; three-gate workflow defers boards to Gate 2.",
    "Completed final bounded plan; verification is limited to static asset inspection and whitespace review.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-ATM.2 after Gate 1.",
    "Created and verified four neutral cloud masters; all approved resource, registration, alpha and mapping criteria are met.",
    "Prepared source-derived behavior mapping and actual-asset UI/artwork review boards from the generated masters.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Recorded Owner Gate 2 approval fingerprints for the behavior and UI/artwork documentation packages.",
    "Closed slice OX-ATM.2 as DONE.",
    "Cycle closeout summary and verification archived.",
    "Corrected the recorded Gate 2 package fingerprints to include every approved documentation file."
  ],
  "evidence": [
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md",
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.md",
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/ui-artwork-board.md",
    ".codex/test-artifacts/226-ox-atm2-neutral-cloud-art/asset-compositing-placement-review.png",
    ".codex/history/226-ox-atm2-neutral-cloud-art.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/226-ox-atm2-neutral-cloud-art.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Approved scope

Create four reusable transparent PNG masters, exactly one for each existing `drawStorybookCloud` variation value 0–3. The current 13 instances map to variations 0/1/2/3 at counts 2/4/5/2, in their existing three roles and positions. The owner-approved exception to the roadmap's initial three-master cap preserves all four source silhouettes. Do not compose whole layers into atlases or role sheets.

Use a neutral pale-gray material with restrained, non-directional texture, generated reproducibly and clipped to each source path. Do not bake day/night hues, directional highlights, cast shadows, or physical optical claims. Store master alpha as straight PNG coverage (0 fully transparent, 255 fully covered). No companion response masks are needed in this slice; OX-ATM.3 owns lighting response and may define a separate mask contract if an actual consumer requires one.

Raster contract: 1024 × 320 px, RGBA_8888, `drawable-nodpi`, one scale only. Encoded budget: ≤350 KiB per master and ≤1.4 MiB total. Decoded budget: 1,310,720 bytes (1.25 MiB) per master and 5,242,880 bytes (5 MiB) total. The nominal source rectangle is registered within the padded bitmap so rasterization preserves the path's original small vertical overhang beyond its normalized placement box. Record this rectangle, the nominal top-left anchor and baseline, active pixel bounds, and the exact scale/offset equation used to map each existing normalized instance. Transparent pixels must contain zero RGB to prevent halos; describe how filtering behaves at the track wrap and against the top-40% clip.

Keep all runtime drawing, colors, movement, role selection, selected-time authority, clipping, and visible product behavior unchanged. Do not add masks, renderer integration, build/install/device work, or automated tests. Asset proof is static and source-derived.

## Acceptance and evidence

1. Four actual master PNGs preserve source variations 0–3 and map to all 13 existing cloud placements and sizes.
2. Each PNG meets the exact dimensions, alpha contract, per-file and aggregate budgets; metadata records encoded bytes and RGBA_8888 decoded memory.
3. A repeatable preparation script/source and evidence README record geometry provenance, texture method, bounds, registration, anchor, mapping, wrap/clip behavior, and exact commands/results.
4. Actual masters are reviewed over light and dark backgrounds for halos, RGB/alpha leakage and edge behavior. A static placement comparison against the actual Park sky band records the existing 40% clip and wraps; it is clearly labeled static asset proof, not installed behavior.
5. Production renderer files remain unchanged. Run only image inspection, changed-file review, and `git diff --check`; automated tests/build/install/device capture are not authorized.

## Approved boundaries

- In scope: four cloud PNG masters, deterministic preparation/inspection source, and cycle evidence/documentation.
- Excluded: masks, renderer/runtime changes, other worlds/assets, resource scales, scene-pack formats, tests/build/install/device capture, commit/push.
- Evidence target: `.codex/test-artifacts/226-ox-atm2-neutral-cloud-art/`; Gate 2 behavior and UI/artwork board package follows actual implementation results.

## Checkpoint

- Cycle state: PLANNED; Gate 1 plan approved, not yet activated.
- Stage: REVIEW.
- Completed: owner selected OX-ATM.2 as the next eligible roadmap slice; exact master mapping, appearance, resource budgets, alpha contract and scope are recorded above.
- Open: none.
- Next action: activate OX-ATM.2 and create the approved masters plus reproducible static asset evidence.
