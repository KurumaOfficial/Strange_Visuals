/**
 * Read-only fallback widget for settings that Dev GUI does not edit directly.
 *
 * <p>Важно: настройка больше не пропадает из панели silently. Пользователь
 * видит тип и текущее значение, даже если для него пока нет интерактивного
 * редактора.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class UnsupportedSettingWidget implements SettingWidget {

    private static final int HEIGHT = 28;

    private static final int LABEL_COLOR = 0xFFCCCCCC;
    private static final int TYPE_COLOR = 0xFFFFB74D;
    private static final int VALUE_COLOR = 0xFF8A94A6;
    private static final int BG = 0x20283240;
    private static final int BORDER = 0x40303840;

    private final Setting<?> setting;

    public UnsupportedSettingWidget(@NotNull Setting<?> setting) {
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

        context.fill(x, y, x + width, y + HEIGHT, BG);
        context.fill(x, y, x + width, y + 1, BORDER);
        context.fill(x, y + HEIGHT - 1, x + width, y + HEIGHT, BORDER);
        context.fill(x, y, x + 1, y + HEIGHT, BORDER);
        context.fill(x + width - 1, y, x + width, y + HEIGHT, BORDER);

        context.drawTextWithShadow(textRenderer, setting.displayName(), x + 6, y + 4, LABEL_COLOR);
        context.drawTextWithShadow(textRenderer, "Read-only: " + setting.type(), x + 6, y + 15, TYPE_COLOR);

        String value = String.valueOf(setting.value());
        int maxWidth = Math.max(0, width - 12);
        if (textRenderer.getWidth(value) > maxWidth) {
            value = textRenderer.trimToWidth(value, Math.max(0, maxWidth - textRenderer.getWidth("..."))) + "...";
        }
        context.drawTextWithShadow(textRenderer, value, x + width - 6 - textRenderer.getWidth(value), y + 15, VALUE_COLOR);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width) {
        return false;
    }
}
