/**
 * Рендерер кастомного splash-экрана в стиле Holo.
 *
 * <p>Выделен из {@code MixinSplashOverlay} (M-6) для разделения ответственности:
 * миксин управляет жизненным циклом overlay (перехват, завершение),
 * а этот класс отвечает исключительно за визуальный рендер.</p>
 *
 * <p><b>Ограничение:</b> методы используют ТОЛЬКО {@code DrawContext.fill()} —
 * во время SplashOverlay шрифты и текстуры ещё не загружены.
 * Это не баг, а архитектурное ограничение Minecraft resource pipeline.
 * См. TECH_DEBT H-8 для плана полноценной интеграции.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.render;

import net.minecraft.client.gui.DrawContext;

public final class HoloSplashRenderer {

    // Цвета в стиле Holo (только fill — без текстур и шрифтов!)
    public static final int HOLO_BG_COLOR       = 0xFF0A0E14;  // Тёмный фон
    public static final int HOLO_ACCENT         = 0xFF00D4FF;  // Cyan accent
    public static final int HOLO_PROGRESS_BG    = 0xFF1A1E24;  // Фон прогресс-бара
    public static final int HOLO_BORDER         = 0xFF2A2E34;  // Рамка

    private HoloSplashRenderer() {
        throw new AssertionError("No instances");
    }

    /**
     * Рендерит фон экрана.
     *
     * @param context контекст отрисовки
     * @param width   ширина окна
     * @param height  высота окна
     */
    public static void renderBackground(DrawContext context, int width, int height) {
        context.fill(0, 0, width, height, HOLO_BG_COLOR);
    }

    /**
     * Рендерит геометрический логотип (стилизованная «H» из прямоугольников).
     * Не требует загруженных шрифтов или текстур.
     *
     * @param context контекст отрисовки
     * @param width   ширина окна
     * @param height  высота окна
     */
    public static void renderLogoGeometric(DrawContext context, int width, int height) {
        int centerX = width / 2;
        int centerY = height / 2 - 30;

        int letterHeight   = 40;
        int letterWidth    = 30;
        int barThickness   = 6;

        // Левая вертикальная линия
        context.fill(
            centerX - letterWidth / 2,
            centerY - letterHeight / 2,
            centerX - letterWidth / 2 + barThickness,
            centerY + letterHeight / 2,
            HOLO_ACCENT
        );

        // Правая вертикальная линия
        context.fill(
            centerX + letterWidth / 2 - barThickness,
            centerY - letterHeight / 2,
            centerX + letterWidth / 2,
            centerY + letterHeight / 2,
            HOLO_ACCENT
        );

        // Горизонтальная перемычка
        context.fill(
            centerX - letterWidth / 2 + barThickness,
            centerY - barThickness / 2,
            centerX + letterWidth / 2 - barThickness,
            centerY + barThickness / 2,
            HOLO_ACCENT
        );

        // Декоративные точки по углам
        int dotSize   = 3;
        int dotOffset = 8;

        // Верхний левый
        context.fill(
            centerX - letterWidth / 2 - dotOffset,
            centerY - letterHeight / 2 - dotOffset,
            centerX - letterWidth / 2 - dotOffset + dotSize,
            centerY - letterHeight / 2 - dotOffset + dotSize,
            HOLO_ACCENT
        );

        // Верхний правый
        context.fill(
            centerX + letterWidth / 2 + dotOffset - dotSize,
            centerY - letterHeight / 2 - dotOffset,
            centerX + letterWidth / 2 + dotOffset,
            centerY - letterHeight / 2 - dotOffset + dotSize,
            HOLO_ACCENT
        );

        // Нижний левый
        context.fill(
            centerX - letterWidth / 2 - dotOffset,
            centerY + letterHeight / 2 + dotOffset - dotSize,
            centerX - letterWidth / 2 - dotOffset + dotSize,
            centerY + letterHeight / 2 + dotOffset,
            HOLO_ACCENT
        );

        // Нижний правый
        context.fill(
            centerX + letterWidth / 2 + dotOffset - dotSize,
            centerY + letterHeight / 2 + dotOffset - dotSize,
            centerX + letterWidth / 2 + dotOffset,
            centerY + letterHeight / 2 + dotOffset,
            HOLO_ACCENT
        );
    }

    /**
     * Рендерит прогресс-бар (только fill, без текста).
     *
     * @param context  контекст отрисовки
     * @param width    ширина окна
     * @param height   высота окна
     * @param progress прогресс [0.0 .. 1.0]
     */
    public static void renderProgressBar(DrawContext context, int width, int height, float progress) {
        int barWidth  = 200;
        int barHeight = 4;
        int barX      = (width - barWidth) / 2;
        int barY      = height / 2 + 40;

        // Фон прогресс-бара
        context.fill(barX, barY, barX + barWidth, barY + barHeight, HOLO_PROGRESS_BG);

        // Заполнение
        int fillWidth = (int) (barWidth * progress);
        if (fillWidth > 0) {
            context.fill(barX, barY, barX + fillWidth, barY + barHeight, HOLO_ACCENT);
        }

        // Рамка (через отдельные линии)
        context.fill(barX - 1, barY - 1,               barX + barWidth + 1, barY,               HOLO_BORDER); // верхняя
        context.fill(barX - 1, barY + barHeight,        barX + barWidth + 1, barY + barHeight + 1, HOLO_BORDER); // нижняя
        context.fill(barX - 1, barY - 1,               barX,                barY + barHeight + 1, HOLO_BORDER); // левая
        context.fill(barX + barWidth, barY - 1,         barX + barWidth + 1, barY + barHeight + 1, HOLO_BORDER); // правая
    }
}
