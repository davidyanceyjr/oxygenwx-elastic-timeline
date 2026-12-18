# Cycle plan — 219-oxls3-directional-solar-illumination

State: CLOSED
Plan maturity: FINAL
Cycle ID: `219-oxls3-directional-solar-illumination`
Roadmap items: OX-LS.3
Objective: Apply direct directional solar response to two Urban Park receiving surfaces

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
  "cycle_id": "219-oxls3-directional-solar-illumination",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.3",
      "depends_on": [
        "OX-LS.2"
      ],
      "status": "DONE",
      "exit": "Matching installed clear morning, midday and evening frames demonstrate directional changes on the two selected surfaces without changing the world geometry or moving the Sun cue. A cloudy daylight frame reduces the directional component relative to a comparable clear state. At night, or with unavailable/ineligible solar direction, direct solar surface illumination is absent under the accepted contract. No illumination leaks outside the receiving masks and no migrated legacy contribution is applied twice. Scrubbing produces stable, continuous visual changes for continuously changing inputs.",
      "outcome": "Implemented and published directional solar response on the Park walkway and blue mural wall. The owner confirmed all three approval stages and authorized completion. The owner accepted the documented evidence limits at closeout; no automated tests or calibrated pixel-leak/performance checks were run.",
      "evidence": [
        ".codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md",
        ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.md",
        ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.md",
        "origin/main commits e4a69986baed2c4b3f57eb5be709da47fab44490 and 4aa614e9495e1282d6cef0933b58501d7ccc6666"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-17",
      "sha256": "14cdae64ad103b32bc44c28050469a63d6936d284e34d403937eb9b7f967b63e",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-17",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.md",
            "sha256": "b1777f96a9ce651818c34be61393a35cae174b79846e5b955fd50d8760fbe2b8"
          },
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.svg",
            "sha256": "7b3664157cbe2d73e5fc35e3b42f6ced41e65ccbadb7c41a400d75ccef3074e1"
          },
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.png",
            "sha256": "3fab021db52d63b548dcefc52d2da67cce68de5e0c1d2e58e09c476149e02d9d"
          },
          {
            "path": ".codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md",
            "sha256": "0a59dbb4be8fba49983c135040ab101bbbc857280fe461ef91cb1146a24c58e2"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-17",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.md",
            "sha256": "953d46b6b71dc6ce8e258ec07f621521e4aa8eeacce1d59f4edc66c02e4130ed"
          },
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.svg",
            "sha256": "63121f95ff4ea28ab276b722484ae4b56bafab02b91f6a394ad8753369f81a4c"
          },
          {
            "path": ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.png",
            "sha256": "3070157e7322c4d5e95e0653ee110f9d809a46d918e5a1d8d14f8195aa05d06d"
          },
          {
            "path": ".codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md",
            "sha256": "0a59dbb4be8fba49983c135040ab101bbbc857280fe461ef91cb1146a24c58e2"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-17",
      "remote": "origin",
      "branch": "main",
      "owner_confirmation": "Owner confirmed all three approval stages and authorized OX-LS.3 completion after publication.",
      "published_commits": [
        {
          "commit": "e4a69986baed2c4b3f57eb5be709da47fab44490",
          "message": "feat(scene): add directional solar response for Urban Park"
        },
        {
          "commit": "4aa614e9495e1282d6cef0933b58501d7ccc6666",
          "message": "docs(scene): record OX-LS.3 cloud comparison evidence"
        },
        {
          "commit": "20d6e21656ce7f64a93cb083d3167210148d4ee5",
          "message": "docs(scene): correct OX-LS.3 publication record"
        },
        {
          "commit": "5addb9048824ab3763641f53fa372652b5318a33",
          "message": "docs(scene): record OX-LS.3 README approval"
        }
      ],
      "push_result": "Published commits are present on origin/main; current HEAD is 354ee7b."
    }
  },
  "closeout": {
    "closed_on": "2026-12-17",
    "summary": "OX-LS.3 implemented and published directional solar response on the Urban Park walkway and blue mural wall. The owner confirmed approval of all three stages, confirmed publication, and authorized the slice completion marker. OX-LS.4 is selected as the sole NEXT slice.",
    "verification": [
      "PASS — python scripts/dev.py workflow (recorded in the cycle README; not rerun during marker update).",
      "PASS — python scripts/dev.py contract (recorded in the cycle README; not rerun during marker update).",
      "PASS — python scripts/dev.py build (recorded in the cycle README; not rerun during marker update).",
      "PASS — debug build installed and launched on Pixel 3 XL; installed day/night and matched-time clear/cloudy captures are recorded in the cycle README.",
      "PASS — git diff --check was recorded in the cycle README; not rerun during marker update.",
      "NOT RUN — automated tests, pixel-mask leak test, and performance benchmark, as recorded in the approved evidence README."
    ],
    "evidence_directory": ".codex/test-artifacts/219-oxls3-directional-solar-illumination/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "219-oxls3-directional-solar-illumination",
  "slice_ids": [
    "OX-LS.3"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "PLANNED",
  "accepted_boards": [
    ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.md",
    ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.svg",
    ".codex/concepts/OX-LS.3-directional-sunlight/behavior-board.png",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md",
    ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.md",
    ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate3_publication_approved_by_owner",
    "gate3_publication_confirmed_on_origin_main"
  ],
  "decisions": [
    "The owner assigned OX-LS.3 as sole NEXT for planning; Gate 1 was subsequently approved.",
    "No Gate 2 boards or artwork mockups are created during this planning cycle.",
    "Approved art convention: sunrise-anchor maps scene-left, sunset-anchor maps scene-right; geometric elevation supplies the vertical source component; the receiver-to-source vector is used against authored response descriptors.",
    "Approved missing-cloud behavior: preserve null attenuation/evidence and omit only the extra cloud multiplier without asserting clear sky.",
    "Owner approved the complete Gate 1 plan and recorded approval on 2026-12-17.",
    "Owner approved the revised Gate 2 behavior and UI artwork documentation package on 2026-12-17, including the matched-time debug-simulator clear/cloudy comparison.",
    "Owner approved the corrected OX-LS.3 README publication record and its revised fingerprint on 2026-12-17.",
    "Owner confirmed all three approval stages, confirmed OX-LS.3 had been committed and pushed, and authorized recording OX-LS.3 as complete on 2026-12-17."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed the OX-LS.3 roadmap leaf and bounded the work to direct sunlight on the foreground walkway and blue mural wall face.",
    "Confirmed OX-LS.2 DONE and published; its approved isolated plate draw is the dependency boundary.",
    "Resolved the candidate source set to the OX-LS.1 lighting contract, OX-LS.2 plate operation, solar projection, Park composition handoff, foreground draw branch and registered foreground matte.",
    "Confirmed the three_gate workflow does not require Gate 1 boards; behavior and UI artwork records remain deferred to Gate 2 after implementation.",
    "Completed the bounded Gate 1 plan with interfaces/invariants, scope/exclusions, receiving-mask representation, scene-facing direction convention, acceptance criteria, proposed verification/evidence, risks and one owner decision.",
    "Recorded Gate 1 plan approval.",
    "Implemented OX-LS.3 and recorded successful build, install/launch, contract, workflow, and diff checks plus available installed captures.",
    "Recorded owner approval of the Gate 2 behavior and UI artwork boards with artifact hashes.",
    "Captured installed #debug SIMULATED clear and cloudy Phoenix states at 11:29:17 AM on Dec 14 and Dec 16, respectively; catalog rows supply 5% and 90% cloud cover, mapped to attenuation 0.95 and 0.10.",
    "Updated and received owner approval for the complete Gate 2 evidence package.",
    "Closed OX-LS.3 with the owner-approved installed evidence package and recorded the published commit references."
  ],
  "evidence": [
    "docs/ROADMAP.md",
    ".codex/history/plans/217-oxls1-shared-lighting-state.md",
    ".codex/history/plans/218-oxls2-isolated-plate-lighting.md",
    ".codex/plans/219-oxls3-directional-solar-illumination.md",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129.png",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129.json",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129-window.xml",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129.png",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129.json",
    ".codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129-window.xml",
    ".codex/history/219-oxls3-directional-solar-illumination.md",
    "origin/main commit e4a69986baed2c4b3f57eb5be709da47fab44490",
    "origin/main commit 4aa614e9495e1282d6cef0933b58501d7ccc6666",
    "origin/main commit 5addb9048824ab3763641f53fa372652b5318a33"
  ],
  "next_stage_read_set": [
    ".codex/plans/219-oxls3-directional-solar-illumination.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Cycle 219 is closed and OX-LS.3 is DONE. OX-LS.4 is the sole NEXT slice; begin its separate Gate 1 planning cycle only when assigned."
}
```
<!-- cycle-checkpoint:end -->

## Bounded Gate 1 plan

### Intended outcome

Add one reusable directional solar surface operation and wire it to exactly two receiving regions in Urban Park: the foreground walkway/ground and the painted blue mural wall face. Direct response follows the already calculated Sun azimuth and geometric elevation, the existing `SelectedTimeLightingMode`, and supported cloud-cover input. The operation is illustrative scene lighting, not physical irradiance. The Sun cue, artwork, geometry, sky, cloud rendering and astronomy remain as they are.

### Scope and candidate change surface

- Add a theme-independent directional response operation beside `ScenePlaneGrade` in `scene-core`. It receives the already selected-time source direction, mode-derived warmth/intensity, optional supported cloud attenuation, the foreground plate and one registered receiving mask. Keep the calculation pure where possible and keep Compose drawing/masking isolated to the affected pixels.
- Add two neutral, source-registered alpha response masks for the walkway and blue wall face on `urban_park_foreground_matte.png`. The source matte is 887 × 1774 RGBA and already draws with the shared `ScenePlaneTransform`; each mask must use that same source pixel grid and exact transform. Mask alpha selects eligible receiver pixels. Fixed authored response descriptors supply the art direction: top-facing for the walkway and the declared visible-face orientation for the mural wall. These are deliberate 2D art conventions, not normals inferred from the PNG or claims about real-world geometry. Keep the base color artwork unchanged.
- Adapt only the Park foreground integration to call the shared operation once per receiving region at its existing physical-plane point. Preserve the existing plane order, source alpha, all painted data surfaces and the `SrcAtop` isolation behavior established by OX-LS.2. If the operation cannot be expressed in the current shared draw boundary without a broad renderer/API change, stop and return to Gate 1.
- Record mask dimensions, source/asset hashes, alpha convention, surface anchor/geometry metadata, and the chosen artistic response mapping in the cycle evidence README and Gate 2 behavior documentation.

Likely implementation files, subject to Gate 1 approval and preflight: `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneGrade.kt` (reuse its established isolation convention; avoid broad edits), a narrowly scoped shared directional operation in `scene-core`, `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/EnvironmentalLightingState.kt`, `FirstCityTheme.kt` or `SceneWeatherDecision.kt` only if an existing typed state is not already reachable, and `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` for Park-only integration. Two new neutral mask resources and their minimal metadata are expected. Final exact paths and mask format are to be confirmed in preflight; no production artwork is an edit target.

### Direction and mask convention

- Treat `SolarPosition.azimuthDegrees` as clockwise from true north and `geometricElevationDegrees` as degrees above the geometric horizon. The operation's vector points from each receiver toward the Sun; the receiver descriptor points toward the direction from which it is artistically receptive. Never derive illumination direction from Sun cue screen coordinates or cue visibility.
- Use the existing sunrise/sunset solar-path anchors only to establish the Park's stylized scene-facing horizontal basis: the azimuth at the selected date's sunrise anchor maps to the scene-left side and the sunset anchor maps to scene-right. Interpolate the source bearing between those anchors from the actual selected solar azimuth. Geometric elevation supplies the vertical component. This is an authored camera convention for this composition; it is not a statement that the artwork has a measured compass heading. Do not alter the cue's path, position, size or rendering.
- The walkway's authored response is upward-facing, so direct response strengthens with positive solar elevation. The mural wall is the one visible blue face in the foreground plate; author its fixed response toward the chosen scene-left side, allowing a smooth falloff as the source crosses to scene-right. Both are compact, documented art-response constants plus alpha masks; no arbitrary 3D geometry or per-pixel normal field is inferred. If preflight shows the chosen wall face cannot be isolated without repainting/replacing the artwork, stop and return for Gate 1 scope review.
- Proposed neutral mask encoding: one 8-bit grayscale alpha plane per surface, exact foreground-matte dimensions and pixel registration; alpha 0 outside the receiver and antialiased bounded coverage inside. Color values carry no light, texture or replacement artwork. Prefer a binary/interior mask with only edge antialiasing; do not tint plants, lamp, banner, sign, painted text, water or unrelated objects.
- Apply one common operation for both receivers. Its authored response is a bounded directional dot/falloff term, tinted by the existing mode's warm/cool palette and scaled by a conservative visual intensity; no independently tuned second light system. Clamp output, preserve source alpha, and ensure identity/zero contribution leaves original pixels unchanged.

### Dependencies, interfaces, and invariants

- Dependency: OX-LS.2 is DONE and published. OX-LS.1's `EnvironmentalLightingState` already provides selected-time mode, Sun availability/direction, geometric elevation and `cloudAttenuation` with supplied-evidence distinction. Reuse those values; do not recalculate astronomy or weather semantics.
- Park's `SceneWeatherDecision` already carries `environmentalLighting`; `FirstCityComposition` carries its weather decision into `UrbanParkComposition`. Use that typed handoff rather than a new provider field or a cue-position adapter.
- Preserve OX-LS.2's shared transform and alpha-isolated draw rule. Apply only within the two masks on the existing foreground plate, without tinting content already drawn behind it. The new shared operation remains independent of Park resource IDs and app weather DTOs; app-owned code selects the two Park masks and authored response descriptors.
- Keep supported zero distinct from missing solar/cloud data. If the Sun direction is missing, incomplete, below the horizon, or the selected-time lighting mode is unavailable/night, the direct solar surface term is absent. The original artwork and OX-LS.2 plate grade still render.
- A supported cloud input attenuates the direct solar contribution using the proposed artistic multiplier `0.35 + 0.65 × cloudAttenuation` (clear support maps to 1.0; fully covered support maps to 0.35). This is a visual mapping, not measured irradiance, and does not replace existing cloud art/occlusion. Keep cloud attenuation `null` and its evidence when input is unsupported; do not synthesize cloud cover or change cloud visibility.
- Prevent double application: remove or bypass only an existing contribution shown by source inspection to overlap this exact surface response. Keep unrelated sky gradients, city glow, night falloff, celestial cue/glow, clouds, precipitation and non-Park rendering intact. Do not remove the retained OX-LS.2 ambient grade.
- Directional state and mask application must be deterministic for identical inputs, continuous across successive valid azimuth/elevation values, bounded and clipped to the receiving masks. No stale prior selection may affect a new selected instant.

### Exclusions

- Cast or moving shadows, occluder masks, lunar/reflective ground illumination, lamp or fixture effects.
- Changes to the Sun cue, path, size or position; sky underlay/gradients; cloud generation, appearance, motion or occlusion; weather semantics; solar astronomy or selected-time rules.
- Repainting, replacing, flattening or recoloring the world artwork; masks may only define response over the existing authored pixels.
- New provider inputs, physical/3D reconstruction, measured irradiance claims, a general lighting framework, broad Compose/renderer changes, unrelated refactoring, other worlds, or later OX-LS slices.
- Gate 2 behavior/UI boards, implementation, asset authoring, test creation or test execution in this Gate 1 planning cycle.

### Acceptance criteria

1. The shared operation uses the OX-LS.1 solar direction, geometric elevation, selected-time mode and supported cloud evidence; it does not use cue coordinates or change astronomy.
2. Only the two registered foreground-mask regions receive the direct solar response. Mask boundaries align under the existing shared transform, preserve source alpha and leave neighboring plants, sign/banner, lamp, water and all other pixels untouched.
3. Morning and evening source directions produce visibly distinct, smoothly changing response on the walkway and mural wall according to the documented scene-left/sunrise to scene-right/sunset convention. Midday is consistent with the elevated source and top-facing walkway descriptor. Matched cloudy daylight is visibly weaker than clear daylight.
4. Night, missing/incomplete/below-horizon solar state, or unavailable selected-time mode adds no direct solar surface light. Unsupported cloud evidence remains unavailable and is not relabeled clear or overcast.
5. The operation is shared for both surfaces, bounded, deterministic, and has no visible seams or leaks. The original artwork, Park geometry, Sun cue, sky/cloud behavior, painted content, other worlds, and OX-LS.2 ambient grading remain unchanged. No old surface contribution is doubled.
6. Installed matched clear morning, midday, evening and cloudy daylight comparisons, plus night/unavailable solar state, support the roadmap exit. A short scrub shows continuous response. Record exact selected-time/cloud evidence, device/build details, mask hashes/anchors, commands and limitations.

### Proposed verification (requires Gate 1 approval before execution)

- Planning/preflight: inspect only the accepted OX-LS.1/2 handoffs, solar anchors, the Park foreground branch and the foreground matte/its existing geometry metadata. Confirm that the requested masks can isolate the walkway and blue wall face without altering the production art; record exact source files and dimensions. Do not generate masks or modify assets during this planning cycle.
- Source-derived cases: valid morning/solar-left, midday/high elevation, evening/solar-right; clear versus supplied cloud cover; supported zero and missing cloud input; missing/incomplete/below-horizon solar state; night/unavailable mode; exact mask coverage and out-of-mask identity; deterministic repeated evaluation; continuity across adjacent selected instants. Review that the unchanged cue path and existing cloud/sky draw branches are untouched.
- Proposed build/contract checks after approval: `python scripts/dev.py workflow`, `python scripts/dev.py contract`, `python scripts/dev.py build`, and `git diff --check`. These are proposed for execution only after Gate 1 approval.
- Installed review after approval: `python scripts/dev.py run --serial 8AKY0M32X`; use `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/<state>.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/<state>.json --state "<actual selected date/time, Park location, solar mode/elevation, and supported cloud condition>"`. Capture matched clear morning, midday and evening states, a matched cloudy daylight state, and night/unavailable solar state; inspect actual hierarchy/metadata for selected state. Perform one short morning-to-evening daylight scrub. If Pixel 3 XL `8AKY0M32X` or a required supported state is unavailable, record NOT RUN and leave that exit unresolved; do not substitute mockups or inferred evidence.
- Automated checks are **not authorized by this assignment**. If separately authorized, add only focused pure response/mask unit coverage and a small renderer mask/alpha integration check. Candidate commands, after the implementation/test names are approved: `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.DirectionalSolarResponseTest'` and `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.scenecore.DirectionalSolarResponseTest`. No test creation or execution is proposed in this Gate 1 planning work.
- Evidence target: `.codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md` with exact commands/results, actual mask dimensions/hashes/alpha/anchors, state metadata, matched original captures, registration inspection, and limitations. At Gate 2, prepare behavior and UI artwork documentation under `.codex/concepts/OX-LS.3-directional-sunlight/` from implementation and installed evidence. Gate 2 approval and publication remain later gates.

### Risks and assumptions

- **Assumption:** foreground matte contains separable walkway and blue wall regions at the same registered source resolution. If exact edge isolation would require repainting/altering original artwork, stop rather than broaden the mask or touch the artwork.
- **Artistic convention:** solar sunrise-anchor maps scene-left and sunset-anchor maps scene-right; visible wall face is authored as scene-left-receptive. This is an explicit Park camera convention, not geodetic orientation. An incorrect artistic reading can invert morning/evening response; capture comparisons must check the result.
- **Cloud mapping:** OX-LS.1 supplies a normalized inverse-cover value, but that value is not measured radiance. The proposed `0.35 + 0.65 × cloudAttenuation` curve is artistic and must be documented and checked in matched daylight comparisons; owner may revise it at Gate 1.
- **Missing-cloud policy decision requested at Gate 1:** proposed behavior is to preserve `cloudAttenuation == null` and its evidence and omit only the extra cloud multiplier (neutral art multiplier); do not label the scene clear and do not fabricate a cover value. Owner approval or revision is required before implementation.
- **Mask scaling:** masks must share source coordinates and the foreground transform exactly. Any separately scaled or viewport-authored mask risks seams during crop/resize.
- **Double treatment:** existing foreground plate grade remains; inspect legacy call sites and assign only truly overlapping direct-surface effects to this slice. Do not delete broad ambient or sky treatments.
- Context target: 55%, matching the roadmap. Use only the named contracts, anchors, Park integration ranges, foreground plate and associated geometry metadata. If a larger source read or rendering API redesign is needed, stop and return to Gate 1.

### Decisions and unresolved owner review

- Confirmed by assignment: OX-LS.3 is the sole next slice; this cycle is Gate 1 planning only; no code, assets, tests, Gate 2 boards or activation are authorized.
- Proposed decision for approval: the scene-left/sunrise to scene-right/sunset basis, upward walkway response, and scene-left-receptive visible blue wall face described above.
- Open owner decision: confirm the proposed missing-cloud behavior (retain null evidence and apply no extra cloud multiplier), or specify another bounded missing-input rule. The plan is presented as FINAL for Gate 1 review, but the cycle remains unapproved and cannot be activated until the owner resolves this decision and explicitly approves the complete plan.
