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

    static void draw(GuiGraphics graphics, List<String> rows, int x, int y, boolean background) {
        if (rows.isEmpty()) {
            return;
        }
        int size = KurumaFonts.DEFAULT_SIZE;
        int width = 0;
        for (int index = 0; index < rows.size(); index++) {
            width = Math.max(width, Math.round(KurumaFonts.width(rows.get(index), size)));
        }
        if (background) {
            KurumaRender.roundedRect(graphics, x - PADDING, y - PADDING, width + PADDING * 2,
                rows.size() * ROW_HEIGHT + PADDING, RADIUS, SOFTNESS, BACKGROUND);
        }
        for (int index = 0; index < rows.size(); index++) {
            KurumaRender.text(graphics, rows.get(index), x, y + index * ROW_HEIGHT, TEXT, size);
        }
    }
}
