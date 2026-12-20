# Prepared closeout 222-oxls6-source-aware-shadows

Date: 2026-12-20
Roadmap items: OX-LS.6

## Outcome

Prepared OX-LS.6 closeout after implementation and Gate 2 documentation approval. The approved two-caster natural-shadow behavior is verified on the installed final APK, including distinct morning/midday/late-afternoon silhouettes, weakened overcast contrast, Moon gating, and the readable four-line pillar inscription. OX-LS.5 emitter behavior remains unchanged. Coverage is limited to two casters; local artificial-emitter pool occlusion is deferred and unassigned. Gate 3 publication remains pending.

## Slice outcomes

- **OX-LS.6 — DONE:** Implemented and verified source-aware Park walkway shadows for the two approved casters. Final installed morning, high-midday, and late-afternoon captures show distinct receiver-anchored silhouettes; the overcast sample weakens contrast; bright-Moon and weak/below-horizon eligibility behaves within the approved bounds; the four-line pillar inscription remains readable. OX-LS.5 emitter behavior is unchanged. Local artificial-emitter pool occlusion remains deferred and unassigned. Evidence: .codex/test-artifacts/222-oxls6-source-aware-shadows/README.md, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-implementation-review.md, .codex/test-artifacts/222-oxls6-source-aware-shadows/behavior-board.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/ui-artwork-board.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/source-state-metadata.json, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-morning-final.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-clear-midday-final.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-late-afternoon-final.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-overcast-final.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-bright-moon-final.png, .codex/test-artifacts/222-oxls6-source-aware-shadows/footprint-weak-moon-final.png.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- ./gradlew :app:assembleDebug — PASS
- adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk — PASS
- Local and installed APK SHA-256 c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b — MATCH
- Required final installed scene captures and paired accessibility hierarchies — PASS
- Source metadata JSON and documentation relative-link checks — PASS
- git diff --check — PASS
- Automated tests — NOT RUN, as authorized by the approved plan
- Gate 2 behavior and UI-artwork packages — APPROVED on 2026-12-20
- Commit and push — NOT RUN; Gate 3 approval is pending

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/222-oxls6-source-aware-shadows/`. Archived plan: `.codex/history/plans/222-oxls6-source-aware-shadows.md`. See the plan for stage checkpoints and exact boundaries.
