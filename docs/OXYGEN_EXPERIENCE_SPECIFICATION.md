# Oxygen — Experience & Interaction Specification

**Document ID:** OXY-UX-001
**Version:** 0.1 — adopted 2026-10-24
**Prepared:** 2026-10-24
**Target repository:** [`davidyanceyjr/oxygenwx-elastic-timeline`](https://github.com/davidyanceyjr/oxygenwx-elastic-timeline)
**Repository evidence baseline:** `main` at `718f271d58818038c866a9572278512e8a4eef2b` (2026-10-24 UTC)
**Location:** `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`
**Status:** Adopted as the experience-level companion to `docs/SPECIFICATION.md`; **not** an assertion that all requirements are implemented or accepted. `docs/SPECIFICATION.md` remains controlling for prototype scope and hard semantic/architecture constraints; this document supplies experience principles and acceptance criteria. Conflicts require a bounded owner decision recorded in `docs/SPECIFICATION.md` before implementation. Existing `.codex` history remains the authority for what was previously implemented or verified.

> **Weather is the experience. Time is the interface. Data is the truth.**

## 1. Purpose and product promise

Oxygen is a modern weather experience in which a person *explores the coming atmosphere* instead of navigating through a succession of cards, tabs, and forecast tables. The interface should be visually expressive, comfortable in one hand, easy to learn through ordinary touch, and accurate about what the forecast can and cannot tell us.

A user should be able to answer, without hunting through screens:

1. What is the weather like now?
2. What will conditions look and feel like on a particular day?
3. Approximately when should rain stop, skies clear, or temperatures change?
4. What forecast time am I examining, and how can I return to now immediately?
5. Where did the forecast come from, how fresh is it, and what information is missing?

Every gesture and visual effect must preserve readable forecast facts, predictable time navigation, and truthful data meaning.

## 2. Authority, maturity, and scope

### 2.1 Source-of-truth boundary

This is the experience specification for the **successor OxygenWX app** in this repository. Completed WX cycles added live catalog loading, manual location selection, location-scoped storage and refresh, and separate synthetic development routes. The deprecated oxygenWX application and its production files are outside this repository's change boundary; its four-page navigation is not the successor app's navigation contract.

- The new project's `AGENTS.md`, `docs/SPECIFICATION.md`, root `ROADMAP.md`, and `docs/UI_DEVELOPMENT_WORKFLOW.md` guide current review. Earlier `.codex/` cycle records remain historical evidence.
- This document supplies **adopted experience-level acceptance criteria** and future product direction. The adoption and baseline reconciliation are recorded in `.codex/history/022-experience-spec-adoption.md`.
- Current tasks authorize bounded successor work under `AGENTS.md`; this specification alone does not authorize unrelated implementation.
- No WX work authorizes modifying the deprecated application's navigation, weather services, or data cache.
- Read actual code and the latest local working tree before implementation: the GitHub snapshot may lag active local Codex work.

### 2.2 Status terminology

- **Established prototype behavior:** present in the inspected source, with some on-device evidence recorded in `.codex/history/`.
- **Required design invariant:** a rule that future work must preserve after owner adoption; a test or device review may still be missing.
- **Candidate enhancement:** an interesting direction but not committed scope.
- **Production gate:** a prerequisite for removing demo limitations or claiming release readiness.

### 2.3 Current successor capabilities and limits

The current app has a live Open-Meteo catalog source, manual location search and selection, location-scoped catalog storage and refresh, and distinct simulated and replay development routes. These capabilities were added through completed WX slices; their exact verification and limits remain in the cycle evidence. Official alerts remain a separate future subsystem. Background GPS tracking, social features, advertising, accounts, and unbounded screen/navigation redesign remain outside the approved successor direction.

The successor's target catalog uses 28 local calendar dates: D-14 through D-1 as historical dates and D through D+13 as forecast dates, with D derived from `asOf` in the selected location's IANA timezone. Live, simulated, and replay data share one canonical schema. Missing fields remain missing, and official alerts are not catalog conditions. The immersive timeline and its selected-time, gesture, accessibility, RTL, reduced-motion, and readability invariants remain binding as data capabilities are added.

The app's scene and text presentation faithfully map supported supplied values and categorical conditions; design slices do not independently validate meteorological plausibility. A supported selected-time `CLEAR`, `PARTLY_CLOUDY`, or `CLOUDY` category can be represented as dry. Slice acceptance checks the supplied value against its intended presentation.

## 3. Non-negotiable experience principles

1. **Atmosphere first.** The screen is principally a weather scene, not a dashboard of opaque cards.
2. **Time is spatial.** The user can pull forecast time beneath a stable reading point, like a video-editor time ruler.
3. **One coherent interaction language.** The shuttle, main-view swipes, and return-to-now gesture should reinforce one another, not compete.
4. **Minimal permanent chrome.** Use compact labels, subtle ticks, and unobtrusive cues. Do not reintroduce a permanent daily/hourly button row or instructional footer without a new owner decision.
5. **No surprise jumps.** Scale-only transitions preserve the chosen timestamp. Under the current P.2.35 update, daily timeline double-tap focuses current local time on the touched date before entering hourly scale; the active catalog resolves dates and coverage as documented below. Returning from hourly to daily preserves the exact selected instant.
6. **Forecast values remain distinguishable from illustration.** Never present an interpolated visual transition as a measured minute-by-minute forecast.
7. **Reachability and clarity over novelty.** A beautiful gesture without a perceivable, accessible alternative is unfinished design.
8. **Motion is optional.** Reduced-motion users get the same forecast and navigation meaning.
9. **Measure on a device.** Screenshots and compiling source do not establish touch acceptance.

## 4. Interaction contract: current preferred model

**Interaction history:** The original prototype used long press to enter a uniform hourly time axis. The approved P.2.17 and P.2.22 revisions below replaced that entry gesture with a timeline double tap. P.2.30 replaces the moving hourly tape with a fixed local-date axis; the controlling current gesture and data rules are in `docs/SPECIFICATION.md`.

**Bounded owner-approved revision — P.2.17 (cycle 110, 2026-11-05):** For the active-catalog and fixture/debug timeline surfaces, double-tap toggles daily/hourly scale without selecting the touched date/hour; single taps on either timeline scale do nothing; and stationary hold or hold-then-drag does not activate hourly scale. Immediate daily dragging remains available; daily drag-release selection follows the bounded TL-01f update below. Hourly scrubbing, hourly-mode retention after release, main-area single-tap collapse, main-display double-tap fixture realignment, and the screen-reader scale action keep their existing meanings. This approved revision supersedes the timeline tap/hold rules below for these surfaces only. The remaining interaction and data invariants continue to apply.

**Bounded owner-approved update — TL-01f (cycle 137, 2026-11-14):** On the active-catalog and fixture/debug timeline surfaces, releasing a daily drag retains the exact local instant reached by scrubbing. Daily representative summary content remains at its established noon coordinate and does not retarget selection. Only an out-of-catalog target clamps to the nearest boundary, communicated through the existing selected-time cue and context. This updates daily drag release only; other P.2.17 gesture rules and the P.2.22 daily-entry exception remain unchanged.

**Bounded owner-approved exception — P.2.22 (cycle 116, 2026-11-06):** On the active-catalog and fixture/debug timeline surfaces, a daily timeline double-tap uses the completing tap's date and selects 7:00 AM local before entering hourly scale. If the touched date or target falls outside the catalog, carousel to the first in-catalog date's 7:00 AM entry. An hourly timeline double-tap returns to daily while preserving the exact selected instant and ignoring the coordinate. This exception replaces only the P.2.17 daily-entry selection and boundary behavior; single taps, holds, daily drag, hourly scrubbing, and other boundaries retain their existing rules.

**Owner-approved experimental update — Daily tap motion (2026-12-05):** On active-catalog and fixture/debug daily timelines, a recognized single tap selects the exact touched time and moves the selected instant linearly to it. The playhead-to-edge trip (3.5 days) takes 7 seconds; duration scales with distance, with a 180 ms minimum. The displayed weather and timeline follow that same selected instant throughout. Any timeline tap during travel pauses at the current instant and ignores its coordinate; the next tap starts toward its touched time. Manual dragging remains immediate. Daily double-tap keeps the P.2.22 hourly-entry meaning, and hourly single-tap remains a no-op. This update supersedes only the P.2.17 single-tap no-op rule.

**Owner-approved experimental update — P.2.30 fixed hourly date (2026-12-11):** In hourly mode on both active-catalog and fixture/debug surfaces, show the selected local calendar date on a stationary full-width axis. A local day spans its actual 23, 24, or 25 elapsed hours; the next midnight is a visible, non-selectable boundary. The selected catalog `Instant` or existing fixture fractional hour determines the date and selector position. Scrubbing moves the selector only; ticks, date heading, and weather-event markers stay anchored. In LTR, moving right selects later time. Do not cross into another date, snap to a marker, or derive minute-resolution weather. Mark the first supported mapped condition and later mapped changes at each source fact's actual time; missing symbols add no marker and do not reset the last supported symbol. Daily double-tap enters at 7:00 AM local on the touched date. If 7:00 AM is outside coverage but that date has a selectable interval, clamp within that date and communicate the selected time. A wholly out-of-window target uses P.2.22's earliest in-catalog 7:00 AM; when no in-catalog 7:00 AM exists, use the earliest selectable instant with an adjustment cue. In-window dates with missing facts still open. Hourly single tap and stationary hold do nothing. Hourly double-tap or main-area single tap returns to daily at the exact selected instant. Accessible scale entry without a touch coordinate retains selection. The active-catalog Sticky Now block (fill, docking, hit region, tap behavior, and block-specific accessibility action) is inactive during hourly entry and hourly mode and resumes with daily ownership. Independent main-view return-to-now and other reset routes retain their meanings. Daily navigation, artwork, tap travel, selected-time authority, catalog support/provenance, and fixture/debug fraction remain unchanged. This revision supersedes earlier hourly-only playhead, 48 dp/hour tape, half-hour icon placement, moving date labels, and drag-direction rules; it does not redesign the main view or add detailed weather panels.

**Owner-directed experimental update — P.2.32 supported event markers (2026-12-12):** Catalog markers use the selected date's exact declared `CONDITIONS` support points and existing canonical event projection/priority. Fixture/debug markers use the complete hourly source condition and its existing mapping. Compare exact source event IDs (`WeatherEventId` for catalogs, `PresentedCondition` for fixtures), so day/night event variants remain distinct. Mark the first supported sample in each sequence and each later identity change at the actual source time; the marker identifies a supplied sample, not physical onset. An expected point with a missing, empty, unsupported, or unmapped condition resets continuity and emits no marker. A gap greater than one elapsed hour between expected points also resets continuity; exactly one hour remains continuous. The next supported sample after a break is marked even if its identity repeats. This changes event-marker projection only and supersedes P.2.30's statement that missing symbols do not reset marker continuity; underlying facts, catalog support/provenance, selected-time authority, daily behavior, and P.2.30 hourly geometry remain intact. At an axis edge, keep the time tether on the exact sample coordinate and inset only the glyph. Retain the existing two-lane marker staggering.

**Owner-directed experimental update — P.2.35 transitions and current-time entry (2026-12-13):** On daily double-tap, enter hourly at the current local clock time on the touched date. For today's active-catalog date, use the exact current `Instant`; for another touched date, apply the current local wall-clock time in the catalog's zone. On fixture/debug, apply device-local wall time to the touched fixture date and preserve the fractional hour; the selected-time label displays minutes, while weather facts remain source-hour values. For an active-catalog touched date with partial coverage, clamp within that date and communicate the adjusted time. If the touched date is wholly outside coverage, select the first covered date that supports the current local wall-clock time; if none does, select the earliest selectable instant and communicate the adjustment. This supersedes only P.2.22/P.2.30's 7:00 AM entry target and fallback. An in-window date with missing facts still opens normally.

Both timeline surfaces animate from daily to the fixed hourly axis and back over 260 ms. The touched-day daily presentation expands into the hourly axis while the selector reaches its coordinate from the same authoritative selection; returning to daily preserves that exact selection. Transition frames do not write time. A renewed mode request starts from the currently visible frame; reduced motion settles immediately. Timeline taps and drags are gated until settled, while the accessible scale action and external selection routes remain available. Hourly semantics own the timeline throughout entry, steady mode, and exit. The active-catalog Sticky Now block remains hidden and inactive until daily ownership resumes; independent main-view return-to-now and non-block reset routes keep their prior behavior. Hourly mode persists through active catalog generation replacement and follows the coordinator's preserved/clamped instant and existing notice. This update changes no provider, scene, weather-fact, daily navigation, or detailed-dashboard behavior.

### 4.1 Stable selected time

The single authoritative value is the **selected forecast moment**. UI position, zoom/scale, animation fraction, and rendered weather are functions of that value, not independent competing clocks.

- Daily mode keeps its fixed central playhead. In hourly mode, the same selected moment determines the selector coordinate on the stationary selected-date axis; scale changes do not rewrite the moment.
- The screen may shift from a daily representative illustration to an hourly illustration at the same selected time; **presentation mode is not the underlying timestamp**.
- Daily drag release retains the exact local instant reached by scrubbing. The daily summary may keep representative content at its noon coordinate without retargeting selection; only an out-of-catalog target clamps to the nearest boundary through the existing selected-time cue and context. Under P.2.35, a daily timeline double-tap enters at current local time on the touched date; the active catalog uses the exact current instant for today's date and maps current local wall time onto another touched date. A scale-only collapse preserves the exact selected instant, even when the daily view shows a day summary.
- In-window hours or days with missing facts remain selectable and navigable. Show unavailable source facts explicitly, never as zero. An eligible interior absent expected hour may display the preceding supplied condition and scene only with its original source time disclosed; that display is older evidence, not a condition supplied for the selected hour. Leading/trailing gaps and unsupported or empty supplied conditions make no hourly condition claim. A data refresh must not silently retarget selection.
- Targets beyond the first or last selectable catalog instant clamp to the nearest boundary with a communicated adjustment, except for the bounded P.2.35 daily-entry resolution: use the touched date's selectable interval when it intersects coverage; for a wholly out-of-window date use the first covered date that supports the current local wall-clock time, or the first selectable instant if none does. Do not wrap, pad, or extrapolate any other target beyond the catalog window.

### 4.2 Timeline shuttle — daily navigation

**Established prototype behavior**

- A narrow time tape floats near the bottom over a subtle contrast gradient; its touch region can be larger than the visible artwork.
- Three-letter day labels (`FRI`, `SAT`, `SUN`) and day boundary ticks map to actual dates.
- A small, subdued center marker plus larger selected label indicates the selected time; no oversized thumb, panel, or full-height ruler is required.
- **Tap:** a recognized daily single tap moves selection to its exact touched time over 7 seconds for a 3.5-day trip, scaled with distance. Tapping the active-catalog NOW day block selects the current instant directly, without travel animation. A tap during travel pauses at the current selection and ignores its coordinate; the next tap retargets from there. Under P.2.35, a daily double-tap enters hourly at current local time on the touched date; the active catalog uses the exact current instant for today's date and maps local wall time to another touched date, while the fixture retains a fractional hour. An hourly single tap remains a no-op, and an hourly double-tap returns to daily without changing the exact selection or using its coordinate.
- **Immediate horizontal drag:** move the **tape** beneath the central reading position. Drag left advances toward later dates; drag right moves toward earlier dates.
- **Release in daily browsing:** retain the exact local instant reached by scrubbing, subject to the existing clamp only when the target is outside the supported interval. A displayed day summary is a daily representation, not an hourly fact, and its noon representative coordinate does not retarget selection. Communicate a boundary clamp through the existing selected-time cue and context.
- Day labels remain compact; favor spatial breathing room over more controls.

**Acceptance:** the shuttle remains reachable, the atmospheric canvas remains visually dominant, and a user can reach a future Saturday directly instead of scrubbing hour by hour across intermediate days. Daily taps move selection smoothly through the forecast; the NOW block returns directly to the current instant; tapping during travel pauses without jumping, and the following tap retargets. Daily drag browsing remains available.

### 4.3 Timeline shuttle — hourly precision

**Established prototype behavior**

**Bounded owner-approved update — P.2.24 (cycle 124, 2026-11-09):** On the active-catalog and fixture/debug surfaces, hourly precision uses a uniform 48 dp/hour scale and supported hourly symbols use 24 dp at their existing `:30` visual midpoints. Existing mapping, icon-free missing/unsupported samples, selected-time authority, daily layout, and gesture rules remain unchanged.

**Bounded owner-approved update — P.2.25 (cycle 126, 2026-11-10):** On both timeline surfaces, steady hourly mode shows the selected local date's uppercase three-letter weekday centered above the fixed playhead, using the existing daily selected-label emphasis. Other visible dates keep weekday labels at local midnight; suppress the selected date's duplicate midnight text while retaining its boundary tick. Suppress another date's weekday text only while its centered text bounds overlap the focused label's bounds; retain its midnight tick and restore the text when the bounds separate. Daily labels and artwork, selected-time authority, the 48 dp/hour scale, hourly symbols, forecast facts, and gestures remain unchanged.

**Bounded owner-approved update — P.2.30 (2026-12-11):** Replace the moving hourly tape with one stationary local-date axis across the usable timeline width. The left and right boundaries represent consecutive local midnights; day width follows real elapsed time, so DST dates span 23 or 25 hours. The right boundary is not selectable. Draw real local-hour ticks and a fixed selected-date heading. Label every third wall-clock hour; distinguish both occurrences of a repeated fall-back hour with their UTC-offset abbreviations. Existing active-catalog `Instant` and fixture fractional hour determine the selected date and selector location. Rightward LTR scrubbing moves the selector to later time without moving ticks, date header, or markers; RTL mirrors the gesture. The selector remains within the selected date and supported interval. An external selection may change the date shown while hourly mode remains active.

Hourly weather markers are a projection of the existing mapped condition sequence: draw the first supported symbol and each later symbol change at its source fact's actual instant. Missing/unsupported symbols draw no marker and do not clear the last supported event for change detection. Markers do not replace or extend source facts. To keep dense changes readable, stagger marker symbols across two compact lanes while their vertical guides retain their source-time alignment. This supersedes hourly marker removal/half-hour placement and hourly spacing/date-label rules from earlier bounded revisions; daily artwork and navigation remain unchanged.

P.2.35 updates daily double-tap entry to current local time on the touched date. If that target falls outside coverage on an otherwise selectable date, clamp within the date and announce the adjustment. If the target date is wholly outside the catalog, use the first covered date supporting the current local wall-clock time; if none supports it, use the earliest selectable instant and announce it. A day inside the catalog window with missing facts enters normally. A timeline single tap and a stationary hold remain no-ops. Hourly double-tap and main-area single tap return to daily without changing the selected instant. Scale accessibility actions without a touch coordinate keep the current selection.

The active-catalog Sticky Now block belongs to daily mode. Its fill, edge docking, hit region, tap callback, and block-specific accessibility action are absent throughout hourly entry and hourly steady state, then resume on return to daily. Main-view return-to-now and non-block reset routes retain their existing behavior. Hourly facts stay at their supported source resolution; the fixed axis does not introduce minute-resolution forecasts or a weather-detail display.

- The date heading, tick axis, and event markers stay fixed while hourly dragging moves the selector. The active-catalog and fixture/debug selected-time labels show the selection to the minute; fixture weather facts continue to use supported source-hour values while its fractional selection remains authoritative.
- Releasing ends the current gesture but leaves hourly mode active. A main-area single tap returns to daily at the exact selected instant. An hourly timeline single tap is a no-op; double-tap returns to daily while preserving the exact instant and ignoring its coordinate. The hourly sampling and daily overview remain semantically distinct.
- A haptic confirmation of entering precision is appropriate; it must not be the only indication of the change.

**Acceptance:** the authoritative selected moment is unchanged by accessible scale entry, hourly release, or hourly-to-daily return. Releasing an hourly drag leaves hourly mode active; main-area single tap and timeline double-tap return to daily without changing the selected instant. A daily timeline single tap animates toward its exact touched instant, except a tap on the active-catalog NOW block, which selects now directly; a tap during travel pauses and the following tap retargets. Under P.2.35, daily double-tap focuses current local time on the touched date, clamps within that date's coverage with a notice, or selects the first covered date supporting that wall time; if none does, it communicates the earliest selectable instant. Entry and exit animate from the current visible frame over 260 ms; reduced motion settles directly; timeline taps and drags are gated until settled while accessible scale and external selection routes remain available. Hourly single tap and holds do not change mode or selection. Daily drag and fixed-axis hourly drag retain their separate meanings. Markers stay at source times while the selector moves; DST boundaries and supported coverage remain correct. P.2.32 marker acceptance compares exact event identity and restarts after a missing/unsupported expected condition point or a gap greater than one elapsed hour.

In steady hourly mode, one selected local date appears above the fixed full-day axis. The selector stays within that date; the terminal midnight boundary cannot be selected. Hour ticks and event markers do not move during scrubbing.

### 4.4 Main atmospheric view — shortcut navigation

**Established prototype behavior and successor rule**

- **Horizontal swipe on the central forecast summary:** in the fixed-fixture prototype, shift by 24 hours while preserving hour-of-day. In the successor, target the adjacent local calendar date at the same wall time. For a repeated local time, retain the prior offset when possible or choose the earlier occurrence; for a nonexistent local time, choose the first valid time. An in-window gap remains selected with unavailable source facts and any eligible, source-time-labeled preceding-condition display; an out-of-window target clamps to the nearest boundary with an adjustment notice.
- **Double-tap on the central summary/main temperature region:** the fixed-fixture prototype returns to its mapped fixture hour. Successor live reset targets the current instant at activation, including with a stale live catalog; simulated and recorded replay reset to catalog `asOf`. Out-of-window targets clamp with an adjustment notice.
- Main-view gestures are owned by the main-view touch region; shuttle gestures are owned by the timeline. They must not both consume the same touch sequence.
- Keep these shortcuts fast and repeatable, with no page transitions masquerading as weather changes.

The prototype's fixed 24-hour fixture days permit ±24-hour navigation. Successor navigation uses location-aware calendar-day operations; a calendar day may be 23 or 25 elapsed hours across daylight-saving transitions.

### 4.5 Gestural precedence and discoverability

- The earliest decisive gesture wins: timeline single tap (no-op under P.2.17), daily-entry/hourly-return timeline double-tap under P.2.22, immediate horizontal drag, main-view swipe, or main-view double-tap. Clear cancel paths on pointer loss or orientation change.
- The fixed playhead and labeled tick marks make the tape perceivable as interactive without a permanent tutorial bar.
- Prefer restrained, contextual, dismissible first-use education *only if device testing shows users fail to discover precision mode*.
- **Accessibility parity is mandatory before release:** TalkBack or other assistive input must offer a discoverable method of switching scale and moving time. The prototype's custom accessibility scale action is a beginning, not completed acceptance.
- Haptics must respect device/user settings; use sparingly at meaningful events, not every frame.

## 5. Visual and information hierarchy

### 5.1 Screen composition

Priority order:

1. **Atmospheric visual field** — full-bleed, dynamic, and subordinate to readable facts.
2. **Current selected forecast** — large temperature paired with a matching weather symbol, with the selected day/time visible on the timeline. The owner-approved SG.13 readout adds selected weather-event text between temperature and sunrise, superseding SG.12's omission of the central condition word. The condition name remains available through accessible semantics and the textual forecast browser. A carried prior-hour condition keeps visible source-time disclosure, and an unavailable condition may show an explicit status.
3. **Secondary facts** — a small, stable set such as precipitation chance, wind, and daily high/low; accessible in text.
4. **Timeline shuttle** — minimalist time-navigation instrument near the bottom, with a forgiving invisible touch region.
5. **Additional forecast facts** — reachable without permanently covering the scene when real data becomes available.

Avoid accumulating persistent mode rows, page bars, chip clusters, weather cards, and status banners. Every new permanent element must justify the portion of the atmospheric scene it obscures.

### 5.2 Weather scene

- The atmosphere responds to selected time and appropriate forecast fields: lighting, sky palette, cloudiness, precipitation identity, and time of day.
- For supported categorical weather conditions, the supplied selected-time category controls its scene mapping. `CLEAR`, `PARTLY_CLOUDY`, and `CLOUDY` can map to a dry scene. Missing or empty categorical input remains unavailable as a source fact; only an eligible interior absent hour may show a preceding supplied scene with its original source time. The app does not independently audit forecast plausibility.
- Scene transitions can be aesthetically continuous between hourly forecast samples, but **do not represent interpolated transitions as measured minute-by-minute forecasts**.
- A precipitation probability is **not** rainfall rate; rain-streak artwork must be treated as illustrative unless actual precipitation-intensity inputs exist.
- Sun position remains illustrative unless a location/date solar-position model supplies it. When sunrise and sunset instants are available for the selected location, local date, and IANA timezone, the sun cue may use those exact event times for its horizon crossings in every weather scene; do not infer missing events or claim precise azimuth/elevation from those two times alone.
- Decorative terrain, clouds, stars, and textures are optional. They must never cover critical information or cause excessive battery drain.
- Daily overview should use an honestly labeled representative or aggregated day visualization; hourly precision should represent the selected hour. Switching these display lenses may alter the scene even when the selected moment does not change.

### 5.3 Weather-encoded timeline — candidate enhancement

Optional weather segments could hint at clear, cloudy, wet, or stormy periods using **subtle** nonexclusive visual encodings. Keep tick marks and labels readable without color, and do not imply an exact rain onset or severity if the underlying data cannot support it.

### 5.4 Appearance constraints

- Small uppercase day markers and compact hour labels; selected label visibly but modestly enlarged.
- Restrained luminance changes and clear information typography; avoid excessive glow, glass, saturation, or parallax.
- Timeline contrast must work against both bright day scenes and dark storm/night scenes.
- Respect system bars, display cutouts, compact handsets, font scale, orientation, and RTL layout. Chronology must remain interpretable in every supported direction.
- Preserve 48 dp-equivalent touch accessibility where feasible even when artwork appears much smaller; existing prototype uses an 84 dp touch region.

## 6. Forecast values and unavailable states

**Prototype:** currently uses deterministic **DEMO DATA**. Keep that label as long as demo values are shown. The atmospheric scene is an illustration, not a live observation or nowcast.

**Production gate:** once real data is introduced, each selected forecast state must present:

- Location and appropriate local time / timezone.
- The supplied forecast values and their valid times.
- Availability and missing values. Missing is not `0` and must not be silently imputed.
- Forecast horizon limits and available granularities; do not synthesize 72 hours if only 36 are present.
- If an official-alert subsystem is offered, keep alerts separate from decorative or inferred storm imagery. Real-data integration does not require alerts. Before the subsystem exists, an empty display must not imply that no alerts exist.

If a value is unavailable, the shell should remain navigable and show that unavailable state instead of substituting an invented value.

## 7. Proposed Compose architecture

The current project already separates synthetic data (`data/`), typed presentation (`presentation/`), and Compose views (`ui/`). Continue that boundary.

```text
Forecast samples
          |
          v
Typed time-aware forecast projection  --->  accessible text + semantic state
          |
   selectedForecastMoment  (single authoritative time)
          |
     +----+-------------------+
     |                        |
 Timeline projection      Atmospheric scene
 (time <-> pixels)        (visual-only frame)
     |
 Gesture reducer
 (tap / drag / hold / release / cancel / reset)
```

Suggested explicit state categories (conceptual, not a required rename of current code):

- `selectedForecastMoment`: absolute, location-aware forecast time on the catalog route; the separate fixture timeline retains its fractional-hour selection.
- `timeScale`: daily versus hourly. Neither scale nor zoom may rewrite the selected moment.
- `gesturePhase`: idle, candidate tap/hold, day drag, hour drag, settling, or canceled.
- `animatedScaleFraction`: presentation-only animation state.
- `availableForecastWindow`: first/last actual data times; all navigation clamps within it.
- `viewProjection`: daily-overview or hourly-fact presentation derived explicitly from the selected moment and current scale.

**Technical invariants**

1. Mapping from time to x-coordinate is monotonic and invertible over the supported range.
2. `xForTime(selectedTime) == fixedPlayheadX` for all valid scale fractions.
3. A change in zoom factor alone never modifies `selectedTime`.
4. Drawing state, haptics, and gesture state cannot trigger provider refresh or modify cached weather.
5. Rendering may interpolate aesthetics; forecast facts retain valid sample timestamps and explicit granularity.
6. Critical text and accessibility labels come from the presentation model, not from parsing graphics or formatted strings.
7. The time tape and the central display have distinct gesture owners; system Back and assistive gestures remain usable.

## 8. Performance, motion, battery, and accessibility

**Requirements for later implementation acceptance, not measured claims:**

- Profile frame-time distribution and dropped frames on actual hardware during a defined scrub and scene workload. Each bounded implementation plan states its device baseline, measurement method, and justified pass threshold; 60 fps is a design aim, not an unmeasured acceptance claim.
- Never block the UI thread on forecast I/O, geocoding, cache parsing, or heavyweight scene construction.
- Keep per-frame allocations low; cache stable paths/brushes where helpful; avoid unnecessary whole-screen recomposition from tiny pointer changes.
- Stop decorative animation when the view is not visible or the app is backgrounded.
- Honor system reduced-motion settings: an immediate or substantially reduced-motion scene must communicate the same selected time and forecast meaning.
- Dedicated `TEST` slices verify TalkBack traversal and accessible actions on an installed device, including spoken date, local time, current scale, condition, and selected forecast facts.
- Dedicated `TEST` slices verify larger text, font scaling, contrast on bright/dark weather, narrow widths, landscape, and chronology with RTL locales.
- Make tap and double-tap targets discernible for motor accessibility; support non-gesture navigation before production release without restoring an intrusive persistent control strip.

Every slice records pass/fail/not-run results only for checks in its own scope. Design and implementation slices verify their selected values, affected states, and directly changed interactions; they do not run RTL, TalkBack, or broad system/environment matrices. Dedicated `TEST` slices own the cross-cutting matrix for compact and landscape layouts, large font, RTL, reduced motion, TalkBack, non-gesture actions, and performance. Each `TEST` plan records its exact workload, device/build, settings, measurement method, evidence, and justified numeric thresholds where useful. Do not claim system acceptance from a focused design slice.

## 9. Acceptance scenarios and evidence

A bounded development cycle should select scenarios relevant to its modification, then preserve **actual** results (pass/fail/not run) and installed evidence under `.codex/test-artifacts/<cycle>/`.

Scenarios involving broad system settings or cross-cutting accessibility/environment acceptance are assigned to dedicated `TEST` slices. Design slices select only scenarios that directly establish their scoped outcome.

The TalkBack, broad layout/font, RTL, and reduced-motion scenario rows below are cross-cutting `TEST`-slice scenarios. Design slices do not run these system/environment checks; such acceptance belongs to the dedicated `TEST` slices.

| ID | Scenario | Pass condition |
|---|---|---|
| T01 | Timeline tap / daily drag release | Under P.2.17, a single timeline tap does not select or change scale; release after daily drag retains the exact selected local instant reached by scrubbing. Only an out-of-catalog target clamps to the nearest boundary through the existing selected-time cue and context; daily representative summary content remains at noon without retargeting selection. |
| T02 | Daily drag and hourly scrub | Daily browsing retains its established moving-tape/fixed-playhead behavior. In hourly mode, the local-date axis, ticks, heading, and markers stay fixed while the selector moves; rightward LTR movement selects later time. |
| T03 | Double-tap / hold then drag | Daily timeline double-tap focuses current local time on the touched date; partial-date coverage clamps within that date with a notice, while a wholly out-of-window date uses the first covered date supporting that wall time (or earliest selectable instant if none does). Hourly double-tap returns with exact time preserved; hold/hold-then-drag does not activate hourly scale. |
| T04 | Scale transition invariant | The selected timestamp remains authoritative through the 260 ms scale transition; a renewed mode request retargets from the visible frame, and the selector resolves to the same selected moment on the fixed local-date axis. No competing time/date state appears. |
| T05 | Release precision | Releasing ends the drag but keeps hourly mode active and the selected time unchanged; date heading, ticks, and markers remain stationary. |
| T05a | Collapse precision | Main-area single tap and hourly timeline double-tap return to daily at the exact instant. Hourly timeline single tap is a no-op. Sticky Now fill, docking, hit region, tap, and block-specific accessibility action are inactive from hourly entry through exit and resume when daily ownership returns. |
| T05b | Event marker projection | Catalog markers compare exact supported event IDs; fixture markers compare source conditions. Day/night variants remain distinct. Missing/unsupported expected points or gaps over one elapsed hour restart the sequence; the resumed event is marked at its source time, even when its identity repeats. |
| T06 | Main-view horizontal swipe | Targets one adjacent local date at the same wall time using the DST rule; a missing destination stays selected with unavailable source facts and any eligible disclosed preceding-condition display, and an out-of-window target clamps with notice. |
| T07 | Double-tap center | Live, including stale live, targets current instant; simulated/replay targets catalog `asOf`; outside coverage clamps with notice. |
| T08 | Scrub bounds and gaps | Hourly selection remains within the selected local date and supported interval; its terminal midnight is a boundary only. DST dates use their real 23/25-hour span. In-window missing hours/days remain selectable with unavailable facts; only an eligible interior absent hour may show the preceding condition with its source time disclosed. Leading/trailing gaps and missing days make no hourly condition claim. |
| T09 | Timeline gesture arbitration | Daily-entry and hourly-return double-taps, single-tap no-op in hourly, daily drag, and fixed-axis hourly scrub follow P.2.17/P.2.22/P.2.30. Main-area return, stationary holds, accessible scale entry without a touch coordinate, and Sticky Now ownership keep their defined routes; the main view and timeline do not double-handle input. |
| T10 | Bright and dark scenes | Forecast facts and timeline markers stay legible with and without effects. |
| T11 | Larger text / small screens | Key temperature/date/facts remain readable, not clipped or covered by the tape. |
| T12 | TalkBack / non-gesture operation | A user can browse forecast values and switch scale with accessible actions; entering hourly scale without a touch coordinate retains selection. The block-specific Return to now action is absent in hourly mode and restored in daily. |
| T13 | Reduced motion | Time navigation remains correct with transitions suppressed. |
| T14 | Real-data presentation | Supplied forecast values map to the intended presentation; missing values remain unavailable. Without an alert subsystem, empty alert display makes no absence claim; offered alerts are separate from catalog weather values. |
| T15 | DST/timezone boundary | Adjacent-date swipes preserve wall time, choose the prior offset in overlaps when possible (otherwise earlier), and first valid time in a gap. Hourly local-date axes span 23 or 25 actual elapsed hours, render both fall-back occurrences, and exclude terminal midnight from selection. |

**Evidence rule:** Do not mark a scenario complete based on design intent, README claims, a successful compile, or a unit test for only part of the interaction. Record which device, build, viewport, input method, test command, and screenshot/video established the result.


## 10. Historical context and planning authority

The UX.0–UX.5 sequence in the 2026-10-24 proposal was a candidate development sequence, not the active roadmap. The root `ROADMAP.md` and the current task govern work order and scope under `AGENTS.md`. The successor repository boundary is settled in `docs/SPECIFICATION.md`; the deprecated application is outside this workstream. Candidate event markers and weather-colored tape require their own bounded scope and supported input semantics.

The `718f271` public-branch inspection recorded a synthetic eight-day prototype, a uniform hourly tape, fixed-fixture ±24-hour main swipes, and Pixel 3 XL evidence in cycles 002–006. It is dated baseline evidence, not a claim about the current tree or current acceptance. Consult later `.codex/history/` records and installed evidence for subsequent implementation status.

## 11. Feature review rule

A visual or interaction change must identify the forecast question it answers, preserve selected-time and gesture invariants, keep visible facts tied to supplied values, and provide an accessible reduced-motion route. Its bounded plan identifies applicable device states and installed evidence; implementation is incomplete until those acceptance checks are recorded.
