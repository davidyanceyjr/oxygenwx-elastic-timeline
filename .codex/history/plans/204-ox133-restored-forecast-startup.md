# Retrospective plan record — Cycle 204 / OX-133

**Objective:** Show a restored saved-location forecast sooner while preserving existing catalog and selected-instant semantics.

**Sequence:** The owner explicitly authorized work out of workflow. Implementation and Pixel evidence were produced before the behavior and UI boards. The owner approved the exact rendered board package on 2026-12-09, then requested a roadmap entry and publication. No workflow pointer or active cycle was changed.

## Bounded outcome

- Publish a matching stale LIVE cache during due startup refresh.
- Show the interim saved-weather summary while presenter construction runs on `Dispatchers.Default`.
- Prepare selected-date and adjacent-date hourly projections first; compute and memoize other dates on demand.
- Preserve location/dataset matching, source outcomes, and selected-instant behavior.
- Keep general refresh-policy defaults and background scheduling outside scope.

## Board approval

The owner approved the complete package on 2026-12-09. Fingerprints below identify the exact reviewed files.

### Behavior package

- `.codex/concepts/catalog-cache-startup-refresh/behavior.dot` — `b57ea34b0adeaed59d0a503ad4e4e83643e83398e6b5a3a046566fb74bab1606`
- `.codex/concepts/catalog-cache-startup-refresh/behavior.svg` — `0bd229112a070841a04236b5503fee7d3dbac93c7d5b1313d4f0e5b46ee61510`
- `.codex/concepts/catalog-cache-startup-refresh/behavior.png` — `bb60acf878cd9a72ecf93aa0dc5245a4fb574643977a3e57c5f2eae3d3eee208`
- `.codex/concepts/catalog-cache-startup-refresh/behavior-contract.md` — `29bd5bd05a879e53678d5ac0de1656a989d21f3224cb0b1b29513621a556eb15`

### UI artwork package

- `.codex/concepts/catalog-cache-startup-refresh/ui-artwork.svg` — `ddb0fb846abb46ab8e3644ea9917287246f60d9206bac33a96258ea3c5e55fa6`
- `.codex/concepts/catalog-cache-startup-refresh/ui-artwork.png` — `ebc2e7c6e0e287c7aaffcd8716e549c29864e95b178c2bdb32cb08b69fe8b9b5`

## Evidence and verification

Installed screenshot and timing notes are in `.codex/test-artifacts/experimental-startup-readiness/`. The exact test command and reported pass results, build/install flow, timing observations, and limitations are preserved in `startup-evidence.md`. Closeout: `.codex/history/204-ox133-restored-forecast-startup.md`.
