# UI development workflow (derived from oxygenWX)

For one bounded design or implementation slice, use the sequence below as a useful route through the work, not as a mandatory order for skill calls. Each skill has its own input/output contract and can be selected, repeated, or combined as the evidence requires. At each handoff, record the inputs, outputs, verification, open items, and next action in the existing checkpoint (or the active conversation if no cycle is open). This lets the next operation correct or narrow the work without creating another owner gate.

For one bounded design or implementation slice:

```
specify the scoped visual/touch objective
  -> review owning UI and presentation code
  -> implement one bounded change
  -> run focused checks for the slice's values and behavior
  -> compile the debug app when required by the plan
  -> install and capture the affected states when visual acceptance requires it
  -> inspect directly affected interactions and readability
  -> inspect diff and close the plan with scoped evidence
```

Design-slice checks compare supplied forecast values and categories with their intended presentation. They do not independently evaluate meteorological plausibility. Do not add RTL, TalkBack, or broad system/environment matrices to design slices. Assign cross-cutting system acceptance to a dedicated roadmap slice explicitly designated `TEST`. Product-level accessibility and compatibility requirements remain part of the product; dedicated `TEST` slices establish their broad acceptance.

`python scripts/dev.py workflow` validates the project scaffold and current
cycle pointer, roster, checkpoint, dependencies, and roadmap status. Legacy
schema-version-1 cycles retain their board-first checks. A cycle explicitly
using the three-gate profile validates Gate 1 plan approval before activation,
Gate 2 approval of the implementation audit and documentation package before
publication, and Gate 3 approval against the complete Git change set, exact
human-readable commit message, and destination. The commit message should let
a maintainer understand what changed and how it affects the project. Use
`python scripts/dev.py workflow --publication-check --cycle <cycle-id>` before
a three-gate commit/push; a failed push remains publication-pending.
Record owner rejection feedback with the cycle tracker's `reject-plan`,
`reject-board`, and `reject-publication` commands; use
`reject-board --implementation-defect` when review requires implementation
and verification again within the approved plan.

The three gates preserve owner control at the consequential boundaries: agree
on the plan before implementation, audit actual work against that plan and
review its documentation package, then review the exact package and publication
details. Skill execution and correction between these gates do not require
separate owner approvals. A material scope or design change returns to Gate 1.
`python scripts/dev.py contract` validates isolation and architecture guards.
`python scripts/dev.py test/build/lint/run/screenshot` are Gradle/adb entry points. Run only commands authorized by the bounded slice and task. `build` and `run` accept a debug/release variant; `run` also accepts a device serial and activity. An unsigned release APK cannot be installed by `run`. `screenshot` captures the actual current device display; it requires a requested state description and output path, and can write JSON capture metadata. It does not navigate the UI to that state.

## Available implementation review tools

The current development setup has X display `:0` and a Pixel test device. Show non-terminal visual artifacts to the user with `feh`, setting the display explicitly, for example `DISPLAY=:0 feh --auto-zoom path/to/board.svg` or `DISPLAY=:0 feh --auto-zoom path/to/image.png`; do not rely on `$DISPLAY` being set. Check that Android devices are connected and authorized with `adb devices -l`. Device availability can change between sessions, so confirm it before planning installed review.

Debug builds include three synthetic forecast profiles for implementation review: a short rain event, a clear-to-storm progression, and an extended cold/cloud/wind/snow progression. They are isolated from the normal sample forecast and are not included in release builds. Build and install the debug app with `python3 scripts/dev.py run`, then open the debug profile picker on the connected device:

```bash
adb shell am start -n com.oxygen.weather.timeline/.data.debug.DebugForecastActivity
```

Choose a profile and scrub the loaded forecast using the regular timeline. For an installed screenshot, set the requested visible state on the connected device, then use `python3 scripts/dev.py screenshot --serial <device-serial> --state "<visible state and interaction condition>" --output .codex/test-artifacts/<cycle-id>/<name>.png --metadata .codex/test-artifacts/<cycle-id>/<name>.json`. The command returns the actual image path and available device/build metadata; it reports capture failures instead of creating a placeholder. Keep original captures and observations separately from boards. An X display can support window-level inspection; it does not replace installed device evidence for visual or interaction acceptance.

The debug profile definitions live under `app/src/debug/`. The available profiles and their coverage are tracked in the DFM workstream in `docs/ROADMAP.md`. Build/preview availability alone is not visual acceptance: follow only the slice-local installed states and interaction checks in the bounded plan. A design slice does not establish app-wide system acceptance.
