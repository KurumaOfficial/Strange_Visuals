/**
 * Виджет для Boolean настройки (toggle/checkbox).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class BooleanSettingWidget implements SettingWidget {

    private static final int HEIGHT = 20;
    private static final int TOGGLE_WIDTH = 36;
    private static final int TOGGLE_HEIGHT = 16;

    // Colors
    private static final int LABEL_COLOR = 0xFFCCCCCC;
    private static final int TOGGLE_ON_BG = 0xFF2E7D32;
    private static final int TOGGLE_ON_HOVER = 0xFF388E3C;
    private static final int TOGGLE_OFF_BG = 0xFF424242;
    private static final int TOGGLE_OFF_HOVER = 0xFF616161;
    private static final int TOGGLE_KNOB = 0xFFFFFFFF;
    private static final int BORDER = 0x40303840;

    private final BooleanSetting setting;

    public BooleanSettingWidget(@NotNull BooleanSetting setting) {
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
        context.drawTextWithShadow(textRenderer, setting.displayName(), x, y + (HEIGHT - 9) / 2, LABEL_COLOR);

        // Toggle справа
        int toggleX = x + width - TOGGLE_WIDTH;
        int toggleY = y + (HEIGHT - TOGGLE_HEIGHT) / 2;

        boolean toggleHovered = hovered &&
            mouseX >= toggleX && mouseX < toggleX + TOGGLE_WIDTH &&
            mouseY >= toggleY && mouseY < toggleY + TOGGLE_HEIGHT;

        boolean enabled = setting.isEnabled();

        // Фон toggle
        int bgColor;
        if (enabled) {
            bgColor = toggleHovered ? TOGGLE_ON_HOVER : TOGGLE_ON_BG;
        } else {
            bgColor = toggleHovered ? TOGGLE_OFF_HOVER : TOGGLE_OFF_BG;
        }
        context.fill(toggleX, toggleY, toggleX + TOGGLE_WIDTH, toggleY + TOGGLE_HEIGHT, bgColor);

        // Border
        context.fill(toggleX, toggleY, toggleX + TOGGLE_WIDTH, toggleY + 1, BORDER);
        context.fill(toggleX, toggleY + TOGGLE_HEIGHT - 1, toggleX + TOGGLE_WIDTH, toggleY + TOGGLE_HEIGHT, BORDER);
        context.fill(toggleX, toggleY, toggleX + 1, toggleY + TOGGLE_HEIGHT, BORDER);
        context.fill(toggleX + TOGGLE_WIDTH - 1, toggleY, toggleX + TOGGLE_WIDTH, toggleY + TOGGLE_HEIGHT, BORDER);

        // Knob (бегунок)
        int knobSize = TOGGLE_HEIGHT - 4;
        int knobX = enabled ? (toggleX + TOGGLE_WIDTH - knobSize - 2) : (toggleX + 2);
        int knobY = toggleY + 2;
        context.fill(knobX, knobY, knobX + knobSize, knobY + knobSize, TOGGLE_KNOB);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width) {
        if (button != 0) return false;

        int toggleX = x + width - TOGGLE_WIDTH;
        int toggleY = y + (HEIGHT - TOGGLE_HEIGHT) / 2;

        if (mouseX >= toggleX && mouseX < toggleX + TOGGLE_WIDTH &&
            mouseY >= toggleY && mouseY < toggleY + TOGGLE_HEIGHT) {
            setting.toggle();
            return true;
        }
        return false;
    }
}
