# Cycle 186-ox117-urban-park-location-layout

Date: 2026-11-30
Roadmap items: OX-117

## Outcome

Completed OX-117 on one Pixel 3 XL. The installed Chicago and already-available Florence states show the dynamic location inscription once, centered on the tower face; the existing 48 dp location action sits at the lower-right above the timeline and opens the existing selector. A focused timeline scrub changes the selected instant and scene reading. The existing selector route returns to the default Living Urban Park, so Urban Park was reselected to inspect Florence; no world-navigation or selector changes were made. Scoped source review confirms the picker move is Urban Park-only and preserves the selected-location data path, other-world placement, weather presentation, and timeline handling.

## Slice outcomes

- **OX-117 — DONE:** Installed evidence shows Chicago and the already-available Florence each displayed once and centered on the water-tower face. The existing 48 dp Choose location target moved to the lower-right above the timeline and opened the unchanged selector. After selecting Florence and reselecting Urban Park, the tower inscription displayed Florence dynamically. A focused timeline scrub changed the selected time from 9:39:49 AM CST / 45° Cloudy or overcast to 7:34:18 AM CST / 47° Partly sunny and cloudy, with the scene reader following. The selector returned to the default Living Urban Park after location selection; this existing route was left unchanged. Scoped source review confirms picker movement is Urban Park-only and leaves selector, data, other worlds, weather presentation, and timeline handling unchanged. One Pixel 3 XL only; no automated tests, TalkBack, RTL, motion matrix, or broad system checks. Evidence: .codex/test-artifacts/186-ox117-urban-park-location-layout/README.md, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-layout.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-default-window.xml, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-selector-open-window.xml, .codex/test-artifacts/186-ox117-urban-park-location-layout/location-alternate-details.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-alternate-location-window.xml, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-start-window.xml, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub.png, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-focused-timeline-scrub-window.xml, .codex/test-artifacts/186-ox117-urban-park-location-layout/urban-park-scoped-semantics.txt.

## Verification actually performed

- python scripts/dev.py --serial 8AKY0M32X run — debug build successful; install successful; MainActivity launched on Pixel 3 XL 8AKY0M32X.
- python scripts/dev.py workflow — passed after activation and at closeout; cycle close validated terminal records.
- git diff --check — passed with no whitespace errors.
- Installed Chicago state — name appears once centered on the tower; Choose location exposes a 48 dp button target at the lower-right, 67 px (about 19 dp) above the timeline; forecast facts and timeline remain visible.
- Existing selector — opened from the relocated button; available Florence was selected through its existing View action; after reselecting Urban Park, Florence appeared once centered on the tower.
- Focused timeline scrub — selected time and scene semantics changed from 9:39:49 AM CST / 45 degrees / Cloudy or overcast to 7:34:18 AM CST / 47 degrees / Partly sunny and cloudy.
- Evidence: .codex/test-artifacts/186-ox117-urban-park-location-layout/README.md, screenshots, UI hierarchies, and urban-park-scoped-semantics.txt.
- Automated tests were not run because the plan does not authorize them. Visual and interaction checks covered one Pixel 3 XL at font scale 1.0; no TalkBack, RTL, motion matrix, broad device matrix, or app-wide accessibility/system checks were performed.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/186-ox117-urban-park-location-layout/`. Archived plan: `.codex/history/plans/186-ox117-urban-park-location-layout.md`. See the plan for stage checkpoints and exact boundaries.
