# OX-ATM.2 behavior board — cloud asset registration

**Cycle:** `226-ox-atm2-neutral-cloud-art` · **Evidence:** source-derived static asset mapping
**Purpose:** Document which actual master supplies each existing Park cloud instance and how the asset maps to its current normalized placement.

## Existing source and mapping

The source of truth is `AtmosphericScene.kt`: `drawUrbanParkCloudLayer` has three stable role tracks; `drawStorybookCloud` supplies each call's normalized x, y, width, height, and variation. The four geometry masters preserve variation values 0–3.

| Role track | Source-order instance | Variation master | x | y | width | height |
|---|---:|---:|---:|---:|---:|---:|
| Layer 1 | 1 | v0 | .02 | .139 | .23 | .080 |
| Layer 1 | 2 | v1 | .33 | .151 | .19 | .074 |
| Layer 1 | 3 | v2 | .70 | .132 | .25 | .084 |
| Layer 2 | 1 | v3 | -.06 | .178 | .50 | .088 |
| Layer 2 | 2 | v1 | .56 | .186 | .49 | .084 |
| Layer 3 | 1 | v2 | -.18 | .151 | .43 | .106 |
| Layer 3 | 2 | v0 | .07 | .143 | .43 | .110 |
| Layer 3 | 3 | v1 | .32 | .153 | .43 | .105 |
| Layer 3 | 4 | v3 | .57 | .141 | .44 | .110 |
| Layer 3 | 5 | v2 | .82 | .152 | .43 | .105 |
| Layer 3 | 6 | v2 | -.04 | .205 | .45 | .122 |
| Layer 3 | 7 | v1 | .28 | .215 | .45 | .118 |
| Layer 3 | 8 | v2 | .56 | .205 | .45 | .125 |

These source-order labels are documentation labels only; they do not add runtime identities. The mapping uses all four source geometries exactly. Source registration maps nominal image rectangle `(32,32)–(992,288)` onto each current `(x,y,width,height)` box while retaining the source path overhang. Each role continues to repeat at `-W`, `0`, and `+W` and is clipped to the existing top 40% region.

## Ownership contract

Master alpha is coverage in the range 0–255, with antialiased intermediate values. No response mask is present. The existing production renderer remains unchanged; OX-ATM.3 owns future rendering and response semantics. Actual bounds, dimensions, byte sizes, and preparation evidence are in the [evidence README](README.md).

![Editable behavior mapping diagram](behavior-board.png)
