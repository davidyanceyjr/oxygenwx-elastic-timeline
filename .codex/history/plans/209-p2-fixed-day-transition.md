# Cycle 209 — P.2.35 fixed-day transition and current-time entry

**State at archive:** implementation, focused evidence, and approved boards complete.
**Work order:** user-authorized experimental order: implement and test before producing explanatory boards.
**Date:** 2026-12-13

## Objective

Implement the re-scoped P.2.35 transition and selection-context behavior on active-catalog and fixture/debug timelines. Animate between the retained daily presentation and fixed-day hourly axis, keep the selected-time authority coherent, preserve hourly mode across catalog replacement, retarget interrupted transitions from the visible frame, and gate timeline taps/drags during transitions.

The owner directed that daily double-tap focus current local time rather than 7:00 AM. The implemented interpretation applies current local wall time to the touched date; for today's active-catalog date the exact current `Instant` is used. Fixture/debug mode retains fractional-hour selection and displays its selected time to the minute.

## Scope and invariants

- Existing active-catalog `Instant` and fixture fractional hour remain authoritative. Animation is presentation only.
- Partial coverage clamps within the touched date with an adjustment notice. A fully uncovered date resolves to the first covered date supporting current local wall time, or earliest selectable time with notice.
- Daily navigation/artwork/tap travel remain; hourly stays on the selected date and follows authorized external selection.
- Timeline taps/drags are consumed during entry and exit; accessible mode actions and external selection remain available.
- Sticky Now is inactive throughout hourly entry, steady state, and exit until daily ownership resumes.
- No provider, scene-engine, main-view redesign, alert, or weather-detail work is included.

## Dependencies and sequence

P.2.30 fixed-day axis/behavior and P.2.32 supported event-marker projection are treated as completed inputs. The draft P.2.31 geometry, P.2.33 rendering, and P.2.34 selector gesture entries are not required dependencies for this bounded transition/context change. P.2.36 remains the dedicated integration TEST proposal.

## Acceptance and evidence

- Both surfaces transition into and out of the fixed-day hourly axis over a 260 ms baseline from the current visible frame; reduced motion settles directly.
- Animation does not advance or rewrite selection. Current-time entry is the only intended selection retarget for daily double-tap.
- Repeated mode requests retarget smoothly from the visible frame. Timeline taps and drags cannot alter behavior during transition.
- Hourly mode and coordinator selection survive active-catalog generation replacement.
- Sticky Now returns only when daily ownership resumes.
- Focused tests, installed screenshots and UI hierarchy, device build/run logs, and specification diff are listed in `.codex/test-artifacts/209-p2-fixed-day-transition/README.md`.

## Board package

- `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.dot` (+ SVG/PNG)
- `.codex/concepts/P.2.35-hourly-mode-transition-ui-artwork-board.svg` (+ PNG and linked screenshot crops)

The package was rendered and shown for review. The owner approved both boards on 2026-12-13. These SHA-256 fingerprints identify the approved files and all linked screenshot crops:

| Board package file | SHA-256 |
| --- | --- |
| `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.dot` | `05720377e2e05d615b57520be71cf61df07611925552d5fb18864f7796be36b6` |
| `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.svg` | `aac6384cf897fefa8a50e869cc49e124971d3af6b01cc7517f2217dfa6e2d315` |
| `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.png` | `a6eb989384dc3f085727e3df5545bd0704df86dbc62e6476c278d94f1ec40d77` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-artwork-board.svg` | `7cd585f2ed39f3aa6edeea601ec005a86f94cbc3f46fba4e5053d0f10471f941` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-artwork-board.png` | `c4eda73e13feaee5a7b1341e999c58ac4ed21bcf6e5c8b522fa1273bdb1a0517` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-active-daily.png` | `e46bc49981de5473e5ba38fd14db6936527d059e39f4bab4018205a3119ea930` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-active-hourly.png` | `248cdf4f87b0b12f0fa55dceb0b21e92e01ce5ea5412849aad9763c28ad56689` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-active-transition.png` | `6e6f28eff37aa05430768523cb60cc666263d17f41d23b2d92e6905876c027ef` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-daily.png` | `aa634ec132015e319a8912ddd9d3d15db4badc64d155630f0e89e8bc995c862e8` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-hourly.png` | `b7456bb06b9d6e0bfcba5e2a37c282068312c0d52e986da06cabdf3aa242889c` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-return.png` | `77289d9f6064de34bcf7ae2016fb62644d412d4b5ba0d532d812df6e84cd19a2` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-transition.png` | `987006e4739e75ceef629bc953f3affed350cd9de4dbcdc4b03d3ccec8295e10` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-location-continuity.png` | `5d929ea4269baca247c0892e44319f04e63d144671bb40f0e89e8bc995c862e8` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-reduced-motion.png` | `d8ead8717316a3c45b3fb9cfd127f1e6e027f016a61297c311179a667d0b230f` |

## Verification record

- `python3 scripts/dev.py workflow` — `Workflow scaffold: OK`; repository cycle pointer remains `IDLE`.
- Focused `:app:testDebugUnitTest` selection — `BUILD SUCCESSFUL`; final repeat reported `UP-TO-DATE`.
- `python3 scripts/dev.py run --serial 8AKY0M32X` — `BUILD SUCCESSFUL`, streamed install succeeded, app started on Pixel 3 XL.
- `git diff --check` — run during final diff review; rerun after archive records are written.

## Pending

The P.2.35 exit is met and its evidence is ready for closeout. The user-authorized commit/push follows this approval record. Do not mark the next slice active; P.2.36 still requires its own board and approval.
