# Backlog

Открытые вопросы и сознательно отложенное. Закрытый пункт удаляется, а результат переносится в
журнал фаз или в ADR.

## Решения владельца

| № | Вопрос | Почему важно |
|---|---|---|
| B-03 | **Коммит и пуш.** Из сессии Claude они недоступны: оболочка на компьютере не запускается (выключена аппаратная виртуализация), GitHub-аккаунт к Claude не привязан. Сейчас коммит делает владелец — сам или через свой OpenCode, вставляя готовый текст запроса. Автоматический канал от Claude к OpenCode не построен: среда Claude отклонила эту операцию | Чтобы Claude пушил сам на каждом гейте, нужен один из двух путей: привязать GitHub-аккаунт или включить виртуализацию |

## Проверки

| № | Что | Когда |
|---|---|---|
| B-02 | Запустить `kuruma-0.1.0.jar` (три модуля) на чистом Fabric 1.21.11. Подтвердить: загрузку `kuruma`, `kuruma_api`, `kuruma_core`, `kuruma_hooks`; применение обоих миксинов; строку `Kuruma runtime ready`; появление `config/kuruma/client.json` после выхода; отсутствие ошибок при выходе | до фазы 4: миксины впервые попали в бандл и ни разу не запускались |
| B-07 | Сверить Приложение A `MASTER_PROMPT.md` с исходниками SOUP: id, типы, дефолты, диапазоны, списки опций. Документ написан ИИ и не вычитывался | перед фазой 4, по каждой функции |
| B-09 | CI: `gradlew build` на Linux. Windows проверен в сессиях 3 и 4 | после пуша гейта фазы 3 |
| B-14 | Прогрев рендера на живом клиенте: в логе `Render ready: N usable pipeline(s), 0 degraded`, без ERROR про пайплайны и шейдеры | вместе с B-02 |
| B-13 | Генератор атласов `tools/FontAtlasGenerator.java` и происхождение исходных TTF: без него 22 атласа в `render` невоспроизводимы | до фазы 5, где текст впервые виден |
| B-15 | Отдельный проект `devrun` (Loom + `modRuntimeOnly` на все модули): `runClient` одного модуля не видит рантайм-зависимости других, поэтому в дев-клиенте пока нельзя запустить весь стек разом | до первой профилировки полного клиента |

## Отложенный код

| № | Что | Условие появления |
|---|---|---|
| B-04 | Типы настроек `DOUBLE`, `GROUP`, `BUTTON` | первая функция, которой они нужны (`ADR/0003`) |
| B-05 | `ServiceRegistry.registerLazy` | первый сервис, которому нужна ленивая инициализация |
| B-08 | Fabric API | первый модуль, который его использует (`ADR/0001`). Клавиша меню его не требует: читается сырой код GLFW |
| B-11 | Реализация `MenuService` и экран клиента | первый стиль GUI, фаза 5 (`ADR/0006`) |
| B-12 | Диспетчер привязок функций в `ClientInput` | первый модуль функций, фаза 4 |

## Чтение перед фазами

B-06. Осталось прочитать; читается перед указанной фазой.

| Документ | Перед фазой |
|---|---|
| `limbo:Docs/003__RENDER_STACK.md`, `SHADER_INVENTORY.md`, `ASSET_INVENTORY.md`, `ADR/0002` | 2 |
| `legacy:Docs/Recode_Progres/002__SHADER_REGISTRATION_PLAN.md` | 2 |
| `legacy:Docs/FILE_CHECKLIST.md`, `Recode_Progres/002__FEATURE_TRANSFER_REGISTRY.md`; `limbo:Docs/PARITY_MATRIX.md` | 4 |
| `legacy:Docs/ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md`, `Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md`; `limbo:Docs/PARITY_CONSTANTS.md`, `002__VISUAL_PARITY.md`, `ADR/0005-vanilla-hud-suppression.md` | 5 |
| `limbo:Docs/005__DEBUG_API.md` | 8 |
| `limbo:Docs/000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`, `AGENT_PROMPT.md`, `SESSION_BOOTSTRAP_PROMPT.md`; `legacy:Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md` | 9 |
