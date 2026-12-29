# Cycle 248-ox-run5-release-fixture-acceptance

Date: 2026-12-29
Roadmap items: OX-RUN.5

## Outcome

OX-RUN.5 accepted the exact PACK.5 v3 Registered Park archive in the installed non-debuggable Release on Pixel 3 XL. Fresh Release evidence confirms import, explicit selection, Hourly entry and scrub, world switches, return to Daily, NOW, and scoped cleanup with the signed Release restored. The capability ledger records the accepted contract, resource limits, and future-extension boundaries; application source was unchanged. The roadmap now records both owner-approved behavior and UI artwork packages and points to their archived fingerprints. Clarification: the plan's closing 'Review basis and remaining prerequisites' paragraph is earlier pre-Gate 1 planning context; its pending and unperformed statements do not describe this completed cycle. The README banner records the earlier Gate 2 package state; both corrected Gate 2 packages were subsequently owner-approved on 2026-12-29. Gate 3 publication remains pending.

## Slice outcomes

- **OX-RUN.5 — DONE:** The exact PACK.5 v3 Registered Park fixture was imported and explicitly selected in the non-debuggable Release on Pixel 3 XL. The selected world remained visible; source-qualified startup observer labels were confirmed as one-shot no-op reevaluations. Hourly entry, scrub, world switches, Daily exit, and NOW preserved the required state. Scoped cleanup restored the signed Release and bundled Urban Park. Capability, resource, and future extension limits are documented; application source was unchanged. Evidence: .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md, .codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md, .codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resumed-release-selection-logcat.txt, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-entry.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-scrub.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-urban.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-after-fixture.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/hourly-exit.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/now-after-tap.png, .codex/test-artifacts/248-ox-run5-release-fixture-acceptance/resume-cleanup-release-logcat.txt.

## Publication state

The final closeout and slice status are part of the exact Gate 3 candidate. This working cycle remains active until the approved commit is verified on the approved remote branch. The commit message binds the cycle, owner, date, remote, and branch.

## Verification actually performed

- python3 scripts/dev.py workflow at PUBLISH after Gate 2 approval and the roadmap correction: PASS.
- Refreshed Gate 2 behavior and UI artwork fingerprints validate against owner-approved files: PASS via workflow validator.
- Local Markdown link audit across README, capability ledger, and both board documents: PASS, 49 local links resolve.
- sha256sum and wc -c for the local PACK.5 fixture: PASS, documented SHA-256 and 3919130-byte size match.
- git diff --check and git diff --cached --check after staging final documentation updates: PASS.
- The candidate contains no app/src changes; original RUN.5 evidence records the source boundary check as PASS.
- Automated tests and Gradle test tasks: NOT RUN, excluded by the approved plan.
- Commit and push: NOT RUN, pending exact Gate 3 approval.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/248-ox-run5-release-fixture-acceptance/`. Archived plan: `.codex/history/plans/248-ox-run5-release-fixture-acceptance.md`. See the plan for stage checkpoints and exact boundaries.
