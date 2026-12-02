# Cycle plan — 192-urban-park-location-contrast

State: PLANNED
Plan maturity: DRAFT
Cycle ID: `192-urban-park-location-contrast`
Roadmap items: OX-123
Objective: Improve readability of the dynamic Urban Park location inscription while preserving its selected-location behavior and mural texture

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "192-urban-park-location-contrast",
  "plan_maturity": "DRAFT",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-123",
      "depends_on": [
        "OX-117",
        "OX-118",
        "OX-115"
      ],
      "status": "PLANNED",
      "exit": "Installed Urban Park captures for the default and at least one longer alternate selected-location name show the inscription readable against the brick mural, centered in its existing surface, with brick texture still visible and no effect on the adjacent wall reader. The inscription remains the selected location and its existing touch target opens the existing selector. A focused timeline scrub continues to update the wall reader. Evidence records device/profile, selected location and time, and captured states; any required but unreachable state is recorded as not run.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.dot",
              "sha256": "8cecd6a45b40969be783e6f582feed1557a15a45416fab048779cdbd3df4f8fb"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.svg",
              "sha256": "a0aacff88795385ab4f9a548ccacbd3da8ba17a03e8b3bbb72c3d617e46479e4"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.png",
              "sha256": "84b615c9fb7e0d7135a0f9d8a2ae52e95d4988557d8a374278cea705e671326c"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.md",
              "sha256": "80c4cab9e2185d45a56cc4fb19f90e7197761bad8e3b1ce1b33b797d135fdbc4"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.svg",
              "sha256": "4a29189e49f63a5922df8e8b4b3184c41a11db0fd6f818fca28c63db6b9b242c"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.png",
              "sha256": "392fd722abc71be351dfd3b8609b1ff457a6c0a29f7e28e4e5856f0b373682f3"
            },
            {
              "path": ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.md",
              "sha256": "3681010d18a6f527571f08fd5daf28af739d5889378051a123e54513fa229f87"
            }
          ]
        }
      },
      "outcome": null,
      "evidence": [
        ".codex/test-artifacts/192-urban-park-location-contrast/README.md",
        "docs/reports/ox123-urban-park-location-contrast.md"
      ]
    }
  ]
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
  "stage": "DRAFT",
  "prior_cycle_state": "PLANNED",
  "accepted_boards": [
    ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.dot",
    ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.svg",
    ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.png",
    ".codex/concepts/OX-123-urban-park-location-contrast-behavior-board.md",
    ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.svg",
    ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.png",
    ".codex/concepts/OX-123-urban-park-location-contrast-ui-board.md"
  ],
  "completed_gates": [
    "OX-123_behavior_board_approved",
    "OX-123_ui_artwork_board_approved"
  ],
  "decisions": [
    "Owner requested a report from the existing code diff and captures, roadmap summary, commit, and push. Existing screenshots support appearance and selector states; focused timeline gesture evidence remains absent."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Wrote the OX-123 purpose/change/results report and added its summary, current implementation status, and evidence limitation to the roadmap."
  ],
  "evidence": [
    ".codex/test-artifacts/192-urban-park-location-contrast/installed-brick-blend-review-ready.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/installed-blue-underpaint-brick-blend-anchorage.png",
    ".codex/test-artifacts/192-urban-park-location-contrast/selector-open-from-inscription.png",
    "docs/reports/ox123-urban-park-location-contrast.md"
  ],
  "next_stage_read_set": [
    ".codex/plans/192-urban-park-location-contrast.md; approved OX-123 boards; docs/ROADMAP.md OX-123; docs/reports/ox123-urban-park-location-contrast.md; .codex/test-artifacts/192-urban-park-location-contrast/README.md"
  ],
  "next_action": "Do not advance or mark OX-123 DONE until the owner authorizes and records the focused timeline scrub and wall-reader update required by the exit."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Scope

Improve readability of the selected-location inscription on Urban Park by drawing a textured dark navy underpaint behind its existing parchment lettering. Use the same selected name, wall geometry, source-plane texture, projection, clipping, and location action for both layers. Keep the selector handoff, selected-time reader, forecast facts, timeline behavior, and all other worlds unchanged.

The current code diff implements the proposed two-layer rendering: the underpaint uses `#17384F`, stroke width `12.0`, and alpha `.90`; the parchment inscription uses stroke width `4.5` and alpha `.84`. The shared style defaults remain `4.5` and `.76` for existing reader content.

### Invariants and exclusions

- The label remains sourced from the selected location; both paint layers use the same value.
- The new underpaint is drawn before the parchment glyphs and uses the existing foreground texture and mural surface.
- No location selection semantics, weather values, forecast rendering, time projection, or other worlds are changed.
- Broad system, RTL, and TalkBack acceptance is outside this slice.

### Observable exit

Use the exact OX-123 exit in the roadmap and cycle manifest. In particular, the installed evidence must include a focused timeline scrub that continues to update the wall reader. Existing cycle-192 screenshots show Florence and Anchorage; selector UI snapshots are present. The current capture set does not contain a focused timeline gesture record, so the full exit is not yet evidenced and the slice remains `NEXT`.

### Verification authorization and evidence

For this report request, workflow validation passed. `git diff --cached --check` reports two intentional Markdown hard-break trailing spaces in the approved UI artwork contract; the approved package was left unchanged to preserve its fingerprints. No build, automated tests, or new device interactions were authorized or performed. The existing capture inputs and their limits are indexed in `.codex/test-artifacts/192-urban-park-location-contrast/README.md`. The tracked result report is `docs/reports/ox123-urban-park-location-contrast.md`. These inputs support the appearance result but do not replace the focused installed interaction evidence required by the exit.

### Board relationship

The owner-approved behavior and UI artwork package paths and fingerprints are recorded per slice above. The behavior board governs selected-location value flow, layer order, shared mural projection/clipping, and preserved interactions. The UI board governs the mural-seam appearance, visible brick texture, and unchanged adjacent reader.

### Next action

Obtain authorization for the remaining focused installed acceptance checks, capture the timeline scrub and wall-reader update, then review the complete evidence against the OX-123 exit before marking the slice complete. Plan finalization and activation remain pending.
