# Agent workflow

The owner assigns scope and makes product decisions. The agent owns orchestration; repository skills provide independent, bounded operations. Resolve the project authorities relevant to the assignment before acting. This file governs workflow only. Do not adopt a roadmap, activate work, or infer authorization from a proposal.

## Scope and skills

- Work on one authorized slice and cycle at a time. Respect dependencies and stable slice IDs; do not start later work automatically.
- Discover relevant repository-local skills under `.agents/skills/` as optional capabilities. Treat each skill as a bounded function: provide its declared required inputs plus relevant optional context, then inspect its declared outputs. Select, repeat, or combine skills according to the work; there is no required one-skill-per-stage sequence. A skill may be rerun with corrected inputs or a focused follow-up when its output exposes a gap. Skills do not select work, advance lifecycle state, publish, or approve on the owner's behalf.
- Preserve unrelated changes and use existing records, commands, and conventions. Avoid speculative requirements and duplicate process documentation.
- Keep each bounded task within 70% of available context and reserve 30% for corrections. Estimate before approval. If execution nears the limit, checkpoint and resume the same scope; obtain approval before splitting or changing it.

### Skill handoff contract

At every skill boundary, retain a small handoff in the existing cycle checkpoint or the active conversation when no cycle is open. Use this shape:

```yaml
handoff:
  objective: <bounded outcome>
  inputs: [<plan, source, constraints, evidence references>]
  skill: <skill name or agent operation>
  outputs: [<artifacts or findings, with paths when applicable>]
  verification: [<command and result, or not-run reason>]
  open_items: [<unresolved questions or defects>]
  next_action: <continue, rerun, revise, or present a gate>
```

This is a handoff record, not a new approval or status. Keep it concise, update the existing checkpoint, and carry forward only relevant inputs. The orchestrator may correct, constrain, or route the next operation from the recorded output. Do not force a fixed order where the skill contracts do not require one. A material scope or design change still returns to Gate 1.

## Three owner gates

1. **Plan:** define and review the bounded scope, changes, exclusions, acceptance evidence, and authorized verification. Obtain explicit owner approval before implementation. A material scope change returns to this gate.
2. **Implementation audit and documentation:** compare the actual implementation and verification evidence with the approved plan, record what changed and any deviations, then document actual behavior and applicable visible results. List every documentation file changed for this cycle and review the complete package. Obtain explicit owner approval that the work matches the plan and the package accurately represents the result. An implementation defect returns to implementation within the approved scope; an out-of-scope request returns to Gate 1.
3. **Publication:** inspect the complete candidate and prepare its exact, human-readable commit message and destination. The message must say what changed and how that change affects the project, in terms a maintainer can confirm. Obtain explicit owner approval bound to the Git change set, message, remote, and branch before committing or pushing. Verify the resulting commit and remote branch. Rejection returns the same cycle to the relevant earlier gate. Failed publication remains pending and blocks dependent work.

These are the only standing approval gates. Record owner decisions and feedback; a skill result, successful command, silence, or unrelated approval is not owner approval.

At each gate, present one concise recommendation with its reason and ask only for the owner decision needed to proceed. Between gates, skill handoffs and checkpoints are operational feedback loops: use them to inspect results, fix defects, and keep work aligned without asking for approval at every step. Resolve routine implementation choices within the approved plan without adding approval stops. If execution reveals a new design decision or material scope change, pause the cycle and return to Gate 1 with the options and a recommendation. Record decisions and handoffs in the existing cycle checkpoint; do not create another gate or status document.

## Evidence and closeout

Capture before-and-after states from the actual installed product when visible behavior is in scope and installed evidence is applicable. For logic-only work, use relevant source-derived evidence. Never substitute mockups or inferred results for required evidence. Record actual commands and pass, fail, or not-run results. Run automated tests only with explicit owner authorization.

Use existing checkpoints and history. At stage boundaries and before pausing, record the scope and cycle, stage, approved revision and gates, open issues, evidence, and next action. Resume the same work without discarding unaffected approvals. A pending owner decision is a pause.

Close work only after its verified exit, approved documentation, and required publication. Record the actual outcome and limitations. Do not mark unresolved work complete or activate dependent work early.
