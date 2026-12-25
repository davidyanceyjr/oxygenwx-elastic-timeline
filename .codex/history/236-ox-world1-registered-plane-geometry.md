# Prepared closeout 236-ox-world1-registered-plane-geometry

Date: 2026-12-24
Roadmap items: OX-WORLD.1

## Outcome

OX-WORLD.1 implementation and Gate 2 documentation are complete. Scene-core enforces positive equal required-plane source dimensions and provides one normalized point projection through the existing center-crop destination; installed Sunny and bright-Moon comparisons preserve the current Park composition. This is a prepared closeout pending separate Gate 3 publication approval and remote verification.

## Slice outcomes

- **OX-WORLD.1 — DONE:** Scene-core now rejects nonpositive or unequal required plane dimensions at stack construction and projects normalized source points through the existing shared destination; painted-surface corners reuse the helper. The 887×1774 Park images and masks remain registered. Matched installed baseline and candidate Sunny and bright-Moon captures on the measured 1440×2215 Canvas preserve crop, alpha, anchor placement, and scene order. No app drawing owner, art, timeline, or input seam changed; mismatch rejection was source-reviewed, and automated tests were not authorized or run. Evidence: .codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md, .codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md, .codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md, .codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

Gate 1 and the complete 23-file Gate 2 documentation package were approved by the owner on 2026-12-24. The archived checkpoint has no open questions. The prepublication workflow audit found no outstanding implementation or documentation blocker; the only remaining gate is owner approval of the exact Git candidate, followed by commit, push, and remote-branch verification. No dependent slice has been activated.

## Verification actually performed

- git archive 90b0fe84f9c2443cff7802d0446ad3c543d04b9c and baseline python scripts/dev.py run --serial 8AKY0M32X — PASS.
- Candidate python scripts/dev.py run --serial 8AKY0M32X — PASS; build, install, and launch.
- Four exact-state Phoenix screenshots, matching JSON metadata and uiautomator XML — PASS; Canvas bounds [0,171][1440,2386].
- Resource file, sha256sum, identify, and magick alpha-bound inventory for 12 resources — PASS.
- Source review of positive/equal constructor rejection, shared projection, painted-surface routing, masks, and Park draw order — PASS; mismatch was not executed as a test.
- Canvas-only magick compare -metric MAE — PASS; normalized Sunny 2.97228e-7, Moon 2.93509e-6.
- python scripts/dev.py workflow and git diff --check — PASS at documentation stage.
- Automated tests — NOT RUN; no owner authorization.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/236-ox-world1-registered-plane-geometry/`. Archived plan: `.codex/history/plans/236-ox-world1-registered-plane-geometry.md`. See the plan for stage checkpoints and exact boundaries.
