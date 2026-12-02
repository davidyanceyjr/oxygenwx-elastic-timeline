# Cycle 191-park-selected-date-sign

Date: 2026-12-01
Roadmap items: OX-122

## Outcome

OX-122 completed the selected local date on the Urban Park sign. The implementation derives the weekday and full month/day from the authoritative selected instant in the selected location zone, paints both on their intended wooden surfaces with the final owner-directed geometry, updates through daily and hourly local-date changes, and preserves the timeline, weather facts, artwork, and other worlds. The product owner approved the complete retrospective behavior and UI artwork packages.

## Slice outcomes

- **OX-122 — DONE:** Urban Park now paints the selected local weekday on the wooden arch and the full uppercase month/day on the lighter crossboard, follows the sign angle, applies the final 7-pixel weekday adjustment, updates across daily and hourly local-date changes, and exposes the full date in scene semantics while preserving timeline selection, weather facts, sign artwork, and other worlds. Evidence: .codex/test-artifacts/191-park-selected-date-sign/README.md, .codex/test-artifacts/191-park-selected-date-sign/after-weekday-minus-7px.png, .codex/test-artifacts/191-park-selected-date-sign/after-full-month-daily-scrub.png, .codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-midnight.png, .codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg, .codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg.

## Verification actually performed

- ./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest — passed in the recorded focused runs, including the final 7-pixel refinement.
- python scripts/dev.py run --serial 8AKY0M32X — debug build, streamed install, and MainActivity launch passed in the recorded final run.
- Installed Pixel 3 XL screenshots and UI hierarchies record the final Saturday placement, daily Wednesday change, hourly Sunday local-midnight change, and accessible full date.
- Graphviz behavior SVG/PNG rendering, SVG XML validation, and UI board render inspection passed; both visual boards were displayed on X :0 before owner approval.
- sha256sum -c for all seven approved board package files — passed at closeout.
- python scripts/dev.py workflow — passed at CLOSEOUT.
- git diff --check — passed at CLOSEOUT.
- Not run: full test suite, lint, TalkBack, RTL, reduced-motion, or broad device/system matrix; installed visual evidence is Pixel 3 XL portrait only.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/191-park-selected-date-sign/`. Archived plan: `.codex/history/plans/191-park-selected-date-sign.md`. See the plan for stage checkpoints and exact boundaries.
