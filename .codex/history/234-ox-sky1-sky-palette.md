# Published closeout 234-ox-sky1-sky-palette

Date: 2026-12-24
Roadmap items: OX-SKY.1

## Outcome

OX-SKY.1 is complete and published. The accepted SelectedTimeLightingProjection remains the sole six-mode authority and now carries a bounded SelectedTimeSkyPalette consumed by Park through the existing BACKGROUND draw. The weather/local-clock sky gradient, cloud wash, later SKY_UNDERLAY, and separate lighting and haze owners retain their existing roles. Same-device matched captures at all six exact OX-134 Dec. 15 selected instants, with matching selection XML, support preservation of the existing Park appearance. Source review records the missing-input fallback. Automated tests were not run because they were not authorized.

## Slice outcomes

- **OX-SKY.1 — DONE:** The accepted SelectedTimeLightingProjection remains the sole six-mode authority and carries a bounded SelectedTimeSkyPalette consumed by Park through the existing BACKGROUND draw. The weather/local-clock sky gradient, cloud wash, later SKY_UNDERLAY, separate plane-lighting and haze owners, and timeline mechanics retain their existing roles. On Pixel 3 XL 8AKY0M32X, matched pre-change and corrected-candidate captures at the six exact OX-134 Dec. 15 instants (05:59:06, 07:28:52, 11:58:19, 16:42:03, 17:38:09, and 22:44:19 CST) had matching selection XML; full-frame normalized MAE was 0.000377–0.000385 and top-sky-crop normalized MAE was 0–0.0000044. Source review covered unavailable-input fallback. Automated tests were not run because they were not authorized. Evidence: `.codex/test-artifacts/234-ox-sky1-sky-palette/README.md`, `.codex/concepts/OX-SKY.1-sky-palette-behavior-board/behavior.md`, `.codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.md`.

## Publication state

Gate 3 was approved by the owner on 2026-12-24 for the exact candidate tree `e3385d36726e0c7b6e5cfe8b0cebd985edb2933d`, scope SHA-256 `9d9903889943d7859d0a34e322577834c45974d47eab530a8cd1cdb3828792f9`, message:

```text
feat(scene): add selected-time sky palette

Gate3-Cycle: 234-ox-sky1-sky-palette
Gate3-Approved-By: owner
Gate3-Approved-On: 2026-12-24
Gate3-Remote: origin
Gate3-Branch: main
```

Commit `3dfe18a48f8e259e9fb344f735987cd51c460826` was pushed to `origin/main`; `git ls-remote origin refs/heads/main` returned the same commit. The publication record is `.codex/approvals/234-ox-sky1-sky-palette-publication.json`.

## Verification actually performed

- Corrected candidate: `python scripts/dev.py run --serial 8AKY0M32X` — PASS; debug build, install, and launch. The pre-change archive baseline also built, installed, and launched after copying the existing local.properties; its first clean-archive build attempt failed because local.properties was absent.
- Six exact OX-134 Dec. 15 selections (05:59:06, 07:28:52, 11:58:19, 16:42:03, 17:38:09, and 22:44:19 CST): PASS; pre-change and corrected-candidate screenshots and matching selection XML were captured on Pixel 3 XL 8AKY0M32X. Full-frame normalized MAE was 0.000377–0.000385; top-sky-crop normalized MAE was 0–0.0000044.
- Focused selected-time timeline scrub to the exact Dec. 15 instants and XML selection checks: PASS.
- Missing/incomplete selected-time and missing weather-sky fallback: source review PASS; no installed missing-input capture was run.
- Corrected Gate 2 behavior and UI artwork packages: owner-approved 2026-12-24; fingerprints retained in the archived plan.
- Gate 3 publication: owner-approved exact candidate; commit `3dfe18a48f8e259e9fb344f735987cd51c460826` pushed to `origin/main`. `git ls-remote origin refs/heads/main` returned that exact commit.
- `python -B scripts/dev.py workflow` — PASS after closeout.
- `git diff --check` — PASS after closeout.
- Automated tests — NOT RUN; not authorized.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/234-ox-sky1-sky-palette/`. The six matched installed states use the exact OX-134 Dec. 15 instants and matching selection XML. Missing-input behavior is source-reviewed; an installed missing-input capture was not run. Automated tests were not run. The initial clean-archive baseline build failed because `local.properties` was absent; after copying the existing SDK configuration, baseline build, install, and launch passed. Archived plan: `.codex/history/plans/234-ox-sky1-sky-palette.md`.
