# UI development workflow

Use the user's prompt and `AGENTS.md` as the active task authority. There is no required stage order: choose and combine repository skills according to the work, and keep moving through the authorized scope. At handoffs, carry only the objective, relevant inputs, outputs, verification, open items, and next action in the active conversation or an existing checkpoint.

For a UI slice, a useful set of operations may include clarifying the intended behavior, inspecting the owning code, implementing a focused change, running slice-focused checks, building or installing the app, capturing affected states, inspecting interactions and readability, and documenting the actual result. Reorder, repeat, or omit operations when the evidence and task make that appropriate. A board can explain behavior or appearance when useful; it is not a prerequisite.

Design-slice checks compare supplied forecast values and categories with their intended presentation. They do not independently evaluate meteorological plausibility. Do not add RTL, TalkBack, or broad system/environment matrices to design slices. Assign cross-cutting system acceptance to a dedicated roadmap slice explicitly designated `TEST`. Product-level accessibility and compatibility requirements remain part of the product; dedicated `TEST` slices establish their broad acceptance.

`python scripts/dev.py workflow` checks the repository scaffold and available
skill contracts. Historical cycle and approval records remain available for
reference, but they do not control new work. The task prompt authorizes the
named changes and checks; when it includes commit and push, inspect the final
change set, publish to the named destination, and verify the result without an
additional approval record. Keep publication failure visible in the final
status and continue independent authorized work.

Run focused checks for the affected slice as a normal part of the task. Add
broader accessibility, compatibility, or environment matrices when the change
touches those concerns or the prompt asks for them. `python scripts/dev.py
contract` validates isolation and architecture guards. The `test`, `build`,
`lint`, `run`, and `screenshot` commands are Gradle/adb entry points. Run the
commands relevant to the slice, report their exact results, and repeat focused
checks after corrections. `build` and `run` accept a debug/release variant;
`run` also accepts a device serial and activity. An unsigned release APK cannot
be installed by `run`. `screenshot` captures the actual current device display;
it requires a requested state description and output path, and can write JSON
capture metadata. It does not navigate the UI to that state.

## Available implementation review tools

The current development setup has X display `:0` and a Pixel test device. Show non-terminal visual artifacts to the user with `feh`, setting the display explicitly, for example `DISPLAY=:0 feh --auto-zoom path/to/board.svg` or `DISPLAY=:0 feh --auto-zoom path/to/image.png`; do not rely on `$DISPLAY` being set. Check that Android devices are connected and authorized with `adb devices -l`. Device availability can change between sessions, so confirm it before planning installed review.

Debug builds include three synthetic forecast profiles for implementation review: a short rain event, a clear-to-storm progression, and an extended cold/cloud/wind/snow progression. They are isolated from the normal sample forecast and are not included in release builds. Build and install the debug app with `python3 scripts/dev.py run`, then open the debug profile picker on the connected device:

```bash
adb shell am start -n com.oxygen.weather.timeline/.data.debug.DebugForecastActivity
```

Choose a profile and scrub the loaded forecast using the regular timeline. For an installed screenshot, set the requested visible state on the connected device, then use `python3 scripts/dev.py screenshot --serial <device-serial> --state "<visible state and interaction condition>" --output .codex/test-artifacts/<cycle-id>/<name>.png --metadata .codex/test-artifacts/<cycle-id>/<name>.json`. The command returns the actual image path and available device/build metadata; it reports capture failures instead of creating a placeholder. Keep original captures and observations separately from boards. An X display can support window-level inspection; it does not replace installed device evidence for visual or interaction acceptance.

The debug profile definitions live under `app/src/debug/`. Earlier DFM profile coverage is recorded in `.codex/history/`; inspect the current source for available profiles. Build/preview availability alone is not visual acceptance: follow the installed states and interaction checks required by the current slice. A design slice does not establish app-wide system acceptance.
