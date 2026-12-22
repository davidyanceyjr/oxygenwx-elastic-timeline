# OX-ATM.4 implementation evidence (cycle 228)

## Build and install

- PASS — `./gradlew :app:assembleDebug` (debug APK assembled).
- PASS — `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` (installed on Pixel 3 XL, serial `8AKY0M32X`, Android 12, 1440 × 2960 at 560 dpi).
- PASS — `git diff --check`.
- NOT RUN — automated tests; the approved plan excludes them absent separate authorization.

## Documentation boards

- `behavior-board.dot` is the editable source; `behavior-board.svg` and `behavior-board.png` are its renders. The accompanying `behavior-board.md` describes actual scene data flow and preserved renderer boundaries.
- `ui-artwork-board.svg` is the editable layout source; `ui-artwork-board.png` is the render. `ui-artwork-board.md` identifies each installed capture and its proof limits. It embeds actual source captures from this evidence directory.
- `active-window-motion.md` summarizes the live-catalog calculation and `active-window-motion.csv` contains all 672 interval records and every wrap crossing.

## Installed observations

`wind-supported-before.png` and its UI hierarchy record a visible Park overcast state at 8:57:21 PM MST on December 21 in Phoenix. The selected 9 PM source point reports southwest wind at 7 mph; the picker recorded the active catalog as LIVE, source fresh. All three established cloud roles are visible. The canonical source point at 9 PM is 10.5 km/h from 234° (displayed as SW 7 mph). The approved formula gives eastward role rates of 0.007645211, 0.010193614 and 0.012742018 scene widths/hour. This is the installed supported directional state.

`park-reentry-before.png` and `park-reentry-after.png` record the same selected instant, Wednesday October 28 at 2:00 PM CDT, across exit/re-entry to Park. The selected state is `MOSTLY_CLOUDY`; the installed reading reports wind unavailable and 0 mph, so this sequence exercises the approved fallback. ImageMagick `compare -metric AE` reported 0 differing pixels, and the PNG SHA-256 hashes match. This confirms identical Park pixels after re-entry for that fallback state.


`supported-reentry-before.png` and `supported-reentry-after.png` show the same installed Park state before and after navigating away and returning: Tuesday, December 22 at 12:00 AM MST; cloudy or overcast; SW 11 mph; all three cloud roles visible. Both UI hierarchy dumps retain the exact selected time and wind reading. Raw PNGs differ only in the status-bar clock; after cropping away the top 170 pixels, `compare -metric AE` reports 0 differing pixels over the rest of the screen.

The installed app was relaunched after the final build/install. `installed-current.png` is only the app's saved-forecast startup transition and is not acceptance evidence.

## Source-derived motion contract

The implementation carries `windSpeedKph` and `windDirectionDegrees` as independent `ScenePoint<Double>` values, retaining expected slot, source-valid time, value and support evidence. `SemanticSceneGenerator` precomputes one finite Park motion track from the active catalog window before rendering. Park drawing consumes only the evaluated normalized offsets; it performs no catalog/source lookup and uses no wall-clock value.

The precomputation pairs independently supported speed and direction points in chronological order when their source-valid times differ by at most 3600 seconds; each input point is consumed at most once, and the pair is placed at the later source-valid time. An unpaired or stale point leaves the fallback policy in force. For each paired point, the horizontal base rate is `min(speedKph, 50) / 50 × 0.06 × -sin(windFromDegrees)`. Layer multipliers are 0.75, 1.0 and 1.25, followed by a ±0.06 clamp. A 50 km/h wind from 270° therefore gives rightward rates of 0.06, 0.06 and 0.06 scene widths/hour after the cap. A 50 km/h wind from 90° gives −0.06 for each layer. Supported zero speed returns zero for all layers. Missing/unsupported pairs use the existing role rates 0.085, −0.035 and 0.12 widths/hour.

The active-window-start offsets are zero. Each interval adds `rate × elapsedHours` to the prior unwrapped position; transitions preserve the accumulated value, and drawing wraps each result with `value − floor(value)`. Thus wrap is continuous modulo one track width. The precomputation iterates the finite supported speed and direction point sequences once after their bounded hourly ordering (O(N)); selected-time evaluation reads the prebuilt segments.

## Active-window calculation record

`active-window-motion.md` summarizes the actual installed Phoenix live catalog and links to `active-window-motion.csv`, which contains all 672 hourly interval inputs, independent source times, rates, accumulated unwrapped offsets, wrapped endpoints, and all 27 layer wrap crossings. The captured 28-day window had 672 expected speed slots and 672 expected direction slots, all non-null and paired; this window contains 670 non-calm points and 2 valid calm points, with no gap/fallback intervals. The record includes the exact installed selected point shown in the supported re-entry captures.

## Completion notes

The supported-wind same-instant Park re-entry comparison is complete. The full app-content crop is pixel-identical after status-bar exclusion. The fallback route remains documented by the earlier re-entry pair. No automated tests were run; the approved plan excludes them. The owner approved the behavior and UI/artwork boards at Gate 2. The package is prepared for Gate 3 publication review; publication remains pending.
