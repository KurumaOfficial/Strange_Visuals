package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.api.hud.PlayerInfoView.Reading;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's readings (ADR-0411): the reference's "Position" and its kind, bare text - the name of the reading ("XYZ ",
 * "BPS ", "TPS ") in the colour of the HUD text when the icons are on, as the reference's prefix, then the value in
 * white. The horizontal layout puts the readings side by side - with separators in the mono style, white or in the colour
 * of the text, running through the colours when asked - the vertical one a reading to a line; the split style keeps the
 * readings apart by a wider gap and no separator. A background is the style's flat plate behind the text.
 */
final class Style9PlayerInfoRenderer implements HudRenderer<PlayerInfoView> {

    private static final String SEPARATOR = "|";
    private static final float GAP = 5;
    private static final float WIDE_GAP = 10;
    private static final float PADDING = 2;

    private final Style9Text text;

    Style9PlayerInfoRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    private static String name(Reading reading) {
        return switch (reading) {
            case BPS -> "BPS ";
            case TPS -> "TPS ";
            case XYZ -> "XYZ ";
        };
    }

    private static float width(PlayerInfoView view, int index) {
        float label = view.icons().visible() ? Style9Text.width(name(view.reading(index))) : 0;
        return label + Style9Text.width(view.text(index));
    }

    private static boolean horizontal(PlayerInfoView view) {
        return view.layout() == PlayerInfoView.Layout.HORIZONTAL;
    }

    private static float gap(PlayerInfoView view) {
        return view.style() == PlayerInfoView.Style.MONO ? GAP * 2 + Style9Text.width(SEPARATOR) : WIDE_GAP;
    }

    @Override
    public void measure(PlayerInfoView view, HudBox box) {
        float width = 0;
        for (int i = 0; i < view.size(); i++) {
            width = horizontal(view) ? width + width(view, i) + (i > 0 ? gap(view) : 0) : Math.max(width, width(view, i));
        }
        float pad = view.showBackground() ? PADDING * 2 : 0;
        box.size((float) Math.ceil(width + pad), (horizontal(view) ? Style9Text.LINE : Math.max(1, view.size()) * Style9Text.LINE) + pad);
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerInfoView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        float pad = view.showBackground() ? PADDING : 0;
        if (view.showBackground()) {
            Style9Text.plate(graphics, box.x(), box.y(), box.width(), box.height(), opacity);
        }
        float x = box.x() + pad;
        float y = box.y() + pad;
        for (int i = 0; i < view.size(); i++) {
            float down = horizontal(view) ? 0 : i * Style9Text.LINE;
            if (i > 0 && horizontal(view)) {
                if (view.style() == PlayerInfoView.Style.MONO) {
                    int separator = !view.coloredSeparators() ? Style9Text.VALUE
                        : view.separatorGradient() ? text.line(now, x - box.x()) : text.base();
                    Style9Text.draw(graphics, SEPARATOR, x + GAP, y, separator, opacity);
                }
                x += gap(view);
            }
            float lineX = horizontal(view) ? x : box.x() + pad;
            float lineY = y + down;
            if (view.icons().visible()) {
                String name = name(view.reading(i));
                Style9Text.draw(graphics, name, lineX, lineY, text.line(now, horizontal(view) ? lineX - box.x() : down), opacity);
                lineX += Style9Text.width(name);
            }
            String value = view.text(i);
            Style9Text.draw(graphics, value, lineX, lineY, Style9Text.VALUE, opacity);
            if (horizontal(view)) {
                x += width(view, i);
            }
        }
    }
}
