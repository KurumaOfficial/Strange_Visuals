/**
 * Рендерер логотипа Holo в стиле WeTTeA.
 *
 * <p>Минималистичный дизайн:</p>
 * <ul>
 *   <li>Текст "HOLO" — крупный, тонкий, тёмный</li>
 *   <li>Подзаголовок "VISUALS" — с letter-spacing, акцентный</li>
 *   <li>Декоративная линия-разделитель</li>
 *   <li>Мягкое дыхание (breathing) вместо агрессивного свечения</li>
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

    private static final String MAIN_TEXT = "HOLO";
    private static final String SUB_TEXT = "V I S U A L S";
    private static final String TAGLINE = "software & design";

    private final int centerX;
    private final int y;

    // Мягкая анимация дыхания
    private float breathPhase = 0f;

    public MainMenuLogoRenderer(int centerX, int y) {
        this.centerX = centerX;
        this.y = y;
    }

    /**
     * Обновляет анимации.
     */
    public void tick() {
        breathPhase += 0.03f;
        if (breathPhase > (float) (Math.PI * 2)) {
            breathPhase -= (float) (Math.PI * 2);
        }
    }

    /**
     * Рендерит логотип.
     */
    public void render(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        float delta,
        float alpha
    ) {
        float breathIntensity = 0.85f + 0.15f * (float) Math.sin(breathPhase);

        // 1. Основной текст "HOLO" — крупный
        renderMainText(context, textRenderer, alpha, breathIntensity);

        // 2. Декоративная линия
        renderDividerLine(context, textRenderer, alpha);

        // 3. Подзаголовок "V I S U A L S"
        renderSubText(context, textRenderer, alpha);

        // 4. Тэглайн
        renderTagline(context, textRenderer, alpha);
    }

    private void renderMainText(
        DrawContext context,
        TextRenderer textRenderer,
        float alpha,
        float breathIntensity
    ) {
        context.getMatrices().push();

        float scale = 4.0f;
        int textWidth = textRenderer.getWidth(MAIN_TEXT);

        context.getMatrices().translate(centerX, y, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        int x = -textWidth / 2;

        // Мягкая тень (вместо неонового свечения)
        int shadowColor = MainMenuColors.withAlpha(MainMenuColors.ACCENT, alpha * 0.08f * breathIntensity);
        context.drawText(textRenderer, MAIN_TEXT, x, 1, shadowColor, false);

        // Основной текст — тёмный
        int textColor = MainMenuColors.withAlpha(MainMenuColors.LOGO_TEXT, alpha);
        context.drawText(textRenderer, MAIN_TEXT, x, 0, textColor, false);

        context.getMatrices().pop();
    }

    private void renderDividerLine(DrawContext context, TextRenderer textRenderer, float alpha) {
        // Тонкая горизонтальная линия между заголовком и подзаголовком
        int lineWidth = 40;
        int lineY = y + 42;
        int lineX = centerX - lineWidth / 2;

        // Левая часть — затухающая
        int accentColor = MainMenuColors.withAlpha(MainMenuColors.ACCENT, alpha * 0.6f);
        int fadeColor = MainMenuColors.withAlpha(MainMenuColors.ACCENT, alpha * 0.1f);

        // Центральная яркая часть
        context.fill(lineX + 10, lineY, lineX + lineWidth - 10, lineY + 1, accentColor);
        // Затухающие концы
        context.fill(lineX, lineY, lineX + 10, lineY + 1, fadeColor);
        context.fill(lineX + lineWidth - 10, lineY, lineX + lineWidth, lineY + 1, fadeColor);
    }

    private void renderSubText(
        DrawContext context,
        TextRenderer textRenderer,
        float alpha
    ) {
        context.getMatrices().push();

        float scale = 1.0f;
        int textWidth = textRenderer.getWidth(SUB_TEXT);

        context.getMatrices().translate(centerX, y + 50, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        int x = -textWidth / 2;

        // Акцентный цвет для подзаголовка
        int textColor = MainMenuColors.withAlpha(MainMenuColors.LOGO_ACCENT, alpha * 0.9f);
        context.drawText(textRenderer, SUB_TEXT, x, 0, textColor, false);

        context.getMatrices().pop();
    }

    private void renderTagline(
        DrawContext context,
        TextRenderer textRenderer,
        float alpha
    ) {
        int textWidth = textRenderer.getWidth(TAGLINE);
        int x = centerX - textWidth / 2;
        int tagY = y + 66;

        int textColor = MainMenuColors.withAlpha(MainMenuColors.TEXT_TERTIARY, alpha * 0.7f);
        context.drawText(textRenderer, TAGLINE, x, tagY, textColor, false);
    }
}