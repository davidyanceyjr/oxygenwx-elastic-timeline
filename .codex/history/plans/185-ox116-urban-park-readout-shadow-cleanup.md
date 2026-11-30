# Cycle plan — 185-ox116-urban-park-readout-shadow-cleanup

State: CLOSED
Plan maturity: FINAL
Cycle ID: `185-ox116-urban-park-readout-shadow-cleanup`
Roadmap items: OX-116
Objective: Remove only Urban Park's duplicate text shadows from its transparent location and current-temperature overlays.

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "185-ox116-urban-park-readout-shadow-cleanup",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-116",
      "depends_on": [
        "OX-111E",
        "OX-112",
        "OX-115"
      ],
      "status": "DONE",
      "exit": "Matched installed Urban Park pre/post captures show the selected-location inscription and current temperature once each at their existing scene-painted positions, with both displaced shadow copies absent. The Chicago inscription retains the OX-115 owner-accepted placement; its alignment is recorded and remains outside OX-116. The central apparent-temperature value, scene-painted values, picker, other facts, and timeline remain in place; a focused selected-time scrub continues to update the wall reader. The selected location and temperature remain available through their existing accessibility semantics. Other worlds retain their existing readout shadows.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.dot",
              "sha256": "973e4df80fe348ae95c4a589c68d54d6eb010706999a4ab90fe548170675147c"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.svg",
              "sha256": "862e8258fc0e39f67e944492712cd8cee0d9e83d5189da3e172256999cf74976"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.png",
              "sha256": "c6b66addca46af483c2c405c3b55727a94c6e2a789c7f568ce9020d1af147a5a"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.md",
              "sha256": "d757e1f68b7fb5c9902e31bd97d139929a9e2333d02d4a110469e2773b9b6950"
            },
            {
              "path": ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
              "sha256": "65bd06f7430fa003f19ab692eb946dda898d437cd156cc3a12b0df6a494c6f50"
            },
            {
              "path": ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/README.md",
              "sha256": "8a682387d4eb9771e6dcb93f5f6553b030c9f1d5f83cfd5a9777b3ff59ef109f"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-29",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.svg",
              "sha256": "0d12a7874d27aa78d190b6675f98a070683478dd21b97f1daff9b03aaa0d02d9"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.png",
              "sha256": "8178181146238a09f060a60c7f74c631892ef01f8aa15d182ee944bd6e17f46f"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.md",
              "sha256": "0f04870c13f442bc70ef3122deb75b333bcfff333d603b745db055a6e275784f"
            },
            {
              "path": ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-pre-capture-preview.jpg",
              "sha256": "a38bd03ddad8eadc73c940b9ba2eafd8b6a35ee7162590d918faed2dd4f628e2"
            },
            {
              "path": ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
              "sha256": "65bd06f7430fa003f19ab692eb946dda898d437cd156cc3a12b0df6a494c6f50"
            },
            {
              "path": ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/README.md",
              "sha256": "8a682387d4eb9771e6dcb93f5f6553b030c9f1d5f83cfd5a9777b3ff59ef109f"
            }
          ]
        }
      },
      "outcome": "Removed duplicate shadows from Urban Park’s transparent selected-location and current-temperature text overlays. Corrected installed matched-state evidence on Pixel 3 XL shows the Chicago inscription once at its existing OX-115 owner-accepted position and the 44° Rain wall reader once, with the displaced transparent-text shadow copies absent. A focused selected-time scrub updates the wall from 42° Cloudy at 7:00 AM to 44° Rain at 8:46 PM; hierarchy inspection and the First City shadow control pass. The OX-115 label misregistration remains accepted and unchanged.",
      "evidence": [
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/execution-results.md",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed.png",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed-window.xml",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start.png",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start-window.xml",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub.png",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-window.xml",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow.png",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow-window.xml",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/catalog-source-verification.txt",
        ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/interim-post-urban-park-shadow-remains.png",
        "docs/ROADMAP.md"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-29",
    "summary": "Completed OX-116 by removing Urban Park’s duplicate shadows from the transparent selected-location and current-temperature Compose overlays. Installed matched evidence shows one Chicago inscription at its OX-115 owner-accepted existing position and one 44° Rain wall reader; the focused timeline scrub, retained values/accessibility hierarchy, and First City shadow control passed. Under the owner-authorized 60-second fallback, the location-placement clause is recorded as preserving the accepted existing placement; no geometry was changed. Execution observations are in the separate execution-results.md, and the fingerprinted board README remains unchanged.",
    "verification": [
      "python scripts/dev.py --serial 8AKY0M32X run — debug build succeeded, streamed install succeeded, and MainActivity launched on Pixel 3 XL 8AKY0M32X.",
      "Installed matched Urban Park captures at Chicago, Thursday 2026-11-26, displayed 8:46 PM CST: pre-urban-park-installed.png and post-urban-park-installed.png; visual inspection shows one location inscription at its OX-115 accepted position, one 44° wall reader, and retained apparent temperature, picker, facts, and timeline.",
      "Focused selected-time scrub on the installed Pixel 3 XL: Thursday 7:00 AM CST / 42° Cloudy updated to 8:46 PM CST / 44° Rain; saved screenshots and window hierarchies show both states.",
      "First City control retained the existing readout shadows at the same selected 8:46 PM CST; saved screenshot and window hierarchy.",
      "Scoped installed hierarchy inspection retained Chicago as a text node and exposed Rain. Current temperature 44° plus the selected 8:46 PM value in the scene/timeline semantics; no TalkBack session was run.",
      "python scripts/dev.py workflow — passed after resuming at CLOSEOUT; cycle close also validated the closed records.",
      "git diff --check — passed with no whitespace errors.",
      "SHA-256 for the fingerprinted evidence README remained 8a682387d4eb9771e6dcb93f5f6553b030c9f1d5f83cfd5a9777b3ff59ef109f; approved board files and fingerprints unchanged.",
      "Automated tests were not run because this slice does not authorize them. Visual/interaction verification covered one Pixel 3 XL only; no TalkBack, RTL, broad device, motion, or app-wide accessibility/system matrix was performed."
    ],
    "evidence_directory": ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "185-ox116-urban-park-readout-shadow-cleanup",
  "slice_ids": [
    "OX-116"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.dot",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.svg",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.png",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.md",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/README.md",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.svg",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.png",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.md",
    ".codex/concepts/OX-116-urban-park-readout-shadow-cleanup-pre-capture-preview.jpg",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/README.md"
  ],
  "completed_gates": [
    "ox116_behavior_and_ui_artwork_boards_created",
    "OX-116_behavior_board_approved",
    "OX-116_ui_artwork_board_approved",
    "ox116_bounded_plan_drafted",
    "ox116_full_plan_review_passed",
    "ox116_plan_finalized",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "The owner selected evidence option 1: keep the approved, fingerprinted README unchanged and write execution-results.md separately.",
    "The original post-install inspection showed the temperature style still applied readoutShadow; the corrected isUrbanPark TextStyle() branch removed the shadow. Rebuild/install and matched-minute capture now satisfy the visual exit.",
    "OX-116 exit is met after the corrected temperature TextStyle branch was installed and the matched, focused-scrub, hierarchy, and other-world checks passed.",
    "At CLOSEOUT, reinspection found the OX-116 literal tower-placement clause is not met in pixels: Chicago remains once at the OX-115 owner-accepted misregistered position. OX-116 forbids geometry edits. Do not close as DONE until the owner resolves this acceptance/scope conflict.",
    "No response arrived within the owner-specified 60-second window after the OX-115 accepted-placement conflict was presented. Under the explicit timeout instruction, apply recommended option 1: preserve the accepted current location-label placement, do not change geometry, and close OX-116 on the verified shadow cleanup."
  ],
  "open_questions": [],
  "completed_outputs": [
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/execution-results.md",
    "Closed slice OX-116 as DONE.",
    "Reclassified OX-116 from DONE to BLOCKED at CLOSEOUT pending owner direction on the accepted location placement conflict.",
    "Resolved the OX-115/OX-116 label-placement conflict under the owner-authorized timeout fallback; amended the OX-116 exit wording to preserve the accepted placement while keeping alignment out of scope.",
    "Restored OX-116 to DONE after updating its exact exit, outcome, evidence, and roadmap record; approved board files and fingerprints remain unchanged.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/execution-results.md",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed-window.xml",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start-window.xml",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-window.xml",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow.png",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow-window.xml",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/catalog-source-verification.txt",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/interim-post-urban-park-shadow-remains.png",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/README.md",
    ".codex/history/185-ox116-urban-park-readout-shadow-cleanup.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".agents/skills/oxygen-execute-plan/SKILL.md",
    ".codex/plans/185-ox116-urban-park-readout-shadow-cleanup.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md (OX-116 entry)",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/execution-results.md",
    ".codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed.png",
    "scripts/codex_cycle.py"
  ],
  "next_action": "Resume the same cycle at CLOSEOUT, inspect the acceptance clarification and final diff, run git diff --check and python scripts/dev.py workflow, then close OX-116 with exact verification and the OX-115 label-placement limitation."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### OX-116 — Remove Urban Park duplicate readout shadows

#### Objective and bounded approach

In the Urban Park world, remove the displaced shadows produced by the transparent Compose selected-location and current-temperature text overlays. Keep the selected-location inscription and wall reader as the single visible copies at their current scene-painted positions, including the OX-115 owner-accepted label placement.

The implementation target is the two `Text` styles in `CatalogTimeLabScreen.kt`. Remove `readoutShadow` only when each corresponding text is transparent under its existing condition: the selected-location text uses the Urban Park world selection, and the current-temperature text uses `isUrbanPark` (a selected Urban Park with a scene reading). Keep `TextStyle(shadow = readoutShadow)` elsewhere, including in other worlds. This follows the approved behavior board's proposed shape. Do not change the texts, color, typography, modifiers, positioning, parent layout, or the global `readoutShadow` definition.

#### Scope, dependencies, and invariants

- Dependencies are OX-111E, OX-112, and OX-115; all are complete. They establish the tower location inscription, selected-time wall reader, and current three-plane composition.
- Keep the selected-location inscription and wall reader in their current positions, styles, and selected-time data path. OX-115 owner-accepted the label misregistration for separate work; OX-116 preserves it and does not claim or change alignment. The wall's temperature, condition, and icon remain scene-painted.
- Keep the central apparent-temperature value, location picker, forecast facts, timeline, selected time, and their existing layout and behavior.
- Keep the selected-location text in the accessibility tree. Leave the Park temperature overlay's existing accessibility hiding behavior and the timeline/scene descriptions intact so the selected-time temperature and condition remain exposed by their existing semantics.
- Keep the existing readout shadows in all other worlds. No changes to scene geometry, supplied artwork, weather data, presentation logic, accessibility infrastructure, or unrelated screens.
- Expected implementation file: `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`. `AtmosphericScene.kt` and `UrbanParkWallReader.kt` are inspected boundaries whose painted output and semantics must remain unchanged; they are not planned edit targets.

#### Compatibility, risks, and exclusions

- Governing authority: `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` keep the selected time authoritative, critical values tied to presentation data, and accessibility semantics intact; `docs/UI_DEVELOPMENT_WORKFLOW.md` requires installed captures and scoped interaction evidence for visual acceptance. This plan preserves those contracts and makes no broad system-acceptance claim.
- This is a local Compose style change: no public interface, data, saved state, navigation, or migration changes are needed. The objective and visual contract are already documented by OX-116; no product-specification edit is in scope.
- The shared `readoutShadow` also styles readouts in other worlds. Avoid a global definition or broad style change; the non-Park installed capture is the scoped compatibility check.
- No provider, data, or navigation failure path is introduced. If installed visual or selected-time acceptance fails, keep OX-116 open and correct only this bounded presentation behavior.

#### Approved board package and constraints

The product owner approved the complete behavior and UI artwork packages on 2026-11-29. Their Markdown contracts now state that approval; the OX-116 manifest records the approver, date, and current SHA-256 fingerprint for every package file. The approved behavior, visual contract, and scope constraints are unchanged.

- Behavior package: `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.dot`, its `.svg` and `.png` renders, and `.md` contract. It governs the single-copy visible readouts, unchanged selected-time behavior and accessibility semantics, and unchanged styling outside Urban Park.
- UI artwork package: `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.svg`, its `.png` review render, and `.md` contract. It governs the intended composition and no-layout-change boundary.
- The actual installed pre-capture is `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png`; `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-pre-capture-preview.jpg` is only the board preview derived from it. The proposed post-state shown on the board is a mock and must not be represented as installed evidence.

#### Matched pre/post comparison anchor

The OX-116 pre-capture visibly matches the OX-115 installed rain capture `.codex/test-artifacts/184-ox115-urban-park-artwork-refresh/09-rain-precipitation.png`: both show Chicago, the selected `THU` / `8:46 PM` timeline state, the 44° wall reading, rain, and 97% precipitation. The OX-115 evidence README records that state as Thursday, 2026-11-26 at 8:46 PM CST, on saved Chicago location `geonames:4887398`; the device/system zone was `America/Chicago`. It identifies the source as the stored `LIVE` `forecast-44d` catalog from `open-meteo-forecast-api`, as of `2026-11-29T23:35:14.037438Z`, on Pixel 3 XL serial `8AKY0M32X`. The UTC equivalent of the displayed local minute is `2026-11-27T02:46:00Z`. This is established to the minute shown by the UI; the retained records do not include a sub-minute selection value.

To reproduce the matched state, use the same Pixel 3 XL and saved Chicago `forecast-44d` LIVE catalog identified above, select Urban Park, and scrub the timeline until the selected local date/time is Thursday, 2026-11-26 at 8:46 PM CST. Confirm the `THU` / `8:46 PM` selected-time label and rain scene before capturing. Use this anchor for the post-change comparison; the separate focused scrub and non-Park captures remain as specified below.

#### Observable exit and authorized verification

Close OX-116 only when all of the following are observed:

1. Matched installed Urban Park before/after captures at the same selected location and instant show the selected-location inscription at its existing OX-115 owner-accepted position and the current temperature once on the wall, with both displaced shadow copies absent. Location alignment remains outside OX-116.
2. The central apparent-temperature value, scene-painted values, location picker, other forecast facts, and timeline remain in place and readable.
3. One focused selected-time scrub updates the wall reader to the selected time's temperature and condition.
4. A non-Park world retains its existing readout shadow treatment.
5. The final diff leaves the selected-location and selected-temperature accessibility semantics unchanged; no broad TalkBack or device matrix is part of this slice.

Execution used `python scripts/dev.py --serial 8AKY0M32X run`, installed screenshots, and scoped timeline/hierarchy inspection. The owner directed that observations go in `execution-results.md`; preserve the SHA-256-fingerprinted board README unchanged. Match the pre-capture device, location, and displayed selected-time minute. Automated tests are not authorized by this slice; do not add or run them unless separately authorized. Do not claim acceptance from a build or the board mock.

#### Evidence and closeout

The actual pre-change capture is `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png`; its selected-state anchor is cross-referenced to the prior OX-115 installed rain capture and evidence README above. Execution evidence, installed screenshots, and hierarchy records are stored in `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/`; the separate execution record preserves the fingerprinted board README. Closeout records exact verification, limitations, and evidence in `.codex/history/185-ox116-urban-park-readout-shadow-cleanup.md`.

The plan was finalized at REVIEW and activated for execution on 2026-11-29. The approved board mock remains design evidence only; installed post-change screenshots are stored separately.

**Owner closeout resolution (2026-11-29; timeout fallback):** No response arrived within the owner-specified 60-second window after the placement conflict was presented. Under the owner's instruction, apply the recommended resolution: honor OX-115’s accepted label placement, keep geometry unchanged, and close OX-116 on the duplicate-shadow cleanup. For this cycle, “once on the tower” means preserving the existing scene-painted location inscription once at its OX-115 owner-accepted position; it does not require alignment work. The approved board files and fingerprints are unchanged.
