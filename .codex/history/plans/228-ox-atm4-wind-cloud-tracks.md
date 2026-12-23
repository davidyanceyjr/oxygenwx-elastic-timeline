# Cycle plan — 228-ox-atm4-wind-cloud-tracks

State: CLOSED
Plan maturity: FINAL
Cycle ID: `228-ox-atm4-wind-cloud-tracks`
Roadmap items: OX-ATM.4
Objective: Give existing Urban Park cloud tracks a source-aware, deterministic wind response while preserving their approved scene roles, selected-time behavior, illumination, and timeline contract.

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
  "cycle_id": "228-ox-atm4-wind-cloud-tracks",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.4",
      "depends_on": [
        "OX-ATM.3"
      ],
      "status": "DONE",
      "exit": "Supported wind drives bounded, correctly oriented movement of the existing Park cloud roles. Calm and unknown inputs follow explicit documented policies. Repeated selection, reverse scrubbing, and Park re-entry reproduce the same positions; changes between source intervals do not teleport clouds and track wrapping leaves no visible gap. Existing role mapping, illumination, clipping, layer order, and timeline authority remain intact. Motion evaluation has bounded work, introduces no extra source reads in the draw pass, and uses no wall-clock state.",
      "outcome": "Implemented and documented deterministic Park wind cloud tracks. The approved implementation and evidence were committed as f61cc7116ae94853d3e2a09edd1ff064f4910484 and verified on origin/main. Automated tests were not run under the approved plan.",
      "evidence": [
        ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/README.md",
        ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/active-window-motion.md",
        ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.md",
        ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.md",
        "approved": true,
        "artifacts": [
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.dot",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.svg",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/active-window-motion.md",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/active-window-motion.csv"
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.md",
        "approved": true,
        "artifacts": [
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.svg",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/wind-supported-before.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/supported-reentry-before.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/supported-reentry-after.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/park-reentry-before.png",
          ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/park-reentry-after.png"
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "commit": "f61cc7116ae94853d3e2a09edd1ff064f4910484",
      "remote": "origin",
      "branch": "main",
      "push_result": "Verified commit is contained in origin/main; current remote-tracking HEAD is ae59371bb5c73f02bec37de57d16c17f3bb43b0c.",
      "reconciliation": "Owner directed cycle tracking records to be updated after commit and push on 2026-12-22."
    }
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "228-ox-atm4-wind-cloud-tracks",
  "slice_ids": [
    "OX-ATM.4"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.md",
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.md"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_documentation_approved",
    "gate3_publication_verified"
  ],
  "decisions": [
    "Owner selected OX-ATM.4 as the sole global NEXT for cycle 228 Gate 1 planning; this does not authorize implementation.",
    "Owner approved the Park projection: bearing is wind-from, clouds move toward the opposite bearing, east maps to screen-right, and only the horizontal component drives horizontal tracks; wind-from 270 degrees moves right and 90 degrees moves left.",
    "Owner approved supported wind replacing current role rates, a .06 scene-widths/hour horizontal cap for gentle movement, zero drift for calm, and existing role-specific rates for partial, unknown, unsupported, stale-paired, and gapped intervals. The exact speed-to-cap calibration and role multipliers are specified in this FINAL plan for Gate 1 review.",
    "Owner approved calm as zero drift. Partial, wholly unknown, unsupported, stale-paired, and gapped intervals use the existing role-specific rates .085, -.035, and .12 scene widths per hour as fallback.",
    "Wind motion uses a fixed active-window-start anchor and piecewise-constant rates from consecutive supported hourly point readings; gaps use the owner-approved fallback while accumulated position remains continuous.",
    "Speed and direction may be paired only when both are supported and their source-valid times differ by no more than 3600 seconds; otherwise the selected reading is partial. A valid pair is placed at the later component source-valid time.",
    "Owner approved the recommended Park direction mapping, supported-wind replacement, calm zero-drift policy, and existing-rate fallback for partial/unknown/unsupported/gapped intervals; owner directed a gentler motion cap.",
    "Owner directed reconciliation of the published OX-ATM.4 commit and cycle tracking records on 2026-12-22."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Inspected the approved OX-ATM.3 cloud track path, current role rates, canonical wind fields and support semantics, selected-scene projection, and bearing presentation contract.",
    "Confirmed OX-ATM.4 has no unresolved dependencies and is selected as the sole NEXT slice for cycle 228 planning.",
    "Resolved the three plan-review findings with an anchored piecewise-constant point model, a one-hour speed/direction source-time pairing limit, and an explicit finite-work and continuity evidence rule; implementation and verification have not started.",
    "Finalized OX-ATM.4 Gate 1 policy choices from owner direction; owner approved the exact plan and authorized implementation.",
    "Implemented and verified the approved scope; owner approved the complete Gate 2 behavior and UI/artwork documentation package.",
    "Gate 3 publication candidate is being prepared; no commit or push has been authorized.",
    "Verified published commit f61cc7116ae94853d3e2a09edd1ff064f4910484 is contained in origin/main.",
    "Recorded the OX-ATM.4 published outcome and closed-cycle state."
  ],
  "evidence": [
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/README.md",
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/active-window-motion.md",
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/behavior-board.md",
    ".codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/ui-artwork-board.md"
  ],
  "next_stage_read_set": [
    "docs/ROADMAP.md",
    ".codex/history/228-ox-atm4-wind-cloud-tracks.md"
  ],
  "next_action": "OX-ATM.4 is closed and published. OX-ATM.5 is the sole NEXT slice; its Gate 1 plan remains unapproved."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Intended outcome

Give the three existing Urban Park cloud tracks a deterministic, selected-time movement response to supported wind readings. Keep wind a restrained artistic driver rather than a claim about cloud-altitude motion. Preserve the approved neutral cloud masters and ambient lighting from OX-ATM.2/.3, existing categorical cloud roles, and the selected-time/timeline contract.

### In scope

- Carry canonical selected-time wind speed and wind-from direction, with their independent support and source-valid-time records, through the typed semantic scene projection used by the Park renderer. Wind speed is canonical km/h in the catalog and is constrained to the canonical supported range; bearing is in `[0, 360)` degrees. Missing speed or direction must remain distinguishable from zero speed and from an unsupported/missing expected point.
- Convert reported wind-from bearing into the approved Park scene-horizontal convention: east maps right, west maps left, the movement is toward the opposite of the wind-from bearing, and only the horizontal component affects these horizontal tracks. A wind-from bearing of 270° moves right; 90° moves left. Compute the signed eastward component as `-sin(windFromBearing)`, where positive is screen-right. Map speed as `min(speedKph, 50) / 50 * .06` scene widths/hour, then multiply by `.75` for LAYER_1, `1.0` for LAYER_2, and `1.25` for LAYER_3; multiply by the signed horizontal component and clamp the resulting role rate to ±.06 scene widths/hour. This is artistic motion and does not imply physical cloud velocity.
- Replace the current epoch-multiplied instantaneous offset for the wind-driven path with deterministic selected-time evaluation. Use a fixed anchor at the active catalog window start. A supported paired wind point drives a piecewise-constant rate until the next consecutive expected hourly point; do not interpolate wind values. Precompute the finite point sequence outside the draw loop. A missing, unsupported, stale-paired, or gapped interval uses the owner-approved fallback rate, and changing between rates preserves accumulated position continuously.
- Define separate known-wind, calm, partial-input, and unknown-input behavior. Supported non-calm wind replaces the current role rates with the approved bounded horizontal rate; valid calm (supported zero speed) produces zero drift. Partial, unknown, unsupported, stale-paired, and gapped intervals use existing per-role rates as fallback. Do not collapse missing data to calm.
- Preserve the stable three cloud layer identities, each layer's instance count and normalized geometry, 40% sky-band clip, wrap behavior, layer order, OX-ATM.3 selected-time ambient response, existing cloud artwork, and all non-Park routes. Keep the existing timeline and exact selected-time authority unchanged.
- Prepare Gate 2 behavior and UI/artwork documentation from actual source and installed results after implementation. No boards are a Gate 1 input under the adopted three-gate workflow.

### Exclusions

- Wind-field or fluid simulation, upper-air/cloud-altitude wind claims, new provider fields or network behavior, interpolation beyond the accepted point-sample semantics, new cloud layers or weather-to-role/density changes, artwork/lighting redesign, precipitation movement, other-world migration, changes to selected-time controls, and broad accessibility/device matrices.
- Per-frame or unbounded forecast-history scans, wall-clock animation as a semantic input, independent timeline/time classifiers, extra data-source reads in rendering, and automated tests unless the owner separately authorizes them.

### Dependencies and source-backed interfaces

- OX-ATM.3 is DONE and published; its shared selected-time lighting and cloud response remain unchanged.
- `UrbanParkCloudLayer` in `presentation/scene/UrbanParkComposition.kt` owns three stable tracks with current rates `.085`, `-.035`, and `.12` scene widths/hour. `AtmosphericScene.kt` computes `cloudTrackOffset` from `selectedInstant` by multiplying epoch hours by a single fixed rate and wrapping the result; that is deterministic for a fixed rate but cannot represent a changing supported wind history without discontinuities.
- `SemanticScenePlan`/`SceneReading` already project other canonical point values but currently omit wind. `CanonicalWeatherFacts` stores nullable `windSpeedKph` and `windDirectionDegrees`; the canonical range is 0–500 km/h and `[0,360)` degrees. A valid 0 km/h value is distinct from `null`.
- Wind speed and direction retain independent point support and source-valid times. Pair them only when both are supported and their source-valid times are at most 3600 seconds apart, matching the existing projection's consecutive hourly expected-slot rule. Place a valid pair at the later component source-valid time; missing values or greater skew follow the partial-input policy. Do not carry one wind field forward to manufacture a pair.
- `CompassDirection.fromBearing` explicitly describes catalog bearing as a reported wind-from direction. Park has no established geographic orientation in the inspected scene contract; the approved scene mapping and the proposed speed calibration are stated in the Gate 1 decisions and in-scope motion contract above.
- Wind must enter through the selected semantic reading/composition boundary. Preserve each wind field's valid-time/support state; do not add UI display facts to the renderer or read provider/catalog state in the draw function.

### Acceptance criteria

1. At source-supported points with both speed and direction, cloud drift follows the owner-approved wind-from to Park-axis convention and bounded speed mapping. Valid calm, partially missing, wholly unknown, and unsupported cases follow the approved explicit policies.
2. Selecting the same instant repeatedly, scrubbing in either direction, and leaving/re-entering Park produce identical cloud positions for the same active catalog and reading. Rate changes at consecutive points and fallback transitions at every supported gap preserve accumulated position; wraparound is continuous modulo one track width and leaves no visible gap for the existing tracks.
3. The integration does not multiply an instantaneous wind sample by absolute epoch time. One precomputation processes no more than the active window's supported wind expected points (O(N), where N is the finite expected-point count), adds no draw-pass source reads, and uses no wall-clock or render-frame timing.
4. Existing cloud role counts, role-to-art mapping, normalized placements, sizes, layer order, clip, selected-time ambient response, and other scene routes are unchanged. No precipitation, cloud-cover density, or weather mapping changes are introduced.
5. Focused installed evidence shows a supported directional example and a return/reverse-selection sequence with the same selected instant yielding the same result. Source-derived evidence records calm/unknown behavior, finite interval work, and unchanged geometry/role ownership.

### Verification proposed for Gate 1

- Inspect the canonical wind values, expected point support, source-valid-time propagation, selected scene composition, and Park draw boundary. Record the exact owning sources and confirm no renderer-side provider reads.
- After Gate 1 approval, build and install the debug app on the existing review device. Capture one source-supported directional wind state and a matched return/reverse sequence; record selected instants, source values, bearing convention, and visual track comparison. Include a fixed-input, source-derived calculation record at the active-window anchor, every supported-point rate transition, both sides of every gap/fallback transition, and every wrap crossing in the focused window. Show that accumulated unwrapped position is continuous at rate changes and wrapped positions agree modulo one track width. This is evidence from the approved algorithm and selected fixed inputs, not an automated test.
- Use source inspection and focused manual evidence for calm/partial/unknown fallback and finite computation bounds. Do not run automated tests absent separate explicit authorization. No broad accessibility, RTL, localization, or device matrix is included.
- At Gate 2, prepare behavior and UI/artwork boards from actual installed evidence and the implementation. The package must show direction mapping, supported/calm/unknown policy, repeated-time identity, and preserved role/clip/lighting boundaries.

### Evidence targets

- `.codex/test-artifacts/228-ox-atm4-wind-cloud-tracks/README.md`
- Installed captures and metadata for a supported directional state and the same selected instant after reverse navigation or Park re-entry.
- Source-derived records for the approved bearing and speed mapping, distinct calm/missing behavior, one-hour source-time pairing rule, anchored piecewise-constant point treatment, finite O(N) point work, continuous gap/rate transitions and wrap bounds, and unchanged roles, clipping, illumination, and timeline authority.
- `.codex/history/228-ox-atm4-wind-cloud-tracks.md` and archived plan after the cycle reaches its verified exit and approved documentation/publication gates.

### Gate 1 policy decisions

- **Park axis and bearing:** owner approved wind-from to wind-toward reversal, east as screen-right, horizontal-component-only movement, and 270° wind-from moving right / 90° moving left.
- **Speed calibration:** owner directed a gentle .06 scene-widths/hour horizontal cap. The proposed mapping is `min(speedKph, 50) / 50 * .06`, applies role multipliers .75, 1.0, and 1.25, multiplies by `-sin(windFromBearing)`, then clamps each result to ±.06. Supported wind replaces the old rates; this remains artistic motion, not physical cloud velocity.
- **Fallback:** owner approved zero drift for valid calm and the existing role-specific rates for partial, unknown, unsupported, stale-paired, and gapped intervals. Missing fields are not treated as calm.
- **Point history and continuity:** the motion model is anchored at the active catalog window start and integrates supported paired point readings as piecewise-constant rates over consecutive hourly expected slots. Gaps and unsupported pairs use the approved fallback, preserving accumulated position. If the active window has no supported wind points, the approved fallback applies throughout.

### Plan boundary

This FINAL plan incorporates the owner's Gate 1 policy decisions and received explicit Gate 1 approval before implementation. Gate 2 documentation was approved by the owner after implementation and verification. Approval does not authorize automated tests; they remain excluded absent separate explicit authorization. The published implementation commit was verified on origin/main; cycle tracking was reconciled on 2026-12-22 at the owner’s direction.
