### Mandatory Image Output Specification — Oxygen Theme Assets

Generate the artwork according to the following technical and compositional requirements. These requirements take precedence over conflicting artistic defaults.

**Canvas specifications**
- Orientation: Portrait.
- Aspect ratio: Exactly 1:2 (width to height).
- Standard resolution: 1024 × 2048 pixels.
- Optional high resolution: 2048 × 4096 pixels.
- Output format: PNG.
- Full-bleed artwork with no borders, frames, letterboxing, or artificial padding.

**Composition and safe zones**
- Accommodate Android portrait viewport aspect ratios ranging from 9:16 to 9:21.
- Maintain a central safe zone comprising 80% of the canvas width and 85% of the canvas height.
- Reserve 10% on each horizontal edge and 7.5% on each vertical edge as expendable artwork.
- Keep all essential objects, information display surfaces, and interactive elements entirely within the safe zone.
- Use peripheral areas for nonessential environmental details that can be cropped without compromising scene functionality.
- Preserve natural proportions, perspective, and visual balance.

**Scene engine compatibility**
- Support uniform scaling without geometric distortion.
- Maintain consistent spatial registration across all scene layers.
- When generating individual scene planes, use identical canvas dimensions, perspective, object scale, and coordinate registration.
- Use transparency where required for independently composited scene planes.

**Output validation**
- Verify the actual pixel dimensions of the resulting image.
- Do not assume that requesting an aspect ratio guarantees the generated output conforms to it.
- If the image generator cannot produce the exact dimensions, correct the canvas through composition-aware extension or proportional resizing as appropriate.
- Do not stretch the artwork or crop essential scene elements to achieve compliance.

The final asset must conform to the specified aspect ratio and dimensions before being considered complete.