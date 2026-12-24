# Prepared closeout 235-ox-sky2-sky-composition

Date: 2026-12-24
Roadmap items: OX-SKY.2

## Outcome

OX-SKY.2 completed: one DEBUG-only alternate sky pair is rendered in Park SKY_UNDERLAY with unchanged selected-time and non-sky owners. Installed recorded forecast instants within 15 minutes of the OX-SKY.1 references were used for matched profile pairs, with reverse scrub, profile toggle, and world switch-return evidence. Owner approved Gate 2 behavior and UI documentation; Gate 3 publication remains pending.

## Slice outcomes

- **OX-SKY.2 — DONE:** The DEBUG-only alternate SelectedTimeSkyPalette is composed after the weather sky in Park SKY_UNDERLAY. Matched installed profiles at recorded instants within the owner-approved 15-minute window show visible sky variation with identical paired selected instants and weather facts; reverse scrub, profile toggle, and Park world-return evidence show no stale palette. Existing selected-time, receiver, ambient, celestial, haze, cloud, and text owners are retained; missing-input fallback is unchanged by source review. Evidence: .codex/test-artifacts/235-ox-sky2-sky-composition/README.md, .codex/test-artifacts/235-ox-sky2-sky-composition/behavior-board.md, .codex/test-artifacts/235-ox-sky2-sky-composition/ui-artwork-board.md, .codex/test-artifacts/235-ox-sky2-sky-composition/captures/daylight-default.xml, .codex/test-artifacts/235-ox-sky2-sky-composition/captures/dusk-bluehour-default.xml, .codex/test-artifacts/235-ox-sky2-sky-composition/captures/night-default.xml, .codex/test-artifacts/235-ox-sky2-sky-composition/captures/reverse-dusk-533.xml, .codex/test-artifacts/235-ox-sky2-sky-composition/captures/world-return-533.xml.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- python scripts/dev.py run --serial 8AKY0M32X — PASS build, install, and launch; repeated after control placement adjustment — PASS.
- python scripts/dev.py screenshot --serial 8AKY0M32X — PASS for six matched final profile captures; matching selection/profile XML and metadata are retained.
- Timeline selection, default/alternate toggle, alternate-active reverse scrub, Park → Living Urban Park → Park return — PASS; UI XML records selected instants and profile labels.
- magick compare -metric MAE — PASS; full-frame pair values 0.016781 daylight, 0.00588252 dusk, 0.0203142 night.
- git diff --check — PASS for source changes; automated tests NOT RUN (not authorized).
- Gate 2 package and capture limitations are recorded in .codex/test-artifacts/235-ox-sky2-sky-composition/README.md; no exact-instant or semantic-mode UI-tree claim.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/235-ox-sky2-sky-composition/`. Archived plan: `.codex/history/plans/235-ox-sky2-sky-composition.md`. See the plan for stage checkpoints and exact boundaries.
