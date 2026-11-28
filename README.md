# Oxygen Time Lab — successor OxygenWX app

This repository develops the successor OxygenWX app around an immersive weather timeline. It is separate from the deprecated oxygenWX application and does not change that application's files or navigation.

The current app includes a canonical 44-date catalog, an Open-Meteo live source, manual location search and selection, location-scoped catalog storage and refresh, and distinct simulated and replay development routes. The scene system includes selectable themes and the Urban Park world. Official alerts remain a separate future subsystem. Completed outcomes and their verification limits are recorded in [the roadmap](docs/ROADMAP.md) and `.codex/history/`.

## Project guidance

- [Specification](docs/SPECIFICATION.md): controlling product and semantic rules.
- [Experience specification](docs/OXYGEN_EXPERIENCE_SPECIFICATION.md): adopted interaction and experience criteria.
- [Roadmap](docs/ROADMAP.md) and [roadmap rules](docs/ROADMAP_SPECIFICATION.md): slice status, dependencies, and evidence.
- [Agent instructions](AGENTS.md): repository workflow and verification boundaries.
- `.codex/current.md`: current cycle pointer. `python scripts/dev.py workflow` validates it.

## Historical Park proposal

The three-plane Park adoption kit remains in `docs/PARK_THREE_PLANE_ROADMAP_INSERTION.md`, `docs/ID_RECONCILIATION.md`, `docs/CODEX_ADOPTION_PROMPT.md`, `prior-drafts/`, and related source assets for audit. Its proposed OX-99 reuse and roadmap transformation are **superseded**. The canonical roadmap now records OX-99 as DONE with a different approved scope, followed by later Urban Park and shared scene-core work. Do not apply `scripts/apply_park_roadmap.py` to the current roadmap. Consult the current roadmap and closed cycle evidence for implemented behavior.
