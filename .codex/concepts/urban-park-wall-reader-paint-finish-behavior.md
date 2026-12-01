# Urban Park wall-reader paint finish — retrospective behavior review

**Status:** Implementation complete; this board package is pending owner review. It is a post-completion visual review and does not reopen or modify closed cycle 189/OX-120.

## Scope shown

The comparison is limited to the reader's paint treatment and the blue masonry finish. The selected-time data, reader placement, visual hierarchy, and surrounding forecast interface are context held constant in the before and after captures.

## Behavior represented

- Temperature remains derived from the current selected-time reader value, with an em dash fallback.
- The icon continues to come from the catalog-resolved weather symbol artwork drawn as Park vectors; a missing symbol uses the existing unavailable artwork.
- The condition description remains the selected-time text, with “Condition unavailable” as its fallback.
- Temperature, icon, and description are separate paths in the same Park reader surface. They now use the same parchment tint (`#F0E7CB`) and foreground pigment texture. The shared style configures `pigmentAlpha = 0.76`, source-over compositing, perspective mapping, clipping, and no shadow or highlight.
- The foreground texture now uses the matte blue-brick mural asset. The blue wall finish is softened while the mural canvas and its transparency are preserved.
- The paths continue to share the wall projection; there is no card, keyline, or independent overlay surface.

## Source-to-review trace

- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt`: separate temperature, description, and icon paths; parchment tint; texture enabled for all three.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`: Urban Park loads `urban_park_foreground_matte`.
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt`: shared textured path, tint, alpha, clipping, and projection pipeline.
- `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png`: wall-finish edit used as the Park foreground and pigment source.

## Evidence and limits

The before and after files are installed Pixel 3 XL screen captures of the same `33°` / `FOG` reader state. Their detail crops are shown in the UI artwork board. The after capture was taken after `python scripts/dev.py run --serial 8AKY0M32X`; the build and install succeeded. This review records the visible finish comparison; it does not claim broader accessibility, system, or automated-test acceptance.

The implementation diff also contains the previously completed reader hierarchy and geometry work. Those existing layout choices are not reopened by this finish review. The earlier OX-120 plan, roadmap status, board approvals, and history remain unchanged.

## Owner review

Review the behavior flow together with the before/after UI board. Approval status remains pending until the owner reviews these exact files.
