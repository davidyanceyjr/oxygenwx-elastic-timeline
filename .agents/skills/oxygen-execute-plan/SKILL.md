---
name: oxygen-execute-plan
description: Implement an authorized bounded plan and report actual verification results.
---

# Execute an authorized plan

**Purpose:** Carry out the implementation changes within a supplied, authorized plan.

**Required inputs:** The plan and its approved scope; relevant source and constraints; explicit authorization for the requested mutations and verification.

**Optional inputs:** Applicable specifications, dependency outcomes, workflow/checkpoint records, device/build instructions, and evidence destinations. Boards and board approval are not inputs or prerequisites.

**Operation:** Inspect the affected code and relevant technical dependencies, implement only the bounded scope, preserve unrelated changes, and run only authorized verification. Report material deviations before proceeding beyond the authorized scope.

**Outputs:** Implementation result, changed-file inventory, exact verification commands and results, evidence paths, limitations, and unresolved issues. State clearly when verification was not run or could not complete.

**Side effects:** May edit only files within the authorized plan and run only authorized commands. Do not generate boards, alter roadmap/cycle stages, approve gates, commit, push, or choose subsequent work.

**Completion:** The scoped changes and actual results are reported, or a concrete blocker and last safe point are returned.
