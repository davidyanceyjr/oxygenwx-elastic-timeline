# Cycle plan — 248-ox-run5-release-fixture-acceptance

State: CLOSED
Plan maturity: FINAL
Cycle ID: `248-ox-run5-release-fixture-acceptance`
Roadmap items: OX-RUN.5
Objective: Verify the installed v3 fixture in non-debuggable Release and document supported capabilities, resource limits, and future extension requirements

## Cycle roster and approval records

OX-RUN.5 is the sole roster slice. OX-RUN.4, OX-PACK.5, OX-LS.7, and OX-ATM.7 are DONE. The owner approved this final plan and its listed verification scope on 2026-12-29; implementation is authorized.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "248-ox-run5-release-fixture-acceptance",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-RUN.5",
      "depends_on": [
        "OX-RUN.4",
        "OX-PACK.5",
        "OX-LS.7",
        "OX-ATM.7"
      ],
      "status": "DONE",
      "exit": "A non-debuggable target-device Release independently installs and selects the accepted multi-plane archive, shows its trusted composition at a selected source-valid time, and restores or falls back safely. Exact selection, location, catalog, timeline controls, readout and gesture ownership remain intact. Checked admission stays within accepted limits. A capability ledger distinguishes public pack declarations, app-owned defaults, installed observations, and future additions; unchanged prior lifecycle evidence is cited with its limits.",
      "outcome": "The exact PACK.5 v3 Registered Park fixture was imported and explicitly selected in the non-debuggable Release on Pixel 3 XL. The selected world remained visible; source-qualified startup observer labels were confirmed as one-shot no-op reevaluations. Hourly entry, scrub, world switches, Daily exit, and NOW preserved the required state. Scoped cleanup restored the signed Release and bundled Urban Park. Capability, resource, and future extension limits are documented; application source was unchanged.",
      "evidence": [
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md",
        ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md",
        ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selection-logcat.txt",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.png",
        ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-logcat.txt"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-29",
      "sha256": "bfad81e96c918dadc2d648ada08c5671b8f9066ae5b56b2c067c7de101f03184",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-29",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md",
            "sha256": "c7c0a2a6555e0ff63c19225a32170cf22741d7ff59b2911e6778dd7b4a61dc83"
          },
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.svg",
            "sha256": "0ff3c26eeb840e93ec00a36ce412df17de7ce048212462e96b9cc0e165fd5459"
          },
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.png",
            "sha256": "e7eb640c15769e73c5f1d318969cd30f4abb373813bf1c5b95b10d7be3ebfa97"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
            "sha256": "0395754bed2fbb2e14c08729040f8c68210f37a43b9c63bab989ffe5b69f9bff"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md",
            "sha256": "7c86804db8f46baa07f9e3a571ec474c6a5c732b07f1dd7415c127e026305d84"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.png",
            "sha256": "fae3c3b0e811060db211827454d423ca4ba1b5bd22914c097b27e9c63ed332f1"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.xml",
            "sha256": "e277b54d5a2fa305c9a4f364adeb0ae1d4ac848b82f89c133c86a91cd61c3cc1"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selection-logcat.txt",
            "sha256": "6b5497406a56e8f7e4da77951df170dbf7cd2241b8c538a505e543cc01a5a6c2"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/device-preflight.txt",
            "sha256": "a4a91e9fd33117dbac81fbca02022951fd14adefe0d8128d5e0dbeac8e70fa1e"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-preflight.txt",
            "sha256": "a5ffc67643959498d845d0ec846812b9e58d544fa5f6aa2f3c84dc26f8709b71"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-install-result.txt",
            "sha256": "bb640dd9a25c5831466f6c7c2a338afdeceed5fc9f3cec52d852d5d206f52daf"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/signing-report-no-cache.txt",
            "sha256": "79fadd625578de3e6bc8b669236f739c5a40177db34e21cd64bc7e3f140b3003"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/debug-storage-inventory.txt",
            "sha256": "739eee1e1d1fc9ae380c97d416ba69e52bae7b5af43e902106e89e6961b8d94f"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/picker-transfer.txt",
            "sha256": "9d495516752a62b8c7657538c34f5e7e9256fdb5adc7154da87ed726238133e7"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/picker-file-cleanup-verification.txt",
            "sha256": "37eaaad4c464d91bfe0a7e40a1916c0ced455407f4c4cd8467e79c198d9cf8e8"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-inventory.txt",
            "sha256": "f9809ecc6d856c453a0ee358a308ca3c3ba0f0834c4063ff541bd8857030e697"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-verification.txt",
            "sha256": "6385418472c8b2e3d34674f735c7c05e7d243822345480840e9486b2b85085f3"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-logcat.txt",
            "sha256": "001d64115a586dbf13e2628e9a152d68bdf14f52b79a4a62718ead9a49c77877"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-main.png",
            "sha256": "54bfd8977e8c4dc5aafabe3579792eb6839df4655be66e8a92aed2fbbdecb272"
          }
        ],
        "rejections": [
          {
            "feedback": "Owner selected the tracked PACK.5 reference correction: replace the README hyperlink to the ignored local fixture ZIP with a link to the tracked PACK.5 acceptance README, retain archive path, byte count, and SHA-256 as text, then return the corrected Gate 2 package for owner re-review.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-29"
          }
        ]
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-29",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md",
            "sha256": "26049d762b641626b01169c018d328c40d9f81a786fb327eb8d15457a650529c"
          },
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.svg",
            "sha256": "f5fe31b2d33ad9f4eb1689dfaed75c1eb0d20147510c2d5295227a81f35b5514"
          },
          {
            "path": ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.png",
            "sha256": "d479b5229de8c783eebd04fb4919bd92f984d238e27babacc71ba97448339732"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
            "sha256": "0395754bed2fbb2e14c08729040f8c68210f37a43b9c63bab989ffe5b69f9bff"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md",
            "sha256": "7c86804db8f46baa07f9e3a571ec474c6a5c732b07f1dd7415c127e026305d84"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.png",
            "sha256": "fae3c3b0e811060db211827454d423ca4ba1b5bd22914c097b27e9c63ed332f1"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.xml",
            "sha256": "e277b54d5a2fa305c9a4f364adeb0ae1d4ac848b82f89c133c86a91cd61c3cc1"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry-clock-before.txt",
            "sha256": "c344a728c03d527717c9cc148111ae4b2d0a1eb44bc8d33610aca83cb17c6769"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry-clock-after-input.txt",
            "sha256": "f374925854064fd5a163a3302ca2c24c8e0f38c0417c3de59fa5078d3c75e0ab"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.png",
            "sha256": "1324f13e119cb082abdccd39d4bb7a758e566a00b84627223de00f5e92390ede"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.xml",
            "sha256": "b6003a37837ac0ebfd795aeb4dd88c36313b17b992329e6765990583913f9b3b"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.png",
            "sha256": "4c5882ae32b5901c83b07eb0ae59d772f977facc766e2d2b497852c1aa90f52c"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.xml",
            "sha256": "bbd8fd81a524349aa631f3cff92368b17d0763cfd5b9fd7a7421d966e56f824e"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-urban-selection-logcat.txt",
            "sha256": "24afaff8d00bb80d4a1bce35f352946467c55d750b4ecae76888871e9d4671f7"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.png",
            "sha256": "580e365bb8d5c486fb475a4b27338f387ab0f0f6eab376957abf3308a1c9a30f"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.xml",
            "sha256": "0e80f9df235cc400f4af321c5d0d58c92a00dd42b08a6ef091a1866025afc0a6"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-fixture-selection-logcat.txt",
            "sha256": "b6960486b8d048e3f8af73b3dc1ba2c0f5b2e1519e6b84ab551e37998daa11d5"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.png",
            "sha256": "06ebc339839d78f101814fe65948b89d15006caf9d4dd204c241629a69eb743b"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.xml",
            "sha256": "bbd8fd81a524349aa631f3cff92368b17d0763cfd5b9fd7a7421d966e56f824e"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.png",
            "sha256": "c89dd2beb7c6516bd35a8183821b8bffc74cdf50ec3a93f1d97cc23daa595b7e"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.xml",
            "sha256": "5fe5852076dd432d03085ccea11265c3509b18553bbe02987f275faafa836548"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/daily-exit-snapshot-logcat.txt",
            "sha256": "5cabe6a7b6846984036f9514c791edc2835cad206aaffc3cf74e5aaf6d95348d"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/daily-exit-snapshot-after.png",
            "sha256": "122fe74bb97d2248097d25bf43a703ef198d23ac5ce9554b9d9fd64bfef8de0c"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-clock-before.txt",
            "sha256": "afc18c0ae74b30e3336b207301e62147409406eb4b11a7c503ae80f0229b4f48"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-clock-after.txt",
            "sha256": "c51b36d62fd8b2e185a85e6fe25eedadd1f9e07161abc88f504a03634169179d"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.png",
            "sha256": "4881c0bfce930ea48ec45a4f6338cd70d20efe24737a1257fd74f4da4d8731a6"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.xml",
            "sha256": "4ab1eabbd82a3d0df1eb3f494fb30bdc591d8b4ab1750097653dc360dc53c0cc"
          },
          {
            "path": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-snapshot-logcat.txt",
            "sha256": "d2c417f0d461bf2f21420c9f177414326ca5303a7f10b1eba9db806d4403bd3b"
          }
        ],
        "rejections": [
          {
            "feedback": "Owner selected the tracked PACK.5 reference correction: replace the README hyperlink to the ignored local fixture ZIP with a link to the tracked PACK.5 acceptance README, retain archive path, byte count, and SHA-256 as text, then return the corrected Gate 2 package for owner re-review.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-29"
          }
        ]
      }
    },
    "publication": {
      "status": "pending"
    }
  },
  "closeout": {
    "closed_on": "2026-12-29",
    "summary": "OX-RUN.5 accepted the exact PACK.5 v3 Registered Park archive in the installed non-debuggable Release on Pixel 3 XL. Fresh Release evidence confirms import, explicit selection, Hourly entry and scrub, world switches, return to Daily, NOW, and scoped cleanup with the signed Release restored. The capability ledger records the accepted contract, resource limits, and future-extension boundaries; application source was unchanged. The roadmap now records both owner-approved behavior and UI artwork packages and points to their archived fingerprints. Clarification: the plan's closing 'Review basis and remaining prerequisites' paragraph is earlier pre-Gate 1 planning context; its pending and unperformed statements do not describe this completed cycle. The README banner records the earlier Gate 2 package state; both corrected Gate 2 packages were subsequently owner-approved on 2026-12-29. Gate 3 publication remains pending.",
    "verification": [
      "python3 scripts/dev.py workflow at PUBLISH after Gate 2 approval and the roadmap correction: PASS.",
      "Refreshed Gate 2 behavior and UI artwork fingerprints validate against owner-approved files: PASS via workflow validator.",
      "Local Markdown link audit across README, capability ledger, and both board documents: PASS, 49 local links resolve.",
      "sha256sum and wc -c for the local PACK.5 fixture: PASS, documented SHA-256 and 3919130-byte size match.",
      "git diff --check and git diff --cached --check after staging final documentation updates: PASS.",
      "The candidate contains no app/src changes; original RUN.5 evidence records the source boundary check as PASS.",
      "Automated tests and Gradle test tasks: NOT RUN, excluded by the approved plan.",
      "Commit and push: NOT RUN, pending exact Gate 3 approval."
    ],
    "evidence_directory": ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "248-ox-run5-release-fixture-acceptance",
  "slice_ids": [
    "OX-RUN.5"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md",
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.svg",
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selected-settings.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selection-logcat.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/device-preflight.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-preflight.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-install-result.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/signing-report-no-cache.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/debug-storage-inventory.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/picker-transfer.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/picker-file-cleanup-verification.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-inventory.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-verification.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-logcat.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-main.png",
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md",
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.svg",
    ".codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry-clock-before.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry-clock-after-input.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-urban-selection-logcat.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-fixture-selection-logcat.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/daily-exit-snapshot-logcat.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/daily-exit-snapshot-after.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-clock-before.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-clock-after.txt",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.png",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.xml",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-snapshot-logcat.txt"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate1_implementation_authorized",
    "gate2_documentation_package_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "Gate 2 behavior package approved by owner on 2026-12-29 after README reference correction.",
    "Gate 2 UI artwork package approved by owner on 2026-12-29 after README reference correction."
  ],
  "decisions": [
    "Owner stated Gate 2 is fine and directed commit and push; preserve the current owner-approved Gate 2 behavior and UI artwork records."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Corrected the OX-RUN.5 roadmap board-status line in the Gate 3 closeout candidate; Gate 2 fingerprinted artifacts are unchanged.",
    "Cycle closeout summary and verification are included in the Gate 3 candidate."
  ],
  "evidence": [
    "docs/ROADMAP.md: OX-RUN.5 now lists both owner-approved board paths and archived plan fingerprints.",
    ".codex/plans/248-ox-run5-release-fixture-acceptance.md: owner-approved Gate 2 fingerprints remain unchanged.",
    ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
    ".codex/history/248-ox-run5-release-fixture-acceptance.md"
  ],
  "next_stage_read_set": [
    ".codex/approvals/248-ox-run5-release-fixture-acceptance-publication.json"
  ],
  "next_action": "Verify the approved commit on its approved remote branch before finalizing the published cycle.",
  "handoff": {
    "objective": "Prepare and inspect the exact OX-RUN.5 Gate 3 candidate before owner publication approval.",
    "inputs": [
      ".codex/plans/248-ox-run5-release-fixture-acceptance.md",
      "docs/ROADMAP.md",
      "docs/ROADMAP_SPECIFICATION.md",
      ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md",
      ".codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md"
    ],
    "skill": "Gate 3 candidate audit",
    "outputs": [
      "Owner directed retaining Gate 2 approvals and proceeding to publication preparation.",
      "Roadmap OX-RUN.5 board line now records both owner-approved packages and archived plan fingerprints.",
      "Earlier planning-state conflict is clarified in the prepared closeout summary."
    ],
    "verification": [
      "python3 scripts/dev.py workflow at PUBLISH after the roadmap correction and checkpoint update: PASS.",
      "Local Markdown link audit across README, capability ledger, and both board documents: PASS, 49 links resolve.",
      "sha256sum and wc -c for the local PACK.5 fixture: PASS, documented digest and 3919130-byte size match.",
      "git diff --check and git diff --cached --check after staging the correction: PASS.",
      "Automated tests and Gradle test tasks were not run; the approved plan excludes them."
    ],
    "open_items": [
      "Exact Gate 3 approval bound to the final candidate, message, origin remote, and main branch is pending.",
      "Commit, push, and remote verification remain pending."
    ],
    "next_action": "Generate the final closeout preview, inspect the full candidate and destination, then ask for exact Gate 3 approval."
  }
}
```
<!-- cycle-checkpoint:end -->

## Objective and boundary

Accept one exact PACK.5 v3 Registered Park archive in the installed, non-debuggable Release runtime. Document supported capabilities, resource limits, and requirements for later OBJ/SURF/INFO additions. Use the existing local system-picker import and trusted RUN.1–4 generation, candidate, composition, selection, and recovery paths. The accepted fixture is `.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip`, SHA-256 `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`, content identity `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`. Confirm these values before device use; a changed archive requires Gate 1 review.

This is an acceptance and documentation slice. Make only bounded integration fixes needed to meet the approved PACK/RUN contracts. A new renderer, public capability, platform validation overhaul, broad optimization, new UI control, or changed authoring policy returns to Gate 1. The result cannot establish final Atmosphere artwork, a complete original theme, arbitrary archive compatibility, Play signing, all-device behavior, accessibility matrix, or performance certification.

## Interfaces and invariants

- Preserve complete-generation validation, exact allowed archive/identity policy, current-generation resolution, and no partial visible world. Keep the prior accepted world through rejected or cancelled changes and the existing safe fallback for missing/corrupt/unsupported saved choice.
- Use RUN.2 checked accounting ceiling of 100,663,296 B (96 MiB), including old/new candidate overlap. RUN.2's device report measured candidate-accounting peaks of 40,352,820 B cold and 65,529,428 B with a prior candidate retained. Release currently logs live slots and retained decoded bytes, not a new accounted peak; cite the RUN.2 measurements and inspect the unchanged admission path. Do not describe the Release snapshot as a peak or process-memory measurement.
- Retain the existing exact selected instant, location ID/catalog, hourly/daily mode and controls, touched-date current-local-time double tap, NOW behavior, readable app-owned facts, and main-area/bottom-control gesture routing. Theme actions must not fetch forecast data.
- Treat declaration acceptance, runtime loading, trusted rendering, and installed Release observation as separate evidence levels. Record default app-owned behavior and missing future OBJ/SURF/INFO roles explicitly.

## Execution and acceptance evidence

1. Inspect accepted PACK.5, RUN.2–4, LS.7, ATM.7 contracts and the current Release consumer. Build a matrix for the three public v3 roles (`world.planes.image-png`, `world.receiver.mask-png`, optional `world.sky.fixed-tint`), the four registered resources, and app-owned sky, lighting, atmosphere, and readout operations. For each, state declaration, version/policy, omission/default rule, evidence level, public authoring limit, and the later slice that would extend it. Cite exact PACK.5 encoded limits and RUN.2 decoded/admission accounting; preserve their different meanings.
2. Follow the storage and artifact procedure below on Pixel 3 XL `8AKY0M32X` (Android 12). Establish absent fixture storage and saved preference before importing the exact archive through the non-debuggable Release system picker. Select the imported row explicitly and capture one eligible selected-time world using the evidence map. If owner data prevents the clean baseline, stop for owner disposition.
3. Inspect the trusted composition path and confirm that packs supply no callbacks. Choose one visible role using the eligibility rules below and compare its placement with the corresponding RUN.3 reference. Record differing inputs; the comparison establishes qualitative role placement only. The Debug reference is not a Release selection route.
4. Perform the fresh interaction sequence and apply the evidence map. For reused evidence, compare the fixture, Release path, and relevant source against the cited predecessor commit; list exact captures/logs and source ranges. Repeat an affected check if inputs changed or evidence is missing. A failed or unobservable required condition blocks acceptance; do not infer a pass from source or silently reduce the requirement.
5. Produce `.codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md` and `capability-ledger.md` with actual commands/results, raw captures/logs, limitations and exact prior-evidence citations. At Gate 2, create behavior and UI artwork boards from actual results, audit implementation against this plan, and list every documentation file changed.

## Storage and artifact procedure

Use RUN.4's documented same-signed Debug inspection/cleanup route (`.codex/test-artifacts/247-ox-run4-release-pack-activation/README.md`). Artifact availability is an execution prerequisite, not established by this plan revision.

1. Record `adb devices -l`, installed package path/flags, pulled APK hash and signer, current world, and orientation. Verify both Debug and signed Release artifacts against the intended source and installed signing certificate before any update. Reuse suitable artifacts; conditionally build missing/stale variants under the proposed authorization below. A missing matching signer or failed in-place update blocks device work; do not uninstall or clear app data.
2. Force-stop and install matching Debug in place, without launching it before inventory. Use `run-as com.oxygen.weather.timeline` to inspect exactly `shared_prefs/selected_installed_theme.xml` and `files/installed-scene-packs/registered-park-fixture-v3`. Both must be absent. If either exists, retain it and stop for owner disposition; do not assume it is disposable because RUN.4 once created those paths.
3. Install matching signed Release in place, verify its hash/signer and absence of `DEBUGGABLE`, then launch. Stage the exact ZIP under a cycle-specific unused Downloads filename, verify its transferred hash, and perform the Release sequence. Record all test-created paths.
4. After evidence capture, force-stop, install matching Debug in place, and remove only the two inventoried paths created by this run. Verify absence with `run-as`. Remove only this run's staged picker file and restore recorded orientation. Reinstall the verified signed Release, verify its installed identity/flags, and capture `startup-restore:no-saved-world` and the bundled active world. If execution stops after mutations, perform the same scoped cleanup when possible and record any failure as unresolved.

No whole-device rollback is claimed: ordinary timeline selection and normal cache/catalog activity may change. Final variant is Release, matching RUN.4's recorded final variant; a different starting variant requires owner disposition before mutation.

## Interaction acceptance table

| Requirement | Evidence route | Pass condition |
| --- | --- | --- |
| Release import, selection and visible world | Fresh clean-baseline import and explicit row selection | Approved content identity publishes and the complete world is readable. Current-generation resolution is supported by the gateway/installer source and prior storage proof; label generation details not directly observable in Release. |
| Selection, place/catalog, facts and source fetch | Paired `theme-action-before`/`theme-action-after` for each fresh selection; screenshots/XML around the action | Exact selected instant, location ID, catalog identity and displayed facts remain unchanged; source-load count does not increase. |
| Daily movement, main-area day gesture and location route | RUN.4 captures/logs under the reuse rule in step 4 | Existing daily selection, gesture ownership and location route remain supported by applicable installed evidence. |
| Hourly entry, scrubbing, world switching and exit | One fresh sequence under P.2.35: double tap another covered date; scrub within that date; record the instant; select Urban Park and then the accepted fixture while hourly; double tap the hourly timeline to exit | Entry uses the target below. Scrubbing changes the selector within the same supported date without snapping to weather markers. Both world switches retain the exact scrubbed instant, catalog/place and Hourly scale. Exit shows Daily scale and preserves that exact instant. Here precision means retaining the full logged Instant, including fractional seconds when present; it does not mean minute-resolution weather facts. |
| Touched-date current-local-time entry | Entry action in the hourly sequence; clock brackets, XML notice and exact selection snapshot | Apply P.2.35 in the catalog time zone. Selected target lies within the mapped action-time bounds below, or equals the contract's coverage resolution with its adjustment notice. Record touched date, bounds, selected instant and notice. |
| NOW | After returning to daily, tap the existing NOW block; capture clock brackets and selection | Selected instant falls inside the recorded action-time bounds; place/catalog and world stay unchanged. If unavailable, record why and obtain owner disposition before closure. |
| Restore, rejected/unavailable fallback and legacy compatibility | RUN.1–4 exact installed/validator evidence under the reuse rule | Prior results remain applicable and traceable; installed observations and validator-only evidence remain separately labeled. Fresh hourly switching is covered above. |

## Evidence map and comparison criteria

Existing instrumentation is the planned observation route. No new logger or diagnostic UI is proposed.

| Required value | Observation method and timing | Acceptance and limits |
| --- | --- | --- |
| Exact selected instant, place/catalog, world and counters | `OXReleaseWorld` records: match process ID and request ID, `selectedInstant`, `locationId`, `catalogOrigin`, `datasetId`, `catalogRevisionId`/`storedPayloadSha256`, pack/content IDs and `sourceLoadCalls`. Pair before/after events for theme actions. | Compare full values, not formatted clock labels. A process change invalidates a counter delta. Import and startup activity are recorded separately from selection. |
| Exact instant after a timeline action | Once the action settles, capture screen/XML, open Settings and explicitly reselect the current fixture to obtain `selection-request`/`theme-action-before`; use that pre-selection value as the snapshot. Capture the resulting after-event and screen/XML as well. The first planned switch to Urban Park can supply the post-scrub snapshot. | The snapshot selection must itself preserve timestamp, catalog and counters. Record it as an additional theme action, not a passive timeline event. Missing events or a state change during collection leave the check unresolved. |
| Mode, selector movement and readable facts | Original screen/XML before and after entry, scrub, each world switch and exit. `catalogTimeline` semantics expose Hourly/Daily scale, selected-time label, fact/source-time disclosure and adjustment notice. | Wait for transitions to settle. Verify date/axis remains fixed during scrub, mode persists through switches, and facts remain readable. UI labels supplement exact log timestamps. Source inspection supports ownership but cannot establish the installed mode. |
| Clock-dependent entry and NOW | Record device UTC clock immediately before and after input, plus catalog time zone and touched date. Convert the bracket to the catalog zone. For daily double tap, extend the lower bound by the existing 1-second `latestNow` sampling interval before mapping wall-clock times onto the touched date. NOW uses the direct clock bracket. | Preserve clock-read precision in the bounds. Apply P.2.35 coverage resolution to the entry interval; choose a date/time away from DST ambiguity or coverage boundaries for the normal path. If bounds cannot distinguish correct entry from a wrong target, recollect; do not widen them after seeing a failure. The post-action logged instant must fall within the resulting bounds. |
| Source identity and eligible role | Capture catalog identity/hash from Release logs and selected fact/time/provenance from UI disclosures. Use source inspection tied to that catalog and selected instant to explain role eligibility; private catalog extraction is not part of the two-path storage procedure. | Require supplied selected-time facts supporting the chosen role, with no unavailable/stale fallback substituted as proof. If provenance, coverage or role eligibility cannot be established, the observation is blocked. |
| Resource admission and generation | Release `liveCandidateSlots`, `retainedDecodedBytes`, `decodeInFlight`; current gateway/installer/loader source; RUN.2 measured accounting and RUN.1 generation proof | Check the unchanged 96 MiB admission policy, at most two candidate slots and one decode in flight. Cite RUN.2 peaks separately; Release snapshots are neither new peaks nor process-memory measurements. |

For the visible comparison, choose one supported role after source preflight and record the choice before capture:

- Prefer a daytime state with valid selected-time solar/lighting inputs and a visibly distinguishable Foreground walkway receiver response. Compare its confinement and placement against the RUN.3 Sun pair and mapping matrix; it must remain on the registered receiver, without displacing the physical planes or obscuring required facts.
- If that role is unavailable, use a source-supplied FOG/FREEZING_FOG/HAZE_SMOKE state supported by the current composition. Compare its distant veil placement against the RUN.3 FOG pair: behind foreground/readout surfaces with required facts readable. Visibility alone does not qualify the role, as documented by ATM.7.

Only one eligible role is required. If neither is available or the effect cannot be distinguished, stop with the missing evidence; do not infer visible success from declarations or source. Record input differences from the Debug reference; neither brightness equality nor pixel parity is a pass condition. Reference `.codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md` and its linked Sun/FOG pairs.

## Proposed verification authorization at Gate 1

- Read-only source, fixture/APK hash, signing/package flag and device inventory checks. After Gate 1 approval, same-signed in-place Debug installation and `run-as` inspection are included in preflight; the installation changes the installed variant; the inventory itself is read-only.
- Conditional `./gradlew :app:assembleRelease --console=plain` and `./gradlew :app:assembleDebug --console=plain` when an artifact is missing, stale or affected by an approved fix. `./gradlew :app:signingReport --console=plain`, local `zipalign`/`apksigner` signing and verification, APK pull/hash checks, and signer-checked `adb install --no-incremental -r` for the storage procedure are included. Never expose signing credentials in evidence.
- System-picker import, the table's input actions and snapshot reselections, device clock reads, screenshots/UI hierarchies/log capture, scoped cleanup and final Release restoration are included. Use only the exact storage paths and test-created Downloads file identified above.
- No routine benchmark, broad test suite, device matrix, or automated unit tests. If an integration defect changes code, propose the smallest relevant existing test command for owner authorization before running it; a material change returns to Gate 1.

## Review basis and remaining prerequisites

The read-only audit examined commits `e4a4709` (PACK.5), `1a3d674` (RUN.1), `f41912e` (RUN.2), `8558df6` (RUN.3), `d5d613a` (RUN.4), `72fab44` and `3394d0c` (workflow), with the corresponding PACK/RUN board sources and evidence plus LS.7/ATM.7 board documentation. Application source is unchanged between RUN.4 and current HEAD; execution must recheck the relevant source before reusing evidence. Historical board approval labels are interpreted with their cycle records, not as new approvals.

RUN.5 adds the fresh Release sequence above and the capability ledger. Device connectivity was recorded during earlier planning, not rechecked during this revision. Matching APKs/signers, absent private theme state, a suitable source-valid role, and observable action values remain execution prerequisites. No implementation, builds, automated tests or device actions were performed for this audit revision. Gate 1 approval and verification authorization remain pending; the revision handoff is retained in the checkpoint.
