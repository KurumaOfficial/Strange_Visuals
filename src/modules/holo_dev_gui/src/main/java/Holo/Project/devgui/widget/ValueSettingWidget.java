/**
 * Виджет для числовой настройки (slider).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.ValueSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class ValueSettingWidget implements SettingWidget {

    private static final int HEIGHT = 28;
    private static final int SLIDER_HEIGHT = 6;
    private static final int SLIDER_KNOB_SIZE = 10;

    // Colors
    private static final int LABEL_COLOR = 0xFFCCCCCC;
    private static final int VALUE_COLOR = 0xFF4FC3F7;
    private static final int SLIDER_BG = 0x40303840;
    private static final int SLIDER_FILL = 0xFF4FC3F7;
    private static final int SLIDER_KNOB = 0xFFFFFFFF;
    private static final int SLIDER_KNOB_HOVER = 0xFFE0E0E0;

    private final ValueSetting<? extends Number> setting;
    private boolean dragging = false;

    public ValueSettingWidget(@NotNull ValueSetting<? extends Number> setting) {
        this.setting = setting;
    }

    @Override
    @NotNull
    public Setting<?> setting() {
        return setting;
    }

    @Override
    public int height() {
        return HEIGHT;
    }

    @Override
    public void render(@NotNull DrawContext context, int x, int y, int width, int mouseX, int mouseY, boolean hovered) {
        TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;

        // Label слева
        context.drawTextWithShadow(textRenderer, setting.displayName(), x, y + 2, LABEL_COLOR);

        // Значение справа от label
        String valueStr = formatValue();
        int labelWidth = textRenderer.getWidth(setting.displayName());
        context.drawTextWithShadow(textRenderer, valueStr, x + labelWidth + 8, y + 2, VALUE_COLOR);

        // Slider снизу
        int sliderY = y + 14;
        int sliderWidth = width - 4;

        // Вычисляем позицию knob
        double progress = getProgress();
        int knobX = x + 2 + (int) ((sliderWidth - SLIDER_KNOB_SIZE) * progress);

        boolean sliderHovered = hovered &&
            mouseY >= sliderY - 2 && mouseY < sliderY + SLIDER_HEIGHT + 2;

        // Фон slider
        context.fill(x + 2, sliderY, x + 2 + sliderWidth, sliderY + SLIDER_HEIGHT, SLIDER_BG);

        // Заполненная часть
        int fillWidth = (int) ((sliderWidth - SLIDER_KNOB_SIZE) * progress) + SLIDER_KNOB_SIZE / 2;
        context.fill(x + 2, sliderY, x + 2 + fillWidth, sliderY + SLIDER_HEIGHT, SLIDER_FILL);

        // Knob
        int knobY = sliderY - (SLIDER_KNOB_SIZE - SLIDER_HEIGHT) / 2;
        int knobColor = (sliderHovered || dragging) ? SLIDER_KNOB_HOVER : SLIDER_KNOB;
        context.fill(knobX, knobY, knobX + SLIDER_KNOB_SIZE, knobY + SLIDER_KNOB_SIZE, knobColor);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width) {
        if (button != 0) return false;

        int sliderY = y + 14;
        int sliderWidth = width - 4;

        if (mouseY >= sliderY - 4 && mouseY < sliderY + SLIDER_HEIGHT + 4 &&
            mouseX >= x && mouseX < x + width) {
            dragging = true;
            updateValueFromMouse(mouseX, x + 2, sliderWidth);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && dragging) {
            dragging = false;
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY, int x, int y, int width) {
        if (dragging) {
            int sliderWidth = width - 4;
            updateValueFromMouse(mouseX, x + 2, sliderWidth);
            return true;
        }
        return false;
    }

    private double getProgress() {
        double min = setting.min().doubleValue();
        double max = setting.max().doubleValue();
        double val = setting.value().doubleValue();
        return (val - min) / (max - min);
    }

    private void updateValueFromMouse(double mouseX, int sliderX, int sliderWidth) {
        int effectiveSliderWidth = Math.max(1, sliderWidth - SLIDER_KNOB_SIZE);
        double progress = (mouseX - sliderX - SLIDER_KNOB_SIZE / 2.0) / effectiveSliderWidth;
        progress = Math.max(0, Math.min(1, progress));

        double min = setting.min().doubleValue();
        double max = setting.max().doubleValue();
        double step = setting.step().doubleValue();

        double rawValue = min + progress * (max - min);

        // Snap to step
        if (step > 0) {
            rawValue = Math.round(rawValue / step) * step;
        }

        // Clamp
        rawValue = Math.max(min, Math.min(max, rawValue));

        // Set value based on type
        Number currentValue = setting.value();
        if (currentValue instanceof Float) {
            @SuppressWarnings("unchecked")
            ValueSetting<Float> floatSetting = (ValueSetting<Float>) setting;
            floatSetting.setValue((float) rawValue);
        } else if (currentValue instanceof Double) {
            @SuppressWarnings("unchecked")
            ValueSetting<Double> doubleSetting = (ValueSetting<Double>) setting;
            doubleSetting.setValue(rawValue);
        } else if (currentValue instanceof Integer) {
            @SuppressWarnings("unchecked")
            ValueSetting<Integer> intSetting = (ValueSetting<Integer>) setting;
            intSetting.setValue((int) Math.round(rawValue));
        } else if (currentValue instanceof Long) {
            @SuppressWarnings("unchecked")
            ValueSetting<Long> longSetting = (ValueSetting<Long>) setting;
            longSetting.setValue(Math.round(rawValue));
        }
    }

    private String formatValue() {
        Number value = setting.value();
        int decimals = setting.decimalPlaces();
        String suffix = setting.suffix();

        if (value instanceof Float || value instanceof Double) {
            return String.format("%." + decimals + "f", value.doubleValue()) + suffix;
        } else if (value instanceof Long) {
            return String.valueOf(value.longValue()) + suffix;
        } else {
            return String.valueOf(value.intValue()) + suffix;
        }
    }
}
