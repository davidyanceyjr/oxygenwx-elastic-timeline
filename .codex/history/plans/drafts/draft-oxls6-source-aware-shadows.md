# Draft plan — OX-LS.6: Compose source-aware environmental shadows

**Status:** Draft for owner review. No cycle ID assigned; slice not activated.

## Dependency and authorization boundary

OX-LS.6 depends on OX-LS.5. OX-LS.5 implementation and Gate 2 documentation are approved, but Gate 3 publication is pending. Do not activate OX-LS.6 until OX-LS.5 publication is verified. This draft does not authorize implementation or change workflow state.

## Intended outcome

Add a small shared shadow operation and prove it on the Urban Park walkway/ground. Shadows respond to their own source: solar and eligible lunar light use directional projection, while the streetlamp's local pool uses bounded local occlusion. A separate, modest contact term stays fixed at the caster base.

The proof is limited to the lamppost and at most one wall or structure silhouette. It does not claim complete caster coverage.

## Scope and implementation approach

- Reuse the existing 887 × 1774 foreground matte grid, walkway receiver mask, shared plane transform, and OX-LS.5 emitter anchor and receiver declarations where they apply.
- Add neutral authored caster masks only where existing artwork masks cannot define the selected silhouettes. Record mask bounds, hashes, and anchors.
- Add bounded projection for directional shadows in `scene-core`, using source direction and declared caster/receiver geometry. Cap projection near the horizon, clip it to the walkway receiver, and keep repeated evaluation of the same state deterministic.
- Apply each shadow only to its corresponding direct-light contribution. Solar shadowing must not suppress lunar light, lamp light, or ambient treatment. Lamp occlusion must be confined to the selected emitter pool.
- Keep static contact shadowing as a distinct persistent term. Preserve the shared center-crop registration and current plane, sky, celestial, cloud, emitter, and readable-data ordering except for the scoped shadow integration.

The existing directional response and local emitter operations apply receiver masks and foreground alpha, but do not provide caster projection or source-specific shadow attenuation. Treat these as new, bounded capabilities rather than assuming the current light passes already support shadows.

## Interfaces and invariants

- **Inputs:** `EnvironmentalLightingState` for solar and lunar eligibility, direction, illumination, and cloud attenuation; the selected OX-LS.5 emitter state and anchor for lamp occlusion.
- **Shared geometry:** caster mask and anchor, receiving walkway mask and bounds, and the existing `ScenePlaneTransform`.
- **Output:** bounded shadow coverage applied to the matching source's receiver contribution.
- **Invariants:** no unbounded horizon projection; no spill outside the receiver; no shadow over sky, celestial objects, or unrelated readouts; unsupported or ineligible sources produce no strong shadow; cloud attenuation weakens solar shadow contrast without adding weather facts.

## Acceptance criteria

- Installed morning, midday, and evening captures show shadows attached to their anchors and moving away from the resolved solar direction, with finite length and plausible softness.
- Cloud attenuation lowers solar shadow contrast.
- An eligible bright-Moon night may show restrained natural shadows; low, absent, or unsupported Moon states do not produce strong ones.
- Streetlamp occlusion affects only its local receiver contribution; other sources remain independently visible.
- Contact shadows stay stable. Repeated evaluation of one state yields the same projected geometry.
- No shadow leaks outside the receiver or overlays sky, celestial objects, or unrelated readouts.
- Closeout names the two-caster limit and any unmodeled casters.

## Proposed verification and evidence

After Gate 1 approval, use source-derived cases for direction, receiver clipping, source isolation, cloud attenuation, determinism, and near-horizon finite bounds. Capture installed clear morning, midday, evening, overcast daylight, and representative eligible and ineligible lunar states; include an emitter isolation comparison. Reuse suitable existing fixtures. Automated tests remain excluded unless explicitly authorized.

Evidence targets are `.codex/test-artifacts/<cycle-id>/` for the caster/receiver diagram, mask references, state metadata, source-isolation comparison, installed captures, and README; plus the cycle plan and closeout under `.codex/history/`.

## Exclusions

No full shadow engine, ray tracing, arbitrary receiving geometry, terrain simulation, reflections, seasonal occlusion, coverage of every Park object, changes to lunar rendering or celestial positions, or unrelated renderer cleanup.

## Dependencies, gaps, and risks

- **Dependency:** OX-LS.5 implementation and Gate 2 documentation are approved, but Gate 3 publication is pending. Do not activate OX-LS.6 until publication is verified.
- **Roadmap status mismatch:** `docs/ROADMAP.md` still says OX-LS.5 is the sole NEXT slice, while its cycle record says publication is pending. Resolve the pointer and dependency status at the publication boundary; this plan does not edit workflow state.
- **Geometry decision for Gate 1:** Confirm the second caster's exact wall or structure silhouette from the active artwork and whether a new neutral caster mask is needed. The lamppost and streetlamp-east anchor are already declared; OX-LS.5 also records the wall-sconce-west anchor and receiver.
- **Projection convention:** These are authored 2D scene masks and bounded projection parameters, not measured 3D geometry or physical light measurements. Gate 1 should document the camera convention and the chosen maximum projection length and softness.
- **Legacy contributions:** Record which existing Park contributions remain active so shadow work attenuates only the intended direct source and does not duplicate or darken unrelated lighting.

## Relevant code and evidence

- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneDirectionalResponse.kt`
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/EnvironmentalLightingState.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkDirectionalSolarResponse.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkArtificialEmitter.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`
- `.codex/history/plans/221-oxls5-artificial-emitters.md`
- `.codex/history/221-oxls5-artificial-emitters.md`
- `.codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md`
- `.codex/test-artifacts/220-oxls4-directional-lunar-illumination/README.md`

The roadmap's OX-LS.6 context target is 60%. This draft uses a targeted contract, handoff, code, and evidence read set. No cycle ID or active-slice state was created.
