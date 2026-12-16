---
name: oxygen-plan-next-slice
description: Turn an assigned slice or bounded objective into a focused implementation plan.
---

# Plan a bounded objective

**Purpose:** Describe an implementable, reviewable plan for the objective supplied by the agent.

**Required inputs:** Assigned slice or bounded objective; applicable constraints; relevant source, specifications, decisions, or evidence references.

**Optional inputs:** Existing plan, roadmap entry, dependency outcomes, workflow record, prior decisions, verification authorization, context budget, and owner constraints. Their absence does not block planning when the objective and relevant evidence are sufficient.

**Operation:** Inspect the smallest relevant source set and produce a plan with intended outcome, scope, exclusions, dependencies, interfaces/invariants, acceptance criteria, verification approach, evidence targets, risks, and unresolved questions. Distinguish facts from assumptions. Do not select or activate roadmap work, require a board, or infer missing requirements.

**Outputs:** Focused plan and explicit gaps, assumptions, dependencies, and unresolved owner decisions. Report when inputs are insufficient or conflict.

**Side effects:** May create or revise a plan only when that file mutation is explicitly requested and authorized. Do not edit application code or workflow state, allocate cycle IDs, request approval, or advance a stage.

**Completion:** A bounded plan is returned, or the missing/conflicting input and its effect are stated clearly.
