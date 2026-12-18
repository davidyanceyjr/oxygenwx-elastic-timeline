# Prepared closeout 220-oxls4-directional-lunar-illumination

Date: 2026-12-18
Roadmap items: OX-LS.4

## Outcome

OX-LS.4 implemented and documented directional reflected moonlight on the Park walkway and blue wall. Gate 1 and refreshed Gate 2 packages are owner-approved. The revised evidence exit is met with source-derived response comparisons and qualitative review of the installed states, with measurement and coverage limits recorded.

## Slice outcomes

- **OX-LS.4 — DONE:** Added restrained directional lunar response to the existing Park walkway and blue-wall receivers. Revised evidence exit is established using source-derived response values from recorded device inputs and a qualitative review of the installed states; screenshots are not treated as luminance measurements. Limitations: no device-isolated surface luminance, no near-new nighttime state, no forced null-cloud/missing-direction state, no pixel-difference test, and no matched OX-LUN.10 baseline. These unavailable/out-of-scope checks are source-reviewed or explicitly recorded. Evidence: .codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md, .codex/concepts/OX-LS.4-directional-moonlight/behavior-board.md, .codex/concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- Earlier implementation cycle: python scripts/dev.py contract — PASS.
- Earlier implementation cycle: python scripts/dev.py build — PASS (debug build successful).
- Installed evidence: Pixel 3 XL captures and accessibility hierarchy records cover the documented states; source-derived response values are calculated from recorded selected inputs.
- Current documentation cycle: python scripts/dev.py workflow — PASS.
- Current documentation cycle: git diff --check — PASS.
- Automated tests — NOT RUN; not authorized by the approved plan.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/220-oxls4-directional-lunar-illumination/`. Archived plan: `.codex/history/plans/220-oxls4-directional-lunar-illumination.md`. See the plan for stage checkpoints and exact boundaries.
