# OX-LS.7 scene-core API boundary

Date: 2026-12-20  
Inspection target: public declarations imported by `AtmosphericScene.kt` and Park scene response contracts in `UrbanParkComposition.kt`, `UrbanParkDirectionalSolarResponse.kt`, and `UrbanParkDirectionalLunarResponse.kt`.

## Public scene-core declarations used by Park

The signatures below are copied from the source declarations. Constructors that are `internal` are identified as such.

| Declaration | Parameter and return types |
|---|---|
| `SceneDescription` | Constructor `entries: List<SceneEntry>`; public property `entries: List<SceneEntry>`. |
| `SceneEntry` | Constructor `draw: DrawScope.() -> Unit`. |
| `DrawScope.drawScene` | `description: SceneDescription` → `Unit`. Executes the supplied entries in order. |
| `ScenePlaneStack` | Constructor `background`, `middleground`, `foreground: ImageBitmap`; public properties have the same types. `centerCropTransform(viewport: Size): ScenePlaneTransform`. |
| `ScenePlane` | Enum values `BACKGROUND`, `MIDDLEGROUND`, `FOREGROUND`. |
| `ScenePlaneTransform` | Public properties `destinationOffset: IntOffset`, `destinationSize: IntSize`; constructor is `internal`. |
| `DrawScope.drawScenePlane` | `stack: ScenePlaneStack`, `plane: ScenePlane`, `transform: ScenePlaneTransform` → `Unit`. |
| `DrawScope.drawScenePlaneWithGrade` | `image: ImageBitmap`, `transform: ScenePlaneTransform`, `grade: Brush` → `Unit`. |
| `ScenePlaneDirectionalShadowProjection` | Value fields `offsetX`, `offsetY`, `length: Float`. |
| `projectScenePlaneDirectionalShadow` | `sourceHorizontalComponent: Float`, `sourceElevationDegrees: Float` → `ScenePlaneDirectionalShadowProjection`. |
| `ScenePlaneDirectionalShadowFootprint` | Value fields `image: ImageBitmap`, `casterBounds: IntRect`, `anchorX`, `anchorY`, `width: Float`. |
| `DrawScope.drawScenePlaneDirectionalResponse` | `image`, `receiverMask: ImageBitmap`; `receiverBounds: IntRect`; `transform: ScenePlaneTransform`; `tint: Color`; `intensity: Float`; `cloudAttenuation: Float?`; `shadowFootprints: List<ScenePlaneDirectionalShadowFootprint>`; `shadowProjection: ScenePlaneDirectionalShadowProjection?`; `shadowContrastOpacityCap`, `shadowContrastSourceStrength: Float?`; `shadowFeatherRadiusPx: Float` → `Unit`. The last four shadow controls have defaults in the declaration. |
| `ScenePlaneContactShadow` | Value fields `centerX`, `centerY`, `radiusX`, `radiusY: Float`; `opacity: Float` (default `.12f`). |
| `DrawScope.drawScenePlaneContactShadows` | `image`, `receiverMask: ImageBitmap`; `receiverBounds: IntRect`; `transform: ScenePlaneTransform`; `shadows: List<ScenePlaneContactShadow>`; `featherRadiusPx: Float` (default `4f`) → `Unit`. |
| `DrawScope.drawScenePlaneLocalEmitter` | `image`, `receiverMask`, `glassMask: ImageBitmap`; `receiverBounds`, `glassBounds: IntRect`; `transform: ScenePlaneTransform`; all remaining geometric, rotation, radius, falloff, and intensity values are `Float`; `tint: Color`; `drawAirGlow`, `drawBulb`, `drawReceiverPool: Boolean` (all default `true`) → `Unit`. The Float inputs are `anchorX/Y`, `bulbIntensity`, `glowIntensity`, `poolIntensity`, `filamentLength/Width/AngleDegrees`, `bulbGlowRadiusX/Y`, `airGlowRadiusX/Y`, `poolCenterX/Y`, `poolRadiusX/Y`, `poolRotationDegrees`, `poolFalloffHeightFraction`, and `poolPeakAlpha`. |
| `ScenePlanePoint` | Value fields `x`, `y: Float`. |
| `ScenePlaneQuadrilateral` | `topLeft`, `topRight`, `bottomRight`, `bottomLeft: ScenePlanePoint`. |
| `ScenePaintedSurfaceGeometry` | `plane: ScenePlane`; `face`, `textRegion: ScenePlaneQuadrilateral`. |
| `ScenePaintedDataSurfaceStyle` | `typeface: Typeface`; size, spacing, pigment, alpha, highlight, and scale controls are `Float`; `maxLines: Int`; texture `pigmentTexture: ImageBitmap`; pigment/shadow/highlight colors `Color`; shadow/highlight offsets `Offset`; optional `pigmentBlendMode: PorterDuff.Mode?`; `preferFewerLines: Boolean`. Defaults are declared for `textScaleX`, `pigmentBlendMode`, and `preferFewerLines`. |
| `ScenePaintedPathLayer` | `path: android.graphics.Path`, `pigmentTint: Color`; `alpha: Float`, `strokeOnly`, `fullyOpaque`, `usesPigmentTexture: Boolean`; optional `blendMode: PorterDuff.Mode?`, `strokeWidth: Float?`. |
| `ScenePaintedPathSurface` | Constructor `sourcePlaneSize: IntSize`, `localWidth`, `localHeight: Float`, `geometry: ScenePaintedSurfaceGeometry`, `style: ScenePaintedDataSurfaceStyle`, `layers: List<ScenePaintedPathLayer>`. |
| `ScenePaintedDataSurface` | Constructor `value: String?`, `sourcePlaneSize: IntSize`, `geometry: ScenePaintedSurfaceGeometry`, `style: ScenePaintedDataSurfaceStyle`. |
| `createScenePaintedGlyphPath` | `value: String?`, `width`, `height: Float`, `style: ScenePaintedDataSurfaceStyle` → `android.graphics.Path?`. |
| `DrawScope.drawScenePaintedDataSurface` | `stack: ScenePlaneStack`, `transform: ScenePlaneTransform`, `surface: ScenePaintedDataSurface` → `Unit`. |
| `DrawScope.drawScenePaintedPathSurface` | `stack: ScenePlaneStack`, `transform: ScenePlaneTransform`, `surface: ScenePaintedPathSurface` → `Unit`. |

## Boundary inspection

- `scene-core/src/main/java` declares `com.oxygen.weather.scenecore` types and imports Compose drawing/geometry types plus Android framework drawing/text types. The drawing contracts accept images, masks, coordinates, brushes, colors, text style, transforms, and callbacks; they do not accept weather-domain classes or theme identifiers.
- A source search of `scene-core/src/main` found no `com.oxygen.weather.timeline` imports, app `R.drawable`/`R.raw` references, or app `BuildConfig` references. Park resolves app-owned resources to `ImageBitmap` and theme-owned values before calling scene-core.
- `scene-core/build.gradle.kts` exposes the Compose BOM and `androidx.compose.ui:ui`; it declares no project dependency. `app/build.gradle.kts` has `implementation(project(":scene-core"))`. The inspected dependency direction is `app -> scene-core`.
- No fixture or API refactor is indicated by source inspection. The owner-approved OX-LS.7 plan requires this source/dependency proof and excludes performance testing and broader installed-state verification. The existing three matched screenshot pairs are qualitative UI documentation evidence only.

## Inspection commands and results

- `rg -n '^public |^data class Scene|^class Scene|^fun DrawScope\\.drawScene' scene-core` — **PASS**, declarations reviewed in source.
- `rg -n 'com\\.oxygen\\.weather\\.timeline|R\\.drawable|R\\.raw' scene-core/src/main/java` — **PASS**, no matches.
- `rg -n 'implementation\\(project\\(.*scene-core' app/build.gradle.kts` — **PASS**, app depends on scene-core.
