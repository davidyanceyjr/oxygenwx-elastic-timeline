# Cycle plan — 222-oxls6-source-aware-shadows

State: CLOSED
Plan maturity: FINAL
Cycle ID: `222-oxls6-source-aware-shadows`
Roadmap items: OX-LS.6
Objective: Make the two approved source-aware Park walkway shadows legible at normal scene scale while preserving the already verified stone-pillar inscription treatment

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
  "cycle_id": "222-oxls6-source-aware-shadows",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.6",
      "depends_on": [
        "OX-LS.5"
      ],
      "status": "DONE",
      "exit": "Installed clear morning, high-midday and late-afternoon daylight frames show distinct, anchored caster silhouettes at normal full-screen scale, moving away from the resolved solar direction with bounded receiver-plane footprints and plausible softness. Cloud attenuation visibly weakens direct-shadow contrast without creating new weather facts. An eligible bright-Moon night may show restrained but identifiable natural shadows; a low/absent/unsupported Moon does not produce a strong shadow. OX-LS.5 lamp pools, bulbs, and air glow remain visible and unchanged above the natural-shadow stage; other contributions are unchanged outside the selected shadow silhouettes. Contact shadows remain stable. No shadow spills outside the receiving surface or overlays sky, celestial objects or unrelated readouts. Repeated evaluation of the same state yields the same projected geometry. The four painted stone-pillar inscription lines remain readable at normal full-screen scene scale in daylight and night without clipping or overlap, while keeping their existing text and placard placement. Explicitly identify the two-caster coverage limit and the deferred, unassigned local-emitter occlusion in the closeout.",
      "outcome": "Implemented and verified source-aware Park walkway shadows for the two approved casters. Final installed morning, high-midday, and late-afternoon captures show distinct receiver-anchored silhouettes; the overcast sample weakens contrast; bright-Moon and weak/below-horizon eligibility behaves within the approved bounds; the four-line pillar inscription remains readable. OX-LS.5 emitter behavior is unchanged. Local artificial-emitter pool occlusion remains deferred and unassigned.",
      "evidence": [
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final.png",
        ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Product owner",
      "approved_on": "2026-12-20",
      "sha256": "b8b6a4bb473dccb538593c5bd6ebe37279780004e66902d492ba0206f726a35c",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Product owner",
        "approved_on": "2026-12-20",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
            "sha256": "e119febd1cae07046407ddc6afecdf847a04203bb34f7e81d4c593c754184ca8"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md",
            "sha256": "03062617e2e45f20a3bb034d762ba59d19b8c2283107780dd437d36c51ebaea7"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.md",
            "sha256": "5642b6b26163a5c2fb6894b03231b7db62f2ffa9d520913b47e398381bfab045"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.svg",
            "sha256": "be01c8cda154209229d620beff6cf94c577dc16cab297f4fc92fc7afddc3d277"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png",
            "sha256": "118d614e5e1200babf330c812266c265165d24012991db5a86c1f5f8de082788"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.svg",
            "sha256": "8bc6f27a1f20ae8c9e529d49d428f629dc81481f3a3b163ff083423a11c5bbf9"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.png",
            "sha256": "ec3ff3f7a5d8f878f76091282db12c368eb9692d19e0a8a72427367a05ef8ca3"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json",
            "sha256": "f31ca5034850d60721c3dda0cc64bcaa1f29962be56d3c0740aea3cc9369091d"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Product owner",
        "approved_on": "2026-12-20",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.md",
            "sha256": "48cca7232aab452052d2e320228ff0b9114786e1f068216b74298357d55b7598"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.svg",
            "sha256": "4ab6bb8131adf44fe6c110c3afa43b73338256568f8dd675663601b99da0d96e"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png",
            "sha256": "84c9afd8eea0a95e89e54d9ffe6cdfe1f6005d3dbc17e7cd9775bcc6f5b42344"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final.png",
            "sha256": "7a004c5fe6e7f6b867092cd30c41f0657f62ec498721e5ab4e887ddc5a4aadfd"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final-ui.xml",
            "sha256": "d26d16c49a6d239b671ebfea9aa6a9d839aa33c9d149a4f0402833b6dbade25b"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final-metadata.json",
            "sha256": "aaf7cb753aad5d6078c52ab593433d4c4da4d6c11f3be52e95458673ebce1dfb"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final.png",
            "sha256": "a624611ed4185ecb4ff84394ecdd012d4d54b105fa1961a5c1627a1d45bedfb2"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final-ui.xml",
            "sha256": "f53d433aa8e95cba456a778d4a0a79ae6e01572828e5b16252af4062a32f5b2f"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final-metadata.json",
            "sha256": "f7c2bd1bc752fa1f2c3e1e6021d4e7da034d50ef7576b53a6b295a9418366923"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final.png",
            "sha256": "aedec1f81121a4d24cff348713ee1d7a82be52a2f3cdf65a766e41ce82b10a79"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final-ui.xml",
            "sha256": "93e244c8acb71fbeb89bb9dbd67db252bdb7f3adc4173c0fb3e8bdcc427745db"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final-metadata.json",
            "sha256": "fcd76613eee514dd95e598ab0b9fa930bf64c968678353184c4b7388f83a9042"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final.png",
            "sha256": "6c3a12e80e6c89b608bbd7bc55dfc9c036c698f4556699b85d9bf3bb74fea12d"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final-ui.xml",
            "sha256": "28f7e2ae5d4459c12dbe8804f8872376459cc90847d16c48e5fb45d423bb6e78"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final-metadata.json",
            "sha256": "39063719572f0c12cc1b0ab9024ba2b6a398e1edac489becf1cfc7171a440cc4"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final.png",
            "sha256": "1e2d5e32962f05a8176893a9f166f4d75d6a7f548d6fba6fb6c30580edfd74a9"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final-ui.xml",
            "sha256": "4f1c67ab96fd7d4156262d4e3aa749e39a5f3bb95838178904e823c1d7d3a21f"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final-metadata.json",
            "sha256": "140d160013e23c932344e85e42b25edb38ca20f2187eed6dbdf272b954777109"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final.png",
            "sha256": "e4ceef9b65d74bc1963b1d949c20dc4929b26f5b841e9d705a2fe160432b50e1"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final-ui.xml",
            "sha256": "ae491371e6d932045cf5f039877a8015ad7427076105eaa6a70a84890bd09260"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final-metadata.json",
            "sha256": "3043b5fc04df690eb92d949964aa259d839fe71d0324f15a4f412c6ed6568d6f"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final.png",
            "sha256": "25fa544cb48abfd9b48c70c4898cd5b5fe566c06cd46cd8e5f03747a9a40cf2c"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final-ui.xml",
            "sha256": "a8bcdf97e1a1b09734592fb78409d4088e7a6245628d4b83ec8ce3f995d027ea"
          },
          {
            "path": ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final-metadata.json",
            "sha256": "af98cedad2670928821979afeae0b43999dee830bec86b42556bb1c493fcac10"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "Product owner",
      "approved_on": "2026-12-20",
      "remote": "origin",
      "branch": "main",
      "commit_message": "feat(scene): add source-aware Park walkway shadows",
      "commit_sha": "71b4989a95167a93d932ca3cdd414ce09ff25fe1",
      "remote_branch_verified_sha": "71b4989a95167a93d932ca3cdd414ce09ff25fe1",
      "verified_on": "2026-12-20"
    }
  },
  "closeout": {
    "closed_on": "2026-12-20",
    "summary": "OX-LS.6 is implemented, Gate 2 documentation is approved, and the approved candidate is published on origin/main as 71b4989a95167a93d932ca3cdd414ce09ff25fe1. The approved two-caster natural-shadow behavior is verified on the installed final APK, including distinct morning/midday/late-afternoon silhouettes, weakened overcast contrast, Moon gating, and the readable four-line pillar inscription. OX-LS.5 emitter behavior remains unchanged. Coverage is limited to two casters; local artificial-emitter pool occlusion is deferred and unassigned.",
    "verification": [
      "./gradlew :app:assembleDebug — PASS",
      "adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk — PASS",
      "Local and installed APK SHA-256 c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b — MATCH",
      "Required final installed scene captures and paired accessibility hierarchies — PASS",
      "Source metadata JSON and documentation relative-link checks — PASS",
      "git diff --check — PASS",
      "Automated tests — NOT RUN, as authorized by the approved plan",
      "Gate 2 behavior and UI-artwork packages — APPROVED on 2026-12-20",
      "Gate 3 commit and push — PASS; origin/main verified at 71b4989a95167a93d932ca3cdd414ce09ff25fe1"
    ],
    "evidence_directory": ".codex/test-artifacts/222-oxls6-source-aware-shadows/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "222-oxls6-source-aware-shadows",
  "slice_ids": [
    "OX-LS.6"
  ],
  "stage": "CLOSED",
  "prior_cycle_state": "IDLE",
  "accepted_boards": [
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final-metadata.json"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate3_publication_approved",
    "gate3_commit_pushed_and_verified"
  ],
  "decisions": [
    "Installed morning and near-noon frames under the approved 0.48 solar / 0.24 lunar caps still do not show distinct caster silhouettes at normal full-screen scale; the visible-shadow exit criterion failed.",
    "The four stone-pillar inscription lines are legible at normal scale in the installed daylight captures.",
    "After the device was unlocked and connected, the same approved cap APK was captured in late-afternoon daylight, overcast daylight, eligible bright-Moon night, and weak/ineligible-Moon night. The late-afternoon and eligible-Moon captures still show no identifiable caster silhouette; the weak-Moon capture shows no strong shadow; the overcast capture has no silhouette to compare for relative attenuation.",
    "Reopened Gate 1: The approved 0.48 solar / 0.24 lunar caps still fail normal-scale installed silhouette acceptance. Any next attempt must revise how the two existing source masks project onto the walkway receiver; this changes the approved projection footprint and requires renewed Gate 1 approval.",
    "Product owner approved the receiver-anchored Park shadow-footprint plan for OX-LS.6 on 2026-12-20.",
    "Reduced the two receiver-space footprint widths to 52 px and 58 px under the approved source-mask/anchor scope; final installed morning, midday, and late-afternoon frames show distinct silhouettes.",
    "Final APK and installed APK hashes match; all selected-state XML and metadata sidecars parse and link checks pass; automated tests were not run.",
    "Both Gate 2 packages and the Gate 3 candidate were approved; commit 71b4989a95167a93d932ca3cdd414ce09ff25fe1 was pushed and verified on origin/main."
  ],
  "open_questions": [],
  "completed_outputs": [
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-implementation-review.md",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LS.6 after Gate 1.",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.svg",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 2 behavior and UI-artwork packages approved and fingerprinted by the product owner on 2026-12-20.",
    "Closed slice OX-LS.6 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-implementation-review.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-morning.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-midday.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-evening.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-late-afternoon.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-late-afternoon-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-late-afternoon-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-overcast.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-overcast-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-overcast-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-bright-moon.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-bright-moon-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-bright-moon-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-weak-moon.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-weak-moon-ui.xml",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-weak-moon-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-morning-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-midday-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/shadow-cap-evening-metadata.json",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-cloud-control-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/receiver-geometry.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/README.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png",
    ".codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json",
    ".codex/history/222-oxls6-source-aware-shadows.md"
  ],
  "next_stage_read_set": [],
  "next_action": "Cycle closed; OX-LS.7 planning was separately selected by the owner."
}
```
<!-- cycle-checkpoint:end -->

## Gate 1 candidate: receiver-anchored Park shadow footprints

**Approval state:** The product owner approved this revised candidate on 2026-12-20. The approved 0.48 solar / 0.24 lunar caps are implemented and installed, but the daylight captures in `shadow-cap-implementation-review.md` still do not show distinct caster silhouettes at normal full-screen scale. This revision authorizes receiver-anchored shadow-only footprints for the same streetlamp and mural-wall/ivy casters. It retains the current caps, source strengths, eligibility, direction conventions, cloud response, walkway receiver, contact shadows, and OX-LS.5 ordering. The owner selected the two casters, deferred local artificial-emitter pool occlusion and left it unassigned, and required OX-LS.5 emitter behavior to remain unchanged. Automated tests remain unauthorized.

### Dependency and repository evidence

OX-LS.5 is published at `0884ccfd9ff93142eee09fb1c7ab30352d849c1` on `origin/main`. The Gate 3 approval record is `.codex/approvals/221-oxls5-artificial-emitters-publication.json`; its approved trailers are on the commit, and `git ls-remote origin refs/heads/main` returned the same commit. This resolves the OX-LS.6 dependency. The earlier archived OX-LS.5 closeout prose still says publication is pending; the exact approval record and remote tip establish the actual publication result.

The active source artwork is an 887 × 1774 foreground matte. Its current SHA-256 is `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`; the walkway receiver mask is 887 × 1774 with SHA-256 `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed`, and its declared bounds are `(298,1208)-(698,1773)`. The existing blue-wall receiver is separately declared at `(6,920)-(382,1291)` and is outside this slice's receiving surface.

The Park resolves solar direction from the sunrise-to-sunset scene-left/right convention, lunar direction from the east-left/west-right convention, and gates lunar response to nighttime, above-horizon direction, and illumination above `0.005`. The current installed implementation translates the two full source-grid masks and clips their resulting response to the walkway. It uses the approved 0.48 solar / 0.24 lunar contrast caps, but installed morning and near-noon frames still fail the full-screen silhouette criterion. Current nonzero-alpha mask bounds are streetlamp `(709,304)-(864,1193)` and mural edge `(312,878)-(391,1129)` on the 887 × 1774 grid; the walkway receiver bounds are `(298,1208)-(698,1773)`. The exact projected overlap therefore depends on source direction and length, and the full source mask translation has not made a distinct receiver-plane silhouette visible. This candidate changes only the mapping from those same two source contours to their walkway shadow footprints. The Park contribution order keeps foreground solar/lunar response, `NIGHT_FALLOFF`, emitter air glow, bulbs and pools, then painted/readable surfaces and precipitation. The contribution inventory is: OX-LS.2 ambient plate grade; OX-LS.3 solar response; OX-LS.4 lunar response; Park `NIGHT_FALLOFF`; OX-LS.5 per-emitter bulb, air-glow and pool contributions; plus sky, cloud and precipitation passes. Shadow contrast remains within the existing foreground solar/lunar stage; later lunar and OX-LS.5 contributions remain above it.

### Intended outcome and bounded changes

Revise only the source-to-walkway shadow footprint for exactly two natural-source casters: (1) the metal lantern and post of the right-side streetlamp, excluding its fabric banner, and (2) the exposed mural-wall/ivy edge where it meets the walkway on scene-left. Keep the existing 887 × 1774 source grid, shared `ScenePlaneTransform`, foreground alpha, and walkway receiver mask. Re-author the two shadow-only receiver footprints from the existing caster contours so each has a recorded contact/anchor at its nearest valid walkway edge and projects a recognizable caster silhouette into the visible walkway. Do not change the source artwork or add a caster. Record each caster contour bound, receiver anchor/contact point, projected footprint bound, and asset SHA-256.

Keep direct-light attenuation inside the corresponding isolated solar or lunar response. Apply the existing neutral silhouette-contrast term only within each new receiver-anchored footprint, clipped to the walkway receiver and foreground alpha. The footprints must be derived from the same caster contours, touch their recorded receiver-side contact anchors, and move away from the resolved source. They may reshape or foreshorten the existing source masks to make the cast silhouettes recognizable on the walkway; no unrelated darkening or extra caster is allowed. Keep the existing maximum projected length of 280 source pixels and the 12 px feather radius. Preserve the existing opacity caps of 0.48 solar and 0.24 lunar, source-strength factors, and cloud multiplier. Resolve strength only when the matching source response is eligible: solar uses the existing resolved source response; lunar remains proportional to illumination and is omitted at or below the existing `0.005` cutoff. Draw contrast in the existing foreground solar/lunar stage before the later eligible lunar response (where applicable), `NIGHT_FALLOFF`, and OX-LS.5 emitter passes, leaving later Moonlight and lamp pools visible above the shadows. Use the existing accepted source eligibility and direction in `EnvironmentalLightingState` and the Park resolvers; add no provider fields, astronomy, or weather facts. Keep the projection an explicitly illustrative artwork convention, not measured 3D geometry. For the Sun, retain `h = (2 × sunrise-to-sunset progress − 1) × cos(elevation)`; for the Moon, retain `h = −sin(azimuth) × cos(elevation)`. Footprints extend opposite that horizontal component and toward image-down using normalized vector `(-h, 1)`. The length remains `280 × (1 − sin(elevation))`, clamped to `[0,280]`, so it stays finite near the horizon and shrinks toward overhead light. Solar contrast continues to weaken with the existing cloud multiplier.

The owner scope decision on 2026-12-18 is to keep both selected casters and defer local artificial-emitter pool occlusion from OX-LS.6. Source-grid review found no meaningful overlap between these casters and the existing streetlamp-east pool along the away-from-local-emitter direction used for point-emitter occlusion. No local pool shadow is required or authorized in this cycle. Leave that capability unassigned until future owner-reviewed scope identifies a caster/receiver pair with supported overlap. Do not change OX-LS.5 emitter behavior.

Add a separate persistent contact term at the two caster bases. Keep it within the walkway receiver and foreground alpha, use no more than 0.12 opacity with a 4 px feather radius, and compose it into the walkway before the unchanged OX-LS.5 emitter passes. This keeps the contact geometry independent of time and source eligibility while leaving lamp pools, bulbs, and air glow unattenuated and unchanged. Keep it below painted/readable data surfaces. Do not add a global black overlay or change the ordering of sky, celestial, cloud, precipitation, or readable-data passes.

The already implemented four-line stone-pillar inscription treatment remains in scope as a preserved result. Keep its text, pigment, fit, line placement, projection, placard art, and click target unchanged. The installed daylight captures show the four lines are readable at normal scale. Do not add backing, alter mural readouts, or change pillar treatment while revising shadow footprints.

The already installed implementation contains the two source masks, source resolvers, contact shadows, bounded response clipping, and the .48/.24 contrast caps. This revision may update the two shadow-only footprints and the source-to-receiver projection operation needed to anchor and shape them. It must not alter the selected source contours, cap values, source factors, cloud response, eligibility, contact-shadow treatment, or contribution order. Do not edit the OX-LS.5 emitter implementation. No changes to lunar artwork/phase rendering, celestial positions, or non-Park scene paths.

### Acceptance and verification authorized by Gate 1

The installed Urban Park must show distinct solar silhouettes at normal full-screen scale in clear morning, near solar noon, and late-afternoon daylight while the Sun remains above the horizon. Each silhouette must visibly move away from the resolved source, stay attached to its recorded caster contact anchor, and fit inside the existing walkway receiver. Overcast attenuation must visibly reduce contrast. An eligible bright Moon may produce restrained but identifiable shadowing; weak, absent, below-horizon, daytime, and below-cutoff Moon states must not produce a strong shadow. The contact term must remain fixed. OX-LS.5 lamp pools, bulbs, and air glow must remain visible and unchanged above the natural-shadow stage. Repeated resolution of the same state must yield identical source-space footprint geometry. Shadow darkening must stay clipped to the two silhouettes on the walkway/foreground; it must not reach sky, celestial objects, painted-data surfaces, or other receivers. Preserve and recapture the four existing pillar inscription lines to confirm they remain readable at normal full-screen scale in daylight and night without clipping or overlap. Keep wording, text regions, line placement, and semantics unchanged. Closeout must name the two-caster limit and record local artificial-emitter pool occlusion as deferred and unassigned.

After renewed Gate 1 approval, use source-derived manual inspection of receiver anchors, source direction, eligibility, finite footprint bounds, source isolation, unchanged contrast caps, cloud attenuation, OX-LS.5 contribution invariance, and mask clipping; do not add or run automated tests. Build the debug app with `./gradlew :app:assembleDebug`, install it on the attached Pixel 3 XL (`8AKY0M32X`), and capture the actual production Park scene for clear morning, near-noon, late-afternoon daylight, overcast daylight, eligible bright-Moon night, and weak/ineligible Moon states. For shadows, include matched full-screen comparisons to confirm identifiable silhouettes and weaker contrast for cloud or weak-source states. The overcast, eligible-Moon, weak-Moon, and late-afternoon captures in `shadow-cap-implementation-review.md` belong to the earlier approved cap APK and do not verify the revised footprint. The device is currently unlocked and connected. Recapture matching Phoenix daylight and eligible-night pillar states to confirm the existing readable treatment remains intact. Verify all selected states from paired accessibility metadata. Compare the unchanged OX-LS.5 contribution path against its pre-change behavior using source-derived or installed evidence; do not add debug controls or alter the emitter path for this comparison. Record capture metadata, device/build details, exact commands and actual pass/fail/not-run results. Do not substitute mockups for installed evidence.

Evidence target: `.codex/test-artifacts/222-oxls6-source-aware-shadows/` with the two caster masks and hashes/bounds/anchors, receiver diagram, source-state metadata, solar/lunar source-isolation comparison, unchanged OX-LS.5 contribution evidence, paired daylight/night pillar-inscription captures, installed captures, and `README.md`. The README must state that local artificial-emitter pool occlusion is deferred and unassigned. Gate 2 behavior and UI-artwork documentation is required because visible renderer output changes; prepare it from actual implementation and captures only after implementation verification, then request the owner's approval of the complete package. Keep the plan and eventual closeout under `.codex/history/` after the applicable gates.

### Exclusions and risks

No local artificial-emitter pool occlusion; no changes to OX-LS.5 emitters; no third caster; no full shadow engine or ray tracing; arbitrary receivers; terrain, reflections, seasonal occlusion, or every Park object; new lighting/weather inputs; a second Park theme; changes to First City, sky/celestial/cloud/precipitation behavior, lunar phase artwork, mural readouts, other painted-data surfaces, or pillar treatment; unrelated renderer cleanup; performance work; broad test suites; or committing/pushing. The deferred local-emitter capability remains unassigned until future owner-reviewed scope. The revised 2D projection and caster heights are artwork conventions, not measured physical geometry. Contrast must remain within the current 0.48 solar and 0.24 lunar caps, and darkening must remain inside the two selected silhouette footprints and walkway receiver.

### Context estimate and read discipline

The available runtime context-window size is not exposed, so a percentage cannot be established. The potentially relevant source files total 3,812 lines and 168,868 bytes, dominated by AtmosphericScene.kt (2,891 lines). Reading the whole file set is unnecessary. Target the existing direction/composition call-site ranges, source resolvers and shared draw operation, accepted OX-LS.1–5 contracts, and the relevant artwork/mask regions. Estimated input proxy for this narrowed research set: about 3,000–5,000 tokens; this is an estimate, not measured usage. Implementation, correction and installed-evidence context adds uncertain cost.

The already completed pillar treatment remains unchanged; installed daylight evidence confirms legibility. The current 0.48 solar / 0.24 lunar caps are installed, but morning and near-noon full-screen captures still lack distinct silhouettes. This Gate 1 revision keeps those caps and proposes reshaping/anchoring only the receiver-plane footprints of the same two caster contours within the existing 280-source-pixel maximum and walkway receiver. The projection convention, source scaling, cloud attenuation, eligibility, contact terms, and lamp contribution ordering remain unchanged. Acceptance still requires visible solar silhouettes and weaker contrast for overcast or weak sources.

Keep execution at or below the roadmap's 60% context target and the repository's 70% ceiling, leaving at least 30% for corrections. If usage approaches the ceiling, checkpoint and resume the same cycle and scope; do not split automatically.

## Review disposition

The original review bounded the two selected casters, source conventions, receiver, caps, contribution order, and verification. Local artificial-emitter pool occlusion remains deferred and unassigned, with OX-LS.5 unchanged. The owner-requested stone-pillar inscription treatment was implemented and installed; current daylight frames show the existing wording and lines are readable. The 0.48 solar / 0.24 lunar cap revision was approved, built, and installed, but visible-shadow acceptance still fails in the morning and near-noon frames. This Gate 1 candidate keeps those caps and changes the receiver-plane footprint mapping for the same two casters so a recognizable shape reaches the walkway from each recorded contact anchor. It retains the existing source formulas, eligibility, cloud scaling, 280px maximum, receiver, contact treatment, and lamp isolation. The product owner approved this exact revised footprint plan on 2026-12-20. OX-LS.7 remains PLANNED and is not selected or activated.
