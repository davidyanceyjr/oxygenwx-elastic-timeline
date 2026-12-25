# Cycle plan — 236-ox-world1-registered-plane-geometry

State: CLOSED
Plan maturity: FINAL
Cycle ID: `236-ox-world1-registered-plane-geometry`
Roadmap items: OX-WORLD.1
Objective: Make shared plane dimensions and normalized anchor projection explicit in `:scene-core`, while preserving the current Urban Park render and its accepted anchors.

## Cycle roster and approval records

This cycle uses the `three_gate` workflow. Gate 1 approval binds to this plan and the verification below. Behavior and UI artwork documentation will be prepared from implementation and installed results at Gate 2.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "236-ox-world1-registered-plane-geometry",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-WORLD.1",
      "depends_on": [
        "OX-LS.7",
        "OX-111D"
      ],
      "status": "DONE",
      "exit": "A source-linked registration contract records the three required planes, actual source dimensions and alpha bounds, normalized source-coordinate convention, the existing shared center-crop transform, valid and invalid geometry, and optional-role behavior. Scene-core enforces equal positive dimensions for the three required full-plane images and projects normalized anchors through the existing ScenePlaneTransform. The installed Park preserves its accepted anchor alignment, source alpha, crop, and scene order at the named Sun-visible and supported Moon-visible viewport states; lighting, mural, sky band, horizon, timeline layout, and input behavior remain unchanged. A mismatched required-plane example is rejected at ScenePlaneStack construction before drawing. No optional physical plane capability is claimed.",
      "outcome": "Scene-core now rejects nonpositive or unequal required plane dimensions at stack construction and projects normalized source points through the existing shared destination; painted-surface corners reuse the helper. The 887×1774 Park images and masks remain registered. Matched installed baseline and candidate Sunny and bright-Moon captures on the measured 1440×2215 Canvas preserve crop, alpha, anchor placement, and scene order. No app drawing owner, art, timeline, or input seam changed; mismatch rejection was source-reviewed, and automated tests were not authorized or run.",
      "evidence": [
        ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
        ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md",
        ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
        ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-24",
      "sha256": "06a30183d5e0b8162ed7d6e8b8b7ffe386ec06119faa29c57e495f70f87e8ae9",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
            "sha256": "e0854c030c57985df00b0717cf571f962a1ee6807eb9e500b198261c3c91011e"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
            "sha256": "918e37382d142480c9dfc1b9faa07a6ef2dad442a5aeb35e4d44c68e463d3e24"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.dot",
            "sha256": "3ad1b5802d26ed6c7150f550b674d98832a16c332f7f39bd44f21dd807d1ac7b"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.png",
            "sha256": "69775bb02cdff101f3d01b2d6135f9b197e1833fb21caa8be305d6d7d7fbb922"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.svg",
            "sha256": "49248f0d57d5e733f7af90b796ac985258243a6af22734841247fd683171f320"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/candidate-build-install.txt",
            "sha256": "d39d21223e57d3100ff207a6463f1f7793084e66da8b3551ffe591e7d6b122d8"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.json",
            "sha256": "d55084f580eea664116934cb8a27071637fef3112bb2756d2a4a0234a53bb77d"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.png",
            "sha256": "ccd689f33a14911df1e30f326aa71d943687fd5588956a5d2c6818a80bab068f"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.xml",
            "sha256": "3f676a664e6eff615ce34da9dd296bc18c5614ce32ff1f2223062e8223ec96cb"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.json",
            "sha256": "0d03658f76da6f0452527d8df0c353448840b4ebd728c435b0b079a99d0ccdcc"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.png",
            "sha256": "2d21aecb2b04e2699e2b223655bbb4f234163898609135ce86f3ffcc36e65b6f"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.xml",
            "sha256": "3f676a664e6eff615ce34da9dd296bc18c5614ce32ff1f2223062e8223ec96cb"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.json",
            "sha256": "67e70886a8704994313bf58f6a14715ebef8325e22ecb882ca9c2b7329085801"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.png",
            "sha256": "8bfbfe506c52fec3543d8d62f8172ed2652b64960e7596fddfaadf76a18e3b7e"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.xml",
            "sha256": "ba93d320e7ffbf3f31eba751c5b33527cc837a560b52740821b70d0cea5e5cca"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.json",
            "sha256": "6d569b2b78df0d39b3fe38c018c6faa8e1ee222c0feff69de63ea18b89bbd2a7"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.png",
            "sha256": "7adf249ad720925414d266324ed4ac82283031a76fa32cf86662ecbd041d2b7b"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.xml",
            "sha256": "ba93d320e7ffbf3f31eba751c5b33527cc837a560b52740821b70d0cea5e5cca"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/resource-inventory.txt",
            "sha256": "31d95dbd91ddbfc37ad4d7743be27f1073b19965ee954dad7b9e62f1626908a2"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md",
            "sha256": "0bc3ce64546e038363a04671565e074a142a61ed45998d680217463d4bb1d3ed"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md",
            "sha256": "7617a1766bf8612dc51d81d64b132dba4b6386f0134d9f5b5226ba65921cfafd"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.png",
            "sha256": "c4c8108dbe8226a0e97991aece9b93139173a757f8f5844bd655a916709e6cf9"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.svg",
            "sha256": "dc374fffb37ef30a615f67079d6ac89da5f7f47f5757fb44bd0ad9cd84b8560e"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md",
            "sha256": "7617a1766bf8612dc51d81d64b132dba4b6386f0134d9f5b5226ba65921cfafd"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
            "sha256": "918e37382d142480c9dfc1b9faa07a6ef2dad442a5aeb35e4d44c68e463d3e24"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.dot",
            "sha256": "3ad1b5802d26ed6c7150f550b674d98832a16c332f7f39bd44f21dd807d1ac7b"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
            "sha256": "e0854c030c57985df00b0717cf571f962a1ee6807eb9e500b198261c3c91011e"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.png",
            "sha256": "69775bb02cdff101f3d01b2d6135f9b197e1833fb21caa8be305d6d7d7fbb922"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.svg",
            "sha256": "49248f0d57d5e733f7af90b796ac985258243a6af22734841247fd683171f320"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/candidate-build-install.txt",
            "sha256": "d39d21223e57d3100ff207a6463f1f7793084e66da8b3551ffe591e7d6b122d8"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.json",
            "sha256": "d55084f580eea664116934cb8a27071637fef3112bb2756d2a4a0234a53bb77d"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.png",
            "sha256": "ccd689f33a14911df1e30f326aa71d943687fd5588956a5d2c6818a80bab068f"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.xml",
            "sha256": "3f676a664e6eff615ce34da9dd296bc18c5614ce32ff1f2223062e8223ec96cb"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.json",
            "sha256": "0d03658f76da6f0452527d8df0c353448840b4ebd728c435b0b079a99d0ccdcc"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.png",
            "sha256": "2d21aecb2b04e2699e2b223655bbb4f234163898609135ce86f3ffcc36e65b6f"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.xml",
            "sha256": "3f676a664e6eff615ce34da9dd296bc18c5614ce32ff1f2223062e8223ec96cb"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.json",
            "sha256": "67e70886a8704994313bf58f6a14715ebef8325e22ecb882ca9c2b7329085801"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.png",
            "sha256": "8bfbfe506c52fec3543d8d62f8172ed2652b64960e7596fddfaadf76a18e3b7e"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.xml",
            "sha256": "ba93d320e7ffbf3f31eba751c5b33527cc837a560b52740821b70d0cea5e5cca"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.json",
            "sha256": "6d569b2b78df0d39b3fe38c018c6faa8e1ee222c0feff69de63ea18b89bbd2a7"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.png",
            "sha256": "7adf249ad720925414d266324ed4ac82283031a76fa32cf86662ecbd041d2b7b"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.xml",
            "sha256": "ba93d320e7ffbf3f31eba751c5b33527cc837a560b52740821b70d0cea5e5cca"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/resource-inventory.txt",
            "sha256": "31d95dbd91ddbfc37ad4d7743be27f1073b19965ee954dad7b9e62f1626908a2"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md",
            "sha256": "0bc3ce64546e038363a04671565e074a142a61ed45998d680217463d4bb1d3ed"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.png",
            "sha256": "c4c8108dbe8226a0e97991aece9b93139173a757f8f5844bd655a916709e6cf9"
          },
          {
            "path": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.svg",
            "sha256": "dc374fffb37ef30a615f67079d6ac89da5f7f47f5757fb44bd0ad9cd84b8560e"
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
    "closed_on": "2026-12-24",
    "summary": "OX-WORLD.1 implementation and Gate 2 documentation are complete. Scene-core enforces positive equal required-plane source dimensions and provides one normalized point projection through the existing center-crop destination; installed Sunny and bright-Moon comparisons preserve the current Park composition. This is a prepared closeout pending separate Gate 3 publication approval and remote verification.",
    "verification": [
      "git archive 90b0fe84f9c2443cff7802d0446ad3c543d04b9c and baseline python scripts/dev.py run --serial 8AKY0M32X — PASS.",
      "Candidate python scripts/dev.py run --serial 8AKY0M32X — PASS; build, install, and launch.",
      "Four exact-state Phoenix screenshots, matching JSON metadata and uiautomator XML — PASS; Canvas bounds [0,171][1440,2386].",
      "Resource file, sha256sum, identify, and magick alpha-bound inventory for 12 resources — PASS.",
      "Source review of positive/equal constructor rejection, shared projection, painted-surface routing, masks, and Park draw order — PASS; mismatch was not executed as a test.",
      "Canvas-only magick compare -metric MAE — PASS; normalized Sunny 2.97228e-7, Moon 2.93509e-6.",
      "python scripts/dev.py workflow and git diff --check — PASS at documentation stage.",
      "Automated tests — NOT RUN; no owner authorization."
    ],
    "evidence_directory": ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "236-ox-world1-registered-plane-geometry",
  "slice_ids": [
    "OX-WORLD.1"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.dot",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.svg",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/candidate-build-install.txt",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.json",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-baseline.xml",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.json",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/moon-candidate.xml",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.json",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-baseline.xml",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.json",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/captures/sun-candidate.xml",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/resource-inventory.txt",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.png",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.svg"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_approved"
  ],
  "decisions": [
    "The owner selected OX-WORLD.1 as the sole NEXT slice for Gate 1 planning on 2026-12-24; selection does not approve the plan or authorize implementation.",
    "Required full-plane images share one positive source size; mismatch is rejected at ScenePlaneStack construction.",
    "The intended visible result is unchanged Park composition. The roadmap verification wording now requires preservation evidence for alignment, alpha, crop, and order.",
    "Reuse the existing ScenePlanePoint and ScenePlaneTransform contract; add only the shared point-to-viewport helper and required-plane dimension validation.",
    "Use OX-114/OX-115 as behavior and current-art references; the owner approved Phoenix Sunny on 2026-12-18 10:07:55 AM MST and clear bright Moon on 2026-12-17 7:02:13 PM MST as replacement matched installed states on 2026-12-24. No selected-time interaction verification is needed unless its seam changes.",
    "Automated tests are not authorized by this plan. Source review of the explicit rejection path and an authorized build/install comparison are proposed.",
    "Applied the owner-selected recommended resolution to all four audit findings.",
    "The owner approved the original plan and then explicitly approved replacing the two unavailable OX-114 capture instants with the two named Phoenix events. The implementation and other verification scope remain unchanged.",
    "Owner approved the original Gate 1 plan and the two Phoenix replacement states; no automated tests were authorized or run.",
    "Owner approved the complete Gate 2 package on 2026-12-24 after viewing the behavior board on display :0.",
    "Owner requested a prepublication blocker audit and workflow-document closeout update; this does not grant Gate 3 commit or push approval."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed the canonical OX-WORLD.1 roadmap scope and dependencies; OX-LS.7 and OX-111D are complete.",
    "Inspected current ScenePlaneStack, ScenePlaneTransform, ScenePlanePoint, ScenePaintedDataSurface, Park Canvas and plane draw calls.",
    "Inspected OX-114/OX-115 artwork boards and installed evidence, plus the latest OX-SKY.1/OX-SKY.2 boards and commits 3dfe18a and 90b0fe8 for ordering and matched-state practices.",
    "Recorded the plan’s strict shared-size rule, no-visible-change outcome, concrete installed references, and source/build/installation verification boundaries.",
    "Confirmed OX-WORLD.1 is the sole eligible slice; dependencies OX-LS.7 and OX-111D are resolved.",
    "Confirmed three-gate planning does not require boards before Gate 1; behavior and UI boards will document actual results at Gate 2.",
    "Prepared the final bounded plan with source-size validation, shared anchor projection, no-visible-change acceptance, concrete viewport evidence, and explicit verification authorization.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-WORLD.1 after Gate 1.",
    "Implemented required-plane dimension validation and shared normalized point projection in scene-core; existing painted-surface projection uses the helper.",
    "Built and installed published baseline and candidate; saved matched Sunny and bright-Moon captures at the exact approved Phoenix instants.",
    "Completed source registration table, raw inventory, README, behavior board, UI artwork board, metadata, and matching UI hierarchies.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved the complete 23-file Gate 2 documentation package, including behavior board, source registration table, UI board, and original captures.",
    "Closed slice OX-WORLD.1 as DONE.",
    "Cycle closeout summary and verification archived.",
    "Prepared closeout and updated OX-WORLD.1 roadmap evidence, approved board links, publication status, and archived handoff after the owner requested a prepublication blocker audit."
  ],
  "evidence": [
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md",
    ".codex/history/236-ox-world1-registered-plane-geometry.md"
  ],
  "next_stage_read_set": [
    ".codex/history/236-ox-world1-registered-plane-geometry.md",
    ".codex/history/plans/236-ox-world1-registered-plane-geometry.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md",
    ".codex/approvals/236-ox-world1-registered-plane-geometry-publication.json"
  ],
  "next_action": "Obtain Gate 3 owner approval bound to the updated exact Git change set, commit message, origin, and main; then commit, push, and verify the remote branch before marking the cycle fully published."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Scope

- Inventory the current Background, Middleground, Foreground, and full-plane receiver masks: source dimensions, format, alpha bounds, horizon/landmark references, and their consumer owners. Record actual values and source hashes; do not infer bounds from board thumbnails.
- In `scene-core`, require each of the three required `ScenePlaneStack` images to have positive and identical source dimensions. A mismatch fails during stack construction, before `drawScenePlane` can stretch it into the Background-derived destination.
- Reuse `ScenePlanePoint` and `ScenePlaneTransform`. Add one `:scene-core` point-to-viewport helper that maps a normalized source-plane point through the existing transform, and route the existing painted-surface corner projection through it so masks and information owners can use the same registration rule. Do not add another crop transform or a named-world dependency.
- Keep the existing Park layer order and every current drawing owner. No source art, anchor coordinates, data-surface geometry, lighting, sky, weather, or timeline behavior is intentionally changed.

### Exclusions

No art replacement, optional physical plane, parallax/camera, general scene graph, broad renderer rewrite, pack manifest/installer work, weather interpretation, relocation or redesign of accepted Park data surfaces, or timeline implementation change. No automated test additions or runs. If source inspection finds a required current anchor outside the normalized source rectangle or a consumer requiring unequal full-plane dimensions, stop and return the exact evidence for owner reconciliation rather than changing that consumer’s meaning.

### Existing contracts and repository evidence

- `ScenePlaneStack.centerCropTransform` derives one destination from Background; `drawScenePlane` applies that destination to all three images. The current Park planes in `app/src/main/res/drawable-nodpi/` are 887 × 1774 RGBA. The current full-plane solar and other Park masks inspected for this plan are also 887 × 1774.
- `ScenePlanePoint` documents normalized source-image coordinates. The tower location geometry is in `UrbanParkLocationSurface`; wall reader geometry is in `UrbanParkWallReader`; both are drawn with the Park’s shared `ScenePlaneTransform` in `AtmosphericScene`.
- OX-114’s behavior board defines common source space, alpha retention, shared crop, pass order and overlay registration. Its recorded capture filenames are `18-live-sunny-midday.png`, `16-live-clear-moon-cue.png`, and `11-tuesday-hourly-scrub.png`. OX-115 confirms those contracts with the current 887 × 1774 artwork and names `06-sun-after-focused-scrub.png`, `08-moon-visible.png`, and `04-chicago-urban-park.png`. Those original capture files are absent from this checkout and Git history. The owner approved the two source-valid Phoenix states recorded in OX-LS.7 as replacement capture selections for this cycle.
- Recent commits `3dfe18a` and `90b0fe8` and the approved OX-SKY.1/OX-SKY.2 boards establish exact pass ownership and matched installed-state evidence. Keep the current sky, celestial, cloud, lighting, and data-surface passes in their existing order; these commits are references, not planned edit targets.

### Invariants

- `:scene-core` remains independent of app, forecast, and named worlds.
- The three required planes have identical positive source dimensions. Registered full-plane masks use the same source rectangle and transform. A mismatched required plane is rejected before drawing; no silent scaling of one source into another plane’s registration.
- Normalized anchors refer to the source rectangle (`0..1` on each axis) and map through the one existing `ScenePlaneTransform`; destination offsets and size remain owned by `ScenePlaneStack.centerCropTransform`.
- Park plane pixels, alpha, crop, pass ordering, anchor coordinates, receiver masks, selected-time facts, visible readouts, timeline layout, and input behavior remain unchanged.
- Optional roles may be absent only where their current local contract permits it. This slice does not introduce optional physical planes.

### Acceptance

1. A source-linked registration table records each required plane and inspected full-plane mask’s path, dimensions, format, SHA-256, actual alpha bounds, source coordinate convention, and owning consumers. The table identifies the runtime Canvas as the `CatalogUrbanParkScene` `Canvas(Modifier.fillMaxSize())`; the matching `uiautomator` hierarchy records the `catalogWindBanner` Canvas node bounds for each installed capture. Do not treat the full device screenshot as the scene viewport.
2. `ScenePlaneStack` rejects a mismatched required source at construction, and one shared point projection maps normalized anchors through the existing `ScenePlaneTransform`. Source review traces the mismatch case to that constructor boundary and confirms no draw callback can receive a partial stack. Existing painted-surface projection uses the same mapping helper.
3. Matched installed baseline/candidate Park captures on Pixel 3 XL (`8AKY0M32X`, 1440 × 2960 screenshot resolution) at the owner-approved Phoenix Sunny Sun-visible selection (2026-12-18 10:07:55 AM MST) and Phoenix clear bright Moon-visible selection (2026-12-17 7:02:13 PM MST) show preserved crop and alpha, plane landmarks, tower and wall registration, and unchanged ordering. OX-LS.7 metadata records the Moon as eligible at +61.81° elevation. Record Canvas node bounds from the matching UI hierarchy, build revision, selected instant, scene state, and screenshot metadata for each pair. Build the before state from published `HEAD` (`90b0fe8`) using an isolated source archive and the repository’s local SDK configuration; build the approved-scope candidate after implementation. OX-114/OX-115 behavior and current-art records remain references, not substitutes for matched captures at the changed seam. If either accepted recorded instant is unavailable on the device, report the affected comparison as not run and do not replace it with a guessed state.
4. Current sky/horizon, lighting, mural, and timeline behavior remain unchanged in source ownership. Existing OX-114/OX-115 timeline evidence is reused because no interaction code changes; if implementation touches an interaction seam, stop for scope review before broadening verification.

### Authorized verification proposed for owner approval

- Source/resource inventory: `file`, `sha256sum`, and ImageMagick `identify`/alpha-bound inspection for the three runtime planes and referenced full-plane masks; record exact commands and outputs in cycle evidence.
- Source review of the valid and mismatched-dimension construction paths and point projection formula, including tracing existing painted-surface projection through the shared helper.
- Build the `90b0fe8` baseline from an isolated `git archive` copy, supply the repository’s `local.properties` there for SDK discovery, and build/install it with `python scripts/dev.py run --serial 8AKY0M32X`. Then capture the selected Sun and Moon states. Build/install the candidate with the same command and capture the same states using `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>`; retain matching screenshot metadata and `uiautomator` hierarchy XML so the Canvas node bounds and selected instant are evidenced. If the device or an exact recorded selection is unavailable, record the affected check as not run and do not claim installed acceptance.
- `python scripts/dev.py workflow` at stage boundaries and `git diff --check` for repository hygiene.
- Automated tests: not authorized and not planned.

### Evidence and handoff

Create `.codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md`, `source-registration-table.md`, actual baseline/candidate PNGs, their matching metadata and UI hierarchies, and a behavior board plus UI artwork board grounded in those actual results. The UI board shows installed before/after captures and registration anchors; it is not a mockup. Record actual commands and pass/fail/not-run results. Archive `.codex/history/236-ox-world1-registered-plane-geometry.md` and this plan at closeout. Handoff the plane-size, coordinate, transform, and mask registration contract to OX-WORLD.2.

### Risks and limits

- Equal dimensions are enforced because the current three Park planes and masks share one full source rectangle and the renderer applies one Background-derived destination to all. Any actual unequal consumer discovered in the inventory is an owner-reconciliation point.
- The installed screenshots show the complete device UI; the scene viewport is the measured Canvas size inside that route. Do not use screenshot dimensions as a proxy for the Canvas bounds.
- No second world is implemented or claimed as a consumer in this slice. Compatibility is established by keeping the helper in `:scene-core` and excluding app/forecast/named-world dependencies.
