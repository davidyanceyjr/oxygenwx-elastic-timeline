# Sticky Present Block — Implementation Roadmap

## SPB-00 — Architecture audit and concept approval

### Objective

Establish repository-grounded implementation boundaries before modifying production code.

### Tasks

- Read applicable AGENTS.md files and repository workflow documentation.
- Inspect the authoritative roadmap and slice-management conventions.
- Locate all active timeline implementations.
- Trace the existing return-to-present callback.
- Trace live, recorded, simulated, and fixture time authority.
- Document existing daily and hourly geometry.
- Identify gesture ownership and selection ownership.
- Identify existing accessibility contracts.
- Determine how existing temporal block content is drawn.
- Produce a behavior board.
- Produce a visual artwork board using the existing Oxygen timeline.
- Establish baseline build and test evidence.

### Required repository inspection

Inspect at minimum, where still applicable:

- MainActivity.kt
- CatalogTimeLabScreen.kt
- CatalogForecastTimeline
- CatalogTimelinePresentation.kt
- InstantTimeAxis.kt
- ElasticForecastTimeline.kt
- ElasticTimeAxis.kt
- TimeLabScreen.kt
- AppClock.kt
- Catalog activation and selection coordinator
- Existing timeline tests
- Existing timeline concept boards

File names are starting points, not assertions about the current repository structure.

### Required deliverables

- Repository audit report.
- Proposed production file ownership.
- Dependency and risk report.
- Behavior contract reconciliation.
- Approved visual concept board.
- Requirement-to-slice traceability matrix.
- Baseline verification results.

### Restrictions

No production implementation changes.

Do not silently resolve discrepancies between the feature contract and existing repository behavior.

### Completion gate

Explicit approval of the behavior and visual treatment, plus acceptance of the reconciled implementation roadmap.

---

## SPB-01 — Present temporal identity

### Objective

Resolve the daily or hourly interval containing the authoritative present instant.

### Tasks

- Reuse existing time authority.
- Resolve the present local calendar day.
- Resolve the present hourly interval.
- Preserve absolute instant identity.
- Account for active-location timezone.
- Distinguish repeated local hours during daylight-saving transitions.
- Establish behavior when the present instant is outside the available catalog interval.
- Preserve recorded and simulated catalog semantics.

### Restrictions

No drawing changes.

No gesture changes.

No selection changes.

No new clock authority.

### Required tests

- Ordinary daily identity.
- Ordinary hourly identity.
- Exact hourly boundary.
- Local midnight.
- Active location in a different timezone.
- Daylight-saving forward transition.
- Daylight-saving backward transition.
- Recorded catalog reference instant.
- Out-of-interval present instant.

### Completion gate

Present-block identity is deterministic and independently tested.

---

## SPB-02 — Sticky block geometry

### Objective

Calculate the displayed bounds of the present block independently of timeline rendering.

### Tasks

- Obtain natural bounds from existing temporal geometry.
- Determine the actual block width.
- Apply viewport constraints.
- Resolve undocked and docked positions.
- Preserve direction conventions.
- Handle narrow viewports and scale geometry safely.
- Expose the resolved bounds for subsequent drawing and hit testing.

### Restrictions

Do not modify the underlying temporal axis.

Do not change selection.

Do not introduce separate persistent docking state.

Do not implement visual styling.

### Required tests

- Natural movement within viewport.
- Left boundary docking.
- Right boundary docking.
- Exact boundary contact.
- Natural undocking.
- Rapid displacement.
- Daily geometry.
- Hourly geometry.
- Right-to-left layout.
- Narrow viewport.
- Invalid geometry handling.

### Completion gate

Geometry is deterministic, independently testable, and does not change the timeline's original time mapping.

---

## SPB-03 — Present block visual treatment

### Objective

Render the highlighted present block using approved concept-board styling.

### Tasks

- Draw the entire present block.
- Preserve existing temporal block content.
- Render at the resolved displayed bounds.
- Preserve existing rail and playhead behavior.
- Establish correct layer ordering.
- Prevent duplicate rendering at the original position while docked.
- Prevent underlying timeline content from interfering with the docked block.
- Preserve readability across supported themes.

### Restrictions

No separate Now label, button, or indicator.

No scene artwork changes.

No new gesture behavior.

No unapproved decorative additions.

### Required verification

- Daily mode at present.
- Daily mode displaced but undocked.
- Daily mode docked left and right.
- Hourly mode at present.
- Hourly mode displaced but undocked.
- Hourly mode docked left and right.
- Existing selection represented correctly.
- No duplicate present block.
- No overlapping or corrupted block content.

### Completion gate

Visual implementation matches the approved board and is supported by installed-device evidence.

---

## SPB-04 — Gesture arbitration and return integration

### Objective

Make the highlighted present block interactive without compromising existing timeline gestures.

### Tasks

- Use the displayed block bounds for hit testing.
- Distinguish completed taps from drags.
- Preserve ordinary timeline scrubbing.
- Preserve existing double-tap precision behavior.
- Reuse the existing return-to-present callback.
- Preserve current timeline precision.
- Prevent duplicate callback invocation.
- Expose an accessible return action.

### Restrictions

Do not introduce duplicate selection ownership.

Do not replace the existing return mechanism.

Do not create an independent navigation state machine.

### Required tests

- Tap undocked present block.
- Tap left-docked block.
- Tap right-docked block.
- Tap when already at present.
- Drag beginning inside the block.
- Drag crossing the block.
- Cancelled gesture.
- Rapid repeated taps.
- Existing double-tap interactions.
- Existing accessible forecast browsing.
- Accessible return-to-present action.
- Return preserves precision.
- Return uses authoritative present instant rather than block boundary.

### Completion gate

All new and existing gesture contracts pass without conflicting selection changes.

---

## SPB-05 — Runtime temporal transitions

### Objective

Maintain correct present-block behavior as time and catalog context change.

### Tasks

- Integrate with existing clock-update and lifecycle mechanisms.
- Transfer hourly identity at hourly boundaries.
- Transfer daily identity at local midnight.
- Handle timeline scale transitions.
- Handle active-location changes.
- Handle catalog generation changes.
- Prevent stale temporal identity or stale hit regions.
- Preserve user selection while exploring away from the present.

### Restrictions

Do not introduce unnecessary high-frequency polling.

Do not independently move the selected instant when the highlighted block changes.

Do not introduce unapproved return animation.

### Required tests

- Hour rollover while undocked.
- Hour rollover while docked.
- Midnight rollover.
- Daylight-saving transitions.
- Daily-to-hourly transition.
- Hourly-to-daily transition.
- Location change.
- Catalog replacement.
- Application background and foreground transitions.
- Clock advancement during a gesture.
- Clock advancement immediately before return activation.

### Completion gate

The present block remains temporally correct throughout supported runtime transitions without regressing selection behavior.

---

## SPB-06 — Integration verification and independent audit

### Objective

Verify the complete feature against the original contract and detect implementation drift.

### Tasks

- Review the original feature contract independently of prior session narratives.
- Trace each requirement to production implementation.
- Trace each requirement to verification evidence.
- Run relevant unit and instrumentation tests.
- Build and install the supported application configuration.
- Exercise the feature on the connected Pixel 3 XL when available.
- Inspect frame performance and gesture responsiveness.
- Verify compatibility with supported scene themes.
- Verify existing timeline behavior.
- Audit new code for duplication, speculative abstraction, dead paths, and unintended behavior.
- Reconcile documentation and implementation.

### Restrictions

Do not hide incomplete requirements.

Do not weaken tests to achieve a passing result.

Do not classify untested behavior as verified.

Do not make unrelated corrective changes.

### Required deliverables

- Completed requirement traceability matrix.
- Regression report.
- Visual acceptance evidence.
- Gesture verification evidence.
- Known limitations.
- Remaining blockers.
- Final implementation audit.

### Completion gate

Every approved requirement is implemented, verified, and traceable.

Any unresolved requirement prevents unconditional feature acceptance.