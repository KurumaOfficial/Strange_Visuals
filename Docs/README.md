# Документация Kuruma

Единый индекс. Все документы обязательны к прочтению перед изменением кода.

| # | Документ | Статус | Назначение |
|---|---|---|---|
| 000 | [Project Constitution](000__PROJECT_CONSTITUTION.md) | `FROZEN` | Дословные требования, границы копирования, запреты |
| 001 | [Architecture](001__ARCHITECTURE.md) | `FROZEN` | Модули, зависимости, bundle, lifecycle, конфиг |
| 002 | [Visual Parity](002__VISUAL_PARITY.md) | `FROZEN` | 1:1 с Soup, golden screenshots, критерии приёмки |
| 003 | [Render Stack](003__RENDER_STACK.md) | `FROZEN` | Blaze3D 1.21.11, пайплайны, батчинг, blur, производительность |
| — | [Parity Matrix](PARITY_MATRIX.md) | `ACTIVE` | 50 фич, приоритеты, статусы |
| — | [Parity Constants](PARITY_CONSTANTS.md) | `ACTIVE` | Реестр визуальных констант |
| — | [Asset Inventory](ASSET_INVENTORY.md) | `ACTIVE` | Источники и статус визуальных ассетов |
| — | [Shader Inventory](SHADER_INVENTORY.md) | `ACTIVE` | Все шейдеры Soup и их статус порта |
| ADR-0001 | [Platform & Toolchain](ADR/0001-platform-and-toolchain.md) | `ACCEPTED` | Версии, Loom, Gradle, маппинги, bundle |
| ADR-0002 | [RenderPipeline registration](ADR/0002-render-pipeline-registration.md) | `PROPOSED` | Ленивая компиляция пайплайнов и первый GUI-примитив |
| ADR-0003 | [Build variants & performance budget](ADR/0003-build-variants-and-performance-budget.md) | `ACCEPTED` | Release/debug bundle, правило «железо без потери визуала» |
| ADR-0004 | [MultiSelect setting](ADR/0004-multiselect-setting.md) | `ACCEPTED` | Новый тип настройки для HUD-компонентов |
| ADR-0005 | [Vanilla HUD suppression](ADR/0005-vanilla-hud-suppression.md) | `ACCEPTED` | Сервис скрытия vanilla-слоёв HUD |
| 005 | [Debug API & MCP](005__DEBUG_API.md) | `ACTIVE` | HTTP/MCP, per-frame logs, screenshots, AI-автоматизация |
| — | [Agent Prompt](AGENT_PROMPT.md) | `ACTIVE` | Мастер-промт для AI-исполнителей |
| — | [Session Bootstrap Prompt](SESSION_BOOTSTRAP_PROMPT.md) | `ACTIVE` | Универсальный промт для нового чата, без конкретной задачи |

## Порядок чтения

1. `000` — понять, что можно и что нельзя.
2. `001` — понять, как устроен проект.
3. `002` — понять, как доказывается 1:1.
4. `003` — понять, как устроен рендер.
5. `PARITY_CONSTANTS` / `SHADER_INVENTORY` — рабочие реестры.

## Правило изменений

- `FROZEN`-документы меняются только через ADR.
- `ACTIVE`-реестры обновляются по мере порта, но каждая запись должна иметь источник.
- Любое отклонение от конституции — только письменный ADR.
