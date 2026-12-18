# Oxygen Scene Engine — Lighting and Shadow Replacement Roadmap

**Workstream:** OX-LS — Environmental Lighting and Shadows  
**Status:** DRAFT / PROPOSED / NOT ADOPTED  
**Repository:** https://github.com/davidyanceyjr/oxygenwx-elastic-timeline  
**Source baseline:** `main` at `777444d4635e639e19fa57e7d3c38413810389dd` (2026-12-16; OX-LUN.10)  
**Proposed workflow profile:** `three_gate`, schema version 2  
**Execution:** Seven sequential, single-slice cycles; maximum 70% available context per slice.  
**Primary production proof:** Urban Park.

## 1. Objective and adoption boundary

Replace Urban Park's existing environmental lighting and primitive shadow treatments with a reusable, selected-time, asset-driven light and shadow compositor. Follow the separation of authored artwork, environmental state, geometry, deterministic pixel manipulation and bounded resource ownership established by the production lunar subsystem.

The intended product has one logical light pass and one logical shadow pass. Each pass may resolve multiple source masks, depth groups, receiving surfaces and lights. Neither is required to be a single full-screen PNG or a full-screen offscreen bitmap. A fixed shadow PNG alone cannot express the movement of multiple independent light sources.

This is a proposed workstream for owner-reviewed adoption into `docs/ROADMAP.md`, not an active plan, an approved specification amendment, a new workflow, or authorization to implement, test, commit or push. Preserve existing roadmap entries, historical approvals, completed lunar work and unrelated local changes. On the reviewed baseline, `.codex/current.md` is `IDLE`, no roadmap leaf heading is `NEXT` or `ACTIVE`, and the proposed OX-LS IDs are unused. Recheck those facts on the Linux development checkout before adoption. Do not assign a chronological cycle ID until planning the selected slice.

Use the current `AGENTS.md`, `docs/ROADMAP_SPECIFICATION.md`, adopted product specifications and relevant current cycle records as authorities. Older board-first proposals do not override the current three-gate workflow. If a controlling specification conflicts with this proposal, record the conflict and obtain an owner decision before changing it.

**Scope decision proposed for review:** Urban Park is the production migration target for this seven-slice workstream. Shared operations must be theme-independent. First City, Open Landscape and Living Urban Park retain their existing lighting and rendering behavior; a production migration of those worlds or complete scene-pack support is not included. Do not describe this workstream as a completed migration of every world.

## 2. Starting architecture and reference contracts

The lunar implementation is the reference for architecture, not a mandate to use full-screen CPU rasterization. Preserve the existing lunar masters, phase geometry, source alpha, phase renderer, cache ownership, path, apparent size, visibility, daytime opacity, local sky glow and cloud ordering unless a later owner-approved slice explicitly changes a contribution.

| Existing seam | Proposed use |
| --- | --- |
| `SemanticScenePlan` / `SceneReading` | Authoritative selected instant, weather evidence, solar and lunar facts |
| `SceneWeatherDecision` | Shared weather interpretation; no independent weather inference in rendering |
| `SolarPosition`, `LunarPosition` | Existing astronomical source direction; do not recalculate in the renderer |
| `SelectedTimeLightingProjection` | Existing six-mode sky/ambient intent and unavailable-state behavior; reconcile rather than silently replace thresholds |
| `LunarPhaseCpuRasterizer` / `LunarPhaseBitmapRenderer` | Neutral asset + deterministic illumination + bounded cache precedent |
| `ScenePlaneStack` / `SceneDescription` / `drawScene` | Shared registration, depth ordering and rendering execution |
| `CatalogUrbanParkScene` / `UrbanParkComposition` | Bounded production integration point |
| `AtmosphericScene.kt` | Existing Park gradient overlays, ambient falloff and local sky effects to inventory and migrate selectively |

### Proposed data flow

```text
Canonical weather catalog + selected Instant + location
                    |
           SemanticScenePlan / SceneReading
                    |
            Shared weather decisions
                    |
        Shared environmental lighting state
                    |
       +------------+----------------+
       |                             |
Theme-authored neutral PNGs     Theme-authored geometry
and supplemental masks         anchors, receivers, emitters
       |                             |
       +------------+----------------+
                    |
       Resolve illumination and occlusion
       by source, surface and scene depth
                    |
         Shared plate manipulation / draw operations
                    |
         Existing ordered scene compositor
                    |
               Rendered Urban Park
```

Application presentation owns weather, astronomy and selected-time decisions. Themes own authored appearance and geometry, not independent weather rules. `scene-core` owns reusable draw operations and must not depend on the app, particular weather providers, Urban Park resources, or First City composition types. Interfaces and file names proposed here are conceptual unless already present in the repository. Prefer small changes to existing seams; avoid a new all-purpose DSL or a wholesale rewrite of `AtmosphericScene.kt`.

### Cross-slice product invariants

- Preserve the authoritative selected `Instant`, location, timezone, existing weather evidence/provenance, source-supported facts, missing versus zero, and existing solar/lunar event and visibility contracts. Never invent a measured lux value, a forecast shadow, cloud opacity measurement, or astronomical event. Lighting coefficients are illustrative visual parameters.
- The existing six lighting modes and their selected-time transitions are preserved unless an explicit owner-approved decision changes them. No assumed 06:00/18:00 solar geometry. Where a source is unavailable, omit unsupported directional contributions and use the existing documented neutral/unavailable fallback; do not turn missing cloud cover into clear sky or missing lunar phase into a full Moon.
- Keep the current camera, composition, horizon, timeline behavior, data surfaces, text accessibility, location switching and weather-symbol semantics. Painted readouts must remain readable; they are not new light sources. Do not introduce extra fixed UI.
- Reuse current environment assets wherever possible. Supplemental PNG masks must share the applicable source coordinate system, alignment and alpha convention. Cropped sprites may use declared anchors and sizes. Do not rescale or re-author all existing base plates to impose a new aspect ratio. Record actual dimensions, alpha and registration at intake.
- Adopt one explicit mask convention for new artwork: PNG alpha represents spatial coverage; grayscale RGB is neutral intensity or transmittance only for a declared mask role. Define role-specific interpretation, premultiplied-alpha handling and blend/color-space behavior in the implementation plan. No accidental alpha changes or visible rectangular halos on transparent areas.
- Preserve existing physical depth and celestial/cloud occlusion. Surface grading must apply only to the intended receiving surface; distinguish intentional atmosphere-wide sky effects from isolated plate operations.
- Light and shadow contributions are source-aware: a cast shadow attenuates the direct light that creates it, not unrelated lamps, ambient illumination or UI. Ambient/contact occlusion is a separate bounded term. Compose operations must preserve source alpha and occlusion. The exact blend equation and implementation are Gate 1 decisions, not a mandate to reproduce physically based rendering.
- Move each migrated contribution onto the new path once. Do not stack old and new equivalents to achieve brightness. Keep unmigrated behavior intact until its replacement is accepted. Remove superseded Park-only operations as each slice permits; retain implementations still used by other worlds.
- No full-resolution CPU per-pixel redraw on every timeline movement. Avoid unbounded bitmap allocations or caches and unnecessary offscreen buffers. Reuse existing cache/resource facilities when suitable; measure on the connected device. The Moon's small-bitmap CPU approach is not proof that full-scene CPU processing is viable.
- No cloud art, Sun sprite replacement, precipitation mechanics, wind mechanics, seasonal artwork, weather-provider changes, scene-pack schema expansion, or generalized 3D renderer in this workstream. Existing atmospheric renderers remain in place except for narrowly scoped lighting integration. Do not introduce AGSL or a new minimum Android API requirement without a separately reviewed compatibility decision.

## 3. Sequential execution and context budget

| Order | Slice | Single bounded outcome | Planning target* |
| --- | --- | --- | ---: |
| 1 | OX-LS.1 | Shared environmental lighting state | 40% |
| 2 | OX-LS.2 | Alpha-isolated PNG plate illumination | 55% |
| 3 | OX-LS.3 | Directional solar illumination | 55% |
| 4 | OX-LS.4 | Directional lunar illumination | 45% |
| 5 | OX-LS.5 | Artificial light emitters | 55% |
| 6 | OX-LS.6 | Source-aware environmental shadows | 60% |
| 7 | OX-LS.7 | Production integration, legacy retirement and scoped acceptance | 60% |

*These are conservative planning targets, not token measurements or guarantees. The executing agent must estimate the actual context footprint of the bounded plan and its required read set before Gate 1 approval. Account for instructions, conversation/checkpoint, source ranges, artwork/evidence inspection, tool output, implementation and verification. Use available context metrics if exposed; otherwise report a labeled estimate and its assumptions. Do not treat source line counts as measured token usage.*

Each slice has a hard ceiling of 70% available context; reserve the remaining 30% for corrections, review and unexpected evidence. Use task-scoped reads, not the entire roadmap, all skills or the complete 2,754-line atmospheric renderer on each turn. Keep a compact dependency handoff with exact paths, signatures, decisions, evidence and next action. Checkpoint and resume the same slice before the ceiling is reached. If the approved objective cannot fit within the ceiling even with scoped reads and same-scope checkpoints, stop at the appropriate gate and obtain an owner decision on scope or sequencing. Do not create an eighth slice or silently combine, split or expand the seven entries. Return to this workstream for reconciliation if the seven-slice boundary proves inadequate.

One slice, one independently allocated cycle, one verified exit. Do not activate a dependent slice automatically. The owner selects the next eligible slice after the preceding publication is verified.

## 4. Proposed canonical roadmap leaves

### OX-LS.1 — Resolve shared environmental lighting state — PLANNED

**Objective/scope:** Establish a pure selected-time lighting state from the existing authoritative `SceneReading` and shared weather decision. Represent ambient light, Sun direction/availability, Moon direction/availability, lunar illuminated fraction, and cloud attenuation input as distinct typed values. Preserve the existing six selected-time lighting modes, their documented interpolation, and established unavailable-state behavior. Use one explicit visual light-intensity convention and distinguish a supported zero from missing evidence. Retain compatibility for current theme renderers; do not change their pixels in this slice.

**Depends on:** OX-04, OX-131, OX-134, OX-LUN.10 (DONE on reviewed baseline).

**Implementation boundary:** Introduce only the pure presentation model and the minimal adapter needed to resolve it from existing inputs. Do not add provider fields, astronomy models, drawing code, PNG assets, cache infrastructure or a new theme registry. The shared state must not depend on `FirstCityComposition` or a particular theme. Theme-local emissive fixtures remain out of scope. Derive light direction from the existing calculated angles rather than the on-screen cue position. Record the legacy Park lighting contribution inventory and identify which later slice owns each replacement.

**Repo anchors:** `SemanticScenePlan.kt` (`SceneReading`); `SceneWeatherDecision.kt`; `SelectedTimeLighting.kt`; `SolarPosition.kt`; `LunarPosition.kt`; `FirstCityTheme.kt` (only the lighting adapter seam).

**Exit:** For the same selected reading, the resolved state is deterministic, preserves the selected instant and weather evidence, and returns finite, bounded visual values. Representative dawn, daylight, dusk and night readings produce the existing mode intent; an absent solar event, absent lunar state and unsupported cloud cover do not become fabricated directional lights or clear sky. Existing Park and other world rendering paths remain visually unchanged. The inventory maps each existing Park lighting contribution to a single future owner or explicit retained operation.

**Verification:** Proposed focused source-derived decision cases for all six modes, horizon eligibility, supported zero versus missing inputs, and repeat evaluation of the same state. Use existing fixtures/records. Automated test creation or execution requires explicit Gate 1 authorization. No installed visual matrix is required for an explicitly nonvisual change; any observed visible change must be resolved or approved before closeout.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/README.md`, lighting-state contract/inventory and source-derived case results; `.codex/history/<cycle-id>.md` and archived plan `.codex/history/plans/<cycle-id>.md`. Resolve exact paths at cycle planning.

**Slice board(s):** Behavior board pending, proposed `.codex/concepts/OX-LS.1-lighting-state/`; depict input evidence, eligibility, state outputs and preserved rendering. UI artwork board not applicable if no visual change is confirmed. Generate actual Gate 2 documentation after execution.

**Context target:** 40%. Read only the typed reading, weather and astronomy fields, lighting projection and current adapter. Hand off the accepted state contract, unavailable-state decisions and legacy contribution inventory to OX-LS.2.

### OX-LS.2 — Isolate illumination to neutral PNG scene plates — PLANNED

**Objective/scope:** Establish the common photo-manipulation draw operation for registered environmental PNG plates. Apply the ambient/grade contribution to each intended Park base, middle-ground and foreground image in isolation, preserving the source alpha and the existing `ScenePlaneStack` transform. Replace the corresponding unmasked `drawUrbanParkPlaneLighting()` rectangular overlays with the isolated path. Keep intentional sky gradients and non-migrated scene-wide effects unchanged except as required to avoid double-applying the migrated contribution.

**Depends on:** OX-LS.1, OX-114, OX-115.

**Implementation boundary:** Add only the minimal reusable plate grading/mask operation to `scene-core`, with theme-independent inputs (bitmap, transform, grade/mask parameters). Retain the existing three-plane model and current asset identities. Decide the color/alpha convention, masking/blend equations and compatible Compose implementation in the bounded plan. Use a small synthetic transparency reference and existing Park PNGs to establish alpha correctness. No directional light, new cast shadows, fixture emitters, mass asset replacement, new graphics API minimum or full-scene CPU rasterizer.

**Repo anchors:** `scene-core/.../ScenePlaneStack.kt`, `SceneDescription.kt`; `AtmosphericScene.kt` (Park image-plane branches and `drawUrbanParkPlaneLighting`); existing `urban_park_background.png`, `urban_park_middleground.png`, `urban_park_foreground_matte.png` resources.

**Exit:** The same shared viewport transform registers all three planes before and after treatment. Transparent pixels do not tint or obscure previously drawn celestial/atmospheric content. An identity grade preserves original artwork; a nonidentity grade changes only eligible pixels. Installed Park clear midday and night frames plus one twilight frame show controlled grading without rectangular tint seams, halos, duplicate grading or layout drift. Existing painted readouts remain legible. Other worlds retain their prior path. Record actual asset dimensions, alpha convention and any required bounded intermediate buffer.

**Verification:** Proposed synthetic alpha/identity checks and installed before/after captures of matching forecast states; manually scrub a short daylight-to-twilight segment. Focused automated checks only if authorized. Compare capture geometry and record device/build details, actual intermediate allocation estimate and limitations.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` containing original installed captures, metadata, alpha/registration reference and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.2-isolated-plate-lighting/`; document source alpha, receiving-surface isolation, before/after and representative modes at Gate 2.

**Context target:** 55%. Read the existing plane core, Park draw branches and only the ambient input contract from OX-LS.1. Hand off the reusable operation, blend/mask convention and retained legacy effects.

### OX-LS.3 — Apply directional solar illumination to Park surfaces — PLANNED

**Objective/scope:** Use the existing solar azimuth, geometric elevation, selected-time lighting mode and supported cloud input to illuminate authored Park surfaces directionally. Establish the theme-owned scene-facing projection and a bounded neutral PNG surface-response mask set. Warmth, intensity and direction should follow the selected solar state. This slice supplies direct-light response only; it does not yet cast moving object shadows.

**Depends on:** OX-LS.2.

**Implementation boundary:** Implement one shared directional illumination operation, consuming source direction and an authored surface response. Prove it on two bounded Park receiving surfaces: the walkway/ground and one wall or structure face. Author only the required registered masks or equivalent minimal directional response data for those surfaces; use existing artwork rather than repainting the world. Select a simple directional mask/normal representation and a documented artistic camera convention at Gate 1. Do not infer 3D geometry from an arbitrary PNG. Cloud attenuation is a documented visual mapping for supplied cover, not measured irradiance; preserve missing-input policy. Existing Sun disk, path, size, sky underlay, cloud rendering and astronomy remain unchanged. No cast shadows, lunar ground illumination or lamp effects.

**Repo anchors:** OX-LS.1 state contract; OX-LS.2 isolated plate operation; `SolarPosition.kt`/`SolarPathProjection`; `FirstCityTheme.kt` (existing cue contracts); `AtmosphericScene.kt` (Park physical plane branches); the selected mask assets and their geometry metadata.

**Exit:** Matching installed clear morning, midday and evening frames demonstrate directional changes on the two selected surfaces without changing the world geometry or moving the Sun cue. A cloudy daylight frame reduces the directional component relative to a comparable clear state. At night, or with unavailable/ineligible solar direction, direct solar surface illumination is absent under the accepted contract. No illumination leaks outside the receiving masks and no migrated legacy contribution is applied twice. Scrubbing produces stable, continuous visual changes for continuously changing inputs.

**Verification:** Proposed source-derived direction/attenuation cases and focused installed before/after captures of the listed states. Confirm the supplied selected-time and cloud evidence for each capture; use matched fixtures when available. Record mask dimensions, hashes and anchors; authorize any automated checks separately.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` with source/derived masks or references, registration inspection, before/after frames, selected-state metadata and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.3-directional-sunlight/`; document surface orientation, direction mapping, masks, cloudy attenuation and installed daylight results.

**Context target:** 55%. Read only the accepted lighting state/plate operation, solar projection, two target surface declarations and Park integration ranges. Hand off the direction convention, reusable operation, mask geometry and solar contribution ownership.

### OX-LS.4 — Apply directional moonlight to Park surfaces — PLANNED

**Objective/scope:** Reuse the directional illumination operation and receiving masks proven in OX-LS.3 to add restrained reflected moonlight to Park physical surfaces. The contribution shall follow the calculated lunar direction, illuminated fraction, geometric elevation and supported cloud attenuation, while preserving the completed OX-LUN.10 local night-sky treatment and the existing lunar phase renderer.

**Depends on:** OX-LS.3, OX-LUN.10.

**Implementation boundary:** Add the lunar direct-light input/grade mapping and minimal Park surface connection. Reuse the same surfaces and masks; do not author another environment or independent lunar geometry. Keep the existing Moon sprite, masters, phase geometry, dark-side treatment, cache, apparent size, local sky fill and cloud ordering unchanged. Separate local sky glow from ground/structure illumination so the same contribution is not counted twice. Apply physical-surface moonlight only during the accepted night-eligible state, with continuous intensity variation and a documented low/new-Moon behavior. No cast shadows, lamp effects, sky overhaul or new astronomy.

**Repo anchors:** OX-LS.1/3 contracts; `LunarPosition.kt`; `UrbanParkLunarOpacity.kt`; `AtmosphericScene.kt` (`drawUrbanParkMoonlightAmbient`, `urbanParkMoonlightStrength`, Moon and physical-plane draws). Read the lunar phase renderer only if a regression requires it; it is not an intended change target.

**Exit:** Installed comparable clear-night states show stronger surface moonlight for a high, bright Moon than for a low or weakly illuminated Moon. New/near-new, below-horizon and daytime states receive no unsupported added surface contribution; cloudy night attenuates it according to the accepted mapping. Preserve the existing OX-LUN.10 Moon contrast, terminator, local glow and cloud occlusion. Night remains visibly night; the Moon does not simulate daylight or produce a broad additive sky wash.

**Verification:** Proposed focused lunar strength/direction boundary cases and installed bright-Moon, weak-Moon, cloudy and daylight/below-horizon evidence. Reuse the existing lunar debug fixture where it carries valid lighting facts; do not treat a synthetic phase-only background as proof of night lighting. No repeat of the full eight-phase matrix unless an approved regression investigation requires it. Tests only if explicitly authorized.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` containing matched captures, lunar/solar/cloud state metadata, comparisons to relevant OX-LUN.10 evidence and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.4-directional-moonlight/`; show eligibility, relative intensity, retained local sky effect and physical-surface result.

**Context target:** 45%. Read the two previous contracts, current lunar state fields and Park lunar/physical rendering excerpts. Hand off the accepted natural-light sources and intensity boundaries for artificial light and shadow integration.

### OX-LS.5 — Compose independently controlled artificial light emitters — PLANNED

**Objective/scope:** Add theme-declared artificial illumination to the Park's existing lamppost and one representative wall-mounted fixture type, if present in the active artwork. Model the unlit fixture, emissive bulb/glass region, local glow and receiving-surface light pool as separate visual inputs. Permit multiple instances of the same fixture type through declared anchors without introducing per-fixture renderer code. Use a documented selected-time on/off or continuous fade policy derived from the existing lighting modes, not from invented weather measurements.

**Depends on:** OX-LS.4.

**Implementation boundary:** Implement a reusable point/local emitter draw operation and the minimal Park declarations and supplemental PNG masks needed for those fixture types. Preserve transparent glass outside the emitting region and the existing fixture silhouettes. If a fixture is baked into a base PNG, use aligned overlay/receiver masks instead of extracting and rebuilding all artwork; if the actual source has no wall fixture or requires major re-authoring, resolve that at Gate 1 rather than expanding scope. Make one lamp glow and one local receiving pool independently controllable. Preserve natural illumination and sky treatments. Do not implement fixture-generated cast shadows yet; do not add user-facing controls, generalized lighting schedules, reflections, or a new asset pack format.

**Repo anchors:** OX-LS.2/3/4 operations and state; current Park foreground/middle-ground PNGs and geometry; `UrbanParkComposition.kt`; Park physical-plane draw branches in `AtmosphericScene.kt`. Use existing artwork specifications and owner-approved asset sources where applicable.

**Exit:** Installed matching daytime, twilight and night Park captures demonstrate unlit fixtures in daylight and localized, plausible warm illumination when eligible. The emitting region and pool align to the fixture across the shared viewport transform. Switching an emitter's resolved state in a fixture/debug proof changes only its contribution, not the Sun, Moon, other lights or weather facts. The light does not leak through occluding artwork or alter unrelated readable data surfaces. No whole-scene brightness wash is introduced.

**Verification:** Proposed focused emitter eligibility, anchor/alpha and isolation checks; installed before/after states and short transition scrub. Record source/derived artwork hashes and dimensions. Any new debug fixture is minimal, isolated from release behavior and part of the approved plan. Automated tests require explicit authorization.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` with unlit/lit comparison, mask and anchor reference, installed captures, metadata and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.5-artificial-emitters/`; show fixture states, local glow, receiving surfaces and depth order.

**Context target:** 55%. Read only the plate/emitter contracts, target fixture artwork and Park integration paths. Hand off source IDs, anchors, receiver references and per-emitter contribution rules.

### OX-LS.6 — Compose source-aware environmental shadows — PLANNED

**Objective/scope:** Add one common logical shadow system for directional natural sources and local artificial emitters, using neutral authored occluder masks and bounded receiving-surface geometry. Produce a minimal production proof of moving solar shadows, restrained eligible lunar shadows, local lamp occlusion and static contact shadowing without baking environmental shadows into the base art. Integrate the shadow response with the light contributions already delivered in OX-LS.3–5.

**Depends on:** OX-LS.5.

**Implementation boundary:** Limit the first proof to one planar receiving surface (Park walkway/ground) and at most two simple existing casters (lamppost and one wall/structure silhouette). Reuse declared anchors and masks where possible. Resolve direct-shadow direction/length/softness from the corresponding light source and authored geometry; constrain horizon-length singularities and receiver bounds. Use the same small shared projection/mask operation for natural sources. For the point emitter, demonstrate bounded local occlusion on the selected receiver; do not model arbitrary multi-bounce shadows or a full scene ray tracer. Contact occlusion remains a distinct, modest, persistent term. A shadow must attenuate the associated direct source before final composition; a solar shadow must not extinguish an unrelated lamp or all ambient light. Do not implement arbitrary receiving geometry, terrain simulation, reflections, seasonal occlusion or every Park object in this slice. Record unmodeled casters rather than claiming complete physical shadow coverage.

**Repo anchors:** OX-LS.3 directional source/receiver contract, OX-LS.4 lunar strength, OX-LS.5 emitter anchors; shared plate operations; `ScenePlaneStack.kt`; Park plane order and selected caster artwork. No changes to the lunar phase rasterizer or celestial positions.

**Exit:** Installed clear morning, midday and evening frames show caster shadows attached to their anchors, moving away from the resolved solar direction, with bounded length and plausible softness. Cloud attenuation weakens direct-shadow contrast without creating new weather facts. An eligible bright-Moon night may show restrained natural shadows; a low/absent/unsupported Moon does not produce a strong shadow. Lamp occlusion is localized and other light sources remain independently visible. Contact shadows remain stable. No shadow spills outside the receiving surface or overlays sky, celestial objects or unrelated readouts. Repeated evaluation of the same state yields the same projected geometry. Explicitly identify the two-caster coverage limit in the closeout.

**Verification:** Proposed source/receiver geometry and near-horizon finite-bound checks, a source-isolation comparison, and focused installed before/after captures covering daylight movement and representative night/overcast states. Reuse current fixtures where suitable. Do not add a comprehensive shadow engine test suite without explicit authorization. If the bounded natural/artificial proof exceeds the context ceiling, stop for owner reconciliation; do not silently add another implementation slice.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` with caster/receiver geometry diagram, mask references, directional comparison, source-isolation evidence, installed captures and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.6-source-aware-shadows/`; document source-specific occlusion, receiver clipping, contact shadows, and observed sun/moon/lamp cases.

**Context target:** 60%. Read only accepted light contracts, the target ground/caster geometry and common composition operations. If needed, use same-scope checkpoints for geometry versus integration. Hand off the shadow convention, known limitations and active legacy-contribution inventory.

### OX-LS.7 — Integrate production lighting and retire superseded Park treatments — PLANNED

**Objective/scope:** Establish one authoritative Urban Park lighting/shadow composition path across the existing selected-time scene, remove only obsolete Park lighting operations now replaced by accepted OX-LS.1–6 functionality, and perform a bounded installed integration acceptance. Preserve explicitly retained sky/celestial effects, weather rendering and non-Park paths. Verify that the common rendering API is independent of theme-specific resource IDs or app weather types.

**Depends on:** OX-LS.6 (and accepted, published exits of OX-LS.1–5).

**Implementation boundary:** Use the contribution inventory from OX-LS.1 and its incremental handoffs to identify remaining duplicate Park gradients, falloff or legacy branches. Replace the old scene-wide darkness contribution only where the new ambient/surface treatment provides its accepted role; preserve intentional atmosphere-wide effects and OX-LUN.10 local sky illumination. Confirm the final ordering of background, sky, celestial objects, cloud occlusion, physical planes, source-aware shadows/light, precipitation and painted surfaces. Do not globally delete a helper still used by another world. Prove common draw operations with a small theme-neutral fixture or existing reusable path, not a second full production theme migration. No broad code cleanup, feature expansion, new renderer backend, packaging changes, all-device matrix or unrelated performance optimization. Any missing foundational capability that would expand this slice returns to owner review instead of being implemented here.

**Repo anchors:** Prior approved OX-LS contracts and evidence; `UrbanParkComposition.kt`; `AtmosphericScene.kt` (Park draw order and legacy light/falloff call sites); `scene-core` common rendering API; `CatalogTimeLabScreen.kt` only at the active-world call site; relevant existing test/evidence records.

**Exit:** Urban Park uses the new accepted light/shadow path in the installed active-catalog scene. The contribution inventory has no unresolved duplicate Park treatments; any retained sky/ambient effect has a documented reason and owner-approved scope. Matched representative clear day, cloudy day, twilight, bright-Moon night and dark night captures demonstrate coherent grading, shadowing and fixture illumination with preserved celestial/cloud order, precipitation and readable data surfaces. Include one affected short timeline scrub and one location/world switch to confirm selected-time authority and absence of stale lighting. First City and other retained paths are unchanged at their relevant seams; perform a representative First City smoke capture if authorized and applicable. Record a repeatable device-local comparison of frame timing and retained/allocated memory before/after, with build/device/fixture conditions and owner-agreed thresholds set in Gate 1. A regression beyond the approved threshold, missing required evidence or an unresolved duplicated contribution prevents closure absent explicit scope/evidence disposition. No claim of full-device performance certification or complete lighting migration of every world.

**Verification:** Proposed focused integration checks only: authorized debug build/install, installed state matrix above, short scrub, location/world switch and a repeatable local frame/memory measurement using existing tools or a narrowly approved measurement seam. Record the actual commands and pass/fail/not-run outcomes. Automated tests only with explicit owner authorization. Broader TalkBack, RTL, device/API compatibility or release test matrices are separate future TEST work, not implicit additions to this slice.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` with final matched installed frames, capture metadata, contribution retirement inventory, common API boundary proof, performance measurements/limitations and `README.md`; `.codex/history/<cycle-id>.md` and archived plan. Provide a compact workstream outcome summary referencing the seven published slice records, without duplicating their documentation.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.7-production-lighting-integration/`; document actual final render flow, migration disposition, installed comparison and scoped performance evidence.

**Context target:** 60%. Start from compact accepted handoffs and a targeted call-site audit. Avoid reopening full historical plans or expanding into a second theme. If integration reveals work beyond the seven-slice contract, report it for owner reconciliation.

## 5. Shared workflow, verification and evidence conventions

Use the current repository workflow without inventing additional approval gates or making skills depend on each other. The agent owns orchestration; repository-local skills are independently callable operations chosen for the assigned objective. Do not change `AGENTS.md`, skills or the workflow tracker merely to execute this workstream.

1. **Gate 1 — Plan:** Select the authorized eligible leaf, verify dependencies, allocate its independent cycle ID, inspect only the relevant sources and evidence, estimate context utilization, and prepare the bounded plan. Record proposed behavior, scope/exclusions, affected files, acceptance, risks, open decisions and authorized verification. Obtain explicit owner approval bound to the plan fingerprint before activation or implementation. Board artwork is not a Gate 1 prerequisite under the three-gate profile.
2. **Execute:** Implement only the approved change. Capture applicable pre-implementation evidence from the actual installed product before changing that behavior. Build/install and capture post-implementation evidence under the approved plan. Use the same selected instant/location/catalog and comparable viewport where possible; disclose any mismatch. Preserve raw screenshots separately from review boards. A fixture can demonstrate a selected synthetic state, but must carry the relevant supported lighting inputs and be labeled accordingly.
3. **Gate 2 — Documentation:** Produce the objective-specific behavior board and, for visual changes, UI artwork board from actual implementation and evidence. Follow the repository's existing Graphviz/render and shared X display review conventions. Include actual command outcomes, limitations and owner decisions. Obtain owner approval of the complete package/fingerprints. Do not substitute mockups or inferred visuals for required installed evidence. A required capture that cannot be obtained is NOT RUN, not a pass; resolve it through the owner under existing rules.
4. **Gate 3 — Publication:** Prepare the exact candidate change set, commit message with required trailers, remote and branch. Obtain explicit approval of that candidate before commit/push. Verify the actual commit and remote branch. A pending/failed publication blocks dependent work. Only then close the verified exit and leave the next slice for explicit owner selection.

Use existing `python scripts/dev.py workflow` and applicable `--publication-check --cycle <cycle-id>` commands at repository-defined stages. Use `git diff --check`, scoped build/install/capture commands and `adb devices -l` where authorized/applicable. The previously used Pixel serial was `8AKY0M32X`; verify current connection and do not assume device availability. Exact commands, source read ranges, artifact paths and test authorization belong in each bounded plan. No automated test is authorized by this roadmap alone.

## 6. Workstream completion and exclusions

The workstream is complete when all seven leaf exits and required publication gates are satisfied, Urban Park has a single authoritative environmental lighting/shadow path with no unintended duplicate legacy contributions, and the shared draw operations have a proven theme-independent interface. The installed product demonstrates natural and artificial light, alpha-isolated grading and bounded directional/contact shadows driven by the existing selected-time weather and astronomy.

This is an intentional first production implementation, not photorealistic light transport or complete shadow coverage of every object. Supplemental PNG artwork and metadata are implementation inputs to be reviewed within the relevant slice, not assets already delivered by this roadmap. The following remain outside this workstream: all-world migration, full scene-pack portability, broad weather-effects replacement, seasonal/surface-state artwork, universal normal/depth-map authoring, arbitrary 3D occlusion, reflection/wetness simulation and comprehensive device certification. Any such follow-up requires explicit owner selection and a new bounded roadmap assessment.

## 7. Suggested owner intake to Codex

The following is a proposed request, not a recorded approval:

> Review `Oxygen_Lighting_and_Shadow_Replacement_Roadmap.md` against current repository authorities and workflow state. Adopt the seven OX-LS leaves into `docs/ROADMAP.md` after resolving any conflicts with the owner. Select OX-LS.1 as the first eligible slice once adoption and dependencies are confirmed. Prepare its bounded Gate 1 plan with a task-scoped read set and a maximum 70% context budget. Do not implement, run automated tests, commit, push, or activate a subsequent slice without the applicable explicit owner authorization. Use the existing three-gate workflow and repository skills without modifying their responsibilities.

## 8. Reference source paths (read selectively)

- `AGENTS.md`
- `docs/ROADMAP_SPECIFICATION.md`
- `docs/ROADMAP.md` — only the relevant completed dependencies and OX-LS entries
- `docs/UI_DEVELOPMENT_WORKFLOW.md`
- `MOON_ASSET_ILLUMINATION_FUTURE_SLICE_PLAN.md` and OX-LUN.10 history/evidence
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/` — only files named by the current slice
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` — only relevant functions and call sites
- `app/src/main/java/com/oxygen/weather/timeline/ui/LunarPhaseBitmapRenderer.kt` and `LunarPhaseCpuRasterizer.kt` — reference, not change targets
- `scene-core/src/main/java/com/oxygen/weather/scenecore/SceneDescription.kt`
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt`
- `app/src/main/res/drawable-nodpi/` — only current referenced Park assets and approved supplemental masks

**Review limitations:** This roadmap is based on a read-only repository source review at the stated commit. No local Linux checkout, connected device, actual mask artwork, runtime measurements or automated tests were inspected/executed for this roadmap. Exact surface geometry, fixture artwork availability, acceptable visual intensity and device-performance thresholds must be resolved within the appropriate bounded plan. No repository changes, cycle allocation or approvals were performed by the author.
