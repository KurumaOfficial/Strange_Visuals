package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's watermark.
 *
 * <p>Mono: the client icon in a square box of its own, then one frosted panel with the other parts
 * separated by thin lines. Split: a panel per part, four units apart. Past 300 units the parts
 * wrap onto lines of near-equal width, four units apart. The client name runs a wave of the
 * accent's darker and lighter shades along its letters; the role and system parts carry icons in
 * the icon style's colour.
 *
 * <p>All sizes are the reference's: 16-unit line, 5-unit padding, 10-unit part spacing, 8-unit
 * icons offset by (-1, 4) with a 2-unit gap, Inter Regular at its size 15. Each part is sized by its
 * widest text, so the panel does not jitter while numbers change.
 */
final class WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float LINE_HEIGHT = 16;
    private static final float PADDING = 5;
    private static final float SPACING = 10;
    private static final float ICON_GAP = 4;
    private static final float PANEL_GAP = 4;
    private static final float LINE_GAP = 4;
    private static final float WRAP = 300;
    private static final float PART_ICON = 8;
    private static final float FONT_SIZE = 7.5f;
    /** The reference draws its glyph cells three units above the requested y. */
    private static final float TEXT_RISE = 3;
    private static final float TEXT_Y = 6.5f;
    private static final float LOGO = 9.6f + 1.2f + 4;

    private final ClientTheme theme;
    private final GuiTexture[] icons = partIcons();
    private final List<Part> parts = new ArrayList<>();
    private final float[] widths = new float[Part.values().length];

    WatermarkRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    static GuiTexture[] partIcons() {
        GuiTexture[] icons = new GuiTexture[Part.values().length];
        icons[Part.ROLE.ordinal()] = icon("role/user");
        icons[Part.USER.ordinal()] = icon("user");
        icons[Part.FPS.ordinal()] = icon("frame");
        icons[Part.SERVER_IP.ordinal()] = icon("server");
        icons[Part.PING.ordinal()] = icon("ping");
        icons[Part.MEMORY.ordinal()] = icon("ram");
        icons[Part.CPU.ordinal()] = icon("cpu");
        return icons;
    }

    private static GuiTexture icon(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/hud/" + name + ".png");
    }

    /** The shown parts, in order, with their widths; the client icon first when shown. */
    private void collect(WatermarkView view) {
        parts.clear();
        for (Part part : Part.values()) {
            if (view.shows(part)) {
                parts.add(part);
                widths[part.ordinal()] = partWidth(view, part);
            }
        }
    }

    /** The reference's {@code getWidth} of each part. */
    private float partWidth(WatermarkView view, Part part) {
        if (part == Part.ICON) {
            return LINE_HEIGHT;
        }
        float iconOffset = icons[part.ordinal()] != null && view.icons().visible() ? PART_ICON + 2 : 0;
        float text = Style1Palette.look().width(FontFamily.INTER, FONT_SIZE, view.widestText(part));
        return part == Part.FPS ? iconOffset + text - 1 : iconOffset + text;
    }

    private boolean hasIcon() {
        return !parts.isEmpty() && parts.getFirst() == Part.ICON;
    }

    /** What part {@code index} adds to a line: its box, plus the gap before it unless it starts one. */
    private float added(boolean split, int index, boolean first) {
        Part part = parts.get(index);
        if (split) {
            float full = part == Part.ICON ? widths[part.ordinal()] : widths[part.ordinal()] + PADDING * 2;
            return full + (first ? 0 : PANEL_GAP);
        }
        if (index == 0 && hasIcon()) {
            return LINE_HEIGHT + ICON_GAP;
        }
        return widths[part.ordinal()] + PADDING * 2 + (first ? 0 : SPACING);
    }

    private float lineWidth(boolean split, List<Integer> line) {
        float width = 0;
        for (int i = 0; i < line.size(); i++) {
            boolean first = i == 0 || !split && i == 1 && line.getFirst() == 0 && hasIcon();
            width += added(split, line.get(i), first);
        }
        return width;
    }

    /**
     * The reference's wrapping: everything on one line up to 300 units; past that the fewest lines,
     * from two up, that a greedy pass towards equal line widths fills with none wider than 300;
     * failing that, lines filled up to 300 units.
     */
    private List<List<Integer>> lines(boolean split) {
        List<Integer> all = new ArrayList<>();
        for (int i = 0; i < parts.size(); i++) {
            all.add(i);
        }
        if (lineWidth(split, all) <= WRAP) {
            return List.of(all);
        }
        float total = lineWidth(split, all);
        for (int count = 2; count <= parts.size(); count++) {
            List<List<Integer>> lines = balanced(split, total / count, count);
            if (lines != null && lines.stream().allMatch(line -> lineWidth(split, line) <= WRAP)) {
                return lines;
            }
        }
        List<List<Integer>> lines = new ArrayList<>();
        List<Integer> line = new ArrayList<>();
        for (int i = 0; i < parts.size(); i++) {
            if (!line.isEmpty()) {
                List<Integer> longer = new ArrayList<>(line);
                longer.add(i);
                if (lineWidth(split, longer) > WRAP) {
                    lines.add(line);
                    line = new ArrayList<>();
                }
            }
            line.add(i);
        }
        lines.add(line);
        return lines;
    }

    private List<List<Integer>> balanced(boolean split, float target, int count) {
        List<List<Integer>> lines = new ArrayList<>();
        List<Integer> line = new ArrayList<>();
        float width = 0;
        for (int i = 0; i < parts.size(); i++) {
            boolean first = line.isEmpty() || !split && line.size() == 1 && lines.isEmpty() && hasIcon();
            float needed = added(split, i, first);
            if (!line.isEmpty() && lines.size() < count - 1
                && Math.abs(width + needed - target) > Math.abs(width - target)) {
                lines.add(line);
                line = new ArrayList<>();
                width = 0;
                needed = added(split, i, true);
            }
            line.add(i);
            width += needed;
        }
        lines.add(line);
        return lines.size() == count ? lines : null;
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        collect(view);
        if (parts.isEmpty()) {
            box.size(0, LINE_HEIGHT);
            return;
        }
        boolean split = view.layout() == WatermarkView.Layout.SPLIT;
        List<List<Integer>> lines = lines(split);
        float widest = 0;
        for (List<Integer> line : lines) {
            widest = Math.max(widest, lineWidth(split, line) - (split ? 0 : trailingIconGap(line)));
        }
        box.size(widest, lines.size() * LINE_HEIGHT + (lines.size() - 1) * LINE_GAP);
    }

    /** An icon alone on its line has no panel after it, so no gap either. */
    private float trailingIconGap(List<Integer> line) {
        return line.size() == 1 && line.getFirst() == 0 && hasIcon() ? ICON_GAP : 0;
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        if (parts.isEmpty() || box.width() <= 0) {
            return;
        }
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        boolean split = view.layout() == WatermarkView.Layout.SPLIT;
        float opacity = box.opacity();
        float y = box.y();
        for (List<Integer> line : lines(split)) {
            if (split) {
                drawSplitLine(graphics, view, line, box.x(), y, opacity, now);
            } else {
                drawMonoLine(graphics, view, line, box.x(), y, opacity, now);
            }
            y += LINE_HEIGHT + LINE_GAP;
        }
    }

    private void drawSplitLine(GuiGraphics graphics, WatermarkView view, List<Integer> line, float x, float y,
                               float opacity, long now) {
        float cursor = x;
        for (int index : line) {
            Part part = parts.get(index);
            if (part == Part.ICON) {
                logo(graphics, view, cursor, y, opacity, now);
                cursor += LINE_HEIGHT + PANEL_GAP;
                continue;
            }
            float full = widths[part.ordinal()] + PADDING * 2;
            if (view.background()) {
                panel(graphics, cursor, y, full, opacity);
            }
            part(graphics, view, part, cursor + PADDING, y, opacity, now);
            cursor += full + PANEL_GAP;
        }
    }

    private void drawMonoLine(GuiGraphics graphics, WatermarkView view, List<Integer> line, float x, float y,
                              float opacity, long now) {
        boolean icon = line.getFirst() == 0 && hasIcon();
        if (icon) {
            logo(graphics, view, x, y, opacity, now);
        }
        float content = 0;
        int count = 0;
        for (int index : line) {
            if (index == 0 && icon) {
                continue;
            }
            content += widths[parts.get(index).ordinal()];
            count++;
        }
        if (count == 0) {
            return;
        }
        content += SPACING * (count - 1);
        float left = x + (icon ? LINE_HEIGHT + ICON_GAP : 0);
        if (view.background()) {
            panel(graphics, left, y, content + PADDING * 2, opacity);
        }
        int separator = Argb.fade(separatorColor(view, now), opacity);
        float cursor = left + PADDING;
        boolean first = true;
        for (int index : line) {
            if (index == 0 && icon) {
                continue;
            }
            Part part = parts.get(index);
            if (!first) {
                Draw.rect(graphics, cursor - SPACING / 2, y + 4, 0.5f, LINE_HEIGHT - 8, separator);
            }
            first = false;
            part(graphics, view, part, cursor, y, opacity, now);
            cursor += widths[part.ordinal()] + SPACING;
        }
    }

    private static void panel(GuiGraphics graphics, float x, float y, float width, float opacity) {
        HudKit.panel(graphics, x, y, width, LINE_HEIGHT, 3, 3, 3, 3, Style1Palette.rect(0.7f), opacity);
    }

    private void part(GuiGraphics graphics, WatermarkView view, Part part, float x, float y, float opacity, long now) {
        if (part == Part.CLIENT_NAME) {
            clientName(graphics, view.text(part), x, y, opacity, now);
            return;
        }
        float offset = 0;
        GuiTexture icon = icons[part.ordinal()];
        if (icon != null && view.icons().visible()) {
            Draw.sprite(graphics, icon, x - 1, y + 4, PART_ICON, PART_ICON,
                Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            offset = PART_ICON + 2;
        }
        Style1Palette.look().text(graphics, FontFamily.INTER, FONT_SIZE, view.text(part), x + offset, y + TEXT_Y - TEXT_RISE,
            Argb.fade(Style1Palette.text(1), opacity));
    }

    /**
     * The client name with a wave running along it: each letter's colour between the accent's
     * darker and lighter shade, by {@code sin(t * pi - seconds * 5)} where {@code t} is its place
     * in the name from 0 to 1.
     */
    private void clientName(GuiGraphics graphics, CharSequence name, float x, float y, float opacity, long now) {
        int accent = Style1Palette.accent(theme);
        int dark = tenthDarker(accent);
        int light = tenthLighter(accent);
        double seconds = now / 1000.0;
        int letters = Character.codePointCount(name, 0, name.length());
        float cursor = x;
        for (int offset = 0, i = 0; offset < name.length(); i++) {
            int next = offset + Character.charCount(Character.codePointAt(name, offset));
            CharSequence letter = name.subSequence(offset, next);
            offset = next;
            float t = (float) i / Math.max(1, letters - 1);
            float wave = (float) ((Math.sin(t * Math.PI - seconds * 5) + 1) / 2);
            int color = Argb.fade(lerp(dark, light, wave), opacity);
            Style1Palette.look().text(graphics, FontFamily.INTER, FONT_SIZE, letter, cursor, y + TEXT_Y - TEXT_RISE, color);
            cursor += Style1Palette.look().width(FontFamily.INTER, FONT_SIZE, letter);
        }
    }

    /**
     * The client logo in a square box: the light logo in the text colour on light themes, the
     * dark-theme logo glowing in the accent's swing on dark ones, fading to dim at its foot.
     */
    private void logo(GuiGraphics graphics, WatermarkView view, float x, float y, float opacity, long now) {
        if (view.background()) {
            panel(graphics, x, y, LINE_HEIGHT, opacity);
        }
        int rect = Style1Palette.rect(1);
        double luminance = (0.2126 * (rect >> 16 & 0xFF) + 0.7152 * (rect >> 8 & 0xFF) + 0.0722 * (rect & 0xFF)) / 255;
        boolean dark = luminance < 0.5;
        int top = dark ? HudKit.fade(Style1Palette.accent(theme), now, 50) | 0xFF000000 : Style1Palette.text(1);
        int bottom = Argb.fade(scaled(top, 0.4f), 0.5f);
        float offset = (LINE_HEIGHT - LOGO) / 2;
        if (dark) {
            Draw.gradientSprite(graphics, BrandMark.GUI, x + offset, y + offset, LOGO, LOGO,
                Argb.fade(top, opacity), Argb.fade(bottom, opacity), true);
        } else {
            Draw.sprite(graphics, BrandMark.GUI, x + offset, y + offset, LOGO, LOGO, Argb.fade(top, opacity));
        }
    }

    /** The reference's separator: outline at 75 % and half brightness, the accent, or its swing. */
    private int separatorColor(WatermarkView view, long now) {
        if (!view.coloredSeparators()) {
            return Style1Palette.outline(0.75f, 0.5f);
        }
        return view.separatorGradient() ? HudKit.fade(Style1Palette.accent(theme), now, 8) : Style1Palette.accent(theme);
    }

    /** The reference's {@code darker}: each channel loses a tenth. */
    static int tenthDarker(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        return argb & 0xFF000000 | r - r / 10 << 16 | g - g / 10 << 8 | b - b / 10;
    }

    /** The reference's {@code lighter}: each channel gains a tenth of what it lacks of white. */
    static int tenthLighter(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        return argb & 0xFF000000 | r + (255 - r) / 10 << 16 | g + (255 - g) / 10 << 8 | b + (255 - b) / 10;
    }

    private static int lerp(int from, int to, float t) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= Math.round(a + (b - a) * t) << shift;
        }
        return result;
    }

    /** Each colour channel scaled by {@code factor}, rounded; alpha kept. */
    private static int scaled(int argb, float factor) {
        return argb & 0xFF000000 | Math.round((argb >> 16 & 0xFF) * factor) << 16
            | Math.round((argb >> 8 & 0xFF) * factor) << 8 | Math.round((argb & 0xFF) * factor);
    }
}
