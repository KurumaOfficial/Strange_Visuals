package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's watermark (ADR-0399): the reference's one line of bare text, the client's name in the colour of the HUD text
 * and the rest of what the player chose, as values, in white after it. The one-row layout puts the parts side by side
 * with a separator between them (white, or in the colour of the text when the separators are coloured, running through
 * the colours when that is asked); the split layout puts one part to a line. The client's mark is drawn when the icon part
 * is shown and the icons are on; a background is the style's flat plate behind the text.
 */
final class Style9WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final Part[] PARTS = Part.values();
    private static final float MARK = 9;
    private static final float GAP = 5;
    private static final String SEPARATOR = "|";
    private static final float PADDING = 2;

    private final Style9Text text;

    Style9WatermarkRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    private static boolean named(Part part) {
        return part == Part.CLIENT_NAME || part == Part.ROLE;
    }

    private static boolean visible(WatermarkView view, Part part) {
        return view.shows(part) && (part != Part.ICON || view.icons().visible());
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        boolean row = view.layout() == WatermarkView.Layout.MONO;
        float width = 0;
        int lines = 0;
        for (Part part : PARTS) {
            if (!visible(view, part)) {
                continue;
            }
            float part9 = part == Part.ICON ? MARK : Style9Text.width(String.valueOf(view.widestText(part)));
            if (row) {
                width += part9 + (lines > 0 ? GAP * 2 + Style9Text.width(SEPARATOR) : 0);
            } else {
                width = Math.max(width, part9);
            }
            lines++;
        }
        float pad = view.background() ? PADDING * 2 : 0;
        box.size((float) Math.ceil(Math.max(width, MARK) + pad), row ? Style9Text.LINE + pad : Math.max(1, lines) * Style9Text.LINE + pad);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        boolean row = view.layout() == WatermarkView.Layout.MONO;
        float pad = view.background() ? PADDING : 0;
        if (view.background()) {
            Style9Text.plate(graphics, box.x(), box.y(), box.width(), box.height(), opacity);
        }
        float x = box.x() + pad;
        float y = box.y() + pad;
        int shown = 0;
        for (Part part : PARTS) {
            if (!visible(view, part)) {
                continue;
            }
            float down = row ? 0 : shown * Style9Text.LINE;
            if (shown > 0 && row) {
                int separator = !view.coloredSeparators() ? Style9Text.VALUE
                    : view.separatorGradient() ? text.line(now, x - box.x()) : text.base();
                Style9Text.draw(graphics, SEPARATOR, x + GAP, y, separator, opacity);
                x += GAP * 2 + Style9Text.width(SEPARATOR);
            }
            if (part == Part.ICON) {
                Draw.sprite(graphics, BrandMark.GUI, x, y + (Style9Text.LINE - MARK) / 2, MARK, MARK,
                    Argb.fade(text.line(now, down), opacity));
                x += MARK;
            } else {
                String value = String.valueOf(view.text(part));
                Style9Text.draw(graphics, value, x, y + down, named(part) ? text.line(now, row ? x - box.x() : down)
                    : Style9Text.VALUE, opacity);
                x += row ? Style9Text.width(value) : 0;
            }
            shown++;
        }
    }
}
