# OX-WORLD.2 receiver registration

All four inputs below use the accepted Park source grid, 887×1774. The runtime transform remains the existing shared `ScenePlaneTransform` derived from the `ScenePlaneStack`; the walkway uses mask-grid registration and has no separate receiver anchor.

| Role / plane | Registered image | Full source size and SHA-256 | Mask and alpha bounds | Eligibility and operations |
| --- | --- | --- | --- | --- |
| Background · nonreceiver | [`urban_park_background.png`](../../../app/src/main/res/drawable-nodpi/urban_park_background.png) | 887×1774 RGBA · `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` | No receiver mask. Its image alpha is full plane. | `UrbanParkBackgroundDeclaration` has no mask; Background retains its selected-time plane grade and receives no walkway solar/lunar response or contact shadow. |
| Middleground · nonreceiver | [`urban_park_middleground.png`](../../../app/src/main/res/drawable-nodpi/urban_park_middleground.png) | 887×1774 RGBA · `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` | No walkway receiver mask. Nonzero alpha 887×1692 at (0,82). | Existing Middleground plane grade and ordinary plane draw remain; no walkway receiver operation is routed to this plane. |
| Walkway receiver · Foreground | [`urban_park_foreground_matte.png`](../../../app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png) | 887×1774 RGBA · `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` | [`urban_park_walkway_solar_mask.png`](../../../app/src/main/res/drawable-nodpi/urban_park_walkway_solar_mask.png), also 887×1774; SHA-256 `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed`. Nonzero alpha bounds `(298,1208,698,1773)` = 400×565. | `UrbanParkWalkwayReceiverDeclaration` binds the foreground image, full-plane mask, Foreground role, and measured bounds. Existing solar and lunar directional response calls and fixed contact shadows consume this declaration. No receiver point anchor is stored. |

## Existing shadow anchors

These source-space anchors remain owned by the existing caster/contact-shadow artwork in [`UrbanParkComposition.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt). They are separate from the walkway receiver registration.

| Caster | Directional footprint mask | Mask alpha / caster source bounds | Directional anchor | Fixed contact center |
| --- | --- | --- | --- | --- |
| Streetlamp | `urban_park_streetlamp_shadow_mask.png`, 887×1774 gray+alpha · SHA-256 `a6b3f8445485d5352cb535913f7225653e466f463cb149ff752f10e8aaf2da36` | Alpha `(699,296,874,1203)`; caster source rectangle `(699,296,874,1203)` | `(585,1260)`, width 52 | `(585,1260)`, radii `(34,9)` |
| Mural / ivy edge | `urban_park_mural_edge_shadow_mask.png`, 887×1774 gray+alpha · SHA-256 `4abeff7a2373a6d3bdc43cfc7f6250ee60b9cd3ba4eaa1392faa675b627de14e` | Alpha `(301,870,400,1136)`; caster source rectangle `(301,870,400,1136)` | `(482,1226)`, width 58 | `(482,1226)`, radii `(28,8)` |

## Registration and failure boundary

- The declaration constructor is private. Registration rejects nonpositive source sizes, unequal Background/Middleground/Foreground dimensions, a non-full-plane or unequal walkway mask, invalid/out-of-image bounds, and bounds that do not match the accepted walkway rectangle.
- The decoded resources and registration are resolved before the Park `Canvas` and its draw entries are created. A missing/undecodable required image or failed registration returns to the already available `composition.firstCity` renderer. That selected failure behavior was confirmed by the owner during implementation. The Park candidate submits no draw entries on this route.
- Directional response remains clipped by the receiver mask and the Foreground source alpha in `drawScenePlaneDirectionalResponse`. Contact shadows remain clipped by the same mask and image alpha. Background has no mask field or response call.
- The blue-wall mask and its existing solar/lunar response calls remain on their prior path; they are outside this walkway declaration.
- The existing no-source policy remains in the solar/lunar resolvers. With no source above the horizon, directional response and projected silhouettes are omitted; ordinary plane grading and both fixed contact shadows remain.

## Cost input

At 32 bits per pixel, each 887×1774 RGBA input is 6,294,152 pixel bytes. The Background, Middleground, Foreground matte, and walkway mask sum to 25,176,608 pixel bytes before bitmap/object overhead. No universal maximum is introduced.
