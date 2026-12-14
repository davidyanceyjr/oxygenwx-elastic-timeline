# OX-LGT.4 — Registered Urban Park geometry

**Board state:** Owner-approved on 2026-12-14.
**Implementation state:** Implemented and installed for debug-only registration review.
**Scope:** Receiver polygons, fixture anchors, caster proxies, vegetation landmarks, and a theme-local celestial direction mapping. No production lighting call site.

## Authority carried forward

OX-LGT.1 established that the active Park plates are 887 × 1774 PNGs and are drawn through one shared ScenePlaneStack.centerCropTransform. Those exact working-tree assets are used by the registration preview.

OX-LGT.3 keeps Sun and Moon azimuth/elevation values in the astronomy frame and assigns later scene mapping to the theme. OX-LGT.4 does not alter the state adapter, infer events, calculate astronomy, or produce illumination.

## Coordinate and plane contract

- Source points are normalized fractions in the closed interval 0 to 1, with (0, 0) at the top-left and x increasing rightward and y downward.
- Geometry remains attached to the image plane where the referenced artwork exists. Background is depth order 0, Middleground 1, and Foreground 2. Higher depth order is nearer to the viewer. Every plate and normalized point uses the same center-crop destination.
- Surface normals and celestial direction components use a separate theme frame: x points right, y points up, and positive z points away from the camera into the scene. The source-point y axis is therefore inverted when moving between data coordinates and this scene frame.
- The current receiver normals are coarse artistic planes: grass/path/water point up; mural, banner, kiosk sign/front face toward the camera; kiosk side uses (0.4472, 0, -0.8944).
- The debug activity draws each plate in back-to-front order, then its geometry. Later image planes cover earlier geometry, preserving the existing artwork occlusion.

## Receiver and feature inventory

| Geometry | Plane | Representation |
| --- | --- | --- |
| Grass | Middleground | Two normalized polygons; the skyline/sky is excluded |
| Kiosk sign face | Middleground | Existing placard quad reused as a receiver |
| Kiosk front and side | Middleground | Separate coarse polygons and normals |
| Mural wall | Foreground | Bounded polygon inside the exposed brick face |
| Pathway | Foreground | Coarse polygon limited to the visible paved region |
| Water | Foreground | Lower-right pool polygon |
| Banner cloth | Foreground | Cloth quad; its position above the skyline is intentional |
| Kiosk, wall lamp, street lamp, banner | Their artwork plane | Simple caster outlines and base anchors |
| Mural vines, kiosk planters, left path grasses, waterside planting | Their artwork plane | Landmark anchors only; no vegetation receiver mask is authored |

The outlines are debug data. They are not textures or lighting masks consumed by the production renderer. The foreground plate remains the source artwork; no generated geometry image is substituted for it.

## Sun and Moon mapping

The mapping takes an unbounded progress p on the existing sunrise-to-sunset azimuth sweep and geometric elevation e:

- X = (2p - 1) × cos(e)
- Y = sin(e)
- Z = cos(e)

At sunrise, the horizontal scene axis is left; at sunset it is right. Progress below 0 and above 1 continues past those ends. The same mapping accepts an existing Sun or Moon azimuth/elevation. SolarPathProjection.sweepProgress retains the existing event-based extrapolation; absent event pairs or path anchors keep mapping unavailable. It does not infer a compass camera orientation.

These are raw virtual coordinates, not normalized vectors or a physically aligned camera model. A later lighting consumer must normalize them before surface dot products. OX-LGT.4 adds no direct light, ambient tint, shadow, moonlight, or fixture glow.

The existing Sun cue calls the same sweep-progress helper as before. Exact sunrise/sunset cue endpoints, within-day clamping, offscreen cue extension, and geometric-elevation cue placement are covered by the existing focused solar-path tests.

## Debug review and boundaries

The debug-only DebugUrbanParkGeometryActivity loads the same three active Park assets, applies ScenePlaneStack.centerCropTransform, and overlays colored receiver outlines, dashed caster proxies, fixture source/base crosshairs, and vegetation landmarks. It has no production navigation, forecast interaction, or hit regions.

Installed review captures:

- Pixel 3 XL, physical 1440 × 2960 display.
- The same Pixel with temporary display-size override 1080x1920; size reset restored the physical display afterward.

No production scene code or asset pixels were changed by this slice. The only production-source change is a shared pure solar-sweep helper used to retain current Sun cue output and feed the theme-local mapping.

## Open implementation boundary

The polygons and plane normals are intentionally coarse, hand-authored receiver geometry. OX-LGT.4 does not derive pixel-perfect mattes, per-material normals, or a depth map. The vegetation entries are landmarks, not lighting masks. The source plates contain baked highlights and shading, so future illumination requires separate owner-approved visual treatment and must not be inferred from this registration package.
