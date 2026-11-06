# Kuruma

Minecraft `1.21.11` Fabric client. Clean-room port of Soup Visuals 3.0.0-beta visual identity.

## Status

Pre-alpha. Phase 0 infrastructure is in place:

- Gradle `9.8.1`, Loom `1.15.5` (ADR-0001 fallback), Java `21`, Mojang mappings.
- Modules: `kuruma-api`, `kuruma-core`, `kuruma-hooks`, `kuruma-render`, `kuruma-features-client`; optional `kuruma-devtools`.
- Single release bundle with nested module JARs (`META-INF/jars/*`).
- Settings DSL and atomic JSON config (`config/kuruma/client.json`, `schemaVersion` 1).
- Modern GUI pipelines: `kuruma:pipeline/gui_solid`, SDF rounded `kuruma:pipeline/sdf_rect`, and batched text `kuruma:pipeline/gui_text`.
- Bundled Inter/Inter Bold atlases with Soup-compatible sizes (`14` = 7 GUI pixels); one render state per string, one quad per glyph.
- Hooks-side `GuiRenderBridge` with GUI scissor propagation via access widener.
- `F003 Language` data/config/localization layer is implemented; GUI parity is pending.
- `F005 Theme` settings/palettes/`ThemeService` layer is implemented; GUI parity is pending.
- Feature lifecycle and client tick hook verified in a dev client and in a clean-client bundle smoke test.

`0/50` features are parity-proven. Next: GUI integration for Language and Theme, then the first GUI/HUD feature.

## Build

Prerequisites: JDK 21.

```powershell
.\gradlew.bat build
.\gradlew.bat bundleJar
.\gradlew.bat :modules:hooks:runClient
.\gradlew.bat :modules:devtools:runClient
```

`build` runs module tests and validates the bundle. `bundleJar` writes `build/libs/kuruma-0.1.0.jar`. Module selection for the bundle is controlled by `modules.json` or `-Pmodules=:modules:api,:modules:core,:modules:hooks,:modules:render,:modules:features-client`. The optional `:modules:devtools` module is excluded by default; include it explicitly for the render smoke overlay:

```powershell
.\gradlew.bat bundleJar -Pmodules=:modules:api,:modules:core,:modules:hooks,:modules:render,:modules:features-client,:modules:devtools
```

The release bundle is smoke-tested by placing it in a clean Fabric client's `mods/` directory. Fabric Loader must report `kuruma` with nested `kuruma_api`, `kuruma_core`, `kuruma_features_client`, `kuruma_hooks` and `kuruma_render`. A successful smoke run also logs:

```text
Kuruma core initialized with 1 feature(s)
Kuruma client tick hook active
```

The devtools run (`:modules:devtools:runClient`) loads the full dev stack, including `kuruma-features-client` and the render smoke overlay. The hooks run (`:modules:hooks:runClient`) is the minimal core/render/hooks path. The bundle smoke is the release path and must be repeated for every bundle change.

## Config

Path: `config/kuruma/client.json` under the Fabric config directory.

```json
{
  "schemaVersion": 1,
  "features": {
    "<featureId>": {
      "<settingId>": "<typed value>"
    }
  },
  "hudPositions": {}
}
```

Settings are typed and validated by `kuruma-api`; `kuruma-core` persists them. For example, `features.language.language` accepts `EN_US` or `RU_RU`. Writes are debounced (1 s), serialized on a dedicated IO thread and performed through a temporary file plus an atomic move. Unknown keys and unknown feature sections are preserved. A file with a newer `schemaVersion` is treated as read-only and is never overwritten.

## Source of truth

- **Visual/behavior canon:** `Pa-dej/soup-visuals-beta-3.0.0` (Soup Visuals 3.0.0-beta, MC 1.21.4).
- **Architecture reference:** `Holo_Visuals_RECODE` (MC 1.21.4) — contracts and module ideas only.
- **Forbidden:** `LinkenVisuals` — no code, assets, patterns or configs.

## Mandatory documents

- [Documentation index](Docs/README.md)
- [Project Constitution](Docs/000__PROJECT_CONSTITUTION.md) - frozen requirements, verbatim quotes, architecture, packaging, parity rules.
- [Architecture](Docs/001__ARCHITECTURE.md) - modules, dependencies, bundle packaging, lifecycle, config.
- [Visual Parity](Docs/002__VISUAL_PARITY.md) - 1:1 with Soup, golden screenshots, acceptance criteria.
- [Render Stack](Docs/003__RENDER_STACK.md) - Blaze3D 1.21.11, pipelines, batching, blur, performance.
- [Parity Matrix](Docs/PARITY_MATRIX.md) - 50 features, priorities, statuses.
- [Parity Constants](Docs/PARITY_CONSTANTS.md) - registry of visual constants.
- [Shader Inventory](Docs/SHADER_INVENTORY.md) - all Soup shaders and their port status.
- [Agent Prompt](Docs/AGENT_PROMPT.md) - master prompt for AI implementers.
- [Session Bootstrap Prompt](Docs/SESSION_BOOTSTRAP_PROMPT.md) - task-agnostic prompt for any new chat.
- [ADR-0001: Platform & Toolchain](Docs/ADR/0001-platform-and-toolchain.md) - accepted versions and mapping decision.
- [ADR-0002: RenderPipeline registration](Docs/ADR/0002-render-pipeline-registration.md) - proposed lazy pipeline compilation and first GUI primitive.

## Hard rules

1. Default-settings visuals must be 1:1 with Soup Visuals.
2. Java code must be rewritten from scratch; only colors and unavoidable visual constants may be carried over.
3. All Soup shaders and visual assets are ported and adapted to 1.21.11.
4. Architecture is modular JARs; the release is one bundle JAR with nested module JARs.
5. Rendering uses the modern 1.21.11 Blaze3D stack; no legacy `RenderSystem.setShader` / `BufferRenderer` / shader JSON.
6. Performance is GPU-bound with zero unnecessary draw calls, zero per-frame allocations in hot paths, and no full-screen blur every frame.
