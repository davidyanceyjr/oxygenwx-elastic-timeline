# Cycle plan — 235-ox-sky2-sky-composition

State: CLOSED
Plan maturity: FINAL
Cycle ID: `235-ox-sky2-sky-composition`
Roadmap items: OX-SKY.2
Objective: Prove a trusted alternate selected-time palette in the existing Park sky underlay, while preserving the default Park output, selected-time authority, and existing receiver and ambient lighting inputs.

## Cycle roster and approval records

This workstream uses the `three_gate` workflow. Gate 1 binds approval to this plan and its authorized verification. Behavior and UI documentation are prepared from actual results at Gate 2.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "235-ox-sky2-sky-composition",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-SKY.2",
      "depends_on": [
        "OX-SKY.1",
        "OX-LUN.10"
      ],
      "status": "DONE",
      "exit": "A debug-only control on the production catalog Park route supplies one distinct finite alternate palette to the existing SKY_UNDERLAY draw. Matched default/alternate installed states show visible sky variation with unchanged selected instant, weather facts, semantic mode, celestial positions, cloud/visibility ownership, receiver grades, ambient light, and required text. The default route matches the accepted OX-SKY.1 output. Reverse scrub and profile/world switch-return show no stale color; missing-input fallback and exact PACK.1 candidate fields are recorded. No public schema or mandatory capability is introduced.",
      "outcome": "The DEBUG-only alternate SelectedTimeSkyPalette is composed after the weather sky in Park SKY_UNDERLAY. Matched installed profiles at recorded instants within the owner-approved 15-minute window show visible sky variation with identical paired selected instants and weather facts; reverse scrub, profile toggle, and Park world-return evidence show no stale palette. Existing selected-time, receiver, ambient, celestial, haze, cloud, and text owners are retained; missing-input fallback is unchanged by source review.",
      "evidence": [
        ".codex/test-artifacts/235-ox-sky2-sky-composition/README.md",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.xml",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.xml",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.xml",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-dusk-533.xml",
        ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.xml"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-24",
      "sha256": "d435e43f8cc7463d39c136c42645862d18f65118f372cda62fc7ffd5f82eb859",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/README.md",
            "sha256": "926054b4cad7455ff3318605dc9096b032a0e94f4470777e06106fcc11babaf5"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md",
            "sha256": "cef59865343e7f39ade83e44201dd6d517a8c8074189c99676d2c601c28b4f4a"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.dot",
            "sha256": "2d86bc5c09a8c90b9f71ac4529a9e3de5f829922821e5627901bf4eca293c205"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.svg",
            "sha256": "15593660489057c079afd749c5284e3c511020583c41f6c9e58ea61394f42e54"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.png",
            "sha256": "4ada14c3e2aebe84a2c2a9567f0c735dd6126c1991be25990e0f80ce84e91b35"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md",
            "sha256": "fbb928a89351470a3551011f03fb2ea10e18c5a418240e55a89c1ff9fccd60e9"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.png",
            "sha256": "804e36d82614135ced0229f5341e2adff98a714d45002e47bb18ec70329909eb"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.png",
            "sha256": "0c32ba5dc4ed32fd082196a0335b705c1edc079748cf29587b3cc7133a13fd30"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.json",
            "sha256": "e11b09d618eafb9d74149d4bcd19bd6862073d61b2484d095ca66c5bd0d3c917"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.xml",
            "sha256": "19a2189a6b415d33622fc4513cfef3685a6eac1d99bc8d0ff464f04c802af0a8"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.png",
            "sha256": "af8ff2d0ed285833af7b40075437640fcf324dc6dadb65d37314f671b6fbf623"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.json",
            "sha256": "ea029d60d94590bc301fa29aea6f4856e23e2795df962a521dad8f0f4dafd218"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.xml",
            "sha256": "d5c76648db8769da62a309e3170a21c9c0cdfddea873dfcee52f0cff97243c14"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.png",
            "sha256": "d58a299fc18e1a26e5464fd8cd57b50c84acd1901be9618293bdd61ed9a1e108"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.json",
            "sha256": "89de5657f040e88962f8a3d87e2a8bd9618a4766fae165bc65e7201b40042f6e"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.xml",
            "sha256": "fd358182097b6aa3cebbbee5ac5aaecbbd771752712113d0147d4e64e6ef391c"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.png",
            "sha256": "3d57dcbfb46f4a10dd2b84692b91f8e862342c0bf920092c654ebd1dc548c43d"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.json",
            "sha256": "f684ebd86371c20e9789d73dae38b52017f36913074862c1c28f342195720911"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.xml",
            "sha256": "0678c919be69b0adb4c4891986e13478038fad28ecb804812b37d4624fa02d83"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.png",
            "sha256": "bfa5c88b02b9043924b240af8a23fdba48cb7dfcb44f9eadb37c0d67ff05f529"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.json",
            "sha256": "0e295ee89808fcf2440d4482e42dc0b130b87505f55c746362e83f335f458082"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.xml",
            "sha256": "ef9bfc9e47ad40a2cbdd719578366242222c5d43e1dcade3063621857aeb3d8b"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.png",
            "sha256": "d85230a64bc361a4b837c70303d3a5a2963142216f4a7aaf894957c72c332be4"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.json",
            "sha256": "fe55394f29ff0219714247fe527811f8afbf470f3d0d708dafed1c4e79bd15e8"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.xml",
            "sha256": "09ea509ca451b0b252b4d04b5717f44f529413e29a367669171d12af1d8b4137"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-dusk-533.xml",
            "sha256": "0678c919be69b0adb4c4891986e13478038fad28ecb804812b37d4624fa02d83"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-night-533.xml",
            "sha256": "09ea509ca451b0b252b4d04b5717f44f529413e29a367669171d12af1d8b4137"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default-toggle.xml",
            "sha256": "fd358182097b6aa3cebbbee5ac5aaecbbd771752712113d0147d4e64e6ef391c"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alt-return.xml",
            "sha256": "0678c919be69b0adb4c4891986e13478038fad28ecb804812b37d4624fa02d83"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/living-urban-park-533.xml",
            "sha256": "47517dd80084d8dd95bad2b3544c9c951a7ed7375c11cc129d23d9109f4513a4"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.png",
            "sha256": "9a70481829a14d8cf5f32adf0419160fb76b5337f0821f498bd62e23dafb2b03"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.json",
            "sha256": "907105e2417a086ca70f6e1a813eab02065a0f2264003e427f207bae21d1ee56"
          },
          {
            "path": ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.xml",
            "sha256": "0678c919be69b0adb4c4891986e13478038fad28ecb804812b37d4624fa02d83"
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
    "summary": "OX-SKY.2 completed: one DEBUG-only alternate sky pair is rendered in Park SKY_UNDERLAY with unchanged selected-time and non-sky owners. Installed recorded forecast instants within 15 minutes of the OX-SKY.1 references were used for matched profile pairs, with reverse scrub, profile toggle, and world switch-return evidence. Owner approved Gate 2 behavior and UI documentation; Gate 3 publication remains pending.",
    "verification": [
      "python scripts/dev.py run --serial 8AKY0M32X — PASS build, install, and launch; repeated after control placement adjustment — PASS.",
      "python scripts/dev.py screenshot --serial 8AKY0M32X — PASS for six matched final profile captures; matching selection/profile XML and metadata are retained.",
      "Timeline selection, default/alternate toggle, alternate-active reverse scrub, Park → Living Urban Park → Park return — PASS; UI XML records selected instants and profile labels.",
      "magick compare -metric MAE — PASS; full-frame pair values 0.016781 daylight, 0.00588252 dusk, 0.0203142 night.",
      "git diff --check — PASS for source changes; automated tests NOT RUN (not authorized).",
      "Gate 2 package and capture limitations are recorded in .codex/test-artifacts/235-ox-sky2-sky-composition/README.md; no exact-instant or semantic-mode UI-tree claim."
    ],
    "evidence_directory": ".codex/test-artifacts/235-ox-sky2-sky-composition/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "235-ox-sky2-sky-composition",
  "slice_ids": [
    "OX-SKY.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/235-ox-sky2-sky-composition/README.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.dot",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.svg",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-alternate.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alternate.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-alternate.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-dusk-533.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-night-533.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default-toggle.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-alt-return.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/living-urban-park-533.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.png",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.json",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.xml"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner selected OX-SKY.2 for Gate 1 planning on 2026-12-24. This selection does not approve the plan or authorize implementation.",
    "OX-SKY.1 and OX-LUN.10 are recorded DONE; both dependencies are satisfied.",
    "Owner selected the existing Park SKY_UNDERLAY as the visible alternate-palette consumer and a debug-only profile control on the production catalog Park route. Alternate sky values must be separate from the accepted receiver-grade and ambient-light inputs. The revised plan still requires Gate 1 approval before implementation.",
    "Owner approved one fixed debug-only alternate SelectedTimeSkyPalette: skyTint 0x663D638E and horizonTint 0x66C28368. These values are a proof fixture, not production theme art; the three installed states must check visibility and legibility.",
    "Automated tests are not proposed. Any build, installed capture, or interaction command requires explicit Gate 1 authorization.",
    "Owner approved the final OX-SKY.2 plan on 2026-12-24 and clarified that selected recorded forecast instants within 15 minutes of the named references are acceptable when matched pairs preserve the intended selected-time mode.",
    "Owner clarified that reachable recorded instants within 15 minutes of the OX-SKY.1 references are acceptable when each default/alternate pair uses the same selected instant and intended semantic mode."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Confirmed predecessor outcomes, recent commit and board evidence, and the source path through CatalogTimeLabScreen to CatalogUrbanParkScene.",
    "Revised bounded Gate 1 scope, exclusions, acceptance criteria, evidence targets, and proposed verification for the owner-selected sky-underlay/debug-control direction.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-SKY.2 after Gate 1.",
    "Implemented the DEBUG-only Park alternate sky palette underlay and preserved selected-time, weather, receiver, ambient, celestial, haze, cloud, and text ownership.",
    "Installed matched states within the owner-approved 15-minute timing window; profile pairs, reverse scrub, toggle, and world return evidence saved under .codex/test-artifacts/235-ox-sky2-sky-composition/.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved the behavior and UI artwork documentation package on 2026-12-24; artifact hashes are recorded in the plan manifest.",
    "Closed slice OX-SKY.2 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/history/plans/234-ox-sky1-sky-palette.md",
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
    ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
    ".codex/test-artifacts/233-ox-atm7-production-integration/behavior-board.md",
    ".codex/test-artifacts/232-ox-atm6-fog-haze-visibility/behavior-board.md",
    ".codex/history/232-ox-atm6-fog-haze-visibility.md",
    ".codex/history/215-oxlun9-moon-contrast-night-sky.md",
    ".codex/history/223-oxls7-production-lighting-integration.md",
    ".codex/test-artifacts/234-ox-sky1-sky-palette/README.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/README.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-dusk-533.xml",
    ".codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.xml",
    ".codex/history/235-ox-sky2-sky-composition.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/235-ox-sky2-sky-composition.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Intended outcome

Demonstrate a visible alternate-palette handoff in Park's existing `SKY_UNDERLAY` pass. The accepted selected-time frame supplies default sky values and remains the sole six-mode authority and unchanged input to plane grades, cloud tint, and `EnvironmentalLightingState.ambientIntensity`; only the debug control supplies the separate alternate sky pair. Preserve celestial, cloud, OX-ATM.6 haze, and OX-LS owners and ordering. The default profile must retain the corrected OX-SKY.1 Park appearance. Record finite PACK.1 authoring candidates without adding a public schema or mandatory capability.

## Scope

- Add a debug-only default/alternate profile control to the existing `CatalogTimeLabScreen.kt` Park route, guarded by `BuildConfig.DEBUG`. The alternate fixture is exactly `SelectedTimeSkyPalette(skyTint = 0x663D638E, horizonTint = 0x66C28368)`; both values are packed ARGB and are proof values only. The control changes neither selected instant nor location, catalog, weather, world selection, solar/lunar inputs, or six-mode projection. It must identify the active profile in installed evidence and must not persist or activate a pack.
- Pass the selected alternate `SelectedTimeSkyPalette` as an optional Park-only sky appearance argument from `CatalogTimeLabScreen.kt` to `CatalogUrbanParkScene` in `AtmosphericScene.kt`. Draw it inside the existing `SKY_UNDERLAY` pass after the weather/local-clock sky base, under the existing celestial, cloud, haze, and text owners; retain rain/storm treatment order. Apply it only when the existing selected-time frame and weather-sky decision are available. A null/default argument executes the pre-change path and preserves its pixels. Leave the accepted covered `BACKGROUND` draw in its established order unless a demonstrated defect requires a separately reviewed change.
- Keep alternate sky values out of `FirstCityComposition.selectedTimeLighting`, `SelectedTimeLightingFrame` compatibility accessors, `urbanParkPlaneGrade`, cloud tint, and `EnvironmentalLightingState.ambientIntensity`. These continue to receive the accepted projected values. Record exact input/output mapping and prove that alternate switching does not change receiver or ambient inputs.
- Use recorded forecast instants reachable by the existing browser/timeline within 15 minutes of the OX-SKY.1 Killen, AL, Dec. 15, 2026 daylight (11:58:19 CST), dusk/blue hour (17:38:09 CST), and night (22:44:19 CST) references. Each default/alternate pair uses the same selected recorded instant; keep the selected-time semantic mode aligned with the reference. Preserve selection XML and weather facts for each pair. Capture a fresh default from the final candidate for each pair; use OX-SKY.1 final captures as the historical default reference. Record the approved ARGB pair and active profile identity with each capture; do not infer state from screenshot metadata alone.
- Check stale state by selecting the named dusk and night instants in forward and then reverse order while the alternate profile is active, switching alternate to default and back at the dusk instant, and switching Park to Living Urban Park and back while alternate remains selected. On return to Park, the sky must show the alternate again; after switching to default, it must match its prior default state. Record the instant and active profile at each step. Use the existing world control; do not create a new world or profile picker outside debug.
- Document actual back-to-front order and unchanged owners using the OX-SKY.1 behavior/UI boards, the OX-ATM.7 production board, the OX-ATM.6 haze board, OX-LUN.10, and OX-LS.7. The OX-ATM.6 band remains between `SKY_UNDERLAY` and celestial/cloud passes and must not become a second sky wash. Required location, date, mural, and forecast text remain readable.
- Keep fixes limited to defects shown by this proof. Record `SelectedTimeSkyPalette.skyTint` and `horizonTint` as the current finite packed-ARGB appearance fields for later PACK.1 consideration, with app-owned defaults and compatibility behavior. Do not describe the debug control as external authoring or activation.

## Exclusions and invariants

- No solar or lunar position/classification changes, selected-time authority changes, weather/provider changes, forecast or timeline changes, new celestial artwork, sky-scattering simulation, star catalog redesign, optical-depth inference, aurora/storm artwork, palette editor, or production theme art.
- No external pack schema, pack activation/compatibility change, new mandatory capability, or migration of another world. Existing non-Park routes remain unchanged.
- No renderer rewrite, second sky renderer, second haze/attenuation pass, broad refactor, benchmark, or automated test suite without separate owner authorization. The authorized sky-underlay change uses the existing pass and only the debug alternate path; no production profile picker is added.
- Keep existing cloud geometry/occlusion and Park top-40% cloud restriction; preserve Moon/Sun/star ownership, OX-LUN.10 local night fill and OX-LS plane lighting. Preserve missing-input fallbacks and readable weather/location/date text.

## Acceptance criteria

1. The debug-only control supplies the approved fixed `SelectedTimeSkyPalette(0x663D638E, 0x66C28368)` through `CatalogTimeLabScreen.kt` to the Park `SKY_UNDERLAY` consumer. Each default/alternate pair uses the identical selected recorded instant and input facts; its recorded instant is within 15 minutes of the OX-SKY.1 reference and retains the intended selected-time mode. The default/null path closely matches the accepted OX-SKY.1 output within the comparison method's documented capture noise and recorded timing offset.
2. Fresh installed daylight, dusk/blue hour, and night default/alternate pairs show visible sky variation in the existing Park underlay. Source and installed evidence show that receiver-grade and ambient inputs retain the accepted projected values; celestial visibility and positions, cloud order, OX-ATM.6 haze depth, and required text remain accepted. A source diff confirms no second sky renderer or duplicated haze pass.
3. Forward and reverse selection between the exact dusk and night instants, alternate-to-default-to-alternate switching at dusk, and Park-to-Living Urban Park-to-Park return demonstrate no stale palette state. If the existing world control cannot support the sequence, stop for owner scope disposition before claiming this criterion.
4. Missing solar/time or weather-sky inputs preserve their current fallback behavior; source review is sufficient unless the implementation changes those paths.
5. Source and evidence record the exact finite palette fields that are candidates for PACK.1, with app-owned defaults and no external schema change.
6. Final Gate 2 documentation records actual behavior, exact evidence, and limits. Publication and completion remain subject to later owner gates.

## Verification proposed for Gate 1 authorization

- `python scripts/dev.py run --serial 8AKY0M32X` to build, install, and launch the final debug candidate.
- Use the existing hourly forecast browser/timeline to select recorded instants within 15 minutes of the three OX-SKY.1 references above. Capture fresh default and alternate Park screenshots at those selected instants using `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path> --state <recorded instant, profile, source facts> --metadata <path>`. Save matching UI hierarchy/selection evidence and fixture-profile identity; the screenshot tool's `--state` text alone does not verify the selected state. Keep each pair on the same recorded instant and selected-time semantic mode. Compare fresh default captures with OX-SKY.1 corrected captures, then compare each fresh default/alternate pair using the same device and scene facts.
- Observe dusk-to-night-to-dusk selection, alternate-to-default-to-alternate switching at dusk, and Park-to-Living Urban Park-to-Park return while alternate is active. Record exact selected instants, active profile, world, and observed sky after each step; do not treat a missing switch path as a pass.
- Source review of the optional parameter path, unchanged grade/ambient inputs, back-to-front pass order, missing-input fallback, non-Park route boundary, and the two finite profile fields. `git diff --check`.
- No automated tests are proposed. No command above has been run for this Gate 1 preparation; the owner must explicitly authorize any verification during Gate 1 approval.

## Evidence targets

`.codex/test-artifacts/235-ox-sky2-sky-composition/README.md`, fresh installed matched captures with selection/profile metadata, default-versus-OX-SKY.1 and default-versus-alternate comparisons, reverse scrub and switch/return observations, and source-linked input/owner, pass-order, fallback, and finite-field tables. Gate 2 behavior and UI boards are `.codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md` and `ui-artwork-board.md`; boards are not Gate 1 inputs. Archive the plan and actual closeout in `.codex/history/` after later gates.

## Risks and unresolved decisions

- The owner-approved debug seam is proposed in the existing catalog Park route, but its control and optional renderer parameter do not exist yet. If implementing that path requires a production behavior change, public profile API, or altered receiver/ambient input, return to Gate 1 for scope reconciliation.
- The OX-SKY.1 board proves that the `BACKGROUND` palette draw is covered. The new alternate overlay must occur only in the authorized `SKY_UNDERLAY` path; any default-path pixel change is a defect against this plan. Compare fresh defaults with the accepted OX-SKY.1 installed evidence before attributing differences to the alternate profile.
- The approved debug pair must be visibly distinct yet retain required celestial/cloud/text legibility at the selected states. If it makes that proof infeasible, return for owner scope disposition before changing the pair; do not move celestial or haze passes to force a screenshot.
- Existing approved boards support unchanged ownership and fallback, not alternate-profile integration. New installed evidence is required for the handoff and stale-state claims. The OX-ATM.6 board's SIMULATED DEBUG haze pair is a depth/authorization reference, not a claim that haze was reverified in all three new states.

## Context and stage record

Owner approved the bounded plan and authorized its verification on 2026-12-24. Owner clarified that forecast instants within 15 minutes of the OX-SKY.1 references are acceptable when a matched pair uses the same recorded instant and the intended selected-time mode. The debug ARGB pair remains `0x663D638E` / `0x66C28368`. Implementation is complete; Gate 2 documentation was approved on 2026-12-24. The workspace also contained owner-prepared OX-SKY.1 closeout changes; those changes are preserved for the Gate 3 candidate review.
