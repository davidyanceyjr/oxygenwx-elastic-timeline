# Cycle plan — 237-ox-world2-neutral-receiver-eligibility

State: CLOSED
Plan maturity: FINAL
Cycle ID: `237-ox-world2-neutral-receiver-eligibility`
Roadmap items: OX-WORLD.2
Objective: Declare a scene-local neutral receiver resource and prove one eligible Park receiver and one excluded role through accepted lighting operations.

## Cycle roster and approval records

This cycle uses the `three_gate` workflow. Gate 1 binds to this plan; Gate 2
records actual behavior and UI artwork; Gate 3 binds publication.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "237-ox-world2-neutral-receiver-eligibility",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-WORLD.2",
      "depends_on": [
        "OX-WORLD.1",
        "OX-LS.7"
      ],
      "status": "DONE",
      "exit": "A scene-local receiver declaration routes the registered Park walkway mask to its existing eligible light and shadow operations. Background has no receiver mask or walkway response. Missing or invalid required receiver resources reject the Park candidate before draw; absent natural-source response omits only the directional pass. Matched installed eligible and no-source states retain mask alignment, alpha, Park appearance, selected-time facts, and timeline UI. Source evidence confirms nonreceiver exclusion, unchanged pass order, and no duplicate grade or shadow. The internal declaration and external-pack boundary are documented.",
      "outcome": "Registered the Park Foreground walkway as the eligible receiver and Background as a nonreceiver. Invalid required resources select the existing First City composition before Park draw entries. Existing response operations, pass order, blue-wall behavior, fixed contact shadows, and the timeline are preserved. Owner-approved Gate 2 docs include installed Sunny and no-source comparisons, with a 45-second Sunny selection difference and pixel-identical no-source Canvas.",
      "evidence": [
        ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
        ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md",
        ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
        ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.md",
        ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/candidate-build-install.txt"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-24",
      "sha256": "1a911af72fee1159fcfaf1bba40a361199ff5ea089aa7f80ebd2fa0835538413",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-25",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
            "sha256": "eb304016aac83fe179fb22460e6c0a6c7bdc2b84b5c7a9d14f02c9eba3c5b760"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.dot",
            "sha256": "17cc3feb00693c1a76bfcee00d2b494f3c0a861bf66629e7700b86fd6cad05fc"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
            "sha256": "6b0baf105bc664827d60a41fed3533f05c8929121988af0aad156c8ca0698a65"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.png",
            "sha256": "1e5e837d73e1ee6669497ad7bf7a8d141d4d198b99752c6426308e526f15ece0"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.svg",
            "sha256": "4bf1193c28b18e5ce6e6d502b455a6f4abd0014908c5972533f0342df384e558"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/candidate-build-install.txt",
            "sha256": "7d2196b554a21ed7c5809744d6739e49324a18b6e0ef35dc356aa3d296d84edc"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline-canvas.png",
            "sha256": "7b837f74b029f4ab376172de691f5e00f725aacd708efb534bdec4d0d4eddf79"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.json",
            "sha256": "6f4c2fe30a66850c00cd691bc10f5ae743ec3c7bc7a5bf40b0b6040bb5af087b"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.png",
            "sha256": "ab8bbc0791e9dfb12083f9b83831b6ffb5bf26625a79bb7565d5d304da182d97"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.xml",
            "sha256": "e4236f3dd91ceedbd79d355a8c432a82f85c77cdee485f3e73486e3b8a2b0826"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate-canvas.png",
            "sha256": "8da4aa412ca4c7c7f2fe7ed96757b907f11813d19d484c1dc77af108039d31ae"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.json",
            "sha256": "d71426d51c01ddae67795901e8cfba02076e16e632e064821305e6eacc77b047"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.png",
            "sha256": "f26b718bdf53072215feec6815d2d0f6cfe163dfd61dbadb9da0531d918a8912"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.xml",
            "sha256": "e4236f3dd91ceedbd79d355a8c432a82f85c77cdee485f3e73486e3b8a2b0826"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline-canvas.png",
            "sha256": "6859f6337946950c9d5f32f1c5b87f0cfee7d78b269e324907c70de41b3da523"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.json",
            "sha256": "6e2d2d9d137a99cebc014c7e675c96fffabbe5937d0c11654c5ce84abfe227e2"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.png",
            "sha256": "68f8e7f30745bc3d6c3abb354b4fbe6a6a46034805395c2882b86fac18692d6b"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.xml",
            "sha256": "a80653e023ae7aa2edae1c9d55fb7b8ccb2fec68adba822e6bcc5fb0efbf2942"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate-canvas.png",
            "sha256": "907aa49bd6f419e32449357dcb4fded35eb9c7d7149e4fc721639e2813c82dc8"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.json",
            "sha256": "131641fc05b9654a73dc02a6b40a7ef5dbd621a7bc6d4f5a4dcb8ac4d244e3e8"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.png",
            "sha256": "c30b55ede95b134066cf8c1710e19bc8555d2efa288b41e01e0f5b06140cb00e"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.xml",
            "sha256": "79506bfba5aba750a0865ce2258ef47c00162bbcaca794d77edabc0942c17621"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md",
            "sha256": "e1cb3e3fa9869c456093761afbd55f290674430740d1f2511c4bfde4ff0aa41c"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/resource-inventory.txt",
            "sha256": "9cc418959576f05d650835945cd7fa03cd6d364ffe1a6e0bc05582c7063db61f"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.md",
            "sha256": "a35667a79e26461ad5de513131e2985585f2b2e15b80499650064c3a8c059d66"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.png",
            "sha256": "1377f0b589d7489f16b1593ddab57f2744e37e740eb3ecb26dba395635b7074f"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.svg",
            "sha256": "dcdef744d5640967018b6439303863c35c70217db61143ea6f11a2db4f9fc74f"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-25",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
            "sha256": "eb304016aac83fe179fb22460e6c0a6c7bdc2b84b5c7a9d14f02c9eba3c5b760"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.dot",
            "sha256": "17cc3feb00693c1a76bfcee00d2b494f3c0a861bf66629e7700b86fd6cad05fc"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
            "sha256": "6b0baf105bc664827d60a41fed3533f05c8929121988af0aad156c8ca0698a65"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.png",
            "sha256": "1e5e837d73e1ee6669497ad7bf7a8d141d4d198b99752c6426308e526f15ece0"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.svg",
            "sha256": "4bf1193c28b18e5ce6e6d502b455a6f4abd0014908c5972533f0342df384e558"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/candidate-build-install.txt",
            "sha256": "7d2196b554a21ed7c5809744d6739e49324a18b6e0ef35dc356aa3d296d84edc"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline-canvas.png",
            "sha256": "7b837f74b029f4ab376172de691f5e00f725aacd708efb534bdec4d0d4eddf79"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.json",
            "sha256": "6f4c2fe30a66850c00cd691bc10f5ae743ec3c7bc7a5bf40b0b6040bb5af087b"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.png",
            "sha256": "ab8bbc0791e9dfb12083f9b83831b6ffb5bf26625a79bb7565d5d304da182d97"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.xml",
            "sha256": "e4236f3dd91ceedbd79d355a8c432a82f85c77cdee485f3e73486e3b8a2b0826"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate-canvas.png",
            "sha256": "8da4aa412ca4c7c7f2fe7ed96757b907f11813d19d484c1dc77af108039d31ae"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.json",
            "sha256": "d71426d51c01ddae67795901e8cfba02076e16e632e064821305e6eacc77b047"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.png",
            "sha256": "f26b718bdf53072215feec6815d2d0f6cfe163dfd61dbadb9da0531d918a8912"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.xml",
            "sha256": "e4236f3dd91ceedbd79d355a8c432a82f85c77cdee485f3e73486e3b8a2b0826"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline-canvas.png",
            "sha256": "6859f6337946950c9d5f32f1c5b87f0cfee7d78b269e324907c70de41b3da523"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.json",
            "sha256": "6e2d2d9d137a99cebc014c7e675c96fffabbe5937d0c11654c5ce84abfe227e2"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.png",
            "sha256": "68f8e7f30745bc3d6c3abb354b4fbe6a6a46034805395c2882b86fac18692d6b"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.xml",
            "sha256": "a80653e023ae7aa2edae1c9d55fb7b8ccb2fec68adba822e6bcc5fb0efbf2942"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate-canvas.png",
            "sha256": "907aa49bd6f419e32449357dcb4fded35eb9c7d7149e4fc721639e2813c82dc8"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.json",
            "sha256": "131641fc05b9654a73dc02a6b40a7ef5dbd621a7bc6d4f5a4dcb8ac4d244e3e8"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.png",
            "sha256": "c30b55ede95b134066cf8c1710e19bc8555d2efa288b41e01e0f5b06140cb00e"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.xml",
            "sha256": "79506bfba5aba750a0865ce2258ef47c00162bbcaca794d77edabc0942c17621"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md",
            "sha256": "e1cb3e3fa9869c456093761afbd55f290674430740d1f2511c4bfde4ff0aa41c"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/resource-inventory.txt",
            "sha256": "9cc418959576f05d650835945cd7fa03cd6d364ffe1a6e0bc05582c7063db61f"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.md",
            "sha256": "a35667a79e26461ad5de513131e2985585f2b2e15b80499650064c3a8c059d66"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.png",
            "sha256": "1377f0b589d7489f16b1593ddab57f2744e37e740eb3ecb26dba395635b7074f"
          },
          {
            "path": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.svg",
            "sha256": "dcdef744d5640967018b6439303863c35c70217db61143ea6f11a2db4f9fc74f"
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
    "closed_on": "2026-12-25",
    "summary": "OX-WORLD.2 implementation and owner-approved Gate 2 documentation are prepared for Gate 3 publication. The Park renderer validates registered resources and uses the selected First City fallback before submitting Park drawing entries when required resources fail. Existing lighting ownership, response order, artwork, and surrounding timeline remain intact. Publication approval and remote verification remain pending.",
    "verification": [
      "python scripts/dev.py build — PASS; debug build completed.",
      "python scripts/dev.py run --serial 8AKY0M32X — PASS; debug APK installed and MainActivity launched.",
      "git diff --check — PASS at implementation verification.",
      "Source review and resource inventory — PASS; invalid resource fallback source-reviewed, no failure fixture executed.",
      "Installed Canvas comparison — PASS; Sunny normalized MAE 6.71327e-5 with a 45-second selected-instant difference; no-source MAE 0 with identical pixels.",
      "Artifact metadata and whitespace validation — PASS; four JSON files parsed and nine text artifacts inspected.",
      "Automated tests — NOT RUN; excluded by the approved plan."
    ],
    "evidence_directory": ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "237-ox-world2-neutral-receiver-eligibility",
  "slice_ids": [
    "OX-WORLD.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.dot",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.svg",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/candidate-build-install.txt",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline-canvas.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.json",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-baseline.xml",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate-canvas.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.json",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/no-source-candidate.xml",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline-canvas.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.json",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-baseline.xml",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate-canvas.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.json",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/captures/sun-candidate.xml",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/resource-inventory.txt",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.png",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.svg"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner selected mask-grid registration on 2026-12-24: the walkway has no separate receiver anchor and both shadow anchors remain distinct.",
    "Owner selected the existing First City fallback inside the Park renderer on 2026-12-24; invalid required resources reject Park drawing before its entries are submitted."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented and verified the approved receiver declaration, source fallback, and installed evidence.",
    "Completed implementation and source/resource verification; installed eligible and no-source comparisons are documented.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved the complete 27-file behavior and UI artwork evidence package on 2026-12-25.",
    "Closed slice OX-WORLD.2 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/ui-artwork-board.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/candidate-build-install.txt",
    ".codex/history/237-ox-world2-neutral-receiver-eligibility.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/237-ox-world2-neutral-receiver-eligibility.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Plan facts and inputs

- The roadmap defines OX-WORLD.2 as a scene-local declaration for existing lighting and shadow operations, one registered Park receiver, and a noneligible role. It excludes pack manifest, validator, and installer changes.
- OX-WORLD.1 records Park plane and full-plane mask registration at 887 × 1774, normalized source-space anchors, and one shared center-crop transform. Commit `68b9c64b44209cc1c449947487b9393b5d0c94f2` carries its Gate 3 owner approval trailers; `git ls-remote origin refs/heads/main` returned that commit on 2026-12-24. The archived closeout describes the earlier prepublication checkpoint. Cycle 236 publication is verified; this cycle still requires its own Gate 1 approval.
- OX-LS.7's accepted implementation preserves the common scene-core draw operations and existing Park source-response ownership. `AtmosphericScene.kt` currently resolves walkway and blue-wall solar/lunar responses, contact shadows, and emitter passes at their existing layer positions.
- Source inspection may refine the declaration type and constructor boundary while retaining the failure and eligibility rules below.

### Scope

- Inspect the accepted OX-LS.2 through OX-LS.6 contracts and the Park walkway branch. Record its actual image and mask identity, dimensions, bounds, source-space anchor, layer, and response ownership.
- Add one app-internal scene-local receiver declaration for the walkway's role, registration inputs, and trusted decoded resources. Decode and resource lookup remain outside scene-core lighting decisions. Route the declared walkway to existing directional response and contact-shadow operations without changing their source policy or pass positions.
- Declare Background as a nonreceiver with no receiver mask or walkway-specific response. Its selected-time plane grade remains. The walkway image and mask are required; a nonreceiver's absent mask means receiver-specific operations are skipped. An eligible walkway with an absent mask is invalid, not an optional no-mask receiver.
- Validate required decoded resources, full-plane dimensions, mask bounds, and role association before constructing/submitting Park draw entries. Missing compiled app resources fail the build; runtime load or registration failure rejects the Park candidate before any Park draw entry executes. Do not substitute an unmasked directional pass. Record measured source/decoded dimensions and cost inputs without a universal maximum.
- When both natural-source resolvers return no response, omit directional tint and projected silhouettes for the walkway. Retain its ordinary plane grade and existing fixed contact shadows; this is the neutral natural-source fallback. Document the internal declaration and unimplemented external-pack boundary.

### Exclusions

- No new solar or lunar policy, response math, generalized renderer/scene graph, duplicated full-viewport grade, broader lighting coverage, new receiver/caster art, or reauthoring of Park artwork.
- No public scene-pack schema, external manifest/validator/installer/runtime loading, OX-PACK/OX-RUN behavior, water/weather surface, extra world, or arbitrary resource-budget ceiling.
- No timeline, selected-time, weather interpretation, accessibility, localization, or broad device matrix changes. Automated test additions or execution are outside this proposed authorization unless separately approved at Gate 1.
- If source inspection shows this boundary cannot reject an invalid Park candidate before drawing without a wider fallback route, or requires a new response policy, return the exact evidence for owner review before implementation continues.

### Invariants and interfaces

- Reuse `ScenePlaneStack`/`ScenePlaneTransform`; the walkway mask shares its owning foreground image's full source size and transform.
- `EnvironmentalLightingState`, the Park solar/lunar resolvers, emitter state, and scene-core helpers retain source and rendering authority. The receiver declaration provides resource and role eligibility only.
- Keep receiver operations clipped to mask and source alpha; preserve painted information, other depths, and current pass order.

### Proposed acceptance

1. A source-linked registration table records the walkway plane/image, mask, measured dimensions and bounds, source-space anchor, selected-time response owner, draw layer, decoded-cost inputs, and Background exclusion.
2. The declaration contains only needed resource, role, registration, and eligibility facts. The walkway reaches existing operations only with a valid required image and mask; Background has no receiver operation. Source review confirms mask/alpha clipping and unchanged response ownership.
3. Source review proves required runtime load/registration failure rejects the Park candidate before any Park draw entry executes. A missing compiled resource fails the build. The nonreceiver's absent mask skips receiver operations; an absent walkway mask rejects the candidate.
4. Matched installed before/after pairs cover one clear Sun-visible eligible state and one state with no eligible Sun or Moon directional response. The first shows unchanged mask alignment and alpha; the second shows the ordinary plane grade and fixed contact shadows without directional tint/silhouettes. Compare the scene Canvas, and record selected-time readout/timeline UI from paired metadata and hierarchies.
5. Source and installed evidence show coherent prior Park geometry, no duplicate grade/shadow, and unchanged protected information. Document the declaration and external-pack boundary with actual limitations.

### Proposed verification for Gate 1 authorization

- Source review: trace trusted resource load, pre-draw validation, receiver resolution, no-source fallback, Background exclusion, alpha/mask clipping, and selected-time response ownership. Record one invalid/missing disposition from source or a separately authorized fixture.
- Resource inspection: use `file`, `identify`, `sha256sum`, and source-derived dimensions for only the selected receiver inputs and relevant plane; record finite decoded-cost inputs without imposing a new budget limit.
- Installed visual check: after Gate 1 approval, build/install the debug app and capture two matched baseline/candidate Park pairs on the same device: a clear Sun-visible eligible receiver and a night state with no eligible natural directional response. Verify source eligibility for each selected instant; record selection metadata and UI hierarchies. Compare the actual scene Canvas and note its bounds. Confirm the selected-time readout and timeline remain present. If either state is unavailable without changing unrelated state, report it for scope disposition.
- No automated tests are proposed in this plan. If separately authorized, limit any test to the declaration's valid/invalid resource and eligibility boundary; do not run a broad suite.
- Record actual commands and PASS/FAIL/NOT RUN. Do not claim an installed comparison before it exists. Gate 2 behavior and UI boards will document actual implementation and visible results; both are marked pending by the roadmap.

### Evidence targets

- `.codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/README.md`
- `.codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/receiver-registration-table.md`
- Two actual before/after installed pairs with metadata and UI hierarchies, source/resource inventory, and the applicable behavior and UI artwork board package created at Gate 2.
- `.codex/history/237-ox-world2-neutral-receiver-eligibility.md` and archived plan `.codex/history/plans/237-ox-world2-neutral-receiver-eligibility.md` at closeout.

### Risks and planning limits

- **Visible change:** this is a structural declaration with existing visual response retained. A change in visible coverage or strength returns to Gate 1 for scope review.
- **Verification authorization:** the proposed debug build/install and two matched installed pairs require explicit Gate 1 authorization. Automated tests remain excluded unless separately authorized.
- **Context target:** 50–60%; use the OX-WORLD.1 handoff and OX-LS accepted summaries, then inspect one target branch and only the receiver helpers it calls.
