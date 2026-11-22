package dev.kuruma.render;

import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/** Common text and clipping for cosmetic rows, with surfaces supplied by the active style. */
public final class CosmeticsPanel {

    public enum Surface { PANEL, DOLL, CATEGORY, ROW, SELECTED, HOVER }

    @FunctionalInterface
    public interface Paint {
        void box(Bounds bounds, Surface surface);
    }

    private CosmeticsPanel() {}

    public static void draw(GuiGraphics graphics, Font font, CosmeticsView view, Paint paint,
                            int primary, int secondary, int accent) {
        paint.box(view.panel(), Surface.PANEL);
        paint.box(view.doll(), Surface.DOLL);
        graphics.drawString(font, view.title(), view.panel().x() + 9, view.panel().y() + 9, primary, false);
        var doll = view.doll();
        String turn = font.plainSubstrByWidth(view.turnLabel(), doll.width() - 8);
        graphics.drawString(font, turn, doll.x() + (doll.width() - font.width(turn)) / 2, doll.bottom() - 13,
            doll.contains(view.mouseX(), view.mouseY()) ? primary : secondary, false);
        var list = view.list();
        graphics.enableScissor(list.x(), list.y(), list.right(), list.bottom());
        try {
            for (var row : view.rows()) {
                var box = row.bounds();
                if (box.bottom() <= list.y() || box.y() >= list.bottom()) {
                    continue;
                }
                boolean hover = box.contains(view.mouseX(), view.mouseY()) && list.contains(view.mouseX(), view.mouseY());
                Surface surface = row.role() == Role.CATEGORY ? Surface.CATEGORY
                    : hover ? Surface.HOVER : row.selected() ? Surface.SELECTED : Surface.ROW;
                paint.box(box, surface);
                int y = box.y() + (box.height() - font.lineHeight) / 2 + 1;
                String value = font.plainSubstrByWidth(row.value(), box.width() / 2);
                int valueWidth = font.width(value);
                int valueX = box.right() - valueWidth - 5;
                if (row.swatch() != 0) {
                    graphics.fill(valueX - 11, y, valueX - 3, y + 7, row.swatch() | 0xFF000000);
                    valueX -= 11;
                }
                int labelWidth = Math.max(0, valueX - box.x() - 10);
                graphics.drawString(font, font.plainSubstrByWidth(row.label(), labelWidth),
                    box.x() + 5, y, primary, false);
                graphics.drawString(font, value, box.right() - valueWidth - 5, y,
                    row.selected() ? accent : secondary, false);
            }
        } finally {
            graphics.disableScissor();
        }
        var thumb = view.scrollThumb();
        if (thumb != null) {
            graphics.fill(thumb.x(), thumb.y(), thumb.right(), thumb.bottom(), accent);
        }
    }
}
