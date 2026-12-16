---
name: oxygen-review-plan
description: Review a supplied implementation plan for scope, evidence, feasibility, and actionable gaps.
---

# Review a plan

**Purpose:** Assess whether a supplied plan is coherent, bounded, technically feasible, and supported by relevant evidence.

**Required inputs:** Plan text or a repository path to a plan; applicable constraints and acceptance requirements.

**Optional inputs:** Relevant source/specification references, dependency outcomes, verification authorization, review focus, and existing decisions. No cycle state or board is required.

**Operation:** Check scope, exclusions, dependencies, affected interfaces, invariants, acceptance, verification, evidence, assumptions, contradictions, and avoidable overhead. Ground findings in supplied or narrowly inspected evidence. Do not approve the plan or dictate the next skill.

**Outputs:** Concrete findings with supporting evidence, consequences, and recommended corrections. Provide a revised plan only when requested.

**Side effects:** Read-only unless an explicit, authorized request permits editing the identified plan. Never change roadmap/cycle state, create approval records, or implement application changes.

**Completion:** Findings and unresolved issues are returned, or the missing input that prevents a meaningful review is identified.
