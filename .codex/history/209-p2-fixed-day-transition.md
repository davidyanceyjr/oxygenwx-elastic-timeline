# Cycle 209 — P.2.35 fixed-day transition and current-time entry

**Record type:** owner-approved P.2.35 slice closeout.
**Date:** 2026-12-13
**Status:** both boards approved; verification and slice exit complete. Implementation/evidence commit `ce4508f` was pushed to `origin/main` on 2026-12-13.

## Owner direction

The owner authorized the experimental workflow order and explicitly requested current-time focus for daily double-tap into hourly mode. The selected interpretation is current local wall-clock time on the touched date, with exact current `Instant` when that date is today in the active catalog's zone. The owner also directed mode persistence through catalog replacement, retargeting from the current transition frame, and consuming timeline taps/drags until transitions settle.

## Work completed

- Implemented 260 ms current-frame expansion/collapse on active-catalog and fixture/debug surfaces, including immediate settling when system animators are disabled.
- Preserved selected-time authority and fixture fractional hour; current-time daily entry resolves catalog coverage and fixture labels.
- Kept hourly mode across active-catalog generation replacement; disabled Sticky Now ownership through hourly exit until daily mode resumes.
- Added focused unit coverage and installed interaction captures. Full current evidence and limitations are documented in `.codex/test-artifacts/209-p2-fixed-day-transition/README.md`.
- Updated `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`; older P.2.22/P.2.30 records remain historical while the current general rules point to P.2.35.
- Prepared behavior and UI artwork boards and rendered both formats.

## Verification

- `python3 scripts/dev.py workflow` — `Workflow scaffold: OK` (cycle state remains IDLE).
- Focused test selection: `BUILD SUCCESSFUL`; final repeated Gradle task was `UP-TO-DATE`.
- `python3 scripts/dev.py run --serial 8AKY0M32X` — build successful, install succeeded, app started.
- Device: Pixel 3 XL (`8AKY0M32X`), `America/Chicago`; animator duration scale restored to `1.0`.
- Board and test records: `.codex/test-artifacts/209-p2-fixed-day-transition/README.md`.

## Review scope and limits

The owner approved both boards on 2026-12-13, including the stated current-time interpretation. The slice exit is complete. RTL, TalkBack, and broader system acceptance remain outside this slice and belong to the P.2.36 TEST proposal.
