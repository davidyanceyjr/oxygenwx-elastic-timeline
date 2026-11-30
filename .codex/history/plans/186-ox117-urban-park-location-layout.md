# Cycle plan — 186-ox117-urban-park-location-layout

State: CLOSED
Plan maturity: FINAL
Cycle ID: `186-ox117-urban-park-location-layout`
Roadmap items: OX-117
Objective: Relocate Urban Park’s location control and selected-location inscription

## Cycle roster and approved board package

This single-slice cycle contains OX-117, which depends on completed OX-116. The
manifest records OX-117's observable exit and the complete fingerprints for both
owner-approved board packages. OX-116 remains closed; its accepted label position
is the baseline for this separate follow-up.

The product owner approved the behavior and UI artwork packages on 2026-11-30
with no further constraints. At the owner's direction, both Markdown contracts
now state that approval explicitly. Their scope and constraints are unchanged;
the manifest below records the updated package fingerprints.

The behavior contract preserves the existing dynamic location value, selector
action, 48 dp target, wall reader, timeline behavior, and all other worlds. The
artwork package governs the centered tower inscription and lower-right picker
placement. Chicago is an example value from the captured screen. The boards do
not set a numeric gap between the picker target and timeline; the dashed target
ring and red crosses are review annotations, not visible app chrome. No further
board constraints were recorded.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "186-ox117-urban-park-location-layout",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-117",
      "depends_on": [
        "OX-116"
      ],
      "status": "DONE",
      "exit": "Installed Urban Park evidence shows the selected location name centered on the tower face and the location control at the lower-right immediately above the timeline, without obscuring the timeline or other forecast facts. The visible name remains driven by the selected location and appears once. Activating the relocated control opens the existing selector; selecting an available alternate location updates the tower inscription. A focused timeline scrub remains responsive and continues to update the selected-time wall reader. No other world or selector behavior changes.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.dot",
              "sha256": "c68c3692be6b4015b33038e547bf0dc3d43de39b90d22a7816548a7019be53e5"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.svg",
              "sha256": "a42bfd6a1b4f697f93dbe00745364d54658095cd0159f5d09bd8b5c4cc7e4d54"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.png",
              "sha256": "718b297daf759aa4ff20380dd90c399d8fa93bd02e16ed3ee5cc227a63c97e96"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.md",
              "sha256": "554abd04e490b199d7621a5696b0d80149d0caf6af3c83c07f24b752ff025095"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-input-reference.png",
              "sha256": "eae144c267ca53777058d7ea6c672ca98d2b05fbf3dfa492064ea7ff8b8bc01a"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-117-urban-park-location-layout-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-ui-board.svg",
              "sha256": "e9143b74c6a8525456ccbc8005755b687a043abad27127dd483ec81471ffc94b"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-ui-board.png",
              "sha256": "aa83f4bed3e5d414cd6c519575e98c625df9ff548b84e2fa31b8a591d7b7e175"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-ui-board.md",
              "sha256": "58a8934da8d33107157c0c60032e5b7e6eefa063313fb19fa37a300138ca0b8e"
            },
            {
              "path": ".codex/concepts/OX-117-urban-park-location-layout-input-reference.png",
              "sha256": "eae144c267ca53777058d7ea6c672ca98d2b05fbf3dfa492064ea7ff8b8bc01a"
            }
          ]
        }
      },
      "outcome": "Installed evidence shows Chicago and the already-available Florence each displayed once and centered on the water-tower face. The existing 48 dp Choose location target moved to the lower-right above the timeline and opened the unchanged selector. After selecting Florence and reselecting Urban Park, the tower inscription displayed Florence dynamically. A focused timeline scrub changed the selected time from 9:39:49 AM CST / 45° Cloudy or overcast to 7:34:18 AM CST / 47° Partly sunny and cloudy, with the scene reader following. The selector returned to the default Living Urban Park after location selection; this existing route was left unchanged. Scoped source review confirms picker movement is Urban Park-only and leaves selector, data, other worlds, weather presentation, and timeline handling unchanged. One Pixel 3 XL only; no automated tests, TalkBack, RTL, motion matrix, or broad system checks.",
      "evidence": [
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/README.md",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-layout.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-window.xml",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open-window.xml",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/location-alternate-details.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location-window.xml",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start-window.xml",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub.png",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-window.xml",
        ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-scoped-semantics.txt"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-30",
    "summary": "Completed OX-117 on one Pixel 3 XL. The installed Chicago and already-available Florence states show the dynamic location inscription once, centered on the tower face; the existing 48 dp location action sits at the lower-right above the timeline and opens the existing selector. A focused timeline scrub changes the selected instant and scene reading. The existing selector route returns to the default Living Urban Park, so Urban Park was reselected to inspect Florence; no world-navigation or selector changes were made. Scoped source review confirms the picker move is Urban Park-only and preserves the selected-location data path, other-world placement, weather presentation, and timeline handling.",
    "verification": [
      "python scripts/dev.py --serial 8AKY0M32X run — debug build successful; install successful; MainActivity launched on Pixel 3 XL 8AKY0M32X.",
      "python scripts/dev.py workflow — passed after activation and at closeout; cycle close validated terminal records.",
      "git diff --check — passed with no whitespace errors.",
      "Installed Chicago state — name appears once centered on the tower; Choose location exposes a 48 dp button target at the lower-right, 67 px (about 19 dp) above the timeline; forecast facts and timeline remain visible.",
      "Existing selector — opened from the relocated button; available Florence was selected through its existing View action; after reselecting Urban Park, Florence appeared once centered on the tower.",
      "Focused timeline scrub — selected time and scene semantics changed from 9:39:49 AM CST / 45 degrees / Cloudy or overcast to 7:34:18 AM CST / 47 degrees / Partly sunny and cloudy.",
      "Evidence: .codex/test-artifacts/186-ox117-urban-park-location-layout/README.md, screenshots, UI hierarchies, and urban-park-scoped-semantics.txt.",
      "Automated tests were not run because the plan does not authorize them. Visual and interaction checks covered one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, motion matrix, broad device matrix, or app-wide accessibility/system checks were performed."
    ],
    "evidence_directory": ".codex/test-artifacts/186-ox117-urban-park-location-layout/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "186-ox117-urban-park-location-layout",
  "slice_ids": [
    "OX-117"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.dot",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.svg",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.png",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.md",
    ".codex/concepts/OX-117-urban-park-location-layout-input-reference.png",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.svg",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.png",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.md",
    ".codex/concepts/OX-117-urban-park-location-layout-input-reference.png"
  ],
  "completed_gates": [
    "OX-117_behavior_board_approved",
    "OX-117_ui_artwork_board_approved",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-117_installed_acceptance_exit_met"
  ],
  "decisions": [
    "Chicago is an example selected-location value; the tower inscription remains dynamic.",
    "The dashed 48 dp circle and red crosses in the UI mock are review annotations, not visible app chrome.",
    "The owner confirmed both OX-117 board packages are approved and directed that their Markdown contracts state approval explicitly; the status wording adds no scope constraints and the manifest records the updated fingerprints.",
    "The painted label is clipped to the geometry face quad; the bounded implementation therefore updates both the face clip and inset text region to match the visible tower face.",
    "Selecting Florence through the existing selector returned to default Living Urban Park; reselecting Urban Park showed the dynamic Florence tower inscription, and the existing navigation behavior was left unchanged."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Created OX-117 behavior board DOT source and SVG/PNG renders with contract.",
    "Created OX-117 UI artwork SVG/PNG mock with contract, using the latest Pixel 3 XL capture as its before-state input.",
    "Recorded owner approval and SHA-256 fingerprints for both required OX-117 board packages.",
    "BOARDS stage complete: both owner-approved OX-117 board packages and their SHA-256 fingerprints are recorded.",
    "Drafted the substantive OX-117 plan with bounded approach, acceptance, scoped verification, authorization limits, and evidence targets.",
    "Updated the OX-117 roadmap entry to record board approval, package paths, and the fingerprint record.",
    "Full review confirmed the direct dependency, scope, dynamic data path, selected-time behavior, scoped evidence, and test-authorization boundary.",
    "Corrected the implementation boundary to include both the painted-surface face clip and inset text region; scene-core clips the projected inscription to the face quad.",
    "Updated both OX-117 Markdown board contracts to state owner approval and refreshed their SHA-256 fingerprints in the cycle manifest.",
    "Full plan review passed; the cycle manifest is FINAL and the checkpoint advanced from DRAFT to REVIEW.",
    "Activated OX-117 for execution.",
    "Closed slice OX-117 as DONE.",
    "Installed Chicago, selector, Florence alternate, and focused timeline scrub evidence is recorded under .codex/test-artifacts/186-ox117-urban-park-location-layout/.",
    "Updated the OX-117 roadmap outcome from the installed results and recorded the slice DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/README.md",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-layout.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/location-alternate-details.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-scoped-semantics.txt",
    ".codex/history/186-ox117-urban-park-location-layout.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".codex/plans/186-ox117-urban-park-location-layout.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md (OX-117 entry)",
    "docs/SPECIFICATION.md",
    "docs/OXYGEN_EXPERIENCE_SPECIFICATION.md",
    "docs/UI_DEVELOPMENT_WORKFLOW.md",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.dot",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.svg",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.png",
    ".codex/concepts/OX-117-urban-park-location-layout-behavior-board.md",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.svg",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.png",
    ".codex/concepts/OX-117-urban-park-location-layout-ui-board.md",
    ".codex/concepts/OX-117-urban-park-location-layout-input-reference.png",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt",
    "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/README.md",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-scoped-semantics.txt",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-layout.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/location-alternate-details.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start-window.xml",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub.png",
    ".codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-window.xml",
    "scripts/codex_cycle.py",
    "scripts/dev.py"
  ],
  "next_action": "Inspect the complete final diff and installed evidence, run python scripts/dev.py workflow and git diff --check, then archive cycle 186 with exact verification and limits."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### OX-117 — Relocate Urban Park location control and inscription

#### Objective and bounded approach

In the Urban Park world, move the existing location picker from the selected
location row to the lower-right immediately above the timeline. Move the
selected-location inscription to the horizontal and vertical center of the
water-tower face. Keep the inscription driven by the selected-location value
already supplied to the scene; Chicago is not a fixed display string.

Move the existing picker control without changing its callback, selector flow,
“Choose location” semantics, or 48 dp interactive target. Position the whole
target above and clear of the timeline so the control does not compete with
timeline gestures. Keep the existing icon treatment and use clear visual
separation without introducing a numeric gap that the approved board does not
specify.

Center the inscription by adjusting the Urban Park painted-surface face and
inset text-region geometry together to align with the existing tower artwork.
Preserve the artwork, painted-surface renderer, lettering style,
selected-location data path, and single visible inscription. Keep the selected
location available through its existing accessibility semantics.

#### Scope, dependency, and invariants

- OX-116 is complete and remains closed. It removed duplicate readout shadows
  and intentionally retained the then-accepted inscription position. OX-117
  is the separately approved follow-up for the picker and inscription layout;
  it does not revise OX-116's outcome or its evidence.
- Keep the selected name dynamic from `view.selectedLocationName` through the
  existing Urban Park scene path. Do not hard-code Chicago or change location
  state, selection, persistence, or presentation data.
- Keep the “Choose location” action, selector flow, button role and label, and
  existing 48 dp target. Do not change the selector itself.
- Move the picker only while Urban Park is selected. Other worlds retain their
  current picker placement and presentation.
- Keep the wall reader tied to the authoritative selected instant. Preserve
  timeline responsiveness and gesture ownership, the readability of forecast
  facts and timeline labels, and the existing weather presentation.
- Limit visible layout changes to the Urban Park picker and tower inscription.
  Preserve other worlds, the remaining readouts, scene artwork, and the rest of
  the Urban Park composition.

#### Implementation boundary

The primary layout target is
`app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`:
when Urban Park is selected, move the existing 48 dp picker box out of the
centered location row and place it at the lower-right above the timeline,
retaining its current callback and semantics. Keep its current placement in
other worlds. The location value already comes from the catalog presentation
and is passed into the Urban Park scene; that data path is a preservation
boundary.

The tower lettering surface is defined in
`app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt`.
Adjust its face clipping quad and inset text-region quad together so the dynamic
value is centered on the visible tower face and remains inside the clip.
`AtmosphericScene.kt` is the existing integration boundary for the painted
inscription and wall reader; change it only if the scoped geometry change
requires it. Do not alter shared scene-core behavior or other worlds.

#### Acceptance and scoped verification

The slice closes when installed Urban Park evidence and focused interactions
show all of the following:

1. With Chicago selected, the location name appears once, centered on the
   tower face, and the existing picker appears at the lower-right immediately
   above the timeline. The full 48 dp target is clear of the timeline; the
   timeline and other forecast facts remain visible.
2. The relocated target retains its “Choose location” button semantics and
   opens the existing selector when activated. The selected location remains
   available through its existing accessibility semantics.
3. When an alternate location is available through the existing selector,
   selecting it updates the tower inscription from the same dynamic value.
   Do not add or change selector data to create an alternate for this check.
4. A focused timeline scrub remains responsive and the wall reader continues
   to follow the selected instant.
5. The scoped source diff shows no picker placement or presentation change in
   other worlds. The selector flow, weather presentation, remaining Urban Park
   facts, and timeline behavior show no change within the inspected scope.

Use the Pixel 3 XL for the installed view and scoped interactions. Capture the
default Urban Park state, the opened selector, an alternate selection when one
is available, and a focused timeline scrub. Inspect the focused button/value
semantics as part of this slice; do not expand that check into a TalkBack or
app-wide accessibility matrix. Review the scoped source diff to confirm the
layout change remains Urban Park-specific.

#### Verification authorization

This request authorizes drafting the plan. It does not authorize implementation,
build/install, acceptance captures, or interaction checks. The earlier Pixel
3 XL capture authorization was for board reference; that capture is not
acceptance evidence. The installed checks above are the proposed execution
verification and require authorization when the cycle is activated. Automated
tests are not authorized by the OX-117 intake and are not part of this plan.
No RTL, TalkBack, or broad system/environment matrix is included.

#### Evidence targets

The following are targets, not evidence already collected:

- `.codex/test-artifacts/186-ox117-urban-park-location-layout/README.md` —
  device/build identity, selected location and time context, interaction
  observations, and exact verification results.
- `.codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-layout.png`
  and `.codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open.png`
  — installed layout and existing selector states.
- `.codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location.png`
  — installed alternate location state, when an alternate is available through
  the existing selector.
- `.codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub.png`
  — installed selected-time and wall reader state during the focused scrub.
- `.codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-scoped-semantics.txt`
  — the picker action and selected-location value semantics inspected for this
  slice.
- `.codex/history/186-ox117-urban-park-location-layout.md` — final cycle record
  with exact verification results and any limits.

The approved input reference
`.codex/concepts/OX-117-urban-park-location-layout-input-reference.png` is a
before-state design reference only, not installed acceptance evidence.

#### Compatibility, risks, and documentation

The direct layout constraint is keeping the complete picker target above and
separate from the timeline while retaining readable forecast facts. Installed
acceptance must demonstrate that separation and a responsive scrub. Centering
the text region must keep the inscription on the existing tower face. If either
condition is not met, correct the scoped geometry/layout before claiming the
exit.

No selector, data, storage, navigation, public interface, or scene-core change
is planned. No product specification update is needed: the roadmap entry and
approved behavior and artwork boards define this bounded outcome. On closeout,
record actual evidence and verification in the cycle history and update OX-117's
roadmap outcome from the results; do not mark it DONE from a build or mockup.
