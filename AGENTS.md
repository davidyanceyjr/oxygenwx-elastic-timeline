# Agent workflow

The user's task prompt sets the objective, scope, constraints, and authorized actions for the current run. This file supplies the standing workflow; repository skills are independent capabilities that provide focused operations. Resolve the relevant project authorities before acting, then carry the work through without waiting at stage or approval gates.

## Continuous workflow

- Start from the user's requested objective. Inspect the smallest relevant set of repository sources and authorities, then select, repeat, or combine repository skills under `.agents/skills/` as useful. Skills are capabilities, not mandatory stages.
- Follow the order that best fits the work. Plan, inspect, implement, test, document, and review in whatever sequence the task needs. Use focused checks for the affected slice by default; reserve broad or cross-cutting matrices for work that changes those concerns or explicitly requests them.
- Treat the task prompt as authorization for the actions it names, including file edits, focused tests, builds, visual captures, documentation, commit, push, and successive slices. Do not ask for the same authorization again at a handoff. Preserve unrelated changes and report actual commands, results, evidence, and limitations.
- Use concise handoffs in the active conversation or an existing checkpoint when a task spans multiple operations. Carry forward the objective, relevant inputs, outputs, verification, open issues, and next action. Handoffs help route and correct work; they do not create approval stages.
- Continue through the authorized scope, including later slices when the prompt asks for them. Stop and ask only when a material product choice is unresolved, required information is missing, or the next action would exceed the prompt's scope or authorization. Explain the specific decision needed and keep doing independent in-scope work.
- When verification fails, inspect the failure, make an in-scope correction, and rerun the focused check. If the evidence reveals a material scope change or a product decision, pause that part and ask for the needed direction.

## Evidence and closeout

Capture before-and-after states from the actual installed product when visible behavior is in scope and installed evidence is applicable. For logic-only work, use relevant source-derived evidence. Never substitute mockups or inferred results for required evidence. Run slice-focused automated tests and checks as part of the requested work; report exact commands and pass, fail, or not-run results.

Record actual behavior, changes, verification, evidence, and limitations in the documentation requested by the prompt and relevant repository conventions. Boards are useful when requested or when they make behavior or visual changes easier to review; they are not prerequisites for implementation or closeout.

If the prompt authorizes publication, inspect the final change set, write a clear commit message, commit, push to the specified destination, and verify the resulting commit and remote branch. If publication fails, report the exact state and continue with other authorized work that does not depend on publication.

Preserve useful checkpoints and historical records. Do not create approval records or require owner sign-offs between stages. Finish the requested scope and report the result. Do not infer authorization for unrelated work from a completed task.
