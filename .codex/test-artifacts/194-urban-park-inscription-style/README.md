# OX-125 installed evidence — Urban Park tower inscription

Date: 2026-12-03
Device: Google Pixel 3 XL (`8AKY0M32X`), USB-connected
Capture command: `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>`
Display: 1440 × 2733 pixels, portrait. Captures show the installed app.

## Behavior and visual evidence

- `device-current.png` — Florence selected. The warm umber Lora inscription appears centered on the ivory tower face and bends with the tank's shallow curve.
- `winston-salem.png` — Winston-Salem selected. It fits as one centered line inside the inscription band.
- `san-cristobal-de-la-laguna.png` — San Cristóbal de La Laguna selected. The accented long name fits as one centered line inside the band.
- `selector-after-inscription-tap.png` — tapped the inscription for San Cristóbal de La Laguna; the Locations selector opened. The UI tree exposed the selector and the selected place name.
- `selected-time-scrub.png` — after a horizontal swipe in the forecast timeline, selected time moved to Saturday, December 5 at 3:58 PM GMT. The scene's wall reader updated from the pre-swipe Thursday, December 3 at 9:02 PM GMT capture (60°, Cloudy or overcast) to 65°, Mostly sunny. Its accessible scene description and timeline description reported the new selection.

The location-label accessibility action was observed as `Choose location for <selected name>` before activation and the selector opened after the tap.

## Verification

- `python scripts/dev.py run --serial 8AKY0M32X` — passed earlier in this cycle; built, installed, and launched the app on the connected Pixel.
- Installed city-name, selector, and focused timeline-scrub states — captured and inspected on-device on 2026-12-03.
- `python scripts/dev.py workflow` — passed after the approval record update; rerun at final closeout.
- `git diff --check` — passed at final closeout; staged diff check also passed after approval boards and report were added.

## Limits

This slice checks the installed Pixel 3 XL states listed above. RTL, TalkBack, motion settings, other devices, and broad system acceptance were not assessed. Device captures are retained locally under this directory; `.codex/test-artifacts/*` is gitignored by repository policy.
