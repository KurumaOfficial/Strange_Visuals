/**
 * Абстракция управления текущей категорией и состоянием GUI-меню.
 *
 * <p>Предоставляет доступ к текущей категории, состоянию перетаскивания
 * и границам меню. Реализуется рендерером (DefaultGuiThemeRenderer).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.theme.gui.t1.model.GuiCategory;

public interface CategoryController {

    GuiCategory currentCategory();

    void setCategory(GuiCategory category);

    /**
     * Возвращает {@code true}, если меню в данный момент перетаскивается.
     * Используется для мгновенной синхронизации визуальных координат карточек.
     *
     * <p>1:1 с оригиналом {@code MenuScreen.INSTANCE.isMenuDragging()}.</p>
     */
    default boolean isMenuDragging() {
        return false;
    }

    /**
     * Возвращает X-координату левого верхнего угла меню.
     * Используется для clipping мыши в {@code isHover()}.
     */
    default float menuX() {
        return 0;
    }

    /**
     * Возвращает Y-координату левого верхнего угла меню.
     */
    default float menuY() {
        return 0;
    }

    /**
     * Возвращает ширину меню.
     */
    default float menuWidth() {
        return 0;
    }

    /**
     * Возвращает высоту меню.
     */
    default float menuHeight() {
        return 0;
    }
}
