# OX-114 UI Artwork Board

The SVG embeds the three owner-supplied PNGs unchanged. Its source-space composition is illustrative, not an installed screenshot.

## Intended composition

The board shows the supplied Background, Middleground, and Foreground planes separately over transparency checkers, then as one source-space composite. It preserves the established back-to-front passes: weather sky and Background; stars, selected-time Sun/Moon, and active clouds; Middleground and tower inscription; Foreground; wall reader; precipitation. The composite uses a daytime rain example only to show where retained dynamic cues and data surfaces register.

Gold dashed shapes identify existing overlay geometry, not new visual chrome. “Chicago,” “64°,” and “RAIN” are illustrative sample values. Existing selection, weather, and celestial inputs keep their current behavior. The board shows full 1024×1535 source space; the current runtime files are 1024×1536. Installed acceptance remains responsible for checking the actual viewport center crop, plane registration, transparency, overlays, and focused selected-time interaction.

## Banner compatibility rule

The supplied Foreground image contains the hanging banner. The new Background is mostly transparent inside the old source-space mask, with sparse opaque pixels near its lower edge. The current renderer draws Foreground, then `drawUrbanParkBannerForeground()` clips a fixed polygon at approximately x=779–956, y=257–555 and redraws the Background image inside it. OX-110 introduced this pass to lift the old Background-sourced banner above the cloud layers. The outlined mask and paired source crops show the exact source region the helper redraws.

Any opaque Background pixels inside the mask still draw above Foreground, though the supplied crop does not indicate broad banner occlusion. Installed review must decide whether the sparse overlap is visible.

Keep the new Foreground banner visible above clouds. Adapt or bypass only the old redraw if installed review shows visible interference, while keeping the broader Urban Park pass order and cloud behavior unchanged.

## Scope boundary

This board covers the three Urban Park plane replacements, their shared composition, the preserved overlay targets, and the banner compatibility rule. It does not cover other themes or unrelated scene behavior.
