# Agent and workflow reconciliation — behavior board notes

## Purpose and scope

This board documents the approved maintenance implementation across the agent instructions, three-gate publication handling, recovery of prepared closeouts, and application contract validation. It describes the current code and the focused verification performed. It does not adopt a roadmap or activate an application slice.

## Implemented behavior

- `AGENTS.md` now governs task selection, scope, independent skill use, checkpoints, evidence, verification, and the same three owner approval gates without naming a product, roadmap, device, or project command.
- Gate 3 builds a candidate in a temporary Git index from the approved base and explicit path set. Git derives the tree and binary diff identity, so additions, modifications, deletions, and detected renames are represented. This does not stage or modify unrelated worktree/index entries.
- The exact approved commit message includes `Gate3-Cycle`, `Gate3-Approved-By`, `Gate3-Approved-On`, `Gate3-Remote`, and `Gate3-Branch` trailers. `publication-check` prepares an isolated index and exact message file. Publication recording compares the actual commit parent, tree, diff identity, and message, then fetches the approved branch and verifies that it contains the commit. Caller-supplied push text alone cannot establish success.
- A missing local approval cache can be reconstructed from one matching commit's explicit trailers only after checking its commit identity and remote ancestry. Missing or ambiguous provenance stays blocked and asks for an owner decision. Failed publication remains pending and blocks another cycle.
- A Gate 3 rejection is recorded first. Existing `reject-board`, `reopen-execution --cycle <id>`, and `reopen-plan --cycle <id>` then restore the same prepared cycle to `DOCUMENT`, `EXECUTE`, or `REVIEW`. The archived plan is restored to the working plan path; its cycle/slice IDs, evidence, rejection history, and unaffected approvals remain. Reclosing that unpublished cycle revises its prepared history record.
- Three-gate history explicitly says a prepared closeout is not successful publication. Legacy schema-version-1 validation remains unchanged.
- The debug contract allowlist now includes both lunar debug activities declared in the debug manifest and implemented in source. The canonical roadmap records their completed OX-LUN.4 and OX-LUN.5 outcomes.

## Source and verification evidence

- Agent rules: `AGENTS.md`
- Git candidate, publication record, and recovery operations: `scripts/codex_cycle.py`
- Contract allowlist: `scripts/dev.py`
- Focused fixtures: `scripts/tests/test_codex_cycle.py`
- Active workflow guidance: `.codex/README.md`, `docs/ROADMAP_SPECIFICATION.md`, and `docs/UI_DEVELOPMENT_WORKFLOW.md`
- Local bootstrap publication record: `.codex/approvals/bootstrap-publication.json`; it records commit `d7bc142a7646938c978c071ff68c059874907f46`. The actual `origin/main` tip was `6160081705810926f58bff98d751f51d0982a083`, and Git confirmed the recorded commit is its ancestor. The legacy record's file fingerprints and commit message also match that commit.

Commands and results:

- `PYTHONDONTWRITEBYTECODE=1 python -m unittest scripts.tests.test_codex_cycle` — passed, 22 tests. Git lifecycle cases use isolated repositories and a local bare remote.
- `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow` — passed; reported all 8 skill contracts and bootstrap Gates 1–3 as approved/published.
- `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py contract` — passed.
- `git diff --check` — passed.
- `DISPLAY=:0 timeout 8s feh --auto-zoom .codex/concepts/agent-workflow-reconciliation/behavior.png` — launched and remained open until the timeout; the rendered PNG was also inspected directly.
- `git ls-remote --heads origin main` and `git merge-base --is-ancestor d7bc142a7646938c978c071ff68c059874907f46 origin/main` — remote tip matched the requested base commit and the recorded bootstrap commit was an ancestor.

No application builds, application tests, actual repository commits, or actual repository pushes were run. The three pre-existing roadmap proposal deletions remain outside this change set.
