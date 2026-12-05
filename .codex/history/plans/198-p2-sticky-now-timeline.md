# Cycle plan — 198-p2-sticky-now-timeline

State: CLOSED
Plan maturity: FINAL
Cycle ID: `198-p2-sticky-now-timeline`
Roadmap items: P.2.29
Objective: Highlight the active-catalog local day containing actual now and make daily taps select exact instants

## Cycle roster and board approvals

Final roster for this bounded cycle. Dependencies, concrete exit, required board approvals, and artifact fingerprints are recorded per slice.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "198-p2-sticky-now-timeline",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "P.2.29",
      "depends_on": [
        "P.2.17",
        "P.2.22",
        "TL-01f"
      ],
      "status": "DONE",
      "exit": "Installed active-catalog daily checks show the Now block at its natural position, pinning at both viewport edges, following its day while crossing the viewport, unpinning on reverse scrub, and respecting location-local day lengths including 23- and 25-hour days. A single tap on Now selects the exact actual current instant; a single tap elsewhere selects the exact local instant represented by its x-coordinate. Stationary hold does not select, hold-and-drag from inside and outside the block scrubs, dragging from Now does not activate its tap action, and double-tap retains the established daily/hourly selection rules. RTL mapping is preserved by projection. The blue fill remains behind and transparent enough to keep timeline text, symbols, and temperatures legible. Hourly view and fixture/debug remain unchanged. Record installed captures and scoped interaction outcomes.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/P.2.29-sticky-now-behavior-board.dot",
          "approved": true,
          "approved_by": "product owner",
          "approved_on": "2026-12-05",
          "artifacts": [
            {
              "path": ".codex/concepts/P.2.29-sticky-now-behavior-board.dot",
              "sha256": "041423d5e33f740c547de98f34fd850046f8543e684bad3406d5d9b708f40389"
            },
            {
              "path": ".codex/concepts/P.2.29-sticky-now-behavior-board.svg",
              "sha256": "48d614ac887ba86ba39842d2bda63261b78d9f850ba4106cf5787e2c8b80f2ba"
            },
            {
              "path": ".codex/concepts/P.2.29-sticky-now-behavior-board.png",
              "sha256": "f1094a70eeed676aad14fb35b1249240e680a4781da4502562acd89ffd1a2ce7"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/P.2.29-sticky-now-ui-artwork-board.svg",
          "approved": true,
          "approved_by": "product owner",
          "approved_on": "2026-12-05",
          "artifacts": [
            {
              "path": ".codex/concepts/P.2.29-sticky-now-ui-artwork-board.svg",
              "sha256": "e6ac8d140622fb893b58e2776905d1b36ce9430d452ef18ad892c8b28b2e1571"
            },
            {
              "path": ".codex/concepts/P.2.29-sticky-now-ui-artwork-board.png",
              "sha256": "ca03e336de28c62acc73e5c546a600594ffb1e02a7517125a76b72dba4e55066"
            }
          ]
        }
      },
      "outcome": "Implemented the approved active-catalog daily Now block and tap selection, then verified focused time projection, build/install, and scoped Pixel interactions. Natural, pinned-edge, reverse/unpin, tap, drag/hold, double-tap, and unchanged hourly states are documented. Fixture/debug, broad RTL, and TalkBack acceptance remain outside the completed verification.",
      "evidence": [
        ".codex/test-artifacts/198-p2-sticky-now-timeline/README.md",
        ".codex/test-artifacts/timeline-now-control/README.md",
        ".codex/test-artifacts/timeline-now-control/15-final-natural-now.png",
        ".codex/test-artifacts/timeline-now-control/16-final-pinned-left.png",
        ".codex/test-artifacts/timeline-now-control/17-final-tap-now.png",
        ".codex/test-artifacts/timeline-now-control/18-post-reinstall.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-05",
    "summary": "Completed P.2.29: the active-catalog daily timeline now highlights the actual location-local current day, pins its real day interval at the reached viewport edge while scrubbing, and supports precise Now/coordinate tap selection with existing drag and double-tap behavior preserved. Approved behavior and UI boards, installed evidence, and known verification limits are archived.",
    "verification": [
      "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.InstantTimeAxisTest — PASS (focused tap mapping, sticky bounds, and 23/25-hour day boundaries).",
      "adb devices -l — Pixel 3 XL serial 8AKY0M32X connected.",
      "python scripts/dev.py run --serial 8AKY0M32X — BUILD SUCCESSFUL; streamed install Success; app launched.",
      "python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/timeline-now-control/18-post-reinstall.png — captured after forecast loading completed.",
      "Scoped installed interactions — natural Now position, both pinned edges, crossing/reverse/unpin, Now tap, exact elsewhere tap, stationary hold, hold-drag inside/outside, double-tap hourly entry/return, and unchanged hourly view observed; captures indexed in .codex/test-artifacts/timeline-now-control/README.md.",
      "git diff --check — PASS; python scripts/dev.py workflow — PASS."
    ],
    "evidence_directory": ".codex/test-artifacts/198-p2-sticky-now-timeline/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "198-p2-sticky-now-timeline",
  "slice_ids": [
    "P.2.29"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/P.2.29-sticky-now-behavior-board.dot",
    ".codex/concepts/P.2.29-sticky-now-behavior-board.svg",
    ".codex/concepts/P.2.29-sticky-now-behavior-board.png",
    ".codex/concepts/P.2.29-sticky-now-ui-artwork-board.svg",
    ".codex/concepts/P.2.29-sticky-now-ui-artwork-board.png"
  ],
  "completed_gates": [
    "P.2.29_behavior_board_approved",
    "P.2.29_ui_artwork_board_approved",
    "Approved behavior and UI artwork board packages fingerprinted for P.2.29.",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "P.2.29 behavior board approval refreshed on 2026-12-05.",
    "P.2.29 ui_artwork board approval refreshed on 2026-12-05."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Created the P.2.29 behavior board in DOT/SVG/PNG and UI artwork board in SVG/PNG; displayed both on DISPLAY=:0 with feh and inspected the renders.",
    "Recorded behavior board approval for P.2.29.",
    "Recorded ui_artwork board approval for P.2.29.",
    "Recorded product-owner approval of the exact P.2.29 behavior and UI board packages and their fingerprints; completed the bounded plan draft using the approved boards and implementation evidence.",
    "Finalized the P.2.29 plan from the approved board package, exact roadmap exit, scoped evidence, authorized verification, and implementation limits.",
    "Activated P.2.29 for execution.",
    "Closed slice P.2.29 as DONE.",
    "Closed P.2.29 as DONE against the approved exit using focused tests, successful build/install, scoped installed interactions, and retained evidence.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/timeline-now-control/15-final-natural-now.png",
    ".codex/test-artifacts/timeline-now-control/16-final-pinned-left.png",
    ".codex/test-artifacts/timeline-now-control/17-final-tap-now.png",
    ".codex/test-artifacts/198-p2-sticky-now-timeline/README.md",
    ".codex/test-artifacts/timeline-now-control/README.md",
    ".codex/test-artifacts/timeline-now-control/18-post-reinstall.png",
    ".codex/history/198-p2-sticky-now-timeline.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/198-p2-sticky-now-timeline.md",
    "docs/ROADMAP.md",
    "app/src/main/java/com/oxygen/weather/timeline/presentation/InstantTimeAxis.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt",
    "app/src/test/java/com/oxygen/weather/timeline/presentation/InstantTimeAxisTest.kt",
    ".codex/history/198-p2-sticky-now-timeline.md"
  ],
  "next_action": "Inspect the complete task diff and repository status, separate pre-existing changes, then archive cycle 198 closeout."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### P.2.29 — Highlight and select the active-catalog Now day

**Scope:** Active-catalog daily timeline only. Project the actual clock instant in the active location's zone to its local day's real start and next-day start, then draw that interval as a translucent blue block. Keep it aligned to the day's natural position while visible; pin it at the reached viewport edge while scrubbing away, and unpin it when reversing toward its natural position. A tap inside selects the exact current instant; a tap elsewhere selects the exact local instant mapped from the pointer's screen x-coordinate. Keep manual scrubbing, stationary hold as a no-op, double-tap arbitration and its established selection rules, RTL projection, accessible “Return to now,” and readable content.

**Exclusions:** Fixture/debug timeline, hourly timeline presentation, weather facts and tick generation, and unrelated gestures or timeline rendering remain unchanged.

**Invariants and source constraints:** `docs/SPECIFICATION.md` keeps selected time authoritative and scale/zoom separate from it. `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` establishes the spatial timeline, P.2.17 single-tap no-op baseline and hold behavior, P.2.22 double-tap selection exception, and TL-01f exact daily scrub selection. This slice is the owner-approved active-catalog daily single-tap exception to P.2.17; all other established P.2.17/P.2.22/TL-01f rules continue to apply. Local-day boundaries come from zone-aware calendar dates, not a fixed 24-hour duration. The highlight is painted behind timeline text, symbols, and temperatures.

**Approved boards and constraints:** The product owner approved `.codex/concepts/P.2.29-sticky-now-behavior-board.dot` and its SVG/PNG renders, plus `.codex/concepts/P.2.29-sticky-now-ui-artwork-board.svg` and PNG, on 2026-12-05. Fingerprints are recorded in the cycle manifest above. The behavior board governs clock/zone source, real local-day boundaries, projection and RTL mapping, natural/sticky/reverse transitions, exact Now and pointer taps, deferred single-tap resolution, drag/hold behavior, double-tap priority, accessibility, and scope exclusions. The UI board governs the translucent blue fill, its behind-content layer, natural/left/right states, and unchanged hourly/fixture surfaces. Example day labels and temperatures are schematic.

**Authorized verification:** The owner requested focused projection tests, build/install, and installed Pixel inspection. Do not run the full suite; the owner reported six unrelated failures in the previous 281-test full run. Preserve the exact commands, outcomes, device, screenshots, and interaction limits in `.codex/test-artifacts/timeline-now-control/README.md`.

**Evidence:** Installed captures are under `.codex/test-artifacts/timeline-now-control/`; evidence index is `.codex/test-artifacts/timeline-now-control/README.md`. Final natural, left-pinned, and Now-tap references are `15-final-natural-now.png`, `16-final-pinned-left.png`, and `17-final-tap-now.png`. Cycle history target: `.codex/history/198-p2-sticky-now-timeline.md`.

**Implementation record:** The requested implementation and verification were completed before the board stage by explicit owner direction. The code changes are in `InstantTimeAxis.kt`, `CatalogTimeLabScreen.kt`, and `InstantTimeAxisTest.kt`; the implementation intentionally limits the new selection behavior and fill to the active-catalog daily path.

**Cycle status:** Final plan is ready for the workflow review gate. The implementation has already been installed and checked under the owner's original task authorization; no additional app changes are proposed by this plan.
