# Prepared closeout 218-oxls2-isolated-plate-lighting

Date: 2026-12-17
Roadmap items: OX-LS.2

## Outcome

Implemented and verified OX-LS.2 isolated Urban Park plate grading. Gate 1 plan and both Gate 2 documentation packages are approved and fingerprinted. The repository has prepared the cycle archive for Gate 3; commit and push remain pending owner approval of the exact candidate.

## Slice outcomes

- **OX-LS.2 — DONE:** Implemented isolated selected-time grading for all three Urban Park plates, preserving shared registration, source alpha, retained lighting order, and non-Park paths; approved Gate 2 behavior and UI artwork packages; authorized workflow, contract, build, focused Pixel 3 XL instrumentation, installed capture review, and scrub evidence passed. Gate 3 publication remains pending. Evidence: .codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md, .codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.png, .codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png, .codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-midday-after.png, .codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-twilight-after-matched.png, .codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-night-after.png, app/build/outputs/androidTest-results/connected/debug/TEST-Pixel 3 XL - 12.xml.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow.
- PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py contract.
- PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py build (57 Gradle tasks, 11 executed).
- PASS — ./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.scenecore.ScenePlateLightingTest (Pixel 3 XL, Android 12: 2 passed, 0 failed).
- PASS — git diff --check.
- PASS — Authorized installed Pixel 3 XL review: clear midday, near-sunset twilight, clear night, and daylight-to-twilight scrub; details and capture limitations are in the cycle evidence README.
- NOT RUN — broader instrumentation suite, device matrix, and unrelated verification outside the approved scope.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/218-oxls2-isolated-plate-lighting/`. Archived plan: `.codex/history/plans/218-oxls2-isolated-plate-lighting.md`. See the plan for stage checkpoints and exact boundaries.
