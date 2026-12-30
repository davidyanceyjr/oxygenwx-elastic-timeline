# OX-OBJ.3 — water scope disposition

Status: DONE as a documentation-only scope decision on 2026-12-30. No cycle ID was assigned. This file preserves the discussion that replaced the initial implementation draft; it is not a plan to build a water fixture.

## How the scope changed

The initial draft proposed one optional public water-region capability, a small Park fixture, local water art and mask, lighting response, a possible wind ripple, a new manifest/policy tuple, and independently installed Release proof. It assumed a separate water feature should be built to prove the capability.

The review compared that proposal with the recent OBJ.1 and OBJ.2 commits and boards, the RUN.5 Release boundary, the roadmap, and the current pack/runtime code. It found no approved water feature or artwork location in the Park. It also found that the existing registered directional receiver expects a full-plane-grid mask, while the proposed water art was local-grid. The draft's nine-resource estimate assumed all three optional debris sprites were carried into the water fixture; a separate water image and mask with only the four base resources would be six resources and still require a new accepted resource-count shape. These were reasons not to freeze the proposed schema or fixture.

The owner then clarified:

- Water scenery beyond rain is not a requirement. Some scenes may contain no water scenery at all.
- Rain is a weather effect, separate from authored water scenery and rain-wet surface treatment.
- If a scene needs water, its author may include it in Middleground or Foreground artwork or use a separate element asset like the debris and leaves.
- The first choice was to wait for a real water-bearing scene before deciding between those two routes; no Park fixture or v6 contract should be inferred.
- The owner asked to close OX-OBJ.3 as this scope decision, retain its stable slice ID, and preserve these notes with the roadmap correction.

## Final disposition

OX-OBJ.3 closes the stale mandatory water-feature proposal. The completed result is the product boundary above and the corrected roadmap entry. It does not claim a water asset, mask, public capability, manifest version, renderer path, installed fixture, or device proof. No existing scene gains water from this decision.

When a specific future scene actually needs water, create a separate bounded roadmap slice. Choose its artwork source and placement first, then select one authoring route. Layer artwork uses the scene's existing plane path. A separate element needs its own bounded asset, optionality and depth rules, resource accounting, trusted draw operation, and proof only if that route is chosen. Neither route is pre-approved by this disposition.

OBJ.4 can proceed from the completed OBJ.1/OBJ.2 seams without waiting for water implementation. Other scene-system checks treat water as applicable only where authored.

## Evidence used for the decision

- `docs/ROADMAP.md` — the original OBJ.3 implementation requirement and its revised decision exit.
- `.codex/concepts/OX-OBJ.1-object-declaration/README.md` — exact sconce anchor and existing app-owned emitter path; this board is currently untracked.
- `.codex/concepts/OX-OBJ.2-bounded-wind-debris/README.md` and `.codex/test-artifacts/250-ox-obj2-bounded-wind-debris/README.md` — three optional debris resources, exact depth bands, selected-time motion, and Release proof.
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md` — exact Release fixture boundary and trusted three-plane composition.
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt` and `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/RegisteredWorldComposition.kt` — shared plane transform and current full-grid receiver constraint.
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackRuntimePolicy.kt` — current four/seven resource shapes and candidate limits.

No application code, artwork, or automated tests are part of this scope decision. The closeout is `.codex/history/ox-obj3-water-scope-disposition.md`.
