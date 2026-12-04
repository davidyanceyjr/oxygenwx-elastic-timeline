# Behavior contract — catalog main-view metric removal

## Owner-approved scope

Remove the precipitation-chance and relative-humidity groups from the catalog
main scene. Each removed group includes its icon, label, formatted value, and
the merged main-view accessibility description. This applies in every world
rendered by `CatalogTimeLabScreen`.

Their current screen positions are temporary. This change does not choose a
future resting place for either fact.

## Preserve

- Fixture definitions, sample values, typed forecast facts, and presentation
  projection fields for precipitation chance and humidity.
- Selected-instant authority and the existing selected-time updates for all
  remaining forecast content.
- Main-view temperature, condition/event, high/low, weather-scene rendering,
  timeline, and wind presentation.
- Separate debug/synthetic fixture routes, which are not the catalog main view.

## Removed from the catalog main scene

- Precipitation icon, label, value, and merged accessibility description.
- Humidity icon, label, value, and merged accessibility description.
- No unavailable-value placeholders for these two groups.

## Acceptance checks

1. With supported values, the catalog main view exposes neither group visually
   or in its Compose semantics tree.
2. The fixture and typed projection still carry both values; this change does
   not alter or delete them.
3. The selected-time forecast, remaining main-view content, and timeline
   behavior stay connected to the same selected instant.
4. The distinct synthetic debug route is outside this change.

## Authority decision

This owner-approved experiment supersedes the prior expectation that these
facts remain in their current catalog main-view positions, including the
visibility clause in OX-124 and the older normal-mode board constraint. Those
records remain historical descriptions of their earlier accepted states.
This experiment does not amend fixture/data authority or determine later
placements.

## Evidence boundary

The Pixel 3 XL pre-implementation capture is a reference input. The focused
Compose test passed and the debug build installed. A post-implementation
catalog screenshot was not captured because a system Alarm surface covered
the app; the separate debug profile screen is not a substitute. No installed
visual acceptance is claimed by this board.
