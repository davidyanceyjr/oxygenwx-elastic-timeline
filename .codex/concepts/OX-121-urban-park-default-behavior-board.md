# OX-121 behavior board — Urban Park default and Settings return

**Status:** Product-owner approved 2026-12-01.

## Owner decision

Urban Park takes the bundled free/default role. Living Urban Park remains a bundled selectable theme. OX-121 also makes Settings return to the forecast screen when a theme selection commits.

## Before and after

| Behavior | Before OX-121 | OX-121 result |
| --- | --- | --- |
| Cold launch | Living Urban Park was the initial world and bundled-free catalog role. | Urban Park is the initial world and bundled-free catalog role. |
| Alternative park | Urban Park was the additional bundled selectable theme. | Living Urban Park is the additional bundled selectable theme. |
| Settings selection | A theme could commit while Settings stayed open. | A committed choice closes Settings and returns to the forecast. An uncommitted asynchronous candidate leaves Settings open. |
| Forecast state during a bundled switch | Location, active catalog, exact selected instant, and forecast facts are owned outside the world choice. | Those same values remain unchanged; the world switch makes no catalog request. |

## Code paths changed

- `InstalledThemeCatalog.kt`: `urban-park` becomes `BUNDLED_FREE`; `living-urban-park` becomes `BUNDLED_SELECTABLE`. Both bundled catalog entries carry an app-managed content revision.
- `CatalogTimeLabScreen.kt`: `CatalogWorldChoice` starts at `URBAN_PARK`; catalog role callbacks map to the corresponding park world; Settings closes after committed theme/world choices.
- Failed asynchronous new-theme resolution does not commit and therefore does not close Settings. The existing recovery for a failed reload of the current installed theme commits its First City fallback and then returns to the forecast.
- Focused tests cover the initial world, role mapping, world-choice invariants, and catalog entries.

## Review boundary

This board covers the initial bundled default, the two park entries in Settings, and return-to-forecast behavior after a committed selection. It does not change scene artwork, forecast semantics, location/catalog loading, or persistence of the selected bundled alternative. Built-in choices remain session-scoped; a later cold launch starts with Urban Park. Installed-theme persistence and its existing recovery rules remain as implemented.

## Acceptance states

1. A cold launch opens Urban Park.
2. Settings marks Urban Park as bundled free and active; Living Urban Park is available.
3. Selecting Living Urban Park closes Settings and shows that world on the forecast screen.
4. Selecting Urban Park closes Settings and shows Urban Park on the forecast screen.
5. A bundled switch preserves location, catalog, exact selected instant, and supported forecast facts, with no catalog request.

The connected-device captures in `.codex/test-artifacts/190-urban-park-default-and-settings-return/` document the installed appearance and focused interactions. They are evidence inputs for this retrospective board, not a substitute for the board itself.
