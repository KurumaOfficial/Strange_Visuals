# Kuruma Visuals

Minecraft `1.21.11` Fabric client. Clean-room Soup Visuals 3.0.0-beta visual identity, rebuilt on a
modular architecture with real GUI/HUD theme switching and a custom main menu.

## Status

**Architecture reset.** This branch intentionally contains no implementation. It is the bootstrap for
a from-scratch rebuild.

Read **[`MASTER_PROMPT.md`](MASTER_PROMPT.md)** first. It is the normative build contract: module
architecture, API contracts, settings/config, render stack, GUI Theme 1/2, HUD Theme 1/2,
`StyleSwitcher`, main menu, 50-feature catalogue, performance budgets, test protocol, phase gates and
acceptance criteria.

The repository URL, branch map, full required-reading list and reading order are in
**`MASTER_PROMPT.md` §0.0**. The access checklist is §0.0.9; do not start Phase 0 without it.

## Branch map

| Branch | Commit | Contents |
|---|---|---|
| `main` | this bootstrap | master prompt + audit + README only |
| `limbo` | `90244af` | previous 1.21.11 implementation: 49 features, 448 runtime settings, Theme 1, 17 HUD renderers, config, debug API, tests, goldens |
| `legacy` | `aa3217d` | legacy Holo RECODE 1.21.4: 16 modules, theme/HUD/main-menu APIs, docs |

`limbo` is the behavioural reference for features, Theme 1 and HUD renderers. `legacy` is the
architectural reference for the style registry, HUD fallback and main menu. Do not copy
Yarn/1.21.4 code.

## Reference hierarchy

- **SOUP** — reference for the first GUI/main-menu style, the first HUD style, the assets and the
  initial base feature set. It is the visual/functional source of the default experience; it is not
  the architecture to copy.
- **Holo RECODE** — an unfinished recode of the same 1.21.4 generation. It is an architectural and
  behavioural reference, not a finished product and not the target version.
- **Kuruma** — the new `1.21.11` build with a clean modular architecture, real theme switching, a real
  main menu, ideal code quality and measured optimisation.

## Byte audit

[`Docs/000__LEGACY_VS_CURRENT_BYTE_AUDIT.md`](Docs/000__LEGACY_VS_CURRENT_BYTE_AUDIT.md) records the
SHA-256/file comparison between `legacy` and the previous `main`:

- 117 byte-identical file pairs, **all binary assets** (90 PNG, 25 OGG, 2 OTF);
- **zero** shared Java, Markdown, JSON or shader files;
- 71 distinct current files carried byte-for-byte;
- 0 common fully-qualified class names;
- the previous tree had 49 features / 448 runtime settings but only 1 GUI theme, 0 HUD themes and no
  main menu.

Raw inventories and match lists are in [`Docs/audit/`](Docs/audit/).

## Target

- Minecraft `1.21.11`, Fabric Loader `0.20.1`, Fabric API `0.141.6+1.21.11`, Loom `1.15.5`,
  Gradle `9.8.1`, Java 21, Mojang mappings.
- 12 Gradle modules: `api`, `render`, `core`, `hooks`, `features-client`, `features-hud`,
  `themes-gui-1`, `themes-gui-2`, `themes-hud-1`, `themes-hud-2`, `mainmenu`, `devtools`.
- 50 features / 450 runtime settings (49 Soup features + `StyleSwitcher`).
- 2 complete GUI themes, 2 complete HUD themes, custom main menu and loading screens.
- Default Soup visuals at pixel parity; alternative themes are complete, not stubs.
- Release bundle without devtools; debug bundle with the local HTTP/MCP harness.

## Build

The implementation is built in the phase order in `MASTER_PROMPT.md` §23. Do not start with features
or themes before the API, settings, config, render stack and core lifecycle gates pass.

## Rule

No fake stubs, no empty themes, no invented parity claims. Every visual or performance claim must
have a screenshot, diff, frame sample or profile committed under `tests/evidence/`.
