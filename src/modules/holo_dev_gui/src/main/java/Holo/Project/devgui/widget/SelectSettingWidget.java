/**
 * Виджет для Select настройки (циклический выбор).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class SelectSettingWidget implements SettingWidget {

    private static final int HEIGHT = 20;

    private static final int LABEL_COLOR = 0xFFCCCCCC;
    private static final int VALUE_COLOR = 0xFF4FC3F7;
    private static final int VALUE_BG = 0x40283240;
    private static final int BORDER = 0x40303840;

    private final SelectSetting<?> setting;

    public SelectSettingWidget(@NotNull SelectSetting<?> setting) {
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

        // Значение справа
        String value = String.valueOf(setting.value());
        int valueWidth = textRenderer.getWidth(value);
        int valueX = x + width - valueWidth - 10;
        int valueY = y + (HEIGHT - 9) / 2;

        int bgX = valueX - 4;
        int bgY = y + 2;
        int bgW = valueWidth + 8;
        int bgH = HEIGHT - 4;

        context.fill(bgX, bgY, bgX + bgW, bgY + bgH, VALUE_BG);
        context.fill(bgX, bgY, bgX + bgW, bgY + 1, BORDER);
        context.fill(bgX, bgY + bgH - 1, bgX + bgW, bgY + bgH, BORDER);
        context.fill(bgX, bgY, bgX + 1, bgY + bgH, BORDER);
        context.fill(bgX + bgW - 1, bgY, bgX + bgW, bgY + bgH, BORDER);

        context.drawTextWithShadow(textRenderer, value, valueX, valueY, VALUE_COLOR);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width) {
        if (mouseX < x || mouseX >= x + width || mouseY < y || mouseY >= y + HEIGHT) {
            return false;
        }

        if (button == 0) {
            setting.next();
            return true;
        }

        if (button == 1) {
            setting.previous();
            return true;
        }

        return false;
    }
}
