# Cycle 185-ox116-urban-park-readout-shadow-cleanup

Date: 2026-11-29
Roadmap items: OX-116

## Outcome

Completed OX-116 by removing Urban Park’s duplicate shadows from the transparent selected-location and current-temperature Compose overlays. Installed matched evidence shows one Chicago inscription at its OX-115 owner-accepted existing position and one 44° Rain wall reader; the focused timeline scrub, retained values/accessibility hierarchy, and First City shadow control passed. Under the owner-authorized 60-second fallback, the location-placement clause is recorded as preserving the accepted existing placement; no geometry was changed. Execution observations are in the separate execution-results.md, and the fingerprinted board README remains unchanged.

## Slice outcomes

- **OX-116 — DONE:** Removed duplicate shadows from Urban Park’s transparent selected-location and current-temperature text overlays. Corrected installed matched-state evidence on Pixel 3 XL shows the Chicago inscription once at its existing OX-115 owner-accepted position and the 44° Rain wall reader once, with the displaced transparent-text shadow copies absent. A focused selected-time scrub updates the wall from 42° Cloudy at 7:00 AM to 44° Rain at 8:46 PM; hierarchy inspection and the First City shadow control pass. The OX-115 label misregistration remains accepted and unchanged. Evidence: .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/execution-results.md, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed.png, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/post-urban-park-installed-window.xml, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start.png, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-start-window.xml, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub.png, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/urban-park-focused-selected-time-scrub-window.xml, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow.png, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/other-world-readout-shadow-window.xml, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/catalog-source-verification.txt, .codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/interim-post-urban-park-shadow-remains.png, docs/ROADMAP.md.

## Verification actually performed

- python scripts/dev.py --serial 8AKY0M32X run — debug build succeeded, streamed install succeeded, and MainActivity launched on Pixel 3 XL 8AKY0M32X.
- Installed matched Urban Park captures at Chicago, Thursday 2026-11-26, displayed 8:46 PM CST: pre-urban-park-installed.png and post-urban-park-installed.png; visual inspection shows one location inscription at its OX-115 accepted position, one 44° wall reader, and retained apparent temperature, picker, facts, and timeline.
- Focused selected-time scrub on the installed Pixel 3 XL: Thursday 7:00 AM CST / 42° Cloudy updated to 8:46 PM CST / 44° Rain; saved screenshots and window hierarchies show both states.
- First City control retained the existing readout shadows at the same selected 8:46 PM CST; saved screenshot and window hierarchy.
- Scoped installed hierarchy inspection retained Chicago as a text node and exposed Rain. Current temperature 44° plus the selected 8:46 PM value in the scene/timeline semantics; no TalkBack session was run.
- python scripts/dev.py workflow — passed after resuming at CLOSEOUT; cycle close also validated the closed records.
- git diff --check — passed with no whitespace errors.
- SHA-256 for the fingerprinted evidence README remained 8a682387d4eb9771e6dcb93f5f6553b030c9f1d5f83cfd5a9777b3ff59ef109f; approved board files and fingerprints unchanged.
- Automated tests were not run because this slice does not authorize them. Visual/interaction verification covered one Pixel 3 XL only; no TalkBack, RTL, broad device, motion, or app-wide accessibility/system matrix was performed.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/`. Archived plan: `.codex/history/plans/185-ox116-urban-park-readout-shadow-cleanup.md`. See the plan for stage checkpoints and exact boundaries.
