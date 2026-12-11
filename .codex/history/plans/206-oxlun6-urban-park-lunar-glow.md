# Cycle plan — 206-oxlun6-urban-park-lunar-glow

State: CLOSED
Plan maturity: FINAL
Cycle ID: `206-oxlun6-urban-park-lunar-glow`
Roadmap items: OX-LUN.6
Objective: Integrate a dimmable, cloud-occluded lunar glow and Sun-matched Moon size in Urban Park.

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "206-oxlun6-urban-park-lunar-glow",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LUN.6",
      "depends_on": [
        "OX-LUN.5",
        "OX-109",
        "OX-131"
      ],
      "status": "DONE",
      "exit": "Approved behavior and UI boards define Urban Park-only treatment: daytime Moon body remains visible at 35% opacity with no glow; outside daylight, glow follows lunar illumination and is absent at New Moon; existing clouds occlude body and glow; the rendered Moon body matches the unchanged Sun disk at a fixed 1:1 ratio. Installed Urban Park evidence demonstrates those states, a direct selected-time day/night and cloud scrub, readable forecast facts, and preserved lunar position and phase.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-11",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.dot",
              "sha256": "d05b6e39735b9f4c959519388e09658d1073338ffb4cb55fea38ea9737a9bdec"
            },
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.svg",
              "sha256": "24c655aae07b868f64b520744c1d53c0eed1a2e9c5e46c88ec65b489d17fcc84"
            },
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.png",
              "sha256": "46819ba0b93f4c8dbbd74ae6fe655a9de0a6be9f006742be9866615324971b19"
            },
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior-contract.md",
              "sha256": "53a244d96397f7ca408ffcb4430779aafda283189b30a7b1bd3df514bf94055f"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-11",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.svg",
              "sha256": "e182331ba607dd67e87ad9e2da69fbaf91681a8194eb09e2aaea3e9c41838a15"
            },
            {
              "path": ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.png",
              "sha256": "9a40338e19d2996841b219f693aae03de18f73e5b98ac7ceafc2cc7e045c1d05"
            }
          ]
        }
      },
      "outcome": "Implemented the Urban Park-only lunar glow and Sun-matched opaque Moon diameter. Installed Pixel 3 XL evidence covers daytime, illuminated full Moon at night, New Moon with no glow, cloudy Moon occlusion, and selected-time hourly scrubbing with readable forecast facts. The owner-approved 0.5% New Moon cutoff is recorded. Workflow and build passed; contract failed on the pre-existing debug manifest allowlist entry documented in evidence. Automated tests were not run per authorization. See .codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md.",
      "evidence": [
        ".codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-11",
    "summary": "Executed OX-LUN.6: integrated the existing illumination-scaled glow and Sun-matched Moon body in Urban Park, with the owner-approved 0.5% New Moon cutoff. Installed Pixel 3 XL evidence is indexed in .codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md. The pre-existing debug manifest contract assertion and OX-05 debug fixture serializer failure are documented; no unrelated harness changes were made. Existing owner changes, including OX-132, were preserved.",
    "verification": [
      "python scripts/dev.py workflow: passed. python scripts/dev.py contract: failed on pre-existing .data.debug.DebugLunarPhaseExperimentActivity manifest allowlist assertion in app/src/debug/AndroidManifest.xml. python scripts/dev.py build: passed (BUILD SUCCESSFUL). git diff --check: passed. No automated tests added or run per plan authorization. Installed evidence: Pixel 3 XL Android 12/API 31; see README for daylight, full Moon, New Moon, cloud occlusion, scrub captures and limits."
    ],
    "evidence_directory": ".codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "206-oxlun6-urban-park-lunar-glow",
  "slice_ids": [
    "OX-LUN.6"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.dot",
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.svg",
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.png",
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior-contract.md",
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.svg",
    ".codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.png"
  ],
  "completed_gates": [
    "OX-LUN.6 behavior and UI artwork board packages approved and fingerprinted on 2026-12-11.",
    "35% daytime opacity and no New Moon glow recorded from owner decisions.",
    "OX-LUN.6_full_plan_review_passed_and_plan_finalized",
    "all_required_board_packages_owner_approved_and_fingerprinted",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "Owner resolved New Moon boundary on 2026-12-11: suppress Urban Park glow at or below 0.5% calculated illumination; this gives a narrow cutoff that removes the New Moon glow while retaining visible thin crescents above the cutoff."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Canonical roadmap records OX-LUN.1–OX-LUN.5 as completed experimental outcomes and OX-LUN.6 as sole NEXT.",
    "Cycle 206 records the OX-LUN.6 Urban Park scope, dependencies, and board package.",
    "Behavior and UI artwork boards were rendered, displayed, approved by the product owner on 2026-12-11, and fingerprinted for OX-LUN.6.",
    "Drafted bounded implementation steps, acceptance states, scoped verification, evidence targets, and exclusions for OX-LUN.6.",
    ".codex/plans/206-oxlun6-urban-park-lunar-glow.md",
    "Activated OX-LUN.6 for execution.",
    "Closed slice OX-LUN.6 as DONE.",
    ".codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    "Approved board file fingerprints are recorded in the OX-LUN.6 roster entry in this plan.",
    "Upstream OX-LUN.5 installed phase evidence and limitations: .codex/test-artifacts/OX-LUN.5-phase-renderer/README.md.",
    ".codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md",
    ".codex/history/206-oxlun6-urban-park-lunar-glow.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md;.codex/plans/206-oxlun6-urban-park-lunar-glow.md;docs/ROADMAP.md;git diff --check;git diff -- app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt;.codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md"
  ],
  "next_action": "Complete closeout review: verify the final scoped implementation and evidence, record exact verification and limitations, then close Cycle 206."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Objective and approved board authority

Integrate the existing transparent lunar glow into the Urban Park Moon pass and match the Moon's rendered body diameter to the existing Sun disk. The approved behavior board and UI artwork board govern the result. The approved package sets daytime Moon body opacity to 35%, suppresses daytime glow, shows glow according to lunar illumination outside daylight with no glow at New Moon, preserves existing cloud occlusion, and fixes the rendered body-diameter ratio at 1:1. Board files and approval fingerprints are recorded in the OX-LUN.6 roster entry above.

### Dependencies and implementation boundary

External dependencies OX-LUN.5 (phase renderer), OX-109 (Urban Park cloud order), and OX-131 (selected-time solar position and daylight phases) are all DONE. This is a single-slice cycle with no in-cycle dependencies. No provider, catalog, persistence, or migration work is needed.

- Keep visual changes in the Urban Park branch of `AtmosphericScene.kt`. Reuse the existing typed `firstCity.weatherDecision.reading`, `lunarVisualState`, `moonCue`, and `cue` inputs; do not add provider or forecast fields or change shared First City composition semantics.
- Use the selected reading's `LightPhase` to apply 35% body opacity only for `DAY`. Dawn and dusk remain outside the approved daylight treatment. Keep the Moon visible whenever its existing lunar position is visible.
- Use the existing `app/src/main/res/drawable-nodpi/moon_glow.png` as the single separate transparent glow treatment, registered to the Moon body's center and rendered size behind the body. Replace the current unconditional procedural radial halo in the Urban Park path so it cannot create a second glow. Set glow strength from existing calculated lunar illumination outside daylight; draw no glow during `DAY` or at zero illumination/New Moon.
- Keep the Moon in the current Urban Park order: Background, selected-time Sun, Moon/glow, the three existing cloud layers, Middleground, then Foreground. The later cloud layers continue to occlude both lunar images without new cloud dimming, tint, or weather interpretation.
- Match the Moon's visible body radius to the existing Sun disk radius using the same selected-time cue scale (`.57` of the cue radius). Reuse `firstCity.cue.scale` as the reference and preserve the Sun formula, path, stage treatment, and draw call. Draw the Moon from that reference rather than changing the Sun or the shared `drawCityLunarCue` helper used by First City. Measure the Moon's opaque disc edge, not its transparent image bounds or the glow extent. Keep lunar position and phase inputs from OX-LUN.5 unchanged; do not add Earth-distance calculations.
- Preserve forecast values, timeline selection and gestures, readable forecast facts, all other themes, and the current OX-132 selected-time Sun-stage work in the shared worktree.

### Exclusions

No First City or other-theme changes; no changes to Sun artwork, disk formula, path, stage tint, or depth; no cloud tint/attenuation or horizon grading; no light or shadow layer; no lunar astronomy, provider, forecast, or timeline changes; no distance-dependent apparent-size calculation; no new artwork generation or replacement of the existing glow asset.

### Ordered execution and acceptance

1. In the Urban Park Moon branch only, use existing selected-time typed composition values for `LightPhase` and lunar illumination. Keep the shared First City Moon renderer and semantics unchanged.
2. Replace the Park path's unconditional procedural radial halo with the registered glow asset behind the phase-rendered body in the existing Moon pass. Apply body alpha 0.35 and omit all glow for `DAY`; outside `DAY`, apply illumination-linked glow and omit all glow at New Moon. Do not alter the cloud renderers or their opacity.
3. Calculate the Moon body destination bounds from the unchanged Sun `.57` disk-radius formula and selected-time cue scale; verify the painted lunar alpha bounds align to that diameter. Preserve the lunar position and phase-renderer output.
4. On the installed Pixel 3 XL, capture Urban Park states for a clear daylight Moon, clear illuminated non-daylight Moon, New Moon without glow, and a cloud overlap covering both body and glow. Include a selected-time scrub across day/non-daylight and cloud states; inspect the Moon/Sun body-diameter comparison and forecast/timeline readability.

**Exit:** All four installed states and the scoped scrub are recorded. Daylight retains a 35%-opacity Moon with no glow; non-daylight glow follows phase illumination and is absent at New Moon; existing clouds cover body and glow; the Moon body and unchanged Sun disk meet the 1:1 rendered-diameter target; lunar path/phase, forecast facts, timeline behavior, and readability remain intact.

### Verification and evidence

During authorized execution, run `python scripts/dev.py workflow`, `python scripts/dev.py contract`, and `python scripts/dev.py build`; record each exact result. Do not add or run automated tests unless separately authorized. Capture actual installed Pixel 3 XL screenshots and scoped interaction observations under `.codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/`, with a README indexing states, device, selected instants, size comparison method, scrub checks, and any limits. Finish with `git diff --check` and inspection of the final scoped diff. The schematic approved boards are design inputs, not installed acceptance evidence. Cycle 206 has made no app implementation changes and contains no installed acceptance captures; automated tests remain unauthorized unless separately requested.

### Risks and limitations

The Moon master contains transparent padding, so compare its opaque body bounds with the Sun disk rather than comparing bitmap width. The current worktree includes the owner's OX-132 Sun-stage changes; execution must preserve those changes and re-check the exact call sites before editing. No app-wide performance, accessibility, RTL, TalkBack, or broad environment acceptance is included in this slice.
