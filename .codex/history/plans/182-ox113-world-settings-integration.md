# Cycle plan — 182-ox113-world-settings-integration

State: CLOSED
Plan maturity: FINAL
Cycle ID: `182-ox113-world-settings-integration`
Roadmap items: OX-113
Objective: Integrate release-visible world selection into Settings and remove the separate World control while preserving current selection behavior.

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "182-ox113-world-settings-integration",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-113",
      "depends_on": [
        "OX-33",
        "OX-69"
      ],
      "status": "DONE",
      "exit": "The forecast surface opens Settings from its gear and has no separate World control. Settings presents each release-visible choice once—Living Urban Park, Urban Park, First City, and Minimal Open Landscape—with a clear active state; selection changes to the matching scene through existing behavior and returning retains the selected world and current forecast context. Debug builds show Olive Pack and Baseline Proof in a BuildConfig.DEBUG-gated Development worlds section; selecting each uses its existing path, updates the same active marker, and displays its matching scene. Source inspection confirms the debug gate and preserved selection callbacks. Existing installed-theme availability and compatibility statuses remain intact. Installed evidence captures the forecast entry point and Settings list, separate First City and Minimal Open Landscape selection/Back loops with unchanged selected location, weather catalog, selected instant, and timeline scale, plus the debug-only rows and active states.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-113-world-settings-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-28",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-113-world-settings-behavior-board.dot",
              "sha256": "a20a1cd673246b1b834a1fee39b627ff42c41335fb5756bd4b3a86d165d65965"
            },
            {
              "path": ".codex/concepts/OX-113-world-settings-behavior-board.svg",
              "sha256": "c3024a55e4b37da0f2338732d8bbf278c8cb7323ef53d93aca43fc16857cafc5"
            },
            {
              "path": ".codex/concepts/OX-113-world-settings-behavior-board.png",
              "sha256": "72167c5bf4413d9162e90ffe5d7dfcb96d3289f079980caa042359ce0ab7fae6"
            },
            {
              "path": ".codex/concepts/OX-113-world-settings-behavior-board.md",
              "sha256": "6137d73ef8c61a0df1f0143eb54fc902cc7aa772f4281945049637255e37aa05"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-113-world-settings-ui-artwork-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-28",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-113-world-settings-ui-artwork-board.svg",
              "sha256": "cb82510e07072c21a2534a53b3122f8bf937b79a4925c0fa1847173b51bf5a17"
            },
            {
              "path": ".codex/concepts/OX-113-world-settings-ui-artwork-board.png",
              "sha256": "d0bba2760ba054ec885dace05ac52446bc6690637e21ac296a72dcdeb8dc29fe"
            },
            {
              "path": ".codex/concepts/OX-113-world-settings-ui-artwork-board.md",
              "sha256": "f27e3c395bb207e915a4514c2cd9edaf0a8041299ca7f214e79c9db12a281148"
            }
          ]
        }
      },
      "outcome": "Implemented the approved Settings-only world selector, preserved catalog/theme paths, and passed all scoped release-visible and debug-world installed loops with unchanged forecast context.",
      "evidence": [
        ".codex/test-artifacts/182-ox113-world-settings-integration/README.md",
        ".codex/test-artifacts/182-ox113-world-settings-integration/acceptance.md",
        ".codex/test-artifacts/182-ox113-world-settings-integration/02-forecast-ready.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/03-settings-list.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/05-first-city-forecast-return.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/08-open-landscape-forecast-return.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/09-settings-development-worlds.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/11-olive-pack-forecast-return.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/14-baseline-proof-forecast-return.png",
        ".codex/test-artifacts/182-ox113-world-settings-integration/source-wiring-inspection.txt"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-28",
    "summary": "Implemented the approved OX-113 Settings-only world selector. Settings contains the four release-visible worlds once each, removes the separate World control from the forecast surface, and retains installed-theme status rows. In the debug build, Olive Pack and Baseline Proof are gated under Development worlds and follow their existing selection paths. The Pixel 3 XL installed checks verified active states, matching scenes, and retained forecast context for both release-visible choices and both debug-only choices. OX-113 is complete; automated tests were not authorized and were not run.",
    "verification": [
      "python scripts/dev.py workflow — passed at CLOSEOUT.",
      "python scripts/dev.py contract — passed: isolation and architecture guards.",
      "python scripts/dev.py build — passed: :app:assembleDebug; BUILD SUCCESSFUL.",
      "python scripts/dev.py run --serial 8AKY0M32X — debug build installed and MainActivity launched.",
      "Pixel 3 XL / Android 12 API 31 installed UI acceptance — First City, Minimal Open Landscape, Olive Pack, and Baseline Proof active states and forecast-return scenes captured; Chicago forecast, selected instant 1:22:10 PM CST, and daily timeline retained.",
      "Source wiring inspection — BuildConfig.DEBUG gates, existing catalog selection callback, installed-theme persistence callbacks, and Olive Pack loader confirmed.",
      "git diff --check — passed.",
      "Automated tests — not added or run; plan did not authorize tests."
    ],
    "evidence_directory": ".codex/test-artifacts/182-ox113-world-settings-integration/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "182-ox113-world-settings-integration",
  "slice_ids": [
    "OX-113"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-113-world-settings-behavior-board.dot",
    ".codex/concepts/OX-113-world-settings-behavior-board.svg",
    ".codex/concepts/OX-113-world-settings-behavior-board.png",
    ".codex/concepts/OX-113-world-settings-behavior-board.md",
    ".codex/concepts/OX-113-world-settings-ui-artwork-board.svg",
    ".codex/concepts/OX-113-world-settings-ui-artwork-board.png",
    ".codex/concepts/OX-113-world-settings-ui-artwork-board.md"
  ],
  "completed_gates": [
    "OX-113 is the sole owner-selected NEXT slice; no unrelated outcome is grouped into this cycle.",
    "The objective-specific behavior and UI artwork boards were displayed and approved by the product owner on 2026-11-28.",
    "OX-113_behavior_board_approved",
    "OX-113_ui_artwork_board_approved",
    "OX-113_full_plan_review_complete",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-113_exit_met",
    "OX-113_closeout_verification_complete"
  ],
  "decisions": [
    "The owner selected Settings as the natural home for world selection; retain its gear and remove the separate World control.",
    "Keep the existing Living Urban Park and Urban Park catalog rows, add First City and Minimal Open Landscape, and preserve debug-only visibility behind its current gate.",
    "The product owner approved both OX-113 board packages on 2026-11-28 with no additional constraints.",
    "Resolve the OX-113 evidence ambiguity with two independent Settings → select → Back → verify forecast loops, one for First City and one for Minimal Open Landscape. Repository basis: the approved behavior board (.codex/concepts/OX-113-world-settings-behavior-board.dot and .md) routes each selected choice through active-state feedback and Back; CatalogSettingsScreen exposes Back while selection updates in place; the OX-113 roadmap exit requires both new choices and return to forecast. Record forecast context before each Settings entry and verify the same selected location, catalog, selected instant, and timeline scale after that loop's Back return, alongside the matching scene. This clarifies the existing exit without changing scope.",
    "Specify a focused execution-time source/diff inspection of CatalogTimeLabScreen.kt and CatalogSettingsScreen.kt: confirm the BuildConfig.DEBUG visibility gates for debug-only worlds and proof packs, the Settings row → onSelectTheme → selectCatalogTheme connection, and existing onInstalledThemeSelectionChanged updates. Repository basis: the board requires debug-only visibility and reuse of selection callbacks; current source contains these gates and callback paths. Keep this inspection limited to these two files and checks.",
    "OX-113 behavior board approval refreshed on 2026-11-28.",
    "OX-113 ui_artwork board approval refreshed on 2026-11-28.",
    "The owner approved moving First City · Olive pack and First City · Baseline proof into a clearly labeled Development worlds section in Settings, visible only when BuildConfig.DEBUG is true; preserve their existing CatalogWorldChoice paths and the Olive Pack loader.",
    "The revised behavior and UI artwork board packages were displayed and approved by the product owner on 2026-11-28; refreshed fingerprints are recorded separately on OX-113.",
    "The plan and roadmap exit now include the gated debug-only Settings rows, their existing selection paths, active states, and matching scenes. The user execute-plan request authorizes the plan's workflow, contract, build, and installed checks; automated tests remain unauthorized."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Added an observable verification path to each OX-113 implementation step during full plan review.",
    "Clarified the OX-113 exit, installed states, and evidence sequence to require a separate Settings → select → Back → verify forecast loop for each added world.",
    "Specified a focused code inspection for the existing debug visibility gates and Settings selection callback wiring; no scope or verification authorization changed.",
    "Recorded behavior board approval for OX-113.",
    "Recorded ui_artwork board approval for OX-113.",
    "Updated and displayed the OX-113 behavior and UI artwork boards with the approved debug-only Development worlds section.",
    "Refreshed OX-113 board approvals and fingerprints, updated the plan and roadmap exit, and re-reviewed their scope relationship.",
    "Activated OX-113 for execution.",
    "Closed slice OX-113 as DONE.",
    "Completed OX-113's release-visible and debug-only installed acceptance and saved the exact verification/evidence under the cycle artifact directory.",
    "Updated the OX-113 roadmap outcome and verified the final plan, board fingerprints, and scope against the accepted package.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/182-ox113-world-settings-integration/README.md",
    ".codex/test-artifacts/182-ox113-world-settings-integration/acceptance.md",
    ".codex/test-artifacts/182-ox113-world-settings-integration/02-forecast-ready.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/03-settings-list.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/05-first-city-forecast-return.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/08-open-landscape-forecast-return.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/09-settings-development-worlds.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/11-olive-pack-forecast-return.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/14-baseline-proof-forecast-return.png",
    ".codex/test-artifacts/182-ox113-world-settings-integration/source-wiring-inspection.txt",
    ".codex/test-artifacts/182-ox113-world-settings-integration/focused-controls-hierarchy.txt",
    ".codex/test-artifacts/182-ox113-world-settings-integration/diff-check.log",
    ".codex/history/182-ox113-world-settings-integration.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".agents/skills/oxygen-execute-plan/SKILL.md",
    ".codex/plans/182-ox113-world-settings-integration.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogSettingsScreen.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt",
    ".codex/test-artifacts/182-ox113-world-settings-integration/README.md",
    ".codex/test-artifacts/182-ox113-world-settings-integration/acceptance.md",
    ".codex/test-artifacts/182-ox113-world-settings-integration/source-wiring-inspection.txt",
    ".codex/test-artifacts/182-ox113-world-settings-integration/diff-check.log",
    ".codex/test-artifacts/182-ox113-world-settings-integration/workflow-pre-close.log",
    ".codex/test-artifacts/182-ox113-world-settings-integration/contract-closeout.log",
    ".codex/test-artifacts/182-ox113-world-settings-integration/build-closeout.log"
  ],
  "next_action": "Inspect the closeout evidence and final diff, then archive the completed plan and cycle record; leave the current pointer IDLE."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

**Objective:** Make Settings the only forecast-surface entry point for world selection while preserving the existing choice, theme-loading, and catalog behavior.

**Scope:** Keep the Living Urban Park and Urban Park catalog rows; add First City and Minimal Open Landscape to the same Settings list; remove the separate World chip and chooser. Move the existing built-in debug-only worlds—First City · Olive pack and First City · Baseline proof—into a clearly labeled Development worlds section in Settings only when `BuildConfig.DEBUG` is true. Preserve their current `CatalogWorldChoice` paths, including the Olive Pack bundled loader, and clear the installed-theme key when selecting either. Keep the app-owned baseline proof-pack catalog row on its existing catalog status and selection path. Derive an active marker for catalog-backed, release-visible non-catalog, and debug-only worlds so exactly one selected choice is clear. Selecting a world displays that existing scene; scene rendering, forecast data, location, selected instant, timeline behavior, persistence rules, and unrelated Settings behavior stay unchanged.

**Exclusions:** No new world or theme; no scene rendering, forecast-data, location, time, or timeline changes; no persistence or data-format changes; no new pack-loading, download, or purchase behavior; no general preferences beyond this world list.

**Dependencies:** OX-33 is DONE and supplies the catalog-backed Settings screen. OX-69 is DONE and supplies the existing Settings theme-selection path through the hot-swap behavior. Both appear in `docs/ROADMAP.md`; no dependency remains unresolved.

**Approved board package:** The product owner approved the original OX-113 board packages on 2026-11-28. The owner then approved moving the debug-only built-in worlds into a gated Development worlds section in Settings. The revised behavior and UI artwork packages were displayed and approved on 2026-11-28; their paths and SHA-256 fingerprints are recorded in the OX-113 roster manifest. The behavior board governs the single Settings entry point, release-visible choices, debug-only section and `BuildConfig.DEBUG` gate, reuse of selection paths, active-state feedback, and preservation of current forecast context. The UI artwork board governs removal of the World chip, retention of the Settings gear, the four release-visible choices, debug-only section, active-row treatment, and continuity of installed-theme status rows. The boards guide implementation; they do not replace installed acceptance evidence.

**Invariants:** `CatalogWorldChoice` continues to own the committed world. Reuse current theme loading, installed compatible-theme selection, persistence callbacks, and clearing of the installed-theme key when selecting a non-installed world. Preserve the catalog as the source of installed-theme availability and compatibility status. Unsupported, incompatible, or disabled entries do not become selectable through this change. Preserve the selected location, catalog, selected instant, timeline scale, and forecast context when a choice is made and Back returns to the forecast.

**Informed estimate:** Four focused implementation steps after board approval: (1) add First City and Minimal Open Landscape to the Settings list without duplicating Living Urban Park or Urban Park, while carrying over the existing debug-only choices behind their gates; (2) route these choices through the existing world-selection/loading paths and show one active marker for the committed selection; (3) remove the separate forecast World chip/dialog while retaining the gear and installed-theme rows/statuses; (4) run the planned build/contract checks and focused installed choice/return checks, record evidence, and close out. This estimate follows the current boundaries in `CatalogTimeLabScreen.kt` and `CatalogSettingsScreen.kt`; it excludes the completed board/review gates and newly discovered work.

**Visual objective:** Keep the forecast scene and timeline unchanged, retain the Settings gear as the only world-selection entry point, and list all four release-visible worlds in Settings with one clear active marker. In debug builds, show Olive Pack and Baseline Proof in a clearly labeled Development worlds section with the same active-row treatment. Preserve installed-theme status rows and their current visual treatment; keep the debug-only rows behind `BuildConfig.DEBUG`.

**In-scope installed states:** (1) forecast surface with the Settings gear and no World control; (2) Settings list showing each release-visible choice once and the current active choice; (3) Settings with First City selected and its active marker visible; (4) return to the forecast after selecting First City, verifying its matching scene and the same selected location, catalog, selected instant, and timeline scale recorded before entering Settings; (5) re-enter Settings and select Minimal Open Landscape, verifying its active marker; (6) return to the forecast after selecting Minimal Open Landscape, verifying its matching scene and the same selected location, catalog, selected instant, and timeline scale recorded before that Settings entry; (7) in the debug build, inspect the Development worlds section and separately select Olive Pack and Baseline Proof, verifying each active marker and matching scene through its existing path. Capture the debug-only rows and active states; source inspection confirms the `BuildConfig.DEBUG` gate. Evidence is limited to these states and interactions.

**Proposed implementation and verification sequence:**

1. Extend the existing Settings list interface and row rendering to include the two current non-catalog release choices. Keep the Living Urban Park and Urban Park catalog entries as their sole rows, and retain debug-only variants under the same build gate. Verify the installed list presents the four release-visible choices once and retains the catalog status rows.
2. Route First City and Minimal Open Landscape through the current `CatalogWorldChoice` path, including current installed-theme clearing behavior. Keep existing async world/theme loading, installed-theme selection, active/status behavior, and persistence callbacks. Update active state so non-catalog built-in worlds are represented correctly. Verify each selection moves the active marker and displays its matching scene after its own Back return to the forecast.
3. Remove the forecast-surface World control and its dialog. Keep the Settings gear, existing Settings back behavior, and forecast content behavior unchanged. Verify the forecast exposes the gear without the World control and Back returns with the selected world and forecast context intact.
4. When OX-113 is activated for execution, inspect the focused selection wiring in `CatalogTimeLabScreen.kt` and `CatalogSettingsScreen.kt`: confirm `BuildConfig.DEBUG` gates the built-in Development worlds and debug proof-pack selection, Settings row clicks still flow through `onSelectTheme` to the existing `selectCatalogTheme` handler, and existing `onInstalledThemeSelectionChanged` updates remain on bundled and installed-theme selection paths. Keep this source/diff inspection limited to these gates and callback connections. Then run `python scripts/dev.py workflow`, `python scripts/dev.py contract`, and `python scripts/dev.py build`. Install the planned debug build and capture the forecast entry point, Settings list, and debug-only section. Independently complete two release-visible loops: record the forecast context; select First City in Settings, inspect its Active marker, tap Back, then verify/capture the matching scene and same context; record context again; select Minimal Open Landscape, inspect its Active marker, tap Back, then verify/capture its matching scene and same context. In the debug build, separately select Olive Pack and Baseline Proof from the Development worlds section, verify each Active marker and matching scene, then tap Back and record the forecast context. Capture a focused hierarchy for the changed controls. Save actual evidence under `.codex/test-artifacts/182-ox113-world-settings-integration/`.

**Verification authorization:** The user's 2026-11-28 execute-plan request authorizes activation, implementation, `workflow`, `contract`, `build`, and the installed checks specified above. Automated tests are not authorized and must not be added or run. No broad RTL, TalkBack, or device/system matrix is in scope. Record device/build and any not-run state; do not claim acceptance beyond the approved installed states.

**Compatibility and documentation:** No migration, persisted schema, renderer API, or module dependency change is planned. Keep current BuildConfig debug visibility and app-managed theme catalog semantics. Update the roadmap outcome and `.codex/history/182-ox113-world-settings-integration.md` with exact verification results, evidence links, and limitations during closeout.

**Evidence target:** `.codex/test-artifacts/182-ox113-world-settings-integration/` for build/contract logs, installed screenshots, focused hierarchy, and scoped interaction notes; `.codex/history/182-ox113-world-settings-integration.md` for cycle outcome and exact verification.

**Risks and bounded limits:** The current Settings screen derives active state from installed-theme IDs and the Living Urban Park flag, while First City and Open Landscape are `CatalogWorld` values. Combine those states without duplicating the catalog-backed rows or changing catalog status semantics. Installed acceptance is limited to the approved Settings/world-selection states and the chosen device/build; it is not app-wide accessibility or system acceptance.
