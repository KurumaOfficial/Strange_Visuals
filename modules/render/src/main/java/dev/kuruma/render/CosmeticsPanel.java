package dev.kuruma.render;

import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import dev.kuruma.api.gui.CosmeticsView.Row;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The look of a cosmetics view - the wardrobe's tabs, doll, cards and settings, and the pause card - drawn the same
 * way in every style with the style's own colours (ADR-0476, redrawn in ADR-0486): rounded glass panels, the client's
 * fonts, a lit stage under the doll, cards that light up in the accent when worn and on hover, and switches for
 * settings that are on or off.
 */
public final class CosmeticsPanel {

    /**
     * A style's colours for the view, ARGB: the panel, the surface of rows and cards, a raised surface (hover), the
     * accent, the main text and the quieter text; {@code blur} shows the scene blurred under the panel.
     */
    public record Palette(int panel, int surface, int raised, int accent, int text, int muted, boolean blur) {

        /** A palette worked out from a style's background, accent and text colours. */
        public static Palette of(int background, int accent, int text, boolean blur) {
            int base = background & 0xFFFFFF;
            int lit = accent & 0xFFFFFF;
            // An accent too dark to read as text on the panel is lifted towards white.
            float light = luminance(lit);
            if (light < 0.45f) {
                lit = mix(lit, 0xFFFFFF, (0.45f - light) / (1.0f - light));
            }
            return new Palette(0xF0000000 | mix(base, 0x000000, 0.25f), 0xFF000000 | mix(base, 0xFFFFFF, 0.06f),
                0xFF000000 | mix(base, 0xFFFFFF, 0.13f), 0xFF000000 | lit, 0xFF000000 | text & 0xFFFFFF,
                0xFF000000 | mix(text & 0xFFFFFF, base, 0.42f), blur);
        }

        private static float luminance(int rgb) {
            return (0.2126f * ((rgb >> 16) & 0xFF) + 0.7152f * ((rgb >> 8) & 0xFF) + 0.0722f * (rgb & 0xFF)) / 255.0f;
        }
    }

    private static final FontFamily BOLD = FontFamily.INTER_BOLD;
    private static final FontFamily MEDIUM = FontFamily.INTER_MEDIUM;
    private static final FontFamily REGULAR = FontFamily.INTER;
    private static final float TITLE = 9.5f;
    private static final float LABEL = 7.5f;
    private static final float SMALL = 6.5f;

    private CosmeticsPanel() {}

    public static void draw(GuiGraphics graphics, CosmeticsView view, Palette palette) {
        panel(graphics, view, palette);
        if (view.field() != null) {
            field(graphics, view.field(), view.field().contains(view.mouseX(), view.mouseY()), palette);
        }
        stage(graphics, view, palette);
        var tabs = view.tabs();
        if (tabs != null) {
            graphics.enableScissor(tabs.x(), tabs.y(), tabs.right(), tabs.bottom());
            try {
                for (var row : view.rows()) {
                    if (row.role() == Role.TAB) {
                        tab(graphics, view, row, tabs, palette);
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
                    case CARD -> card(graphics, view, row, list, palette);
                    case CATEGORY -> heading(graphics, row, palette);
                    case NOTE -> Draw.text(graphics, REGULAR, LABEL, fit(REGULAR, LABEL, row.label(), box.width() - 6),
                        box.x() + 3, middle(box, REGULAR, LABEL), palette.muted());
                    default -> line(graphics, view, row, list, palette);
                }
            }
        } finally {
            graphics.disableScissor();
        }
        var thumb = view.scrollThumb();
        if (thumb != null) {
            Draw.roundRect(graphics, thumb.x() - 0.5f, thumb.y(), thumb.width() + 1, thumb.height(), 1.5f,
                alpha(palette.accent(), 0xB0));
        }
    }

    // --- surfaces ---------------------------------------------------------------------------------

    private static void panel(GuiGraphics graphics, CosmeticsView view, Palette palette) {
        var box = view.panel();
        Draw.outerShadow(graphics, box.x(), box.y(), box.width(), box.height(), 10, 14, 0x90000000);
        if (palette.blur()) {
            Draw.blurred(graphics, box.x(), box.y(), box.width(), box.height(), 10);
        }
        Draw.gradientRect(graphics, box.x(), box.y(), box.width(), box.height(), 10, palette.panel(), palette.panel(),
            darker(palette.panel(), 0.18f), darker(palette.panel(), 0.18f));
        Draw.bordered(graphics, box.x(), box.y(), box.width(), box.height(), 10, 0.6f, 1.0f, 0, 0x22FFFFFF);
        // The title: an accent mark, the name and, apart, how many are worn.
        float x = box.x() + 12;
        float y = box.y() + 10;
        Draw.roundRect(graphics, x, y + 1, 3, TITLE - 1, 1.5f, palette.accent());
        String title = view.title();
        int dot = title.indexOf('·');
        String name = (dot < 0 ? title : title.substring(0, dot)).strip();
        String count = dot < 0 ? "" : title.substring(dot + 1).strip();
        Draw.text(graphics, BOLD, TITLE, name, x + 7, y, palette.text());
        if (!count.isEmpty()) {
            float at = x + 7 + Fonts.width(BOLD, TITLE, name) + 7;
            pill(graphics, at, y + 0.5f, count, alpha(palette.accent(), 0x38), palette.accent());
        }
    }

    private static void field(GuiGraphics graphics, Bounds box, boolean hover, Palette palette) {
        Draw.bordered(graphics, box.x(), box.y(), box.width(), box.height(), box.height() / 2.0f, 0.6f, 1.0f,
            hover ? palette.raised() : palette.surface(), hover ? alpha(palette.accent(), 0xA0) : 0x1AFFFFFF);
        // A magnifier at the right end, out of the text's way.
        float cx = box.right() - 9.5f;
        float cy = box.y() + box.height() / 2.0f - 0.5f;
        Draw.bordered(graphics, cx - 3, cy - 3, 6, 6, 3, 0.7f, 0.5f, 0, palette.muted());
        Draw.line(graphics, cx + 2, cy + 2, cx + 4.2f, cy + 4.2f, 1.1f, palette.muted());
    }

    /** The doll's stage: a soft lit floor, the caption as a pill at the top and the hint at the bottom. */
    private static void stage(GuiGraphics graphics, CosmeticsView view, Palette palette) {
        var doll = view.doll();
        Draw.gradientRect(graphics, doll.x(), doll.y(), doll.width(), doll.height(), 8,
            palette.surface(), palette.surface(), darker(palette.surface(), 0.35f), darker(palette.surface(), 0.35f));
        float cx = doll.x() + doll.width() / 2.0f;
        Draw.radialGlow(graphics, cx, doll.y() + doll.height() * 0.55f, doll.width() * 0.62f, alpha(palette.accent(), 0x30));
        Draw.radialGlow(graphics, cx, doll.bottom() - 22, doll.width() * 0.34f, 0x50000000);
        Draw.bordered(graphics, doll.x(), doll.y(), doll.width(), doll.height(), 8, 0.6f, 1.0f, 0, 0x16FFFFFF);
        String caption = view.caption();
        if (caption != null && !caption.isEmpty()) {
            String shown = fit(MEDIUM, SMALL, caption, doll.width() - 22);
            float w = Fonts.width(MEDIUM, SMALL, shown) + 12;
            float x = cx - w / 2.0f;
            Draw.roundRect(graphics, x, doll.y() + 7, w, SMALL + 6, (SMALL + 6) / 2.0f, alpha(palette.accent(), 0x30));
            Draw.text(graphics, MEDIUM, SMALL, shown, x + 6, doll.y() + 10, palette.accent());
        }
        String hint = view.turnLabel();
        if (hint != null && !hint.isEmpty()) {
            boolean over = doll.contains(view.mouseX(), view.mouseY());
            String shown = fit(REGULAR, SMALL, hint, doll.width() - 12);
            Draw.centeredText(graphics, REGULAR, SMALL, shown, cx, doll.bottom() - 12, over ? palette.text() : palette.muted());
        }
    }

    private static void tab(GuiGraphics graphics, CosmeticsView view, Row row, Bounds area, Palette palette) {
        var box = row.bounds();
        boolean hover = hovered(view, row, area);
        if (row.selected()) {
            Draw.roundRect(graphics, box.x(), box.y(), box.width(), box.height(), 6, alpha(palette.accent(), 0x2E));
            Draw.roundRect(graphics, box.x() + 1, box.y() + 4, 2.5f, box.height() - 8, 1.25f, palette.accent());
        } else if (hover) {
            Draw.roundRect(graphics, box.x(), box.y(), box.width(), box.height(), 6, palette.surface());
        }
        float y = middle(box, MEDIUM, LABEL);
        String value = row.value();
        float valueWidth = value.isEmpty() ? 0 : Fonts.width(REGULAR, SMALL, value) + 8;
        Draw.text(graphics, MEDIUM, LABEL, fit(MEDIUM, LABEL, row.label(), box.width() - 16 - valueWidth), box.x() + 8, y,
            row.selected() ? palette.text() : hover ? palette.text() : mix(palette.text(), palette.muted(), 0.4f));
        if (!value.isEmpty()) {
            boolean any = !value.startsWith("0/");
            pill(graphics, box.right() - valueWidth - 3, box.y() + (box.height() - SMALL - 4) / 2.0f, value,
                any ? alpha(palette.accent(), 0x30) : 0x14FFFFFF, any ? palette.accent() : palette.muted());
        }
    }

    private static void heading(GuiGraphics graphics, Row row, Palette palette) {
        var box = row.bounds();
        String label = row.label().toUpperCase(java.util.Locale.ROOT);
        float y = middle(box, BOLD, SMALL);
        Draw.text(graphics, BOLD, SMALL, label, box.x() + 2, y, palette.muted());
        float end = box.x() + 2 + Fonts.width(BOLD, SMALL, label) + 6;
        float valueWidth = row.value().isEmpty() ? 0 : Fonts.width(REGULAR, SMALL, row.value()) + 6;
        Draw.rect(graphics, end, box.y() + box.height() / 2.0f, Math.max(0, box.right() - valueWidth - end - 4), 0.6f, 0x1EFFFFFF);
        if (!row.value().isEmpty()) {
            Draw.text(graphics, REGULAR, SMALL, row.value(), box.right() - valueWidth + 2, y, palette.muted());
        }
    }

    /** A line: label on the left, value, swatch or switch on the right. */
    private static void line(GuiGraphics graphics, CosmeticsView view, Row row, Bounds area, Palette palette) {
        var box = row.bounds();
        boolean hover = hovered(view, row, area);
        boolean action = row.role() == Role.ACTION;
        int fill = hover ? palette.raised() : palette.surface();
        Draw.bordered(graphics, box.x(), box.y(), box.width(), box.height(), 6, 0.6f, 1.0f, fill,
            hover ? alpha(palette.accent(), 0x70) : 0x10FFFFFF);
        float y = middle(box, MEDIUM, LABEL);
        float right = box.right() - 8;
        if (row.role() == Role.TOGGLE) {
            right -= toggle(graphics, right, box.y() + box.height() / 2.0f, row.selected(), palette) + 6;
        } else if (action && row.value().isEmpty()) {
            // An action without a value: a chevron says it leads somewhere.
            float cy = box.y() + box.height() / 2.0f;
            Draw.line(graphics, right - 4, cy - 3, right - 1, cy, 1.1f, palette.muted());
            Draw.line(graphics, right - 1, cy, right - 4, cy + 3, 1.1f, palette.muted());
            right -= 10;
        } else {
            String value = fit(REGULAR, LABEL, row.value(), box.width() / 2.0f);
            float w = Fonts.width(REGULAR, LABEL, value);
            Draw.text(graphics, REGULAR, LABEL, value, right - w, y, row.selected() ? palette.accent() : palette.muted());
            right -= w + 6;
            if (row.swatch() != 0) {
                float size = 8;
                Draw.bordered(graphics, right - size, box.y() + (box.height() - size) / 2.0f, size, size, size / 2.0f, 0.6f,
                    0.8f, row.swatch() | 0xFF000000, 0x40FFFFFF);
                right -= size + 6;
            }
        }
        Draw.text(graphics, MEDIUM, LABEL, fit(MEDIUM, LABEL, row.label(), right - box.x() - 10), box.x() + 8, y,
            palette.text());
    }

    /** A switch ending at {@code right}, centred on {@code cy}; returns its width. */
    private static float toggle(GuiGraphics graphics, float right, float cy, boolean on, Palette palette) {
        float w = 18;
        float h = 10;
        float x = right - w;
        float y = cy - h / 2.0f;
        Draw.roundRect(graphics, x, y, w, h, h / 2.0f, on ? palette.accent() : 0x30FFFFFF);
        float knob = h - 3;
        float kx = on ? x + w - knob - 1.5f : x + 1.5f;
        Draw.roundRect(graphics, kx, y + 1.5f, knob, knob, knob / 2.0f, on ? 0xFFFFFFFF : palette.muted());
        return w;
    }

    /** A card: the name on up to two lines, the state as a pill, a badge when worn and dots for its settings. */
    private static void card(GuiGraphics graphics, CosmeticsView view, Row row, Bounds area, Palette palette) {
        var box = row.bounds();
        boolean hover = hovered(view, row, area);
        boolean worn = !row.value().isEmpty() && row.selected();
        if (hover) {
            Draw.glow(graphics, box.x(), box.y(), box.width(), box.height(), 6, 6,
                alpha(palette.accent(), 0x28), alpha(palette.accent(), 0x28), alpha(palette.accent(), 0x28),
                alpha(palette.accent(), 0x28));
        }
        int top = worn ? mix(palette.surface(), palette.accent(), 0.16f) : hover ? palette.raised() : palette.surface();
        Draw.gradientRect(graphics, box.x(), box.y(), box.width(), box.height(), 6, top, top,
            darker(top, 0.22f), darker(top, 0.22f));
        Draw.bordered(graphics, box.x(), box.y(), box.width(), box.height(), 6, 0.7f, 1.0f, 0,
            worn ? alpha(palette.accent(), 0xC0) : hover ? alpha(palette.accent(), 0x80) : 0x14FFFFFF);
        float markRoom = (row.more() ? 12 : 0) + (worn ? 12 : 0);
        List<String> lines = wrap(MEDIUM, LABEL, row.label(), box.width() - 12 - markRoom);
        int shown = Math.min(lines.size(), box.height() >= 34 || row.value().isEmpty() ? 2 : 1);
        float lineHeight = Fonts.lineHeight(MEDIUM, LABEL);
        for (int i = 0; i < shown; i++) {
            String text = i == shown - 1 && lines.size() > shown ? fit(MEDIUM, LABEL, lines.get(i) + "…", box.width() - 12 - markRoom)
                : lines.get(i);
            Draw.text(graphics, MEDIUM, LABEL, text, box.x() + 6, box.y() + 5 + i * lineHeight, palette.text());
        }
        float corner = box.right() - 6;
        if (worn) {
            // A round badge with a tick.
            float r = 4.5f;
            float cx = corner - r;
            float cy = box.y() + 5 + r;
            Draw.roundRect(graphics, cx - r, cy - r, 2 * r, 2 * r, r, palette.accent());
            Draw.line(graphics, cx - 2.2f, cy + 0.1f, cx - 0.6f, cy + 1.7f, 1.2f, 0xFFFFFFFF);
            Draw.line(graphics, cx - 0.6f, cy + 1.7f, cx + 2.4f, cy - 1.6f, 1.2f, 0xFFFFFFFF);
            corner -= 2 * r + 3;
        }
        if (row.more()) {
            for (int i = 0; i < 3; i++) {
                Draw.roundRect(graphics, corner - 8 + i * 3, box.y() + 8.5f, 1.8f, 1.8f, 0.9f, palette.muted());
            }
        }
        if (!row.value().isEmpty() && box.height() >= 26) {
            pill(graphics, box.x() + 5, box.bottom() - SMALL - 8, row.value(), alpha(palette.accent(), 0x34), palette.accent());
        }
    }

    // --- pieces -----------------------------------------------------------------------------------

    private static void pill(GuiGraphics graphics, float x, float y, String text, int fill, int color) {
        float w = Fonts.width(MEDIUM, SMALL, text) + 8;
        float h = SMALL + 4;
        Draw.roundRect(graphics, x, y, w, h, h / 2.0f, fill);
        Draw.text(graphics, MEDIUM, SMALL, text, x + 4, y + 2, color);
    }

    private static boolean hovered(CosmeticsView view, Row row, Bounds area) {
        return row.bounds().contains(view.mouseX(), view.mouseY()) && area.contains(view.mouseX(), view.mouseY());
    }

    private static float middle(Bounds box, FontFamily family, float size) {
        return box.y() + (box.height() - Fonts.lineHeight(family, size)) / 2.0f;
    }

    /** {@code text} cut with an ellipsis to {@code width}. */
    static String fit(FontFamily family, float size, String text, float width) {
        if (text == null || text.isEmpty() || Fonts.width(family, size, text) <= width) {
            return text == null ? "" : text;
        }
        int end = text.length();
        while (end > 0 && Fonts.width(family, size, text.substring(0, end) + "…") > width) {
            end--;
        }
        return end == 0 ? "" : text.substring(0, end).stripTrailing() + "…";
    }

    /** {@code text} broken at spaces into lines no wider than {@code width}; a word too long is cut. */
    static List<String> wrap(FontFamily family, float size, String text, float width) {
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String tried = line.isEmpty() ? word : line + " " + word;
            if (Fonts.width(family, size, tried) <= width || line.isEmpty()) {
                line.setLength(0);
                line.append(tried);
            } else {
                lines.add(line.toString());
                line.setLength(0);
                line.append(word);
            }
        }
        if (!line.isEmpty()) {
            lines.add(fit(family, size, line.toString(), width));
        }
        return lines;
    }

    private static int alpha(int color, int alpha) {
        return alpha << 24 | color & 0xFFFFFF;
    }

    private static int darker(int color, float by) {
        return color & 0xFF000000 | mix(color & 0xFFFFFF, 0x000000, by);
    }

    private static int mix(int a, int b, float t) {
        int r = Math.round(((a >> 16) & 0xFF) + (((b >> 16) & 0xFF) - ((a >> 16) & 0xFF)) * t);
        int g = Math.round(((a >> 8) & 0xFF) + (((b >> 8) & 0xFF) - ((a >> 8) & 0xFF)) * t);
        int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
        return (a & 0xFF000000) | r << 16 | g << 8 | bl;
    }
}
