# Cycle plan — 188-ox119-park-mural-reader-layout

State: CLOSED
Plan maturity: FINAL
Cycle ID: `188-ox119-park-mural-reader-layout`
Roadmap items: OX-119
Objective: Recompose the selected-time weather reader on the Urban Park mural while preserving its data, projection, and scrub behavior.

## Cycle roster and board approvals

The structured roster records each slice's dependency order, concrete exit,
approved board packages, verification authorization, and evidence targets. The
plan was finalized after review and the cycle was activated for execution.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "188-ox119-park-mural-reader-layout",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-119",
      "objective": "Recompose only the existing selected-time weather reader on the Urban Park mural.",
      "depends_on": [
        "OX-112",
        "OX-115"
      ],
      "status": "DONE",
      "exit": "Installed Urban Park captures show the selected-time temperature on the top edge of the blue brick square, left-justified within its upper-left quarter, with the matching icon to its left at a smaller scale and the description in the lowest unobstructed wall band above the existing precipitation marker, spanning the available width. A longer supplied description remains complete and readable in that band without overlapping the marker or unchanged facts. A focused timeline scrub updates all three mural values from the same authoritative selected instant. Existing unavailable handling, accessible reading, central apparent temperature, Wind chill and other facts, tower inscription, timeline behavior, and other themes remain intact. The reader remains projected and clipped to the masonry with brick texture visible through its weathered paint; no card, guide, shadow, or overlay keyline is introduced.",
      "acceptance": [
        "Installed Urban Park evidence shows Current Temp at the blue brick square's top edge, left-justified with its digits in the upper-left quarter, and the matching selected-time icon immediately to its left at a smaller scale.",
        "The selected forecast description occupies the lowest clear wall band above the existing precipitation marker across the available width; the longest existing selected-event label remains complete and legible without overlapping the marker or other facts.",
        "A focused timeline scrub changes the mural temperature, icon, and description together from the same newly selected instant, without changing timeline or gesture mechanics.",
        "The existing explicit unavailable treatment and accessible mural reading remain intact; central apparent temperature, Wind chill, other forecast facts, tower inscription, and timeline remain present and unchanged.",
        "The reader retains its existing Foreground four-corner projection, masonry clipping, weathered pigment, and visible brick texture; no card, guide, shadow, or overlay keyline appears.",
        "The implementation diff is limited to the Urban Park reader layout and leaves other themes, forecast inputs, icon mapping, scene order, and plane artwork unchanged."
      ],
      "authorized_verification": "The owner's 2026-11-30 request to execute cycle 188 separately authorizes the scoped app implementation, workflow and contract checks, a debug build, and installed Urban Park state and focused scrub checks on the Pixel 3 XL described in this plan. Do not add or run automated tests; broad RTL, TalkBack, and system or environment matrices are outside this design slice.",
      "evidence_targets": [
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md",
        ".codex/history/188-ox119-park-mural-reader-layout.md"
      ],
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "constraints": [
            "Keep the current selected-time icon mechanics and make no data-source or weather-meaning change."
          ],
          "artifacts": [
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.dot",
              "sha256": "6c824e19eb49ec3caf58e5917295149967e196df83e7d5957f7734a756ff6f18"
            },
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.svg",
              "sha256": "1e10a40c261cc64861d4457e442c2b6ce00cf05430208c7b196dd2b336c407e6"
            },
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.png",
              "sha256": "545f3b81d162e9c55c173fc721f71a214b7147ce59c6cd630b1bf611ed8fd5b3"
            },
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.md",
              "sha256": "3c11d2698d16da7a520878aea3a079d102063f8c1951b9c1f855beddf35ff626"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-11-30",
          "constraints": [
            "The description occupies the lowest unobstructed wall band above the unchanged precipitation marker; the illustrative long sample and connected screenshot are not runtime text or installed acceptance."
          ],
          "artifacts": [
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.svg",
              "sha256": "e0c1580aa34c94acf4a3a6f3ae89a60472c0459b33f60075b4aa7af74902cba9"
            },
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.png",
              "sha256": "e622afbd2c41ab2325c2d9893f1797b81b7e5bdc80c3291c436a3b462b42d6ec"
            },
            {
              "path": ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.md",
              "sha256": "f956b7f654ebf06c9d44b693d978c44565004739078f983987d6f75939923c63"
            },
            {
              "path": ".codex/concepts/urban-park-mural-current-device.png",
              "sha256": "8172c79e1d3333849bdf611b961dc55e87e20b6875157b42e9f69e203e7bd4f0"
            }
          ]
        }
      },
      "outcome": "Implemented the Park-owned reader layout with the temperature and smaller matching icon in the upper-left wall band and the description in the lowest unobstructed full-width band above the fixed precipitation marker. The existing face, projection, clipping, renderer, artwork, selected-time data path, and forecast fact positions remain unchanged. Pixel 3 XL captures show a supported state, complete two-line long label with visible separation from the marker, explicit unavailable treatment, and one focused scrub that changed the selected icon and description from the same selected instant; temperature remained 48°F across the adjacent samples. Scoped accessible readings and exact verification results are recorded in the evidence README. Workflow, contract, build/install, and git diff --check passed; no automated tests or broad system matrices were run.",
      "evidence": [
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md",
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/normal-supported-urban-park.png",
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/long-description.png",
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/unavailable-state.png",
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-before.png",
        ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-after.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-11-30",
    "summary": "Completed OX-119 by placing the Park reader temperature and smaller matching icon at the wall upper-left and the description in the lowest unobstructed wall band above the fixed precipitation marker. The selected-time data path, reader face, projection, clipping, shared renderer, artwork, and fact positions remain unchanged. Installed Pixel 3 XL evidence covers supported, long-description, unavailable, and focused scrub states. The 12:00 to 12:51 PM scrub changed the icon and description; temperature remained 48°F across those adjacent samples. Scoped accessibility readings and limitations are recorded. No automated tests or broad system/device matrices were run.",
    "verification": [
      "python scripts/dev.py workflow — Workflow scaffold: OK at CLOSEOUT.",
      "python scripts/dev.py contract — Transport contract passed: isolated package, approved Internet only, no location/background/cleartext/release debug exposure, pure projection.",
      "python scripts/dev.py build — BUILD SUCCESSFUL in 1s.",
      "python scripts/dev.py run --serial 8AKY0M32X — BUILD SUCCESSFUL; streamed install succeeded; MainActivity launched.",
      "adb devices -l — Pixel 3 XL 8AKY0M32X connected.",
      "adb shell wm size — Physical size: 1440x2960; adb shell wm density — Physical density: 560.",
      "Scoped Pixel 3 XL screenshots and uiautomator hierarchy inspection confirmed the supported, long-description, unavailable, selected-time scrub, and accessible-reading evidence documented in .codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md.",
      "git diff --check — passed.",
      "No automated tests were added or run; no RTL, TalkBack, or broad system/device matrix was performed."
    ],
    "evidence_directory": ".codex/test-artifacts/188-ox119-park-mural-reader-layout/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "188-ox119-park-mural-reader-layout",
  "slice_ids": [
    "OX-119"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.dot",
    ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.svg",
    ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.png",
    ".codex/concepts/OX-119-park-mural-reader-layout-behavior-board.md",
    ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.svg",
    ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.png",
    ".codex/concepts/OX-119-park-mural-reader-layout-ui-board.md",
    ".codex/concepts/urban-park-mural-current-device.png"
  ],
  "completed_gates": [
    "OX-119 updated UI artwork board reviewed against owner-selected placement and revised acceptance",
    "All roster slices are terminal with exit outcome and installed evidence recorded"
  ],
  "decisions": [
    "Owner selected option 1 on 2026-11-30: place the description in the lowest unobstructed wall band above the fixed precipitation marker, retain its horizontal span, and preserve marker and fact placement; the refreshed board and plan record this decision.",
    "The revised UI artwork package was rendered and displayed before its refreshed approval and fingerprint record."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Recorded the second owner-selected resolution, updated OX-119 plan and board acceptance, refreshed UI artwork approval and fingerprints, and completed the updated-plan review.",
    "Closed slice OX-119 as DONE.",
    "Recorded OX-119 DONE with installed Pixel 3 XL evidence, scoped accessibility observations, build/contract/workflow results, scrub limitation, and no automated test or broad matrix claims.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/normal-supported-urban-park.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/long-description.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/unavailable-state.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-before.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-after.png",
    ".codex/history/188-ox119-park-mural-reader-layout.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/188-ox119-park-mural-reader-layout.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/normal-supported-urban-park.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/long-description.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/unavailable-state.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-before.png",
    ".codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-after.png",
    "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt"
  ],
  "next_action": "Review the completed OX-119 record and exact verification results, then archive cycle 188."
}
```
<!-- cycle-checkpoint:end -->

## Approved board packages and intake

OX-119 was the sole eligible NEXT slice. Its direct dependencies, OX-112 and OX-115, are DONE; no unrelated PLANNED outcome shares this mural-layout objective. Cycle 188 contains only OX-119 and is ACTIVE for execution.

The product owner approved both complete OX-119 board packages on 2026-11-30. The behavior package consists of the DOT source, SVG and PNG renders, and Markdown contract. It governs the existing selected-instant input, supported and unavailable values, synchronized scrub, reader layout, existing Foreground projection and clip, and preserved forecast facts. Its accepted constraint is to keep current selected-time icon mechanics and make no data-source or weather-meaning change. The UI artwork package consists of the SVG board, PNG render, Markdown contract, and connected-device input reference. It governs the upper-left temperature and smaller preceding icon, the description across the lowest clear wall band above the fixed precipitation marker, and preservation of the wall appearance. Its example long sentence and the connected-device screenshot are design reference only; neither introduces a runtime weather value or counts as installed acceptance. Exact approved paths, dates, and SHA-256 fingerprints are recorded in the OX-119 manifest above and match the roadmap record.

## Objective, scope, invariants, verification, and evidence

### OX-119 — Recompose the selected-time reader on the Urban Park mural

#### Objective and bounded approach

Recompose only the existing Urban Park mural reader. Keep the selected-time Current Temp, weather icon, and forecast description that already reach the mural. Put the temperature at the top edge of the blue brick square, left-justified within its upper-left quarter; put the matching selected-time icon immediately to its left at a smaller scale; and place the description in the lowest unobstructed wall band above the existing precipitation marker, spanning the available width. Longer existing selected-event labels may wrap in that lower band but must remain complete and readable without overlapping the marker or other facts.

The existing value path passes the selected temperature, weather symbol, and description together from CatalogTimeLabScreen into the Park composition. The current selected event's accessible name supplies the description, with the existing condition fallback. Keep that path unchanged. The long sentence on the UI board is illustrative and is not a forecast value. For the long-text state, use the longest existing selected-event label available through the current presentation path; do not invent prose or alter the data contract to create a longer example.

#### Scope and invariants

- Keep the change in the Park-owned reader layout, starting in app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt. The scene's existing MURAL_READER pass remains after Foreground.
- Preserve the current typed selected-time temperature, symbol, and description inputs. A scrub continues to update all three from the same authoritative selected instant. Do not change the selected-time source, source-time disclosure, weather interpretation, symbol mapping, or missing-value handling.
- Keep the Foreground plane artwork, shared viewport transform, existing reader face quad, four-corner projection, masonry clip, pigment treatment, and texture sampling. Adjust Park-local path layout and, if required by the installed wall bounds, the Park-owned inner blue-wall textRegion so the approved temperature and description bands align with the actual masonry. Keep the textRegion within the existing face quad. Do not change the face quad or shared projection/clip renderer. Do not add a card, backing, guide, shadow, or keyline.
- Keep the existing accessible reader content and explicit unavailable treatment. Preserve central apparent temperature, Wind chill and other forecast facts, the tower inscription, timeline behavior, and all other themes.
- Keep CatalogTimeLabScreen.kt, UrbanParkComposition.kt, AtmosphericScene.kt, and scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt as unchanged integration and projection boundaries unless implementation evidence shows a direct, necessary Park-layout adjustment. If a shared scene-core change or data-source change appears necessary, stop and record the scope conflict for owner review instead of expanding this slice.

#### Ordered implementation steps

1. Confirm the current Park reader inputs and retain their single-instant relationship. Keep the selected-time binding in the presentation layer and preserve the existing selected-instant consistency check in the Park scene.
2. Adjust the Park-local path layout and text placement in UrbanParkWallReader.kt to match the approved artwork: temperature at the brick square's top edge and within its upper-left quarter; the matching icon immediately before it at a smaller scale; and a left-anchored description in the lowest clear wall band above the existing precipitation marker, using the available width. Preserve the complete description in the longest existing label state without collision with the marker or other facts.
3. Keep the reader inside its existing painted-path surface and current Foreground face geometry. Adjust only the Park-owned inner blue-wall textRegion as needed to align its upper and lower reader bands with the visible masonry while remaining inside the face. Keep the layer order, plane images, viewport transform, clipping, texture, material treatment, and shared scene-core path renderer unchanged.
4. Build and install only after separate execution authorization. Capture the normal supported-value state, the longest existing selected-event description state, and the explicit unavailable state. Observe a focused timeline scrub and verify that the three mural values change together. Inspect the visible forecast facts and accessible mural reading that the slice must preserve.

#### Slice-local acceptance and installed states

- **Supported state:** the temperature begins at the top edge of the blue square with its digits in the upper-left quarter; the matching selected-time symbol sits immediately to the left and is visibly smaller.
- **Long description:** the longest existing selected-event label uses the available width in the lowest unobstructed wall band above the precipitation marker, remains complete and readable after perspective projection and masonry clipping, and does not overlap the marker or other facts. Do not substitute the board's illustrative sentence for current presentation content.
- **Unavailable state:** the existing unavailable temperature, icon, or description treatment remains explicit; no missing fact becomes zero and no weather value is inferred.
- **Selected-time change:** a focused timeline scrub updates temperature, icon, and description together from the selected instant, with existing gesture behavior unchanged.
- **Preserved scene and facts:** the mural remains after Foreground and inside the existing projected masonry face with brick texture visible through weathered pigment. No card, guide, shadow, or keyline appears. Accessible reading, central apparent temperature, Wind chill and other facts, tower inscription, timeline, and other themes remain intact.

The screenshot of the current installed state and the annotated UI board are planning inputs only. Installed captures from the execution cycle are required to claim visual acceptance.

#### Authorized verification and evidence

The owner explicitly requested execution of this plan on 2026-11-30, authorizing its bounded implementation, workflow and contract checks, debug build, and installed interaction checks. Run python scripts/dev.py workflow, python scripts/dev.py contract, and python scripts/dev.py build; install and inspect the affected states on the Pixel 3 XL after confirming device availability with adb devices -l. The longest existing selected-event label, Partly sunny and cloudy, is available through the existing SG.11 debug catalog fixture; use that supplied label for the lower-band readability state and do not substitute the board's illustrative sentence or change forecast data. Do not add or run automated tests. Do not add RTL, TalkBack, or broad system/device matrices to this design slice.

Actual installed captures and observations are recorded in .codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md, including the device and viewport, selected times and values, supported, long-description, and unavailable states, before/after scrub observations, scoped accessible readings, verification commands, and limitations. The cycle closeout record is .codex/history/188-ox119-park-mural-reader-layout.md.

#### Compatibility, risks, and exclusions

The main visual risk is fitting the temperature-symbol pair and complete description within the perspective-warped wall bands while retaining the specified hierarchy and visible masonry. Long text can wrap or clip after projection even when its local glyph path fits, so inspect the installed wall rather than relying on the artwork mock or a build. Keep the Park layout in local path placement. If satisfying the approved board requires changing the generic scene-core text/path contract, source data, selected event, or forecast meaning, stop and resolve that scope change before proceeding.

No new weather facts, prose, data binding, icon source or mapping, timeline or gesture change, scene-layer change, plane-artwork change, tower-inscription change, other-theme change, broad accessibility/system acceptance, or automated tests are included. This review requires no specification or roadmap status change; update the OX-119 outcome and evidence only after an authorized execution reaches its exit.

#### Open questions

The execution conflict between preserving the original inset textRegion and aligning reader content with the visible masonry was resolved on 2026-11-30 when the owner selected option 1: adjust only Park-owned textRegion geometry within the existing face. Preserve the face quad, four-corner projection, masonry clipping, shared renderer, artwork, and data behavior. The owner explicitly confirmed this choice, superseding the interim timeout fallback. The separate installed conflict between the full-width lower description and the existing precipitation marker/fact row was resolved on 2026-11-30 when the owner selected option 1: place the description in the lowest unobstructed wall band above the marker, retain its horizontal span, and keep marker and fact placement unchanged. The revised UI artwork package and acceptance show this separation; the text no longer needs to align to the physical bottom edge. The accepted long-description state uses existing selected-event wording; the board's long example remains illustrative only. The installed longest existing label fits legibly in the clear band without moving forecast facts, fabricating weather text, or changing the value source.
