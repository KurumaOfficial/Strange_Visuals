package dev.kuruma.features.client;

import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The row panel shared by the HUD elements that draw a list of lines.
 *
 * <p>One place measures the widest row, draws a single background and then the rows, so every list
 * looks the same and a padding change is made once. The frame path allocates nothing: the caller
 * owns the prepared list of strings.
 *
 * <p>Every method takes panel coordinates: the top-left corner for {@link #draw}, the right edge and
 * top for {@link #drawRight}, and so on. Text is inset by {@link #PADDING}.
 */
final class LabelPanel {

    static final int ROW_HEIGHT = 11;
    static final int PADDING = 4;

    private static final int BACKGROUND = 0xB4000000;
    private static final int TEXT = 0xFFFFFFFF;
    private static final float SOFTNESS = 0.5f;
    private static final int RADIUS = 3;

    private LabelPanel() {
    }

    /** Draws the panel with its top-left corner at {@code (x, y)}. */
    static void draw(GuiGraphics graphics, List<String> rows, int x, int y, boolean background) {
        if (rows.isEmpty()) {
            return;
        }
        drawMeasured(graphics, rows, x + PADDING, y + PADDING, width(rows), background);
    }

    /** Draws the panel against the right edge; {@code right} is the panel's right edge. */
    static void drawRight(GuiGraphics graphics, List<String> rows, int right, int y, boolean background) {
        if (rows.isEmpty()) {
            return;
        }
        int width = width(rows);
        drawMeasured(graphics, rows, right - width - PADDING, y + PADDING, width, background);
    }

    /** Draws the panel against the bottom edge; {@code bottom} is the panel's bottom edge. */
    static void drawBottomLeft(GuiGraphics graphics, List<String> rows, int left, int bottom, boolean background) {
        if (rows.isEmpty()) {
            return;
        }
        drawMeasured(graphics, rows, left + PADDING, bottom - rows.size() * ROW_HEIGHT, width(rows), background);
    }

    /** Draws the panel horizontally centred on the screen. */
    static void drawCentered(GuiGraphics graphics, List<String> rows, int y, boolean background) {
        if (rows.isEmpty()) {
            return;
        }
        int width = width(rows);
        int x = (graphics.guiWidth() - width - PADDING * 2) / 2;
        drawMeasured(graphics, rows, x + PADDING, y + PADDING, width, background);
    }

    private static void drawMeasured(
        GuiGraphics graphics, List<String> rows, int x, int y, int textWidth, boolean background
    ) {
        int size = KurumaFonts.DEFAULT_SIZE;
        if (background) {
            KurumaRender.roundedRect(graphics, x - PADDING, y - PADDING, textWidth + PADDING * 2,
                rows.size() * ROW_HEIGHT + PADDING, RADIUS, SOFTNESS, BACKGROUND);
        }
        for (int index = 0; index < rows.size(); index++) {
            KurumaRender.text(graphics, rows.get(index), x, y + index * ROW_HEIGHT, TEXT, size);
        }
    }

    private static int width(List<String> rows) {
        int size = KurumaFonts.DEFAULT_SIZE;
        int width = 0;
        for (int index = 0; index < rows.size(); index++) {
            width = Math.max(width, Math.round(KurumaFonts.width(rows.get(index), size)));
        }
        return width;
    }
}
