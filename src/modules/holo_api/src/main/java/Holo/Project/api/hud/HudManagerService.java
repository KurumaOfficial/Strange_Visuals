/**
 * Сервис управления HUD элементами.
 *
 * <p>Центральная точка для работы с позиционируемыми HUD компонентами.
 * RECODE-аналог связки {@code DraggableRepository} + drag-логики из оригинала.</p>
 *
 * <h2>Ответственности:</h2>
 * <ul>
 *   <li>Реестр всех {@link HudElement}'ов (аналог {@code DraggableRepository.setup()})</li>
 *   <li>Хранение позиций с автоматическим дефолтом</li>
 *   <li>Рендеринг всех видимых элементов при каждом кадре</li>
 *   <li>Drag & drop редактирование позиций</li>
 * </ul>
 *
 * <h2>Использование из Feature:</h2>
 * <pre>{@code
 * // В Feature.onRegister(ctx):
 * HudManagerService hud = ctx.services().require(HudManagerService.class);
 * hud.register(this);  // Feature реализует HudElement
 *
 * // В Feature.onDisable(ctx):
 * ctx.services().require(HudManagerService.class).unregister(elementId());
 * }</pre>
 *
 * <h2>Реализация:</h2>
 * <p>{@code HudManager} в {@code holo_core} — подписан на {@code RenderHudEvent},
 * итерирует элементы и вызывает {@code element.render()} для каждого видимого.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudElement
 * @see HudPosition
 */
package Holo.Project.api.hud;

import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface HudManagerService {

    // ═══════════════════════════════════════════════════════════════════════
    // REGISTRATION
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Регистрирует HUD элемент.
     *
     * <p>Вызывается из {@code Feature.onRegister()} для фич, реализующих {@link HudElement}.
     * Позиция инициализируется из {@link HudElement#defaultX()} / {@link HudElement#defaultY()}.
     * Если позиция уже сохранена — использует сохранённую.</p>
     *
     * @param element HUD элемент, не null
     */
    void register(@NotNull HudElement element);

    /**
     * Удаляет HUD элемент из реестра.
     *
     * <p>Вызывается из {@code Feature.onDisable()} при выключении фичи.
     * Сохранённая позиция элемента при этом НЕ удаляется (будет восстановлена при re-register).</p>
     *
     * @param elementId ID элемента
     */
    void unregister(@NotNull String elementId);

    // ═══════════════════════════════════════════════════════════════════════
    // QUERIES
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Возвращает все зарегистрированные HUD элементы.
     *
     * <p>Используется для рендеринга и экрана настройки позиций HUD.</p>
     *
     * @return неизменяемый список элементов в порядке регистрации
     */
    @NotNull
    List<HudElement> elements();

    /**
     * Проверяет, зарегистрирован ли элемент.
     *
     * @param elementId ID элемента
     * @return true если элемент зарегистрирован
     */
    default boolean isRegistered(@NotNull String elementId) {
        return elements().stream().anyMatch(e -> e.elementId().equals(elementId));
    }

    // ═══════════════════════════════════════════════════════════════════════
    // POSITION MANAGEMENT
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Получает текущую позицию элемента.
     *
     * <p>Если позиция не задана явно — возвращает дефолтную
     * ({@link HudElement#defaultX()} / {@link HudElement#defaultY()}).</p>
     *
     * @param elementId ID элемента
     * @return текущая позиция, или {@code null} если элемент не зарегистрирован
     */
    @Nullable
    HudPosition getPosition(@NotNull String elementId);

    /**
     * Устанавливает позицию элемента.
     *
     * <p>Аналог {@code AbstractDraggable.x/y} setter + {@code scheduleSave()} из оригинала.
     * Запускает отложенное сохранение позиций в конфиг.</p>
     *
     * @param elementId ID элемента
     * @param pos       новая позиция, не null
     */
    void setPosition(@NotNull String elementId, @NotNull HudPosition pos);

    /**
     * Сбрасывает позицию элемента к дефолтной.
     *
     * @param elementId ID элемента
     */
    void resetPosition(@NotNull String elementId);

    /**
     * Сбрасывает позиции всех зарегистрированных элементов к дефолтным.
     */
    void resetAllPositions();

    /**
     * Возвращает снимок всех текущих позиций HUD-элементов для сериализации в конфиг.
     *
     * <p>Включает позиции как зарегистрированных, так и ранее зарегистрированных
     * элементов (позиция переживает disable/enable цикл).</p>
     *
     * @return неизменяемая карта {@code elementId → HudPosition}
     */
    @NotNull
    Map<String, HudPosition> getAllPositions();

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS PROVIDER (legacy, deprecated since S48)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Устанавливает провайдер настроек HUD-элементов.
     *
     * <p><b>@deprecated (S48)</b> HudFeature удалён из провайдера фич. Включённость
     * HUD-элементов управляется через {@code FeatureManagerService.isEnabled(id)}.
     * Метод оставлен для бинарной совместимости и возможного будущего per-element
     * style переключения.</p>
     *
     * @param provider провайдер настроек, не null
     */
    void setSettingsProvider(@NotNull HudElementSettingsProvider provider);

    /**
     * Проверяет включённость HUD-элемента.
     *
     * <p>Если зарегистрирован {@code FeatureManagerService} — использует его.
     * Иначе проверяет устаревший {@code HudElementSettingsProvider} (fallback).
     * Если провайдер не задан — возвращает {@code true} (дефолт = включён).</p>
     *
     * @param elementId ID элемента
     * @return true если элемент разрешён к рендеру
     */
    default boolean isElementEnabled(@NotNull String elementId) {
        return true; // Override in implementation
    }

    /**
     * Возвращает ID стиля (HUD темы) для конкретного элемента.
     *
     * <p>Сначала должен возвращаться стиль самого зарегистрированного {@link HudElement}
     * (индивидуальный {@code hud_style} каждой HUD-фичи в категории CLIENT).
     * Если он недоступен — допустим legacy fallback через {@code HudElementSettingsProvider}.
     * {@code ""} означает глобальную тему, {@code "None"} — не рендерить элемент.</p>
     *
     * @param elementId ID элемента
     * @return ID стиля, "" для глобальной темы, "None" для отключения
     */
    @NotNull
    default String getElementStyleId(@NotNull String elementId) {
        return ""; // Override in implementation
    }

    // ═══════════════════════════════════════════════════════════════════════
    // DRAG & DROP (1:1 с оригинальным AbstractDraggable механизмом)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Обрабатывает нажатие мыши — запускает drag на элементе под курсором.
     *
     * <p>Аналог {@code AbstractDraggable.mouseClicked()} из оригинала.
     * Вызывается из {@code MixinChatScreen.onMouseClicked()} — 1:1 с оригинальным
     * {@code ChatScreenMixin.onMouseClicked()}.</p>
     *
     * <p>Drag запускается только если {@code button == 0} (LMB),
     * элемент имеет {@code canDrag() == true} и курсор в hitbox.</p>
     *
     * @param mouseX X курсора в scaled pixels
     * @param mouseY Y курсора в scaled pixels
     * @param button кнопка мыши (0 = LMB)
     */
    void handleMouseClicked(double mouseX, double mouseY, int button);

    /**
     * Обрабатывает отпускание мыши — завершает drag.
     *
     * <p>Аналог {@code AbstractDraggable.mouseReleased()} из оригинала.
     * Вызывается из {@code MixinChatScreen.mouseReleased()}.</p>
     *
     * @param mouseX X курсора
     * @param mouseY Y курсора
     * @param button кнопка мыши
     */
    void handleMouseReleased(double mouseX, double mouseY, int button);

    /**
     * Проверяет, перетаскивается ли хотя бы один HUD-элемент прямо сейчас.
     *
     * @return true если есть активный drag
     */
    boolean isDraggingAny();

    /**
     * Проверяет, находится ли UI в режиме редактирования (layout mode).
     *
     * <p>Layout mode активен когда открыт {@code ChatScreen} или {@code HoloGuiHostScreen}.
     * В этом режиме ВСЕ перетаскиваемые HUD-элементы рендерятся, даже если
     * {@code isVisible() == false} (нет брони, нет активных зелий и т.д.).</p>
     *
     * <p>1:1 с оригиналом: оригинальный ChatScreenMixin рендерил ВСЕ драггабли
     * при открытом чате, независимо от {@code canDraw()}.</p>
     *
     * @return true если активен layout mode
     */
    default boolean isLayoutMode() {
        return false;
    }

    /**
     * Рендерит поверх текущего экрана только активно перетаскиваемые HUD-элементы.
     *
     * <p>Вызывается из {@link Holo.Project.core.gui.HoloGuiHostScreen} ПОСЛЕ рендера GUI темы,
     * чтобы перетаскиваемый элемент отображался ПОВЕРХ GUI панели (фикс z-order).
     * 1:1 с оригиналом: {@code ChatScreenMixin.render()} рендерил активно-dragging элемент
     * поверх ChatScreen.</p>
     *
     * @param ctx   контекст рисования текущего кадра
     * @param delta частичный тик для интерполяции анимаций
     */
    void renderDraggingOverlay(@NotNull DrawContext ctx, float delta);
}
