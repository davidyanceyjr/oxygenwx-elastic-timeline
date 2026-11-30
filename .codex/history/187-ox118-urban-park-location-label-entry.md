# Cycle 187-ox118-urban-park-location-label-entry

Date: 2026-11-30
Roadmap items: OX-118

## Outcome

Cycle 187-ox118-urban-park-location-label-entry closed. OX-118 completed as PASS. The Urban Park lower-right pin was removed; the dynamic tower label is the accessible selector entry with a transparent 52.6 by 48 dp target. Selector open and Back preserved Chicago and 11:37:07 AM CST. The existing saved-place View action selected Florence; after using the existing world control to return to Urban Park, Florence appeared once on the tower. A focused scrub changed the selected time to 8:55:02 AM CST and the wall-reader temperature from 47 to 52 degrees. The selector and other-world picker were unchanged.

## Slice outcomes

- **OX-118 — DONE:** PASS on one Pixel 3 XL: the Park-only pin is absent; the dynamic Chicago and Florence tower inscriptions each appear once; the transparent accessible target measures about 52.6 by 48 dp, opens the existing selector, and exposes the current place; Back preserves Chicago and 11:37:07 AM CST; the existing saved-place View flow selects Florence and the existing world control returns to Urban Park; a focused scrub changes selected time from 11:37:07 AM CST to 8:55:02 AM CST and the wall-reader temperature from 47 to 52 degrees. Source review confirms the selector and other-world picker branches are unchanged. Limits: one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, broad system matrix, or automated tests; the scoped hierarchy exposes time and zone but not the full selected calendar date. Evidence: .codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-scoped-semantics.txt, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-default-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-selector-open-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-back-restored-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-florence-focused-in-selector-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-alternate-location-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-start-window.xml, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub.png, .codex/test-artifacts/187-ox118-urban-park-location-label-entry/urban-park-timeline-scrub-window.xml.

## Verification actually performed

- python scripts/dev.py workflow: PASS at CLOSEOUT. python scripts/dev.py --serial 8AKY0M32X run: BUILD SUCCESSFUL; streamed install succeeded; MainActivity launched. git diff --check: PASS. Installed Pixel 3 XL evidence and UI hierarchies are in .codex/test-artifacts/187-ox118-urban-park-location-label-entry/. Automated tests were not run because OX-118 did not authorize them. Limits: one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, motion, broad device/system matrix; hierarchy exposed selected local time and zone but not the full calendar date.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/`. Archived plan: `.codex/history/plans/187-ox118-urban-park-location-label-entry.md`. See the plan for stage checkpoints and exact boundaries.
