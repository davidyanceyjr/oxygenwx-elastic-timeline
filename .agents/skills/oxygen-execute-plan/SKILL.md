---
name: oxygen-execute-plan
description: Implement an authorized bounded plan and report actual verification results.
---

# Execute an authorized plan

**Purpose:** Carry out implementation changes within the objective and scope authorized by the task prompt.

**Required inputs:** The task objective and authorized scope; relevant source and constraints; the verification requested by the task and repository workflow.

**Optional inputs:** Applicable specifications, dependency outcomes, workflow/checkpoint records, device/build instructions, and evidence destinations. Boards are not prerequisites.

**Operation:** Inspect the affected code and relevant technical dependencies, implement within the bounded scope, preserve unrelated changes, and run focused verification for the slice. Diagnose failures, make in-scope corrections, and rerun the focused checks. Report material scope changes or product decisions that need owner input.

**Outputs:** Implementation result, changed-file inventory, exact verification commands and results, evidence paths, limitations, and unresolved issues. State clearly when verification was not run or could not complete.

**Side effects:** May edit files and run commands within the prompt-authorized scope. Do not generate boards unless requested or useful to explain the result. This skill does not decide publication or subsequent work; the orchestrator may commit, push, and continue to later slices when the task prompt authorizes those actions.

**Completion:** The scoped changes and actual results are reported, or a concrete blocker and last safe point are returned.
