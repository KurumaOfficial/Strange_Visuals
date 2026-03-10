/**
 * Виджет кнопки главного меню.
 *
 * <p>Особенности:</p>
 * <ul>
 *   <li>Hover-анимация через AnimationFactory</li>
 *   <li>Плавные переходы цветов</li>
 *   <li>Минимум аллокаций в render()</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.mainmenu.util.MainMenuColors;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MainMenuButtonWidget {

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final String label;
    private final Runnable action;

    @Nullable
    private final Animation hoverAnimation;

    private boolean hovered = false;
    private boolean wasHovered = false;

    public MainMenuButtonWidget(
        int x, int y,
        int width, int height,
        @NotNull String label,
        @NotNull Runnable action,
        @Nullable AnimationFactory animFactory
    ) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.label = label;
        this.action = action;
        this.hoverAnimation = animFactory != null ? animFactory.hover() : null;
    }

    /**
     * Обновляет состояние кнопки.
     */
    public void tick() {
        // Анимации обновляются автоматически
    }

    /**
     * Рендерит кнопку.
     *
     * @param context контекст рисования
     * @param textRenderer рендерер текста
     * @param mouseX позиция мыши X
     * @param mouseY позиция мыши Y
     * @param alpha прозрачность (для fade-in)
     */
    public void render(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        double mouseX,
        double mouseY,
        float alpha
    ) {
        // Проверяем hover
        hovered = isMouseOver(mouseX, mouseY);

        // Обновляем анимацию при изменении hover
        if (hovered != wasHovered) {
            wasHovered = hovered;
            if (hoverAnimation != null) {
                if (hovered) {
                    hoverAnimation.forwards();
                } else {
                    hoverAnimation.backwards();
                }
            }
        }

        // Получаем прогресс анимации
        float hoverProgress = hoverAnimation != null ? hoverAnimation.getOutputFloat() : (hovered ? 1.0f : 0.0f);

        // Интерполируем цвета
        int bgColor = interpolateColor(
            MainMenuColors.BUTTON_BACKGROUND,
            MainMenuColors.BUTTON_BACKGROUND_HOVER,
            hoverProgress
        );
        int borderColor = interpolateColor(
            MainMenuColors.BUTTON_BORDER,
            MainMenuColors.BUTTON_BORDER_HOVER,
            hoverProgress
        );

        // Применяем общую alpha
        bgColor = MainMenuColors.withAlpha(bgColor, alpha);
        borderColor = MainMenuColors.withAlpha(borderColor, alpha);
        int textColor = MainMenuColors.withAlpha(MainMenuColors.BUTTON_TEXT, alpha);

        // Рисуем фон
        context.fill(x, y, x + width, y + height, bgColor);

        // Рисуем рамку
        context.drawBorder(x, y, width, height, borderColor);

        // Рисуем текст по центру
        int textWidth = textRenderer.getWidth(label);
        int textX = x + (width - textWidth) / 2;
        int textY = y + (height - 9) / 2;
        context.drawText(textRenderer, label, textX, textY, textColor, true);
    }

    /**
     * Проверяет, находится ли мышь над кнопкой.
     */
    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    /**
     * Обрабатывает клик по кнопке.
     */
    public void onClick() {
        action.run();
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    private int interpolateColor(int from, int to, float progress) {
        int fa = (from >> 24) & 0xFF;
        int fr = (from >> 16) & 0xFF;
        int fg = (from >> 8) & 0xFF;
        int fb = from & 0xFF;

        int ta = (to >> 24) & 0xFF;
        int tr = (to >> 16) & 0xFF;
        int tg = (to >> 8) & 0xFF;
        int tb = to & 0xFF;

        int a = (int) (fa + (ta - fa) * progress);
        int r = (int) (fr + (tr - fr) * progress);
        int g = (int) (fg + (tg - fg) * progress);
        int b = (int) (fb + (tb - fb) * progress);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
