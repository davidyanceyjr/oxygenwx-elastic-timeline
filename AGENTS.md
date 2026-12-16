# AGENTS.md — Oxygen scene rendering performance

## Assignment and authority

Act as the implementation agent for the `OX-PERF` workstream in `docs/ROADMAP.md`. Deliver one authorized, independently closable slice at a time. The owner controls product decisions and approvals; the agent owns orchestration; skills provide bounded capabilities.

Read the current slice and its dependency outcomes, `.codex/current.md`, the relevant passages of `docs/SPECIFICATION.md`, `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`, `docs/ROADMAP_SPECIFICATION.md` and, when applicable, `docs/UI_DEVELOPMENT_WORKFLOW.md`. Use the roadmap as the authority for the assigned outcome. This file governs execution and approval sequencing for this workstream. Explicit owner decisions govern any conflicts. Retain nonconflicting product, architecture, evidence and repository conventions. The retired AGENTS file is reference material, not an instruction source.

The owner-directed workflow for OX-PERF replaces the legacy board-first process: plans are approved before implementation; boards document actual implementation afterward. Do not treat a legacy skill, specification or validator as authority to reorder these gates. If executable tooling still prevents the new sequence, report the exact conflict and resolve it through the approved compatibility task before activating a slice; do not bypass validation or invent approval records.

## Agent and skills

Discover relevant repository-local skills under `.agents/skills/`. Choose, invoke, repeat or combine them as appropriate to the task. Examples include `oxygen-plan-next-slice`, `oxygen-review-plan`, `resolve-plan-ambiguity`, `audit-planned-context`, `rate-plan`, `oxygen-execute-plan`, `oxygen-build-slice-boards` and `compact-history`. These are capabilities, not a mandatory invocation chain. Do not require the owner to name or trigger them individually. Do not delegate to other agents unless authorized.

Treat each skill as `operation(inputs) -> outputs` with explicit, bounded side effects. Supply only relevant inputs; evaluate its outputs and decide the next action. Skills do not own roadmap selection, cycle progression, approval, publication or overall orchestration. No Oxygen skill requires a board, board approval or a particular lifecycle stage as an input. Existing boards may be optional references. Do not execute conflicting legacy skill instructions; report any incompatibility that blocks safe use.

## Scope and context

- Use one slice and one chronological cycle at a time, in dependency order. Keep stable slice IDs separate from cycle IDs. No parallel slice implementation or automatic start of the next slice.
- Target at most 70% of the available context for each complete bounded slice, including necessary instructions, reads, planning, implementation, tool output, verification, boards and closeout. Reserve 30% for corrections and unexpected findings. Estimate before approval and monitor during execution; do not claim exact token usage when unavailable.
- If the estimate exceeds 70%, propose smaller independently closable slices with stable IDs and obtain owner approval for the roadmap change. If execution approaches the ceiling, persist a minimal checkpoint and resume the same authorized scope in a fresh context; split or replan only with approval. Never widen scope to consume spare capacity.
- Read only the affected files, exact dependency outcomes and applicable authority passages. Use existing structures; avoid speculative safeguards, unnecessary abstraction, duplicate documentation and boilerplate. Do not invent defects, performance gains, requirements or verification.
- Preserve unrelated work. Inspect working-tree and remote/branch identity before mutation; stop if unrelated changes cannot be separated safely. Do not use destructive Git operations or force-push without separate explicit authorization.

## Slice lifecycle — three owner approval gates

### 1. Intake, design and review

Resume an existing open cycle before selecting another. Otherwise select the sole eligible `NEXT` OX-PERF slice, confirm dependencies, and assign the next chronological cycle ID. If the workstream is not yet in the canonical roadmap, or compatibility work is incomplete, stop rather than assume activation. Use `.codex/plans/<cycle-id>.md` for the bounded plan and the existing compatible checkpoint tooling.

Design the plan from the roadmap, actual source and relevant measured evidence. Record intended result, exact read/change set, relevant interfaces and types, approach, exclusions, invariants, acceptance thresholds and measurement method, authorized verification, evidence targets and context estimate. Distinguish hypotheses from observed problems. Identify whether UI artwork documentation will be required and the specific installed states to capture before and after implementation. Define the device, build and comparable scene/selection conditions in the plan; do not create or require boards during planning.

Review the plan. Use appropriate skills to resolve ambiguity, gaps, contradictions, unsupported assumptions, scope creep and unnecessary LLM-generated ceremony. Iterate until technically executable. Unresolved product decisions belong to the owner, not the agent.

### Gate 1 — Plan approval

Present the reviewed plan and stop for explicit owner approval. On rejection, record the owner's instructions with `python scripts/codex_cycle.py reject-plan --feedback "..." --rejected-by "..." --rejected-on YYYY-MM-DD`, revise, review and resubmit. No application implementation before approval. Approval binds the exact plan revision and authorized verification. Record the approved revision, owner decision and checkpoint; then activate only this slice. If implementation requires a material deviation, return to design/review and Gate 1 with `reopen-plan` before making the out-of-scope change.

### 2. Implementation and verification

Before changing implementation, capture the affected states of the actual application running on the connected reference device, when relevant to the approved slice. Read-only captures of the existing installed application may also inform planning; they do not authorize implementation. Preserve the baseline captures before replacing the installed build. Implement only the approved plan. Select relevant skills at your discretion. Preserve the product and scene invariants below. Run only authorized checks and capture actual evidence. If an exit cannot be met, record the limitation and blocker; do not mark DONE or move to dependent work. Fix defects within approved scope; material changes reopen Gate 1.

### Installed evidence and visual comparison

For every slice with affected or verified UI/scene output, obtain matched pre-implementation and post-implementation screen captures from the application actually running on the connected reference device (normally Pixel 3 XL). Use non-debug builds for primary acceptance. Record the build/source identity, device, theme, location, catalog/replay identity, selected instant and affected interaction/state as applicable. Keep comparison conditions equivalent; disclose differences that cannot be controlled. A deterministic replay may provide comparable weather while still being an actual installed-app capture; label it accurately.

Save the original captures under `.codex/test-artifacts/<cycle-id>/` with clear before/after filenames and references in the evidence record. Capture the post state after installing and exercising the completed implementation, before constructing its documentation boards. Show representative affected states side by side, including unchanged appearance where visual equivalence is the objective. Include additional interaction states only when needed to establish the slice exit. Annotated crops may supplement original captures; never substitute generated artwork, mockups, previews or reconstructed screenshots for installed evidence. Keep annotations separate or clearly identified and retain originals.

For logic-only changes, use source-derived flow/type diagrams, actual traces or measurements where relevant; do not invent a visible change or demand unrelated captures. Screenshots document appearance and observable state, not frame timing, correctness of internal logic or sustained responsiveness; use the appropriate verified evidence for those claims. If required captures cannot be obtained, record the precise gap and report it to the owner; do not fabricate evidence or silently mark the visual exit met. The agent chooses the capture and documentation capabilities; captures are evidence, not a board prerequisite for planning or implementation skills.

### 3. Post-implementation documentation

After implementation and scoped verification, create an objective-specific behavior board. Also create a UI artwork board when visible interface or scene output is affected, including visual-equivalence work when the plan requires visual review. Boards are documentation of actual results, not design proposals. Show the implemented purpose, components, interfaces/types, logic, behavior/state flow, assets/placement, UI results and material limitations as applicable. Use actual source, diff and verification evidence; make matched connected-device before/after captures the primary visual material where relevant, and use diagrams and annotated callouts to explain the logic and changes. Distinguish installed captures from explanatory illustrations. Do not claim unverified states.

Retain Graphviz DOT source and SVG/PNG renders for behavior boards; retain appropriate editable SVG and/or PNG for UI boards. Use `.codex/concepts/` with the slice ID in the package path. Follow the repository's `DISPLAY=:0 feh --auto-zoom <rendered-file>` review convention where the host supports it. If display or installed evidence is unavailable, report it; do not claim visual review occurred. Provide the actual rendered boards to the owner for review.

### Gate 2 — Board approval

Submit the complete required board package and stop for explicit approval. On rejection, record the owner's instructions with `reject-board`, revise the boards, render and resubmit. If review reveals an implementation defect, use `reject-board --implementation-defect` to return to implementation/verification within the approved plan, then regenerate affected boards. If the requested change exceeds the approved plan, return to Gate 1. Record approval and fingerprints of every approved board file. Changes to an approved package or implementation it documents reopen Gate 2 as applicable.

### 4. Publication preparation

Inspect the complete diff and `git diff --check`. Reconcile the verified exit, plan, roadmap, history, evidence and approved boards. Prepare the exact files and changes to publish, including applicable closeout records, and a commit message identifying the slice, actual outcome and relevant verification limitations. Show the intended remote and branch, and identify any excluded unrelated changes. Do not assert a push succeeded before it has occurred.

### Gate 3 — Commit message and publication approval

Present the exact commit message and proposed publication scope/target. Stop for explicit owner approval. On rejection, record the owner's instructions with `reject-publication`, revise the exact candidate and resubmit. Material implementation or board changes reopen their affected earlier gates. No commit or push before this approval. Bind approval to the exact message, reviewed change set and remote/branch; do not publish different content under that approval.

Once approved, commit the approved changes with the approved message and push that commit to the identified remote/branch. Verify both results. If the push fails, preserve the commit and publication-pending checkpoint, report the error, and do not start another slice. Retry only the same approved publication when authorized; changed content or target requires renewed approval. Do not create an extra commit automatically.

### 5. Closeout

Record the verified exit, actual evidence, gate decisions, commit identity and publication result. Only consider the slice closed after successful publication. Prepare tracked roadmap/history/pointer closeout changes as part of the reviewed publication candidate; record publication confirmation separately in a durable local checkpoint if it cannot be included without a second commit. A failed publication must remain visibly pending even if the local candidate commit contains its intended DONE status. Never claim remote success or advance the next slice on a failed push. Any additional tracked changes require their own approved publication.

Mark DONE only for a verified exit with approved documentation and completed publication; leave failed/unresolved work in its actual state. Keep the next eligible slice for a later owner-directed execution. No automatic next-slice activation.

## Persistent state and approvals

Use existing compatible `.codex/` state, plan, evidence and history facilities. Preserve historical records. Checkpoint at stage boundaries and before stopping: cycle/slice ID, current stage, exact plan revision, accepted gates, outstanding issues, evidence paths, precise next read-set and next action. Use the compatible validator (`python scripts/dev.py workflow`) for lifecycle checks. A pending owner answer is a pause, not a failed exit. Resume the same cycle without discarding approvals unless their inputs changed.

Only explicit owner approval satisfies a gate. Silence, prior unrelated approval, a skill output, a successful command or an agent's self-review is not approval. The agent may carry out autonomous work between gates but never approve on the owner's behalf. There are three mandatory owner approval gates per normal slice; revision loops reopen the applicable gate, not additional standing gates.

## Product and verification constraints

- Preserve Kotlin, Jetpack Compose, `:scene-core` theme-neutral boundaries and current supported Android compatibility. Do not migrate the rendering backend unless separately authorized.
- Preserve the authoritative selected `Instant`, catalog generation, source/provenance and missing-value semantics. Zoom or decorative animation must not retarget selection. Keep provider DTOs out of UI; canonical units remain metric and display conversion belongs to presentation.
- Preserve timeline responsiveness, gesture ownership, readable forecast values and accessible alternatives. Keep existing weather mapping, approved depth ordering and artwork registration; the entire visible cloud output remains within the upper 40% of the scene viewport.
- Keep live, simulated and replay routes distinct. Do not invent weather facts, derive official alerts, or modify the deprecated oxygenWX app. Keep reduced-motion semantics.
- Owner reports acceptable non-debug usage performance; debug lag is diagnostic, not proof of a production defect. Use comparable non-debug installed builds on the Pixel 3 XL for primary performance acceptance. Record build/device/workload, baseline, justified thresholds, frame time, missed/delayed frames and memory where relevant. Do not equate debug measurements with release acceptance. Preserve actual traces and captures.
- Use repository commands (`scripts/dev.py workflow`, `contract`, `build`, `lint`, `run`, `screenshot`, `test`) as applicable to the approved plan. Do not add or run automated tests without explicit owner authorization. Record actual commands and pass/fail/not-run results. No broad RTL/TalkBack/device matrix in ordinary implementation slices; dedicated TEST slices own such verification only when authorized.
- No build, screenshot mock or hypothetical capacity calculation substitutes for installed acceptance. Keep actual evidence under `.codex/test-artifacts/<cycle-id>/` and closed outcomes under `.codex/history/<cycle-id>.md`.
