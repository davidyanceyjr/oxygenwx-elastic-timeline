# Cycle plan — 238-ox-world3-independent-world-composition

State: CLOSED
Plan maturity: FINAL
Cycle ID: `238-ox-world3-independent-world-composition`
Roadmap items: OX-WORLD.3
Objective: Prove a trusted debug fixture uses a shared typed plane and receiver interface, the ordered scene runner, and accepted sky and atmosphere operations through its own declaration

## Cycle roster and approval records

The `three_gate` profile binds Gate 1 to this plan, Gate 2 to the implemented
evidence and boards, and Gate 3 to publication.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "238-ox-world3-independent-world-composition",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-WORLD.3",
      "depends_on": [
        "OX-WORLD.2",
        "OX-SKY.2",
        "OX-ATM.7"
      ],
      "status": "DONE",
      "exit": "An installed trusted debug fixture declares the existing Park planes and walkway mask, renders them with the accepted alternate sky through the same typed plane/receiver seam and ordered runner as Park, and retains Park painted facts. Source and installed evidence classify available celestial/atmosphere roles and show invalid-mask First City fallback at the same selected instant. Park and other routes, time, facts, timeline, and gestures remain intact. The resource ledger and OX-PACK.1 handoff distinguish proven interface reuse from unproven different-art binding.",
      "outcome": "The trusted debug fixture uses its own declaration through the shared typed registered-plane/receiver seam and ordered scene runner, with Park-owned role behavior and First City fallback preserved. Installed evidence covers matched Phoenix Sun, fixture-to-Park return, invalid-mask fallback at the same selected instant, and Chicago FOG. The owner-approved Gate 2 behavior and UI artwork boards are recorded.",
      "evidence": [
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.svg",
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.png",
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.md",
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.svg",
        ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-25",
      "sha256": "4be7ef5fd33b147fa98009369eae24570630157855b5b40b008b22384b378f49",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-26",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
            "sha256": "ecda2736700a0c581173de9564c919f9634ade3e452e285684db24e085d32d5a"
          },
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.svg",
            "sha256": "1e80bce36147588e0fffef5a0b1becad7f80730d6e8f4c2d94d761a02e1c3185"
          },
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.png",
            "sha256": "a7664d640de43dc7506c6ceb2cda4fee4c93074c5ec60848b6900def8940649d"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-26",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.md",
            "sha256": "00686c00ef251fec73d648bee63b88355285a86e885ff74d3f6c9246e9354bcd"
          },
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.svg",
            "sha256": "3bc85f2ede8a64419eb2b39b47f90df1ccffc8284ada33afa92dd165cc19311e"
          },
          {
            "path": ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.png",
            "sha256": "77ee5cfba9b58afebbdf12011fa2509baa4c240db264400ad2ab51c1fd4b369c"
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
    "closed_on": "2026-12-26",
    "summary": "OX-WORLD.3 implementation and owner-approved Gate 2 behavior/UI artwork documentation are prepared for Gate 3. The trusted debug fixture uses independent declaration data with the registered plane/receiver boundary and ordered scene runner, while Park-specific role behavior, selected-time ownership, and First City fallback remain preserved. Installed evidence covers matched Phoenix Sun and return, same-instant invalid-mask fallback, and Chicago FOG. The owner selected this existing-tool closeout flow; Gate 3 publication remains pending.",
    "verification": [
      "PASS — focused debug build and install completed on the Pixel 3 XL; clean APK SHA-256 67e93ca9c9f75a24a1d2e31bead82113d5471497166f1c6ebb8d3711e4b64376.",
      "PASS — installed Park baseline, valid fixture Sun, First City fallback, and Park return share selected instant 2026-12-18T14:19:18Z; fixture Chicago FOG evidence is 2026-10-28T14:00:00Z.",
      "PASS — both SVG boards rendered, and resource dimensions, file sizes, decoded estimates, and SHA-256 values were cross-checked.",
      "NOT RUN — automated tests were not authorized by the approved plan."
    ],
    "evidence_directory": ".codex/test-artifacts/238-ox-world3-independent-world-composition/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "238-ox-world3-independent-world-composition",
  "slice_ids": [
    "OX-WORLD.3"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.svg",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.svg",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.png"
  ],
  "completed_gates": [
    "plan",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_approved"
  ],
  "decisions": [
    "Owner approved the exact FINAL plan at .codex/plans/238-ox-world3-independent-world-composition.md and authorized OX-WORLD.3 implementation on 2026-12-25.",
    "Owner selected the recommended resolutions for all five findings in the first OX-WORLD.3 plan audit on 2026-12-25: narrow the proof claim, specify the typed shared seam, define failure and optional-role outcomes with an installed invalid-input capture, retain Park painted readouts in the same-art fixture, and remove repeated or inaccurate wording. This is plan revision authority, not Gate 1 implementation approval.",
    "Owner selected the recommended resolutions for all five findings in the follow-up audit on 2026-12-25: make the typed seam contract reviewable, exercise the fixture's own rejection boundary, name the debug host and rendered-outcome readout policy, bound role proof, and remove repeated wording. This is plan revision authority, not Gate 1 implementation approval.",
    "Owner selected the recommended replay disposition on 2026-12-25: select Chicago in MainActivity before replay, then recapture fixture FOG. The installed fixture FOG capture now shows Chicago labels at 2026-10-28T14:00:00Z.",
    "Owner selected on 2026-12-25 to align the fixture with Park ordering: draw Background before Sky in the fixture, preserve Park unchanged, then rebuild and recapture Sun and FOG evidence.",
    "Owner selected on 2026-12-25 to reproduce and retain the temporary 886 × 1774 mask injection, recapture the fallback after the order correction, remove the injection, rebuild clean, and refresh Sun/FOG evidence.",
    "Owner selected on 2026-12-25 to temporarily enlarge the Android display to reach the fixture selector, then restore the native 1440 × 2960 display before capturing evidence.",
    "Owner selected reproduction and recapture to resolve the mismatch between fallback and clean selected instants.",
    "Owner selected the Pixel recapture at 7:19:18 AM MST. Recreated the injected fallback and captured clean Park baseline, fixture Sun, and default Urban Park return at the same instant.",
    "Owner selected on 2026-12-26 a slice-scoped .gitignore allowlist for only the behavior/UI board Markdown notes, SVG sources, and rendered PNGs. Capture and deprecated attempt files remain ignored; the UI board SVG embeds its display-size previews so the tracked board renders without capture files.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-26; each board fingerprint covers its Markdown note, SVG source, and rendered PNG.",
    "Owner selected on 2026-12-26 to use the existing cycle-tool publication flow: advance the roadmap status, record OX-WORLD.3 as DONE in the prepared closeout, and require a separate exact Gate 3 approval before commit or push."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Cycle 238 intake and dependency check recorded.",
    "Recorded OX-WORLD.3 scope, dependencies, and trusted fixture candidate.",
    "Confirmed behavior and UI artwork documentation will follow implementation at Gate 2.",
    "Completed bounded plan, independent plan review, and context audit for OX-WORLD.3.",
    "Revised the Gate 1 plan using the owner's selected first-audit resolutions; exact plan approval remains pending.",
    "Revised the same Gate 1 plan using the owner's selected follow-up audit resolutions and source/board evidence.",
    "Owner approved the exact FINAL plan at .codex/plans/238-ox-world3-independent-world-composition.md and authorized OX-WORLD.3 implementation on 2026-12-25.",
    "Implemented the typed registered-world boundary, independent fixture declaration/runner, and screen-host fallback; focused debug build/install passed on Pixel 3 XL with clean APK SHA-256 c41e93c36cab916875f6d3048feb7c2a7d6c2e5c65250cf9034531f3c5df564a.",
    "Captured the temporary 886 × 1774 required-mask rejection to First City, removed the injection, and captured the clean matched Phoenix Sun fixture and fixture → Park return at 2026-12-18T17:09:29Z.",
    "Activated the OX-ATM.6 Chicago FOG replay through the in-app #DEBUG route; installed UI evidence exposes the replay and 9:00 AM CDT FOG while retaining Phoenix display labels. Paused for owner disposition before fixture FOG capture.",
    "Selected Chicago in MainActivity before reactivating the OX-ATM.6 Chicago FOG replay, then captured and verified the clean fixture at 2026-10-28T14:00:00Z with Chicago sign/hit-zone labels and APK SHA-256 c41e93c36cab916875f6d3048feb7c2a7d6c2e5c65250cf9034531f3c5df564a.",
    "Final source review found a sky/background role-order difference between the fixture and Park after the Chicago FOG recapture. Paused before Gate 2 documentation to obtain owner disposition because matched palette evidence would otherwise confound palette and pass order.",
    "Applied the owner-selected fixture order correction: BACKGROUND now precedes SKY_UNDERLAY in catalogWorld3FixtureRoleOrder; Park remains unchanged. Rebuild/install and matched Sun/FOG recaptures are pending.",
    "After the owner-selected fixture pass-order correction, captured a matched Phoenix Sunny Park baseline and corrected fixture at 2026-12-18T17:12:08Z, then returned to Park at the same selected instant; all three captures use clean APK SHA-256 67e93ca9c9f75a24a1d2e31bead82113d5471497166f1c6ebb8d3711e4b64376.",
    "Selected Chicago in MainActivity before reactivating the OX-ATM.6 replay, then captured corrected fixture FOG at 2026-10-28T14:00:00Z with Chicago signs, DEMO DATA / REPLAY, FOG source code 45, and clean APK SHA-256 67e93ca9c9f75a24a1d2e31bead82113d5471497166f1c6ebb8d3711e4b64376.",
    "Recreated and retained the exact temporary mask injection as captures/mask-mismatch-injection.patch, then built and installed its debug APK (SHA-256 fff82bd10c8fdf38c11ad5b0932c83b0c54d4dbf6a169e49d4b1be9287cb30e9). Repeated Settings-list swipes did not reveal the fixture selector; no fallback capture was taken from this build.",
    "Owner selected the temporary taller-display route for fixture selection; implementation resumed with the retained mask injection installed.",
    "Captured the corrected-order injected fallback at Phoenix Sun, 2026-12-18T14:18:29Z, with First City fallback, native display size, retained injection source, and installed APK SHA-256 fff82bd10c8fdf38c11ad5b0932c83b0c54d4dbf6a169e49d4b1be9287cb30e9.",
    "Reversed only the mask injection and rebuilt/installed the clean APK with SHA-256 67e93ca9c9f75a24a1d2e31bead82113d5471497166f1c6ebb8d3711e4b64376. Recaptured Park baseline, valid fixture Sun, and Park return at Phoenix 2026-12-18T14:17:58Z using the native display. The 31-second mismatch remained open pending exact-time recapture.",
    "On 2026-12-26, rebuilt and installed the retained mask injection (SHA-256 fff82bd10c8fdf38c11ad5b0932c83b0c54d4dbf6a169e49d4b1be9287cb30e9), recaptured the First City fallback at 2026-12-18T14:19:18Z, restored the source, and rebuilt/installed the clean APK (SHA-256 67e93ca9c9f75a24a1d2e31bead82113d5471497166f1c6ebb8d3711e4b64376). Clean Park baseline, OX-WORLD.3 fixture Sun, and default Urban Park return captures all show 2026-12-18T14:19:18Z on the native 1440 × 2960 display. Chicago FOG remains verified at its existing 2026-10-28T14:00:00Z capture with the same clean APK identity.",
    "Prepared the complete Gate 2 documentation candidate: implementation review, resolved role matrix, two-caller trace, 20-resource ledger, OX-PACK.1 handoff, editable/rendered behavior and UI artwork boards, and linked installed evidence. Cross-checked every ledger PNG dimension, file size, and SHA-256; rendered both SVG boards and resolved all package Markdown links. Owner documentation approval is pending.",
    "Applied the owner-selected board-only allowlist. Verified the six board files are visible to Git while README/support docs and all captures remain ignored; regenerated the self-contained UI artwork board SVG/PNG. Documentation package awaits Gate 2 owner approval.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Recorded the owner-approved Gate 2 behavior and UI artwork packages, including all six artifact fingerprints.",
    "Closed slice OX-WORLD.3 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-mask-mismatch-fallback.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-mask-mismatch-fallback.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-mask-mismatch-fallback.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-sun-final.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-sun-final.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-sun-final.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-return-final.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-return-final.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-return-final.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fog-replay-location-label-mismatch.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fog-replay-location-label-mismatch.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fog-replay-location-label-mismatch.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-fog-final.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-fog-final.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/fixture-fog-final.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-order-aligned.json",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-order-aligned.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/park-sun-order-aligned.xml",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/captures/mask-mismatch-injection.patch",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/README.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/implementation-review.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/fixture-role-matrix.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/two-caller-source-trace.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/resource-ledger.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ox-pack-1-handoff.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.svg",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.svg",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.png",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/ui-artwork-board.md",
    ".codex/history/238-ox-world3-independent-world-composition.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/238-ox-world3-independent-world-composition.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Plan facts and proposed fixture

- OX-WORLD.2, OX-SKY.2, and OX-ATM.7 are DONE. The current app uses `SceneDescription` and `drawScene` for ordered execution, `ScenePlaneStack`/`ScenePlaneTransform` for registered planes, and scene-core light/receiver helpers. The Park renderer still owns a Park-specific layer enum and resource IDs in `AtmosphericScene.kt`.
- OX-WORLD.2 registered the 887 × 1774 Park Background, Middleground, Foreground matte, and walkway mask. Its receiver source/alpha clipping, required-resource rejection before Park draw, and First City fallback are accepted. OX-SKY.2 approved a fixed debug-only `SelectedTimeSkyPalette` variation (`skyTint 0x663D638E`, `horizonTint 0x66C28368`); it did not add a public profile format.
- **Fixture provenance for Gate 1 review:** use those existing four registered images in a separately selected trusted fixture declaration and apply the accepted alternate sky palette. This proves that a second declaration can use the shared interface and runner. It does not prove binding different physical art or an independent visual style; the OX-PACK.1 handoff must name that limit. Do not derive new PNGs or use First City images, whose 1024 × 1536 grid is incompatible with this receiver mask.
- Put one fixture option in the existing `CatalogSettingsScreen` Development worlds list and show a small proof label in the scene. `CatalogTimeLabScreen`/`CatalogWorldChoice` remain the selection host. The fixture is app-owned and has no persistence or release choice.

### Scope and implementation sequence

1. Inventory the required resources, selected-time owners, and the bounded role matrix below. Use the OX-WORLD.1/.2 registration boards and OX-SKY.2/OX-ATM.6 installed boards as candidate-state evidence; confirm those states can be selected through the final fixture route.
2. Add a fixture-owned declaration for the decoded 887 × 1774 Background, Middleground, Foreground matte, walkway mask, measured walkway bounds, and fixed packed-ARGB sky pair. Extract only neutral positive/equal-plane and same-grid receiver/bounds validation from `UrbanParkSceneResources` into an internal registered-plane/receiver type. Keep the accepted exact Park walkway bounds check in the Park adapter and apply those same measured bounds in the fixture declaration. Both declarations use `ScenePlaneStack.centerCropTransform`; neither bypasses validation. Resolve the fixture declaration before choosing its screen readout host or assembling any fixture `SceneEntry`.
3. Extract the thin typed drawing contract below. Park retains `UrbanParkComposition.layerOrder`, its grade values and response/anchor resolution. The fixture owns a separate ordered role list and supplies the same accepted art parameters from its local adapter. Each adapter assembles one `SceneDescription` and calls `drawScene` once. Existing sky, celestial, atmosphere, painted facts, banner, and post-run ambient callbacks stay world-local at their accepted positions; trace any draws that already occur after `drawScene`. A required declaration failure selects `CatalogAtmosphericScene` with the same selected `FirstCityComposition` before any fixture entry.
4. Add a debug-only `CatalogWorld` fixture choice through `CatalogSettingsScreen`'s existing Development worlds list and `CatalogTimeLabScreen`'s `selectBuiltInWorld` branch. Resolve either valid fixture or First City fallback before the screen computes readout and gesture policy. A valid same-art fixture uses the Park painted-fact host: mural, location/date signs, wind banner, their Canvas semantics and location hit zone, and Park's existing hourly tap behavior. A rejected fixture uses the generic First City readout and gestures so its facts are visible. The Park branch and default selection retain their current policy. The accepted alternate sky pair changes only the fixture underlay appearance.
5. Trace both drawing-seam callers and complete the role matrix with demonstrated, retained local, and unobserved results. Produce an OX-PACK.1 handoff for geometry, assets, palette candidates, app-owned defaults, costs, and the unproven different-art binding. Do not define a public schema.

### Typed seam and failure boundary

- Proposed internal types `RegisteredWorldPlanes` and `RegisteredSceneReceiver` carry `ScenePlaneStack` and one typed foreground receiver with `ScenePlane`, `ImageBitmap` image/mask, and `IntRect` bounds. Registration checks positive equal plane dimensions, mask/image grid equality, and in-image nonempty bounds before returning a value. Park's exact `UrbanParkSolarMaskBounds.walkway` identity remains in its adapter; no Park resource ID, layer enum, or anchor is stored in the neutral result. The fixture declaration owns the four drawable IDs, accepted bounds, and exact `SelectedTimeSkyPalette` pair. These are internal app types, not public pack types.
- Proposed internal `drawRegisteredPlanePass`, `drawRegisteredDirectionalReceiverPass`, and `drawRegisteredContactPass` receive the validated stack/receiver, one `ScenePlaneTransform`, a `ScenePlane` plus optional resolved `Brush` for each plane pass, and already eligible directional values (`Color` tint, intensity, cloud attenuation, optional `ScenePlaneDirectionalShadowFootprint`/`ScenePlaneDirectionalShadowProjection` and contrast values) or `ScenePlaneContactShadow` values for receiver passes. They delegate to existing `drawScenePlane`/`drawScenePlaneWithGrade`, `drawScenePlaneDirectionalResponse`, and `drawScenePlaneContactShadows`. They have no forecast, selected-time, resource-ID, `UrbanParkLayer`, or Park-anchor input. Adapters decide whether and where each typed pass enters their own ordered `SceneEntry` list; they resolve weather, eligibility, grades, shadow/contact art, and world-local callbacks outside the seam.
- A fixture-only debug injection replaces the declaration's otherwise valid walkway mask with an in-memory 886 × 1774 mask. Neutral registration must reject its grid before fixture entries or a fixture Canvas exist. The resolved outcome passed to the host is First City using the already selected `FirstCityComposition`; the host then shows generic facts. Record the injection, installed fallback capture, selected instant, and injected APK identity. Remove the injection, rebuild, and capture the valid final candidate. This proves mismatched-mask rejection for the fixture declaration; other required failures receive source-path review and are not claimed as installed observations.

### Role and failure contract

The first two installed proof candidates are the Sun-visible Phoenix instant from OX-WORLD.1 and the event-authorized Chicago FOG replay from OX-ATM.6. The FOG replay has an existing `DebugCatalogActivity` activation route; after activation, select the fixture in Development worlds. Confirm both states in the installed fixture path before capture. If either cannot be selected, record the specific access limit and obtain owner disposition before claiming the corresponding exit criterion. "Optional" means the selected source state does not request a role or its app-owned art is unavailable; it never relaxes a required plane or mask.

| Role | Owner, pass, and failure or omission rule | Minimum evidence classification |
| --- | --- | --- |
| Three planes and walkway receiver | Fixture declaration validates required images/mask/bounds before screen-host resolution; its adapter places plane, directional response, and fixed-contact passes in the accepted order. A required decode or registration failure uses the First City outcome. | Demonstrated in installed Sun fixture and fixture-only mismatched-mask fallback; resource ledger and both call-site traces. |
| Alternate sky | Fixture declaration requires exactly `skyTint=0x663D638E` and `horizonTint=0x66C28368` as packed ARGB `Int` values; a missing or different pair rejects the declaration. Existing weather sky and selected-time frame remain authoritative; missing sky/frame uses the OX-SKY.2 base-sky/`drawCityWorld` fallback without synthesizing lighting. | Demonstrated at the Sun instant against matched Park; declaration and underlay source trace. |
| Sun cue and walkway solar response | `FirstCityComposition` supplies the cue; existing environmental lighting and Park-art response/anchor policy resolve eligible values in each local adapter before the typed receiver pass. Ineligible source omits the directional pass, retaining ordinary grade and fixed contacts. | Demonstrated at the Sun-visible instant; cite OX-WORLD.2 no-source evidence for unchanged eligibility and record fixture no-source as unobserved unless captured. |
| Moon and stars | `FirstCityComposition` supplies cues; existing Park-local Moon art and star callbacks keep their order. Ineligible cues omit their passes. The lunar body is generated asynchronously and can be absent; missing generated body omits that body draw. A failed optional glow-bitmap decode omits the glow draw without changing cue or receiver eligibility. | Retained local and source-traced; mark installed Moon/stars unobserved unless an additional supported state is captured. OX-WORLD.1 Moon evidence remains a Park reference. |
| Fog or haze | Existing selected event authorizes the distant veil after Background; supported visibility changes strength but cannot create the role. No qualifying event omits it. | Demonstrated in the fixture at the OX-ATM.6 FOG replay candidate; source trace and predecessor no-event board cover the omission rule. |
| Clouds | Existing selected symbol/visibility selects zero to three Park-local cloud layers. Keep the accepted layer-1 fallback when clouds are visible during rain/snow without a symbol-selected layer. The four artwork variation slots keep their indices; a missing optional master or ambient mask omits only that selected variation's artwork. | Retained local and source-traced; mark installed layers unobserved unless present in the two selected captures. |
| Rain or snow | Existing `FirstCityComposition` precipitation decision selects far/near Park-local fields. Unsupported precipitation omits both; missing cloud art cannot change the decision. | Retained local and source-traced; mark installed fields unobserved unless present in selected captures; cite OX-ATM.7 predecessor evidence for the unchanged Park route. |
| Painted facts and Park accents | Park-local adapter retains mural, location/date signs, wind banner, blue-wall response, casters, contacts, and emitters where source-authorized. A missing optional blue-wall, caster, or emitter bitmap omits only its local artwork operation; fixed typed contacts remain eligible. Only walkway plane/receiver operations enter the neutral seam; no Park IDs or anchors enter it. | Demonstrated painted facts and hit-zone semantics in valid fixture; trace accents as retained local and mark unobserved installed roles individually. |

The fixture has no imported optional bitmap fields. Its adapter uses nullable guarded decode for requested app-owned bitmap roles before their callbacks; it keeps cloud variation indices stable rather than compacting a failed slot. The generated lunar body retains its existing nullable result. Adapt a local draw helper only where needed to accept an absent optional image; the current Park renderer's eager `ImageBitmap.imageResource` calls and valid-art output retain their accepted behavior. Source review records the exact optional resources and callback boundaries actually used by the fixture.

### Exclusions and invariants

- No new landscape art, conversion of other worlds, second weather decision, general scene graph, public pack contract, installer, persistent selection, or release activation. OX-PACK and OX-RUN own those later changes.
- Preserve selected-time and weather authority, Park and other-world routes, location/catalog state, exact facts, timeline layout, and gestures. The screen host follows the resolved valid-fixture or First City fallback outcome before it chooses painted or generic readouts; it never shows both.
- Keep the 887 × 1774 source grid, one center-crop transform, mask/source-alpha clipping, natural-source eligibility, fixed contact-shadow policy, and Park pass order. The sky pair affects appearance only.
- Any change to Park's accepted fallback, or a need for broad renderer conversion or a new weather route, returns to Gate 1 with the exact dependency.

### Proposed acceptance

1. Source review shows the fixture's required asset and sky declaration resolved before screen-host choice, fixture Canvas, or `SceneDescription` construction. A temporary fixture-only 886 × 1774 walkway mask produces an installed First City fallback capture with the same selected instant and visible generic facts. Save its APK identity and injection source; remove the injection, rebuild, and capture the valid final candidate. Source review covers other required failure paths and conditional role omissions without claiming they were injected.
2. The valid installed fixture renders three registered planes, an eligible walkway solar response, and the alternate sky pair. Its debug label identifies it. A two-caller trace names the neutral registration type, typed draw inputs, adapter-owned ordered entries, one `drawScene` call per adapter, and any retained post-run local draws. Shared code has no Park ID, layer enum, anchor, or weather interpretation.
3. Matched Park/fixture Sun captures and a fixture FOG capture satisfy the minimum celestial and atmosphere observations in the role matrix. Record each other role as retained local or unobserved with its source owner and predecessor reference. If either minimum state is unavailable through the final installed fixture path, record why and request owner disposition before exit.
4. A fixture → Park return preserves the selected instant, location, facts, timeline and gestures. Valid fixture captures show painted facts, Canvas semantics and location hit zone without duplicate generic overlays; the failure capture shows the generic First City readout. One matched Park before/after capture covers the changed seam; cite predecessor evidence for untouched roles.
5. The resource ledger records source dimensions, hashes, decoded estimates and ownership. The OX-PACK.1 handoff identifies interface behavior proved here and labels different-art binding unproven.

### Proposed Gate 1 verification authorization

- Source review and resource inspection: targeted `rg`, file inspection, `identify`, `sha256sum`, and decoded-pixel estimates; trace neutral registration, both typed draw callers, the role matrix, draw order, screen-host outcome, and selected-time owner. Inspect optional bitmap loading only for roles the fixture actually requests.
- Focused debug build/install and actual device captures: compare Park baseline/candidate and valid fixture at one matched Sun-visible instant; capture fixture FOG, the temporary mismatched-mask First City fallback, and a fixture → Park return. Save each PNG, selected-state metadata, UI hierarchy, and APK identity. Inspect receiver alignment, sky distinction, facts, semantics/hit zone, timeline responsiveness, and gesture ownership. OX-WORLD.1 Sun and OX-ATM.6 FOG are candidate states; confirm availability in the installed fixture route before using them. Capture no broader weather matrix unless a concrete acceptance gap requires owner disposition.
- No automated tests are proposed or authorized by this draft. No broad system/device, RTL, or TalkBack matrix. Record each actual command and PASS/FAIL/NOT RUN. Gate 2 behavior and UI artwork boards are generated from implemented behavior and installed output, then reviewed as one complete package.

### Evidence targets and context budget

- `.codex/test-artifacts/238-ox-world3-independent-world-composition/README.md`, fixture declaration and resolved role matrix, two-caller source trace, resource ledger, OX-PACK.1 handoff, valid/failure installed captures with metadata/UI hierarchy and APK identities, and Gate 2 behavior and UI artwork boards.
- `.codex/history/238-ox-world3-independent-world-composition.md` and archived plan at closeout; publication through Gate 3 only after Gate 2 approval.
- Execution read set: this plan; OX-WORLD.1/.2, OX-SKY.2 and OX-ATM.6/.7 evidence summaries and boards; `SceneDescription.kt`, `ScenePlaneStack.kt`, `ScenePlaneGrade.kt`, `ScenePlaneDirectionalResponse.kt`, `ScenePlaneDirectionalShadow.kt`, `UrbanParkSceneResources.kt`, `UrbanParkComposition.kt`, `SelectedTimeLighting.kt`, `UrbanParkDirectionalSolarResponse.kt`, targeted `AtmosphericScene.kt` ranges, and World/readout branches of `CatalogTimeLabScreen.kt` and `CatalogSettingsScreen.kt`. Read selected ranges of large UI files. Estimate 12–20k input and 12–20k output tokens for implementation, evidence, and correction; checkpoint before expanding the read set to preserve the roadmap's context reserve.

### Remaining execution risks

- The current Park draw loop mixes common operations with Park art and data surfaces. If the thin seam requires broad conversion, report the exact blocker at Gate 1.
- The installed fixture route may not expose the selected Sun or FOG proof state. Record the access limit and obtain owner disposition before claiming the affected exit criterion.
