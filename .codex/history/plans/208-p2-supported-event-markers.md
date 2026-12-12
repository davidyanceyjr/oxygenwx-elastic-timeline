# Cycle 208 — P.2.32 supported weather-event markers

**Outcome:** Completed experimentally on 2026-12-12. This archived plan records work already implemented and verified under the owner's authorized reverse workflow; boards were prepared afterward as as-built documentation.

## Objective

Project hourly weather-event markers from the active catalog's exact supported condition points and the fixture/debug route's existing source conditions. Break marker continuity at missing/unsupported expected points or when adjacent expected support instants are separated by more than one elapsed hour. Compare exact event identity, retain source timestamps, and show the same behavior on both installed timeline surfaces.

## Workflow context and dependencies

- Cycle 207 / P.2.30 is complete and pushed.
- P.2.31 geometry is substantially present in P.2.30 and was not reopened as an independent geometry change.
- P.2.32 was selected interactively as the next distinct experimental outcome because the canonical roadmap has no `NEXT` item. `.codex/current.md` remains `IDLE`; the user explicitly authorized work without enforcing standard slice order.
- Existing canonical event selection and priority, `CatalogField.CONDITIONS` expected support, fixture `PresentedCondition` mapping, selected-time authority, and P.2.30 local-day geometry are constraints.

## Owner-directed decisions

- A missing, empty, unsupported, or unmapped expected condition point resets sequence continuity.
- A gap greater than one elapsed hour between consecutive expected support points resets continuity; exactly one hour remains continuous.
- Compare exact `WeatherEventId` on catalogs. Day/night IDs are distinct event changes. Compare exact `PresentedCondition` on fixture/debug.
- Preserve the source sample time. Markers represent first supported samples, not verified physical onset.
- Keep existing alternating marker lanes. At the horizontal edge, inset the icon while retaining its exact-time tether.

## Scope and exclusions

Included active-catalog and fixture/debug event projection/rendering, focused unit checks, installed captures, behavior/UI artwork boards, specification acceptance text, evidence, and closeout.

No provider, scene engine, weather facts, symbol artwork, detailed weather dashboard, alert subsystem, daily navigation, tap travel, selected-time state, or broad system acceptance changes.

## Acceptance and evidence target

- First supported event and each identity change produce a marker at the exact source sample time.
- Missing/unsupported expected points and elapsed gaps greater than one hour restart the sequence; a repeated event after a break receives a new marker.
- Exact one-hour intervals remain in the same sequence; day/night IDs remain distinct.
- Fixture markers use source `LocalDateTime` values and the existing mapping.
- Installed active-catalog and fixture/debug hourly screens render event markers at those source times, including an edge glyph with its tether at the exact axis coordinate.
- Focused evidence, screenshots, and exact checks are retained in `.codex/test-artifacts/208-p2-supported-event-markers/`.

## Completed package

See `.codex/history/208-p2-supported-event-markers.md` and the evidence README. The behavior and artwork boards are as-built records and were not presented as pre-implementation approval gates.
