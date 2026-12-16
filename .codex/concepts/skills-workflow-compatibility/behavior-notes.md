# Behavior board notes

This board describes the implemented skill contracts and workflow validator, not an application slice or roadmap adoption. Skill contracts live under `.agents/skills/`; the agent discovers them through `AGENTS.md`. The cycle tracker keeps schema-version-1 board-first checks and adds an explicit schema-version-2 `three_gate` profile in `scripts/codex_cycle.py`. The root orchestration and approval rules are in `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`.

After Gate 1, implementation and verification form an iteration loop: fix issues that remain within the approved plan and repeat the relevant checks until its exit is supported. A material scope or acceptance deviation returns to plan revision/review and renewed Gate 1 approval. There is no extra owner approval between verification and board creation; Gate 2 reviews documentation of the verified result. The tracker exposes `reopen-execution` for an implementation defect found during Gate 2 review and `reopen-plan` for a material deviation.

Each owner approval also has a feedback path recorded by the tracker. `reject-plan`, `reject-board`, and `reject-publication` store the owner, date, and instructions. Gate 1 rejection returns to plan revision/review. Gate 2 rejection returns to documentation revision; `reject-board --implementation-defect` returns to implementation/verification and regenerates affected boards. Gate 3 rejection returns to publication preparation. Reapproval preserves rejection history; changes to approved inputs reopen only the affected gate.

The run/capture inputs and output behavior are implemented in `scripts/dev.py` and described in `docs/UI_DEVELOPMENT_WORKFLOW.md`. Capture metadata identifies the requested state as user-supplied; the script captures the actual current device screen and does not navigate to or independently verify the state.

The bootstrap checkpoint at `.codex/bootstrap/skills-workflow-compatibility.json` binds Gate 1 to the approved compatibility plan. That checkpoint records Gate 2 and Gate 3 decisions independently from this board package. Gate 3 binds the complete publication diff, commit message, remote, and branch. This bootstrap has no OX-PERF ID and does not adopt the proposed roadmap.

## Verification actually performed

- `python -B -m ast scripts/codex_cycle.py` and `python -B -m ast scripts/dev.py` — passed.
- `python -B scripts/dev.py workflow` — passed; canonical scaffold, all eight skill contracts, and IDLE pointer validated.
- `git diff --check` — passed.
- `python -B scripts/codex_cycle.py --help` — passed; new approval/publication commands are registered.
- `python -B scripts/dev.py contract` — failed on the debug manifest activity `.data.debug.DebugLunarPhaseExperimentActivity`; application files were not changed.
- Automated tests were not added or run.

This is a logic-only documentation board. No UI artwork board or installed screenshot is applicable.
