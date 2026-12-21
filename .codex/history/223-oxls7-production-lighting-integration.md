# OX-LS.7 closeout

Date: 2026-12-20  
Cycle: `223-oxls7-production-lighting-integration`  
Roadmap item: OX-LS.7

## Outcome

The active-catalog Urban Park production composition removes the superseded broad city-glow and `NIGHT_FALLOFF` passes, retains the accepted selected-time grades, solar/lunar responses, contact shadows and OX-LS.5 emitters, and draws precipitation before painted data surfaces. First City and retained non-Park seams remain unchanged. The contribution inventory has no unresolved duplicate Park lighting contribution.

OX-LS.7 is DONE. Device interaction and performance work were excluded by the approved plan. Existing clear-day, cloudy-day and bright-Moon pairs are qualitative documentation only; the inherited full-screen natural-caster visibility limitation remains documented.

## Publication

The owner approved Gate 3 candidate `ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252` for commit message `feat(scene): integrate Park production lighting composition` to `origin/main`. The 35-file candidate was committed as `e7db9b7a79a71f860d11c592068b5f5547bccc4e` and `git ls-remote origin refs/heads/main` verified that exact commit at the remote branch tip.

## Verification actually performed

- Candidate `./gradlew :app:assembleDebug` — PASS; APK SHA-256 `6f1bb6daa5f6340793b50c13fdd4e8378570018db39712fe9717ee48f53cca54`.
- `UrbanParkLocationSignTest` — PASS, 5 tests, individually filtered.
- `FirstCityThemeTest` — PASS, 10 tests, individually filtered.
- `FirstCityThemeSolarPathTest` — PASS, 4 tests, individually filtered.
- No automated tests were rerun during publication or closeout.
- `git diff --cached --check` reported intentional trailing spaces used for Markdown hard line breaks in three evidence notes; those approved bytes were preserved.
- Push to `origin/main` — PASS; remote tip verified at `e7db9b7a79a71f860d11c592068b5f5547bccc4e`.

## Evidence and limits

Cycle evidence is in `.codex/test-artifacts/223-oxls7-production-lighting-integration/`. The final plan is archived at `.codex/history/plans/223-oxls7-production-lighting-integration.md`. The behavior and UI-artwork boards are the Gate 2 approved package. Device and performance behavior are not acceptance claims.
