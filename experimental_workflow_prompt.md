# Experimental workflow prompt

Use the repository skills and `AGENTS.md`, with no mandatory stage order or approval gates. The scope and actions in this prompt authorize the work below.

Discuss the next slice with me interactively. Resolve the intended behavior and any product choices together before implementation. Then inspect, plan, implement, and use focused tests/checks for that slice. If a focused check fails, diagnose it, make an in-scope correction, and rerun it until it passes or a concrete blocker is found.

After implementation, create behavior and visual boards when they help explain the actual change; visual boards are needed only when appearance is part of the slice. Document the evidence and limitations, review the change set, then commit and push to the current branch's configured upstream. Verify the commit and push result. Continue to the next slice we discussed and repeat this loop without waiting for stage approvals. Ask me only when a material product choice or missing input prevents safe progress, or when the next action would exceed this prompt's scope.

Let's discuss moving the location label, data, and button functionality to the top of the mural just under the light where the blue and orange border touch. Touching the name should initiate the location search view. How many steps does it take?
