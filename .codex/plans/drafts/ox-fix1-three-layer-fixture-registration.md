# OX-FIX.1 — Three-plane composition and optional scene data fixture registration

**Status:** Approved for execution on 2026-12-30; OX-FIX.1 is the next slice.
**Cycle ID:** `251-ox-fix1-three-layer-fixture-registration`
**Roadmap item:** OX-FIX.1 — Declare three-layer composition and optional fixture registration.
**Dependencies:** None.

## Outcome

Document the registered three-plane base-scene contract: exactly three required, equal-grid base images depict one 2D place, drawn Background, Middleground, then Foreground through one shared viewport transform. Masks and receivers supplement a plane; they are not additional base images. This contract describes the registered three-plane path and leaves the historical v2 one-resource pack and generic scene callbacks under their existing contracts.

Here, a **scene data fixture** means a visual representation in a scene of weather data, such as current temperature, daily high/low, wind, precipitation chance, or sunrise/sunset time. These are usually represented as integer-typed values. A definition contains intrinsic artwork and bounds but no scene/view coordinate. Each scene/view composition chooses the fixtures it presents and owns each selected fixture's placement, scale, depth, clipping, and occlusion. Fixture sets can differ by scene or view; for example, a current-temperature fixture may appear on the main view while a barometric-pressure fixture appears in a detail sub-view. The example does not require co-occurrence or mutual exclusion. The application retains exact data binding, units, formatting, source-valid disclosure, missingness, and accessible meaning. In this plan, “scene data fixture” is distinct from a scene-pack or Release fixture, which refers to an accepted archive/content identity.

Weather-element behavior and depth rules remain in `docs/WEATHER_ELEMENT_PRODUCTION_ROADMAP.md`. OX-OBJ.2 is an implemented weather-element example; it does not define data-fixture placement.

## Source and installed reference

| Claim | Current owner and evidence | Limit |
|---|---|---|
| Three aligned base images | `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt` requires three equal-grid images and gives them one viewport transform. `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/RegisteredWorldComposition.kt` registers the planes. | This is the registered three-plane path, not every historical scene API. |
| Draw order and added passes | `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt` fixes Background → Middleground → Foreground with app-owned passes between and after them. `.codex/concepts/OX-OBJ.2-bounded-wind-debris/README.md` documents one accepted wind-debris example: behind Middleground, between planes, and in front of Foreground. | The OX-OBJ.2 depth mapping is weather-element evidence, not a placement rule for data fixtures. |
| Existing app-owned data surfaces | `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt` renders the Park mural's selected-time weather reading; `UrbanParkLocationSurface.kt` and `UrbanParkLocationSign.kt` implement the Welcome placard, including precipitation chance; `app/src/main/java/com/oxygen/weather/timeline/ui/UrbanParkWindBannerReading.kt` and `AtmosphericScene.kt` provide the Park wind reading. | These are implemented Park-specific paths, not reusable unplaced definitions. Treat a general definition and separate placement registry as proposed. |
| Current bundled Urban Park images | `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` loads `app/src/main/res/drawable-nodpi/urban_park_background.png`, `urban_park_middleground.png`, and `urban_park_foreground_matte.png`. | The app resources are the current bundled scene reference. Record installed-APK pixel identity in the cycle evidence described below. No asset replacement is part of this slice. |
| Design draft images | `design_draft/UrbanPark-MiddleGround-Layer.png` matches the bundled Middleground resource. `design_draft/UrbanPark-Background-Layer.png` and `design_draft/UrbanPark-Foreground-Layer.png` differ in pixels from the installed Background and Foreground resources. | Treat the draft PNGs as design sources until a separate asset reconciliation selects and verifies replacement art. |
| Existing pack contracts | `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt` models one-resource v2 and closed three-plane v3–v5 manifests. V3–v5 require a Foreground receiver; v4 declares an anchor for an app-owned emitter; v5 declares bounded wind-debris sprites. `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md` and `.codex/concepts/OX-OBJ.2-bounded-wind-debris/README.md` document their accepted paths. The committed `.codex/plans/drafts/ox-obj1-object-declaration.md` and its implementation source document the v4 anchor. | None of these paths defines a reusable, unplaced data-fixture type with separate scene/view placement registration. |
| Generic scene drawing | `scene-core/src/main/java/com/oxygen/weather/scenecore/SceneDescription.kt` executes theme-owned callbacks in supplied order. | It does not require three image planes or define a data-fixture schema. |

`.codex/history/ox-obj3-water-scope-disposition.md` records that water scenery is optional and that a future water-bearing scene must choose its own authoring route. It has no behavior board and creates no water or general element capability. OX-FIX.1 must not infer an element contract from that disposition.

### Installed plane identity evidence

During the documentation slice, perform a read-only comparison of the connected Pixel 3 XL installed APK plane resources against the checked-in app resources and the three design-draft PNGs. Use the APK's compiled resource table with Android SDK `aapt2 dump resources` to map symbolic plane names to the APK's stored entries, then extract those exact entries from the pulled installed APK with `unzip -p`. Record the installed package/version, APK identity, exact extraction commands, per-image dimensions and SHA-256 values, and exact `magick compare -metric AE` results in `.codex/test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md`. Do not infer the installed pixel content from a resource-name listing alone. This evidence does not require a new screen capture or any application change.

## Scope

1. Refine the composition and ownership section of `docs/SCENE_DATA_FIXTURE_ROADMAP.md` so it defines exactly three equal-grid base images, their shared viewport transform and fixed back-to-front order, and masks/receivers as supplementary inputs.
2. Add a concise source-and-limits table in the roadmap distinguishing the v2 one-resource path, v3–v5 pack paths, generic callbacks, implemented Park-specific data surfaces, and the current gap for a general data-fixture type.
3. Name the current bundled Urban Park resources and record the design-draft mismatches. Record installed APK identity results in the evidence file specified above.
4. State that future runtime omission, rejection, compatibility, and any public data-fixture capability belong to OX-FIX.3 or a later reviewed capability slice.

## Exclusions and handoff

No app, scene-core, builder, decoder, validator, installer, renderer, test, image asset, schema version, capability, or Park placement changes. Preserve v2–v5 behavior and accepted fixture identities. The Streetcar sign remains outside the Urban Park leaves.

OX-FIX.2 consumes the ownership contract for exact selected-time fact binding. OX-FIX.3 addresses validated optional data-fixture capability and runtime behavior. OX-FIX.4–7 retain the separate daily-board binding, unplaced creation, Park placement, and installed acceptance outcomes.

## Acceptance and verification

1. The roadmap describes exactly three equal-grid base images for a registered three-plane scene, their shared viewport transform and back-to-front order, and masks/receivers as supplementary inputs.
2. The roadmap defines unplaced definitions and scene/view-owned placement for data fixtures only. It states that each composition chooses its fixture set and that the application retains the fact and accessible meaning.
3. The source table distinguishes v2, v3–v5, generic callbacks, and implemented Park-specific data surfaces without implying a general data-fixture registry exists.
4. The roadmap names the current bundled Park resources and draft mismatches. `.codex/test-artifacts/251-ox-fix1-three-layer-fixture-registration/park-plane-identity.md` contains the installed APK identity, extraction and comparison commands, image hashes/dimensions, and comparison results.
5. No runtime behavior, image resource, versioned pack contract, selected-time fact owner, or release identity changes.

Review the cited source and durable board/history claims, inspect the documentation diff, and run `git diff --check`. Keep the claim/source/current-behavior/limit table in the roadmap source section and the exact paths reviewed in `.codex/history/251-ox-fix1-three-layer-fixture-registration.md`. Automated tests, builds, app installation, and new visual captures are not part of this documentation-only slice.
