# Experimental record 211 — SG.4 replay window repair

**Date:** 2026-12-13
**Outcome:** Fixture repair and focused fixed-day verification passed. P.2.36 remains INCOMPLETE.

The owner-authorized reverse workflow remained outside the standard cycle pointer; `.codex/current.md` remains `IDLE`. The P.2.36 behavior and UI artwork boards were already approved by the owner and govern the installed review.

## Change

Corrected the debug-only SG.4 replay's sample dates so its rainfall event and inspection targets fall inside the canonical `CatalogWindow`. The rainy day is derived from the historical window boundary, the explicit-zero date is inside the forecast range, and the rainy condition carries its intended 75% chance. The OX-18 review scenario and focused tests now derive their selected times from the same supported fixture date.

No production hourly-axis code changed. The active-catalog and fixture/debug hourly implementations already show a stationary selected-date axis across its real midnight-to-midnight span; event markers remain at actual condition changes.

## Evidence

Detailed test logs and installed captures are retained in `.codex/test-artifacts/211-p2-sg4-replay-fixture-window/README.md` and the adjacent ignored artifacts. The focused SG.4, catalog storage, fixed-local-day, transition, and tap-motion test commands passed. A debug build/install/start passed on Pixel 3 XL `8AKY0M32X`.

Installed replay evidence shows hourly mode remains active through SIMULATED → REPLAY → SIMULATED replacement. On replay, the selected local date is Thu Oct 15 at 8:00 PM CDT with sparse event-change markers across the fixed full-day axis. Returning to SIMULATED clamps that out-of-window instant to Sun Nov 29 at 12:00 AM CST and keeps hourly mode. The Simulated end-clamp route selects Dec 26 at 11:59:59 PM CST; the terminal next midnight remains excluded.

## Remaining acceptance

The owner has excluded TalkBack traversal and accessibility-action invocation from this hourly-timeline roadmap; their absence is not an open P.2.36 obligation. No DST-transition date was forced on the installed device. Unit coverage verifies the 23/25-hour geometry and event-gap behavior. The LIVE/SIMULATED/REPLAY replacement matrix is also not complete: this follow-up verified SIMULATED ↔ REPLAY, while LIVE remains unverified. P.2.36 remains incomplete pending the remaining scoped installed acceptance or an explicit owner disposition.
