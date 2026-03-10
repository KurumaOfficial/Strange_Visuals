/**
 * Рендерер логотипа Holo.
 *
 * <p>Включает:</p>
 * <ul>
 *   <li>Текст "HOLO VISUALS"</li>
 *   <li>Подзаголовок "RECODE"</li>
 *   <li>Анимация свечения (опционально)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.component;

import Holo.Project.mainmenu.util.MainMenuColors;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class MainMenuLogoRenderer {

    private static final String MAIN_TEXT = "HOLO VISUALS";
    private static final String SUB_TEXT = "RECODE";

    private final int centerX;
    private final int y;
    private final int maxWidth;

    // Анимация
    private float glowPhase = 0;

    public MainMenuLogoRenderer(int centerX, int y, int maxWidth) {
        this.centerX = centerX;
        this.y = y;
        this.maxWidth = maxWidth;
    }

    /**
     * Обновляет анимации.
     */
    public void tick() {
        glowPhase += 0.05f;
        if (glowPhase > Math.PI * 2) {
            glowPhase -= Math.PI * 2;
        }
    }

    /**
     * Рендерит логотип.
     *
     * @param context контекст рисования
     * @param textRenderer рендерер текста
     * @param delta дельта времени
     * @param alpha прозрачность (для fade-in)
     */
    public void render(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        float delta,
        float alpha
    ) {
        // Расчёт пульсации свечения
        float glowIntensity = (float) (0.7f + 0.3f * Math.sin(glowPhase));

        // Основной текст (увеличенный)
        renderMainText(context, textRenderer, alpha, glowIntensity);

        // Подзаголовок
        renderSubText(context, textRenderer, alpha);
    }

    private void renderMainText(
        DrawContext context,
        TextRenderer textRenderer,
        float alpha,
        float glowIntensity
    ) {
        context.getMatrices().push();

        // Масштабируем текст
        float scale = 3.0f;
        int textWidth = textRenderer.getWidth(MAIN_TEXT);

        // Позиция для центрирования
        context.getMatrices().translate(centerX, y, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        int x = -textWidth / 2;
        int yOffset = 0;

        // Свечение (тень с accent-цветом)
        int glowColor = MainMenuColors.withAlpha(
            MainMenuColors.ACCENT,
            alpha * glowIntensity * 0.5f
        );
        // Рисуем "свечение" смещёнными копиями
        context.drawText(textRenderer, MAIN_TEXT, x - 1, yOffset, glowColor, false);
        context.drawText(textRenderer, MAIN_TEXT, x + 1, yOffset, glowColor, false);
        context.drawText(textRenderer, MAIN_TEXT, x, yOffset - 1, glowColor, false);
        context.drawText(textRenderer, MAIN_TEXT, x, yOffset + 1, glowColor, false);

        // Основной текст
        int textColor = MainMenuColors.withAlpha(MainMenuColors.LOGO_TEXT, alpha);
        context.drawText(textRenderer, MAIN_TEXT, x, yOffset, textColor, true);

        context.getMatrices().pop();
    }

    private void renderSubText(
        DrawContext context,
        TextRenderer textRenderer,
        float alpha
    ) {
        context.getMatrices().push();

        // Масштаб для подзаголовка
        float scale = 1.5f;
        int textWidth = textRenderer.getWidth(SUB_TEXT);

        // Позиция под основным текстом
        context.getMatrices().translate(centerX, y + 35, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        int x = -textWidth / 2;

        // Подзаголовок с accent-цветом
        int textColor = MainMenuColors.withAlpha(MainMenuColors.ACCENT, alpha);
        context.drawText(textRenderer, SUB_TEXT, x, 0, textColor, true);

        context.getMatrices().pop();
    }
}
