package dev.kuruma.render;

import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import dev.kuruma.api.gui.CosmeticsView.Row;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

/**
 * Common layout of text in a cosmetics view - the wardrobe's tabs, cards and settings and the pause card - with the
 * surfaces supplied by the active style (ADR-0476).
 */
public final class CosmeticsPanel {

    public enum Surface { PANEL, DOLL, CATEGORY, ROW, SELECTED, HOVER }

    @FunctionalInterface
    public interface Paint {
        void box(Bounds bounds, Surface surface);
    }

    /** The mark of a card whose item has settings of its own. */
    private static final String MORE = "⚙";

    private CosmeticsPanel() {}

    public static void draw(GuiGraphics graphics, Font font, CosmeticsView view, Paint paint,
                            int primary, int secondary, int accent) {
        paint.box(view.panel(), Surface.PANEL);
        paint.box(view.doll(), Surface.DOLL);
        graphics.drawString(font, font.plainSubstrByWidth(view.title(), view.panel().width() - 18),
            view.panel().x() + 9, view.panel().y() + 9, primary, false);
        if (view.field() != null) {
            paint.box(view.field(), view.field().contains(view.mouseX(), view.mouseY()) ? Surface.HOVER : Surface.ROW);
        }
        var doll = view.doll();
        if (view.caption() != null && !view.caption().isEmpty()) {
            List<FormattedCharSequence> caption = font.split(FormattedText.of(view.caption()), doll.width() - 10);
            for (int i = 0; i < Math.min(2, caption.size()); i++) {
                var line = caption.get(i);
                graphics.drawString(font, line, doll.x() + (doll.width() - font.width(line)) / 2,
                    doll.y() + 6 + i * (font.lineHeight + 1), accent, false);
            }
        }
        centred(graphics, font, view.turnLabel(), doll, doll.bottom() - 13,
            doll.contains(view.mouseX(), view.mouseY()) ? primary : secondary);
        var tabs = view.tabs();
        if (tabs != null) {
            graphics.enableScissor(tabs.x(), tabs.y(), tabs.right(), tabs.bottom());
            try {
                for (var row : view.rows()) {
                    if (row.role() == Role.TAB) {
                        drawLine(graphics, font, view, paint, row, tabs, primary, secondary, accent);
                    }
                }
            } finally {
                graphics.disableScissor();
            }
        }
        var list = view.list();
        graphics.enableScissor(list.x(), list.y(), list.right(), list.bottom());
        try {
            for (var row : view.rows()) {
                var box = row.bounds();
                if (row.role() == Role.TAB || box.bottom() <= list.y() || box.y() >= list.bottom()) {
                    continue;
                }
                switch (row.role()) {
                    case CARD -> drawCard(graphics, font, view, paint, row, list, primary, secondary, accent);
                    case NOTE -> graphics.drawString(font, font.plainSubstrByWidth(row.label(), box.width() - 6),
                        box.x() + 3, box.y() + (box.height() - font.lineHeight) / 2 + 1, secondary, false);
                    default -> drawLine(graphics, font, view, paint, row, list, primary, secondary, accent);
                }
            }
        } finally {
            graphics.disableScissor();
        }
        var thumb = view.scrollThumb();
        if (thumb != null) {
            graphics.fill(thumb.x(), thumb.y(), thumb.right(), thumb.bottom(), accent);
        }
    }

    private static void centred(GuiGraphics graphics, Font font, String text, Bounds box, int y, int color) {
        if (text == null || text.isEmpty()) {
            return;
        }
        String shown = font.plainSubstrByWidth(text, box.width() - 8);
        graphics.drawString(font, shown, box.x() + (box.width() - font.width(shown)) / 2, y, color, false);
    }

    private static Surface surface(CosmeticsView view, Row row, Bounds area) {
        if (row.role() == Role.CATEGORY) {
            return Surface.CATEGORY;
        }
        boolean hover = row.bounds().contains(view.mouseX(), view.mouseY()) && area.contains(view.mouseX(), view.mouseY());
        return hover ? Surface.HOVER : row.selected() ? Surface.SELECTED : Surface.ROW;
    }

    /** A line: label on the left, value (and colour swatch) on the right. */
    private static void drawLine(GuiGraphics graphics, Font font, CosmeticsView view, Paint paint, Row row, Bounds area,
                                 int primary, int secondary, int accent) {
        var box = row.bounds();
        paint.box(box, surface(view, row, area));
        int y = box.y() + (box.height() - font.lineHeight) / 2 + 1;
        String value = font.plainSubstrByWidth(row.value(), box.width() / 2);
        int valueWidth = font.width(value);
        int valueX = box.right() - valueWidth - 5;
        if (row.swatch() != 0) {
            graphics.fill(valueX - 11, y, valueX - 3, y + 7, row.swatch() | 0xFF000000);
            valueX -= 11;
        }
        int labelWidth = Math.max(0, valueX - box.x() - 10);
        graphics.drawString(font, font.plainSubstrByWidth(row.label(), labelWidth), box.x() + 5, y, primary, false);
        graphics.drawString(font, value, box.right() - valueWidth - 5, y, row.selected() ? accent : secondary, false);
    }

    /** A card: the name on up to two lines at the top, the state at the bottom, the settings mark in the corner. */
    private static void drawCard(GuiGraphics graphics, Font font, CosmeticsView view, Paint paint, Row row, Bounds area,
                                 int primary, int secondary, int accent) {
        var box = row.bounds();
        paint.box(box, surface(view, row, area));
        int markWidth = row.more() ? font.width(MORE) + 3 : 0;
        List<FormattedCharSequence> lines = font.split(FormattedText.of(row.label()), Math.max(10, box.width() - 10 - markWidth));
        // Two lines of name above the state line need a card of 34 pixels or more.
        int shown = Math.min(lines.size(), box.height() >= 34 || row.value().isEmpty() ? 2 : 1);
        for (int i = 0; i < shown; i++) {
            graphics.drawString(font, lines.get(i), box.x() + 5, box.y() + 4 + i * (font.lineHeight + 1), primary, false);
        }
        if (row.more()) {
            graphics.drawString(font, MORE, box.right() - markWidth - 2, box.y() + 4, secondary, false);
        }
        if (!row.value().isEmpty()) {
            graphics.drawString(font, font.plainSubstrByWidth(row.value(), box.width() - 10), box.x() + 5,
                box.bottom() - font.lineHeight - 3, row.selected() ? accent : secondary, false);
        }
    }
}
