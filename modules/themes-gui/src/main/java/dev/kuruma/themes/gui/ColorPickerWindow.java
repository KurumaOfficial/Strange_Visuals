package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Floating ARGB color editor used by the default GUI theme.
 *
 * <p>The editor uses four channel sliders instead of the Soup HSV square. It is intentionally
 * isolated behind {@link ColorTarget} so the visual editor can be replaced without touching setting
 * rows or feature cards.</p>
 */
final class ColorPickerWindow {
    static final int WIDTH = 150;
    static final int HEIGHT = 165;

    private static final int TITLE_HEIGHT = 18;
    private static final int SLIDER_START_Y = 58;
    private static final int SLIDER_STEP = 22;
    private static final int TRACK_X = 38;
    private static final int TRACK_WIDTH = 92;
    private static final int TRACK_HEIGHT = 6;

    private final ColorTarget target;
    private final LocalizationService localization;

    private int x;
    private int y;
    private boolean dragging;
    private int dragOffsetX;
    private int dragOffsetY;
    private int draggingChannel = -1;
    private boolean closed;
    private int cachedColor = -1;
    private String cachedHex = "";

    ColorPickerWindow(ColorTarget target, int x, int y, LocalizationService localization) {
        this.target = target;
        this.x = x;
        this.y = y;
        this.localization = localization;
    }

    boolean isClosed() {
        return closed;
    }

    void render(GuiGraphics graphics, int mouseX, int mouseY, ThemePalette palette, int accent) {
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            WIDTH,
            HEIGHT,
            4,
            GuiPaint.SOFTNESS,
            palette.mainGuiColor(),
            palette.outlineColor()
        );
        KurumaRender.roundedRect(
            graphics,
            x,
            y,
            WIDTH,
            TITLE_HEIGHT,
            4,
            GuiPaint.SOFTNESS,
            palette.guiRectColor2()
        );

        GuiPaint.text(
            graphics,
            localization.get("gui.color.title"),
            x + 8,
            y + 5,
            palette.textColor(),
            14
        );
        GuiPaint.text(graphics, "x", x + WIDTH - 14, y + 4, palette.descriptionColor(), 14);

        int color = target.color();
        int previewX = x + 10;
        int previewY = y + 26;
        KurumaRender.roundedRect(graphics, previewX, previewY, 30, 22, 3, 0.5f, color);
        KurumaRender.roundedRect(
            graphics,
            previewX,
            previewY,
            30,
            22,
            3,
            0.5f,
            palette.outlineColor()
        );
        KurumaRender.roundedRect(graphics, previewX + 1, previewY + 1, 28, 20, 2, 0.5f, color);

        if (color != cachedColor) {
            cachedColor = color;
            cachedHex = String.format("#%08X", color);
        }
        GuiPaint.text(graphics, cachedHex, x + 48, y + 32, palette.textColor(), 12);

        int alpha = (color >>> 24) & 0xFF;
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        drawSlider(graphics, palette, 0, "R", red, 0xFFFF4D4D);
        drawSlider(graphics, palette, 1, "G", green, 0xFF4DFF6A);
        drawSlider(graphics, palette, 2, "B", blue, 0xFF4D8DFF);
        drawSlider(graphics, palette, 3, "A", alpha, 0xFFD0D0D0);

        GuiPaint.text(
            graphics,
            localization.get("gui.color.hint"),
            x + 10,
            y + HEIGHT - 14,
            palette.descriptionColor(),
            12
        );
    }

    private void drawSlider(
        GuiGraphics graphics,
        ThemePalette palette,
        int index,
        String label,
        int value,
        int channelColor
    ) {
        int rowY = y + SLIDER_START_Y + index * SLIDER_STEP;
        GuiPaint.text(graphics, label, x + 12, rowY - 2, palette.textColor(), 12);
        KurumaRender.roundedRect(
            graphics,
            x + TRACK_X,
            rowY,
            TRACK_WIDTH,
            TRACK_HEIGHT,
            3,
            0.5f,
            palette.rectDarkerColor()
        );
        int filled = Math.max(1, Math.round(TRACK_WIDTH * (value / 255.0f)));
        KurumaRender.roundedRect(
            graphics,
            x + TRACK_X,
            rowY,
            filled,
            TRACK_HEIGHT,
            3,
            0.5f,
            channelColor
        );
        int thumbX = x + TRACK_X + filled;
        KurumaRender.roundedRect(
            graphics,
            thumbX - 3,
            rowY - 2,
            6,
            10,
            3,
            0.5f,
            palette.mainGuiColor()
        );
        KurumaRender.roundedRect(
            graphics,
            thumbX - 2,
            rowY - 1,
            4,
            8,
            2,
            0.5f,
            channelColor
        );
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (!GuiPaint.hovered(mouseX, mouseY, x, y, WIDTH, HEIGHT)) {
            return false;
        }
        if (GuiPaint.hovered(mouseX, mouseY, x + WIDTH - 18, y, 18, TITLE_HEIGHT)) {
            closed = true;
            return true;
        }
        if (GuiPaint.hovered(mouseX, mouseY, x, y, WIDTH, TITLE_HEIGHT)) {
            dragging = true;
            dragOffsetX = (int) (x - mouseX);
            dragOffsetY = (int) (y - mouseY);
            return true;
        }

        int channel = channelAt(mouseX, mouseY);
        if (channel >= 0) {
            draggingChannel = channel;
            updateChannel(mouseX, channel);
            return true;
        }
        return true;
    }

    boolean mouseDragged(double mouseX, double mouseY) {
        if (dragging) {
            x = Math.max(0, (int) (mouseX + dragOffsetX));
            y = Math.max(0, (int) (mouseY + dragOffsetY));
            return true;
        }
        if (draggingChannel >= 0) {
            updateChannel(mouseX, draggingChannel);
            return true;
        }
        return false;
    }

    boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        boolean handled = dragging || draggingChannel >= 0;
        dragging = false;
        draggingChannel = -1;
        return handled;
    }

    private int channelAt(double mouseX, double mouseY) {
        if (mouseX < x + TRACK_X || mouseX > x + TRACK_X + TRACK_WIDTH) {
            return -1;
        }
        for (int i = 0; i < 4; i++) {
            int rowY = y + SLIDER_START_Y + i * SLIDER_STEP;
            if (mouseY >= rowY - 4 && mouseY <= rowY + TRACK_HEIGHT + 4) {
                return i;
            }
        }
        return -1;
    }

    private void updateChannel(double mouseX, int channel) {
        float progress = (float) ((mouseX - (x + TRACK_X)) / TRACK_WIDTH);
        progress = Math.max(0.0f, Math.min(1.0f, progress));
        int value = Math.round(progress * 255.0f);
        int color = target.color();
        int alpha = (color >>> 24) & 0xFF;
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        switch (channel) {
            case 0 -> red = value;
            case 1 -> green = value;
            case 2 -> blue = value;
            case 3 -> alpha = value;
            default -> {
                return;
            }
        }
        target.color((alpha << 24) | (red << 16) | (green << 8) | blue);
    }
}
