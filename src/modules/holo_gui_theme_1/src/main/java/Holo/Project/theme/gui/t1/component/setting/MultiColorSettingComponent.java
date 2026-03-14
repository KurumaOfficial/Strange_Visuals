/**
 * Компонент множественного выбора цветов для MultiColorSetting.
 *
 * <p>Визуал (как в оригинале MultiColorComponent):</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>N цветных кругов 7x7 справа (по количеству цветов)</li>
 *   <li>ЛКМ по кругу - открыть ColorWindow для этого цвета</li>
 *   <li>ПКМ по кругу - выбрать этот цвет (selectedIndex)</li>
 *   <li>Outline выбранного цвета подсвечивается</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.ColorPresets;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.theme.gui.t1.window.ColorWindow;
import Holo.Project.theme.gui.t1.window.WindowManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Компонент настройки типа MultiColor (множество цветов).
 */
public final class MultiColorSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала MultiColorComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Размер цветного круга */
    private static final float COLOR_CIRCLE_SIZE = 7.0f;

    /** Скругление круга */
    private static final float COLOR_CIRCLE_ROUND = 3.5f;

    /** Отступ справа для последнего круга */
    private static final float COLOR_RIGHT_MARGIN = 15.5f;

    /** Расстояние между кругами */
    private static final float COLOR_SPACING = 9.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final MultiColorSetting multiColorSetting;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент множественного цвета.
     *
     * @param setting настройка типа MultiColor
     */
    public MultiColorSettingComponent(@NotNull MultiColorSetting setting) {
        super(setting);
        this.multiColorSetting = setting;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        // 1:1 с оригиналом: isModified/textOffset ДО проверки видимости
        boolean isModified = setting.isModified();
        float textOffset = isModified ? ResetIconComponent.TEXT_OFFSET : 0.0f;

        if (!setting.isVisible()) {
            return;
        }

        FontRenderer font = Fonts.getSize(14);
        int colorCount = multiColorSetting.colorCount();

        // Рендерим иконку сброса (1:1 с оригиналом)
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified)
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева) с wrap как в оригинале
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);

        int wrapWidth = (int) (width - colorCount * COLOR_SPACING - 18.0f - textOffset);
        List<String> lines = StringUtil.wrapLines(font, setting.displayName(), wrapWidth);
        // Оригинал: fontHeight = 14.0F (Fonts.getSize(14))
        float fontHeight = 14.0f;
        float wrappedHeight = lines.size() * fontHeight;
        this.height = (int) (18.0f + Math.max(0.0f, (wrappedHeight - fontHeight) / 2.0f));

        float lineY = textY;
        for (String line : lines) {
            font.drawString(context.getMatrices(), line, textX, lineY, textColor);
            lineY += fontHeight;
        }

        // Рендерим цветные круги справа
        for (int i = 0; i < colorCount; i++) {
            float circleX = getColorCircleX(i, colorCount);
            float circleY = y + height / 2.0f - 3.5f;

            int color = multiColorSetting.getColor(i);
            renderColorCircle(context, circleX, circleY, color);
        }
    }

    /**
     * Вычисляет X-позицию цветного круга по индексу.
     */
    private float getColorCircleX(int index, int colorCount) {
        // Круги располагаются справа налево
        // Последний круг (index = colorCount-1) на позиции COLOR_RIGHT_MARGIN от правого края
        int reverseIndex = colorCount - 1 - index;
        return x + width - COLOR_RIGHT_MARGIN - reverseIndex * COLOR_SPACING;
    }

    /**
     * Рендерит цветной круг с outline.
     */
    private void renderColorCircle(
            DrawContext context,
            float circleX,
            float circleY,
            int color
    ) {
        // Оригинал: заливка БЕЗ multAlpha (цвет как есть)
        // Заполненный круг (round=3.5 для 7x7)
        ShapeRenderer.drawRoundedRect(
                context.getMatrices(),
                circleX, circleY,
                COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE,
                COLOR_CIRCLE_ROUND,
                color
        );

        // Outline (thickness=2, softness=1 как в оригинале)
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha);

        ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                circleX, circleY,
                COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE,
                COLOR_CIRCLE_ROUND,
                2.0f,
                1.0f,
                0,
                outlineColor
        );
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible()) {
            return false;
        }

        // Клик по иконке сброса
        if (button == 0 && resetIcon.isHovered(mouseX, mouseY)) {
            multiColorSetting.reset();
            return true;
        }

        int colorCount = multiColorSetting.colorCount();

        // Проверяем клик по каждому цветному кругу
        for (int i = 0; i < colorCount; i++) {
            if (isColorCircleHovered(mouseX, mouseY, i, colorCount)) {
                if (button == 0) {
                    // ЛКМ - открыть ColorWindow для этого цвета
                    multiColorSetting.setSelectedColorIndex(i);
                    openColorWindow((int) mouseX, (int) mouseY, i);
                    return true;
                } else if (button == 1) {
                    // ПКМ - выбрать этот цвет
                    multiColorSetting.setSelectedColorIndex(i);
                    GuiSounds.click();
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Проверяет, наведена ли мышь на цветной круг.
     */
    private boolean isColorCircleHovered(double mouseX, double mouseY, int index, int colorCount) {
        float circleX = getColorCircleX(index, colorCount);
        float circleY = y + height / 2.0f - 3.5f;
        return GuiMath.isHovered(mouseX, mouseY, circleX, circleY, COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE);
    }

    /**
     * Открывает окно выбора цвета для указанного индекса.
     */
    private void openColorWindow(int mouseX, int mouseY, int colorIndex) {
        WindowManager windowManager = WindowManager.getInstance();

        // Ищем существующее окно
        ColorWindow existing = windowManager.findWindow(ColorWindow.class);

        if (existing != null) {
            // Закрываем существующее
            windowManager.close(existing);
            GuiSounds.closeGui(1.0f, 1.5f);
        } else {
            // Открываем новое
            GuiSounds.openGui(1.0f, 1.5f);

            int windowWidth = ColorWindow.DEFAULT_WIDTH;
            int windowHeight = ColorWindow.DEFAULT_HEIGHT;

            // Вычисляем позицию с учётом границ экрана
            MinecraftClient client = MinecraftClient.getInstance();
            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();

            int windowX = Math.max(0, Math.min(mouseX + 10, screenWidth - windowWidth));
            int windowY = Math.max(0, Math.min(mouseY + 10, screenHeight - windowHeight));

            // Создаём ColorWindow с getter/setter для конкретного цвета
            ColorWindow colorWindow = new ColorWindow(
                () -> multiColorSetting.getColor(colorIndex),
                color -> multiColorSetting.setColor(colorIndex, color),
                ColorPresets::copyDefault
            );

            colorWindow.position(windowX, windowY)
                       .size(windowWidth, windowHeight)
                       .draggable(true);
            windowManager.add(colorWindow);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover detection (1:1 override из оригинала MultiColorComponent)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }

        int colorCount = multiColorSetting.colorCount();

        // Проверяем каждый цветной круг
        for (int i = 0; i < colorCount; i++) {
            float circleX = getColorCircleX(i, colorCount);
            float circleY = y + height / 2.0f - 3.5f;
            if (GuiMath.isHovered(mouseX, mouseY, circleX, circleY, COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE)) {
                return true;
            }
        }

        // Проверяем текстовую область (1:1 с оригиналом: x+9, y+6, width - colorCount*9 - 18, height - 12)
        return GuiMath.isHovered(mouseX, mouseY,
                x + PADDING_LEFT, y + 6.0f,
                width - colorCount * COLOR_SPACING - 18.0f, height - 12.0f);
    }

}
