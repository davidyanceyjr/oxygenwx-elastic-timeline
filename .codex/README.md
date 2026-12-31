# Persistent experiment records

New work follows the continuous workflow in `AGENTS.md`: the task prompt sets
scope and authorized actions, skills provide focused operations, and handoffs
record useful context without creating approval stages. Focused slice checks are
normal. Use boards when they help explain actual behavior or appearance; they
are not prerequisites.

This directory also preserves records from the retired cycle tracker. They are
historical context, not a required lifecycle for new work:

- `current.md`, `plans/`, and `history/` contain cycle pointers, plans, and
  closeout evidence from earlier workflow runs.
- `test-artifacts/` contains device captures and logs, normally gitignored.
- `approvals/` and `.codex/bootstrap/` preserve old approval and compatibility
  records. Do not create new approval records for current work.

The old `scripts/codex_cycle.py` commands remain for inspecting and recovering
historical records. Do not use their board-first or three-gate transitions to
authorize, block, or sequence new work. Use `python scripts/dev.py workflow`
for scaffold and skill-contract checks; it does not validate cycle approval
state.
