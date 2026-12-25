# OX-WORLD.2 behavior board

![Rendered receiver eligibility flow](behavior-board.png)

The [editable Graphviz source](behavior-board.dot) follows the implemented resource and drawing path. [`CatalogUrbanParkScene`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) decodes Background, Middleground, Foreground matte, and the walkway mask, then registers them through [`UrbanParkSceneResources`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkSceneResources.kt) before reaching any Park Canvas or draw entry.

Valid inputs construct the existing `ScenePlaneStack`. The Background declaration is nonreceiver and has no mask. The Foreground walkway receiver is registered by its shared 887×1774 source grid and the accepted `(298,1208,698,1773)` mask bounds. It stores no separate point anchor. The existing `ScenePlaneTransform` still controls the plane image and mask destination.

The registered receiver feeds the existing solar and lunar directional response helpers and fixed contact-shadow helper. Source eligibility policy, pass order, and response math remain in their existing owners. Directional response uses the full-plane mask and Foreground alpha; contact shadows remain clipped by both. When Sun and Moon are below the horizon, the directional calls resolve no response while the ordinary plane grade and both fixed contacts remain.

Invalid or missing required resources reject the Park candidate before Park draw entries. Per the owner's implementation decision, the renderer uses the already available `composition.firstCity` with `CatalogAtmosphericScene`, leaving the screen's timeline host in place. This exceptional route was reviewed in source; an invalid-resource fixture was not executed because automated tests were excluded.

The receiver registration and its measured inputs are listed in the [registration table](receiver-registration-table.md). The installed no-source pair is pixel-identical on the measured Canvas. The Sun-visible pair has the same displayed selected minute and is 45 seconds apart; its actual comparison and limits are recorded in the [evidence README](README.md).
