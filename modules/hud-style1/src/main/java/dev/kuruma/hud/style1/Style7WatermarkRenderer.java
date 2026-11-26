package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 7's watermark ({@code WatermarkModule}) at its HUD size of 120 %: a bar 26.64 high, radius 7.2,
 * of style 7's panel over the blurred scene, with the client's mark in a band of the header colour
 * (90 % of its alpha); each part is a glyph 8.4, its value 8.4 and, for counts, its unit in the regular
 * face 6.0 in the value colour, parts 12 apart with a white hairline (100/255) between them. The
 * one-row layout keeps style 7's centred bar (the band between the two halves of the parts); the split
 * layout is style 7's left position (the band first, its left corners round).
 *
 * <p>Style 7 shows the user and ping left of its logo and FPS and time right of it; here the parts the
 * user picks, in Kuruma's order, the first half left. The client's mark replaces style 7's logo glyph.
 * Coloured separators take the accent (its gradient when asked) instead of white.
 */
final class Style7WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float S = Style7Card.SCALE;
    private static final float MARGIN = Style7Card.MARGIN;
    private static final float HEIGHT = Style7Card.HEADER;
    private static final float TEXT = 7.0f * S;
    private static final float UNIT = 5.0f * S;
    private static final float ICON = 7.0f * S;
    private static final float MARK = 12.0f * S * 0.8f;
    private static final float ICON_GAP = 3.2f * S;
    private static final float UNIT_GAP = 0.5f * S;
    private static final float PART_GAP = 10.0f * S;
    private static final float DIVIDER_AT = 4.5f * S;
    private static final float GOOGLE_LINE = 1.252f;

    private final ClientTheme theme;
    private final Style7Tones tones = new Style7Tones();

    Style7WatermarkRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private record Group(String glyph, String value, String unit) {
    }

    private static String glyph(Part part) {
        return switch (part) {
            case USER -> "w";
            case ROLE -> "c";
            case FPS -> "j";
            case PING -> "k";
            case TIME -> "l";
            case SERVER_IP -> "v";
            case MEMORY -> "N";
            case CPU -> "r";
            default -> null;
        };
    }

    private List<Group> groups(WatermarkView view, boolean widest) {
        List<Group> groups = new ArrayList<>();
        for (Part part : Part.values()) {
            if (part == Part.ICON || !view.shows(part)) {
                continue;
            }
            String text = String.valueOf(widest ? view.widestText(part) : view.text(part));
            String unit = null;
            if (part == Part.FPS || part == Part.PING || part == Part.MEMORY || part == Part.CPU) {
                int space = text.lastIndexOf(' ');
                if (space > 0) {
                    unit = text.substring(space + 1);
                    text = text.substring(0, space);
                }
            }
            groups.add(new Group(view.icons().visible() ? glyph(part) : null, text, unit));
        }
        return groups;
    }

    private static float width(Group group) {
        float width = 0;
        if (group.glyph() != null) {
            width += Style7Look.width(Style7Font.ICON, group.glyph(), ICON) + ICON_GAP;
        }
        width += Style7Look.width(Style7Font.MEDIUM, group.value(), TEXT);
        if (group.unit() != null) {
            width += UNIT_GAP + Style7Look.width(Style7Font.REGULAR, group.unit(), UNIT);
        }
        return width;
    }

    private static float width(List<Group> groups) {
        float width = 0;
        for (int i = 0; i < groups.size(); i++) {
            width += width(groups.get(i)) + (i > 0 ? PART_GAP : 0);
        }
        return width;
    }

    private boolean mark(WatermarkView view) {
        return view.shows(Part.ICON) && view.icons().visible();
    }

    /** The band of the mark; without the mark there is none and the parts make one row. */
    private float bandWidth(WatermarkView view) {
        return mark(view) ? MARK + MARGIN * 2.0f : 0;
    }

    private boolean oneRow(WatermarkView view) {
        return view.layout() == WatermarkView.Layout.SPLIT || !mark(view);
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        List<Group> groups = groups(view, true);
        int half = (groups.size() + 1) / 2;
        float band = bandWidth(view);
        float width = oneRow(view)
            ? band + width(groups) + MARGIN * 3.0f
            : width(groups.subList(0, half)) + width(groups.subList(half, groups.size())) + band + MARGIN * 6.0f;
        box.size((float) Math.ceil(width), (float) Math.ceil(HEIGHT));
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE7);
        tones.update(look, theme);
        // Style 7's watermark multiplies alpha and keeps the colour as it is from 0.999 on.
        float alpha = box.opacity() >= 0.999f ? 1.0f : box.opacity();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        List<Group> groups = groups(view, false);
        int half = (groups.size() + 1) / 2;
        boolean split = oneRow(view);
        float band = bandWidth(view);
        float radius = 6.0f * S;
        float bandX = split ? x : x + width(groups.subList(0, half)) + MARGIN * 3.0f;
        if (view.background()) {
            tones.panelGlow(graphics, x, y, width, HEIGHT, radius, S, alpha, look.glowLevel(theme));
            Style7Look.hudBlurred(graphics, x, y, width, HEIGHT, radius,
                Style7Tones.multiplyAlpha(tones.panel, alpha));
            int header = Style7Tones.multiplyAlpha(tones.header, 0.9f * alpha);
            if (band <= 0) {
                // No mark, no band.
            } else if (split) {
                Style7Look.blurred(graphics, bandX, y, band, HEIGHT, radius, 0, 0, radius, header, 0, 0, true);
            } else {
                Style7Look.hudBlurred(graphics, bandX, y, band, HEIGHT, 0, header);
            }
        }
        if (mark(view)) {
            Draw.sprite(graphics, BrandMark.GUI, bandX + (band - MARK) / 2.0f, y + (HEIGHT - MARK) / 2.0f, MARK, MARK,
                Style7Tones.multiplyAlpha(tones.title, alpha));
        }
        int divider = view.coloredSeparators()
            ? (view.separatorGradient() ? theme.accent((int) (System.currentTimeMillis() / 20 % 360))
                : look.accent(theme)) & 0xFFFFFF | 100 << 24
            : 0x64FFFFFF;
        if (split) {
            row(graphics, groups, x + band + MARGIN * 1.5f, y, alpha, divider, view.icons());
        } else {
            row(graphics, groups.subList(0, half), x + MARGIN * 1.5f, y, alpha, divider, view.icons());
            row(graphics, groups.subList(half, groups.size()), bandX + band + MARGIN * 1.5f, y, alpha, divider,
                view.icons());
        }
    }

    private void row(GuiGraphics graphics, List<Group> groups, float x, float y, float alpha, int divider,
                     dev.kuruma.api.hud.HudIconStyle icons) {
        int title = Style7Tones.multiplyAlpha(tones.title, alpha);
        int value = Style7Tones.multiplyAlpha(tones.value, alpha);
        int glyph = Style7Tones.multiplyAlpha(Style7Card.glyphColor(icons, theme, tones.title), alpha);
        float textTop = y + (HEIGHT - GOOGLE_LINE * TEXT) * 0.5f;
        float unitTop = y + (HEIGHT - GOOGLE_LINE * UNIT) * 0.5f + 1.0f * S;
        float iconTop = y + (HEIGHT - ICON) * 0.5f;
        float pen = x;
        for (int i = 0; i < groups.size(); i++) {
            Group group = groups.get(i);
            if (i > 0) {
                float dividerHeight = HEIGHT / 3.5f;
                Style7Look.hudBlurred(graphics, pen - PART_GAP + DIVIDER_AT, y + HEIGHT / 2.0f - dividerHeight / 2.0f,
                    1.2f * S, dividerHeight, 0, Style7Tones.multiplyAlpha(divider, alpha));
            }
            if (group.glyph() != null) {
                Style7Look.text(graphics, Style7Font.ICON, group.glyph(), pen, iconTop, ICON, glyph);
                pen += Style7Look.width(Style7Font.ICON, group.glyph(), ICON) + ICON_GAP;
            }
            Style7Look.text(graphics, Style7Font.MEDIUM, group.value(), pen, textTop, TEXT, title);
            pen += Style7Look.width(Style7Font.MEDIUM, group.value(), TEXT);
            if (group.unit() != null) {
                pen += UNIT_GAP;
                Style7Look.text(graphics, Style7Font.REGULAR, group.unit(), pen, unitTop, UNIT, value);
                pen += Style7Look.width(Style7Font.REGULAR, group.unit(), UNIT);
            }
            pen += PART_GAP;
        }
    }
}
