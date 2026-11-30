# Cycle plan — 184-ox115-urban-park-artwork-refresh

State: CLOSED
Plan maturity: FINAL
Cycle ID: `184-ox115-urban-park-artwork-refresh`
Roadmap items: OX-115
Objective: Replace the Urban Park planes with the latest supplied artwork while preserving the established composition

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "184-ox115-urban-park-artwork-refresh",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-115",
      "depends_on": [
        "OX-114"
      ],
      "status": "DONE",
      "exit": "Each runtime Urban Park drawable is byte-identical to its corresponding supplied PNG. Installed Urban Park evidence shows the new planes in the established order and shared crop with transparency intact; supported Sun/Moon cues, weather/cloud/precipitation layers, the wall reader, and Foreground banner remain legible and registered. A focused selected-time scrub retains the current forecast and timeline behavior. The observed tower-label misregistration is recorded and accepted by the owner for separate label work; label alignment is excluded from OX-115 and is not changed.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.dot",
              "sha256": "108e840f560d893a47abf49f99707eafd8f79dd53a65a40c0049c3ce7bbf537e"
            },
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.svg",
              "sha256": "47cda002c40e475d0779bff67c6af037eb82d2a17e23eadb0b37ac05473abe6a"
            },
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.png",
              "sha256": "964f148ed7b31e5478dd598aa06aa404804e388c253b43cf1227fa0551bf0d03"
            },
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.md",
              "sha256": "fa9fc6a6f01b05902f4c55b35d867943a2079943dcd6e95039d7d116a18fbafa"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.svg",
              "sha256": "2e7e9f858a50fee7df5f033bc902d8a426bc94be075b563c77b1dbb370a1b075"
            },
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.png",
              "sha256": "fd7b59c1ffe87244886147564412530cc673d61ac3ba167e7a8af47af1fc8c51"
            },
            {
              "path": ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.md",
              "sha256": "47243770b791e3222c7a802b403759cc36651add034fcebe4182fcdd11efcaa9"
            },
            {
              "path": "design_draft/Background-Layer.png",
              "sha256": "1f7cee7d815cffe6cb16d1fae70f8b9c3d1278707231674c388e773750390bce"
            },
            {
              "path": "design_draft/MiddleGround-Layer.png",
              "sha256": "8dfd29334e3d399ff39c4f273e766ff4fff97baaabb3212ead42bc790f9d2d6e"
            },
            {
              "path": "design_draft/Foreground-Layer.png",
              "sha256": "6cf67f01981a1fb6d8e606d5095164f2eb97a756053e7100354b49736df62e19"
            }
          ]
        }
      },
      "outcome": "Installed the three supplied Urban Park planes byte-for-byte and passed the revised image-focused acceptance on device, including supported Sun/Moon cues, clouds behind the Foreground banner, live rain, and a selected-time scrub that updated the wall reader and timeline. The owner accepted the visible tower-label misregistration for separate label work; OX-115 did not change label geometry.",
      "evidence": [
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/04-chicago-urban-park.png",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/05-sun-scrub-start.png",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/06-sun-after-focused-scrub.png",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/07-cloud-banner-overlap.png",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/08-moon-visible.png",
        ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/09-rain-precipitation.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-29",
    "summary": "OX-115 installed the three supplied Urban Park scene planes byte-for-byte and passed the revised image-focused installed acceptance. The new crop, transparency, plane stack, supported Sun/Moon cues, cloud/banner depth, rain, wall reader, and selected-time timeline behavior were reviewed on device. As directed by the owner, the visible tower-label misregistration is accepted for separate label work and excluded from this slice; no renderer or label geometry changes were made.",
    "verification": [
      "python scripts/dev.py workflow — passed after board reapproval/resume, after slice completion, at CLOSEOUT, and after archive.",
      "python scripts/dev.py contract — passed; transport, isolation, and projection contract reported OK.",
      "python3 scripts/dev.py run --serial 8AKY0M32X — debug build/install succeeded (57 actionable Gradle tasks: 8 executed, 49 up-to-date).",
      "cmp for Background-Layer.png, MiddleGround-Layer.png, and Foreground-Layer.png against their runtime drawables — all passed; files are 887x1774 RGBA and destination SHA-256 values equal the supplied sources.",
      "Stored Chicago LIVE forecast-44d dataset quick_check — ok; confirmed provider-supplied sunrise/sunset and moonrise/moonset intervals, Sunny/Clear, CLOUDY_OVERCAST, and RAIN facts used by the captured states.",
      "Installed Pixel 3 XL captures were reviewed for the Sun/Moon states, cloud/banner overlap, live rain, and selected-time scrub with wall-reader update; evidence is under .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/.",
      "Revised behavior and UI artwork board packages were rendered, displayed with DISPLAY=:0 feh --auto-zoom, and reapproved by the product owner on 2026-11-29 with refreshed SHA-256 fingerprints.",
      "git diff --check — passed before archive; final post-archive diff check is recorded in the workspace verification."
    ],
    "evidence_directory": ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "184-ox115-urban-park-artwork-refresh",
  "slice_ids": [
    "OX-115"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.dot",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.svg",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.png",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.md",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.svg",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.png",
    ".codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.md",
    "design_draft/Background-Layer.png",
    "design_draft/MiddleGround-Layer.png",
    "design_draft/Foreground-Layer.png"
  ],
  "completed_gates": [
    "OX-114_dependency_DONE",
    "OX-115_behavior_board_approved_2026-11-29",
    "OX-115_ui_artwork_board_approved_2026-11-29",
    "OX-115_full_plan_review_passed_2026-11-29",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "all_three_source_runtime_cmp_passed",
    "debug_build_install_succeeded",
    "scoped_contract_passed",
    "owner_accepted_tower_label_alignment_as_separate_work_2026-11-29",
    "revised_behavior_and_ui_artwork_boards_reapproved_with_fingerprints_2026-11-29",
    "installed_live_sun_visible_and_focused_scrub_passed",
    "installed_provider_supported_moon_visible_passed",
    "installed_cloud_banner_overlap_passed",
    "installed_rain_precipitation_state_passed",
    "all_asset_pairs_cmp_and_hashes_passed",
    "final_workflow_contract_and_diff_checks_passed",
    "OX-115_revised_exit_met_2026-11-29",
    "OX-115_recorded_DONE",
    "pre-closeout_git_diff_check_passed"
  ],
  "decisions": [
    "Owner approved the initial complete behavior and UI artwork board packages on 2026-11-29; after the observed label mismatch, both revised packages were displayed, reviewed, and reapproved with fresh fingerprints.",
    "Implemented only the three byte-for-byte drawable replacements; no renderer, app source, or overlay geometry edits were made.",
    "Pixel 3 XL 8AKY0M32X is the installed-review device; viewport is 1440x2960.",
    "The first installed capture showed the fixed cursive location inscription above the new water-tower tank; the OX-114 reference showed the previous inscription on the tank.",
    "Owner decision on 2026-11-29: labels will be handled separately and OX-115 is a success with label alignment excluded. Continue image-focused acceptance without changing label geometry or artwork.",
    "Installed Sun, Moon, cloud/banner, rain, and scrub states used Chicago LIVE catalog data with provider-supplied solar/lunar events and stored hourly facts.",
    "Owner's label-separation decision was applied without changing the approved three-image implementation or label geometry."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Replaced the three Urban Park drawable PNGs byte-for-byte from the supplied sources.",
    "All three source/runtime cmp checks passed; destinations are 887x1774 RGBA with source-identical SHA-256 hashes.",
    "The scoped contract check passed; the debug build succeeded and installed on Pixel 3 XL 8AKY0M32X.",
    "Selected Urban Park and Chicago and captured the installed composition at 1440x2960.",
    "Recorded the visible tower-label misregistration and owner decision to handle labels separately; label alignment is excluded from OX-115.",
    "Revised and reapproved both board packages with refreshed artifact fingerprints.",
    "Captured and inspected provider-supported Sun and Moon states, overcast cloud/banner overlap, live rain precipitation, and a focused selected-time scrub with corresponding wall-reader updates.",
    "Final evidence README records the source dataset, stored provider event times, exact verification results, and acceptance limits.",
    "No automated tests were added or run.",
    "Closed slice OX-115 as DONE.",
    "OX-115 is DONE; image-focused installed acceptance and its owner-accepted label exclusion are recorded in cycle 184 evidence.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/01-settings.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/02-urban-park-selected.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/03-urban-park-main.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/04-chicago-urban-park.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/05-sun-scrub-start.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/06-sun-after-focused-scrub.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/07-cloud-banner-overlap.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/08-moon-visible.png",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/09-rain-precipitation.png",
    ".codex/history/184-ox115-urban-park-artwork-refresh.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".codex/README.md",
    ".agents/skills/oxygen-execute-plan/SKILL.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md",
    ".codex/plans/184-ox115-urban-park-artwork-refresh.md",
    ".codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md",
    "scripts/dev.py",
    "scripts/codex_cycle.py"
  ],
  "next_action": "Review the final diff, record exact closeout verification and limitations, then archive cycle 184 and its plan."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Approved board packages

The product owner approved both complete packages on 2026-11-29. The cycle manifest records approver, date, and SHA-256 fingerprints for every package file, including the three source PNGs.

- **Behavior:** `.codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.dot`, its SVG and PNG renders, and the Markdown contract. It governs the exact source-to-resource mapping, Background → Middleground → Foreground order, shared transform, preserved overlay/render passes, and unchanged selected-time path.
- **UI artwork:** `.codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.svg`, its PNG review render, and the Markdown contract. It shows the supplied planes and a representative composite; its crop preview is illustrative and does not satisfy installed acceptance.
- **Approval constraints:** Scope remains limited to the three asset contents. Existing drawable identities, renderer behavior, overlay geometry, weather/celestial semantics, and timeline behavior are unchanged. The boards define installed crop, transparency, plane registration, weather/celestial, wall-reader/banner, and scrub acceptance. The owner accepts the observed tower-label misregistration for separate label work; its correction and registration are excluded from OX-115.

### OX-115 plan

**Objective:** Replace the Urban Park scene's three runtime plane images with the latest supplied artwork while preserving its established composition.

**Scope and implementation:** Copy each supplied PNG byte-for-byte to its corresponding existing runtime drawable:

| Supplied source | Runtime drawable |
| --- | --- |
| `design_draft/Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` |
| `design_draft/MiddleGround-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` |
| `design_draft/Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground.png` |

No app source or renderer change is planned. Preserve all input bytes, alpha, existing resource names, and the shared Background-derived `ScenePlaneStack.centerCropTransform` used by all three planes.

**Dependency:** OX-114 is DONE and establishes these runtime resources, the common plane transform, and installed Urban Park behavior. OX-110, OX-111E, and OX-112 are already-completed composition constraints carried through OX-114; this cycle contains only OX-115.

**Exclusions:** Do not edit or redraw the supplied images; rename resources; adjust renderer, layer order, transforms, banner pass, or overlay geometry; alter another theme, location, weather/celestial interpretation, forecast facts, or timeline behavior; or expand the slice to correct an incompatibility. The owner accepts the observed tower-label misregistration for separate label work; record it and leave the label geometry unchanged in OX-115.

**Functional invariants:** Preserve the weather-sky underlay through transparent Background pixels; Background → celestial/cloud passes → Middleground → existing location-inscription pass → Foreground/banner → wall reader → precipitation depth; the same viewport transform for all image planes; supplied transparency; supported selected-time Sun/Moon cues and weather/cloud/precipitation behavior; wall-reader registration; selected-instant authority; and forecast/timeline meaning and gesture behavior. Tower-label registration is owner-deferred and excluded from this slice.

**Observed compatibility facts and risk:** All three supplied images are 887×1774 RGBA and have identical dimensions. The current runtime resources are 1024×1535 RGBA. Because the shared crop is derived from Background dimensions, the source aspect change may alter the crop of the entire composite and the apparent alignment of authored landmarks and overlays. The renderer also redraws Background through an existing source-space banner mask after Foreground; inspect that unchanged pass against the new Background pixels for visible interference. These are acceptance risks, not demonstrated defects; review them on an installed device without preemptive geometry changes.

**Installed acceptance states:** Show the actual installed Urban Park composition in a provider-supported Sun-visible state and Moon-visible state; a cloudy state where the banner overlaps cloud layers; a precipitation state; and a focused selected-time scrub with the wall reader and timeline reflecting the same selected instant. Inspect alpha/transparency, shared crop, plane registration, wall reader, banner, and forecast values. Capture the applicable initial and post-scrub states. Record the known tower-label misregistration separately as an accepted exclusion.

**Verification and authorization:** Run `python scripts/dev.py workflow`, `python scripts/dev.py contract`, and the scoped debug build/install entry point `python3 scripts/dev.py run --serial <connected-device>`. Run `cmp` for each source/runtime pair. Use `python3 scripts/dev.py screenshot --serial <connected-device> --output .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/<state>.png` for actual installed evidence and inspect those captures. Use source-supported LIVE daily events for celestial captures only after confirming the selected day's stored event pairs and timing; use deterministic SIMULATED input for precipitation and focused scrub when appropriate. Do not infer missing events or synthesize facts. Finish with `git diff --check` and review the complete diff. No automated tests are added or run; RTL, TalkBack, and broad system/environment checks are outside this slice.

**Device route:** The OX-114 review used Pixel 3 XL `8AKY0M32X` (1440×2960). It was not listed at plan drafting, then reconnected during execution and was used to install and capture the first Urban Park state. Recheck availability before any resumed installed review; if no authorized device is available, record that exact environment blocker and do not claim installed visual acceptance.

**Evidence target:** `.codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md`, containing exact source/runtime comparisons, build/install details, actual captures, device and viewport, selected-state/source details, and observations. Archive the cycle outcome at `.codex/history/184-ox115-urban-park-artwork-refresh.md` and this plan at `.codex/history/plans/184-ox115-urban-park-artwork-refresh.md`.

The full plan review passed on 2026-11-29. After execution exposed the tower-label misregistration, the owner directed that labels be handled separately and called OX-115 successful. The plan remains `FINAL`; its recorded acceptance excludes label alignment and retains the image-focused installed checks. The three PNG replacements are installed in the runtime resources.
