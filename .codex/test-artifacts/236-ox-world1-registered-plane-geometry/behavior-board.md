# OX-WORLD.1 behavior board

![Rendered registered-plane behavior](behavior-board.png)

The [editable diagram](behavior-board.dot) traces the two implemented `:scene-core` changes. [`ScenePlaneStack`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt) requires a positive shared source size for Background, Middleground, and Foreground during construction. An 886×1774 Middleground alongside 887×1774 Background and Foreground fails that constructor. `CatalogUrbanParkScene` creates the stack before its Canvas draw callback, so the mismatch cannot reach `drawScenePlane` as a partial stack.

The same file adds `ScenePlanePoint.toViewport(transform)`. Its result is `Offset(offset.x + x × width, offset.y + y × height)`. [`ScenePaintedDataSurface`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt) now routes every quadrilateral corner through it. The point type still rejects nonfinite values; the Park's current in-plane anchors use normalized `0..1` coordinates. `centerCropTransform` and drawing pass order are unchanged.

The [source registration table](source-registration-table.md) records the three runtime images and their full-plane masks. The measured installed Canvas is 1440×2215 at `[0,171][1440,2386]`. Its one shared destination is 1440×2880 at local `(0,−332)`, leaving equal source crop for planes, masks, and painted surfaces. Emitter and shadow roles retain their current state-dependent omission rules. No optional physical plane is introduced.

The [UI artwork board](ui-artwork-board.md) and original captures show the actual baseline and candidate at matching Phoenix Sunny and clear bright-Moon instants. Visual inspection found the same crop, foreground alpha, skyline, kiosk, wall reader, banner, Sun and Moon placement, and scene order. Canvas-only normalized MAE is `2.97228e-7` for Sunny and `2.93509e-6` for Moon. The small nonzero differences do not establish a pixel-identical render; no art or drawing-owner code changed.
