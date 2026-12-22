# Cycle plan — 227-ox-atm3-cloud-lighting

State: CLOSED
Plan maturity: FINAL
Cycle ID: `227-ox-atm3-cloud-lighting`
Roadmap items: OX-ATM.3
Objective: Integrate Park cloud illumination through the accepted shared lighting state, first making the response work with the current visible cloud treatment, then revisiting artwork and lighting together after the response is demonstrable.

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
  "cycle_id": "227-ox-atm3-cloud-lighting",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.3",
      "depends_on": [
        "OX-ATM.2"
      ],
      "status": "DONE",
      "exit": "Park cloud artwork responds to the accepted selected-time shared-lighting contract. An initial working response is established with the currently visible Compose treatment. After the owner reviews that installed proof, the already-approved OX-ATM.2 neutral masters are integrated as the final artwork without a new art-direction revision. Each master has a separately registered grayscale response mask; master alpha remains coverage only, and mask values weight only the selected-time ambient tint/strength, with no physical optical or normal claim. No independent solar/lunar/time classifier is introduced. Representative day, twilight, and night selections show coherent response without baked illumination or tint leaks. Alpha, celestial occlusion, layer order, top-40% clipping, UI readability, existing role counts, geometry, tracks, and wrap behavior are preserved; no double rendering or duplicate attenuation occurs. One cached decode per master and response mask stays within a 10 MiB aggregate RGBA_8888 decoded budget, with no bitmap decode in the draw pass. The initial and final installed captures use matched selected-time states and baseline/reference; cite unchanged role and timeline evidence. Automated tests require separate explicit owner authorization.",
      "outcome": "Implemented and verified the approved selected-time cloud response; Gate 2 documentation was owner-approved and the exact approved candidate was published to origin/main as 0fa2cb836ef456e375a4e9dc828c5858a0d4fda7.",
      "evidence": [
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.md",
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.md",
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-day.png",
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-twilight.png",
        ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-night.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Owner",
      "approved_on": "2026-12-21",
      "sha256": "2d46f2b9b3bb4f3b205d8bc7e34663074c8f9ac3124b97eeb36aced52ac09769",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
        "approved": true,
        "artifacts": [
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
            "sha256": "056bdab9f14041f06e33b231b65e61c27103319ab00388c8fb1379acdcaf36a5"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.md",
            "sha256": "03c8925bc0ab335423e4babcdab0323fa9fd667af8b88bee74a1fc1ac3a5900b"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.svg",
            "sha256": "d137d95ecd328b19fd08973d18c8ea58f1fc0158b40ba4cc9219f85313abab62"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.png",
            "sha256": "29aafbc9f6efaa356acd11afc7cc1d03c3cc3b4ecdb64bcdd52680e7771f599b"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-day.png",
            "sha256": "0e3bccec7d1fca84f5a4c219ab7d79807d97440e3dc543c5001117286434e8da"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-twilight.png",
            "sha256": "cbc658aa9a9a4c479c687990c038cfb6667129151980de54b483f24d07017f75"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-night.png",
            "sha256": "fee5a9b6a4ab9c7923e04a814be8b761cb7dbd2d80670cac056c71849df64b19"
          }
        ],
        "rejections": [],
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21"
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
        "approved": true,
        "artifacts": [
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
            "sha256": "056bdab9f14041f06e33b231b65e61c27103319ab00388c8fb1379acdcaf36a5"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.md",
            "sha256": "46736cdab2d1d84c9401a49a2e07f5d0090ca004600b85b9624fa760bfd3d28b"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.svg",
            "sha256": "79597ec39c6d2e9bc1650220d16a538fd286736755fd08bf8486ed10f9263acb"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.png",
            "sha256": "925a1c4b79144fb1fe3a1689c3f9f1ece622e4f97a43f4759fdd983f81fbeada"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-day.png",
            "sha256": "0e3bccec7d1fca84f5a4c219ab7d79807d97440e3dc543c5001117286434e8da"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-twilight.png",
            "sha256": "cbc658aa9a9a4c479c687990c038cfb6667129151980de54b483f24d07017f75"
          },
          {
            "path": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/final-night.png",
            "sha256": "fee5a9b6a4ab9c7923e04a814be8b761cb7dbd2d80670cac056c71849df64b19"
          }
        ],
        "rejections": [],
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-21"
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "Owner",
      "approved_on": "2026-12-21",
      "scope_sha256": "ed39568b8fe55ffc4eafb8539f97278f90fbba81ae0cf025a5b2a60d167b7e31",
      "commit": "0fa2cb836ef456e375a4e9dc828c5858a0d4fda7",
      "remote": "origin",
      "branch": "main"
    }
  },
  "closeout": {
    "closed_on": "2026-12-21",
    "summary": "Completed OX-ATM.3 and published the owner-approved implementation and evidence candidate to origin/main.",
    "verification": [
      "PASS — approved commit 0fa2cb836ef456e375a4e9dc828c5858a0d4fda7 is present on origin/main.",
      "PASS — selected day, twilight, and night evidence and Gate 2 boards were owner-approved.",
      "NOT RUN — automated tests; not authorized."
    ],
    "evidence_directory": ".codex/test-artifacts/227-ox-atm3-cloud-lighting/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "227-ox-atm3-cloud-lighting",
  "slice_ids": [
    "OX-ATM.3"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.png",
    ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate3_publication_approved",
    "gate3_publication_verified"
  ],
  "decisions": [
    "Owner direction: establish the ambient lighting path with current visible artwork, review the installed proof, then integrate the already-approved OX-ATM.2 masters as final artwork without a new art-direction revision.",
    "Cloud response is limited to the existing selected-time sky/horizon tint and ambient intensity, weighted by separately registered grayscale masks; cloud alpha remains coverage only, with no directional response contract."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Recorded OX-ATM.3 as the owner-selected single-slice cycle after published OX-ATM.2; confirmed dependency and three-gate profile.",
    "Resolved plan review findings by specifying the accepted OX-ATM.2 masters as final artwork, defining the ambient cloud response and missing-input behavior, bounding cached resource use, and adding an owner review pause after the initial installed proof.",
    "FINAL plan prepared for Gate 1 owner review; no implementation or automated tests run.",
    "Installed final day, twilight and night proof on Pixel 3 XL; assembled and installed the debug app; captured final accessibility/UI metadata.",
    "Recorded Gate 2 behavior and UI/artwork evidence package and owner approval.",
    "Prepared the cycle history and archived plan for Gate 3 review; publication approval remains pending.",
    "Published approved commit 0fa2cb836ef456e375a4e9dc828c5858a0d4fda7 to origin/main and verified the remote ref.",
    "Recorded actual publication result and closed OX-ATM.3."
  ],
  "evidence": [
    ".codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md",
    ".codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.md",
    ".codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.md"
  ],
  "next_stage_read_set": [],
  "next_action": "Cycle closed; no dependent slice was activated."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Intended outcome

Give the existing Park cloud layers a selected-time response derived from the accepted shared environmental lighting state. Start by proving a working response with the cloud appearance currently rendered in the app. Pause for owner review of the installed proof before integrating the already-approved OX-ATM.2 neutral masters as the final artwork. Keep artwork and response independently replaceable so visual iteration does not require replacing the shared lighting contract. No new art direction or replacement artwork is part of this slice.

### In scope

- Trace the `AtmosphericScene` Park cloud draw route and its current daylight input, then connect cloud rendering to the accepted selected-time ambient projection: `SelectedTimeLightingFrame` supplies the existing sky/horizon tint and `EnvironmentalLightingState.ambientIntensity` supplies normalized selected-time strength. Missing selected-time projection preserves the neutral asset appearance; the cloud route must not fall back to `clouds.daylight` or create a clock/time classifier.
- Establish an initial working cloud response on existing cloud instances and current visible artwork before replacing the Compose forms with the approved masters.
- After the initial installed proof, pause for owner review. Then integrate the existing approved OX-ATM.2 masters as final artwork and tune the same ambient response against them. Preserve their approved nominal registration and coverage-only alpha. Add one 1024 × 320, 8-bit grayscale response mask per master, registered to that master's full raster and nominal source rectangle: 0 means no ambient tint response and 255 means full authored response weight. The mask is artistic weighting only; it does not encode cloud thickness, normals, or measured light. No directional response mask is in scope; solar/lunar directions remain unconsumed because no accepted cloud receiver-direction contract exists.
- Cache at most one decoded instance of each master and response mask (5 MiB master budget plus 5 MiB for four masks if decoded as RGBA_8888; 10 MiB aggregate decoded maximum). Do not rely on platform-specific grayscale decode allocation; perform no bitmap decoding in the draw pass. Keep asset registration/resource handling bounded.
- Preserve the three stable cloud identities, current weather-to-role counts, normalized placement, size, travel rates, selected-instant offsets, repeat/wrap behavior, and Park layer order.
- Keep cloud alpha isolated to cloud coverage and effect edges. Apply the 40% sky-region clip to the complete effect, including any illuminated or softened edge. Maintain celestial occlusion and ensure middleground/foreground scene roles occlude clouds as before.
- Prepare Gate 2 behavior and UI/artwork documentation from actual implementation and installed results.

### Exclusions

- Wind movement/distribution changes, precipitation or fog, other-world migration, global lighting/shadow tuning, moon geometry, sky replacement, provider changes, fabricated weather inference, or a new solar/lunar/time classifier.
- Duplicating already accepted ground or sky attenuation through cloud alpha, changing OX-LS surface response to compensate for clouds, introducing a competing lighting contract, or drawing both legacy and replacement cloud paths for the same role.
- New shader technology, API/minimum-version changes, broad system/device matrices, automated tests, commit, or push. Automated tests remain unauthorized unless the owner explicitly adds them.

### Dependencies and source-backed interfaces

- OX-ATM.2 is DONE and published on `origin/main` at `62e02c9`; its four approved neutral masters are the final artwork for this slice, and their alpha represents coverage only.
- OX-LS.1–7 are DONE; use the accepted `EnvironmentalLightingState`, `SelectedTimeLightingProjection`, and current renderer resource ownership. Existing Park directional response helpers remain unchanged and are not cloud inputs. Do not add an independent temporal classifier.
- Cloud response contract for this slice: use `SelectedTimeLightingProjection`'s existing sky/horizon tint together with `EnvironmentalLightingState.ambientIntensity`; use the latter as the bounded selected-time strength for the neutral cloud material, weighted per pixel by the registered grayscale ambient response mask. Cloud coverage alpha remains the sole silhouette/coverage channel. The mask is not a physical optical-depth or normal map. Missing ambient/tint projection leaves the neutral master unmodified. Existing solar/lunar directional helpers remain surface-receiver owners and are not adapted for cloud sprites in this slice.
- `SceneWeatherDecision` currently supplies a clock-derived `clouds.daylight`; `drawUrbanParkCloudLayer` uses it to tint Compose-drawn storybook clouds. Replace that cloud-light input with the stated selected-time ambient contract. The cloud drawing is in `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`; role identities/order live in `UrbanParkComposition.kt`.
- Existing layers are drawn above visible Sun/Moon cues and below Park middleground/foreground roles. Preserve this ordering and the scene's selected-instant authority.

### Acceptance criteria

1. The initial working lighting path derives cloud response from the accepted selected-time ambient projection and is visible using current Compose artwork, without introducing a separate clock/time classifier or falling back to `clouds.daylight`.
2. The owner reviews the installed initial proof before the already-approved OX-ATM.2 masters are integrated as the final artwork; response is tuned against those masters and the final result is reviewed at Gate 2. No additional artwork revision is required.
3. Matched day, twilight, and night states show response from the projected sky/horizon tint and ambient strength without baked directional illumination, tint leaks, or duplicate ground/sky attenuation. Missing projection preserves neutral master color.
4. Cloud alpha preserves transparent coverage, celestial occlusion, scene depth, the top-40% clip including response edges, UI readability, and existing weather-role counts. Each grayscale response mask matches its master's dimensions and nominal registration and affects only the cloud's ambient tint response.
5. At identical selected instants, cloud identity, placement, size, and track offsets/wrap remain unchanged; no duplicate render path exists for any role.
6. At most one cached decoded instance of each approved master and registered grayscale response mask is used (5 MiB master plus 5 MiB mask decoded maximum when both are RGBA_8888); bitmap decoding does not occur in the draw pass. Initial and final captures use the same installed device and matched selected-time states for owner comparison.
7. The installed initial proof is presented to the owner before final master integration. The final cloud-light transition is captured with a matched baseline/reference. Evidence identifies selected-time state, alpha/sky-band boundary, celestial occlusion, unchanged role mapping, and unchanged timeline authority.

### Verification proposed for Gate 1

- Inspect the current cloud route, shared light owner, and resource loading path; record source evidence for no independent classifier and no duplicate attenuation.
- Build/install the initial ambient response on the current Compose treatment and capture matched selected-time day, twilight, and night states plus a baseline/reference. Present this installed proof to the owner and pause before integrating the final masters.
- After owner review, integrate the approved OX-ATM.2 masters without changing their art direction or coverage-alpha meaning; tune the same response and capture the final states on the same device with matched inputs. Review alpha/sky-band boundary, celestial occlusion, readability, role counts, and fixed-input geometry/track behavior.
- Record response-mask registration/channel meaning, cache ownership, decoded-memory bounds, and confirmation that bitmap decode is outside the draw pass. Preserve the initial and final captures and a concise evidence README under `.codex/test-artifacts/227-ox-atm3-cloud-lighting/`.
- Do not run automated tests unless the owner explicitly authorizes them. No broad accessibility, localization, RTL, or device matrix is included.

### Risks and unresolved details

- The owner review after the initial installed proof decides whether the ambient response is acceptable before integrating the existing approved OX-ATM.2 masters and adding registered ambient response masks. If feedback asks for new art direction, a directional cloud receiver/mask contract, materially different role mapping, or scope beyond Park cloud assets and ambient response tuning, return to Gate 1 before implementation expands.
- Verify that any soft illumination edge remains inside the existing sky-band clip and does not contaminate celestial, sky, or ground rendering.

### Evidence targets

- `.codex/test-artifacts/227-ox-atm3-cloud-lighting/README.md`
- Matched installed captures for the initial working response and owner-reviewed final integration of the approved OX-ATM.2 masters, with state/selected-time identity and visible alpha/occlusion boundary.
- Gate 2 behavior and UI/artwork boards showing final actual implementation and installed results; cycle history records actual verification and limitations.

### Plan boundary

This plan uses the current Compose treatment for the initial ambient-response proof, then integrates the already-approved OX-ATM.2 masters as final artwork after owner review of that proof, with separately registered grayscale ambient response masks. It does not introduce new artwork or a directional response contract. Gate 1 approval is required before implementation. Gate 2 approval applies to the complete final documentation package. Publication remains a separate Gate 3 decision.
