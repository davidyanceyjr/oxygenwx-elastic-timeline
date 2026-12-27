# Scene-pack manifest decoder

OX-PACK.3 decodes one bounded `manifest.json` stream into either the existing
typed manifest-v2 value, a typed manifest-v3 declaration, or a bounded
rejection. The decoder treats JSON as declarative data. It does not inspect ZIP
resources, execute pack-supplied behavior, or change app state.

## Version dispatch

The decoder first reads at most 16 KiB and scans the JSON with a maximum depth
of 4 and 256 tokens. A top-level exact integer `manifestVersion: 2` or
`rendererPolicyVersion: 1` routes immediately to the existing v2 parser. That
parser keeps its depth-4 and 128-token limits, schema, validation order, and
Jackson byte-encoding behavior. It accepts only the `(2,1)` pair.

Without a v2 signature, the complete input must be well-formed UTF-8. The exact
`(3,2)` pair selects the v3 parser, which has depth 4 and 256-token limits.
Other complete integer pairs reject as unsupported versions. Preflight does
not accept a declaration: the selected parser still checks the complete input,
including duplicate keys and trailing content.

| Input after bounded preflight | Result |
| --- | --- |
| `manifestVersion: 2` or `rendererPolicyVersion: 1` | Existing v2 parser; only `(2,1)` can accept. Mixed pairs keep the v2 parser's shape and rejection order. |
| Exact `(3,2)` pair, no v2 signature, valid UTF-8 | Closed v3 parser. A v2-shaped object with this pair is invalid. |
| Complete unsupported integer pair, no v2 signature, valid UTF-8 | `UNSUPPORTED_VERSION`. |
| Missing or wrongly typed version field, no v2 signature | `INVALID_MANIFEST` when the JSON is otherwise complete and valid UTF-8. |
| Invalid JSON, duplicate key, trailing content, or non-UTF-8 input before a non-v2 result | `MALFORMED_JSON`, unless a byte, depth, or applicable token limit is reached first. |
| Byte/depth limit, selected parser-token limit, or unclassified syntax after crossing 128 preflight tokens | `LIMIT_EXCEEDED`. |

## Accepted declarations

Manifest v2 retains the closed First City envelope: `manifestVersion: 2`,
`worldDefinitionRef: first-city`, `engineCompatibility: 1`,
`rendererPolicyVersion: 1`, the required capability
`first-city.canopy.image-png`, and one PNG asset reference. Its existing path
syntax and typed `ScenePackManifest` result remain unchanged.

Manifest v3 returns `AcceptedV3(ScenePackManifestV3)`. The typed value contains
the exact identity fields, required and optional capability lists, four asset
references, canvas, named Background/Middleground/Foreground bindings, the
Foreground receiver and half-open bounds, and an optional fixed sky profile.
Collections in the accepted value are unmodifiable copies.

The v3 decoder checks the closed root and nested object shapes, exact JSON
types and integer spellings, ASCII identifier and path rules, `image/png`,
lowercase SHA-256 syntax, unique reference IDs and paths, exact capability
sets, and the fixed `(3,2)` policy declaration. All three named planes and the
receiver must resolve to distinct references, and every reference is used
once. Canvas and receiver geometry must be within the contract bounds. The
only optional behavior is `world.sky.fixed-tint` with the exact fixed ARGB
pair; its profile is present exactly when that capability is declared.

For v3, a non-integer or missing `engineCompatibility` is
`INVALID_MANIFEST`; an integer other than `1` is `UNSUPPORTED_VERSION`. A
well-shaped unknown required or optional capability is
`UNSUPPORTED_CAPABILITY`. Wrong array shapes, duplicate entries, invalid
references, and geometry errors are `INVALID_MANIFEST`. Rejections return no
partial declaration.

## Limits and rejection categories

| Category | Conditions |
| --- | --- |
| `MALFORMED_JSON` | Invalid JSON syntax, duplicate member names, trailing JSON content, invalid UTF-8 on a non-v2 path, or valid non-UTF-8 encoding on a non-v2 path. |
| `INVALID_MANIFEST` | Wrong root or field shape/type, missing/null/extra members, invalid identity/reference values, invalid geometry, or inconsistent sky declaration. |
| `UNSUPPORTED_VERSION` | Unsupported version pair, or a v3 integer `engineCompatibility` other than `1`. |
| `UNSUPPORTED_CAPABILITY` | Unknown or unsupported required/optional capability ID in its valid field shape. |
| `LIMIT_EXCEEDED` | More than 16 KiB, depth over 4, the selected parser's token cap, or unclassified syntax after the 128-token preflight threshold. |
| `INPUT_READ_FAILURE` | Reading the caller-supplied stream fails before bounded input is complete. |

The decoder does not close the supplied stream. A read failure discards partial
bytes. The v2 parser has a 128-token cap; preflight and the v3 parser each have
a 256-token cap.

## Resource and runtime handoffs

The current `ScenePackResourceValidator` is a v2 consumer. It rejects an
`AcceptedV3` result as `MANIFEST_REJECTED` immediately after reading
`manifest.json`, before reading declared PNG members. PACK.4 owns v3 archive
membership, path confinement, resource limits, PNG metadata, and exact-byte
digest checks. A schema-valid v3 declaration still does not establish a
trusted runtime mapping: RUN.3 owns pre-activation rejection and proof of the
`registered-multi-plane` composition mapping.
