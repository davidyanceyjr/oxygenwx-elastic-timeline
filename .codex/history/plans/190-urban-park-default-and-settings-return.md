# Cycle plan — 190-urban-park-default-and-settings-return

State: CLOSED
Plan maturity: FINAL
Cycle ID: `190-urban-park-default-and-settings-return`
Roadmap items: OX-121
Objective: Make Urban Park the bundled free default and return to the forecast after theme selection

## Cycle roster and board approvals

This single-slice cycle follows OX-121 and its resolved dependencies OX-41, OX-33,
OX-69, and OX-99. The owner approved the complete behavior and UI artwork board
packages on 2026-12-01 after the reverse-order implementation and verification.
Their exact package fingerprints and approval details are recorded below.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "190-urban-park-default-and-settings-return",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-121",
      "depends_on": [
        "OX-41",
        "OX-33",
        "OX-69",
        "OX-99"
      ],
      "status": "DONE",
      "exit": "A cold launch shows Urban Park and Settings marks it as bundled free and active, with Living Urban Park available. Selecting either bundled park theme closes Settings and shows that theme on the forecast screen. The selection preserves the selected location, catalog, exact selected instant, and forecast facts without a catalog request. A successful app-owned theme commit also returns to the forecast; an uncommitted asynchronous selection leaves Settings open.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-121-urban-park-default-behavior-board.dot",
          "approved": true,
          "approved_by": "product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-121-urban-park-default-behavior-board.dot",
              "sha256": "3a0e0b9ed9587e497a53479c92036b11d3d3b9f134dd045bbbeb186be566cb82"
            },
            {
              "path": ".codex/concepts/OX-121-urban-park-default-behavior-board.svg",
              "sha256": "64192d890d28848a3d8266318264135bcdd93516f523f2273f26b63df2d644d9"
            },
            {
              "path": ".codex/concepts/OX-121-urban-park-default-behavior-board.png",
              "sha256": "cad9ed6868cc29568295be215de302e3c8bbd09943b5ba8b048041b676de3798"
            },
            {
              "path": ".codex/concepts/OX-121-urban-park-default-behavior-board.md",
              "sha256": "3c9a230cfb00575f6fee8ed5c1edbaaa7e4f76a4979d3295b000841624539b4d"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg",
          "approved": true,
          "approved_by": "product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg",
              "sha256": "9ce3c018ee528fce5f6998509f8ca54d8a59f7afa5f62b4de2b68638f21f36a6"
            },
            {
              "path": ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.png",
              "sha256": "917cb430240c5793a729373f5f107f509c536c52da7cd742b836cc4b2e1d2fde"
            },
            {
              "path": ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.md",
              "sha256": "ffd508cef25d77b86fc63fee6d1625d322ba808e98f9ccd94018387cdf85c3a6"
            }
          ]
        }
      },
      "outcome": "Urban Park is the bundled free default, Living Urban Park remains selectable, and successful theme selection returns to the forecast. Pixel 3 XL captures verify cold launch and both bundled selection returns; focused tests pass. Full suite has six unrelated failures, and app-owned selection was not exercised on-device.",
      "evidence": [
        ".codex/test-artifacts/190-urban-park-default-and-settings-return/README.md",
        ".codex/concepts/OX-121-urban-park-default-behavior-board.dot",
        ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-01",
    "summary": "OX-121 completed: Urban Park is now the bundled free/default theme, Living Urban Park remains selectable, and selecting a theme returns from Settings to the forecast after commit. Installed Pixel 3 XL captures verify cold launch and both bundled theme selections. The approved behavior and UI artwork board packages and exact verification limitations are archived with the cycle.",
    "verification": [
      "python scripts/dev.py workflow — passed at initial IDLE, BOARDS, and ACTIVE EXECUTE checkpoints.",
      "./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest' — BUILD SUCCESSFUL.",
      "python scripts/dev.py test — 266 tests completed; 6 failed, 2 skipped. Failures are in SimulatedCatalogSourceTest (3), DebugOx05AstronomySidecarTest, OpenMeteoCatalogMapperTest, and ScenePackResourceValidatorTest; details are in the evidence README.",
      "python scripts/dev.py run --serial 8AKY0M32X — debug build, install, and launch succeeded; installed interactions captured for both bundled themes and cold launch.",
      "git diff --check — passed."
    ],
    "evidence_directory": ".codex/test-artifacts/190-urban-park-default-and-settings-return/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "190-urban-park-default-and-settings-return",
  "slice_ids": [
    "OX-121"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-121-urban-park-default-behavior-board.dot",
    ".codex/concepts/OX-121-urban-park-default-behavior-board.svg",
    ".codex/concepts/OX-121-urban-park-default-behavior-board.png",
    ".codex/concepts/OX-121-urban-park-default-behavior-board.md",
    ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg",
    ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.png",
    ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.md"
  ],
  "completed_gates": [
    "OX-121_behavior_board_approved",
    "OX-121_ui_artwork_board_approved",
    "Final plan validation against both approved, fingerprinted board packages",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "Owner-approved scope makes Urban Park the bundled free/default and keeps Living Urban Park selectable.",
    "Experimental reverse sequence implemented and tested before board preparation, as directed by owner.",
    "OX-121 behavior board approval refreshed on 2026-12-01.",
    "OX-121 ui_artwork board approval refreshed on 2026-12-01."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Urban Park catalog role and initial world now use the bundled free/default role; Living Urban Park remains a bundled selectable entry.",
    "Settings closes after successful theme or world selection; failed asynchronous installed-theme loads leave it open.",
    "Focused CatalogWorldChoiceTest and ScenePackInstallerTest pass; installed Pixel 3 XL checks show cold-launch Urban Park and both bundled selections return to forecast.",
    "Recorded behavior board approval for OX-121.",
    "Recorded ui_artwork board approval for OX-121.",
    "Both product-owner-approved board packages are fingerprinted in the plan and roadmap; installed captures and verification outcomes are documented.",
    "Final plan reconciles the approved boards with the exact OX-121 exit and records verification outcomes and the app-owned device-coverage limitation.",
    "Activated OX-121 for execution.",
    "Closed slice OX-121 as DONE.",
    "OX-121 reached DONE with installed evidence, approved board packages, test outcomes, and the app-owned device-coverage limitation documented.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/01-default-launch.png",
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/02-theme-settings.png",
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/03-selection-returns-to-forecast.png",
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/04-urban-park-selection-returns-to-forecast.png",
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/05-cold-launch-default.png",
    ".codex/test-artifacts/190-urban-park-default-and-settings-return/README.md",
    ".codex/concepts/OX-121-urban-park-default-behavior-board.dot",
    ".codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg",
    "docs/ROADMAP.md",
    ".codex/history/190-urban-park-default-and-settings-return.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/README.md",
    "docs/ROADMAP.md",
    "docs/ROADMAP_SPECIFICATION.md"
  ],
  "next_action": "Discuss and record the next owner-directed roadmap slice; no NEXT slice remains after OX-121."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

**Objective:** Make Urban Park the bundled free/default theme on cold launch, retain Living Urban Park as a bundled selectable theme, and return from Settings to the forecast screen after a theme choice successfully commits.

**Scope:** Change bundled theme-role metadata and the initial `CatalogWorldChoice`; map the free and selectable catalog rows to Urban Park and Living Urban Park; close Settings after a committed bundled, built-in, or app-owned selection. Preserve existing asynchronous selection ordering and fallback semantics.

**Invariants:** A bundled world switch does not modify the active location, catalog identity or revision, exact selected instant, forecast facts, or source request count. An asynchronous installed-theme candidate closes Settings only after it commits. A failed or superseded candidate leaves the current Settings view open. Choosing a bundled alternative is session-scoped; a later cold launch starts with Urban Park.

**Exclusions:** Scene artwork, weather interpretation, forecast data, location behavior, source loading, catalog persistence, installed-theme persistence policy, and broad accessibility or environment matrices.

**Exit:** A cold launch shows Urban Park and Settings marks it as bundled free and active, with Living Urban Park available. Selecting either bundled park theme closes Settings and shows that theme on the forecast screen. The selection preserves the selected location, catalog, exact selected instant, and forecast facts without a catalog request. A successful app-owned theme commit also returns to the forecast; an uncommitted asynchronous selection leaves Settings open.

**Evidence:** `.codex/test-artifacts/190-urban-park-default-and-settings-return/README.md` records the installed Pixel 3 XL captures, focused interaction observations, exact test outcomes, and limitations. The cycle closeout is `.codex/history/190-urban-park-default-and-settings-return.md`; this plan is archived at `.codex/history/plans/190-urban-park-default-and-settings-return.md`.

**In-scope installed states:** Cold launch on Urban Park; Settings with Urban Park active and Living Urban Park available; selecting Living Urban Park and returning to forecast; selecting Urban Park and returning; cold launch after selecting a bundled alternative.

**Visual objective:** Keep existing forecast artwork and layout. Show Urban Park as the launch world; in Settings show it active as bundled free while Living Urban Park is available. After either park selection, show the selected park on the forecast screen with Settings closed.

**Verification:** Focused `CatalogWorldChoiceTest` and `ScenePackInstallerTest`; full unit suite; `python scripts/dev.py run --serial 8AKY0M32X`; installed Pixel 3 XL captures and direct taps for both park themes; `python scripts/dev.py workflow`; `git diff --check`. No RTL, TalkBack, or broad system/environment matrix.

**Board approval and constraints:** The product owner approved the complete behavior and UI artwork packages on 2026-12-01. The behavior board governs cold-launch default and bundled role mapping, selection commit and return behavior, preserved forecast state, and async failure/supersession. The UI artwork board shows the four installed states: cold launch, Settings role display, and forecast after selecting either park. Both packages constrain this slice to theme/catalog roles and Settings visibility; they leave scene appearance, weather semantics, forecast data, and bundled-choice persistence unchanged. Package fingerprints are recorded in the manifest above and in `docs/ROADMAP.md`. After owner approval, a stale pending-approval line in the UI board contract was corrected to match the recorded approval; its SVG/PNG artwork renders are unchanged and the contract fingerprint was refreshed.

**Verification result and limitation:** The focused test command passed. The full suite completed with 266 tests, 6 failures, and 2 skipped; the six failures are in `SimulatedCatalogSourceTest`, `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogMapperTest`, and `ScenePackResourceValidatorTest`, outside the changed paths. The exact failure messages and installed capture observations are recorded in the evidence README. Device acceptance covered both bundled park themes and cold launch. The app-owned installed-theme branch was not exercised on-device; its Settings close is conditioned on a successful commit, while failed `CatalogWorldChoice` paths are covered by the focused test class.

**Owner decisions (2026-12-01):** The owner chose Urban Park as the bundled free/default theme and retained Living Urban Park as selectable. The owner authorized the experimental reverse sequence: implement and test before preparing boards, then document evidence, commit, and push.
