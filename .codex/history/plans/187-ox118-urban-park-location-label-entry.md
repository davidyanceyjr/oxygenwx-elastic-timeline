# Cycle plan — 187-ox118-urban-park-location-label-entry

State: CLOSED
Plan maturity: FINAL
Cycle ID: `187-ox118-urban-park-location-label-entry`
Roadmap items: OX-118
Objective: Open location search from the loaded Urban Park location label and remove its separate search icon.

## Cycle roster and board approvals

This is a single-slice cycle for the sole eligible NEXT item, OX-118. Its direct dependency, OX-117, is DONE. The complete behavior and UI artwork packages were approved by the product owner on 2026-11-30 with no further constraints. The Markdown contracts retain their original “proposed for review” wording; approval and the exact reviewed package contents are recorded here and in the OX-118 roadmap entry. All package fingerprints below were checked against the current files during this review.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "187-ox118-urban-park-location-label-entry",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-118",
      "objective": "In Urban Park only, remove the lower-right location-picker icon and make the dynamic selected-location inscription on the water tower open the existing location selector.",
      "depends_on": [
        "OX-117"
      ],
      "status": "DONE",
      "exit": "Installed Urban Park evidence shows the location-picker icon removed and the selected-location inscription still visible exactly once and driven by current selection. The inscription has an accessible button action with a transparent 48 dp minimum touch target and opens the existing selector. Back returns to the same Urban Park location and selected forecast instant. Choosing a saved or searched location follows the existing explicit selection flow and the updated location appears on the tower when Urban Park is shown. A focused timeline scrub continues to update the selected-time wall reader; unrelated forecast facts and other worlds remain unchanged.",
      "acceptance": [
        "On installed Urban Park, the lower-right pin is absent and the painted inscription remains visible once, driven by the current selected location.",
        "The inscription has a transparent target of at least 48 dp, exposes an accessible button action identifying the current place and location-selection intent, and has no visible ring, background, or other button chrome.",
        "Activating the inscription opens the existing selector without committing a place, submitting a search, or changing the selected forecast instant. System Back or existing dismissal returns to the same Urban Park place and selected instant.",
        "An explicit saved-place or submitted search-result selection follows the existing selection handoff. When Urban Park is shown again, the tower inscription reflects the new place.",
        "A focused timeline scrub remains responsive and the selected-time wall reader follows the selected instant; unrelated forecast facts remain visible and unchanged.",
        "The source diff confirms the location-entry change is Urban Park-specific and leaves other worlds and the existing selector behavior unchanged."
      ],
      "authorized_verification": "The OX-118 intake authorized plan drafting and review only. The owner's 2026-11-30 request to oxygen-execute-plan separately authorizes implementation, build/install, scoped device interaction, captures, and acceptance checks described in this plan. Automated tests and broad RTL, TalkBack, or system/environment matrices remain unauthorized.",
      "evidence_targets": [
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md",
        ".codex/history/187-ox118-urban-park-location-label-entry.md"
      ],
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "constraints": [],
          "artifacts": [
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.dot",
              "sha256": "72109d0746f68c38908d41447af2a67e48029089af10dd3ee867df368e1f3735"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.svg",
              "sha256": "903d76fb3094921ef88ff4042ea56bb4ab3988ee0083fa023e7eeb91751a7d05"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.png",
              "sha256": "63bd53bf4b7ca9ee46d40c04bd65c6155a34178f3d7030dd1c28b9392c79753e"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.md",
              "sha256": "a81b776969ea6955e4510b85a843fcd542629735cb508fe6b3ea5db0b18a52cc"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png",
              "sha256": "5065722779c9eb3285f8339bb4eab17c84ed25110095614f438be77d5692beae"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "constraints": [],
          "artifacts": [
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.svg",
              "sha256": "c550ff60cd23986afc7eb8f15c6d36b7569bc94b36b7a206d1d385b1dcd3abd9"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.png",
              "sha256": "f0b9155a71c1debce1ba52dfb1c3c0a2859e4ec295c76b5e17ba95ff0f5539d4"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.md",
              "sha256": "1d27eb87e9f837c96aa8cd36f9fa52d701de97d71b39b1bf37001efedf04972f"
            },
            {
              "path": ".codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png",
              "sha256": "5065722779c9eb3285f8339bb4eab17c84ed25110095614f438be77d5692beae"
            }
          ]
        }
      },
      "outcome": "PASS on one Pixel 3 XL: the Park-only pin is absent; the dynamic Chicago and Florence tower inscriptions each appear once; the transparent accessible target measures about 52.6 by 48 dp, opens the existing selector, and exposes the current place; Back preserves Chicago and 11:37:07 AM CST; the existing saved-place View flow selects Florence and the existing world control returns to Urban Park; a focused scrub changes selected time from 11:37:07 AM CST to 8:55:02 AM CST and the wall-reader temperature from 47 to 52 degrees. Source review confirms the selector and other-world picker branches are unchanged. Limits: one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, broad system matrix, or automated tests; the scoped hierarchy exposes time and zone but not the full selected calendar date.",
      "evidence": [
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-scoped-semantics.txt",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start-window.xml",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub.png",
        ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-window.xml"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-30",
    "summary": "Cycle 187-ox118-urban-park-location-label-entry closed. OX-118 completed as PASS. The Urban Park lower-right pin was removed; the dynamic tower label is the accessible selector entry with a transparent 52.6 by 48 dp target. Selector open and Back preserved Chicago and 11:37:07 AM CST. The existing saved-place View action selected Florence; after using the existing world control to return to Urban Park, Florence appeared once on the tower. A focused scrub changed the selected time to 8:55:02 AM CST and the wall-reader temperature from 47 to 52 degrees. The selector and other-world picker were unchanged.",
    "verification": [
      "python scripts/dev.py workflow: PASS at CLOSEOUT. python scripts/dev.py --serial 8AKY0M32X run: BUILD SUCCESSFUL; streamed install succeeded; MainActivity launched. git diff --check: PASS. Installed Pixel 3 XL evidence and UI hierarchies are in .codex/test-artifacts/187-ox118-urban-park-location-label-entry/. Automated tests were not run because OX-118 did not authorize them. Limits: one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, motion, broad device/system matrix; hierarchy exposed selected local time and zone but not the full calendar date."
    ],
    "evidence_directory": ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/"
  }
}
```
<!-- cycle-manifest:end -->

## Approved board record

The behavior board governs the Park-only entry behavior: activate the dynamic tower inscription, open the existing selector, do not commit or search on opening, preserve place and selected instant through dismissal, and retain the existing explicit saved/search-result handoff. The UI artwork board governs the installed target appearance: remove the lower-right pin, keep the selected-place inscription visible once and dynamic, and add a transparent minimum 48 dp action target with no visible chrome. Its annotated after-state and the connected Pixel 3 XL input screenshot are planning references, not installed acceptance evidence. Both packages and their no-constraint owner approval are recorded separately on the OX-118 roster entry above; the OX-118 roadmap entry describes the same relationship to scope and exit.

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "187-ox118-urban-park-location-label-entry",
  "slice_ids": [
    "OX-118"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.dot",
    ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.svg",
    ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.png",
    ".codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.md",
    ".codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png",
    ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.svg",
    ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.png",
    ".codex/concepts/OX-118-urban-park-location-label-entry-ui-board.md",
    ".codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png"
  ],
  "completed_gates": [
    "OX-118 sole NEXT and OX-117 dependency confirmed",
    "OX-118_behavior_board_approved",
    "OX-118_ui_artwork_board_approved",
    "Complete approved OX-118 behavior and UI artwork package fingerprints verified against current files",
    "OX-118 behavior and UI artwork approvals, constraints, paths, and complete package fingerprints verified",
    "OX-118 exit, acceptance, dependencies, implementation boundary, verification authorization, and evidence targets reviewed",
    "Full plan review passed; plan maturity FINAL and checkpoint REVIEW",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-118 installed default, selector-open, and Back-restored acceptance captured",
    "OX-118 accessible button name and 48 dp minimum bounds verified",
    "OX-118 explicit Florence saved-place selection and return-to-Park inscription verified",
    "OX-118 focused timeline scrub and selected-time wall-reader update captured"
  ],
  "decisions": [
    "Owner requested board preparation and explicitly deferred substantive initial-plan drafting until separately instructed.",
    "OX-118 behavior board approval refreshed on 2026-11-30.",
    "OX-118 ui_artwork board approval refreshed on 2026-11-30.",
    "Owner invocation of oxygen-review-plan was a separate explicit instruction to draft and review; it did not authorize implementation at that time.",
    "Owner request to oxygen-execute-plan on 2026-11-30 separately authorizes this slice implementation, build/install, and plan-scoped installed verification; automated tests and broad matrices remain unauthorized.",
    "The prior Florence rail tap occurred after system Back had already returned the live device to Urban Park; it did not exercise the saved-place rail inside the selector.",
    "No owner reply arrived within 60 seconds; per the owner’s explicit time-bound instruction, resolve the pending question by retrying the recommended existing View flow without selector changes.",
    "After reopening the selector, focusing Florence, and activating its existing View action succeeded; no selector behavior or code changes were needed."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Confirmed OX-118 as the sole eligible NEXT slice with resolved OX-117 dependency and preserved its bounded objective, exit, and evidence target.",
    "Recorded behavior board approval for OX-118.",
    "Recorded ui_artwork board approval for OX-118.",
    "Drafted the bounded OX-118 execution plan, including per-slice acceptance, authorization limits, ordered implementation boundary, installed verification, and evidence targets.",
    "Full review finalized the OX-118 plan with bounded implementation steps, per-slice exit and acceptance, explicit verification authorization, evidence paths, compatibility boundaries, and no open owner questions.",
    "python scripts/dev.py workflow passed at the DRAFT checkpoint; no build, install, test, capture, or interaction was run.",
    "Activated OX-118 for execution.",
    "Implemented the Urban Park-only transparent inscription button using the painted text-region geometry and shared center-crop transform; removed only the Park lower-right pin and retained the other-world picker.",
    "python scripts/dev.py --serial 8AKY0M32X run built and installed the debug app successfully on Pixel 3 XL 8AKY0M32X.",
    "Captured and inspected all OX-118 installed states, including Chicago default, selector open, Back restoration, Florence through the existing saved-place View action, and the focused time scrub.",
    "Captured hierarchy evidence for the button label, role, clickability, and 48 dp minimum bounds; the selected-time wall reader changed from 47 degrees at 11:37:07 AM CST to 52 degrees at 8:55:02 AM CST after the focused scrub.",
    "Closed slice OX-118 as DONE.",
    "OX-118 installed acceptance passed and the slice was recorded DONE with its actual screenshots, hierarchies, scoped semantics, and limitations.",
    "Updated the OX-118 roadmap outcome and evidence references from the installed results.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-scoped-semantics.txt",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-attempt-returned.png",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-attempt-returned-window.xml",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/alternate-world-picker-window.xml",
    ".codex/history/187-ox118-urban-park-location-label-entry.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".codex/README.md",
    ".codex/plans/187-ox118-urban-park-location-label-entry.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md",
    ".codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-scoped-semantics.txt",
    "scripts/dev.py",
    "scripts/codex_cycle.py"
  ],
  "next_action": "Inspect the complete final diff, rerun git diff --check and python scripts/dev.py workflow, then close cycle 187 with exact verification, evidence paths, and limits."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### OX-118 — Open location selection from the Urban Park inscription

#### Objective and bounded approach

Make the selected-location inscription painted on the Urban Park water tower the visible entry point to the existing location selector. Remove the separate lower-right location pin in Urban Park. Keep the inscription dynamic from the selected-location value; do not fix it to Chicago or paint a second copy.

Use the existing `onChooseLocation` callback and selector route. Place a transparent, accessible button target centered on the painted inscription with at least a 48 dp touch area and no visible button chrome. Keep the hit target aligned to the rendered inscription by using the same `UrbanParkLocationSurface.geometry` and scene-plane transform that position the painted text. Expose a button action whose accessibility label communicates the current place and the location-selection intent, while keeping the place value available once in the accessibility tree.

Opening the selector is not a selection or search submission. Preserve the selected place and authoritative selected forecast instant while it is open and when the user dismisses it. Saved-place and submitted search-result choices continue through their existing explicit handoff. The existing route may return to Living Urban Park after a committed location choice; use its existing world control to show Urban Park again for the inscription check, and do not change that route as part of OX-118.

#### Scope, dependency, and invariants

- OX-118 is the sole NEXT slice and depends on DONE OX-117. OX-117 positioned the dynamic inscription on the tower, moved the existing 48 dp location action to the lower-right, and left selector behavior unchanged. Its direct implementation and installed evidence are the baseline for this follow-up.
- Change the entry point only for `CatalogWorld.URBAN_PARK`. Remove the Park-only lower-right picker and put its existing callback on the inscription target. Keep the picker in its existing position and retain its semantics in other worlds.
- Keep the selected name sourced from `view.selectedLocationName` and passed through `CatalogTimeLabScreen` to `CatalogUrbanParkScene` and `ScenePaintedDataSurface`. Preserve one visible painted value and do not change the selected-location model or presentation.
- Keep the accessible selected-place value, and expose the new target as a button identifying the current place and location-selection intent. Avoid announcing the selected place twice when the target and existing transparent text semantics are composed.
- On activation, call only the existing `onChooseLocation` callback. Do not submit a search, commit a place, change selector behavior, change location state, or retarget the selected instant just because the selector opened.
- Keep the selected place and exact selected forecast instant on Back or the existing dismissal path. After an explicit location choice, retain the existing selection and destination handoff; verify the new tower inscription when Urban Park is shown again.
- Preserve the wall reader's selected-time authority, forecast facts, timeline behavior and gesture ownership, scene artwork, and every other world. Do not change selector, search-provider, storage, catalog, or navigation behavior.

#### Implementation boundary and ordered steps

1. In `CatalogTimeLabScreen.kt`, keep the existing `view.selectedLocationName` presentation value and callback. Route the callback into the Urban Park scene only when Urban Park is active; remove the lower-right Park picker while leaving the other-world picker branch in place.
2. In `AtmosphericScene.kt` (or a small directly related scene composable), put the transparent button target over the existing painted inscription. Derive its placement from `UrbanParkLocationSurface.geometry` and the same center-crop plane transform as `ScenePaintedDataSurface`; do not duplicate or reposition the painted label. Keep the target at least 48 dp and expose the current place plus location-selection intent as button semantics with no visible chrome.
3. Preserve a single accessible selected-place announcement when adding button semantics. Keep the visible inscription dynamic and ensure its existing selected-location value remains available to assistive semantics.
4. Leave `MainActivity.kt`'s existing callback, `LocationSelectorPanel.kt`, the selector controller, search, saved-location flow, and selection handoff unchanged unless the scoped UI integration proves a necessary direct interface adjustment. Do not alter their behavior.
5. Review the source diff for Park-only placement and preserved selector/time/timeline boundaries. During separately authorized execution, install on the connected Pixel 3 XL and perform only the installed states and interactions below.

No data migration, public provider interface, saved-location migration, new selector route, dependency change, or specification edit is planned. No automated tests are authorized or included. Do not run them.

#### Acceptance and scoped verification

The slice closes only when installed evidence and scoped source review establish every OX-118 exit condition:

1. In Urban Park with Chicago selected, the lower-right pin is absent and Chicago is painted on the tower once from the selected-location value. The target has no visible outline/background and exposes an accessible button action whose semantics identify Chicago and location selection. Inspect the target's hierarchy bounds to verify its minimum 48 dp size.
2. Tap the inscription. The existing location selector opens; no location is committed and no search is automatically submitted. Record the selected place and selected instant before opening and after system Back; both must match, and Urban Park must be restored.
3. Select the already available Florence saved location through the existing explicit selector action. If the current selector no longer exposes Florence, use an available saved location or a submitted search result without adding test data. When Urban Park is shown again using the existing world control, its tower inscription must show the newly selected place once. Do not change the selector's existing post-selection destination.
4. Perform a focused timeline scrub in Urban Park. The timeline remains responsive and the wall reader follows the selected forecast instant; the other visible forecast facts remain readable and unchanged.
5. Review the scoped source diff to confirm the entry point is limited to Urban Park, the other-world picker remains where it is, the selector and explicit selection handoff did not change, and no unrelated scene, fact, or timeline code changed.

Use the Pixel 3 XL (`8AKY0M32X`, confirmed attached during review) for these scoped installed states. Capture the default Urban Park state, selector-open state, Back-restored state, alternate-place state, and the beginning and result of a focused timeline scrub. Capture the relevant UI hierarchy for the button/value and selected-time observations. Record exact observed place and time values, device/build identity, commands, and any unavailable alternate in the evidence README.

The planned execution path is `python scripts/dev.py --serial 8AKY0M32X run`, followed by `python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/187-ox118-urban-park-location-label-entry/<state>.png screenshot` for each installed state. These commands are targets for execution, not results of this review. No build, install, capture, or interaction was run in this review. No RTL, TalkBack session, broad accessibility matrix, or system/environment matrix is in scope.

#### Evidence targets

These paths are targets, not evidence already collected:

- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md` — device/build identity; selected place/time before and after opening and Back; selected alternate and return-to-Park route; scrub observations; exact commands and verification results.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default.png` and `urban-park-default-window.xml` — installed Chicago state and inscription/button/value semantics.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open.png` and `urban-park-selector-open-window.xml` — selector opened from the tower label, current place/time context, and no automatic search submission.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored.png` and `urban-park-back-restored-window.xml` — same Park place and selected instant after Back.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location.png` and `urban-park-alternate-location-window.xml` — Florence or another available place shown dynamically on the tower after its existing selection handoff.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start.png`, `urban-park-timeline-scrub-start-window.xml`, `urban-park-timeline-scrub.png`, and `urban-park-timeline-scrub-window.xml` — selected-time and wall-reader state before and after the focused scrub.
- `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-scoped-semantics.txt` — observed role, label, selected-place value, 48 dp minimum bounds, and selected-time values.
- `.codex/history/187-ox118-urban-park-location-label-entry.md` — final cycle history with actual verification results, evidence, and limitations.

The input reference `.codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png` and approved artwork mock are not installed acceptance evidence.

#### Compatibility, risks, and exclusions

The direct layout risk is keeping the transparent target over the painted tower inscription when the full-screen scene uses its center-crop transform on the installed display. Sharing `UrbanParkLocationSurface.geometry` and that transform ties the hit region to the rendered text; installed review must confirm the label is tappable and that no visible chrome appears. A 48 dp minimum is an exit condition, not a size to reduce for compact layouts.

No migration, selector redesign, query behavior, location persistence, provider, forecast, or destination-route change is planned. No specification update is needed: the approved boards and OX-118 roadmap entry govern the objective and exit. On closeout, update the OX-118 roadmap outcome only from actual evidence and archive exact verification results; do not claim completion from the artwork mock, source inspection, or a build alone.
