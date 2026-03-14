/**
 * Компонент слайдера для ValueSetting (числовые настройки).
 *
 * <p>Визуал:</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Текущее значение справа сверху</li>
 *   <li>Слайдер 45px внизу справа</li>
 *   <li>Круглый thumb 6x6 с клиентским цветом</li>
 *   <li>Звук при изменении шага</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Компонент настройки типа Value (слайдер).
 */
public final class SliderSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала ValueComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина слайдера */
    private static final float SLIDER_WIDTH = 45.0f;

    /** Высота трека слайдера */
    private static final float SLIDER_TRACK_HEIGHT = 1.0f;

    /** Размер thumb (круглая ручка) */
    private static final float THUMB_SIZE = 6.0f;

    /** Отступ справа для слайдера */
    private static final float SLIDER_RIGHT_MARGIN = 9.0f;

    /** Высота строки с учётом слайдера */
    private static final int SLIDER_ROW_HEIGHT = 24;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final ValueSetting<?> valueSetting;
    /** Флаг перетаскивания */
    private boolean dragging = false;

    /** Анимированная позиция слайдера */
    private double animatedPosition = 0.0;

    /** Предыдущее значение для определения изменения (звук) */
    private Number previousValue;

    /** Hover над слайдером */
    private boolean sliderHovered = false;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент слайдера.
     *
     * @param setting настройка типа Value
     */
    public SliderSettingComponent(@NotNull ValueSetting<?> setting) {
        super(setting);
        this.valueSetting = setting;
        this.previousValue = setting.value();
        this.height = SLIDER_ROW_HEIGHT;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        float textOffset = getTextOffset();
        String wrapped = StringUtil.wrap(valueSetting.displayName(), (int) (width - 68.0F - textOffset), 14);
        float wrappedHeight = Fonts.getSize(14).getStringHeight(wrapped);
        height = (int) (SLIDER_ROW_HEIGHT + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F));

        FontRenderer nameFont = Fonts.getSize(14, Fonts.Type.INTER_BOLD);
        FontRenderer valueFont = Fonts.getSize(12, Fonts.Type.INTER_BOLD);

        // Обновляем hover состояние
        sliderHovered = isSliderHovered(mouseX, mouseY);

        // Вычисляем позиции
        float sliderX = x + width - SLIDER_WIDTH - SLIDER_RIGHT_MARGIN;
        float sliderY = y + height - 15.0f;

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        nameFont.drawString(context.getMatrices(), wrapped, textX, textY, textColor);

        // Рендерим текущее значение (справа сверху)
        String valueStr = formatValue();
        int valueColor = GuiColors.multAlpha(GuiColors.CLIENT_COLOR, currentAlpha);
        float valueX = x + width - SLIDER_RIGHT_MARGIN - valueFont.getStringWidth(valueStr);
        valueFont.drawString(context.getMatrices(), valueStr, valueX, y + 3.0F, valueColor);

        // Обрабатываем перетаскивание
        if (dragging) {
            handleDragging(mouseX);
        }

        // Рендерим слайдер
        renderSlider(context, sliderX, sliderY);
    }

    /**
     * Рендерит слайдер с треком и thumb.
     *
     * <p>Порт из оригинала ValueComponent.getDifference():</p>
     * <ul>
     *   <li>Трек фона: серый прямоугольник</li>
     *   <li>Заполненная часть: вертикальный градиент CLIENT_COLOR → CLIENT_COLOR.darker()</li>
     *   <li>Thumb: круглая ручка 6x6 с двумя слоями</li>
     * </ul>
     */
    private void renderSlider(DrawContext context, float sliderX, float sliderY) {
        // Вычисляем позицию thumb
        Number currentValue = valueSetting.value();
        double min = valueSetting.min().doubleValue();
        double max = valueSetting.max().doubleValue();
        double percent = (currentValue.doubleValue() - min) / (max - min);

        // Интерполируем анимированную позицию (как в оригинале: MathUtil.interpolate)
        double targetPosition = percent * SLIDER_WIDTH;
        animatedPosition = GuiMath.lerp(animatedPosition, targetPosition, 0.3);

        // Цвета (1:1 с оригиналом)
        // Оригинал: int bgColor = ColorUtil.multAlpha(758006093, this.currentAlpha);
        // 758006093 = 0x2D2E414D (ARGB: alpha=45, R=46, G=65, B=77)
        int bgColor = GuiColors.multAlpha(0x2D2E414D, currentAlpha);
        int sliderColor = GuiColors.multAlpha(GuiColors.CLIENT_COLOR, currentAlpha);
        int sliderDarkColor = GuiColors.multAlpha(new Color(GuiColors.CLIENT_COLOR).darker().getRGB(), currentAlpha);

        // Трек фона (серый, без скругления как в оригинале)
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(), sliderX, sliderY, SLIDER_WIDTH, SLIDER_TRACK_HEIGHT,
            0.0f, bgColor);

        // Заполненная часть (вертикальный градиент как в оригинале)
        float animPos = (float) animatedPosition;
        if (animPos > 0) {
            ShapeRenderer.drawVerticalGradientRect(
                context.getMatrices(), sliderX, sliderY, animPos, SLIDER_TRACK_HEIGHT,
                0.0f, sliderColor, sliderDarkColor);
        }

        // Thumb
        renderThumb(context, sliderX, sliderY);
    }

    /**
     * Рендерит thumb (круглую ручку).
     *
     * <p>Порт из оригинала ValueComponent:</p>
     * <pre>
     * float v = clamp(x + width - 45 + animation, 0, x + width - 4);
     * rect(v - 10, sliderY - 2.5, 6, 6) round=3 — внешний круг
     * rect(v - 8.8, sliderY - 1.5, 4, 4) round=2 — внутренний круг
     * </pre>
     */
    private void renderThumb(DrawContext context, float sliderX, float sliderY) {
        // Позиция thumb — 1:1 оригинал ValueComponent:
        // v = clamp(x + width - 45 + animation, 0, x + width - 4)
        // ВАЖНО: оригинал НЕ вычитает SLIDER_RIGHT_MARGIN (9) при вычислении v.
        // Добавление - SLIDER_RIGHT_MARGIN сдвигает thumb на 9px левее трека.
        float v = (float) MathHelper.clamp(
            x + width - SLIDER_WIDTH + animatedPosition,
            0.0f,
            x + width - 4.0f
        );

        // Оригинал: rect(v - 10, sliderY - 2.5, 6, 6)
        float thumbOuterX = v - 10.0f;
        float thumbOuterY = sliderY - 2.5f;

        // Цвета (используем multAlpha как в оригинале)
        int thumbBgColor = GuiColors.multAlpha(GuiColors.MAIN_GUI_COLOR, currentAlpha);
        int thumbColor = GuiColors.multAlpha(GuiColors.CLIENT_COLOR, currentAlpha);

        // Внешний круг 6x6 с round=3.0 (полный круг)
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(), thumbOuterX, thumbOuterY, THUMB_SIZE, THUMB_SIZE,
            3.0f, thumbBgColor);

        // Внутренний круг 4x4 с round=2.0 (полный круг)
        // Оригинал: rect(v - 8.8, sliderY - 1.5, 4, 4)
        float thumbInnerX = v - 8.8f;
        float thumbInnerY = sliderY - 1.5f;
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(), thumbInnerX, thumbInnerY, 4.0f, 4.0f,
            2.0f, thumbColor);
    }

    // ═══════════════════════════════════════════════════════════════
    // Value handling
    // ═══════════════════════════════════════════════════════════════

    /**
     * Обрабатывает перетаскивание слайдера.
     *
     * <p>Порт из оригинала ValueComponent.changeValue():</p>
     * <pre>
     * BigDecimal bd = BigDecimal.valueOf(difference / 45 * (max - min) + min)
     *     .setScale(2, RoundingMode.HALF_UP);
     * if (dragging) {
     *     float value = difference == 0 ? min : bd.floatValue();
     *     if (setting.isInteger()) value = (int)value;
     *     if (value != previousValue) playSound(SLIDER_STEP);
     *     setting.setValue(value);
     * }
     * </pre>
     */
    private void handleDragging(int mouseX) {
        float sliderX = x + width - SLIDER_WIDTH - SLIDER_RIGHT_MARGIN;

        // Вычисляем позицию мыши относительно слайдера
        float relativeX = MathHelper.clamp(mouseX - sliderX, 0, SLIDER_WIDTH);

        // Вычисляем новое значение (1:1 с оригиналом)
        double min = valueSetting.min().doubleValue();
        double max = valueSetting.max().doubleValue();

        // Оригинал: BigDecimal.valueOf(difference / 45 * (max - min) + min).setScale(2, HALF_UP)
        BigDecimal bd = BigDecimal.valueOf(relativeX / SLIDER_WIDTH * (max - min) + min)
            .setScale(2, RoundingMode.HALF_UP);

        double newValue;
        if (relativeX == 0) {
            newValue = min;
        } else {
            newValue = bd.doubleValue();
        }

        // Оригинал: if (setting.isInteger()) value = (int)value;
        // Определяем isInteger по типу значения
        Number currentVal = valueSetting.value();
        boolean isInteger = currentVal instanceof Integer || currentVal instanceof Long;
        if (isInteger) {
            newValue = (int) newValue;
        }

        // Применяем значение
        setValueSafe(newValue);

        // Проверяем изменение для звука
        Number currentValue = valueSetting.value();
        if (!currentValue.equals(previousValue)) {
            GuiSounds.sliderStep();
            previousValue = currentValue;
        }
    }

    /**
     * Безопасно устанавливает значение с учётом типа.
     */
    @SuppressWarnings("unchecked")
    private void setValueSafe(double value) {
        Number currentValue = valueSetting.value();

        if (currentValue instanceof Integer) {
            ((ValueSetting<Integer>) valueSetting).setValue((int) value);
        } else if (currentValue instanceof Float) {
            ((ValueSetting<Float>) valueSetting).setValue((float) value);
        } else if (currentValue instanceof Double) {
            ((ValueSetting<Double>) valueSetting).setValue(value);
        } else if (currentValue instanceof Long) {
            ((ValueSetting<Long>) valueSetting).setValue((long) value);
        }
    }

    /**
     * Форматирует значение для отображения.
     */
    private String formatValue() {
        Number value = valueSetting.value();
        String suffix = valueSetting.suffix() != null ? valueSetting.suffix() : "";

        if (value instanceof Integer || value instanceof Long) {
            return value.toString() + suffix;
        } else {
            // Убираем лишние нули для float/double
            String str = String.format("%.2f", value.doubleValue());
            // Удаляем trailing zeros
            str = str.replaceAll("0+$", "").replaceAll("\\.$", "");
            return str + suffix;
        }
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
            valueSetting.reset();
            return true;
        }

        // Клик по слайдеру - начинаем перетаскивание
        if (button == 0 && isSliderHovered(mouseX, mouseY)) {
            dragging = true;
            GuiSounds.click();
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            dragging = false;
        }
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging && button == 0) {
            handleDragging((int) mouseX);
            return true;
        }
        return false;
    }

    /**
     * Проверяет, наведена ли мышь на слайдер.
     */
    private boolean isSliderHovered(double mouseX, double mouseY) {
        float sliderX = x + width - SLIDER_WIDTH - SLIDER_RIGHT_MARGIN;
        float sliderY = y + height - 15.0f - 2.0f; // Немного расширяем область
        return GuiMath.isHovered(mouseX, mouseY, sliderX, sliderY, SLIDER_WIDTH, THUMB_SIZE + 4);
    }

    /**
     * Возвращает hover состояние слайдера.
     */
    public boolean isSliderHovered() {
        return sliderHovered;
    }
}
