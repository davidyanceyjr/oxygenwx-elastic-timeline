# Cycle plan — 223-oxls7-production-lighting-integration

State: CLOSED
Plan maturity: FINAL
Cycle ID: `223-oxls7-production-lighting-integration`
Roadmap items: OX-LS.7
Objective: Integrate the accepted Urban Park environmental lighting and shadows into one production composition path and retire superseded Park treatments within the approved boundary.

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
  "cycle_id": "223-oxls7-production-lighting-integration",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.7",
      "depends_on": [
        "OX-LS.6"
      ],
      "status": "DONE",
      "exit": "The active-catalog Urban Park source uses one authoritative lighting/shadow composition path; the contribution inventory has no unresolved duplicate Park treatments, and every retained atmosphere or sky effect has a documented reason. Source review confirms the approved ordering, readable painted-data pass placement, and unchanged First City and retained non-Park seams. The candidate debug build succeeds. The three existing slice-focused unit-test classes—UrbanParkLocationSignTest, FirstCityThemeTest, and FirstCityThemeSolarPathTest—pass individually. Previously collected clear-day, cloudy-day, and bright-Moon installed pairs remain qualitative documentation evidence. Device interaction tests, new installed captures, and performance measurements are excluded from this slice. An unresolved source contribution or failing focused unit test prevents closure.",
      "outcome": "Integrated the accepted Urban Park lighting and shadow contracts into one production composition path, removed the superseded broad city-glow and NIGHT_FALLOFF passes, and moved precipitation before painted data surfaces. The active-catalog debug build and the three owner-authorized focused test classes passed. Gate 2 documentation was approved and published. Commit e7db9b7a79a71f860d11c592068b5f5547bccc4e is verified on origin/main. Device and performance work remain explicitly excluded; installed pairs are qualitative documentation evidence only.",
      "evidence": [
        ".gitignore",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
        ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.md",
        ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.svg",
        ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.png",
        ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.md",
        ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.svg",
        ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-ui.xml",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-ui.xml",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-ui.xml",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-ui.xml",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-ui.xml",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate.png",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json",
        ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-ui.xml",
        ".codex/history/223-oxls7-production-lighting-integration.md",
        ".codex/history/plans/223-oxls7-production-lighting-integration.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-20",
      "sha256": "0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.md",
        "approved": true,
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.md",
            "sha256": "78432ef89be81ebcd357db6869320f30337771364d733f03d755bc798f39522e"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.svg",
            "sha256": "3cb1edc22876f07e05b3b77ddd187dde012ee48c8b4b85757caa7f5a3da6d267"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.png",
            "sha256": "d41adf8a6db57a4ca2dc7c539f1c230e0d96c9c4ca3326d701d2a17167b6acef"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
            "sha256": "faaa3737e068067f981ad3dd2e2ade6aec37a2448bb3c02f3c2caf9a822729a9"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
            "sha256": "0e6aca30f6fcbf397b46be71e452096a7483491c865c4f37f5069aa9e149dbd7"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
            "sha256": "a1cd0c1dd29a3e757edb55d4ff5b2a330d4eb34435e5a22ea6439c78d885cef5"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
            "sha256": "671bcb93db9f1643d04aab7b3b218d40622973b40fc5c01faf4d91aec5e5a71b"
          },
          {
            "path": ".gitignore",
            "sha256": "6c473c128a21cdf8bd75438c61dc9f6c6d15b2c2a895576fe2817c2b902a80ff"
          }
        ],
        "rejections": [],
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-20",
        "approved_artifacts": [
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.md",
            "sha256": "ab2f210140bbc2a1d7188b26358d260e8b6f2ec3b20ac281087543fa7f506e9e"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.svg",
            "sha256": "b4b577a7baf24977f4738da1ec1a1ba10e1d908e4aafa7d543e04f4151f371c9"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.png",
            "sha256": "7212c871712d1475726433520f871011d57744f8dd212c9a6b13abb4b61bb6aa"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
            "sha256": "d99d8a38eeef5775ca8dd768171df57204ffc168506b0fccbd5ed7ab4aea307b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
            "sha256": "bdd26d2345cf5192cc4fe1005639a815a75bf11563c1bce87bb5894ccc0063bf"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
            "sha256": "ccd74a27d5f6eea36171d1aa0017ad062bc72ef742afdec2f6bc9b300bf696a1"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
            "sha256": "671bcb93db9f1643d04aab7b3b218d40622973b40fc5c01faf4d91aec5e5a71b"
          },
          {
            "path": ".gitignore",
            "sha256": "6c473c128a21cdf8bd75438c61dc9f6c6d15b2c2a895576fe2817c2b902a80ff"
          }
        ],
        "post_approval_status_recorded_on": "2026-12-20",
        "post_approval_status_note": "Current artifact hashes include the later workflow-status updates for owner approval and verified publication; approved_artifacts preserves the exact originally reviewed bytes and approved_package_sha256 preserves the Gate 2 package fingerprint."
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.md",
        "approved": true,
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.md",
            "sha256": "5d3da810bc526ea38392bfa1dbc85be3dd79a64e9f0ba2b76dcaf28105a63881"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.svg",
            "sha256": "9902313848d840d7b89bfb7fa36ad3ff3e9a35c2d27a128992aaba87371c441c"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.png",
            "sha256": "a6facf9406268276a3a0c6de535260fa8689616bd96bab9c799f3f5eb2897e03"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
            "sha256": "faaa3737e068067f981ad3dd2e2ade6aec37a2448bb3c02f3c2caf9a822729a9"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
            "sha256": "0e6aca30f6fcbf397b46be71e452096a7483491c865c4f37f5069aa9e149dbd7"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
            "sha256": "a1cd0c1dd29a3e757edb55d4ff5b2a330d4eb34435e5a22ea6439c78d885cef5"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
            "sha256": "671bcb93db9f1643d04aab7b3b218d40622973b40fc5c01faf4d91aec5e5a71b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline.png",
            "sha256": "f09d24d5073f3842d051cf9f1cceb66538ab3b9d56596c939e42f06d279f12c0"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-metadata.json",
            "sha256": "c1f251efd579d698fff4f9626f54e6717b8597d187304e337bfde046c8f21c7d"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-ui.xml",
            "sha256": "d26d16c49a6d239b671ebfea9aa6a9d839aa33c9d149a4f0402833b6dbade25b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png",
            "sha256": "ac0e7bbf397c9147b5e31169e4b20a4f4c39b8332f096c72c3d80d3670ce0249"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json",
            "sha256": "2d81271c42bd27e34641372be2c9fddbab0ec4967903a645a197d067efd95f73"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-ui.xml",
            "sha256": "d26d16c49a6d239b671ebfea9aa6a9d839aa33c9d149a4f0402833b6dbade25b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline.png",
            "sha256": "e434d96b720ae2551b7e0272429dea7a552ced3696036c3c5a7bbf3d67cd8376"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-metadata.json",
            "sha256": "247b6373e99a658abdb53728d71614f764b79da9c1238521caa9ba4ad005efe8"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-ui.xml",
            "sha256": "4f1c67ab96fd7d4156262d4e3aa749e39a5f3bb95838178904e823c1d7d3a21f"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate.png",
            "sha256": "37955efe8bbde021ad2549349968b09ffccae35be6cc476078a4a08806b3ff3c"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-metadata.json",
            "sha256": "2e0221fbb2020421c18dc89f33394de82f4499e60656e0109a37f4a182c8a179"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-ui.xml",
            "sha256": "4f1c67ab96fd7d4156262d4e3aa749e39a5f3bb95838178904e823c1d7d3a21f"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline.png",
            "sha256": "59ab34d91898a402d2f6e9de5537c430a01352d474f11012a3a967c242b7c590"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-metadata.json",
            "sha256": "5e834f6e12fd62f1af8e16cd2e09f32fb6c477600acc3d894bb51960cd839597"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-ui.xml",
            "sha256": "5a1bd8f7cef5c584af21114e497316fe33837d21464b9071183266814c650493"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate.png",
            "sha256": "33c1a2f2f5d3a505de3404940c5a76cbdb6ca45b54a25e90c24c96edf78d4d42"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json",
            "sha256": "23034b13f7c6f18e502d9970439644deb233002dfe17ed447d8a399acc6e52ac"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-ui.xml",
            "sha256": "5a1bd8f7cef5c584af21114e497316fe33837d21464b9071183266814c650493"
          },
          {
            "path": ".gitignore",
            "sha256": "6c473c128a21cdf8bd75438c61dc9f6c6d15b2c2a895576fe2817c2b902a80ff"
          }
        ],
        "rejections": [],
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-20",
        "approved_artifacts": [
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.md",
            "sha256": "da26f522ad19a1f2972a6d605f6caa37104114e3e2596fe7b16db319745b0e78"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.svg",
            "sha256": "edfabd6911a50507e2e027ab1144827db2d21d3ea212f948671986061973b206"
          },
          {
            "path": ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.png",
            "sha256": "5bd6f0ed42638c3ad1481adcb69b7e9c87da3af8081b3891b53be5b3d5079882"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
            "sha256": "d99d8a38eeef5775ca8dd768171df57204ffc168506b0fccbd5ed7ab4aea307b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
            "sha256": "bdd26d2345cf5192cc4fe1005639a815a75bf11563c1bce87bb5894ccc0063bf"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
            "sha256": "ccd74a27d5f6eea36171d1aa0017ad062bc72ef742afdec2f6bc9b300bf696a1"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
            "sha256": "671bcb93db9f1643d04aab7b3b218d40622973b40fc5c01faf4d91aec5e5a71b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline.png",
            "sha256": "f09d24d5073f3842d051cf9f1cceb66538ab3b9d56596c939e42f06d279f12c0"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-metadata.json",
            "sha256": "c1f251efd579d698fff4f9626f54e6717b8597d187304e337bfde046c8f21c7d"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-ui.xml",
            "sha256": "d26d16c49a6d239b671ebfea9aa6a9d839aa33c9d149a4f0402833b6dbade25b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png",
            "sha256": "ac0e7bbf397c9147b5e31169e4b20a4f4c39b8332f096c72c3d80d3670ce0249"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json",
            "sha256": "2d81271c42bd27e34641372be2c9fddbab0ec4967903a645a197d067efd95f73"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-ui.xml",
            "sha256": "d26d16c49a6d239b671ebfea9aa6a9d839aa33c9d149a4f0402833b6dbade25b"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline.png",
            "sha256": "e434d96b720ae2551b7e0272429dea7a552ced3696036c3c5a7bbf3d67cd8376"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-metadata.json",
            "sha256": "247b6373e99a658abdb53728d71614f764b79da9c1238521caa9ba4ad005efe8"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-ui.xml",
            "sha256": "4f1c67ab96fd7d4156262d4e3aa749e39a5f3bb95838178904e823c1d7d3a21f"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate.png",
            "sha256": "37955efe8bbde021ad2549349968b09ffccae35be6cc476078a4a08806b3ff3c"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-metadata.json",
            "sha256": "2e0221fbb2020421c18dc89f33394de82f4499e60656e0109a37f4a182c8a179"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-ui.xml",
            "sha256": "4f1c67ab96fd7d4156262d4e3aa749e39a5f3bb95838178904e823c1d7d3a21f"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline.png",
            "sha256": "59ab34d91898a402d2f6e9de5537c430a01352d474f11012a3a967c242b7c590"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-metadata.json",
            "sha256": "5e834f6e12fd62f1af8e16cd2e09f32fb6c477600acc3d894bb51960cd839597"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-ui.xml",
            "sha256": "5a1bd8f7cef5c584af21114e497316fe33837d21464b9071183266814c650493"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate.png",
            "sha256": "33c1a2f2f5d3a505de3404940c5a76cbdb6ca45b54a25e90c24c96edf78d4d42"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json",
            "sha256": "23034b13f7c6f18e502d9970439644deb233002dfe17ed447d8a399acc6e52ac"
          },
          {
            "path": ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-ui.xml",
            "sha256": "5a1bd8f7cef5c584af21114e497316fe33837d21464b9071183266814c650493"
          },
          {
            "path": ".gitignore",
            "sha256": "6c473c128a21cdf8bd75438c61dc9f6c6d15b2c2a895576fe2817c2b902a80ff"
          }
        ],
        "post_approval_status_recorded_on": "2026-12-20",
        "post_approval_status_note": "Current artifact hashes include the later workflow-status updates for owner approval and verified publication; approved_artifacts preserves the exact originally reviewed bytes and approved_package_sha256 preserves the Gate 2 package fingerprint."
      },
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-20",
      "approved_package_sha256": "5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12"
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-20",
      "approved_candidate_sha256": "ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252",
      "base_commit": "71b4989a95167a93d932ca3cdd414ce09ff25fe1",
      "remote": "origin",
      "remote_url": "https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git",
      "branch": "main",
      "commit_message": "feat(scene): integrate Park production lighting composition",
      "commit_sha": "e7db9b7a79a71f860d11c592068b5f5547bccc4e",
      "remote_branch_verified_sha": "e7db9b7a79a71f860d11c592068b5f5547bccc4e",
      "verified_on": "2026-12-20"
    }
  },
  "closeout": {
    "closed_on": "2026-12-20",
    "summary": "OX-LS.7 is implemented, Gate 2 documentation is owner-approved, and the approved 35-file candidate is published on origin/main as e7db9b7a79a71f860d11c592068b5f5547bccc4e. The scope excludes device and performance tests; existing clear-day, cloudy-day, and bright-Moon pairs are qualitative evidence only.",
    "verification": [
      "./gradlew :app:assembleDebug — PASS (candidate APK SHA-256 6f1bb6daa5f6340793b50c13fdd4e8378570018db39712fe9717ee48f53cca54)",
      "UrbanParkLocationSignTest — PASS, 5 tests, individually filtered",
      "FirstCityThemeTest — PASS, 10 tests, individually filtered",
      "FirstCityThemeSolarPathTest — PASS, 4 tests, individually filtered",
      "Candidate fingerprint ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252 matched the exact 35-file staged set before commit.",
      "git diff --cached --check — reported intentional trailing spaces used for Markdown hard line breaks in common-api-boundary.md, contribution-inventory.md, and implementation-status.md; the approved bytes were preserved.",
      "git push origin main — PASS; origin/main verified at e7db9b7a79a71f860d11c592068b5f5547bccc4e.",
      "No automated tests were rerun during publication or closeout."
    ],
    "limitations": [
      "Device interaction and performance tests are excluded by the approved Gate 1 scope.",
      "Existing installed captures are qualitative evidence for clear day, cloudy day, and bright-Moon states only.",
      "The inherited OX-LS.6 natural caster silhouette visibility limitation remains documented; OX-LS.7 did not change shadow geometry or contrast."
    ],
    "evidence_directory": ".codex/test-artifacts/223-oxls7-production-lighting-integration/",
    "published_commit": "e7db9b7a79a71f860d11c592068b5f5547bccc4e"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "223-oxls7-production-lighting-integration",
  "slice_ids": [
    "OX-LS.7"
  ],
  "stage": "CLOSED",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.md",
    ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.svg",
    ".codex/concepts/OX-LS.7-production-lighting-integration/behavior-board.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/README.md",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/implementation-status.md",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md",
    ".gitignore",
    ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.md",
    ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.7-production-lighting-integration/ui-artwork-board.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-ui.xml",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-ui.xml",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-ui.xml",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-ui.xml",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-ui.xml",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate.png",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json",
    ".codex/test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-ui.xml"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_package_approved",
    "gate3_publication_approved",
    "gate3_commit_pushed_and_verified"
  ],
  "decisions": [
    "The Gate 1 plan requests owner acceptance or revision of the proposed performance thresholds and verification protocol; no automated tests are authorized by this draft.",
    "Owner requested revisions to the performance measurement definition, installed state anchors, and common API boundary pass condition; these clarifications do not record Gate 1 approval.",
    "Owner clarified on 2026-12-20 that device and performance tests are out of scope for OX-LS.7; this revised Gate 1 proposal removes all new device interaction, installed capture, and performance requirements while retaining already collected actual captures as qualitative documentation evidence.",
    "Owner approved the revised Gate 1 plan on 2026-12-20, bound to SHA-256 0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2; implementation and focused verification are complete, and Gate 2 documentation is being prepared.",
    "Owner approved the complete Gate 2 behavior and UI-artwork documentation package on 2026-12-20, bound to pre-record plan/package SHA-256 5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12; Gate 3 publication review is now pending.",
    "After Gate 2 approval, updated board and evidence status annotations to record the owner decision; the approved package SHA-256 and its originally reviewed artifact hashes remain preserved in the manifest.",
    "Owner approved the exact Gate 3 candidate fingerprint ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252 on 2026-12-20 for commit message \"feat(scene): integrate Park production lighting composition\" to origin/main. Commit e7db9b7a79a71f860d11c592068b5f5547bccc4e was pushed and verified at the remote branch tip."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Selected OX-LS.7 as the sole NEXT slice; confirmed published OX-LS.6 dependency and three-gate profile.",
    "Prepared the focused draft scope, source anchors, exclusions, acceptance evidence, and Gate 1 verification proposal; Gate 2 boards are not plan inputs for this three-gate cycle.",
    "Revised the performance comparison to same build variant with named PSS checkpoints, anchored four installed states in OX-LS.6 metadata and defined the twilight mode criterion, and made the scene-core API proof pass condition explicit; parsed both embedded JSON records successfully.",
    "Revised the Gate 1 plan to exclude device and performance tests and to specify only the three owner-authorized slice-focused test classes.",
    "Recorded the owner-approved Gate 1 plan fingerprint and began Gate 2 documentation from source evidence and the existing actual capture pairs.",
    "Prepared the source-derived OX-LS.7 behavior board and rendered PNG from current composition code and accepted contracts.",
    "Prepared the UI artwork comparison board from the three existing exact-anchor capture pairs; embedded previews are downscaled full-frame images and the original screenshots remain unchanged.",
    "Updated the contribution inventory, scene-core boundary proof, implementation record, and package README to reflect the approved scope and actual results.",
    "Added OX-LS.7-specific ignore exceptions so the approved documentation boards and the selected evidence files remain available in Git after checkout; nothing was staged or published.",
    "Recorded owner approval for the complete Gate 2 behavior and UI-artwork package against SHA-256 5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12.",
    "Advanced the cycle checkpoint to Gate 3 publication preparation; no files have been staged, committed, or pushed.",
    "Recorded the Gate 2 decision in board/evidence status annotations while retaining the original approved package fingerprint and reviewed artifact hashes.",
    "Prepared the exact 35-file Git publication candidate from base 71b4989a95167a93d932ca3cdd414ce09ff25fe1 for origin/main with proposed commit message \"feat(scene): integrate Park production lighting composition\"; no files are staged.",
    "Published the approved 35-file candidate as e7db9b7a79a71f860d11c592068b5f5547bccc4e on origin/main and verified the remote branch tip.",
    "Archived the final plan and actual cycle outcome under .codex/history/; no tests were rerun during publication or closeout."
  ],
  "evidence": [
    ".codex/history/plans/217-oxls1-shared-lighting-state.md",
    ".codex/history/plans/218-oxls2-isolated-plate-lighting.md",
    ".codex/history/plans/219-oxls3-directional-solar-illumination.md",
    ".codex/history/plans/220-oxls4-directional-lunar-illumination.md",
    ".codex/history/plans/221-oxls5-artificial-emitters.md",
    ".codex/history/plans/222-oxls6-source-aware-shadows.md"
  ],
  "next_stage_read_set": [],
  "next_action": "OX-LS.7 is closed and published; no OX-LS.7 work remains active."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Gate 1 plan — approved revision

### Intended outcome and scope

Integrate the accepted OX-LS.1–6 contributions into one explicit, selected-time Urban Park production composition path. Identify every current Park lighting contribution, remove only a contribution whose accepted replacement is active and verified, preserve intentional sky/celestial/atmosphere effects, and retain First City and other non-Park behavior at their existing seams. Confirm that shared rendering operations consume neutral scene-core data and do not depend on Park resource IDs or app weather types.

The cycle is limited to the active-catalog Urban Park production scene, its composition declarations and draw call sites, and the smallest shared rendering boundary needed for proof. The entry point is `CatalogTimeLabScreen.kt` only as needed to trace the active-world selection. The expected code review is centered on `UrbanParkComposition.kt`, selected sections of `AtmosphericScene.kt`, the accepted lighting state/response/operation contracts, and `scene-core` APIs.

### Current source facts and accepted invariants

- `UrbanParkComposition.layerOrder` declares sky underlay, background, stars, Sun, Moon, cloud layers, middleground, foreground, night falloff, contact shadows, emitter air glow, emitter bulbs, emitter pools, painted signs/readouts, mural reader, and precipitation.
- `CatalogUrbanParkScene` currently puts selected-time plane grading and city glow in the background pass; source-resolved solar/lunar responses and walkway shadows in the foreground pass; `drawUrbanParkNightFalloff` in a separate later pass; persistent contact shadows and OX-LS.5 emitter passes after that; and precipitation after painted surfaces.
- The current OX-LS.6 handoff inventories OX-LS.2 ambient plate grade, OX-LS.3 solar response, OX-LS.4 lunar response, Park `NIGHT_FALLOFF`, and OX-LS.5 bulb, air-glow, and pool terms, in addition to sky, cloud, and precipitation passes. Re-audit against current source and all accepted slice evidence before classifying any term as duplicate.
- OX-LS.5 emitter behavior and the two approved OX-LS.6 natural shadow casters are accepted and published. Preserve the two-caster limit and the deferred, unassigned local-emitter pool-occlusion capability.
- OX-LUN.10 local lunar sky illumination, intentional atmosphere-wide effects, weather rendering, celestial positioning and phase rendering, precipitation, readable painted surfaces, and non-Park paths remain outside retirement scope.
- Existing shared operations include scene-plane grading/directional response, contact shadows, painted-data surfaces, transforms, and mask clipping. Establish their actual type boundary from source; do not infer that every current `scene-core` class is already theme neutral.
- No baseline performance measurements are recorded in the OX-LS.1–6 handoffs. Installed screenshots support qualitative appearance only and are not frame-time or memory evidence.

### Planned change boundary

1. Build a source-derived contribution inventory with each active Park lighting term, its source/receiver, pass position, originating slice or retained purpose, current call site, evidence status, and proposed disposition. Mark each item `retire`, `retain`, or `needs owner decision`; do not remove a term on naming similarity alone.
2. Make one authoritative Park composition path from the accepted selected-time state and lighting contracts. Keep Park layer order explicit and stable around sky, celestial objects, clouds, physical planes, source-aware light/shadows, fixture output, precipitation, and painted data.
3. Retire only obsolete duplicate Park gradients, falloff or legacy branches whose role is fully covered by accepted replacement behavior. Keep shared helpers that remain used by First City or another world. Document every retained broad wash/falloff and the product role it still serves.
4. Inspect and, only if needed within existing abstractions, adjust the shared scene-core call boundary so common drawing operations accept generic bitmap/mask/geometry/lighting values and do not import `com.oxygen.weather.timeline` resources, theme identity, or app-specific weather-domain classes. Pass condition: list the public declarations used by the Park composition, show their parameter and return types, and inspect `scene-core` source/dependencies to confirm they contain no app weather types, theme identity, or Park resource IDs and that dependency direction remains `app -> scene-core`. A fixture is needed only if declaration/dependency inspection leaves a concrete unresolved type-provenance question; if needed, use a minimal existing or small theme-neutral call path, not a second full theme migration.
5. Record final ordering and the migration disposition in a compact source-derived review before implementation changes grow beyond the reviewed list.

### Exclusions

No new lighting source, weather or astronomy input; no new renderer backend; no full second-world migration; no new world/theme; no global removal of a helper still used elsewhere; no broad cleanup; no packaging/release changes; no change to accepted OX-LS.1–6 contracts, OX-LS.5 emitters, the two OX-LS.6 casters, OX-LUN.10 local sky lighting, celestial or cloud semantics, precipitation, mural/readout artwork, or painted-data surfaces. Device interaction checks, installs, fresh/matched screenshot captures, timeline scrubs, world/location switches, performance measurements, and all-device matrices are out of scope. Automated verification is limited to the three named slice-focused unit-test classes; no system-wide test task or new test suite is included. No commit or push is included.

### Dependencies and gates

OX-LS.6 is the direct roadmap dependency and is published at `71b4989a95167a93d932ca3cdd414ce09ff25fe1` on `origin/main`. OX-LS.1–5 remain accepted and published. The owner approved this revised Gate 1 scope on 2026-12-20, bound to SHA-256 `0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2`. Implementation and the three individually filtered focused test classes are complete. The owner approved the complete Gate 2 documentation package on 2026-12-20, bound to SHA-256 5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12. The owner approved Gate 3 candidate ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252; commit e7db9b7a79a71f860d11c592068b5f5547bccc4e was pushed and verified on origin/main. Device and performance work remain excluded. OX-LS.7 is closed.

### Approved acceptance and authorized verification

- Audit current and historical contribution ownership. No unresolved duplicate Park contribution remains. A retained term has an evidence-backed reason and a precise pass/call-site location.
- The common API boundary proof identifies the public scene-core declarations used by Park, records their parameter and return types, confirms dependency direction `app -> scene-core`, and finds no app weather types, theme identity, or Park resource IDs in those common declarations/dependencies. A theme-neutral fixture is required only if source/dependency inspection leaves a concrete type-provenance question.
- Source review confirms the approved layer ordering: selected-time illumination and source-aware shadows compose before fixture output; precipitation precedes the date, location, and mural painted-data surfaces. The current source shows First City and retained non-Park seams unchanged.
- The candidate debug build succeeds. Run only these existing focused classes, individually: `UrbanParkLocationSignTest`, `FirstCityThemeTest`, and `FirstCityThemeSolarPathTest`. No system-wide unit-test task is authorized. If an existing test assertion is stale against the current public/internal contract, update only that assertion and rerun its class before moving to the next class.
- The previously collected actual installed baseline/candidate pairs for clear daylight, cloudy daylight, and bright-Moon night remain qualitative documentation evidence. Do not acquire new device screenshots or use the incomplete twilight/dark-night capture attempts as acceptance criteria. No device interaction, installation, timeline scrub, world/location switch, First City capture, frame-time, or PSS verification is required.
- Device and performance behavior are not acceptance claims for this slice. The absence of those measurements is an explicit scope exclusion, not an unresolved test result.

### Evidence targets and documentation

Use `.codex/test-artifacts/223-oxls7-production-lighting-integration/` for `README.md`, the contribution inventory, common API boundary proof, exact build and focused unit-test commands/results, the previously collected actual captures and metadata, source-derived behavior notes, and limitations. Do not create performance data or new device-capture artifacts. Prepare behavior and UI-artwork documentation from the existing actual captures and source evidence only after implementation verification. Gate 2 approval applies to the complete actual documentation package. Archive the final plan and cycle outcome under `.codex/history/` at closeout.

### Risks and unresolved owner decisions

- The source review found no separate sky-only role for `NIGHT_FALLOFF`: it covered physical planes that already receive OX-LS.2 grades. The matched bright-Moon capture remains visibly nocturnal after its removal. This qualitative pair does not claim every nighttime state.
- A visual treatment can appear duplicated while operating on a distinct plane or filling a distinct atmosphere role. The contribution inventory and source ordering review must identify output and purpose, not rely only on function names. Existing installed captures provide qualitative context but are not a substitute for source ownership evidence.
- The API-neutrality requirement may already be satisfied by existing scene-core operations. Do not refactor a compliant boundary just to produce a larger diff.
- Device and performance effects are not newly measured and are excluded from this slice; the acceptance makes no device-interaction or frame-time/PSS stability claim.

### Gate 1 owner decision

The owner approved the bounded scope and verification above, including the explicit exclusion of device and performance tests, the three individually filtered unit-test classes, use of already collected captures as qualitative documentation evidence, the common API boundary pass condition, and the source-derived ordering review. The approval binds to the exact pre-record SHA-256 above; approval metadata and checkpoint updates change the current file hash without changing the accepted scope.

**Context target:** 60% per the roadmap; keep execution within the repository's 70% ceiling and reserve 30% for corrections. Use compact accepted handoffs and targeted call-site reads; do not reopen whole historical plans or expand to another theme. If usage approaches the ceiling, checkpoint and resume this same scope.
