# OX-FIX.5 UI artwork board

![Unplaced fixture text and accessible meaning](ui-artwork-board.png)

Editable source and vector render: [`ui-artwork-board.svg`](ui-artwork-board.svg); PNG render: [`ui-artwork-board.png`](ui-artwork-board.png).

This source-derived schematic shows the visual text and accessible strings returned by representative fixture definitions: hourly temperature and rain, daily high, sunrise, and moon phase. The displayed values and support labels come from the synthetic catalog in `SceneDataFixtureDefinitionTest`. Separate missing and unsupported examples show the copy and null presentation value returned for those states.

OX-FIX.5 defines unplaced data. The cards are not an installed screenshot, current app UI, or Park composition, and no app surface consumes them. OX-FIX.6 owns scene selection and placement. The board format follows the historical paired behavior/UI documentation in `0ec8af9`; `66d0ac2` and `6365d51` are references for editable vector-source and render conventions.
