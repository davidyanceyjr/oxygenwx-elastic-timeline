# Cycle plan — 192-urban-park-location-contrast

State: CLOSED
Plan maturity: FINAL
Cycle ID: `192-urban-park-location-contrast`
Roadmap items: OX-123
Objective: Paint the dynamic Urban Park location name into the water-tower face using readable typography and a fitting rule for longer city names

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
Owner-authorized reverse sequence: implementation and device checks preceded board preparation, followed by board approval and final documentation approval. This plan was finalized after implementation for recordkeeping and closeout; no pre-implementation plan review is claimed.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "192-urban-park-location-contrast",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-123",
      "depends_on": [
        "OX-117",
        "OX-118",
        "OX-115"
      ],
      "status": "DONE",
      "exit": "Installed Pixel 3 XL Urban Park captures show Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, and Thiruvananthapuram as readable one-line inscriptions and San Cristóbal de La Laguna as two centered lines on the upper water-tower face. The text uses regular serif, black MULTIPLY pigment, and no outline. The selected location continues to drive the inscription; the inscription action opens the selector and a focused timeline scrub continues to update the wall reader. Evidence records the device/profile, city names, selected time, and captured states.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot",
              "sha256": "06d1dfe61a4873d1239ae1f7f7af30e4c00ef020cb81de074c7df2b838f310e8"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.svg",
              "sha256": "8d1a21ad9d0277f37bce52df4859878fc4c7e8c2049be99c10a3b1b4f9fe5cfe"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.png",
              "sha256": "d9788af04b7e05759bdc9c4d6cbb9340222c89ea7da929926f95443d8ca3488c"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior-contract.md",
              "sha256": "065f62acf2abfdb5b5a26032831e8e45f07dc1f5689f063d249151324bd1b167"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg",
              "sha256": "0ad1711226d6c7d9aae875a6fd97f52a3529927ebc0ba079cdd4ea1e39600cf3"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.png",
              "sha256": "0d6d379689be63151b873ce891d220cb0e4e402ad9d88847b1037d21e5159098"
            }
          ]
        }
      },
      "outcome": "Installed Pixel 3 XL evidence meets the approved OX-123 exit for the six required city-name states, selected-location action, and post-style selected-time interaction; the owner approved the final report and roadmap summary. The owner-authorized reverse sequence was completed and is recorded without claiming a pre-implementation plan review. RTL, TalkBack, broad accessibility, and cross-device acceptance were not assessed.",
      "evidence": [
        ".codex/test-artifacts/192-urban-park-location-contrast/README.md",
        "docs/reports/ox123-urban-park-location-contrast.md",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-final-florence.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-san-francisco.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-rio-de-janeiro.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-ho-chi-minh-city.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-thiruvananthapuram.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-san-cristobal-wrap.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-scrub-before.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-scrub-after-settled.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-selector-after-scrub.png",
        ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-selector-after-scrub.xml"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-03",
    "summary": "Cycle 192 completed OX-123: the selected city name is painted on the Urban Park water-tower face in regular serif black MULTIPLY lettering. Pixel 3 XL evidence verifies the five one-line city names, the two-line San Cristóbal de La Laguna treatment, the location selector action, and a post-style selected-time scrub that updates the wall reader. The product owner approved the behavior/UI board package and the final report/roadmap documentation. The owner-authorized reverse sequence is preserved; plan finalization occurred after implementation, with no pre-implementation plan review claimed.",
    "verification": [
      "python scripts/dev.py workflow — passed before closeout; the close command revalidated the transition to IDLE.",
      "python scripts/dev.py run --serial 8AKY0M32X — passed; installed and launched on the connected Pixel 3 XL.",
      "python scripts/dev.py test — 274 completed, 6 failed, 2 skipped; failures: three SimulatedCatalogSourceTest cases, DebugOx05AstronomySidecarTest, OpenMeteoCatalogMapperTest, and ScenePackResourceValidatorTest. These failure areas are outside the four edited source files.",
      "Pixel 3 XL installed captures at 1440×2960 verified Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, Thiruvananthapuram, and San Cristóbal de La Laguna; post-style focused scrub changed the wall reader from 42° PARTLY CLOUDY to 62° CLOUDY OR OVERCAST, and tapping the inscription opened Locations.",
      "git diff --check — passed before cycle closeout.",
      "Not assessed: RTL, TalkBack, broad accessibility, and cross-device acceptance."
    ],
    "evidence_directory": ".codex/test-artifacts/192-urban-park-location-contrast/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "192-urban-park-location-contrast",
  "slice_ids": [
    "OX-123"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot",
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.svg",
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.png",
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/behavior-contract.md",
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg",
    ".codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.png"
  ],
  "completed_gates": [
    "OX-123_evidence_report_and_roadmap_approved"
  ],
  "decisions": [
    "The owner-authorized experimental sequence completed implementation and verification before board preparation, then passed board approval and documentation approval.",
    "Plan maturity remains DRAFT because no pre-implementation plan review occurred; closeout must not record that gate.",
    "The owner-approved documentation pass finalized the plan after implementation under the reverse sequence; the record does not claim a pre-implementation plan review or activation gate.",
    "The plan was finalized post-implementation under the owner-approved reverse sequence; no pre-implementation plan review is claimed."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Owner approved the updated OX-123 report and roadmap summary on 2026-12-03.",
    "Updated the exit record and completion links while retaining Cycle 192 and Slice OX-123.",
    "Closed slice OX-123 as DONE.",
    "OX-123 reached its installed exit and was recorded DONE with city, selector, and focused-scrub evidence.",
    "Owner-approved documentation and the roadmap summary now carry Cycle 192 and Slice OX-123 consistently.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    "docs/reports/ox123-urban-park-location-contrast.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/192-urban-park-location-contrast/README.md",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-final-florence.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-san-francisco.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-rio-de-janeiro.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-ho-chi-minh-city.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-thiruvananthapuram.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/experimental-multiply-fit-san-cristobal-wrap.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-scrub-before.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-scrub-after-settled.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-selector-after-scrub.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/post-tower-selector-after-scrub.xml",
    ".codex/history/192-urban-park-location-contrast.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/192-urban-park-location-contrast.md",
    "docs/ROADMAP.md",
    "docs/reports/ox123-urban-park-location-contrast.md",
    ".codex/test-artifacts/192-urban-park-location-contrast/README.md"
  ],
  "next_action": "Close Cycle 192 into .codex/history with exact verification commands, results, approved scope, and acceptance limits."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Scope

Move the dynamic selected-location inscription from the Urban Park brick mural onto the upper band of the water-tower face. Render regular serif text in black with MULTIPLY compositing at 0.78 alpha and zero stroke width. Fit city names by trying a single centered line from 108 px down to 28 px; if it does not fit, wrap at spaces into at most two centered lines. Project and clip the inscription to the water-tank face on the Middleground plane.

The shared painted-data surface now supports an optional pigment blend mode and a one-line-first fitting preference. The Urban Park style passes those options to the surface painter. AtmosphericScene draws one inscription on the tower and removes the separate foreground repaint of the wind banner.

### Invariants and exclusions

- The selected location name remains the inscription source; no city name is hard-coded.
- The location selector, forecast facts, wall reader, selected-time projection, timeline behavior, and other worlds retain their existing code paths.
- The inscription uses the Middleground tank texture and face projection/clipping; the text band is inset near the top edge.
- Broad system, RTL, TalkBack, and cross-device acceptance is outside this slice.

### Observable exit

The installed captures show Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, and Thiruvananthapuram on one line; San Cristóbal de La Laguna wraps into two centered lines. Post-style captures confirm the inscription action opens Locations and a focused timeline scrub changes the wall reader while Florence remains on the tower. The evidence covers the OX-123 exit. The product owner approved the updated report and roadmap summary on 2026-12-03.

### Verification and evidence

- python scripts/dev.py workflow — passed.
- python scripts/dev.py run --serial 8AKY0M32X — passed; app installed and launched on the connected Pixel 3 XL.
- python scripts/dev.py test — 274 completed, 6 failed, 2 skipped. Failures were three SimulatedCatalogSourceTest cases, DebugOx05AstronomySidecarTest, OpenMeteoCatalogMapperTest, and ScenePackResourceValidatorTest; these test areas are outside the four edited source files.
- git diff --check — passed for the current working diff.
- Pixel 3 XL captures at 1440 × 2960 document Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, Thiruvananthapuram, San Cristóbal de La Laguna, and the selector hierarchy. See .codex/test-artifacts/192-urban-park-location-contrast/README.md.
- No automated test was added for this documentation pass. Broad accessibility and system acceptance were not assessed.

### Board relationship

The owner approved the current behavior and UI artwork package on 2026-12-03. The behavior board records selected-name flow, the one-line-first/two-line fitting boundary, black MULTIPLY pigment, tower-face projection, and the fit envelope. The UI artwork board shows Florence, San Francisco, and San Cristóbal de La Laguna on the Pixel 3 XL. The plan manifest records fingerprints for every board file.

### Next action

Record OX-123 as DONE and archive Cycle 192 with the exact verification results and evidence paths. This cycle followed the owner-authorized reverse sequence: implementation and verification preceded board creation and approval, followed by documentation approval. The plan was finalized after implementation; no pre-implementation plan review or activation gate is claimed.
