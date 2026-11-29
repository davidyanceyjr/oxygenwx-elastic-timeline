# Cycle plan — 183-ox114-urban-park-three-plane-artwork

State: CLOSED
Plan maturity: FINAL
Cycle ID: `183-ox114-urban-park-three-plane-artwork`
Roadmap items: OX-114
Objective: Replace Urban Park's three scene planes with supplied alpha artwork and verify overlay registration

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "183-ox114-urban-park-three-plane-artwork",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-114",
      "depends_on": [
        "OX-99",
        "OX-110",
        "OX-111E",
        "OX-112"
      ],
      "status": "DONE",
      "exit": "The three supplied alpha PNGs are installed under the existing Urban Park drawable names and render Background → Middleground → Foreground with the established shared viewport transform. Installed Sun-visible and supported Moon-visible states show retained transparency and intended plane alignment/crop. The selected location remains registered to the Middleground tower; the selected-time weather reader remains registered to the Foreground wall and updates during a focused selected-time interaction. The supplied foreground banner remains visible above the cloud layers; the legacy Background redraw does not cover it with unrelated pixels. Existing weather, celestial, precipitation, forecast, and timeline behavior remains intact. Any location/mural registration correction or banner-redraw adjustment is limited to evidence-backed compatibility with the new art.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.dot",
              "sha256": "17ce7256767b66dcbc7b87bae5a8dfd93a297385e628c89eb26dbf29984eee4c"
            },
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.svg",
              "sha256": "c9634733dcb76874276dba192172f04b21a65c29ec3274188ded9b426b561078"
            },
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.png",
              "sha256": "7a9b1b814883ff0519e39ca08759dbb9d571c70efa5a6a4e44133aca85683624"
            },
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.md",
              "sha256": "021189b87a2d3bbac0d66e5d2813980e3ca4afd4ec6f85214e5b397cdb81604e"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.svg",
              "sha256": "81172aee14f0b8933759c42d14d9061bd80846ddf8c4383d09b5bd02a569c5db"
            },
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.png",
              "sha256": "530bcb9e9db09b7f417df6535095ae1e7f742b763e517bf793b6f4dafac6238a"
            },
            {
              "path": ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.md",
              "sha256": "22ecd1cba68828c0b1911d72eb70c6b400540e81876b00986bde4840650a5885"
            }
          ]
        }
      },
      "outcome": "Installed the three supplied alpha PNGs byte-for-byte under the existing Urban Park resource names. Device evidence confirms the shared plane registration and crop in Sun-visible and supported Moon-visible states; the Chicago inscription and selected-time wall reader remain registered; the wall reader updates during the SIMULATED scrub; precipitation and cloudy banner-overlap states render as intended. No overlay geometry or banner redraw change was required.",
      "evidence": [
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/README.md",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/09-urban-park-current.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/10-tuesday-07am.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/11-tuesday-hourly-scrub.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/12-daily-after-scrub.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/13-partly-cloudy-sun-candidate.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/14-live-cloudy-banner-overlap.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/16-live-clear-moon-cue.png",
        ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/18-live-sunny-midday.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-29",
    "summary": "Completed OX-114 by installing the three supplied Urban Park alpha planes byte-for-byte. Installed review confirmed the shared crop and registration in clear Sun and supported Moon states, the tower inscription and wall reader, updated reader values during the selected-time scrub, active precipitation, and the Foreground banner above active clouds. No geometry or banner redraw changes were needed. The owner-approved verification-only route used LIVE provider events for celestial evidence and retained SIMULATED for precipitation and scrub evidence. Cycle 183 is closed.",
    "verification": [
      "python scripts/dev.py workflow — passed before activation, after activation, after the owner-approved route update and resume, after OX-114 completion, and at CLOSEOUT.",
      "python3 scripts/dev.py run --serial 8AKY0M32X — debug build succeeded; 57 Gradle tasks, 8 executed and 49 up-to-date; app installed and launched.",
      "cmp design_draft/Background-Layer-Alpha.png app/src/main/res/drawable-nodpi/urban_park_background.png — passed; SHA-256 9492b7f8f5f21faa74af07604c7a91edcfd6b651e90eea7bcf8891e26f64e2dd.",
      "cmp design_draft/Middle-Ground-Layer-Alpha.png app/src/main/res/drawable-nodpi/urban_park_middleground.png — passed; SHA-256 e5a7ac3ba0d12cc01f38c1b830ea6f9a592b609a22053e9c8bf449a170652d95.",
      "cmp design_draft/Foreground-Layer-Alpha.png app/src/main/res/drawable-nodpi/urban_park_foreground.png — passed; SHA-256 57454af740762abd9a13b42bb5828a15df4c1c037d8cfbe909500a2dd94a7372.",
      "Read-only inspection of the active Chicago LIVE forecast-44d catalog — SQLite quick_check passed; 44/44 daily summaries supplied sunrise/sunset pairs and 41/44 supplied moonrise/moonset pairs. Selected Moon and Sun times fall within the stored provider events; details are in the evidence README.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/09-urban-park-current.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/10-tuesday-07am.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/11-tuesday-hourly-scrub.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/12-daily-after-scrub.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/13-partly-cloudy-sun-candidate.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/14-live-sun-visible.png — captured and then renamed to 14-live-cloudy-banner-overlap.png after review showed it was the cloudy banner-overlap state.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/16-live-clear-moon-cue.png — captured and visually reviewed.",
      "python3 scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/18-live-sunny-midday.png — captured and visually reviewed.",
      "git diff --check — passed with no output.",
      "No automated tests were added or run. RTL, TalkBack, font-scale, reduced-motion, and broader device/system checks were not run; these are outside OX-114."
    ],
    "evidence_directory": ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "183-ox114-urban-park-three-plane-artwork",
  "slice_ids": [
    "OX-114"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.dot",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.svg",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.png",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.md",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.svg",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.png",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.md"
  ],
  "completed_gates": [
    "OX-114 is the sole eligible NEXT slice; OX-99, OX-110, OX-111E, and OX-112 dependencies are DONE; no unrelated outcome is grouped.",
    "OX-114_behavior_board_approved",
    "OX-114_ui_artwork_board_approved",
    "OX-114_plan_complete_for_review",
    "OX-114_full_plan_review_passed",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-114_installed_acceptance_exit_met"
  ],
  "decisions": [
    "Scope is Urban Park only: replace its three plane resources, preserve existing weather, celestial, location, mural, order, and shared-transform behavior, and change overlay geometry only if installed evidence shows misregistration.",
    "Preserve the supplied Foreground banner above the cloud layers; adapt or bypass only the legacy Background sample if installed review shows visible interference, while keeping the broader layer and cloud order.",
    "OX-114 behavior board approval refreshed on 2026-11-29.",
    "OX-114 ui_artwork board approval refreshed on 2026-11-29.",
    "Product owner approved both updated OX-114 board packages on 2026-11-29 after workflow-state wording was removed; approved board contents are otherwise unchanged.",
    "Use the catalog-backed debug app and choose Urban Park through Settings. Use LIVE catalog data only for celestial captures when returned daily summaries contain the required solar and lunar events; keep the deterministic SIMULATED catalog for precipitation and focused selected-time scrub evidence. Do not invent or infer missing provider events.",
    "Full plan review passed; keep the cycle PLANNED at REVIEW, with no activation or implementation.",
    "Owner instructed: do not guess at material gaps; stop and explain with three resolution options, recommend one, and if no answer arrives in 60 seconds continue with the recommendation.",
    "Owner selected option 1: adjust only the verification route, using LIVE only for provider-returned celestial events and retaining SIMULATED for precipitation and selected-time scrub evidence; do not fabricate missing events."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Added OX-114 and started cycle 183 with the single-slice roadmap scope.",
    "Created and rendered the complete behavior and UI artwork board packages from the supplied planes.",
    "Removed workflow-state wording from both board contents and regenerated the rendered boards.",
    "Inspected the legacy banner redraw mask against the supplied Background alpha and recorded the bounded compatibility rule.",
    "Recorded owner approval and complete per-file fingerprints for both board packages.",
    "Completed and checked the bounded OX-114 plan with exact scope, dependencies, exit, implementation boundary, risks, verification authorization, and evidence path.",
    "Verified every approved board-package SHA-256 fingerprint against its file.",
    "Confirmed the Urban Park resource loader, shared plane transform, overlay interfaces, source/runtime image dimensions, and catalog-backed debug state path.",
    "Completed the full OX-114 plan review and recorded a repeatable installed-state route and evidence path.",
    "Activated OX-114 for execution.",
    "Installed the three supplied alpha PNGs byte-for-byte under their existing drawable names; cmp and SHA-256 checks passed.",
    "Captured installed SIMULATED Urban Park, rain, hourly scrub, and partly-cloudy dry candidate states; actual screenshots and partial observations are in the cycle evidence directory.",
    "Recorded the owner-approved verification-only route adjustment without changing implementation scope or board acceptance.",
    "Captured and inspected LIVE Chicago Sun-visible and supported Moon-visible states; the stored catalog has 44/44 solar event pairs and 41/44 lunar event pairs.",
    "Captured a LIVE cloudy state with active cloud layers and confirmed the supplied Foreground banner remains visible above them; no banner redraw change was needed.",
    "Reinspected SIMULATED rain and focused selected-time scrub captures; rain is visible and the wall reader follows the selected instant.",
    "Updated the cycle evidence README with the owner-approved route, event-support details, installed observations, and verification limits.",
    "Closed slice OX-114 as DONE.",
    "OX-114 met its slice exit and was recorded DONE with installed evidence and no geometry or banner changes.",
    "Reviewed the complete tracked change set and confirmed only the intended cycle pointer, roadmap entry, and three Urban Park drawable PNGs changed; all cycle plan/board/source assets were also reviewed.",
    "`git diff --check` passed at CLOSEOUT and `python scripts/dev.py workflow` passed with OX-114 DONE and cycle 183 at CLOSEOUT.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/README.md",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/09-urban-park-current.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/10-tuesday-07am.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/11-tuesday-hourly-scrub.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/12-daily-after-scrub.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/13-partly-cloudy-sun-candidate.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/14-live-cloudy-banner-overlap.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/16-live-clear-moon-cue.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/18-live-sunny-midday.png",
    ".codex/history/183-ox114-urban-park-three-plane-artwork.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".codex/README.md",
    ".agents/skills/oxygen-execute-plan/SKILL.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md",
    ".codex/plans/183-ox114-urban-park-three-plane-artwork.md",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.md",
    ".codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.md",
    "app/src/main/res/drawable-nodpi/urban_park_background.png",
    "app/src/main/res/drawable-nodpi/urban_park_middleground.png",
    "app/src/main/res/drawable-nodpi/urban_park_foreground.png",
    "app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt",
    "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/README.md",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/09-urban-park-current.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/10-tuesday-07am.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/11-tuesday-hourly-scrub.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/12-daily-after-scrub.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/13-partly-cloudy-sun-candidate.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/14-live-cloudy-banner-overlap.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/16-live-clear-moon-cue.png",
    ".codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/18-live-sunny-midday.png",
    "scripts/dev.py",
    "scripts/codex_cycle.py"
  ],
  "next_action": "Archive cycle 183 with the exact verification results and evidence limitations, then return the current pointer to IDLE."
}
```
<!-- cycle-checkpoint:end -->

## Objective

Replace only the Urban Park Background, Middleground, and Foreground runtime artwork with the three supplied alpha PNGs. Preserve the existing scene composition and its weather, celestial, location, mural, and timeline behavior while checking how the supplied art registers in the installed viewport.

## Approved board package

The product owner approved both complete packages on 2026-11-29 after the workflow-state wording was removed from the board contents. The behavior board defines the layer and overlay contract, including the conditional legacy banner redraw check. The UI artwork board shows the individual supplied planes and their illustrative composite with the existing overlay targets. The structured roster above records approval details and SHA-256 fingerprints for every package file.

- Behavior: [DOT source](../concepts/OX-114-urban-park-three-plane-artwork-behavior-board.dot), [SVG render](../concepts/OX-114-urban-park-three-plane-artwork-behavior-board.svg), [PNG render](../concepts/OX-114-urban-park-three-plane-artwork-behavior-board.png), [contract](../concepts/OX-114-urban-park-three-plane-artwork-behavior-board.md).
- UI artwork: [SVG source](../concepts/OX-114-urban-park-three-plane-artwork-ui-board.svg), [PNG review render](../concepts/OX-114-urban-park-three-plane-artwork-ui-board.png), [contract](../concepts/OX-114-urban-park-three-plane-artwork-ui-board.md).

The UI board’s “Chicago,” “64°,” rain marks, and outlined overlay geometry are illustrative samples of the current dynamic surfaces. They do not authorize new static labels, weather rules, or chrome.

## Scope and approach

- Replace the contents of `app/src/main/res/drawable-nodpi/urban_park_background.png`, `urban_park_middleground.png`, and `urban_park_foreground.png` with, respectively, `design_draft/Background-Layer-Alpha.png`, `design_draft/Middle-Ground-Layer-Alpha.png`, and `design_draft/Foreground-Layer-Alpha.png`. Keep the runtime resource names, supplied transparency, and artwork unchanged.
- Keep the established Background → Middleground → Foreground plane order and the shared viewport transform. The three supplied files are 1024×1535 RGBA; the current runtime files are 1024×1536. Because the shared destination is derived from Background and used by all planes, verify the installed crop and landmark registration instead of applying independent plane transforms.
- Preserve the existing Park weather-sky underlay; stars and selected-time Sun/Moon cues; weather and cloud passes; Middleground tower location inscription; supplied Foreground banner; Foreground wall reader; precipitation pass; and selected-time/timeline behavior.
- Change location or wall-reader geometry only if installed evidence shows misregistration with the supplied artwork. Any correction stays local to the affected Urban Park overlay.
- Preserve the supplied Foreground banner above clouds. The existing `drawUrbanParkBannerForeground()` helper redraws Background through a fixed mask after Foreground because the former banner was part of Background and had to sit above clouds. The supplied Foreground now carries the banner, while the new Background is mostly transparent in that mask with sparse opaque pixels near its lower edge. Inspect the installed overlap; adapt or bypass only that legacy redraw if those pixels visibly interfere. Keep the broader pass order and cloud behavior unchanged.

## Exclusions

Do not change other themes, weather or celestial interpretation, forecast data or semantics, location selection, timeline behavior, cloud or precipitation behavior, or unrelated scene code. Do not redraw or edit the supplied PNGs. Do not change overlay geometry or the banner pass without installed evidence tied to the new art. No specification changes are expected; retain the bounded roadmap entry and record actual implementation and acceptance evidence in the cycle plan and closeout history.

## Dependencies

OX-99 established the Park scene planes and shared transform; OX-110 established its cloud and banner composition; OX-111E established the tower location surface; OX-112 established the selected-time wall reader. All four dependencies are DONE. The slice remains Urban Park only and does not alter other themes.

## Implementation boundary and compatibility risks

`CatalogUrbanParkScene` in `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` loads and orders the three drawable resources. `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt` derives one center-crop destination from Background and draws each full plane into that destination with its alpha. `UrbanParkComposition.kt` declares the Park pass order; `UrbanParkLocationSurface.kt` and `UrbanParkWallReader.kt` own the tower and wall overlay geometry. These are the bounded interfaces for implementation review.

The one-pixel source-height difference from the current resources can change the installed center crop and therefore needs visual confirmation. Existing tower and wall geometry was authored against the current artwork and may need local correction only if the installed registration is visibly wrong. The banner helper redraws a fixed Background mask after Foreground; the supplied Background is mostly transparent in that region but has sparse opaque pixels near the bottom edge. Inspect that overlap before deciding whether the helper needs a bounded compatibility change.

## Functional and visual invariants

- The scene continues to use the common viewport transform and current back-to-front composition; transparent gaps in each supplied plane continue to reveal the intended lower passes.
- The selected timestamp remains authoritative. Zoom or rendering changes do not move forecast time, and the wall reader continues to reflect the selected instant during the focused interaction.
- Existing supported weather values and categories, celestial cues, clouds, precipitation, forecast meaning, location selection, mural values, and timeline behavior keep their existing owners and semantics. Artwork replacement does not add weather interpretation or reject supported inputs.
- The dynamic location remains on the Middleground tower; the dynamic weather icon, description, and current temperature remain on the Foreground wall; the supplied banner remains legible above the cloud layers.
- No unrelated theme, forecast behavior, or scene pass is changed.

## Exit and installed acceptance

Close OX-114 only when all of the following observable conditions are met:

1. The supplied images are installed under the existing three drawable names and render in Background → Middleground → Foreground order with the established shared viewport transform.
2. Installed Sun-visible and supported Moon-visible states retain transparency and show intended plane alignment and crop, with no unintended seams.
3. The location inscription remains registered to the Middleground tower, and the selected-time weather reader remains registered to the Foreground wall and updates during a focused selected-time scrub.
4. The supplied Foreground banner remains visible above the cloud layers, and the legacy Background redraw does not cover it with unrelated pixels.
5. Existing weather, celestial, precipitation, forecast, and timeline behavior remains intact. Any overlay geometry correction or banner redraw adjustment is supported by installed evidence and limited to compatibility with these new images.

Inspect the supplied alpha planes individually from their source files, then inspect the common-transform composite in the installed Urban Park scene. Use the catalog-backed debug app and choose Urban Park through Settings. For celestial captures, use LIVE data only when returned daily summaries contain the required sunrise/sunset or moonrise/moonset events; record the event support and do not invent or infer missing values. Use the deterministic SIMULATED catalog for active rain or snow precipitation and the focused selected-time interaction. Record crop, alpha, plane landmark, tower, wall-reader, banner, and precipitation observations with the actual screenshots.

## Verification authorization and boundaries

For execution, validate the active cycle with `python scripts/dev.py workflow`; when needed, use `python3 scripts/dev.py run --serial <device-serial>` to build, install, and launch the catalog-backed debug app on the review device. Open its debug catalog picker from the immersive timeline and select Urban Park through Settings. Use LIVE catalog data for Sun-visible and supported Moon-visible captures only when the required solar/lunar events are present in returned daily summaries. Use deterministic `SIMULATED` data for precipitation and the focused selected-time scrub. Do not invent or infer missing provider events; record any unavailable required state as an exit limitation. Inspect the supplied alpha planes individually from their source files and inspect shared crop, plane registration, overlays, and banner behavior in the installed scene. Capture actual device screenshots with `python3 scripts/dev.py screenshot --serial <device-serial> --output .codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/<name>.png`. Record exact commands and any environment limitation with the evidence. This plan does not authorize automated tests, RTL, TalkBack, or a broad device/system matrix. Planning and board approval do not activate the slice or authorize implementation; execution requires the owner’s review of this plan and subsequent activation.

## Execution sequence

1. After plan review and activation, validate the active cycle and confirm the existing runtime resource files and supplied inputs.
2. Replace the three PNG contents under their existing Urban Park drawable names without changing the supplied alpha artwork; preserve the established shared destination and plane order.
3. From the catalog-backed debug app, select Urban Park through Settings. Use LIVE data only for Sun-visible and supported Moon-visible captures when the required daily solar/lunar events are actually returned. Use deterministic SIMULATED data for active precipitation; inspect alpha, seams, crop, plane landmarks, tower inscription, wall reader, banner, and precipitation depth across the captures. Do not invent or infer provider events.
4. If installed evidence demonstrates misregistration, make only the corresponding local location or wall-reader geometry correction. If the banner overlap visibly interferes, adapt or bypass only the fixed Background redraw. Reinspect the affected installed state after any such change.
5. Use deterministic SIMULATED data for the focused selected-time scrub, confirm the wall reader updates while selected-time and timeline behavior remain intact, then save the required supported Sun, Moon, precipitation, and scrub captures with observations and event-support details in the cycle evidence directory.

## Evidence and closeout

Store actual screenshots and written observations under `.codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/`. On completion, record exact verification commands, installed captures, any evidence-backed geometry or banner adjustment, and material limitations in `.codex/history/183-ox114-urban-park-three-plane-artwork.md`. Do not mark OX-114 DONE unless its full exit is evidenced; otherwise record the exact incomplete outcome and evidence-backed blocker or limitation.
