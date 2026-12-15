# Cycle plan — 203-ox132-sun-stage-visuals

State: CLOSED
Plan maturity: FINAL
Cycle ID: `203-ox132-sun-stage-visuals`
Roadmap items: OX-132
Objective: Define and implement selected-time Sun-stage artwork in Urban Park while preserving OX-131 solar semantics.

## Cycle roster and board approvals

This revised final roster preserves OX-132 as the sole active slice and its resolved OX-131 dependency. After the user selected Option 3, the revised behavior and UI artwork package was displayed for review. The revised package was displayed; after the 60-second review window, the owner explicitly approved both revised boards. Refreshed file fingerprints are recorded in the roster.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "203-ox132-sun-stage-visuals",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-132",
      "depends_on": [
        "OX-131"
      ],
      "status": "DONE",
      "exit": "Product-owner-approved revised behavior and UI artwork boards define six selected-time sky-tint treatments, layer order, transition rules, and preserved OX-131 semantics. Focused checks show that sky tint follows the selected instant without wall-clock drift; the six sky treatments remain distinguishable while scrubbing; and missing or invalid events preserve OX-131 unavailable behavior. Disk visibility is not required: the Sun remains at OX-131 path coordinates and behind MIDDLEGROUND/FOREGROUND, and buildings may fully occlude it. Installed Pixel 3 XL captures show blue hour, dawn, sunrise, midday, evening, and sunset sky tints in Urban Park, with readable forecast facts and no change to selected-time or timeline interactions. Static presentation retains the same selected-time scene meaning.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-132-sun-stage-visuals/behavior.dot",
          "approved": true,
          "artifacts": [
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/behavior.dot",
              "sha256": "60483ebe0f77bd2bf3594bf2839f1169a9ddade79c58a8d3f754ae94c20faf50"
            },
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/behavior.svg",
              "sha256": "5a57a596b94eca7217fffc9236eafc9680c5eb551f0e739aed9ebc1280f12792"
            },
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/behavior.png",
              "sha256": "70d7a34d95db174891bfb60093bece87a46d4e2d3e1438a1f5713d2c2cf4556f"
            },
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/behavior-contract.md",
              "sha256": "1290a4cca236bad900709ff40ec1945371e1f162fb6d6eddf1404b8d03417731"
            }
          ],
          "approved_by": "Product owner",
          "approved_on": "2026-12-09"
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg",
          "approved": true,
          "artifacts": [
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg",
              "sha256": "45550e9daba9b2f0702b4a2dbdad29bf4e80efc51c96cfab5cefdc598edf65b0"
            },
            {
              "path": ".codex/concepts/OX-132-sun-stage-visuals/ui-artwork.png",
              "sha256": "e7acc379be7eeffa29b4ceab31ff02668c51bd9554de8d060163109ad9000b69"
            }
          ],
          "approved_by": "Product owner",
          "approved_on": "2026-12-09"
        }
      },
      "outcome": "Implemented selected-time sky-tint stages in Urban Park, preserved the BACKGROUND → SUN → MIDDLEGROUND → FOREGROUND order and OX-131 path, and verified six installed states plus direct timeline scrubbing. Disk visibility is not required; no disk appeared in front of buildings.",
      "evidence": [
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/README.md",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/blue-hour.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/dawn.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/sunrise.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/midday.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/evening.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/sunset.png",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/scrub-transition.xml",
        ".codex/test-artifacts/203-ox132-sun-stage-visuals/scrub-evening.xml"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-09",
    "summary": "OX-132 is complete. The owner selected Option 3 and explicitly approved the revised behavior and UI boards. Urban Park stage identity now uses selected-time sky tints alone; the Sun remains on the OX-131 path in the owner-directed BACKGROUND → SUN → MIDDLEGROUND → FOREGROUND order. The disk may be fully occluded and is not a visible-stage acceptance requirement. Six Pixel 3 XL stage captures and direct timeline scrub evidence are preserved.",
    "verification": [
      "python scripts/dev.py workflow — passed.",
      "./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.SunVisualStageProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' — passed; focused slice tests only.",
      "python scripts/dev.py build — passed.",
      "python scripts/dev.py run --serial 8AKY0M32X — passed; APK installed and launched.",
      "Installed Pixel 3 XL screenshots show blue hour, dawn, sunrise, midday, evening, and sunset sky tints; direct timeline swipes changed selected time across stages.",
      "git diff --check — passed.",
      "No system-wide tests, RTL, TalkBack, broad accessibility, or environment matrices were run."
    ],
    "evidence_directory": ".codex/test-artifacts/203-ox132-sun-stage-visuals/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "203-ox132-sun-stage-visuals",
  "slice_ids": [
    "OX-132"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-132-sun-stage-visuals/behavior.dot",
    ".codex/concepts/OX-132-sun-stage-visuals/behavior.svg",
    ".codex/concepts/OX-132-sun-stage-visuals/behavior.png",
    ".codex/concepts/OX-132-sun-stage-visuals/behavior-contract.md",
    ".codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg",
    ".codex/concepts/OX-132-sun-stage-visuals/ui-artwork.png"
  ],
  "completed_gates": [
    "OX-132 revised behavior and UI artwork board packages reapproved by product owner",
    "OX-132 exit met; system-wide tests not run."
  ],
  "decisions": [
    "Owner explicitly approved both revised boards on 2026-12-09 after the timeout fallback."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Product owner approved the complete OX-132 behavior and UI artwork board packages on 2026-12-09; per-file SHA-256 fingerprints recorded in the OX-132 roster entry.",
    "Completed the bounded OX-132 FINAL plan from both approved board packages, the exact roadmap exit, and the OX-131 dependency contract. Updated the OX-132 roadmap board record to approved.",
    "Reviewed all recorded board fingerprints against the files; every fingerprint matches. Clarified the pre-approval proposal labels and preserved separate authorization for adding or running focused tests.",
    "Activated OX-132 for execution.",
    "Revised OX-132 behavior contract, behavior board, and six-state UI artwork to reflect Option 3; prior board approval reopened because the approved input changed.",
    "Revised behavior and UI artwork package reviewed on screen and explicitly approved by the product owner; refreshed approval fingerprints recorded for OX-132.",
    "Recorded behavior board approval for OX-132.",
    "Recorded ui_artwork board approval for OX-132.",
    "Closed slice OX-132 as DONE.",
    "Completed OX-132 with six installed selected-time stages, approved Option 3 behavior, and scoped timeline scrubbing evidence.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/friday-7am-now.png; .codex/test-artifacts/203-ox132-sun-stage-visuals/friday-midday-layer3.png; .codex/test-artifacts/203-ox132-sun-stage-visuals/midday.png (raised pass showed disk in front of tower)",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/README.md",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/blue-hour.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/dawn.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/sunrise.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/midday.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/evening.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/sunset.png",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/scrub-transition.xml",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/scrub-evening.xml",
    ".codex/history/203-ox132-sun-stage-visuals.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/203-ox132-sun-stage-visuals.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/203-ox132-sun-stage-visuals/README.md"
  ],
  "next_action": "Inspect final diff and verification records, then archive the completed OX-132 cycle."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Readiness and authority

- OX-132 is the sole `NEXT` slice. OX-131 is `DONE`; its approved contract and installed evidence are archived in Cycle 202. The connected Pixel 3 XL (`8AKY0M32X`) was present during planning; recheck device authorization at execution.
- The owner selected Option 3 on 2026-12-09. The revised package was displayed for review; the owner explicitly approved both revised packages after the displayed review; fresh fingerprints are recorded.
- Revised behavior and UI artwork packages are approved as shown in their 2026-12-09 displayed review; the package fingerprints recorded in the roster correspond to the revised files.
- `docs/ROADMAP.md` defines the OX-132 scope, observable exit, installed states, and verification target. `docs/ROADMAP_SPECIFICATION.md` and `docs/UI_DEVELOPMENT_WORKFLOW.md` require scoped focused checks and installed visual evidence, while excluding broad system matrices from this design slice.
- OX-131 remains the controlling dependency for selected-time authority, canonical location and solar reading, phase classification, event selection, Sun path, visibility interval, and unavailable behavior.

## Approved boards and constraints

- Revised behavior board package: `.codex/concepts/OX-132-sun-stage-visuals/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. It governs six selected-time sky tints, stage ranges, transitions, unavailable behavior, fixed layer order, and preserved OX-131 boundaries.
- Revised UI artwork package: `.codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg` and `.png`. It shows six sky-tint states with buildings occluding the Sun disk. The exploration is design input, not installed acceptance evidence.
- Owner-approved proposal: outside the event interval, pre-sunrise Blue Hour uses geometric elevation `[−12°, −6°)` and Dawn uses `[−6°, 0°]`; post-sunset Blue Hour uses `[−12°, 0°)`. Inside the interval, normalized progress `u = (selectedInstant − sunrise) / (sunset − sunrise)` maps Sunrise `[0, .15)`, Midday `[.15, .70)`, Evening `[.70, .90)`, and Sunset `[.90, 1]`.
- Cross-fade neighboring in-interval sky tints linearly in 4%-wide daylight-progress bands centered at `.15`, `.70`, and `.90`. Disk visibility is not required and does not define stage acceptance.
- The supplied disk/glow assets are not part of the visible stage acceptance after Option 3. Their colors remain illustrative scene art, not atmospheric observations or forecast facts.

## Scope

- Implement pure presentation selection for the approved visual stages using only the existing selected `Instant`, OX-131 solar elevation/phase, and supplied valid sunrise/sunset pair. Keep stage selection deterministic for a selected reading; wall-clock time never drives the artwork.
- Composite selected-time sky tint on Urban Park's base sky within the BACKGROUND pass, after its sky image and before the SUN pass. Do not rely on disk/glow visibility for stage distinction.
- Keep the Sun pass between BACKGROUND and MIDDLEGROUND and on the existing OX-131 path. Preserve exact supplied event endpoint positions; building occlusion is accepted.
- Keep the six treatments distinguishable at their approved stage interiors and make the approved cross-fades stable during direct scrubbing.
- When events are missing or invalid, preserve OX-131 `UNAVAILABLE` behavior, with no inferred event/path and no OX-132 stage selection.
- Preserve location, selected-time, solar-position and phase semantics; lunar/weather art, other themes, forecast facts, labels, controls, and timeline behavior.
- In the installed Urban Park states, retain readable forecast facts and the same selected time before and after scrubbing. Static presentation must carry the same selected-time scene meaning.

## Exclusions

No provider or schema fields, new solar inputs, inferred/shifted event times, solar phase changes, path changes, new labels or controls, general atmosphere redesign, non-Urban-Park theme changes, weather or Moon art changes, timeline behavior changes, meteorological color claims, or broad RTL/TalkBack/accessibility/system/environment matrix. Do not alter the supplied draft assets or expand this slice into a general asset pipeline.

## Functional invariants

- The selected absolute `Instant` remains authoritative; zoom, render cadence, and wall-clock time cannot change stage choice or selected time.
- OX-131's local-date event pair and path remain unchanged. OX-132 does not add a visible-disk acceptance criterion.
- OX-131's `DAY`, `DAWN`, `DUSK`, `NIGHT`, and `UNAVAILABLE` results are unchanged. OX-132 stage thresholds are visual-only.
- Missing or invalid event pairs retain OX-131's unavailable/no-inferred-Sun behavior.
- Scene illustration does not replace supplied weather facts or assert atmospheric observation/forecast. Text facts stay readable in all approved states.
- Changes remain in Urban Park's Sun cue and nearby sky; other scene/theme and timeline behavior remain unchanged.

## Implementation and acceptance sequence

1. At activation, recheck workflow, full working tree/diff, approved-board fingerprints, OX-131 dependency, and connected Pixel device. Inspect only the owning presentation and UI paths needed to wire the stage selection and supplied assets; keep stage decisions in presentation and rendering in UI.
2. Implement the approved pure selected-time stage choice and interpolation/compositing rules. Do not add provider inputs or change OX-131 event/path/phase calculations.
3. The user authorized slice-focused tests and prohibited system-wide tests. Run focused checks for all six stage choices and exact boundaries; interpolation continuity and selected-Instant determinism without wall-clock drift; selected-time tint transitions and preserved OX-131 path behavior; missing/invalid event fallback; and unchanged OX-131 path/phase meanings. Do not add or run broad system or accessibility matrices.
4. Run `python scripts/dev.py build`. Confirm the connected Pixel 3 XL is authorized, install/run the debug app, and capture actual Urban Park states for Blue Hour, Dawn, Sunrise, Midday, Evening, and Sunset. Directly scrub across the Sun-stage tint transitions and inspect selected-time continuity, state distinction and sky-tint changes, and readable forecast facts. Static presentation retains the same selected-time result.
5. Save actual command results, focused check results, observations, and installed captures under `.codex/test-artifacts/203-ox132-sun-stage-visuals/`. Run `git diff --check` and inspect the complete diff before closeout. Mark unreachably missing/invalid event installed states as NOT RUN with reason; focused checks still cover the OX-131 fallback.

## Planned verification (not run during planning)

- `python scripts/dev.py workflow`
- Focused unit tests for the stage boundaries, transition blend, selected-time determinism and tint transitions, preserved OX-131 path/phase, and missing/invalid events, only if separately authorized by the user. Add and run only the focused checks that establish the OX-132 exit; otherwise leave them not run and do not claim their acceptance evidence. No broad suite or system matrix.
- `python scripts/dev.py build`
- `python scripts/dev.py run --serial 8AKY0M32X` after reconfirming the device.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/203-ox132-sun-stage-visuals/<state>.png` for the six approved states, plus direct installed timeline-scrub inspection across appearance boundaries.
- `git diff --check`

## Evidence targets

- `.codex/test-artifacts/203-ox132-sun-stage-visuals/README.md` with actual command results, focused check summary, installed observations, and any limitations.
- Actual installed captures: `blue-hour.png`, `dawn.png`, `sunrise.png`, `midday.png`, `evening.png`, and `sunset.png` under that evidence directory.
- Cycle closeout: `.codex/history/203-ox132-sun-stage-visuals.md`; archived plan: `.codex/history/plans/203-ox132-sun-stage-visuals.md`.

These are target paths until captures and reports are actually produced.

## Risks and limits

- Stage ranges and blend rules are scene-art decisions approved in the boards; implementation must not reinterpret them as solar phases or claims about atmospheric conditions.
- Sky-tint strength may need adjustment to keep all stage differences visible without covering forecast facts. Any adjustment must remain within the approved nearby-sky boundary.
- Device availability can change; reconfirm Pixel 3 XL authorization before installed review. Build or board display alone cannot establish the visual exit.
- OX-131's available route did not expose missing-event data for installed review. Retain focused checks for the unavailable branch and record an installed state as NOT RUN if no route can present it.
