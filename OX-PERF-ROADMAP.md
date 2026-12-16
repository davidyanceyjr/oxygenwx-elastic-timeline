## Scene rendering performance and capacity workstream

**Purpose:** Prepare Oxygen for increasing numbers of concurrently rendered artwork elements, weather phenomena, illumination, shadows and atmospheric effects without degrading interface responsiveness. Preserve the existing Kotlin/Compose renderer and theme-neutral `:scene-core` boundary.

The owner reports acceptable non-debug device usage with no noticeable UI lag. The OX-LUN.5 debug stress fixture did not pass its frame targets, but that is not proof of a production defect. Establish a comparable non-debug baseline before changing rendering architecture. Subsequent work must be justified by measurements or an explicit capacity objective, not assumed defects.

**Adoption:** Insert this workstream once into `docs/ROADMAP.md` after owner review and workflow compatibility reconciliation. The canonical roadmap is the only live slice-status ledger; this standalone file is the insertion source. OX-PERF.1 is proposed as NEXT; verify there is no other NEXT or ACTIVE slice before adoption. Preserve existing completed entries. Do not assign cycle IDs until intake.

### Execution policy

Use the new root `AGENTS.md` for orchestration. If absent, construct it from the owner-approved AGENTS companion file before slice execution; do not overwrite an existing file without permission. The owner-approved OX-PERF workflow supersedes legacy board-first sequencing. Complete the skills/workflow compatibility task before activating OX-PERF.1.

One slice per cycle, in the order below. Estimate total context consumption at no more than 70%, including review, execution, verification and documentation; retain 30% reserve. Subdivide oversized work before activation with owner approval; use checkpoints rather than widen scope. The agent selects appropriate independent skills; no skill requires a board as input.

The agent designs and reviews the plan, resolves gaps and ambiguity, then obtains explicit owner plan approval (Gate 1). Only then implement and verify. Create behavior and, when applicable, UI artwork documentation boards from the actual implemented outcome; obtain board approval (Gate 2). Prepare the final diff and commit message; obtain commit/publication approval (Gate 3) before committing and pushing. Rejection returns to the corresponding preparation stage. Material scope changes reopen Gate 1; changed implementation documentation reopens Gate 2. Stop after each published slice. Do not start dependent work on incomplete exits.

All slices preserve forecast facts and provenance, selected-time authority, gesture predictability, readability, reduced-motion meaning, existing world compositions and platform support. Non-debug installed builds on the reference Pixel 3 XL are the primary performance acceptance surface. Debug traces may diagnose but are not release results. Numeric limits, measurements and comparison methods belong in the bounded approved plan. Do not add or run automated tests unless authorized. Broad system verification belongs only to authorized TEST slices. Evidence paths below are targets, not existing artifacts. Board targets are pending post-implementation outputs, not plan inputs.

### Installed visual evidence policy

For each slice affecting or verifying visible UI/scene output, the agent specifies the affected capture states in the approved plan and records the actual running application on the connected reference device before implementation changes, then again after installing and verifying the completed slice. Non-debug builds are the primary acceptance surface. Preserve original before/after captures in `.codex/test-artifacts/<cycle-id>/`, with build/source identity, device, theme, selected time, location/catalog and relevant interaction state recorded as applicable. Match conditions where possible; label differences and replay/debug sources honestly. Include matched captures in the post-implementation boards as the primary visual documentation, even when the objective is visual equivalence rather than a visible change. Use diagrams and measured evidence for logic and performance; screenshots alone do not establish frame timing or internal correctness. For nonvisual slices, captures are included only when relevant to the exit; no unrelated UI artwork is required. Missing required device evidence is an explicit acceptance gap, not permission to substitute a mockup. No board is an input or prerequisite for any skill.

### OX-PERF.1 — Establish non-debug rendering baseline — NEXT

**Objective/scope:** Record a reproducible installed baseline for ordinary selected-time interaction and scene drawing. Distinguish UI-thread preparation, rendering, resource loading and memory where observable. Compare relevant OX-96 and OX-LUN.5 evidence without treating debug stress as production acceptance. Establish a small representative future-layer capacity reference if feasible without production changes; otherwise defer that workload to OX-PERF.12. No renderer optimization.

**Depends on:** OX-96, OX-LUN.5.

**Exit:** Actual non-debug measurements establish frame duration, delayed/missed frames, interaction performance and memory on defined workloads. Record device/build, catalog, warm-up, sampling method and observed costs. Define justified comparison criteria and an explicit capacity question for subsequent work; identify diagnostic-only measurements and gaps. No claim that production lag exists unless observed.

**In-scope installed states:** Clear daytime, overcast, supported precipitation, visible Moon, daily and hourly scrubbing.

**Verification:** Run only the approved measurement protocol; record comparable repeat runs and actual traces/results. If the non-debug build cannot expose a trace, use an approved comparable diagnostic path and disclose the limitation.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.1-baseline.md`, traces and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior/evidence board pending at `.codex/concepts/OX-PERF.1-baseline/`. UI artwork board not required; no visible change.

### OX-PERF.2 — Isolate selected-time scene evaluation — PLANNED

**Objective/scope:** Address the measured avoidable cost of selected-time preparation reached through `MainActivity.kt`, `CatalogTimelinePresentation.kt` and `SemanticScenePlan.kt`. Retain exact astronomy and forecast evaluation semantics. Reuse preparation or move bounded expensive work off the UI thread as supported by evidence. Avoid unbounded obsolete requests and publication of mismatched scene/forecast identities. Do not redesign the timeline or scene rendering.

**Depends on:** OX-PERF.1.

**Exit:** The approved preparation change reduces the targeted cost under the comparable workload; scene and forecast readings retain matching selected instant/catalog identity and settle to the last selection after rapid forward/reverse interaction. If the baseline does not justify an implementation, record the evidence and obtain an approved revised exit or disposition before closing; do not manufacture a defect.

**Verification:** Compare selected-time preparation and interaction traces; inspect date-boundary and rapid direction reversal on the installed non-debug app.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.2-evaluation.md`, before/after traces and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior board pending at `.codex/concepts/OX-PERF.2-evaluation/`; UI board if visual output is affected.

### OX-PERF.3 — Separate scene and interface invalidation — PLANNED

**Objective/scope:** Narrow scene and interactive UI state observation in the active catalog presentation path. Demonstrate one independent scene-only invalidation boundary that does not unnecessarily recompose or remeasure unrelated timeline/control content. Do not change timeline gestures, event markers, selector geometry or weather interpretation. Do not restructure every theme.

**Depends on:** OX-PERF.2.

**Exit:** Scoped evidence identifies the invalidation boundary and demonstrates unchanged interactive UI work when only the demonstrated scene state changes, with correct updates when the selected instant actually changes. Daily/hourly navigation, gesture ownership and forecast readability remain intact.

**Verification:** Inspect targeted recomposition/layout work and frame timing; exercise affected production interactions on the reference device.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.3-invalidation.md`, comparison traces and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior board pending at `.codex/concepts/OX-PERF.3-invalidation/`; UI board if visible output is affected.

### OX-PERF.4 — Retain ordered scene composition — PLANNED

**Objective/scope:** Retain reusable ordered scene descriptions and viewport preparation outside the ordinary Urban Park drawing loop using theme-neutral scene-core contracts. Preserve depth order, shared crop and alpha registration. No cloud-specific optimization, painted-surface optimization or new full-screen buffers in this slice.

**Depends on:** OX-PERF.3.

**Exit:** Reusable composition preparation is not recreated on changes outside its actual invalidation keys; recorded preparation/allocation comparison supports the change. Existing plane registration and celestial/cloud occlusion remain equivalent. No unexplained rendering or interaction regression.

**In-scope installed states:** Clear and overcast Urban Park, celestial/cloud overlap.

**Visual objective:** Preserve approved scene appearance and depth.

**Verification:** Compare scoped drawing preparation and allocation measurements; inspect installed equivalent states and direct scrub.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.4-retained-composition.md`, installed comparisons and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.4-retained-composition/`.

### OX-PERF.5 — Retain cloud drawing resources — PLANNED

**Objective/scope:** Optimize Urban Park's existing procedural cloud drawing. Retain reusable geometry, shading or equivalent bounded textures; avoid redundant offscreen wrapped submissions where evidence supports culling. Preserve existing cloud motion, artwork and event mappings. Do not introduce new clouds, weather semantics or lighting.

**Depends on:** OX-PERF.4.

**Exit:** Recorded preparation/allocation or rendering cost is lower for the comparable cloud workload. The existing one-, two- and three-layer mappings, deterministic motion/wrap, transparency, occlusion and upper-40% placement remain intact.

**In-scope installed states:** Partly sunny/cloudy, partly cloudy night, mostly cloudy, overcast and a non-cloudy control.

**Visual objective:** Preserve the approved cloud artwork and celestial depth.

**Verification:** Compare scoped cloud measurements; inspect wrap, forward/reverse scrub and absence of clouds in the control state.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.5-cloud-rendering.md`, installed comparisons and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.5-cloud-rendering/`.

### OX-PERF.6 — Retain projected painted surfaces — PLANNED

**Objective/scope:** Reduce repeated preparation in `ScenePaintedDataSurface` and `ScenePaintedPathSurface`. Use actual displayed content and viewport geometry as invalidation inputs. Demonstrate retained projection/material preparation on the Urban Park wall reader and one unchanged inscription; do not redesign their artwork or migrate unrelated themes. Bound any introduced cache.

**Depends on:** OX-PERF.4.

**Exit:** Unchanged demonstrated surfaces avoid repeated measured preparation while changed displayed values update correctly. Perspective, clipping, pigment, typography and placement remain equivalent. Any retained resource is bounded and has a defined owner.

**In-scope installed states:** Unchanged location during scrub; changed mural weather/time; selected-location change.

**Visual objective:** Preserve painted integration, legibility and scene registration.

**Verification:** Compare surface preparation/allocation evidence; inspect actual before/after captures and affected interactions.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.6-painted-surfaces.md`, installed comparisons and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.6-painted-surfaces/`.

### OX-PERF.7 — Establish bounded scene texture ownership — PLANNED

**Objective/scope:** Inventory decoded allocations for active Urban Park scene resources and define a shared bounded texture ownership/lifetime contract. Demonstrate it on the existing registered artwork plane loading path. Review the lunar and installed-theme caches as precedents, not blanket refactor targets. Do not migrate all renderer caches or change pack formats.

**Depends on:** OX-PERF.6, OX-55, OX-LUN.5.

**Exit:** Demonstrated texture resources have clear owners, retention bounds and release behavior; unchanged plane artwork is not repeatedly decoded during scrubbing. Measured retention remains bounded on focused scene/theme transitions. Existing Moon and installed-theme behavior are preserved; unmeasured concerns remain identified as such.

**Verification:** Record decoded allocation sizes, cache/ownership behavior, peak and retained memory on scoped entry/exit and theme change. Distinguish bitmap estimates from measured process/GPU memory.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.7-texture-ownership.md`, allocation records and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior board pending at `.codex/concepts/OX-PERF.7-texture-ownership/`; UI board if visible output is affected.

### OX-PERF.8 — Support cropped registered scene assets — PLANNED

**Objective/scope:** Add a theme-neutral placement contract for transparent cropped runtime assets registered against the common reference canvas. Demonstrate one existing Urban Park prop or artwork region with original position, scale and depth. Preserve master artwork and common viewport transform. Do not migrate all artwork, create new scene props or alter pack formats.

**Depends on:** OX-PERF.7, OX-99.

**Exit:** The representative cropped asset renders equivalently in its registered position and its decoded allocation is lower than an equivalent full-canvas transparent texture. The contract describes reference canvas, source bounds, anchor/placement and depth without needing one full-canvas texture per prop.

**Visual objective:** Preserve existing artwork, registration and overlap.

**Verification:** Compare source/runtime dimensions, bounds and allocation; inspect installed registration at the reference viewport.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.8-cropped-assets.md`, source/runtime comparison and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.8-cropped-assets/`.

### OX-PERF.9 — Separate decorative animation from forecast time — PLANNED

**Objective/scope:** Establish a bounded animation timing contract independent of authoritative selected time. Demonstrate it using one existing precipitation effect, subject to owner-approved visual behavior. Preserve weather identity and suspend decorative animation when the scene is inactive; respect reduced motion. No new weather events or general animation framework.

**Depends on:** OX-PERF.3, OX-PERF.8.

**Exit:** The demonstrated effect updates without advancing forecast time, regenerating unrelated scene state or invalidating unrelated UI. It suspends/resumes correctly and keeps the selected state authoritative during scrub. Record its measured update cost and approved reduced-motion behavior.

**In-scope installed states:** Representative precipitation with stationary selection, active scrubbing and scene departure/return.

**Visual objective:** Preserve precipitation identity and readable forecast values.

**Verification:** Observe animation/lifecycle, selection continuity and non-debug frame behavior in scoped states.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.9-animation-clock.md`, interaction records and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.9-animation-clock/`.

### OX-PERF.10 — Establish bounded atmospheric composition — PLANNED

**Objective/scope:** Demonstrate a bounded atmospheric pass using one existing or explicitly diagnostic low-frequency atmospheric wash. Compare bounded region and/or reduced-resolution rendering against equivalent native-resolution output. Retain only the method supported by measurement and visual review. Preserve native-resolution interface and detailed artwork. No production lighting, shadows, fog or new weather events.

**Depends on:** OX-PERF.8, OX-PERF.9.

**Exit:** Evidence establishes the selected composition approach, buffer/region bounds, visual equivalence or approved limits, and measured costs. Logical layer identity does not require one full-resolution offscreen buffer per effect. Rejected approaches and any lack of benefit are recorded, not presented as optimization wins.

**Visual objective:** Preserve the representative atmosphere and legibility within approved visual tolerances.

**Verification:** Compare equivalent output, actual render regions/buffers and frame timing on the reference device; record limitations.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.10-atmospheric-composition.md`, comparison captures and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.10-atmospheric-composition/`.

### OX-PERF.11 — Establish adaptive decorative rendering quality — PLANNED

**Objective/scope:** Demonstrate a bounded workload-quality policy using one measured control established in OX-PERF.9 or OX-PERF.10, such as effect update frequency or resolution. Preserve the semantic weather depiction and prioritize interactive UI. Define measured trigger/recovery limits. Do not build a generalized quality framework or modify weather intensity facts. Additional quality controls require separate approval.

**Depends on:** OX-PERF.9, OX-PERF.10.

**Exit:** An approved controlled workload demonstrates stable reduction and recovery without excessive oscillation, loss of weather identity or changed selected-time semantics. Normal operation retains the approved visual quality. If adaptation is not justified by measured pressure, record the result and obtain an approved disposition before closing.

**Verification:** Exercise approved workload and transition conditions in a non-debug-equivalent build; compare interface and scene timing and visual states.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.11-adaptive-quality.md`, quality transition records and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.11-adaptive-quality/`.

### OX-PERF.12 — TEST: Integrated scene rendering capacity — PLANNED

**Objective/scope:** Measure integrated capacity of the optimized existing renderer under normal production usage and a bounded synthetic workload representative of future transparent artwork, lighting, shadow and atmosphere layers. Define texture dimensions, alpha/coverage, blending, effect frequency and stress duration before execution. Keep synthetic workload separate from production weather semantics. No new production effects or unrelated optimization.

**Depends on:** OX-PERF.1, OX-PERF.2, OX-PERF.3, OX-PERF.4, OX-PERF.5, OX-PERF.6, OX-PERF.7, OX-PERF.8, OX-PERF.9, OX-PERF.10, OX-PERF.11.

**Exit:** Comparable non-debug or explicitly labeled production-equivalent measurements establish supported concurrent workload, frame/missed-frame limits, interaction behavior, memory stability and sustained operation against approved thresholds. Record the measured capacity envelope and any failures or unmeasured future effects; no claim of unlimited capacity or acceptance for unimplemented effects. If requirements cannot be met, record a blocker and approved next action rather than mark DONE.

**In-scope installed states:** Clear/cloudy day/night, supported precipitation, maximum existing cloud composition, representative additional layer workload, direct scrub and hourly/daily transitions.

**Verification:** Run the approved integrated protocol, record actual frame timing, memory and sustained-operation observations, with pass/fail/not-run outcomes. Split independent test workloads before activation if the context estimate exceeds the ceiling. No broader system matrix unless authorized.

**Evidence:** Planned `.codex/test-artifacts/<cycle-id>/OX-PERF.12-integrated-capacity.md`, traces, results, installed captures and `.codex/history/<cycle-id>.md`.

**Slice board(s):** Post-implementation behavior and UI artwork boards pending at `.codex/concepts/OX-PERF.12-integrated-capacity/`.

### Workstream completion and exclusions

Establish a measured rendering foundation and resource envelope for future scene work. Compare new weather, lighting and atmospheric work against the accepted reference protocol as those features are introduced. Production solar/lunar illumination, directional shadows, artificial fixture lights, advanced fog/precipitation, wind-driven props and radar remain separately scoped. Do not introduce OpenGL ES, Vulkan or a game engine under this workstream. Reconsider the backend only if measured constraints justify an independently approved change.
