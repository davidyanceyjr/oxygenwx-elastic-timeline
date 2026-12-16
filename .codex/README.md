# Persistent experiment record

Same development discipline as oxygenWX: scoped specification, ordered roadmap, one open cycle pointer, bounded plans, stage checkpoints, closed history, actual evidence not guessed screenshots.

- `current.md`: `IDLE`, `PLANNED`, `ACTIVE`, or `PAUSED` pointer. New-format pointers include the cycle ID, ordered slice roster, active slice (or `None`), stage, and plan. A paused pointer also records its resume state.
- `plans/`: unresolved plans and checklists.
- `history/`: cycle closeout records with evidence and limits. A prepared three-gate closeout remains unresolved until its publication record verifies the approved remote commit.
- `test-artifacts/`: device captures/logs kept locally, normally gitignored.
- `approvals/`: local publication approval and result cache. The exact approved commit message carries Gate 3 provenance for recovery from Git history; recover it only when its candidate, target, and remote ancestry verify.

Keep roadmap slice IDs and cycle IDs separate. A slice ID is the stable roadmap
outcome (for example, `P.2.9`); a cycle ID is the unique, chronological
execution record (for example, `021-p2-acceptance-closure`). A cycle has an
ordered roster of slice IDs; each slice keeps its dependencies, exit,
verification authorization, status, outcome, and evidence, plus the approvals
required by its selected workflow profile. Assign the next cycle number when planning work, regardless of slice
numbers or roadmap position. Adding or splitting a slice does not reserve,
skip, or renumber cycle IDs. Store the plan, evidence, and closed history under
the cycle ID.

Cycle stage and lifecycle state are separate. Schema-version-1 records retain
the legacy `SLICE`, `BOARDS`, `DRAFT`, `REVIEW`, `EXECUTE`, and `CLOSEOUT`
board-first workflow. Schema-version-2 records may explicitly select
`workflow_profile: three_gate`: Gate 1 approves the exact plan before
activation; Gate 2 approves post-implementation documentation before
publication; Gate 3 approves the complete Git change set, exact message, and
target. Gate 3 message trailers preserve owner approval provenance in Git
history without another commit. Keep
checkpoints, exact fingerprints, dependency order, one active slice, and
pause/resume behavior in either profile. Three-gate cycles do not automatically
activate a subsequent slice. Use `python scripts/dev.py workflow` to validate
the current profile and its approvals; use `--publication-check --cycle <id>`
before commit/push under the three-gate profile.

Record owner feedback for a rejected gate with `codex_cycle.py reject-plan`,
`reject-board`, or `reject-publication`. Use `reject-board
--implementation-defect` to return to implementation and verification within
the approved plan. Use `reopen-plan` when a material deviation requires renewed
Gate 1 approval. Add `--cycle <id>` to `reopen-execution` or `reopen-plan` when
restoring an unpublished plan from prepared closeout. These operations preserve
feedback and evidence, and do not add approval gates. A prepared closeout is
not successful publication; unresolved publication blocks new work. For a
prepared-cycle correction, record the Gate 3 owner rejection first with
`reject-publication --cycle <id>`.

Routine work reads the current stage's read set from its skill and checkpoint.
Read full authorities, unrelated roadmap sections, closed plans, and history
only when a named scope, dependency, conflict, regression question, or audit
requires them. Keep source material and evidence recoverable.

Use `python scripts/dev.py workflow` to inspect and validate the cycle context.
