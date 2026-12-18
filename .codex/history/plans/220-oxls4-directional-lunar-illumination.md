# Cycle plan — 220-oxls4-directional-lunar-illumination

State: CLOSED
Plan maturity: FINAL
Cycle ID: `220-oxls4-directional-lunar-illumination`
Roadmap item: OX-LS.4
Objective: Add restrained, direction-aware reflected moonlight to the existing Urban Park walkway and blue mural wall receivers

## Assignment and authority

OX-LS.4 is the sole `NEXT` slice in `docs/ROADMAP.md`. Its dependencies OX-LS.3 and OX-LUN.10 are recorded DONE and published. This file is a Gate 1 plan only. It does not activate the cycle, approve implementation, authorize verification, or change `.codex/current.md`.

The repository uses the `three_gate` workflow: Gate 1 approves this plan; Gate 2 documents actual implementation behavior and applicable installed results; Gate 3 reviews and approves the exact publication candidate. No boards are inputs to Gate 1. Behavior and UI artwork documentation are proposed after implementation at Gate 2.

## Intended outcome

Reuse the OX-LS.3 directional plate operation and its two registered foreground receivers to add a low-intensity lunar surface contribution. Resolve it from the existing selected-time `EnvironmentalLightingState.moon`, lunar illuminated fraction, geometric elevation, night eligibility, and supported cloud attenuation. The effect must vary continuously with the selected reading and stay within the walkway and visible blue wall masks.

Keep local Moon sky fill as a separate retained effect. Preserve OX-LUN.10 Moon master, phase renderer, terminator, body opacity, apparent size, cue position, glow/cutoff, and cloud ordering. Do not treat local sky fill as the physical-surface contribution or apply the same light term twice.

## Bounded scope

- Reuse `drawScenePlaneDirectionalResponse` and the existing OX-LS.3 walkway and blue-wall masks, bounds, foreground transform, and source-alpha isolation. Add only the minimal Park-owned lunar response mapping and foreground integration needed to pass lunar tint, bounded intensity, and supported cloud attenuation to that operation.
- Read existing lunar direction from `EnvironmentalLightingState.moon` / `LunarPosition`; read illuminated fraction and existing night/light-phase state from the current selected reading. Keep source availability distinct from supported zero and missing evidence.
- Follow one selected-time response path for both existing receivers. Surface response is eligible only when the selected lighting mode and `LightPhase` both indicate night, the calculated Moon direction is available and above the geometric horizon, and lunar illumination is finite and above the approved low/new-Moon cutoff. Otherwise add no surface contribution.
- Use the existing Park artistic receiver descriptors and source-to-receiver convention where they remain valid. Do not add lunar astronomy, provider fields, another world, or new receiving geometry.
- Preserve the current Park branch order: Moon and local sky fill remain before the three cloud layers; the physical-plane contribution remains at the existing foreground surface point after OX-LS.2 plate grading and before later painted surfaces.

### Candidate files and preflight boundary

Starting points: `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneDirectionalResponse.kt`; `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/EnvironmentalLightingState.kt`; `LunarPosition.kt`, `LunarPathProjection.kt`, `UrbanParkDirectionalSolarResponse.kt`, and the existing mask-bound definition; `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`; OX-LS.3 masks under `app/src/main/res/drawable-nodpi/`.

Preflight should confirm the exact current call sites, shared operation invariants, mask hashes/dimensions, and whether the existing response API can express the lunar source without a theme-specific dependency in `scene-core`. No production artwork or mask edit is planned. If the existing receiver/source contract cannot express the lunar response within this boundary, stop and return the revised scope to Gate 1.

## Exclusions

- Changes to the Moon sprite/master, phase renderer, phase geometry, dark-side treatment, cache, apparent size, cue position, local sky glow, new-Moon glow cutoff, or the cloud layer ordering/occlusion.
- Changes to the Sun response, OX-LS.2 ambient plate grades, sky palette or broad night wash; cast shadows; artificial lights; new astronomy or weather inputs; new or repainted artwork/masks; other scenes; renderer/backend redesign; general cleanup; OX-LS.5–7 work.
- Automated test creation or execution unless explicitly authorized in the approved Gate 1 plan. No tests or verification are run as part of this planning turn.

## Interfaces and invariants

- `EnvironmentalLightingState` already exposes Moon availability/direction, lunar illuminated fraction, selected-time mode, cloud attenuation and cloud evidence. Reuse that contract; do not infer direction from the displayed Moon position or duplicate astronomical calculations.
- The shared directional draw operation currently accepts a normalized intensity and optional supported cloud attenuation. It clips to a registered receiver mask and the foreground source alpha, uses the common plane transform, and applies the accepted cloud curve `0.35 + 0.65 × attenuation`; null cloud evidence omits only the additional cloud multiplier and remains unavailable upstream.
- Apply the response separately to the two existing receiver masks. Keep intensity finite and within `[0, 1]`; `0` must leave original pixels unchanged. Repeated identical inputs must produce identical output, and adjacent valid selected-time inputs must not pop.
- Use an expressly illustrative, conservative maximum. The result is not an irradiance estimate and must not make the Park appear to be in daylight. Prevent double application with the retained local Moon sky fill and existing plate grade.
- Keep foreground content, painted signs, Moon/cloud depth, precipitation, selected-time behavior, other worlds, and all non-target pixels unchanged.

## Proposed mapping and owner decisions for Gate 1

The repository has an accepted Park solar art basis (sunrise maps scene-left, sunset maps scene-right) and a separate existing lunar cue convention (`LunarPathProjection`: east is scene-left, west scene-right). Lunar motion can cross the night sky and should not be forced through the solar sunrise/sunset interval. Proposed mapping: derive the Moon source horizontal component from its calculated azimuth using the existing continuous east-west projection basis (east maps scene-left, west maps scene-right); use geometric elevation for its vertical component; dot that source vector against the existing fixed walkway-top and blue-wall-facing descriptors. Keep these as Park illustration conventions, not surveyed surface normals. Confirm this mapping at Gate 1 or specify a bounded alternative.

Proposed intensity: use illuminated fraction × the nonnegative directional response against the receiver descriptor, capped at a Park lunar maximum of `0.08`; keep the cloud multiplier in the shared operation. The walkway's top-facing descriptor naturally responds to the source's positive vertical component, and the wall descriptor responds to the approved scene-facing horizontal component. This illustrative cap is below OX-LS.3's solar surface intensities and is intended to preserve a visibly night-level contribution. Confirm or revise the cap and mapping at Gate 1; source-derived and installed comparisons should validate the selected value before Gate 2.

Proposed low/new-Moon rule: reuse the existing Park glow cutoff of `0.5%` illumination as the surface-light cutoff, so the already documented New Moon treatment and the new surface contribution agree. The cutoff is a visual policy, not a lunar-physics discontinuity claim. Confirm or revise it at Gate 1.

Proposed missing cloud rule: reuse OX-LS.3 behavior exactly—retain `null` evidence and omit only the extra cloud multiplier. Do not label unsupported cloud state as clear. Confirm this reuse at Gate 1.

## Acceptance criteria

1. Lunar response uses the selected-time calculated lunar azimuth, geometric elevation, illuminated fraction, night eligibility, and supported cloud evidence. No duplicate astronomy or cue-position direction is introduced.
2. Both existing receivers resolve a restrained directional contribution from the approved Park mapping. A source-derived evaluation using actual selected-state inputs shows that the captured high/bright clear-night case contributes more than the low/weak clear-night case. The source-derived response is continuous for adjacent eligible inputs, subject to the approved illumination cutoff and receiver-facing positive-part boundary.
3. Source review confirms that near-new illumination at or below the approved threshold, a below-horizon or missing/incomplete Moon direction, daytime, and every non-night selected mode produce no lunar surface term. It confirms that supported cloud cover uses the shared attenuation curve and missing cloud evidence remains missing. Device states are evidence of the visible eligibility cases when available; they need not independently isolate the cutoff or missing-input branch.
4. Source review confirms both passes use the registered receiver masks, bounds, transform, and foreground alpha through the shared draw operation. Inspect the installed captures for obvious spills, seams, or broad wash. Pixel-difference testing across all viewport transforms is not required for this slice.
5. Source review confirms the OX-LUN.10 Moon body, phase, local glow, cutoff, size, sprite/cache, and cloud ordering call sites are unchanged. Installed captures are reviewed for a coherent night appearance and no obvious broad added wash; a matched pixel baseline is not required.
6. Installed evidence records the high/bright and low/weak clear-night states, a supported cloudy-night state, daylight with Moon above the horizon, near-new daylight, a bright Moon below the horizon, and representative scrub selections. The device review assesses overall scene quality and checks the selected states for an obvious pop or artifact. Numeric surface-response ordering and cloud attenuation are established from the approved source mapping using the recorded state inputs, not claimed as measured screenshot luminance. Record selected state, device/build, cloud/lunar evidence and provenance, captures, commands, visual findings, and limitations.

## Proposed verification after Gate 1 approval

- Source review and hand-calculation from recorded selected-state inputs: high/low geometric elevation; east/overhead/west source directions under the approved convention; high/bright versus low/weak receiver contributions; full/weak/new illumination and the exact cutoff boundary; supported clear/cloudy/full-cloud attenuation, including the cloud multiplier applied to an otherwise identical source input; missing cloud evidence; Moon direction missing/below horizon; day, twilight, and night mode combinations; deterministic mapping; adjacent-time continuity; mask/source-alpha confinement through the shared draw operation; unchanged local-glow and cloud ordering call sites. Label calculated response values as source-derived, not device measurements.
- Proposed checks: `python scripts/dev.py workflow`, `python scripts/dev.py contract`, `python scripts/dev.py build`, and `git diff --check`. Automated tests require explicit owner authorization in the Gate 1 plan and should remain limited to a pure lunar response boundary and/or shared masked draw invariant if authorized.
- Installed evidence: use actual-device Urban Park captures for high/bright and low/weak clear nights, a supported cloudy night, daylight with Moon above the horizon, near-new daylight, a below-horizon Moon, and representative selected-time scrub positions. Existing captures may satisfy these cases when their provenance and selected state are documented. Review the scenes for overall night quality and obvious leaks, seams, double application, or broad wash; record the visual result without claiming screenshots measure lunar surface luminance. The near-new daylight case does not independently prove the cutoff, and the cloudy capture does not independently prove the multiplier; source review covers those rules. A null-cloud state, unavailable lunar direction, matched OX-LUN.10 pixel baseline, and pixel-difference mask test are not required when unavailable or outside the approved verification scope; record them as not run or source-reviewed as applicable. Preserve unknowns and do not substitute synthetic evidence.
- Gate 2 targets: `.codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md`; `.codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md` and `ui-artwork-board.md` plus rendered SVG/PNG as applicable. Final required board package and evidence are subject to Gate 2 owner review.
- Closeout targets: `.codex/history/220-oxls4-directional-lunar-illumination.md` and `.codex/history/plans/220-oxls4-directional-lunar-illumination.md` after the applicable gates and publication.

## Risks and limitations

- Lunar azimuth wraps and the Moon traverses different sky bearings than the daytime Sun. Reusing solar sunrise/sunset anchors would yield an unsupported night mapping; the proposed mapping instead reuses the existing lunar east-left/west-right convention and needs owner approval.
- The receiver descriptors are two-dimensional art conventions, not recovered physical geometry. The plan cannot claim measured irradiance or photorealistic illumination.
- Local sky fill already responds to illuminated fraction and elevation. Surface strength must remain a distinct, conservative term so the same source is not visibly counted twice.
- Cloud and lunar state metadata may not be exposed in the installed hierarchy. Where exact values are unavailable, preserve the difference between displayed evidence, source-derived state, and visual observation in the evidence record. Screenshot appearance is qualitative evidence and is not a luminance measurement.
- If the masks or shared operation cannot support the approved lunar direction within the bounded Park integration, implementation stops for Gate 1 scope review instead of expanding the renderer contract.
- Context target: 45%, per the OX-LS.4 roadmap leaf. Keep execution reads to the accepted OX-LS.1/2/3 contracts, OX-LUN.10 retained behavior, lunar state/projection, current mask operation, and the Park lunar/foreground excerpts.

## Gate 1 decisions requested

- Approve or revise the proposed east-left/west-right lunar source mapping and fixed receiver descriptors.
- Approve or revise the conservative intensity envelope and the proposed shared `0.5%` low/new-Moon cutoff.
- Confirm reuse of the OX-LS.3 supported-cloud mapping and missing-cloud behavior.
- Approve or revise the revised evidence standard: source-derived response comparisons and attenuation checks, plus qualitative review of the existing installed states, instead of requiring screenshot-isolated luminance, matched cloud captures, pixel-difference checks, or an unavailable null-cloud device state.
- Approve the complete bounded plan and revised verification scope. The existing implementation remains within the same code scope; the revised Gate 1 plan must be approved before the cycle returns to execution/documentation/publication workflow.

## Gate 1 approval record

The product owner approved the prior plan revision, including the proposed east-left/west-right lunar mapping, fixed receiver descriptors, `0.08` maximum intensity, `0.5%` low/new-Moon cutoff, and reuse of OX-LS.3 cloud behavior on 2026-12-17. After reviewing the installed evidence limits, the owner requested a revision to Gate 1 evidence requirements on 2026-12-18. This material plan revision is pending Gate 1 approval; the prior approval does not apply to the revised evidence criteria. The implementation code scope is unchanged. The cycle is returned to Gate 1 review, and downstream approvals are cleared pending approval of this revised plan and refreshed Gate 2 documentation.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "220-oxls4-directional-lunar-illumination",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.4",
      "depends_on": [
        "OX-LS.3",
        "OX-LUN.10"
      ],
      "status": "DONE",
      "exit": "Source-derived evaluation from recorded actual-device inputs shows stronger receiver response for the high/bright clear-night state than the low/weak clear-night state and confirms the supported-cloud attenuation factor. Actual-device captures are qualitatively reviewed for coherent night appearance, eligibility states, and obvious artifacts across representative scrub states; screenshots are not treated as luminance measurements. Source review establishes cutoffs, missing-input behavior, receiver confinement through the shared draw operation, continuity, and retained Moon/cloud ordering. Record unavailable states and evidence limits.",
      "outcome": "Added restrained directional lunar response to the existing Park walkway and blue-wall receivers. Revised evidence exit is established using source-derived response values from recorded device inputs and a qualitative review of the installed states; screenshots are not treated as luminance measurements. Limitations: no device-isolated surface luminance, no near-new nighttime state, no forced null-cloud/missing-direction state, no pixel-difference test, and no matched OX-LUN.10 baseline. These unavailable/out-of-scope checks are source-reviewed or explicitly recorded.",
      "evidence": [
        ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md",
        ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md",
        ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Product owner",
      "approved_on": "2026-12-18",
      "sha256": "b76f0f0e1bc43185411786dd9bf5c2b4344c051e45bb1a0492a26ed760ea3520",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Product owner",
        "approved_on": "2026-12-18",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md",
            "sha256": "502297b86f93238f75575abd7a94c663553623db06ab99c9a4bfb652d2e98e97"
          },
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.svg",
            "sha256": "f5be717a955cba13de86fc468908e2e2966bbd71de1620abeec353aaa1fca7af"
          },
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.png",
            "sha256": "f5af0ce711a4e29fb032a2cefa66ecd03fe8093efa1d64a8d281e411b5ef9f7f"
          },
          {
            "path": ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md",
            "sha256": "b689bb3e9df92d27c5a22f40e8e33dbdd8137cb42531baa080546123e7f121d3"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Product owner",
        "approved_on": "2026-12-18",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md",
            "sha256": "7d5d68ff384eec10c3b2340b1c5369f096bebb13940e98861b7cb8d89bc99f22"
          },
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.svg",
            "sha256": "cfa3f073114efce4791393fce986ec55db74a9d1c6b0186c2775664e735dd99d"
          },
          {
            "path": ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.png",
            "sha256": "ddf17b5e051b570e054124889fd15a42d5cb2b1f7d54b9b96e769db82baa2608"
          },
          {
            "path": ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md",
            "sha256": "b689bb3e9df92d27c5a22f40e8e33dbdd8137cb42531baa080546123e7f121d3"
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
    "closed_on": "2026-12-18",
    "summary": "OX-LS.4 implemented and documented directional reflected moonlight on the Park walkway and blue wall. Gate 1 and refreshed Gate 2 packages are owner-approved. The revised evidence exit is met with source-derived response comparisons and qualitative review of the installed states, with measurement and coverage limits recorded.",
    "verification": [
      "Earlier implementation cycle: python scripts/dev.py contract — PASS.",
      "Earlier implementation cycle: python scripts/dev.py build — PASS (debug build successful).",
      "Installed evidence: Pixel 3 XL captures and accessibility hierarchy records cover the documented states; source-derived response values are calculated from recorded selected inputs.",
      "Current documentation cycle: python scripts/dev.py workflow — PASS.",
      "Current documentation cycle: git diff --check — PASS.",
      "Automated tests — NOT RUN; not authorized by the approved plan."
    ],
    "evidence_directory": ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "220-oxls4-directional-lunar-illumination",
  "slice_ids": [
    "OX-LS.4"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md",
    ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.svg",
    ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.png",
    ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md",
    ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md",
    ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate1_revised_evidence_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_package_approved"
  ],
  "decisions": [
    "Product owner approved the complete Gate 2 behavior and UI artwork documentation package on 2026-12-17 and accepted its documented installed-evidence limitations.",
    "Owner accepts that matched installed lunar/cloud comparisons are not available in this evidence package; the README records them as not run and OX-LS.4 remains incomplete until publication and exit closeout.",
    "Owner accepted the documented installed evidence limitations with the Gate 2 package.",
    "Product owner approved the expanded Gate 2 documentation package on 2026-12-17 after supplemental installed captures were added.",
    "Refreshed Gate 2 artifact fingerprints after a formatting-only whitespace cleanup; substantive documentation is unchanged.",
    "Reopened Gate 1: Owner-directed revision of installed-evidence acceptance requirements after review of captured device results; distinguish visual appraisal from source-derived response checks and remove unavailable pixel-isolation and matched-cloud proof from the installed exit.",
    "Product owner approved the revised Gate 1 evidence criteria and activated OX-LS.4 on 2026-12-18.",
    "Owner approved refreshed behavior and UI artwork boards, with cycle evidence README fingerprints, on 2026-12-18."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented and source/build verified the bounded Park lunar response; created Gate 2 boards and evidence record with exact installed-state limitations.",
    "Gate 2 package approved by product owner with documented installed-evidence limitations.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 2 behavior and UI artwork boards approved by the product owner on 2026-12-17.",
    "Updated installed state evidence and revised behavior/UI documentation; product owner approved the expanded Gate 2 package.",
    "Refreshed Gate 2 fingerprints after formatting-only whitespace cleanup; owner approval applies to unchanged package content.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LS.4 after Gate 1.",
    "Revised installed evidence record with source-derived receiver calculations, qualitative device review, and documented limitations under the owner-approved Gate 1 evidence criteria.",
    "Updated behavior and UI artwork board text and rendered artifacts to match the revised evidence claims.",
    "Refreshed Gate 2 evidence and boards under revised approved evidence criteria; owner approved both packages on 2026-12-18.",
    "Closed slice OX-LS.4 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md",
    ".codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md",
    ".codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md",
    ".codex/history/220-oxls4-directional-lunar-illumination.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/220-oxls4-directional-lunar-illumination.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->
