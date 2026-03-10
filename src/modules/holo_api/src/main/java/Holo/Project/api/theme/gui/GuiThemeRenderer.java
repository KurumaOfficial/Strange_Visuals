/**
 * Рендерер GUI темы — полный жизненный цикл и обработка ввода.
 *
 * <p>НЕ зависит от Screen. Все данные приходят через контексты API.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme.gui;

import Holo.Project.api.feature.context.RenderContext;
import org.jetbrains.annotations.NotNull;

public interface GuiThemeRenderer {

    /**
     * Вызывается при открытии GUI.
     *
     * @param context контекст GUI
     */
    default void onOpen(@NotNull GuiThemeContext context) {
        // no-op
    }

    /**
     * Вызывается при закрытии GUI.
     *
     * @param context контекст GUI
     */
    default void onClose(@NotNull GuiThemeContext context) {
        // no-op
    }

    /**
     * Вызывается каждый тик, пока GUI открыт.
     *
     * @param context контекст GUI
     */
    default void tick(@NotNull GuiThemeContext context) {
        // no-op
    }

    /**
     * Вызывается каждый кадр.
     *
     * @param context контекст GUI
     * @param renderContext контекст рендера
     */
    void render(@NotNull GuiThemeContext context, @NotNull RenderContext renderContext);

    /**
     * Обработка клика мышью.
     */
    default boolean mouseClicked(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Обработка отпускания кнопки мыши.
     */
    default boolean mouseReleased(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Обработка drag мыши.
     */
    default boolean mouseDragged(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        int button,
        double deltaX,
        double deltaY
    ) {
        return false;
    }

    /**
     * Обработка скролла мыши.
     */
    default boolean mouseScrolled(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        double horizontalAmount,
        double verticalAmount
    ) {
        return false;
    }

    /**
     * Обработка нажатия клавиши.
     */
    default boolean keyPressed(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        return false;
    }

    /**
     * Обработка отпускания клавиши.
     */
    default boolean keyReleased(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        return false;
    }

    /**
     * Обработка ввода символа.
     */
    default boolean charTyped(@NotNull GuiThemeContext context, char chr, int modifiers) {
        return false;
    }
}
