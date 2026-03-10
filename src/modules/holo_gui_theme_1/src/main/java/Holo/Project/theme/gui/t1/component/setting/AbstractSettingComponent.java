/**
 * Абстрактный базовый класс для компонентов настроек.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Анимацию visibility (появление/скрытие)</li>
 *   <li>Иконку сброса к дефолтным значениям</li>
 *   <li>Общие методы позиционирования</li>
 *   <li>Интеграцию с системой анимаций</li>
 * </ul>
 *
 * <p>Портировано из оригинала с улучшениями для новой архитектуры.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.theme.gui.t1.component.BaseComponent;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

/**
 * Базовый класс для всех компонентов настроек.
 */
public abstract class AbstractSettingComponent extends BaseComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала)
    // ═══════════════════════════════════════════════════════════════

    /** Высота строки настройки по умолчанию */
    protected static final int DEFAULT_HEIGHT = 18;

    /** Отступ слева для текста */
    protected static final float PADDING_LEFT = 9.0f;

    /** Отступ справа для элементов управления */
    protected static final float PADDING_RIGHT = 9.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Привязанная настройка */
    protected final Setting<?> setting;

    /** Анимация видимости (350ms decelerate, как в оригинале) */
    protected final Animation visibilityAnimation = Animations.decelerate(350, 1.0);

    /** Компонент иконки сброса */
    protected final ResetIconComponent resetIcon = new ResetIconComponent();

    /** Текущая прозрачность (0.0 - 1.0) */
    protected float currentAlpha = 1.0f;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент настройки.
     *
     * @param setting привязанная настройка
     */
    protected AbstractSettingComponent(@NotNull Setting<?> setting) {
        this.setting = setting;
        this.height = DEFAULT_HEIGHT;
    }

    // ═══════════════════════════════════════════════════════════════
    // Lifecycle
    // ═══════════════════════════════════════════════════════════════

    /**
     * Обновляет анимацию видимости.
     * Вызывать в начале render() или из родительского компонента.
     */
    public void updateVisibilityAnimation() {
        visibilityAnimation.setDirection(
            setting.isVisible() ? Direction.FORWARDS : Direction.BACKWARDS
        );
        currentAlpha = visibilityAnimation.getOutputFloat();
    }

    /**
     * Возвращает текущий прогресс visibility.
     *
     * @return значение от 0.0 до 1.0
     */
    public double getVisibilityProgress() {
        return visibilityAnimation.getOutput();
    }

    /**
     * Проверяет, нужно ли пропустить рендер (полностью скрыто).
     *
     * @return true если visibility < 0.01
     */
    public boolean shouldSkipRender() {
        return getVisibilityProgress() <= 0.01;
    }

    // ═══════════════════════════════════════════════════════════════
    // Абстрактные методы
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рендерит компонент настройки.
     *
     * @param context контекст рисования
     * @param mouseX  позиция мыши X
     * @param mouseY  позиция мыши Y
     * @param delta   дельта времени
     */
    @Override
    public abstract void render(DrawContext context, int mouseX, int mouseY, float delta);

    // ═══════════════════════════════════════════════════════════════
    // Геттеры
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает привязанную настройку.
     *
     * @return настройка
     */
    public Setting<?> getSetting() {
        return setting;
    }

    /**
     * Возвращает развёрнутую высоту компонента.
     *
     * @return высота в пикселях
     */
    public float getExpandedHeight() {
        return height;
    }

    /**
     * Возвращает текущую прозрачность.
     *
     * @return значение от 0.0 до 1.0
     */
    public float getCurrentAlpha() {
        return currentAlpha;
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет наведение на компонент (по его bounds).
     * Может быть переопределён в потомках (например, MultiSelect).
     */
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        return GuiMath.isHovered(mouseX, mouseY, x, y, width, height);
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет, изменено ли значение относительно дефолтного.
     *
     * @return true если значение отличается от дефолтного
     */
    protected boolean isModified() {
        return setting.isModified();
    }

    /**
     * Возвращает отступ текста если показана иконка сброса.
     *
     * @return отступ в пикселях
     */
    protected float getTextOffset() {
        return isModified() ? ResetIconComponent.TEXT_OFFSET : 0.0f;
    }
}
