# Cycle plan — 202-ox131-solar-position

State: CLOSED
Plan maturity: FINAL
Cycle ID: `202-ox131-solar-position`
Roadmap items: OX-131
Objective: Use location-aware solar position and civil twilight in the selected-time scene.

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "202-ox131-solar-position",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-131",
      "depends_on": [
        "WX.20",
        "SG.9"
      ],
      "status": "DONE",
      "exit": "Focused reference checks match the documented NREL SPA azimuth and un-refracted geometric elevation with explicit UTC/UT1/TT and ΔT conventions; a separate check reproduces the published apparent elevation using the example atmosphere. Focused scene checks prove the selected reading preserves canonical coordinates and selected Instant, chooses event anchors by local date across a DST boundary, uses supplied sunrise/sunset instants as exact path endpoints, classifies DAY/DAWN/DUSK/NIGHT at the approved −6° rules, and retains unavailable/no-inferred-event behavior for missing or invalid event pairs. Installed Pixel 3 XL evidence shows the approved selected-location Sun mapping at dawn, midday, and dusk, preserves night, and retains selected-time and readable forecast facts. The debug/main installed routes do not provide a catalog with missing solar events, so that appearance is not installed-verified; focused tests verify unavailable/no-Sun behavior. The product-owner-approved behavior and UI artwork packages and the recorded evidence are reviewable for this outcome.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-131-solar-position/behavior.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-09",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-131-solar-position/behavior.dot",
              "sha256": "3e047fa670ad42a35f4a9780f7a0063a5200f3092579a412eb6d66d1ff888e77"
            },
            {
              "path": ".codex/concepts/OX-131-solar-position/behavior.svg",
              "sha256": "33c77f7a7bfd6d8655758255c8888ec6d309c6ae87999286b36a90314ff9cd96"
            },
            {
              "path": ".codex/concepts/OX-131-solar-position/behavior.png",
              "sha256": "620efb84476d0058faba0ac27ebe758fd3487d2d38253f8b28059cb72ba583fe"
            },
            {
              "path": ".codex/concepts/OX-131-solar-position/behavior-contract.md",
              "sha256": "1576f065338eb8ec584165befbbb854eb6e2b7da6021f2e21508de593d7b9117"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-131-solar-position/ui-artwork.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-09",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-131-solar-position/ui-artwork.svg",
              "sha256": "11974eff2971c93fd46d23c49aeffb17655a6fce8aec9812171e551ce57125c4"
            },
            {
              "path": ".codex/concepts/OX-131-solar-position/ui-artwork.png",
              "sha256": "305e7189a56272c2625e8a9d932a0c0311f5d82cf716a94edad806b37b129db2"
            },
            {
              "path": ".codex/concepts/OX-131-solar-position/reference-input.png",
              "sha256": "5e4b11a0be13ad5bc1401f0bec6b304839835293236aed310fcdcdf51c0f1f61"
            }
          ]
        }
      },
      "outcome": "Completed approved OX-131 scope. The 18 focused tests passed, debug build succeeded, and Pixel 3 XL captures show selected-time dawn, clear midday/afternoon Sun, dusk, and night states. Missing-event appearance was not installed-verified because the available route exposes no such fixture; focused tests verify unavailable/no-inferred-Sun behavior.",
      "evidence": [
        ".codex/test-artifacts/202-ox131-solar-position/README.md",
        ".codex/test-artifacts/202-ox131-solar-position/focused-unit-tests.txt",
        ".codex/test-artifacts/202-ox131-solar-position/build.txt",
        ".codex/test-artifacts/202-ox131-solar-position/device-install-launch.txt",
        ".codex/test-artifacts/202-ox131-solar-position/dawn.png",
        ".codex/test-artifacts/202-ox131-solar-position/midday.png",
        ".codex/test-artifacts/202-ox131-solar-position/dusk.png",
        ".codex/test-artifacts/202-ox131-solar-position/night.png",
        "docs/reports/ox131-solar-position-experimental-closeout.md"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-09",
    "summary": "OX-131 completed the owner-approved location-aware solar position, event-anchored Sun path, and geometric civil-twilight scope. The owner-approved behavior and UI artwork boards remain fingerprinted in the archived plan. The missing-event appearance was not installed-verified because no route exposed a missing-solar-event fixture; focused tests verify unavailable/no-inferred-Sun behavior. Pixel evidence, scoped verification, and limitations are preserved under .codex/test-artifacts/202-ox131-solar-position/.",
    "verification": [
      "./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.SolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' — BUILD SUCCESSFUL; 18 tests, zero failures/errors.",
      "python scripts/dev.py build — BUILD SUCCESSFUL.",
      "python scripts/dev.py --serial 8AKY0M32X run — debug APK installed; MainActivity launched on Pixel 3 XL.",
      "python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/dawn.png screenshot — captured selected Friday 6:20 AM CST state.",
      "python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/midday.png screenshot — captured selected Friday 1:57 PM CST state.",
      "python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/dusk.png screenshot — captured selected Friday 4:44 PM CST state.",
      "python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/night.png screenshot — captured selected Friday 6:33 PM CST state.",
      "git diff --check — passed with no output.",
      "python scripts/dev.py workflow — passed in CLOSEOUT.",
      "Case-insensitive board scan for pending/proposed/approval — no matches."
    ],
    "evidence_directory": ".codex/test-artifacts/202-ox131-solar-position/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "202-ox131-solar-position",
  "slice_ids": [
    "OX-131"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-131-solar-position/behavior.dot",
    ".codex/concepts/OX-131-solar-position/behavior.svg",
    ".codex/concepts/OX-131-solar-position/behavior.png",
    ".codex/concepts/OX-131-solar-position/behavior-contract.md",
    ".codex/concepts/OX-131-solar-position/ui-artwork.svg",
    ".codex/concepts/OX-131-solar-position/ui-artwork.png",
    ".codex/concepts/OX-131-solar-position/reference-input.png"
  ],
  "completed_gates": [
    "final_diff_reviewed",
    "closeout_workflow_passed",
    "board_text_scan_clean"
  ],
  "decisions": [
    "Owner accepted the recommended reference resolution on 2026-12-09: retain geometric production elevation and phase rules; revise the NREL check to assert published azimuth and un-refracted geometric elevation, and separately verify the published apparent elevation with the report example atmosphere."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed the complete final diff, confirmed the unrelated pre-existing timeline edit was untouched, and passed diff, workflow, and board text checks.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/202-ox131-solar-position/workflow-closeout.txt",
    ".codex/test-artifacts/202-ox131-solar-position/board-text-scan.txt",
    ".codex/test-artifacts/202-ox131-solar-position/README.md",
    "docs/reports/ox131-solar-position-experimental-closeout.md",
    ".codex/test-artifacts/202-ox131-solar-position/dawn.png",
    ".codex/test-artifacts/202-ox131-solar-position/midday.png",
    ".codex/test-artifacts/202-ox131-solar-position/dusk.png",
    ".codex/test-artifacts/202-ox131-solar-position/night.png",
    ".codex/history/202-ox131-solar-position.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/202-ox131-solar-position.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/202-ox131-solar-position/README.md",
    ".codex/test-artifacts/202-ox131-solar-position/workflow-closeout.txt",
    ".codex/test-artifacts/202-ox131-solar-position/board-text-scan.txt",
    "scripts/codex_cycle.py"
  ],
  "next_action": "Close cycle 202, archive the final plan and verification record, then confirm the workflow pointer returns to IDLE."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### OX-131 — Use location-aware solar position and civil twilight

**Objective:** Use the active catalog location's canonical coordinates and absolute selected `Instant` to calculate typed geometric solar azimuth/elevation, use supplied local-date sunrise/sunset instants as exact horizontal path anchors, and replace fixed 45-minute dawn/dusk windows with geometric civil-twilight boundaries at −6°.

**Dependencies:** `WX.20` supplies the selected location-scoped catalog and selected-time context; `SG.9` supplies the typed shared scene reading. Both are DONE. No provider field or new data source is needed.

**Scope:**

- Add a pure NREL SPA-based model accepting validated canonical coordinates and a selected `Instant`; return normalized azimuth clockwise from true north and geometric elevation above/below the horizon. Document the UTC/UT1/TT and ΔT handling; atmospheric refraction does not alter the geometric elevation used for phase rules.
- Carry the canonical coordinates and selected-time solar position in the shared scene reading. Do not put astronomy in Compose or provider DTOs in presentation.
- Continue selecting sunrise/sunset records by the selected instant's `LocalDate` in the catalog IANA timezone. The timezone chooses event date and display; it does not shift the absolute instant or the SPA location/time calculation.
- With a complete valid sunrise/sunset pair, classify the half-open intervals using supplied events and the computed geometric elevation: before sunrise is DAWN when elevation is at least −6° and NIGHT below −6°; the supplied sunrise-to-sunset interval is DAY, including both exact supplied instants; after sunset is DUSK when elevation is at least −6° and NIGHT below −6°. Exactly −6° yields DAWN before sunrise or DUSK after sunset; only lower elevations yield NIGHT. The product owner approved these boundaries on 2026-12-09.
- Replace fixed elapsed-time phase segments with segments bounded by the geometric −6° transitions, so selecting an instant immediately around civil twilight changes phase at the approved elevation threshold.
- Map the supplied sunrise and sunset azimuths to the artwork's left and right endpoints. Normalize both azimuths to `[0°, 360°)`, unwrap the clockwise sweep across 0° as needed, and place in-interval positions along that sweep. Map geometric elevation linearly from the scene horizon toward the sky top and clamp to the artwork bounds. Exact supplied event instants produce exact horizontal endpoints.
- Preserve the existing Sun visibility interval: the Sun cue remains visible only on its supplied sunrise-to-sunset interval (subject to existing scene visibility rules). Dawn/dusk outside that interval use existing phase appearance with no Sun; night and lunar cue behavior remain unchanged.
- If either event is absent or the pair is invalid (`sunrise >= sunset`), keep the light phase unavailable and do not infer or synthesize an event or Sun path. The independent solar calculation may still be represented as typed data; it does not create a visible cue without valid event anchors.

**Implementation sequence:**

1. Add the pure SPA position model and its reference tests. Treat the selected `Instant` as UTC and approximate UT1 as UTC; use ΔT = 69.0 seconds for current app catalog dates and derive TT from UT1 + ΔT. The geometric reference test uses the published case's ΔT = 67 seconds and observer elevation = 1830.14 meters; assert its published azimuth and un-refracted geometric elevation. Separately pass the example atmosphere (820 hPa, 11°C) to verify the published apparent elevation. Catalog locations contain latitude/longitude only, so production uses zero meters observer elevation; calculate geometric elevation without atmospheric refraction. Do not add elevation data or an external elevation lookup.
2. Extend the semantic scene plan and reading with canonical coordinates and typed selected-time solar position. Keep daily event lookup keyed by the selected instant's local date. Derive DAY/DAWN/DUSK/NIGHT from the approved valid-event and geometric-elevation rules, and retain UNAVAILABLE for missing or invalid pairs.
3. Replace the fixed daytime sine arc with a pure presentation projection using sunrise/sunset azimuth anchors, clockwise wrap handling, and geometric elevation. Keep cue visibility and styling, rain suppression, lunar behavior, and the Compose rendering boundary unchanged.
4. Add the focused model, phase, local-date/DST, event-endpoint, missing-event, and azimuth-wrap checks. Build, install on the connected Pixel 3 XL, inspect the in-scope states, and save actual captures and command results under the cycle evidence directory.

**Invariants:**

- The selected `Instant` is authoritative and is never changed by zoom, projection, event selection, or solar calculation.
- Supplied sunrise/sunset remain the only visibility/path anchors; no event time is inferred or moved to match geometric zero elevation.
- Daylight arc is an authored scene projection, not a compass-bearing camera model. No unsupported solar or atmospheric claim is added.
- Existing cue size, color, rain suppression, lunar events, atmosphere, weather facts, theme composition, and timeline behavior remain unchanged except for typed solar position, the approved path mapping, and phase classification.
- No Blue Hour, atmospheric-color prediction, new provider field, UI control/label, theme redesign, or broad system acceptance is in scope.

**Authority basis:** `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` §5.2 and `docs/Oxygen_Scene_Engine_Refactor_Spec.md` §18 permit a location/date solar-position model while preserving supplied rise/set anchors and forbidding unsupported position claims; celestial paths remain illustrative and tied to supplied events. Cycle and evidence gates are in `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`.

**Approved board packages:**

- Behavior: `.codex/concepts/OX-131-solar-position/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. The package covers coordinate/Instant inputs, local-date event lookup, valid/missing/invalid event branches, exact event anchors, −6° phase thresholds, azimuth unwrapping, vertical mapping, selected-time invariance, and preservation boundaries. The product owner approved it on 2026-12-09; per-file SHA-256 fingerprints are stored in the OX-131 manifest.
- UI artwork: `.codex/concepts/OX-131-solar-position/ui-artwork.svg` and `.png`, with `.codex/concepts/OX-131-solar-position/reference-input.png` embedded by the artwork. The package shows the intended path over the Urban Park reference, event endpoints, elevation mapping, dawn/day/dusk/night appearance, and no-Sun-outside-event behavior without controls or compass labels. The product owner approved it on 2026-12-09; per-file SHA-256 fingerprints are stored in the OX-131 manifest.
- The board approval gates are complete. Final plan review passed and cycle 202 was activated before implementation; OX-131 execution and the recorded verification are complete.

**Authorized verification after activation:**

- Add and run focused unit tests for the NREL published SPA reference case and angle convention/time-scale handling; phase classification immediately above, exactly at, and below −6°; exact sunrise/sunset endpoints; local-date and DST event selection; missing/invalid events; and cue mapping across the 0° azimuth wrap. Proposed focused selectors: `SolarPositionTest`, `SemanticScenePlanSolarPositionTest`, and `FirstCityThemeSolarPathTest` under `app/src/test`.
- Run `python scripts/dev.py build`.
- Recheck the connected Pixel 3 XL serial `8AKY0M32X`. Install and exercise selected Urban Park dawn, midday, dusk, and night states by moving the selected time; capture actual states with `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/<state>.png`. Inspect missing-event behavior if an installed route can present it; otherwise report it as not installed-verified while retaining focused logic evidence.
- Run `git diff --check`, inspect the full final diff, and run `python scripts/dev.py workflow` during closeout. Do not add broad RTL, TalkBack, font-scale, or system/environment matrices to this design slice.

**Evidence:** `.codex/test-artifacts/202-ox131-solar-position/README.md` and actual installed captures; `.codex/history/202-ox131-solar-position.md`; archived plan `.codex/history/plans/202-ox131-solar-position.md`; retrospective report `docs/reports/ox131-solar-position-experimental-closeout.md`. Keep the original preimplementation composition reference unchanged at `.codex/test-artifacts/202-ox131-solar-panorama/OX-131/preimplementation-pixel-reference.png`.

**Owner decisions captured:** The owner selected an easterly-to-westerly azimuth sweep with elevation mapped from horizon to sky top, and approved DAY at exact supplied sunrise/sunset plus DAWN/DUSK at exactly −6° (NIGHT below) on 2026-12-09. On 2026-12-09, the owner also accepted the recommended NREL reference resolution: preserve geometric production elevation and phase rules, test the un-refracted result and published azimuth, and check the worked example's apparent elevation separately with its example atmosphere. These decisions are represented in the approved boards and cycle checkpoint and are fixed for this cycle.
