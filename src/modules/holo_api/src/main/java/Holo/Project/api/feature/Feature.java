/**
 * Базовый интерфейс для всех визуальных функций (Feature).
 *
 * <p>Каждая фича в Holo Visuals реализует этот интерфейс:</p>
 * <ul>
 *   <li>TargetHUD — отображение информации о цели</li>
 *   <li>FakePlayer — фейковый игрок для превью</li>
 *   <li>HitParticles — частицы при ударе</li>
 *   <li>Trails — следы за игроком</li>
 * </ul>
 *
 * <h2>Жизненный цикл:</h2>
 * <pre>
 * 1. onRegister(ctx)  — вызывается при регистрации в FeatureManager
 * 2. onEnable(ctx)    — вызывается при включении (ленивый init)
 * 3. onTick(ctx)      — вызывается каждый тик (только если enabled)
 * 4. onRender(ctx)    — вызывается каждый кадр (только если enabled)
 * 5. onDisable(ctx)   — вызывается при выключении (полный cleanup)
 * </pre>
 *
 * <h2>ВАЖНО — Disabled = 0 работы:</h2>
 * <p>Когда фича выключена, FeatureManager НЕ вызывает onTick/onRender.
 * Фича не должна аллоцировать память, держать ресурсы или оставлять
 * объекты/сущности в мире.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see FeatureSettings
 * @see FeatureContext
 * @see HealthStatus
 */
package Holo.Project.api.feature;

import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import org.jetbrains.annotations.NotNull;

public interface Feature extends DescribedFeature {

    /**
     * Уникальный идентификатор фичи.
     *
     * <p>Используется для:</p>
     * <ul>
     *   <li>Сохранения состояния в конфиге</li>
     *   <li>Идентификации в логах и диагностике</li>
     *   <li>Ссылок между компонентами</li>
     * </ul>
     *
     * <p>Формат: snake_case, например "target_hud", "fake_player".</p>
     *
     * @return уникальный ID фичи, никогда не null и не пустой
     */
    @NotNull
    String id();

    /**
     * Отображаемое имя фичи для GUI.
     *
     * <p>Должно быть понятным пользователю, например "Target HUD", "Fake Player".</p>
     *
     * @return имя для отображения, никогда не null
     */
    @NotNull
    String displayName();

    /**
     * Описание фичи для GUI.
     *
     * <p>По умолчанию описание отсутствует; production-фичи могут
     * переопределить метод, чтобы `ModuleDescriptionComponent`
     * показывал человекочитаемый summary.</p>
     *
     * @return описание или пустая строка если отдельного описания нет
     */
    @Override
    @NotNull
    default String description() {
        return "";
    }

    /**
     * Категория фичи для группировки в GUI.
     *
     * @return категория фичи
     */
    @NotNull
    FeatureCategory category();

    /**
     * Настройки фичи, включая toggle enabled.
     *
     * <p>ОБЯЗАТЕЛЬНО содержит:</p>
     * <ul>
     *   <li>enabled — вкл/выкл фичи</li>
     *   <li>Все оригинальные настройки (1:1 с оригиналом)</li>
     * </ul>
     *
     * @return настройки фичи, никогда не null
     */
    @NotNull
    FeatureSettings settings();

    /**
     * Показывать ли UI-переключатель enable для этой фичи.
     *
     * <p>1:1 с оригиналом {@code Module.isShowEnable()}.
     * Если {@code false} — в GUI не отображается чекбокс enable,
     * высота карточки уменьшена (28 вместо 46).</p>
     *
     * @return true если показывать (по умолчанию true)
     */
    default boolean showEnable() {
        return true;
    }

    /**
     * Может ли фича быть привязана к клавише.
     *
     * <p>1:1 с оригиналом {@code Module.isCanBind()}.
     * Если {@code true} — в GUI отображается кнопка привязки клавиши.</p>
     *
     * @return true если фича поддерживает keybind (по умолчанию true)
     */
    default boolean canBind() {
        return true;
    }

    /**
     * Текущая привязанная клавиша (-1 = нет привязки).
     *
     * <p>1:1 с оригиналом {@code Module.getKey()} / {@code setKey()}.
     * Значение -1 означает "нет привязки" (Delete / Backspace сбрасывает).</p>
     *
     * <p>Данные хранятся в {@link FeatureKeyHolder#KEYS}, а не как mutable static
     * в интерфейсе — для соблюдения инкапсуляции.</p>
     *
     * @return GLFW key code или -1
     */
    default int getKey() {
        return FeatureKeyHolder.KEYS.getOrDefault(this, -1);
    }

    /**
     * Устанавливает привязку клавиши.
     *
     * @param key GLFW key code или -1 для сброса
     */
    default void setKey(int key) {
        if (key < 0) {
            FeatureKeyHolder.KEYS.remove(this);
        } else {
            FeatureKeyHolder.KEYS.put(this, key);
        }
    }

    /**
     * Вызывается при регистрации фичи в FeatureManager.
     *
     * <p>Здесь можно:</p>
     * <ul>
     *   <li>Подписаться на события через EventBus</li>
     *   <li>Зарегистрировать сервисы через ServiceRegistry</li>
     * </ul>
     *
     * <p>НЕЛЬЗЯ создавать тяжёлые ресурсы — используйте onEnable для этого.</p>
     *
     * @param ctx контекст с доступом к API
     */
    default void onRegister(@NotNull FeatureContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Вызывается при включении фичи.
     *
     * <p>Ленивая инициализация тяжёлых ресурсов:</p>
     * <ul>
     *   <li>Создание сущностей (FakePlayer)</li>
     *   <li>Загрузка текстур/шейдеров</li>
     *   <li>Подписка на игровые события</li>
     * </ul>
     *
     * @param ctx контекст с доступом к API и миру
     */
    default void onEnable(@NotNull FeatureContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Вызывается при выключении фичи.
     *
     * <p>ОБЯЗАТЕЛЬНЫЙ полный cleanup:</p>
     * <ul>
     *   <li>Удаление сущностей из мира</li>
     *   <li>Освобождение ресурсов</li>
     *   <li>Отписка от событий</li>
     *   <li>Очистка кэшей</li>
     * </ul>
     *
     * <p>После вызова фича не должна держать никаких ресурсов.</p>
     *
     * @param ctx контекст с доступом к API
     */
    default void onDisable(@NotNull FeatureContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Вызывается каждый игровой тик (20 раз в секунду).
     *
     * <p>ВЫЗЫВАЕТСЯ ТОЛЬКО ЕСЛИ ФИЧА ВКЛЮЧЕНА.</p>
     *
     * <p>Используйте для:</p>
     * <ul>
     *   <li>Обновления состояния (поиск цели, расчёты)</li>
     *   <li>Кэширования данных для рендера</li>
     * </ul>
     *
     * @param ctx контекст с доступом к миру и игроку
     */
    default void onTick(@NotNull FeatureContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Вызывается каждый кадр для рендеринга.
     *
     * <p>ВЫЗЫВАЕТСЯ ТОЛЬКО ЕСЛИ ФИЧА ВКЛЮЧЕНА.</p>
     *
     * <p>КРИТИЧНО для производительности:</p>
     * <ul>
     *   <li>НЕ создавать объекты (new)</li>
     *   <li>НЕ использовать String.format()</li>
     *   <li>НЕ использовать Stream API</li>
     *   <li>Использовать заранее закэшированные данные из onTick</li>
     * </ul>
     *
     * @param ctx контекст рендеринга с DrawContext и delta time
     */
    default void onRender(@NotNull RenderContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Вызывается при смене мира или выходе с сервера.
     *
     * <p>Используйте для очистки данных, специфичных для мира:</p>
     * <ul>
     *   <li>Удаление FakePlayer</li>
     *   <li>Сброс кэша целей</li>
     *   <li>Очистка временных данных</li>
     * </ul>
     *
     * @param ctx контекст
     */
    default void onWorldChange(@NotNull FeatureContext ctx) {
        // По умолчанию ничего не делает
    }

    /**
     * Проверка здоровья фичи для диагностики.
     *
     * <p>Возвращает текущий статус:</p>
     * <ul>
     *   <li>OK — всё работает нормально</li>
     *   <li>DEGRADED — работает с ограничениями (указать причину)</li>
     *   <li>FAILED — не работает (указать причину)</li>
     * </ul>
     *
     * @return статус здоровья фичи
     */
    @NotNull
    default HealthStatus healthCheck() {
        return HealthStatus.ok();
    }
}
