/**
 * Виджет кнопки главного меню.
 *
 * <p>Минималистичный дизайн в стиле WeTTeA:</p>
 * <ul>
 *   <li>Прозрачный фон с тонкой рамкой</li>
 *   <li>При hover: акцентная рамка, акцентный текст</li>
 *   <li>Плавные анимации переходов</li>
 *   <li>Без агрессивных эффектов</li>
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
     */
    public void render(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        double mouseX,
        double mouseY,
        float alpha
    ) {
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

        float hoverProgress = hoverAnimation != null
            ? hoverAnimation.getOutputFloat()
            : (hovered ? 1.0f : 0.0f);

        // ─── Фон ───
        // Едва заметный фон при hover
        int bgColor = MainMenuColors.lerp(
            MainMenuColors.BUTTON_BACKGROUND,
            MainMenuColors.BUTTON_BACKGROUND_HOVER,
            hoverProgress
        );
        bgColor = MainMenuColors.withAlpha(bgColor, alpha);

        // Rounded-rect approximation: заполняем основной прямоугольник
        context.fill(x + 1, y, x + width - 1, y + height, bgColor);
        context.fill(x, y + 1, x + width, y + height - 1, bgColor);

        // ─── Рамка ───
        int borderColor = MainMenuColors.lerp(
            MainMenuColors.BUTTON_BORDER,
            MainMenuColors.BUTTON_BORDER_HOVER,
            hoverProgress
        );
        borderColor = MainMenuColors.withAlpha(borderColor, alpha);

        // Верхняя и нижняя грани (с отступом 1px для скругления)
        context.fill(x + 1, y, x + width - 1, y + 1, borderColor);
        context.fill(x + 1, y + height - 1, x + width - 1, y + height, borderColor);
        // Левая и правая грани (с отступом 1px)
        context.fill(x, y + 1, x + 1, y + height - 1, borderColor);
        context.fill(x + width - 1, y + 1, x + width, y + height - 1, borderColor);

        // ─── Акцентная полоска слева при hover ───
        if (hoverProgress > 0.01f) {
            int accentBarColor = MainMenuColors.withAlpha(MainMenuColors.ACCENT, alpha * hoverProgress);
            int barHeight = (int) (height * 0.5f);
            int barY = y + (height - barHeight) / 2;
            context.fill(x, barY, x + 2, barY + barHeight, accentBarColor);
        }

        // ─── Текст ───
        int textColor = MainMenuColors.lerp(
            MainMenuColors.BUTTON_TEXT,
            MainMenuColors.BUTTON_TEXT_HOVER,
            hoverProgress
        );
        textColor = MainMenuColors.withAlpha(textColor, alpha);

        int textWidth = textRenderer.getWidth(label);
        int textX = x + (width - textWidth) / 2;
        int textY = y + (height - 9) / 2; // 9 — высота шрифта MC

        // Лёгкий сдвиг вправо при hover для ощущения интерактивности
        int offsetX = (int) (hoverProgress * 2);
        context.drawText(textRenderer, label, textX + offsetX, textY, textColor, false);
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
}