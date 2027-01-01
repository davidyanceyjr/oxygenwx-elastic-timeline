# Roadmap Specification

**Historical workflow reference.** The active slice list is now the root [roadmap](../ROADMAP.md), and new work follows [`AGENTS.md`](../AGENTS.md). The cycle-tracker gates, board prerequisites, and status transitions below describe preserved earlier workflows; they do not gate new slices.

This document defines how roadmaps order and close work in Oxygen Time Lab. The cycle tracker supports the legacy board-first profile for existing workflows and an explicit three-gate profile for workstreams that adopt it. Existing schema-version-1 records retain their original checks; the three-gate profile applies only when selected in a schema-version-2 cycle manifest.

## Purpose and relationship to cycle records

The roadmap is the ordered, durable list of bounded work slices. A roadmap slice states the outcome and the evidence required to close it. It does not replace the active cycle plan, implementation notes, or history:

**Legacy workflow decision (2026-11-14):** Under the legacy board-first profile, a known slice may be recorded and a draft prepared before its boards exist. The approved board package remains a gate for finalizing and activating that legacy plan. This rule does not apply to cycles explicitly using the three-gate profile below.

- A **slice ID** (such as `P.2.9`) identifies a stable roadmap outcome. Keep it unchanged when ordering or inserting other slices.
- A **cycle ID** (such as `021-p2-acceptance-closure`) identifies one unique, chronological bounded execution. It is independent of the slice ID and roadmap position; never derive it from the slice number.
- Each cycle names the one or more slices it addresses. A later bounded attempt at the same slice receives a new cycle ID; an inserted or split slice gets its own slice ID and receives a cycle ID only when work is planned.
- `.codex/current.md` identifies the open cycle, its ordered slice roster, current stage, active slice when one exists, and plan.
- `.codex/plans/` holds the bounded execution plan for an active or planned cycle.
- `.codex/test-artifacts/<cycle-id>/` holds actual evidence, including device captures.
- `.codex/history/` holds closed cycle outcomes, verification performed, and limitations.

Assign the next cycle number after the latest cycle record. Do not reuse a cycle
ID or renumber existing cycles when inserting roadmap work. Include the cycle ID
and every slice ID in plan and history metadata, and use the cycle ID in the
plan, evidence, and history paths. This keeps roadmap state distinct from the
execution chronology while preserving a traceable record across the Git diff.

A cycle contains one or more stable slice IDs in dependency order. Group slices
only when they are related and share one bounded objective; keep unrelated
outcomes in separate cycles. The first roster entry must be the sole eligible
`NEXT` slice and later entries must be `PLANNED`. In-cycle dependencies appear
earlier in the roster, and dependencies outside it are resolved before
activation. Each roster entry keeps its own objective, dependencies, approved
board package, exit, acceptance, authorized verification, status, outcome, and
evidence. At most one roster slice is `ACTIVE`. Later slices remain `PLANNED`
until all dependencies are complete and they are selected as the next eligible
item. Cycle 117 is the initial single-slice compatibility example; it does not
imply that unrelated existing roadmap work belongs in one cycle.

One approved board package may cover multiple roster slices only when the
package makes every covered slice's behavior and acceptance independently
reviewable. The owner reviews the complete package once. Record that approval
and the complete package file fingerprints separately on every covered roster
entry, using the same package files and approval details for each entry. A
shared package never combines slice exits, acceptance, authorization, status,
outcome, or evidence.

## Three-gate workflow profile

Select `workflow_profile: "three_gate"` in a schema-version-2 cycle manifest only for a workstream whose governing instructions adopt this sequence. This profile is not implied by a proposed roadmap. Do not migrate or reinterpret completed schema-version-1 records.

1. Prepare and review a bounded plan. Gate 1 records explicit owner approval bound to the plan content fingerprint and authorized verification. Activation requires Gate 1; boards are not plan inputs or prerequisites.
2. Implement and verify the approved plan. Generate requested behavior and UI artwork documentation from actual results. Gate 2 records approval and fingerprints for each applicable board package before publication preparation.
3. Prepare the complete Git candidate, exact commit message, remote, and branch. Gate 3 binds owner approval to the candidate tree and change set, message, and destination. Use a temporary Git index to fingerprint the candidate without staging unrelated work. Include `Gate3-Cycle`, `Gate3-Approved-By`, `Gate3-Approved-On`, `Gate3-Remote`, and `Gate3-Branch` trailers in the exact approved commit message; these make approval provenance recoverable from Git history without an extra commit. Local `.codex/approvals/` records are a workflow cache. A publication check validates the actual commit and verifies that the approved remote branch contains it; caller-supplied success text is not proof. Record a failed push as publication pending and do not start another cycle while it remains unresolved.

Record owner feedback and return to the appropriate revision point with `reject-plan`, `reject-board`, or `reject-publication`. Gate 1 rejection returns the plan to draft/review; Gate 2 rejection returns documentation to revision, or implementation to `EXECUTE` when `reject-board --implementation-defect` is used; Gate 3 rejection returns the exact publication candidate to preparation. For a prepared unpublished cycle, record Gate 3 owner feedback first with `reject-publication --cycle <id>`, then use `reject-board`, `reopen-execution --cycle <id>`, or `reopen-plan --cycle <id>` as appropriate. These restore its archived plan and preserve its IDs, evidence, feedback, and unaffected approvals. A prepared closeout is not published completion. Failed or unresolved publication blocks new cycles. Material implementation changes use `reopen-plan`; implementation defects within the approved scope use `reopen-execution`. Revised inputs must be reviewed and approved again at the affected gate. Changed plan content invalidates Gate 1; changed board files invalidate Gate 2; changed publication files, message, remote, or branch invalidate Gate 3. Unrelated approvals remain valid. These revision loops add no approval gate. The tracker must not advance to another slice automatically.

Keep chronological cycle IDs separate from stable slice IDs. Preserve one active slice, exact checkpoints, dependency checks, authorized verification, and durable outcomes. Publication approval is not permission to publish different content or a different target.

## Legacy cycle state and workflow checkpoints

Cycle lifecycle and workflow stage are separate fields:

- **IDLE** — no open cycle.
- **PLANNED** — slice intake, boards, first draft, or review is underway; no
  roadmap slice is `ACTIVE`.
- **ACTIVE** — an eligible slice is being executed, or the cycle is in
  closeout. At most one roster slice and one roadmap slice are `ACTIVE`.
- **PAUSED** — the same cycle is paused at a saved stage. Record `Resume state`
  as `PLANNED` or `ACTIVE`; keep the cycle ID, roster, active slice, plan, and
  roadmap statuses unchanged.

Legacy stage values are `SLICE`, `BOARDS`, `DRAFT`, `REVIEW`, `EXECUTE`, and
`CLOSEOUT`. Starting a cycle begins at `SLICE`. Advance only after saving the
current stage output. Legacy activation requires a final plan and approved required
boards for every roster slice, then marks the first dependency-eligible slice
`ACTIVE` and enters `EXECUTE`. After a slice closes, the tracker may activate
the next eligible roster member. Enter `CLOSEOUT` only after each included
slice is complete or has an exact terminal outcome; a cycle is not `DONE` just
because a stage or command ran.

Every stage boundary stores a durable checkpoint in the current plan with:
cycle ID and ordered slice IDs; current stage and prior cycle state; accepted
boards and completed gates; decisions and open questions; completed outputs;
actual evidence; exact next-stage read-set paths; and the next action. The
current pointer repeats the state, cycle ID, roster, active slice, stage, and
plan path so `python scripts/dev.py workflow` can reject mismatches. A
`PAUSED` pointer also records its prior state. Resume restores that state at
the saved stage without replacing identifiers, losing accepted gates, or
repeating completed work. Reopen an earlier gate only if its approved input
changes or new evidence contradicts it. A pending owner answer is a pause, not
a failed cycle or roadmap blocker.

The cycle plan carries a versioned JSON roster and checkpoint between explicit
`cycle-manifest` and `cycle-checkpoint` markers. The tracker validates unique
IDs, dependency order, one active slice, per-slice approvals and exits, pointer
consistency, checkpoint fields, and roadmap statuses. It preserves readability
of existing single-slice records; closed historical records are not rewritten.
Record a content fingerprint for every file in an approved board package on
each covered slice entry. For a shared package, repeat the same complete file
list and approval details in each entry. A changed or missing approved input
invalidates that approval until it is reviewed and recorded again.

Roadmap changes do not silently expand an active slice. Scope or ordering changes are recorded in the active plan/history and reflected in the roadmap before dependent work proceeds.

## Status vocabulary

Every leaf slice has exactly one status:

- **NEXT** — the sole recommended slice to activate next. It has no unresolved dependency. A roadmap may retain one NEXT while another slice is ACTIVE.
- **ACTIVE** — currently being executed. At most one roadmap slice is ACTIVE, and it must correspond to the active slice in `.codex/current.md`.
- **PLANNED** — ordered work that is not the next slice and has no active blocker.
- **DONE** — the defined exit was met and its evidence is recorded in `.codex/history/`.
- **CANCELLED** — the owner explicitly removed the slice from the roadmap. Preserve the ID and record the decision and reason; do not treat it as unfinished work or a dependency.
- **SUPERSEDED** — an owner-directed roadmap pivot replaced the unstarted outcome with a named successor slice or workstream. Preserve the ID and record the replacement and transition point; do not treat it as unfinished work or a dependency.
- **BLOCKED** — the exit cannot currently be met because of a recorded external, host, or dependency condition. State the exact blocker and evidence; do not start dependent work.
- **DEFERRED** — intentionally outside the current execution path. State the reason and a concrete re-entry condition.

Use a workstream heading to group slices; workstream headings are not slices and do not receive statuses. There must be no more than one NEXT and no more than one ACTIVE across the roadmap. When a cycle is ACTIVE, the NEXT slice is the first eligible follow-up after it closes.

## Required format for every leaf slice

Use a heading with a stable identifier, concise name, and status, followed by these fields:

```markdown
### P.2.1 — Example bounded outcome — PLANNED

**Objective/scope:** One concrete result and the boundary of the work.
**Depends on:** A slice ID, or `None`.
**Exit:** Observable conditions that must all be met to call this slice done.
**Evidence:** Exact target artifact directory and history file; for completed work, link the existing records.
**Slice board(s):** Approved board path(s) when available; otherwise mark the objective-specific behavior board and, for UI-related work, UI artwork board as pending, with proposed targets if known. A combined board is acceptable when it clearly covers both.
```

Under the legacy board-first profile, every slice plan requires an objective-specific
**slice board package** before the plan can be finalized. A **behavior board** makes the product flow and
rules reviewable. It can use finite-state-machine-like flowcharts with labeled
states, transitions, explanatory text, and illustrative images, or an annotated
content map, contract, schema, sequence, or boundary view. Any slice that
changes UI or visual output also requires a **UI artwork board** showing the
intended appearance and relevant states. A combined board is acceptable when
it clearly communicates both behavior and artwork. The product owner must
approve the required board(s); the plan records their paths, approval,
constraints, and how they govern scope and acceptance.
Reviewing flow and artwork together exposes missing states, transitions, and
visual intent before implementation begins.

### Board artifact formats and visual review

- Author every behavior board in Graphviz DOT and retain the `.dot` source plus
  both `.svg` and `.png` renders. For example:

  ```bash
  dot -Tsvg path/to/board.dot -o path/to/board.svg
  dot -Tpng path/to/board.dot -o path/to/board.png
  ```

- UI artwork boards may use SVG or PNG according to the artwork. Keep both
  when they serve distinct source and review roles, such as an editable SVG
  and a separate PNG rendering. A screenshot by itself still does not satisfy
  the UI artwork board or approval requirement.
- Before requesting owner approval, show the rendered board with `feh` on the
  shared X display `:0`. Set `DISPLAY=:0` explicitly instead of relying on the
  shell's default display environment. For example:

  ```bash
  DISPLAY=:0 feh --auto-zoom path/to/board.svg
  ```

  Use the PNG path when presenting a PNG board. Re-display updated artwork
  after changes and include the exact approved source and rendered files in
  the fingerprinted board package.
- Use the same `feh` display path for other non-terminal visual artifacts
  created for user review. Displaying an image does not replace installed
  screenshots or interaction evidence required for app visual acceptance.

In the legacy profile, a slice may be recorded and an initial plan drafted while
boards are pending, but it is not final or ready for activation until the
approved board package and approval record are present. This legacy rule does
not impose a board prerequisite on three-gate planning. Neither profile
retroactively reopens completed historical slices.

Identifiers remain stable after completion. Split a slice when it contains independently closable outcomes or cannot be completed within one bounded cycle. Ordered follow-ups are separate slices; do not create a dependency unless the later slice is genuinely blocked without the earlier outcome.

## Exit and evidence rules

- Every NEXT, ACTIVE, PLANNED, and BLOCKED slice has a testable or inspectable **Exit**. A DEFERRED slice states its exit to apply after re-entry.
- The exit says what observable evidence closes the work, not merely which actions to perform. For an audit, the exit can be a recorded finding and evidence-backed disposition, including a confirmed blocker.
- A DONE slice names the cycle history and applicable artifact path. History must say what was actually verified and identify material gaps. Never infer acceptance from a build or a guessed screenshot.
- Planned evidence paths are targets, not claims that evidence already exists.
- Device or visual acceptance requires installed screenshots and the applicable interaction/accessibility checks specified by the product and UI workflow authorities.

### Slice-local verification

Design and implementation slices verify only behavior, interfaces, values, and presentation states within their stated scope. They do not run or claim app-wide RTL, TalkBack, accessibility, localization, device, or other system/environment matrices. Those cross-cutting checks belong to dedicated roadmap slices explicitly designated `TEST`. A focused interaction or visual check that directly establishes the slice's own exit remains in scope. Keep product-level acceptance obligations in the roadmap, but assign broad verification to the appropriate `TEST` slice rather than repeating it in every design cycle.

## Failure, blockers, and replanning

Attempt a slice's exit within one bounded cycle. If the exit fails or an external decision is missing, record the exact result, blocker, and evidence in the cycle history; close the cycle without marking the slice DONE. Mark it BLOCKED when progress depends on that unresolved condition, and stop dependent work. Resume only after the condition changes and the roadmap/plan explicitly records the bounded next action. Do not create an automatic retry chain or silently widen the slice.

## Deferred work

Deferred work is not an implied commitment or an active dependency. Give it a reason and a concrete re-entry condition, plus the exit that will govern it if reactivated. Re-entry requires an explicit roadmap update that assigns ordering and status.
