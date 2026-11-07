# ADR 0005 — Vanilla HUD suppression service

> **Статус:** `ACCEPTED` — implementation decision, 2026-11-07.<br>
> **Связано:** `000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`,
> `PARITY_MATRIX.md` (`INFRA-13`, `F010`).

---

## 1. Контекст

Soup replaces vanilla HUD layers: `InGameHudMixin` cancels `renderMainHud`, re-renders status
bars/mount health, cancels `renderExperienceLevel`, and draws its own overlay. Kuruma's hooks
module is the only mixin layer and must not import optional feature modules. Feature state must
therefore cross the module boundary through an API contract.

A feature that crashes or is disabled must restore the vanilla layer. A hidden layer must cost zero
vanilla work, and the render-thread check must be allocation-free.

## 2. Решение

Add `VanillaHudService` in `kuruma-api`:

- `VanillaHudElement` enum: `HOTBAR`, `EXPERIENCE_LEVEL`, `STATUS_BARS`, `CROSSHAIR`;
- `setHidden(element, hidden)` and `isHidden(element)`;
- core implementation stores a single `AtomicInteger` bit mask;
- `kuruma-hooks` contains a narrow `GuiMixin` that queries
  `KurumaCore.isVanillaHudHidden(element)` and cancels only the corresponding vanilla method:
  `renderItemHotbar`, `renderPlayerHealth`, `renderCrosshair`, and the inline
  `ContextualBarRenderer.renderExperienceLevel` call;
- features set/clear their own flags in `onEnable`/`onDisable`.

## 3. Альтернативы

| Вариант | Плюсы | Минусы | Решение |
|---|---|---|---|
| Hooks import `HotBarFeature` | Просто | Нарушает модульные зависимости, optional-модуль становится обязательным | Отклонено |
| Static mutable booleans in a feature | Быстро | Cross-module static state, нет lifecycle, нельзя безопасно комбинировать | Отклонено |
| Mixin checks `FeatureCatalog` | Один источник | String lookup + feature module knowledge in hooks; hot-path allocation risk | Отклонено |
| API service + mask | Контракт, изоляция, O(1) reads | Новый сервис/ADR | Принято |

## 4. Влияние

- **Визуал:** HotBar can replace vanilla hotbar/experience/status rows without duplicate HUD.
- **Производительность:** reads are one volatile load; hidden methods do no vanilla work.
- **Надёжность:** disabling the feature clears all three flags; the mixin contains no feature state.
  A feature that loses its HUD element after repeated render failures still owns its flags; the
  next lifecycle task must add a removal callback if this becomes observable.
- **Лицензии:** no new dependencies.

## 5. Подпись

- [x] Реализовано в `kuruma-api`, `kuruma-core`, `kuruma-hooks`, `kuruma-features-hud`.
- [ ] Владелец подтверждает контракт в рамках приёмки `F010`.
