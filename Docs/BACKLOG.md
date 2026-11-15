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
| B-02 | Запустить `kuruma-0.1.0.jar` на чистом Fabric 1.21.11 и подтвердить загрузку трёх модов | до начала фазы 3 |
| B-07 | Сверить Приложение A `MASTER_PROMPT.md` с исходниками SOUP: id, типы, дефолты, диапазоны, списки опций. Документ написан ИИ и не вычитывался | перед фазой 4, по каждой функции |
| B-09 | CI: `gradlew build` на Windows и Linux | после пуша первого гейта |
| B-10 | Получить ветку `limbo` целиком в рабочую среду Claude: из локального `.git` удалось извлечь только её документацию. Нужен файл `git bundle create kuruma-refs.bundle origin/limbo origin/legacy` | до фазы 5: там нужны эталонные снимки из `tests/golden` |

## Отложенный код

| № | Что | Условие появления |
|---|---|---|
| B-04 | Типы настроек `DOUBLE`, `GROUP`, `BUTTON` | первая функция, которой они нужны (`ADR/0003`) |
| B-05 | `ServiceRegistry.registerLazy` | первый сервис, которому нужна ленивая инициализация |
| B-08 | Fabric API | первый модуль, который его использует (`ADR/0001`) |

## Чтение перед фазами

B-06. Не прочитано полностью; читается перед указанной фазой.

| Документ | Перед фазой |
|---|---|
| `legacy:Docs/Fix/000__ARCH_AUDIT_PROGRESS.md`, `Fix/003__DEV_GUI_OPTIONAL_MODULE_FIX.md` | 3 |
| `legacy:Docs/002__CODE_STERILITY_AUDIT.md`, `003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md` | 3 |
| `limbo:Docs/000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`, `AGENT_PROMPT.md`, `SESSION_BOOTSTRAP_PROMPT.md` | остаток фазы 1 |
| `limbo:Docs/003__RENDER_STACK.md`, `SHADER_INVENTORY.md`, `ASSET_INVENTORY.md`, `ADR/0002` | 2 |
| `legacy:Docs/Recode_Progres/002__SHADER_REGISTRATION_PLAN.md` | 2 |
| `limbo:Docs/ADR/0005`, `005__DEBUG_API.md` | 3 |
| `legacy:Docs/FILE_CHECKLIST.md`, `Recode_Progres/002__FEATURE_TRANSFER_REGISTRY.md`; `limbo:Docs/PARITY_MATRIX.md` | 4 |
| `legacy:Docs/ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md`, `Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md`; `limbo:Docs/PARITY_CONSTANTS.md`, `002__VISUAL_PARITY.md` | 5 |
