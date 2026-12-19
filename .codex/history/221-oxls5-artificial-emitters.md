# Prepared closeout 221-oxls5-artificial-emitters

Date: 2026-12-18
Roadmap items: OX-LS.5

## Outcome

Implemented and verified OX-LS.5 artificial emitters on the installed non-debuggable Pixel 3 XL release. The current release evidence covers Friday Dec 18 at 8:45 PM, selected dusk, and daylight; both Gate 2 boards are owner-approved. This archive is a prepared closeout only. Gate 3 publication approval and publication remain pending.

## Slice outcomes

- **OX-LS.5 — DONE:** Implemented and verified the approved artificial-emitter scope. The installed non-debuggable release shows the registered fixtures with distinct warm bulbs, local glow, and masked walkway/wall pools in eligible twilight/night states; both emitters remain off in daylight, and debug isolation is per emitter. Behavior and UI evidence boards are owner-approved. Gate 3 publication remains pending. Evidence: .codex/test-artifacts/221-oxls5-artificial-emitters/README.md, .codex/test-artifacts/221-oxls5-artificial-emitters/release-day-1106-lightfield-v3.png, .codex/test-artifacts/221-oxls5-artificial-emitters/release-dusk-1758-lightfield-v3.png, .codex/test-artifacts/221-oxls5-artificial-emitters/release-night-2045-lightfield-v3.png, .codex/concepts/OX-LS.5-artificial-emitters/behavior-board.png, .codex/concepts/OX-LS.5-artificial-emitters/ui-artwork-board.png.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- PASS — ./gradlew :app:assembleRelease (85 tasks; 17 executed).
- PASS — apksigner verification, non-debuggable release package flags, sideload installation, and release MainActivity launch on Pixel 3 XL.
- CAPTURED — matching release evidence for daylight, Friday Dec 18 selected dusk, and Friday Dec 18 at 8:45 PM; originals and metadata are preserved under .codex/test-artifacts/221-oxls5-artificial-emitters/.
- PASS — behavior and UI artwork boards rendered; both were shown with feh on DISPLAY=:0 and approved by the owner.
- PASS — python scripts/dev.py workflow after recording the Gate 2 board fingerprints.
- NOT RUN — automated tests were not authorized.
- NOT RUN — commit and push remain blocked pending Gate 3 owner approval.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/221-oxls5-artificial-emitters/`. Archived plan: `.codex/history/plans/221-oxls5-artificial-emitters.md`. See the plan for stage checkpoints and exact boundaries.
