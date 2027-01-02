# OX-FIX.5 behavior board

![Definition and resolver behavior](behavior-board.png)

Editable source: [`behavior-board.dot`](behavior-board.dot); rendered vector: [`behavior-board.svg`](behavior-board.svg).

The board follows one app-owned `SceneDataFixtureDefinition<T>` through `SceneDataFixtureDefinitionResolver`. The hourly and daily branches delegate to their existing resolvers, preserve their typed bindings and exact support/time details, and keep supplied, missing, and unsupported outcomes distinct. Catalog provenance remains separate from measurement values. The final presentation uses definition-owned formatting or unavailable-state text.

The focused test evidence is `SceneDataFixtureDefinitionTest`; existing `HourlyFixtureBindingTest` and `DailyFixtureBindingTest` exercise the source contracts. The board reflects implementation source and tests, not a runtime trace.

Board structure follows the historical implementation documentation in commit `0ec8af9` (paired behavior and UI boards). Editable Graphviz-to-SVG/PNG conventions follow `66d0ac2` and `6365d51`. Those commits are format references, not evidence for OX-FIX.5.
