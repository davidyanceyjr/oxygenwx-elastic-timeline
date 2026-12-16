---
name: audit-planned-context
description: Estimate context pressure for a supplied plan and recommend ways to reduce unnecessary reads or split scope.
---

# Audit planned context

**Purpose:** Estimate the context needed to execute a supplied plan and identify avoidable context load or oversized scope.

**Required inputs:** Plan; expected read set and workload; available context budget or a clear statement that it is unknown.

**Optional inputs:** Model/window information, relevant authority paths, constraints, evidence, and requested estimate format.

**Operation:** Estimate input and output use for the bounded work, including likely verification and correction. Separate measured token counts from estimates and proxies. Recommend narrower reads or independently closable subdivisions only when they preserve all acceptance obligations. Do not impose an arbitrary threshold or split automatically.

**Outputs:** Estimate and basis, unnecessary reads, reduction/subdivision options, preserved obligations, and uncertainties. If the context window is unknown, state that a percentage cannot be established.

**Side effects:** Read-only unless a specific, authorized plan edit is requested. Never change roadmap order, create a plan, allocate IDs, or change workflow state.

**Completion:** Findings are returned with uncertainty stated, or the missing plan/read-set inputs are identified.
