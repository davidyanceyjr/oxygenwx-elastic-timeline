# Oxygen Time Lab — successor OxygenWX app

This repository develops the successor OxygenWX app around an immersive weather timeline. It is separate from the deprecated oxygenWX application and does not change that application's files or navigation.

The current app includes a canonical 28-date catalog, an Open-Meteo live source, manual location search and selection, location-scoped catalog storage and refresh, and distinct simulated and replay development routes. The scene system includes selectable themes and the Urban Park world. Official alerts remain a separate future subsystem. Current planned slices are in the [roadmap](ROADMAP.md); completed outcomes and verification limits remain in `.codex/history/`.

## Project guidance

- [Specification](docs/SPECIFICATION.md): controlling product and semantic rules.
- [Experience specification](docs/OXYGEN_EXPERIENCE_SPECIFICATION.md): adopted interaction and experience criteria.
- [Roadmap](ROADMAP.md): current slice status and dependencies. [Agent instructions](AGENTS.md) give the active workflow; the [older roadmap specification](docs/ROADMAP_SPECIFICATION.md) describes retired cycle-tracker practices.
- `.codex/current.md`: historical cycle pointer, currently idle. `python scripts/dev.py workflow` checks scaffold and skill contracts.

## Historical Park proposal

The three-plane Park adoption kit remains in `docs/PARK_THREE_PLANE_ROADMAP_INSERTION.md`, `docs/ID_RECONCILIATION.md`, `docs/CODEX_ADOPTION_PROMPT.md`, `prior-drafts/`, and related source assets for audit. Its proposed OX-99 reuse and roadmap transformation are **superseded**. Closed cycle evidence records the implemented OX-99 scope and later Urban Park and shared scene-core work. Do not apply `scripts/apply_park_roadmap.py` to the current roadmap. Consult the closed cycle evidence for implemented behavior.
