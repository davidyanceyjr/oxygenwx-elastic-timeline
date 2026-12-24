# Cycle plan — 234-ox-sky1-sky-palette

State: CLOSED
Plan maturity: FINAL
Cycle ID: `234-ox-sky1-sky-palette`
Roadmap items: OX-SKY.1
Objective: Declare reusable selected-time sky palette and projection ownership for the existing Park scene.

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
  "cycle_id": "234-ox-sky1-sky-palette",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-SKY.1",
      "depends_on": [
        "OX-ATM.7",
        "OX-134"
      ],
      "status": "DONE",
      "exit": "One sky appearance route receives the accepted time/light state with bounded finite palette values and explicit unknown fallback. Matched Park day/twilight/night plus a source-derived missing-input check preserve six-mode meaning, smooth selection, celestial visibility and existing clouds/readability. Existing non-Park route remains unchanged unless approved minimal parameter reuse is necessary. No competing source classifier or full-screen color wash.",
      "outcome": "The accepted SelectedTimeLightingProjection remains the sole six-mode authority and carries a bounded SelectedTimeSkyPalette consumed by Park through the existing BACKGROUND draw. The weather/local-clock sky gradient, cloud wash, later SKY_UNDERLAY, separate plane-lighting and haze owners, and timeline mechanics retain their existing roles. On Pixel 3 XL 8AKY0M32X, matched pre-change and corrected-candidate captures at the six exact OX-134 Dec. 15 instants (05:59:06, 07:28:52, 11:58:19, 16:42:03, 17:38:09, and 22:44:19 CST) had matching selection XML; full-frame normalized MAE was 0.000377–0.000385 and top-sky-crop normalized MAE was 0–0.0000044. Source review covered unavailable-input fallback. Automated tests were not run because they were not authorized.",
      "evidence": [
        ".codex/test-artifacts/234-ox-sky1-sky-palette/README.md",
        ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
        ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.dot",
        ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.svg",
        ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.png",
        ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
        ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.svg",
        ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-24",
      "sha256": "dc591cc9cfcbca0e726ca3df305ffbb79b856130925157497705575773464280",
      "authorized_verification": [
        "python scripts/dev.py run --serial 8AKY0M32X",
        "six matched-state python scripts/dev.py screenshot captures described in this plan if visible behavior changes",
        "focused selected-time scrub observation if visible behavior changes",
        "git diff --check"
      ],
      "automated_tests": "not authorized",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
            "sha256": "02d4c8287e8112c48f3414ba0423564c2f295b6f5de86f5a1ac311f3488dd4f5"
          },
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.dot",
            "sha256": "31316205d56be2662fa18eb85b513b8431a3f52e1cd0a5c060176bf5a972e806"
          },
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.svg",
            "sha256": "142d2060c2d9c55438d0ad42fb81f05b1f21e316764f84a0dac3afae0b5cc7e1"
          },
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.png",
            "sha256": "fcfda7e07fc8ae6af39f7478733664b7c57ba3b93d3965508b868edc02586f5f"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-24",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
            "sha256": "06e6e8ccf810966bd39b55bce03b77e7ad2079ba7750c65778474019d4f1b2be"
          },
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.svg",
            "sha256": "648eb89705a54b934a4bdebff8bcc8902e6fa86ce969558bdd45d8b7d30a983d"
          },
          {
            "path": ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.png",
            "sha256": "13be1ed61f4cf77ef832194b1806d79cca6be211c611365275f9c919cd5ba48d"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-24",
      "message": "feat(scene): add selected-time sky palette\n\nGate3-Cycle: 234-ox-sky1-sky-palette\nGate3-Approved-By: owner\nGate3-Approved-On: 2026-12-24\nGate3-Remote: origin\nGate3-Branch: main",
      "remote": "origin",
      "branch": "main",
      "scope_sha256": "9d9903889943d7859d0a34e322577834c45974d47eab530a8cd1cdb3828792f9",
      "tree": "e3385d36726e0c7b6e5cfe8b0cebd985edb2933d",
      "commit": "3dfe18a48f8e259e9fb344f735987cd51c460826",
      "remote_tip": "3dfe18a48f8e259e9fb344f735987cd51c460826",
      "remote_ref_verified": true
    }
  },
  "closeout": {
    "closed_on": "2026-12-24",
    "summary": "OX-SKY.1 is complete and published. The accepted SelectedTimeLightingProjection remains the sole six-mode authority and now carries a bounded SelectedTimeSkyPalette consumed by Park through the existing BACKGROUND draw. The weather/local-clock sky gradient, cloud wash, later SKY_UNDERLAY, and separate lighting and haze owners retain their existing roles. Same-device matched captures at all six exact OX-134 Dec. 15 selected instants, with matching selection XML, support preservation of the existing Park appearance. Source review records the missing-input fallback. Automated tests were not run because they were not authorized.",
    "verification": [
      "Corrected candidate: `python scripts/dev.py run --serial 8AKY0M32X` — PASS; debug build, install, and launch. The pre-change archive baseline also built, installed, and launched after copying the existing local.properties; its first clean-archive build attempt failed because local.properties was absent.",
      "Six exact OX-134 Dec. 15 selections (05:59:06, 07:28:52, 11:58:19, 16:42:03, 17:38:09, and 22:44:19 CST): PASS; pre-change and corrected-candidate screenshots and matching selection XML were captured on Pixel 3 XL 8AKY0M32X. Full-frame normalized MAE was 0.000377–0.000385; top-sky-crop normalized MAE was 0–0.0000044.",
      "Focused selected-time timeline scrub to the exact Dec. 15 instants and XML selection checks: PASS.",
      "Missing/incomplete selected-time and missing weather-sky fallback: source review PASS; no installed missing-input capture was run.",
      "Corrected Gate 2 behavior and UI artwork packages: owner-approved 2026-12-24; fingerprints retained in the archived plan.",
      "Gate 3 publication: owner-approved exact candidate; commit `3dfe18a48f8e259e9fb344f735987cd51c460826` pushed to `origin/main`. `git ls-remote origin refs/heads/main` returned that exact commit.",
      "`python -B scripts/dev.py workflow` — PASS after closeout.",
      "`git diff --check` — PASS after closeout.",
      "Automated tests — NOT RUN; not authorized."
    ],
    "evidence_directory": ".codex/test-artifacts/234-ox-sky1-sky-palette/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "234-ox-sky1-sky-palette",
  "slice_ids": [
    "OX-SKY.1"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.dot",
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.svg",
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.png",
    ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
    ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.svg",
    ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.png"
  ],
  "completed_gates": [
    "gate1_plan_approved_for_fingerprint_dc591cc9cfcbca0e726ca3df305ffbb79b856130925157497705575773464280",
    "gate1_implementation_authorized",
    "gate2_documentation_prepared",
    "gate2_documentation_approved",
    "gate2_prior_package_superseded_after_matched_capture_review",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate3_publication_approved_by_owner_on_2026-12-24",
    "gate3_published_commit_3dfe18a48f8e259e9fb344f735987cd51c460826_to_origin_main",
    "cycle_closeout_authorized_by_owner_on_2026-12-24"
  ],
  "decisions": [
    "No boards are a Gate 1 input under this workstream three_gate profile; behavior and UI documentation are handled at Gate 2.",
    "The selected-time six-mode projection is the only eligible mode authority; weather cloud wash remains an independent input.",
    "Installed comparisons are required only if the implementation changes visible output; if no meaningful adaptation is needed, return source evidence for owner disposition.",
    "Owner approved the exact plan fingerprint 52b507955eba3fe4b1f01e191f620959e2e28d37253bd7f15bad1bdfd3b8adfe on 2026-12-24 by directing implementation of this named final plan. Authorized checks are the listed debug run, six matched-state captures and scrub observation only if visible behavior changes, and git diff --check; automated tests are not authorized.",
    "Source order confirms the selected-time draw remains in BACKGROUND before the opaque weather SKY_UNDERLAY. The final candidate keeps that order and uses the typed palette contract without adding a visible over-base grade.",
    "The timeline initially opened on Dec 24. Repeating the OX-134 timeline swipe path reached all six exact Dec 15 reference instants, verified from selection XML before capture.",
    "The first Gate 2 package reviewed on 2026-12-24 described the superseded visible-overlay candidate; its approval and fingerprints remain under superseded_approval. The owner approved both corrected Gate 2 board packages on 2026-12-24; their current artifact fingerprints are recorded in the manifest.",
    "Paired pre-change HEAD and corrected-candidate captures at all six exact OX-134 Dec 15 instants confirm preservation of the existing Park output. Matching selection XML and near-identical full-frame and sky-crop metrics are recorded in the evidence README.",
    "The initial implementation moved the palette draw above the opaque weather sky and visibly changed output. After reproducing the exact Dec 15 selections, the draw call was restored to its original BACKGROUND pass; the later SKY_UNDERLAY remains in place.",
    "The owner directed reconciliation of the Gate 1 plan fingerprint on 2026-12-24. The bounded scope and authorized verification remain unchanged; the manifest now binds approval to exact current plan fingerprint ccb75ff76560ea87296c13cc82ea8622283026dddced2c684a880ab4a8d8e270.",
    "Owner directed Gate 3 preparation on 2026-12-24; publication approval remains pending.",
    "Owner reaffirmed Gate 1 approval on 2026-12-24 for exact current plan fingerprint dc591cc9cfcbca0e726ca3df305ffbb79b856130925157497705575773464280; scope and authorized verification remain unchanged.",
    "Owner approved Gate 3 for the exact candidate tree e3385d36726e0c7b6e5cfe8b0cebd985edb2933d and message recorded in the publication record; commit 3dfe18a48f8e259e9fb344f735987cd51c460826 is verified on origin/main.",
    "Owner authorized cycle closeout on 2026-12-24; no subsequent slice was selected or activated."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Gate 1 approved for the reconciled plan fingerprint ccb75ff76560ea87296c13cc82ea8622283026dddced2c684a880ab4a8d8e270; the owner directed reconciliation while preserving the existing scope and authorized verification.",
    "Added SelectedTimeSkyPalette as the bounded sky/horizon appearance contract and retained the existing Park draw order to preserve effective output.",
    "Final debug build installed/launched successfully; six final-build captures, actual selected-state XML, and metadata recorded under .codex/test-artifacts/234-ox-sky1-sky-palette/.",
    "The first Gate 2 behavior and UI artwork package was superseded after correction. The owner approved both corrected board packages on 2026-12-24; exact current fingerprints are recorded in the manifest.",
    "Source review confirms the final draw remains in BACKGROUND before SKY_UNDERLAY; paired captures at all six exact Dec 15 selections confirm output preservation.",
    "Captured all six exact OX-134 Dec 15 instants from the pre-change HEAD build and corrected candidate; paired XML matches selected instants and mural weather facts; full-frame and sky-crop MAE comparisons are recorded in the evidence README.",
    "Prepared revised Gate 2 behavior and installed before/after UI boards; the prior Dec 24 visible-overlay documentation is retained as superseded evidence.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 1 fingerprint reconciled, both Gate 2 boards approved, implementation evidence documented, and workflow validation passes.",
    "Recorded owner Gate 1 approval for current plan fingerprint dc591cc9cfcbca0e726ca3df305ffbb79b856130925157497705575773464280; Gate 3 remains pending.",
    "Gate 3 approved candidate published as 3dfe18a48f8e259e9fb344f735987cd51c460826 on origin/main; remote tip verified.",
    "Recorded OX-SKY.1 as DONE and archived the verified closeout and approved plan."
  ],
  "evidence": [
    ".codex/test-artifacts/234-ox-sky1-sky-palette/README.md",
    ".codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md",
    ".codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md",
    ".codex/approvals/234-ox-sky1-sky-palette-publication.json",
    ".codex/history/234-ox-sky1-sky-palette.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/history/234-ox-sky1-sky-palette.md",
    ".codex/history/plans/234-ox-sky1-sky-palette.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Cycle closed; no next slice was selected or activated."
}
```
<!-- cycle-checkpoint:end -->

## Objective and intended outcome

Make the existing selected-time lighting projection consumable by a narrow, theme-neutral sky appearance interface, with Urban Park as the current consumer. Preserve the accepted six-mode meaning and Park appearance for identical inputs. Keep palette appearance separate from weather meaning, solar-event classification, haze, celestial visibility, and world-plane lighting.

## Bounded scope

- Trace the current selected-time source through `SceneReading`, `SelectedTimeLightingProjection`, `FirstCityComposition`, and the Park `SKY_UNDERLAY`/`BACKGROUND` draw path. Record the six mode transitions, current palette/tint values, blend ownership, existing weather cloud wash, haze order, and behavior when solar events or position are unavailable.
- Define the smallest finite palette/gradient value contract needed to carry the existing selected-time sky appearance to the Park renderer. Reuse accepted six-mode projection and existing appearance values; do not add a clock, solar, weather, or day/night classifier.
- Adapt only the Park sky underlay and its direct projection seam if the inventory proves a real separation is needed. Preserve current Park output for identical selected instants and weather inputs. A bounded fallback must retain current safe behavior when selected-time lighting is unavailable.
- Keep the existing weather/local-clock sky gradient and its cloud/storm wash as the sky base. The new palette interface owns the selected-time sky and horizon tint currently drawn by `drawSelectedTimeLighting`; it replaces that selected-time overlay without adding a second full-screen grade. Keep the existing selected-time background-plane grade, celestial and city-glow operations, OX-ATM.6 haze, and their current ordering as separate owners. Record the exact composition order and compare the resulting Park appearance against matched installed states before claiming equivalence.
- Keep cloud/storm wash driven by existing sky/weather inputs and keep OX-ATM.6 haze at its existing depth owner. Preserve background underlay alpha and geometry, celestial and city-glow ownership, OX-LS lighting, foreground plates, labels, and all timeline mechanics.
- Review whether any existing non-Park route needs the new parameter type. Leave those routes unchanged unless the source audit demonstrates minimal reuse is necessary; record any such adaptation before implementation as a material scope question.

## Exclusions

No new solar or lunar calculations, weather meaning, provider or schema changes, Sun/Moon/star artwork, cloud or precipitation changes, lighting/shadow changes, haze remapping, foreground recoloring, world-pack/public authoring schema, new UI controls, timeline interaction changes, broad theme migration, or performance redesign. No automated tests unless separately authorized. No change to another world solely to create an alternate proof.

## Interfaces and invariants

- `SelectedTimeLightingProjection` remains the sole accepted six-mode selected-time authority; no second source classifier is introduced.
- Palette values are scene appearance parameters only, finite and bounded. Missing or incomplete solar input follows an explicit fallback and does not invent a selected-time mode.
- Park sky, cloud wash, OX-ATM.6 haze, celestial cues/glow, and OX-LS plane lighting retain their current draw ownership and ordering. No full-screen color wash or second haze attenuation.
- For equal inputs, Park's current appearance and the six OX-134 mode distinctions remain unchanged. Scrubbing continues to update from the exact selected instant; no wall-clock dependence is added.
- Existing non-Park consumers and fallback routes remain intact unless the approved implementation plan identifies and scopes a necessary minimal shared-parameter adaptation.

## Acceptance criteria

1. One documented, theme-neutral palette interface receives the accepted selected-time mode/appearance projection with finite bounded values.
2. The Park renderer has one authoritative palette route; source review finds no competing solar/daylight classifier added and no duplicate full-screen grade or haze.
3. Park output for identical selected instants remains visually equivalent to the current route, with Night, dawn/blue hour, sunrise/warm morning, daylight, sunset/warm evening, and dusk/blue hour meanings retained.
4. Missing/incomplete selected-time input follows the documented fallback: omit the selected-time palette tint and retain the existing weather/local-clock sky gradient and independent cloud/storm treatment; do not invent a selected-time mode. If the weather sky input is also unavailable, retain the existing `drawCityWorld(firstCity.treatment)` fallback. In either case, haze depth, celestial visibility, plane order, and mandatory forecast text remain readable.
5. Existing non-Park paths and timeline selection mechanics are unchanged, or a minimal necessary adaptation is explicitly approved and evidenced.

## Verification proposed for Gate 1

- Source-derived check: document the mode-to-palette mapping, bounds, fallback, call sites, and draw ownership/order. Compare the final source path with the current one for unintended duplicate classification or attenuation.
- If the renderer changes visibly, run `python scripts/dev.py run --serial 8AKY0M32X` to build, install, and launch the approved debug candidate. Capture the same Park/location/day states used by OX-134 at 5:59 AM (dawn/blue hour), 7:28 AM (sunrise/warm morning), 11:58 AM (daylight), 4:42 PM (sunset/warm evening), 5:38 PM (dusk/blue hour), and 10:44 PM (night), using `python scripts/dev.py screenshot --serial 8AKY0M32X --output <cycle-evidence-image> --state <matched selected state> --metadata <cycle-evidence-json>`. Compare with `.codex/test-artifacts/214-ox134-lighting-mode-visibility/after-dawn-final.png`, `after-sunrise-final.png`, `after-daylight-midday-final.png`, `after-sunset-final.png`, `after-dusk-final.png`, and `after-night-final.png`; preserve actual selection evidence alongside captures. Source-review both missing-selected-time and missing-weather-sky fallback cases because OX-134 device evidence does not establish those cases. If no visible adaptation is needed, present source-derived evidence for owner disposition instead of manufacturing a refactor.
- Inspect one focused selected-time scrub across a mode transition and confirm required sky/celestial/cloud/readout visibility. Reuse accepted OX-134 six-mode and OX-ATM.6 visibility evidence for unchanged behavior.
- Automated tests are not authorized by the current assignment. Gate 1 approval must name any exact test/build/device commands it authorizes; do not run tests during plan preparation.

Commands proposed for owner authorization at Gate 1: `python scripts/dev.py run --serial 8AKY0M32X`; the six matched-state `python scripts/dev.py screenshot` invocations described above; and `git diff --check`. No Gradle test task is proposed or authorized here.

## Evidence targets

Cycle 234 evidence under `.codex/test-artifacts/234-ox-sky1-sky-palette/`: concise README; source-linked mode/palette/fallback and owner table; actual matched installed captures and selected-time metadata only if visual behavior changes; focused interaction observation and explicit unobserved cases. Archive the approved plan and actual closeout under `.codex/history/` after later gates.

## Risks and unresolved decisions

- The accepted selected-time frame currently carries tint colors while the Park underlay also has a sky/weather gradient. The source audit must distinguish palette ownership from the existing selected-time overlay and avoid doubling or changing appearance.
- The intended composition boundary is the weather/local-clock sky gradient as the base plus one selected-time palette tint overlay. The palette interface replaces the current selected-time overlay only; the background-plane grade, weather/cloud wash, haze, and celestial operations remain separately owned in their existing order. Appearance equivalence must be checked against all six matched OX-134 states if visible output changes.
- If selected-time lighting is unavailable, the selected-time palette tint is absent while the weather/local-clock sky gradient and independent weather treatment continue. If weather-sky input is unavailable too, the existing `drawCityWorld(firstCity.treatment)` fallback remains. Neither path creates a selected-time mode.
- The semantic daylight value in `SceneSkyDecision` currently follows local-clock time, while `SelectedTimeLightingProjection` uses selected solar events and elevation. Only the latter is eligible to own the six selected-time modes; weather/cloud inputs remain independent.
- If the current six-mode projection already supplies the needed bounded interface and there is no meaningful refactor, return the source evidence for owner disposition rather than inventing a second abstraction.
- No owner question remains open for drafting. Gate 1 review must resolve any material scope adjustment discovered by the source audit before implementation authorization.

## Context and stage record

Cycle 234 remains active at PUBLISH. Gate 1 scope and authorized verification are unchanged; implementation, the corrected build, six matched Dec. 15 installed-state comparisons, source review, and both approved Gate 2 boards are recorded above. The corrected candidate preserves the pre-change Park output across all six OX-134 reference instants. Automated tests remain unauthorized. The next action is to prepare the exact Gate 3 Git candidate, message, remote, and branch for owner review; no commit or push is authorized yet.
