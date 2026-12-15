# Oxygen — Fixed-day hourly timeline roadmap

**Status:** Proposed for owner review. No slice, board, or execution plan is approved by this draft.

**Authority:** `AGENTS.md`, `docs/SPECIFICATION.md`, `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`, `docs/ROADMAP_SPECIFICATION.md`, `docs/ROADMAP.md`, and `docs/UI_DEVELOPMENT_WORKFLOW.md`. Proposed insertion: P.2 timeline workstream, following P.2.29. Preserve completed slice IDs and history. P.2.30 is the proposed sole NEXT; confirm canonical ordering before insertion. No chronological cycle ID is assigned here.

## Workstream objective

Replace the moving hourly tape with a stationary full-width timeline for one selected local calendar date. Daily double-tap expands the touched date into hourly mode. The hourly selector moves over a fixed axis, and forecast symbols appear only at the first supported condition and subsequent weather-event changes. The existing selected-time authority drives the main view as it does today. This workstream does not redesign the main view or implement the planned 24-hour weather-detail display.

## Workstream boundaries and invariants

- Daily navigation, artwork, tap travel, and existing selection behavior remain intact. The Sticky Now block is **daily-only**: inactive in hourly mode, including its fill, docking, hit regions, tap callback and block-specific accessibility action. Restore the block's existing behavior on return to daily. Independent main-view return-to-now and existing non-block reset routes retain their semantics.
- A normal day spans midnight to midnight across the usable timeline width. A local DST day spans its true 23 or 25 elapsed hours, not a fabricated 24-hour duration. The terminal midnight is a boundary, not a selectable instant belonging to the displayed day.
- The active-catalog selected `Instant`, and the existing fractional selected hour on the fixture route, remain authoritative. Derive date and selector position from selection; do not introduce competing persistent time or date state. Existing catalog boundaries, provenance and source-support semantics remain controlling.
- Scrubbing moves the selector, not ticks, the date header or event markers. It does not scroll into another date, snap to event markers, or generate minute-resolution weather facts. Existing external selection routes may select another date; the hourly display then follows that selection.
- Forecast events are a presentation projection, not a replacement for the original hourly data. No provider changes, scene engine changes, new weather artwork, alert subsystem, or detailed weather dashboard are authorized.
- Both active-catalog and fixture/debug timeline surfaces are in scope. Preserve readability, predictable gesture ownership and responsiveness. Slice-local checks only; cross-cutting system acceptance belongs to the TEST slice. Tests are added/run only with owner authorization.

## Ordered slices

### P.2.30 — Establish fixed-day hourly interaction contract — NEXT

**Objective/scope:** Reconcile the new interaction with the controlling specifications and document approved behavior before production changes. Inspect `CatalogTimeLabScreen.kt` (`CatalogForecastTimeline`), `ElasticForecastTimeline.kt`, `TimeLabScreen.kt`, `InstantTimeAxis.kt`, `ElasticTimeAxis.kt`, `CatalogTimelinePresentation.kt`, and the selected-time/activation callbacks. Identify the bounded hourly-only exceptions replacing the fixed central playhead, 48 dp/hour tape, repeated :30 symbol positions, moving date labels, and hourly drag direction. Preserve the daily contracts and historical completed work.

The behavior and artwork boards must resolve the complete daily-to-hourly-to-daily flow, marker meaning and date boundaries. Proposed defaults for review: daily double-tap enters at 7 AM local on the touched date; if 7 AM is outside coverage but the touched date has a selectable interval, clamp within that date and communicate the adjustment; retain the existing P.2.22 earliest-in-catalog 7 AM fallback for a completely out-of-window target, subject to owner approval. An in-window date with missing facts still opens normally. Hourly single tap remains a no-op, dragging moves the selector toward later time when moved right in LTR, stationary holds do not toggle mode, and hourly double-tap or main-area single tap returns to daily at the exact selected instant. Accessible scale entry without a touch coordinate retains the current selection. Explicitly require Sticky Now deactivation throughout hourly entry, steady state, and hourly exit until daily ownership resumes. Approve event equivalence, actual marker-time semantics, header/tick layout and dense-marker treatment; do not treat this draft as board approval.

**Depends on:** P.2.17, P.2.18, P.2.22, P.2.28, P.2.29, TL-01f.

**Exit:** Approved behavior and UI artwork package covers all affected states and open defaults. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` record the bounded hourly revision, its acceptance criteria, and the retained daily/data invariants. No production code changes. No unresolved product decision is silently delegated to implementation.

**Evidence:** At planning assign chronological `<cycle-id>`; retain the approved package and specification diff in `.codex/test-artifacts/<cycle-id>/`, closeout in `.codex/history/<cycle-id>.md`, and archived plan in `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.dot` (+ SVG/PNG) and `P.2.30-fixed-hourly-timeline-ui-artwork-board.svg` (+ PNG if separately useful). The contract board is not a substitute for later slice-specific approvals.

### P.2.31 — Project a complete local calendar day into fixed bounds — PLANNED

**Objective/scope:** Implement pure forward/inverse day-axis geometry for active catalog and equivalent fixed-fixture fractional-hour geometry. Reuse `InstantTimeAxis.localDayBounds()` and elapsed-time helpers; keep `ElasticTimeAxis` daily semantics unchanged. Use one approved usable rail rectangle for tick, marker, selector and pointer mappings. Project the day's true start and exclusive end onto the two rail endpoints. Calculate real hourly ticks and calendar labels (proposed major labels every six local hours, minor ticks for each real hour), including distinct repeated-hour identities and offset cues where needed. Mirror coordinates for RTL using the existing direction convention. Intersect the day with the catalog selectable interval independently of source-fact availability; map missing in-window facts normally and distinguish out-of-window portions. Inverse projection must clamp selection within the day's selectable interval; the terminal endpoint must not select the following date. Preserve the fixture's actual supported final sample rather than inventing a later sample or instant.

Do not implement rendering, compression, gestures, or new clock/date state in this slice. Do not reuse the existing selected-centered hourly scale as the final geometry. Width changes recompute coordinates without rewriting time.

**Depends on:** P.2.30.

**Exit:** Inspectable pure geometry demonstrates start/end, 7 AM, noon, sub-hour selection, inverse/forward consistency, stationary ticks under selection changes, and 23/25-hour local days. Repeated hours retain distinct positions; nonexistent hours are not fabricated. Partial coverage and the right-hand exclusive boundary produce correct selectable bounds. Fixture geometry has equivalent semantics within its supported domain. Daily mapping is unchanged.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` geometry examples and scoped verification; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.31-fixed-day-axis-behavior-board.dot` (+ SVG/PNG). Pure geometry only; UI artwork belongs to the rendering slice.

### P.2.32 — Project and compress supported weather-event changes — PLANNED

**Objective/scope:** Derive a typed selected-date event-marker list in presentation from the existing canonical weather-event projection and fixture condition mapping. Use `CatalogTimelinePresentation.kt`, `CanonicalForecastProjection.kt`, `CatalogWindow.kt`, `WeatherEventFact.kt`, and the existing weather-symbol library. Reuse existing primary-event selection and priority fallback; do not add a second meteorological classifier. Inspect expected support and supplied facts rather than treating the current sparse `CatalogHourView` list as evidence of continuous coverage. Use a deterministic compression pass in chronological order; calculate/cache it for the selected date and catalog context, not for every pointer movement.

Emit the first supported event in each contiguous supported sequence and each subsequent change in the approved semantic event identity. Preserve return to an earlier condition (clear → cloudy → clear), meaningful precipitation intensity/type changes, and existing weather-event priority. Proposed equivalence: normalize cosmetic sunny/clear-night, mostly-sunny/mostly-clear-night and partly-sunny/partly-cloudy-night variants without collapsing genuinely different conditions. Preserve the original symbol and source evidence; no extra marker is created solely for a cosmetic day/night variant. Temperature, wind magnitude, probability and other numeric changes do not by themselves generate a marker. A supplied categorical event such as WINDY_GUSTY remains eligible under the existing event priority.

Each marker retains the source event identity, semantic comparison key, source valid time, timeline anchor, existing symbol and supported-data context. Use the supported source valid time or explicitly supplied transition timestamp, never the legacy :30 visual midpoint as an invented onset. A marker means the first supplied sample of a changed event, not a verified physical onset. An hourly-only source changing at 11 AM produces an 11 AM marker; 11:30 is allowed only when data supports that timestamp. Reset the compression sequence across missing expected or unsupported condition records. Do not create a synthetic weather symbol for gaps or promote carried scene conditions to new supplied events. Preserve gap information and all underlying forecast facts, sample times and accessible browser rows.

**Depends on:** P.2.30. Independent of P.2.31.

**Exit:** A full supported constant day produces one initial marker. Clear at 07:00, cloudy at 11:00, rain at 14:00, and clear at 18:00 yield four markers when those are the day's first/changed supplied samples; intervening identical records yield none. Day/night-only variants do not add markers under the approved equivalence rule. Missing/unsupported periods break continuity; a resumed supported sequence emits its own initial marker. An entirely unavailable day produces no weather symbols. Active-catalog and fixture/debug presentations retain original selectable facts. Event identities and timestamps are inspectable before UI integration.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` marker lists, source-to-marker comparisons and scoped verification; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.32-weather-event-compression-behavior-board.dot` (+ SVG/PNG). No UI change in this slice.

### P.2.33 — Render the stationary hourly timeline and basic selector — PLANNED

**Objective/scope:** Replace the steady hourly branch on `CatalogForecastTimeline` and `ElasticForecastTimeline` with a fixed full-day presentation using P.2.31 geometry and P.2.32 markers. Reuse the existing timeline overlay and symbol artwork. In vertical order render: stationary weekday/date header; event-symbol band above the rail; stationary rail with real-hour ticks and readable major time labels; selected-time cue associated with the movable playhead. Keep the date centered over the day, not over the moving selector. Anchor each symbol to the event timestamp; edge labels and glyph bounds must remain visible without shifting the actual anchor. Preserve the existing per-route time/sample disclosure; the catalog time remains minute-precise, and fixture sample cues must not misrepresent the fractional selector.

Use the approved dense-event policy: a 360 dp viewport provides less than 15 dp per hour before insets, so 24 dp icons cannot always fit in one row. Prefer bounded staggered lanes with anchor stems; when space is insufficient, use an approved cluster/overflow representation that retains the true event anchors and all events in the existing accessible forecast route. Do not silently discard or retime markers. Show explicit unavailable/partial-day coverage using approved treatment distinct from unchanged supported conditions. Preserve overall scene and daily layout unless an owner-approved hourly-only band adjustment is required.

Integrate the minimal position-based drag at the same time as exposing the fixed axis, using the existing selection callback. Do not ship a stationary axis with the old reversed tape-drag mechanics. Render no Sticky Now fill or block in hourly mode and give it no hourly hit target. Do not redesign main-view content.

**Depends on:** P.2.31, P.2.32.

**Exit:** Installed catalog and fixture hourly views show the entire selected date without scrolling, one marker per supported event sequence/change, a stable header and tick positions, readable endpoint labels, and a selector that moves while the rail stays still. Quiet, changing, dense, missing and partial-day examples follow approved marker and coverage treatments. No Sticky Now block is visible in hourly mode. Existing daily view matches its reference. Record scoped responsiveness, readability and basic drag observations.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` installed quiet/dense/gap/edge/hourly/daily screenshots and basic interaction record; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.33-fixed-hourly-rendering-behavior-board.dot` (+ SVG/PNG) and `P.2.33-fixed-hourly-rendering-ui-artwork-board.svg` (PNG if separately useful), showing both surfaces, selected-time extremes and dense/gap states.

### P.2.34 — Complete moving-selector gestures and selection ownership — PLANNED

**Objective/scope:** Complete fixed-hourly gesture behavior in both timeline surfaces using existing gesture recognizers/callbacks and P.2.31 geometry. On recognized horizontal drag, move the selector with the pointer (retain grab offset if dragging the selector; proposed direct positioning at the dragged coordinate when scrubbing elsewhere in the rail). Do not trigger a time change from an unrecognized tap. Maintain fractional selection, direction reversal, clamping at the selected day's supported limits, and correct mirror behavior in RTL. Use generation-aware catalog callbacks; never create a second persistent selection or a separate hourly forecast store. Reuse existing scene/presentation updates through the selected-time authority. Keep no inertia, elastic overscroll, event snapping, or automatic date paging.

Preserve hourly single-tap no-op, double-tap collapse, stationary hold no-op, release retention, main-area ownership and accessible scale/browser actions as approved in P.2.30. Cancel or resolve pending single/double-tap and daily tap motion on mode/context changes so an hourly drag cannot activate daily travel. Disable every Sticky Now block-specific hit/action in hourly mode, including its accessibility action; retain independent reset routes. Verify pointer cancellation does not commit an unintended tap or mode change. Keep daily tape drag and existing tap-travel rules unchanged.

**Depends on:** P.2.33.

**Exit:** Installed gestures move the selector toward later/earlier times in the approved direction, reverse continuously, select times with and without markers, and stay on the displayed date even at either endpoint. Release remains hourly; double-tap and main-area collapse preserve exact selection. Cancelled/held/tapped gestures respect the approved contract. No Sticky Now block action or daily travel can fire during hourly interaction. Existing daily drag/tap/Now behavior remains intact. No full system matrix is run in this slice.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` scoped installed interaction recording or annotated captures with before/after selected times and outcomes; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.34-hourly-selector-gestures-behavior-board.dot` (+ SVG/PNG) and `P.2.34-hourly-selector-gestures-ui-artwork-board.svg` (PNG if separately useful), showing pointer/selector movement, bounds and gesture outcomes.

### P.2.35 — Animate fixed-day mode transitions and reconcile selection context — DONE (2026-12-13; re-scoped)

**Objective/scope:** On both the active-catalog and fixture/debug timeline surfaces, animate between the retained daily tape and the settled P.2.30 fixed-day hourly axis. On daily double-tap, start from the actual daily presentation for the touched date and expand that date to the usable rail width as adjacent dates leave. Focus entry on current local time on the touched date: today's active-catalog date uses the exact current `Instant`, another catalog date uses the current local wall-clock time in that date, and the fixture/debug route maps device-local wall time to its touched date while retaining fractional selection. Catalog coverage clamps within the touched date; for an out-of-window date, use the first covered date supporting the current wall time, or earliest selectable instant if none does. Communicate any adjustment. Transition the daily summary into the fixed date heading, ticks, and P.2.32 event markers; visually carry the selector to its true coordinate on the hourly axis. The reverse transition restores the daily tape around the exact authoritative selected time. Use the existing 260 ms tween as the review baseline. Animation frames are presentation only: they never advance selected time. The explicit daily current-time target may retarget selection; coordinate-free scale entry retains it.

When a mode request interrupts a transition, retarget from the currently visible frame. With reduced motion, settle directly to the requested mode. Gate timeline taps and drags until the transition settles; keep the accessible scale action and external selection routes available so they can retarget mode or update the authoritative instant. Keep one mode's semantic ownership at a time and the Sticky Now block inactive from hourly entry until daily ownership resumes after exit. The visual baseline is a touched-day expansion into the fixed axis with the daily summary transitioning into hourly labels and event markers; installed evidence and boards will show the resulting treatment.

While hourly mode owns the timeline, reproject its date, bounds, event markers, header/ticks, and selector together from the latest selected-time authority and active presentation context. Adjacent-date main-view swipes, independent return-to-now, and accessible browser selections retain their existing selection semantics; if they choose another date, hourly mode follows that selection. Viewport or zone changes recompute projection without introducing separate time/date state. If location change, refresh, or another catalog generation replaces the active context while hourly mode is selected, retain hourly mode and bind it to the catalog coordinator's preserved or clamped selection and its existing adjustment notice. Do not add a new hourly Now action, forecast clock, main-view gesture, provider/scene behavior, or weather detail.

**Depends on:** P.2.30 and P.2.32 (completed; geometry/rendering/gesture work from draft P.2.31, P.2.33, and P.2.34 is not a prerequisite for this transition/context slice).

**Exit:** On both installed routes, entry and exit reach the exact P.2.30 hourly and daily layouts through the reviewed transition, without animation-frame changes to authoritative selection. The touched date, selector, event markers, and fixed labels remain coherent through transitions and external selection. A catalog generation replacement while hourly mode is active preserves hourly mode and uses the coordinator's preserved/clamped instant and existing notice. A renewed mode request retargets from the visible frame; reduced motion settles immediately. One mode owns input/semantics throughout each transition, and Sticky Now remains absent/inactive until daily ownership resumes. Daily navigation, main-view callbacks, selected-time authority, responsiveness, and readability remain intact.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` installed entry/intermediate/steady/return captures and scoped interaction/context observations for active-catalog and fixture/debug routes; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Owner-approved 2026-12-13: `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.dot` (+ SVG/PNG) and `.codex/concepts/P.2.35-hourly-mode-transition-ui-artwork-board.svg` (+ PNG and linked screenshot crops in `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/`). The package covers entry, steady hourly, exit, interrupted retargeting, reduced motion, catalog generation replacement, and single-mode ownership. These post-implementation boards explain and do not replace installed acceptance evidence.

Approved package SHA-256 fingerprints:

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
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-daily.png` | `aa634ec132015e319a8912ddd9d3d15db4badc64d155630f0d4808e6af7c9e78` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-hourly.png` | `b7456bb06b9d6e0bfcba5e2a37c282068312c0d52e986da06cabdf3aa242889c` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-return.png` | `77289d9f6064de34bcf7ae2016fb62644d412d4b5ba0d532d812df6e84cd19a2` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-fixture-transition.png` | `987006e4739e75ceef629bc953f3affed350cd9de4dbcdc4b03d3ccec8295e10` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-location-continuity.png` | `5d929ea4269baca247c0892e44319f04e63d144671bb40f0e89e8bc995c862e8` |
| `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/ui-reduced-motion.png` | `d8ead8717316a3c45b3fb9cfd127f1e6e027f016a61297c311179a667d0b230f` |

### P.2.36 — Fixed hourly timeline integration acceptance (TEST) — PLANNED

**Objective/scope:** Independently verify the integrated feature against the controlling specifications and approved slice exits. This is the dedicated cross-cutting TEST slice, not a new product-design slice. Review production paths and evidence for both active-catalog and fixture/debug routes. Verify authorized scenarios: quiet and frequently changing conditions; gap and partial coverage; midnight and local DST dates; LTR/RTL chronology and drag direction; narrow and landscape viewports, larger fonts, contrast on bright/dark scenes; existing forecast browser and scale actions; reduced motion; live, simulated and recorded catalog replacement; pointer/animation interruption; daily navigation and Sticky Now lifecycle. Verify that uncompressed forecast facts remain independently selectable, event anchors follow source time, and no main-view behavior changed outside the agreed selection integration. Record device and configuration details; use existing Pixel 3 XL workflow when available. **TalkBack traversal and TalkBack-driven action testing are excluded from this roadmap's verification scope.**

Review the diff for obsolete moving-hourly tape drawing/gesture branches, duplicate time ownership and unnecessary abstractions; do not remove shared daily geometry. If a bounded defect prevents the exit, record evidence and plan correction according to roadmap replanning rules rather than widening the TEST slice. Run only owner-authorized verification commands.

**Depends on:** P.2.35.

**Exit:** Actual installed evidence and authorized verification demonstrate each approved requirement across the applicable acceptance matrix, excluding TalkBack traversal and TalkBack-driven action testing. Daily Sticky Now still pins and selects normally, while hourly mode has no block rendering, docking, hit testing or block-specific action. Event/time mappings and transition requirements agree with the approved contract; preserving existing accessibility behavior does not constitute TalkBack acceptance. Exact results and limitations are recorded; unverified or failed in-scope obligations are not marked DONE.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` acceptance matrix, screenshots, scoped interaction recordings and authorized command logs; `.codex/history/<cycle-id>.md`; `.codex/history/plans/<cycle-id>.md`.

**Slice board(s):** Pending `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-board.dot` (+ SVG/PNG) and `P.2.36-hourly-integration-acceptance-ui-artwork-board.svg` (PNG if separately useful), defining acceptance states and evidence expectations.

## Review and sequencing

P.2.30 → P.2.32 → P.2.35 → P.2.36. P.2.31, P.2.33, and P.2.34 are excluded as dependencies of the re-scoped P.2.35 because their geometry, rendering, and gesture scope is covered by completed P.2.30. Their draft entries remain pending disposition and do not block P.2.35.

Owner decisions recorded for P.2.35: preserve hourly mode through catalog generation replacement and rebind from the coordinator's preserved/clamped selection; retarget a repeated mode change from the current visible transition frame; gate timeline taps and drags until settled while leaving the accessible scale action and external selection routes available. The owner also directed entry focus to current local time rather than 7:00 AM. The implementation and focused checks preceded board review under the authorized experimental order. The owner approved the exact board package above; its touched-date/current-wall-time interpretation applies exact current `Instant` to today's active-catalog date and maps local wall time to another touched date. Focused checks passed with `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest' --tests 'com.oxygen.weather.timeline.presentation.TimelineModeTransitionTest' --tests 'com.oxygen.weather.timeline.presentation.ElasticTimeAxisTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest'`. The Pixel 3 XL is `8AKY0M32X`; installed screenshots, UI hierarchy captures, reduced-motion state, catalog replacement, transition retarget and interaction gate observations are in `.codex/test-artifacts/209-p2-fixed-day-transition/`. Exact commands, outcomes, and limits are recorded in its evidence README.

**Owner scope direction (2026-12-13):** TalkBack traversal and TalkBack-driven accessibility-action verification are excluded from P.2.36 and this hourly-timeline roadmap. Do not treat missing TalkBack evidence as a blocker or claim TalkBack acceptance. This excludes verification only; it does not remove or alter the product's existing accessibility behavior or broader accessibility obligations outside this roadmap.
