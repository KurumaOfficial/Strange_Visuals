package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.RainFont;
import dev.kuruma.render.RainLook;
import dev.kuruma.render.RainTones;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Rain's watermark ({@code WatermarkModule}) at its HUD size of 120 %: a bar 26.64 high, radius 7.2,
 * of Rain's panel over the blurred scene, with the client's mark in a band of the header colour
 * (90 % of its alpha); each part is a glyph 8.4, its value 8.4 and, for counts, its unit in the regular
 * face 6.0 in the value colour, parts 12 apart with a white hairline (100/255) between them. The
 * one-row layout keeps Rain's centred bar (the band between the two halves of the parts); the split
 * layout is Rain's left position (the band first, its left corners round).
 *
 * <p>Rain shows the user and ping left of its logo and FPS and time right of it; here the parts the
 * user picks, in Kuruma's order, the first half left. The client's mark replaces Rain's logo glyph.
 * Coloured separators take the accent (its gradient when asked) instead of white.
 */
final class RainWatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float S = RainCard.SCALE;
    private static final float MARGIN = RainCard.MARGIN;
    private static final float HEIGHT = RainCard.HEADER;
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
    private final RainTones tones = new RainTones();

    RainWatermarkRenderer(ClientTheme theme) {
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
            width += RainLook.width(RainFont.ICON, group.glyph(), ICON) + ICON_GAP;
        }
        width += RainLook.width(RainFont.MEDIUM, group.value(), TEXT);
        if (group.unit() != null) {
            width += UNIT_GAP + RainLook.width(RainFont.REGULAR, group.unit(), UNIT);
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
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.RAIN);
        tones.update(look, look.accent(theme));
        // Rain's watermark multiplies alpha and keeps the colour as it is from 0.999 on.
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
            RainLook.hudBlurred(graphics, x, y, width, HEIGHT, radius,
                RainTones.multiplyAlpha(tones.panel, alpha));
            int header = RainTones.multiplyAlpha(tones.header, 0.9f * alpha);
            if (band <= 0) {
                // No mark, no band.
            } else if (split) {
                RainLook.blurred(graphics, bandX, y, band, HEIGHT, radius, 0, 0, radius, header, 0, 0, true);
            } else {
                RainLook.hudBlurred(graphics, bandX, y, band, HEIGHT, 0, header);
            }
        }
        if (mark(view)) {
            Draw.sprite(graphics, BrandMark.GUI, bandX + (band - MARK) / 2.0f, y + (HEIGHT - MARK) / 2.0f, MARK, MARK,
                RainTones.multiplyAlpha(tones.title, alpha));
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
        int title = RainTones.multiplyAlpha(tones.title, alpha);
        int value = RainTones.multiplyAlpha(tones.value, alpha);
        int glyph = RainTones.multiplyAlpha(RainCard.glyphColor(icons, theme, tones.title), alpha);
        float textTop = y + (HEIGHT - GOOGLE_LINE * TEXT) * 0.5f;
        float unitTop = y + (HEIGHT - GOOGLE_LINE * UNIT) * 0.5f + 1.0f * S;
        float iconTop = y + (HEIGHT - ICON) * 0.5f;
        float pen = x;
        for (int i = 0; i < groups.size(); i++) {
            Group group = groups.get(i);
            if (i > 0) {
                float dividerHeight = HEIGHT / 3.5f;
                RainLook.hudBlurred(graphics, pen - PART_GAP + DIVIDER_AT, y + HEIGHT / 2.0f - dividerHeight / 2.0f,
                    1.2f * S, dividerHeight, 0, RainTones.multiplyAlpha(divider, alpha));
            }
            if (group.glyph() != null) {
                RainLook.text(graphics, RainFont.ICON, group.glyph(), pen, iconTop, ICON, glyph);
                pen += RainLook.width(RainFont.ICON, group.glyph(), ICON) + ICON_GAP;
            }
            RainLook.text(graphics, RainFont.MEDIUM, group.value(), pen, textTop, TEXT, title);
            pen += RainLook.width(RainFont.MEDIUM, group.value(), TEXT);
            if (group.unit() != null) {
                pen += UNIT_GAP;
                RainLook.text(graphics, RainFont.REGULAR, group.unit(), pen, unitTop, UNIT, value);
                pen += RainLook.width(RainFont.REGULAR, group.unit(), UNIT);
            }
            pen += PART_GAP;
        }
    }
}
