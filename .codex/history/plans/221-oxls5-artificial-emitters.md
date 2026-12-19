# Cycle plan — 221-oxls5-artificial-emitters

State: CLOSED
Plan maturity: FINAL
Cycle ID: `221-oxls5-artificial-emitters`
Roadmap items: OX-LS.5
Objective: Compose independently controlled artificial light emitters in Urban Park

## Cycle roster and approval records

This single-slice cycle uses the three-gate workflow. Gate 1 approves this plan; Gate 2 covers actual behavior and UI documentation; Gate 3 covers the exact publication candidate.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "221-oxls5-artificial-emitters",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.5",
      "depends_on": [
        "OX-LS.4"
      ],
      "status": "DONE",
      "exit": "Installed matching daytime, twilight and night Park captures demonstrate unlit fixtures in daylight and localized warm illumination when eligible; each emitter can be isolated without affecting the other emitter or natural/weather layers; pools remain within dedicated receiver masks; original fixtures and readable surfaces remain intact.",
      "outcome": "Implemented and verified the approved artificial-emitter scope. The installed non-debuggable release shows the registered fixtures with distinct warm bulbs, local glow, and masked walkway/wall pools in eligible twilight/night states; both emitters remain off in daylight, and debug isolation is per emitter. Behavior and UI evidence boards are owner-approved. Gate 3 publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
        ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.png",
        ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.png",
        ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.png",
        ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
        ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-18",
      "sha256": "2d15285a2f7751116eba1b2283c351a9a416161c90f8a27bb9cf703fd13e97e1",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.md",
        "approved": true,
        "approved_by": "owner",
        "approved_on": "2026-12-18",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.md",
            "sha256": "a9d7fed4d618ebaebf712eb29703ad2ec1ec80d0f5120707642f687b5eb1739d"
          },
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.svg",
            "sha256": "688326fe62c2782d6af7acb226e58786f402f36e1c0a4db940e614b6676f7229"
          },
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
            "sha256": "76705f0f888a867fb40d4a97c410fda7fa3caa39688349068caa7925d118c143"
          },
          {
            "path": ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
            "sha256": "d54d68caed951253bff2b0b799fd326fce4ec18ca7e0ea8719abeb576327fe94"
          }
        ],
        "rejections": [
          {
            "feedback": "Owner rejected Gate 2: bulb reads as an oversized glowing softball, and emitter anchors/layering do not match the fixture bulbs.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-18"
          },
          {
            "feedback": "Owner reported the OX-LS.5 technique failed and specified Friday Dec 18, 8:45 PM. The matching non-debuggable release capture confirmed that both fixtures lacked visible bulb, local-glow, and receiver-pool contributions.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-18"
          },
          {
            "feedback": "The submitted illumination does not resemble how incandescent light travels across surfaces; the owner requests photographic reference study and a materially revised surface-light model.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-18"
          }
        ],
        "status": "approved"
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.md",
        "approved": true,
        "approved_by": "owner",
        "approved_on": "2026-12-18",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.md",
            "sha256": "0ee20d4bf4ed694e6637d7c6aa9e8ba33160db6cf064626986c6e6d9af1ec6a1"
          },
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.svg",
            "sha256": "d2b26735e611f4260d7e36f5557e2097101e8a838387a75416b4f5d4493370b3"
          },
          {
            "path": ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png",
            "sha256": "a417d6df4c462c906bc056f45f88ff8704a6cce281ea3b421ad5a9a72107f978"
          },
          {
            "path": ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
            "sha256": "d54d68caed951253bff2b0b799fd326fce4ec18ca7e0ea8719abeb576327fe94"
          }
        ],
        "rejections": [],
        "status": "approved"
      }
    },
    "publication": {
      "status": "pending",
      "prepared_candidate": {
        "prepared_on": "2026-12-18",
        "base": "0a66262fb32bb16dbdee524459dab19136803d84",
        "remote": "origin",
        "remote_url": "https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git",
        "branch": "main",
        "message": "feat(scene): add artificial emitters to Urban Park\n\nGate3-Cycle: 221-oxls5-artificial-emitters\nGate3-Approved-By: owner\nGate3-Approved-On: 2026-12-18\nGate3-Remote: origin\nGate3-Branch: main",
        "paths": [
          ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.md",
          ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
          ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.svg",
          ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.md",
          ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png",
          ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.svg",
          ".codex/history/221-oxls5-artificial-emitters.md",
          ".codex/history/plans/221-oxls5-artificial-emitters.md",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/blue-hour.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/board-daylight.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/board-night-both-on.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/board-night-streetlamp-off.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/board-night-wall-sconce-off.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/daylight.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-both-on.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-both-on.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-streetlamp-off.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-streetlamp-off.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-wall-sconce-off.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/night-wall-sconce-off.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/owner-reference-twin-lamps.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1107-reordered.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1107-reordered.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-failure.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-failure.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-reordered.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-reordered.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-sconce-detail-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-streetlamp-detail-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-walkway-detail-v3.png",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/selected-time-scrub-end.json",
          ".codex/test-artifacts/221-oxls5-artificial-emitters/selected-time-scrub-end.png",
          ".gitignore",
          "app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugLunarProductionSceneActivity.kt",
          "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkArtificialEmitter.kt",
          "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt",
          "app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt",
          "app/src/main/res/drawable-nodpi/urban_park_streetlamp_glass_mask.png",
          "app/src/main/res/drawable-nodpi/urban_park_streetlamp_pool_mask.png",
          "app/src/main/res/drawable-nodpi/urban_park_wall_sconce_glass_mask.png",
          "app/src/main/res/drawable-nodpi/urban_park_wall_sconce_pool_mask.png",
          "docs/ROADMAP.md",
          "scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneDirectionalResponse.kt"
        ],
        "path_count": 50,
        "approval_status": "awaiting_owner_approval"
      }
    }
  },
  "closeout": {
    "closed_on": "2026-12-18",
    "summary": "Implemented and verified OX-LS.5 artificial emitters on the installed non-debuggable Pixel 3 XL release. The current release evidence covers Friday Dec 18 at 8:45 PM, selected dusk, and daylight; both Gate 2 boards are owner-approved. This archive is a prepared closeout only. Gate 3 publication approval and publication remain pending.",
    "verification": [
      "PASS — ./gradlew :app:assembleRelease (85 tasks; 17 executed).",
      "PASS — apksigner verification, non-debuggable release package flags, sideload installation, and release MainActivity launch on Pixel 3 XL.",
      "CAPTURED — matching release evidence for daylight, Friday Dec 18 selected dusk, and Friday Dec 18 at 8:45 PM; originals and metadata are preserved under .codex/test-artifacts/221-oxls5-artificial-emitters/.",
      "PASS — behavior and UI artwork boards rendered; both were shown with feh on DISPLAY=:0 and approved by the owner.",
      "PASS — python scripts/dev.py workflow after recording the Gate 2 board fingerprints.",
      "NOT RUN — automated tests were not authorized.",
      "NOT RUN — commit and push remain blocked pending Gate 3 owner approval."
    ],
    "evidence_directory": ".codex/test-artifacts/221-oxls5-artificial-emitters/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at each stage boundary.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "221-oxls5-artificial-emitters",
  "slice_ids": [
    "OX-LS.5"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.svg",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_review_pending",
    "gate1_plan_ready",
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_package_approved"
  ],
  "decisions": [
    "Gate 2 behavior rejected by owner on 2026-12-18: Owner rejected Gate 2: bulb reads as an oversized glowing softball, and emitter anchors/layering do not match the fixture bulbs.",
    "Reopened implementation: Owner rejected Gate 2: bulb reads as an oversized glowing softball, and emitter anchors/layering do not match the fixture bulbs.",
    "Owner rejected the prior Gate 2 package for oversized bulb appearance and incorrect bulb coordinates/layering; corrected emitter anchors and split glow, bulb, and pool depth passes.",
    "Owner specified the production verification selection Friday Dec 18, 8:45 PM and said the OX-LS.5 technique failed; the installed non-debug release screenshot recorded the missing output from both emitters.",
    "Release review found night falloff was drawn after the entire scene and erased emitter output; corrected the approved composition order and returned to documentation after release verification.",
    "Gate 2 behavior rejected by owner on 2026-12-18: The submitted illumination does not resemble how incandescent light travels across surfaces; the owner requests photographic reference study and a materially revised surface-light model.",
    "Gate 2 review identified an implementation defect; return to implementation and verification.",
    "Reopened implementation: The submitted illumination does not resemble how incandescent light travels across surfaces; the owner requests photographic reference study and a materially revised surface-light model.",
    "Used the owner-provided Twin Lamps in a Quiet Brick Alley image as the primary visual guide and reviewed two night photographs of lamps on brick for source placement and surface falloff cues.",
    "Refined the sconce receiver area and wall-pool placement/falloff to follow the exposed brick; preserved the foreground matte and retained local masked walkway illumination.",
    "Built and installed the v3 release. Android package flags omit DEBUGGABLE. Captured selected daylight, evening, and Friday Dec 18, 8:45 PM states from release MainActivity; refreshed the full-screen night capture at 18:41:55 local and left the device at selected 8:45:00 PM MST.",
    "Prepared revised behavior/UI artwork boards and cycle evidence documentation.",
    "Owner approved both Gate 2 boards and the documentation package on 2026-12-18.",
    "Prepared Gate 3 candidate with the exact staged file list, commit message, origin URL, main branch, and base recorded; no commit or push has occurred."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed approved OX-LS.5 plan; verified OX-LS.4 publication at 0a66262 on origin/main and selected OX-LS.5 as sole NEXT.",
    "No behavior or UI boards are Gate 1 inputs under the three_gate workflow; they remain Gate 2 documentation outputs.",
    "Final bounded plan and acceptance criteria reviewed; no automated tests authorized.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LS.5 after Gate 1.",
    "Implemented the first emitter pass and prepared initial behavior and installed-state documentation; later release evidence exposed a final night-falloff compositing defect.",
    "Recorded Gate 2 behavior rejection and owner feedback.",
    ".codex/concepts/OX-LS.5-artificial-emitters",
    "Captured the owner-requested Friday Dec 18, 8:45 PM failure on the installed non-debuggable release; both emitter bulbs, glows, and receiver pools had no visible contribution.",
    "Moved night falloff before the artificial emitter layers, rebuilt and sideloaded the release variant, and confirmed Android package flags omit DEBUGGABLE.",
    "Captured matched before/after release screens at Friday Dec 18, 8:45 PM and a corrected daylight screen; regenerated behavior and UI artwork boards from the release evidence.",
    "Gate 2 behavior and UI artwork packages received owner approval on 2026-12-18; no publication approval or publication was recorded.",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.svg",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/owner-reference-twin-lamps.png",
    "Closed slice OX-LS.5 as DONE.",
    "Cycle closeout summary and verification archived.",
    "Prepared the exact Gate 3 Git candidate from 0a66262fb32bb16dbdee524459dab19136803d84 for origin/main with 50 paths; owner approval remains pending."
  ],
  "evidence": [
    ".codex/test-artifacts/221-oxls5-artificial-emitters/daylight.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/night-both-on.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/night-streetlamp-off.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/night-wall-sconce-off.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/blue-hour.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-failure.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-failure.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-reordered.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-reordered.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1107-reordered.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1107-reordered.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/owner-reference-twin-lamps.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.png",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.json",
    ".codex/test-artifacts/221-oxls5-artificial-emitters/README.md",
    ".codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png",
    ".codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png",
    ".codex/history/221-oxls5-artificial-emitters.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/221-oxls5-artificial-emitters.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Await owner Gate 3 approval for the exact prepared Git candidate; do not commit or push before approval."
}
```
<!-- cycle-checkpoint:end -->

## Intended outcome

Add theme-declared, independently controlled artificial lighting to the active Urban Park foreground artwork: its existing streetlamp and wall-mounted sconce. Keep the fixture artwork itself intact and model each fixture's unlit appearance, emissive bulb/glass, local glow, and receiving-surface pool as separate inputs. Use one reusable local-emitter draw operation and Park data declarations so another instance of either fixture type can be added by declaration rather than new renderer code.

The intended result is a restrained, warm, localized contribution that appears in the selected-time evening/night state, remains off in daylight, and does not alter the Sun, Moon, natural illumination, clouds, precipitation facts, or readable data surfaces.

## Authority, evidence, and dependency status

- OX-LS.5 is the sole `NEXT` slice in `docs/ROADMAP.md`; its only dependency, OX-LS.4, is DONE and published on `origin/main` at `0a66262`.
- The current foreground matte is RGBA 887 × 1774 px, SHA-256 `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`. The active renderer uses this foreground and one shared `ScenePlaneStack.centerCropTransform`.
- The owner approved this plan and authorized implementation on 2026-12-18. The explicit mode table below is approved. Automated tests are not authorized.

## Bounded scope

1. Add a theme-neutral local-emitter drawing primitive to `scene-core`. Its inputs should be rendering primitives only: the shared `ScenePlaneTransform`, source-plane anchor/bounds, emission/glow parameters, a receiving mask and bounds, color, and normalized independent intensities. Do not pass Park resource IDs, weather types, or selected-time policy into `scene-core`.
2. Add Park-owned emitter declarations for one instance of the streetlamp type and one instance of the wall-sconce type, positioned in the current foreground matte's 887 × 1774 source-pixel coordinates. Represent fixture type data separately from instance anchors so additional instances of either type need declarations only.
3. Keep the existing fixture silhouettes and base PNG unchanged. Add only the minimal aligned transparent emission/glow overlays and small receiver masks needed for these two fixtures. Use the current plane alpha and dedicated local receiver masks to confine pools to the visible walkway/wall and exclude the fixture silhouettes, plants, sky, and data surfaces. Do not use the broad existing solar receiver masks as unrestricted lamp pools.
4. Give each declared emitter separate normalized bulb/glass, local-glow, and pool strengths. Use a fixed warm translucent visual treatment, tuned to read at night without claiming measured irradiance or creating a whole-scene brightness wash.
5. Integrate one emitter pass after the foreground plane and its natural-light contributions, before readable data surfaces and precipitation. Draw receiver pools through their dedicated masks and draw the emissive/glow treatment in registered source-plane coordinates. Preserve the common center-crop transform and the existing depth order for sky, celestial cues, clouds, foreground art, data surfaces, and precipitation.
6. Provide the smallest debug-only proof needed to toggle one emitter contribution at a time for isolation evidence if an existing local fixture cannot do this. It must not add release UI or user-facing controls and must be excluded from release behavior.

## Approved selected-time policy

Use an explicit mode-based on/off policy from `EnvironmentalLightingState.selectedTimeMode`, with no cloud, forecast-condition, or invented weather input:

| Existing mode | Emitter contribution |
| --- | --- |
| `NIGHT`, `DAWN_BLUE_HOUR`, `DUSK_BLUE_HOUR` | Eligible/on |
| `DAYLIGHT`, `SUNRISE_MORNING`, `SUNSET_EVENING` | Off |
| Missing selected-time mode | Off |

This is the owner-approved artistic policy for OX-LS.5. In the eligible state, a declared emitter's independent bulb, glow, and pool strengths remain independently controllable; the mode resolver must not change another emitter or any natural-light source. If a continuous fade is preferred, define its exact mapping from the existing selected-time state in Gate 1 before implementation.

## Interfaces and invariants

- Park composition owns fixture IDs, fixture kinds, source-plane anchors, mask references, tint, and per-emitter contributions. Shared rendering code owns only the reusable mask/gradient/blend operation.
- All anchors and receiver masks use the active foreground matte's source coordinates and the same `ScenePlaneTransform`. Resizing or cropping must not shift fixtures relative to their pools or glows.
- Preserve the original foreground plane and alpha. Emission, glow, and pool are separate compositing inputs; receiver masks exclude opaque occluders so a pool cannot paint across a fixture, foliage, or placard.
- Contributions are bounded normalized visual values. Missing mode yields no artificial contribution. Cloud cover does not attenuate or activate artificial emitters in this slice.
- An emitter's debug on/off proof changes only that emitter's bulb/glow/pool contribution. It must not affect another emitter, the Moon, Sun, natural surface response, sky, weather evidence, or scene geometry.
- No new app weather/provider fields, astronomy calculations, shadow casters, scene-wide dimming, fixture extraction, user controls, or general lighting schedule are introduced.

## Implementation sequence

1. At activation, verify the published OX-LS.4 dependency, move the sole NEXT marker to OX-LS.5, and confirm active source assets and the approved selected-time policy.
2. Inspect the two fixture regions and record source bounds, actual resource hashes/dimensions, mask alpha, and the current shared transform. Set narrow instance anchors and receiver areas in the active foreground source coordinate system.
3. Define the minimal `scene-core` local-emitter input contract and blending/mask behavior. Keep Park mode resolution and resource selection in the app layer.
4. Author only the required derived transparent emission/glow inputs and local receiver masks. Record hashes and dimensions. Do not modify the base artwork.
5. Declare the two instances in Park composition and integrate the single renderer pass at the approved depth point.
6. Add the approved minimal debug-only isolation fixture if needed, then perform only the verification authorized at Gate 1.
7. Prepare evidence and actual-behavior documentation after implementation for Gate 2 review; do not publish until the separate publication gate is satisfied.

## Acceptance criteria

- Both current fixtures retain their original silhouettes and are visibly unlit in a matching daytime capture. In eligible twilight/night captures, each declared fixture has a distinct warm emissive region, local glow, and receiving pool aligned to its own anchor.
- Each emitter's bulb/glass, glow, and pool inputs can be independently set to zero or their resolved contribution. The debug isolation proof shows changing one emitter affects only that emitter's contribution.
- The pool stays within its authored local walkway or wall receiver; it does not leak into sky, plants, opaque fixture pixels, unrelated scene regions, or readable data surfaces. No broad additive wash appears.
- The contribution stays registered through the active shared center-crop transform. A short selected-time scrub exhibits the approved mode policy without stale emitter state or geometry movement.
- Existing Sun/Moon rendering, OX-LS.3/4 surface contributions, clouds, precipitation, and other worlds remain unchanged at their relevant call sites.
- Source-derived review covers every selected-time mode, missing mode, independent emitter toggles, normalized bounds, receiver-mask confinement, and repeated evaluation of the same emitter state. Installed visual evidence remains qualitative; it is not a measurement of physical light output.
- The evidence record includes actual source/derived artwork hashes and dimensions, capture metadata, device/build details, commands, and pass/fail/not-run outcomes.

## Verification proposed for Gate 1

- Source review and focused source-derived cases for the mode table, missing mode, independent outputs, bounds, registration, and deterministic resolution.
- Debug build and install on the available owner-designated device; capture matching daytime, twilight, and night states, plus emitter-off/on isolation proof and a short selected-time scrub. Record the actual device, build fingerprint, selected state, source/derived asset hashes, and any unavailable cases.
- Review captures for fixture alignment, localized pools, preserved silhouettes/data readability, no leak or whole-scene wash, and unchanged natural/sky/weather presentation.
- Automated tests are not authorized by this draft. Add or run them only if the owner explicitly includes that authorization in Gate 1. No broad device matrix or performance benchmark is proposed for this bounded slice.

## Evidence and documentation targets

After a cycle ID is assigned, place actual captures, metadata, the anchor/mask reference, asset hashes/dimensions, source-derived case results, command outcomes, and `README.md` under `.codex/test-artifacts/<cycle-id>/`. Archive the approved plan and closeout under `.codex/history/plans/<cycle-id>.md` and `.codex/history/<cycle-id>.md`.

After implementation, prepare the behavior and UI artwork documentation package under `.codex/concepts/OX-LS.5-artificial-emitters/` from the actual renderer and installed results. These boards are pending and require the separate Gate 2 owner review; no mockup will be treated as installed evidence.

## Risks and unresolved owner decisions

- **Dependency/publication record:** OX-LS.4 is DONE in one roadmap leaf but cycle 220 says publication pending and the workstream summary still marks it NEXT. Resolve this before activating dependent work; this draft does not change the roadmap or tracker.
- **Lighting policy:** Confirm the proposed on/off mode mapping or replace it with a fully specified continuous fade before Gate 1 approval.
- **Device authorization:** Confirm the debug build/install and installed capture device/state set at Gate 1. Automated tests remain excluded unless explicitly authorized.
- **Artwork geometry:** The active packaged assets differ from the older dimensions in `SCREEN_ASSET_DEVICE_SPECS.md`. Derive anchors from the current loaded matte and keep the documentation mismatch visible; do not resize or re-register the artwork in this slice.
- **Layered art limits:** Fixtures and receivers share one baked foreground plane. The dedicated masks must preserve occlusion without extracting or repainting the fixture artwork. If that cannot be achieved with bounded overlays/masks, return to Gate 1 rather than expanding into an artwork rebuild.

## Context target and read set

**Context target:** 55%, per OX-LS.5. Keep implementation reads to the accepted OX-LS.2/3/4 contracts, current fixture art and geometry, `UrbanParkComposition.kt`, the Park physical-plane branches in `AtmosphericScene.kt`, `EnvironmentalLightingState.kt`, the shared plane/response operations, and the relevant asset ledger/specification. Do not reopen unrelated Park UI or the full lighting history.
