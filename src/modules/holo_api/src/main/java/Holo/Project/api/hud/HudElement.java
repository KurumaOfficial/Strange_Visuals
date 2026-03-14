/**
 * Интерфейс HUD элемента — позиционируемого, рендерируемого компонента in-game HUD.
 *
 * <p>HUD элемент является RECODE-аналогом {@code AbstractDraggable} из оригинала.
 * Каждый элемент:</p>
 * <ul>
 *   <li>Имеет уникальный ID (snake_case, совпадает с {@code HudElements} константой из оригинала)</li>
 *   <li>Имеет дефолтную позицию (1:1 с оригиналом)</li>
 *   <li>Может быть скрыт (isVisible == false → HudManager не вызывает render)</li>
 *   <li>Знает свой runtime-размер (для snap-to-grid и hitbox-а drag)</li>
 *   <li>Сам отвечает за отрисовку через {@code render()}</li>
 * </ul>
 *
 * <h2>Жизненный цикл:</h2>
 * <pre>
 * Feature.onRegister(ctx) → ctx.services().require(HudManagerService.class).register(this)
 * HudManager.onRenderHud(event) → для каждого isVisible() → render(ctx, pos.x, pos.y, delta)
 * Feature.onDisable(ctx) → ctx.services().require(HudManagerService.class).unregister(elementId())
 * </pre>
 * <h2>Идентификаторы (1:1 с оригиналом):</h2>
 * <pre>
 *   "armor"       "watermark"    "target_hud"   "potions"
 *   "bossbar"     "ping"         "fps"          "coordinates"
 *   ... (всего 14 draggable-элементов)
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudManagerService
 * @see HudPosition
 */
package Holo.Project.api.hud;

import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public interface HudElement {

    // ═══════════════════════════════════════════════════════════════════════
    // IDENTITY
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Уникальный ID элемента (snake_case).
     *
     * <p>Используется для:</p>
     * <ul>
     *   <li>Хранения позиции в HudManager (и будущей сериализации)</li>
     *   <li>Привязки к HudTheme рендереру</li>
     *   <li>Логов и диагностики</li>
     * </ul>
     *
     * @return уникальный ID, никогда не null и не пустой
     */
    @NotNull
    String elementId();

    /**
     * Отображаемое имя элемента для UI (экран настройки позиций).
     *
     * @return читаемое имя, никогда не null
     */
    @NotNull
    String elementDisplayName();

    // ═══════════════════════════════════════════════════════════════════════
    // VISIBILITY
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Должен ли элемент рендериться в текущем кадре.
     *
     * <p>Возвращает {@code false} если:</p>
     * <ul>
     *   <li>Соответствующая Feature выключена</li>
     *   <li>Условие видимости не выполнено (нет цели, нет брони, и т.д.)</li>
     *   <li>Игрок находится на экране меню где HUD скрыт</li>
     * </ul>
     *
     * <p>HudManager вызывает {@code render()} ТОЛЬКО если этот метод вернул {@code true}.</p>
     *
     * @return true если нужно рендерить
     */
    boolean isVisible();

    // ═══════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Дефолтная X позиция элемента при первом запуске.
     *
     * <p>1:1 с позицией из {@code AbstractDraggable}-наследника оригинала.</p>
     *
     * @return x в scaled pixels
     */
    int defaultX();

    /**
     * Дефолтная Y позиция элемента при первом запуске.
     *
     * <p>1:1 с позицией из {@code AbstractDraggable}-наследника оригинала.</p>
     *
     * @return y в scaled pixels
     */
    int defaultY();

    // ═══════════════════════════════════════════════════════════════════════
    // SIZE (runtime, для snap-to-grid и hitbox при drag)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Текущая ширина элемента в пикселях.
     *
     * <p>Используется HudManager для:</p>
     * <ul>
     *   <li>Snap-to-grid при drag (выравнивание по краям других элементов)</li>
     *   <li>Hitbox для определения клика при drag</li>
     * </ul>
     *
     * @param ctx DrawContext (нужен для вычисления ширины текста)
     * @return ширина в пикселях, &gt;= 0
     */
    int getWidth(@NotNull DrawContext ctx);

    /**
     * Текущая высота элемента в пикселях.
     *
     * @param ctx DrawContext
     * @return высота в пикселях, &gt;= 0
     */
    int getHeight(@NotNull DrawContext ctx);

    // ═══════════════════════════════════════════════════════════════════════
    // RENDER
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Может ли этот элемент быть перетащен пользователем.
     *
     * <p>1:1 с оригинальным {@code AbstractDraggable.canDrag} полем.
     * {@code false} — у элементов с фиксированной позицией (например Armor).
     * {@code true} — у большинства HUD-элементов.</p>
     *
     * @return true если элемент можно перетаскивать (дефолт)
     */
    default boolean canDrag() {
        return true;
    }

    /**
     * ID HUD-темы для этого элемента.
     *
     * <p>Возвращает {@code ""} — использовать глобальную тему (дефолт).
     * Возвращает {@code "None"} — не рендерить элемент.
     * Возвращает конкретный ID темы — использовать эту тему для данного элемента.</p>
     *
     * <p>Фичи, имеющие настройку {@code hud_style}, должны переопределить этот метод
     * и вернуть {@link #styleDisplayToId(String)} от значения настройки.</p>
     *
     * @return ID темы, "" для глобальной, "None" для отключения
     */
    @NotNull
    default String hudStyleId() {
        return ""; // Дефолт = использовать глобальную тему
    }

    /**
     * Маппинг отображаемого имени стиля (из SelectSetting) в ID темы для HudManager.
     *
     * <ul>
     *   <li>{@code "Default"} → {@code ""} (глобальная тема)</li>
     *   <li>{@code "Theme 1"} → {@code "holo_hud_theme_1"}</li>
     *   <li>{@code "Theme 2"} → {@code "holo_hud_theme_2"}</li>
     *   <li>{@code "Theme 3"} → {@code "holo_hud_theme_3"}</li>
     *   <li>{@code "None"}    → {@code "None"} (отключить рендер)</li>
     * </ul>
     *
     * @param displayName отображаемое имя из SelectSetting
     * @return ID темы для resolveRenderer()
     */
    @NotNull
    static String styleDisplayToId(@NotNull String displayName) {
        return switch (displayName) {
            case "None"    -> "None";
            case "Theme 1" -> "holo_hud_theme_1";
            case "Theme 2" -> "holo_hud_theme_2";
            case "Theme 3" -> "holo_hud_theme_3";
            default        -> ""; // "Default" или неизвестное → глобальная тема
        };
    }

    // ═══════════════════════════════════════════════════════════════════════
    // RENDER
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Рисует HUD элемент.
     *
     * <p>Вызывается {@link HudManagerService} каждый кадр, только если
     * {@link #isVisible()} вернул {@code true}. Позиция x, y вычислена
     * HudManager из сохранённых / дефолтных позиций.</p>
     *
     * <p><strong>ВАЖНО:</strong> никаких аллокаций в этом методе.
     * Используй предаллоцированные объекты.</p>
     *
     * @param ctx   DrawContext Minecraft — для отрисовки текста, текстур, фигур
     * @param x     X позиция (левый верхний угол, scaled pixels)
     * @param y     Y позиция (левый верхний угол, scaled pixels)
     * @param delta tickDelta для интерполяции анимаций
     */
    void render(@NotNull DrawContext ctx, int x, int y, float delta);
}
