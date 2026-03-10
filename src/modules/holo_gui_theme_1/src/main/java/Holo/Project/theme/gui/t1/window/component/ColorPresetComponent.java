package Holo.Project.theme.gui.t1.window.component;

import Holo.Project.api.system.font.FontRenderer;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Компонент списка цветовых пресетов.
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.component.ColorPresetComponent
 *
 * Оригинальные константы:
 * - Label X: x + 6.0F, Y: y + 112.0F
 * - Grid start X: x + 6.0F, Y: y + 117.0F
 * - Button size: 13x13 (включая spacing)
 * - Buttons per row: 11
 * - Font: Fonts.getSize(11)
 * - Локализация: "ui.prepared_swatches" (пока хардкод)
 */
public final class ColorPresetComponent extends AbstractComponent {

    // Константы (1:1 с оригиналом)
    private static final float LABEL_X = 6.0f;
    private static final float LABEL_Y = 112.0f;
    private static final float GRID_X = 6.0f;
    private static final float GRID_Y = 117.0f;
    private static final int BUTTON_SIZE = 13;  // 8px button + 5px spacing
    private static final int BUTTONS_PER_ROW = 11;
    private static final float EMPTY_WINDOW_HEIGHT = 132.0f;

    private final List<ColorPresetButton> colorPresetButtonList = new ArrayList<>();
    private final Supplier<int[]> presetsGetter;
    private final Consumer<Integer> colorSetter;

    private float windowHeight;

    public ColorPresetComponent(Supplier<int[]> presetsGetter, Consumer<Integer> colorSetter) {
        this.presetsGetter = presetsGetter;
        this.colorSetter = colorSetter;

        // Инициализация кнопок
        int[] presets = presetsGetter.get();
        if (presets != null) {
            for (int preset : presets) {
                colorPresetButtonList.add(new ColorPresetButton(colorSetter, preset));
            }
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Label (если есть пресеты)
        if (!colorPresetButtonList.isEmpty()) {
            FontRenderer font = Fonts.getSize(11);
            font.drawString(
                context.getMatrices(),
                GuiLocalization.get("ui.prepared_swatches"),
                this.x + LABEL_X,
                this.y + LABEL_Y,
                0xFFFFFFFF
            );
        }

        // Grid пресетов
        int xOffset = 0;
        int yOffset = 0;
        int colorIndex = 0;

        for (ColorPresetButton button : colorPresetButtonList) {
            button.x = this.x + GRID_X + xOffset;
            button.y = this.y + GRID_Y + yOffset;
            button.render(context, mouseX, mouseY, delta);

            xOffset += BUTTON_SIZE;
            if (++colorIndex >= BUTTONS_PER_ROW) {
                colorIndex = 0;
                xOffset = 0;
                yOffset += BUTTON_SIZE - 1;  // -1 для более плотной сетки
            }
        }

        // Вычисляем высоту окна
        // Оригинал: 156 + yOffset - yOffset / 2
        this.windowHeight = colorPresetButtonList.isEmpty()
            ? EMPTY_WINDOW_HEIGHT
            : 156.0f + yOffset - yOffset / 2.0f;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (ColorPresetButton presetButton : colorPresetButtonList) {
            if (presetButton.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (colorPresetButtonList.isEmpty()) {
            return false;
        }

        for (ColorPresetButton button : colorPresetButtonList) {
            if (button.isHover(mouseX, mouseY)) {
                return true;
            }
        }

        float labelX = this.x + LABEL_X;
        float labelY = this.y + LABEL_Y;
        float labelWidth = BUTTONS_PER_ROW * BUTTON_SIZE;
        float labelHeight = 10.0f;
        return GuiMath.isHovered(mouseX, mouseY, labelX, labelY - 2.0f, labelWidth, labelHeight + 4.0f);
    }

    /**
     * Возвращает вычисленную высоту окна с учётом количества пресетов.
     */
    public float getWindowHeight() {
        return windowHeight;
    }
}

