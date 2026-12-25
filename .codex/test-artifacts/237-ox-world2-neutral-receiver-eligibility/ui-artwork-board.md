# OX-WORLD.2 UI artwork board

![Rendered installed Park comparison board](ui-artwork-board.png)

The [editable SVG](ui-artwork-board.svg) uses the original, unretouched Pixel 3 XL screenshots from the installed pre-change baseline and candidate. The full-resolution source PNGs, JSON metadata, and matching accessibility hierarchies remain separate in [`captures/`](captures/). Each screenshot is 1440×2960; the Park Canvas node is `[0,171][1440,2386]` (1440×2215).

Canvas-only measurement crops are also saved separately: [Sunny baseline](captures/sun-baseline-canvas.png), [Sunny candidate](captures/sun-candidate-canvas.png), [no-source baseline](captures/no-source-baseline-canvas.png), and [no-source candidate](captures/no-source-candidate-canvas.png). Each was cropped from its original screenshot at `(0,171)` to 1440×2215; the originals were retained.

| State | Pre-change baseline | Candidate | Canvas result |
| --- | --- | --- | --- |
| Phoenix Sunny, Dec 26, 2026, displayed **11:24 AM MST** | [PNG](captures/sun-baseline.png) · [metadata](captures/sun-baseline.json) · [hierarchy](captures/sun-baseline.xml) · selected 11:24:59 | [PNG](captures/sun-candidate.png) · [metadata](captures/sun-candidate.json) · [hierarchy](captures/sun-candidate.xml) · selected 11:24:14 | Selections differ by 45 seconds; both show the same displayed minute and Sunny state. Canvas normalized MAE is `6.71327e-5`. |
| Phoenix Clear night, Dec 10, 2026, **12:00 AM MST**; Sun and Moon below horizon | [PNG](captures/no-source-baseline.png) · [metadata](captures/no-source-baseline.json) · [hierarchy](captures/no-source-baseline.xml) | [PNG](captures/no-source-candidate.png) · [metadata](captures/no-source-candidate.json) · [hierarchy](captures/no-source-candidate.xml) | Exact selected-instant match. Canvas normalized MAE is `0`; all Canvas pixels match. |

The Sunny screenshots preserve the same Park composition, walkway alignment, scene alpha, mural facts, timeline state, and pass appearance. The no-source screenshots are identical on the Canvas: the neutral plane grade and fixed contact shadows remain while natural directional tint and projected silhouettes are absent. Screenshot hierarchies confirm Phoenix, date, selected time, condition, mural facts, and the Canvas bounds.

The Sunny pair is a close time match rather than an exact-second match. The source selections differ by 45 seconds, though both display 11:24 AM. This difference is included in the metadata and was not hidden in the comparison.
