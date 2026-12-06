package dev.kuruma.gui.style3;

import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.ARGB;

/**
 * Style 3's drawing kit (ADR-0487): the fonts, colours and small parts of its menu - glass containers with a faint
 * edge, switches, ticks, chips - in the reference's proportions, drawn with the client's own primitives. Every part
 * takes the menu's opening share {@code a} (0 to 1), by which its colours fade in.
 */
final class Style3Kit {

    static final FontFamily BOLD = FontFamily.SF_PRO_MEDIUM;
    static final FontFamily REGULAR = FontFamily.SF_PRO_REGULAR;
    /** The reference's default accent, a pale blue; the theme's accent replaces it when it has colour. */
    static final int DEFAULT_ACCENT = 0xAFC6FF;

    enum Icon {
        LOGO("ico_logo"), SEARCH("ico_search"), VISUALS("ico_orbit"), WORLD("world"), PARTICLES("star"),
        CLIENT("ico_bolt"), OTHER("other"), HUD("menu"), TIERS("ico_spark"), THEMES("theme"), FRIENDS("person"),
        CONFIGS("ico_save"), ACTIVITY("interface"), EDIT_HUD("utilities");

        private final String file;

        Icon(String file) {
            this.file = file;
        }
    }

    private static final Map<Icon, GuiTexture> ICONS = new EnumMap<>(Icon.class);

    GuiGraphics graphics;
    int accent = DEFAULT_ACCENT;

    static GuiTexture texture(Icon icon) {
        return ICONS.computeIfAbsent(icon, key -> GuiTexture.classpath("/assets/kuruma/textures/gui/style3/" + key.file + ".png"));
    }

    // --- colour ------------------------------------------------------------------------------------

    static int argb(int rgb, float alpha) {
        return ARGB.color(Math.clamp(Math.round(alpha), 0, 255), rgb);
    }

    /** {@code from} towards {@code to} by {@code t}, both {@code 0xRRGGBB}. */
    static int mix(int from, int to, float t) {
        return ARGB.srgbLerp(Math.clamp(t, 0f, 1f), 0xFF000000 | from, 0xFF000000 | to) & 0xFFFFFF;
    }

    /** The theme's accent when it has colour of its own, else the reference's pale blue. */
    static int accentOf(int themeAccent) {
        int r = (themeAccent >> 16) & 0xFF;
        int g = (themeAccent >> 8) & 0xFF;
        int b = themeAccent & 0xFF;
        int spread = Math.max(r, Math.max(g, b)) - Math.min(r, Math.min(g, b));
        return spread < 24 ? DEFAULT_ACCENT : themeAccent & 0xFFFFFF;
    }

    // --- shapes ------------------------------------------------------------------------------------

    void rect(float x, float y, float w, float h, float radius, int color) {
        Draw.roundRect(graphics, x, y, w, h, radius, color);
    }

    void outline(float x, float y, float w, float h, float radius, int color) {
        Draw.bordered(graphics, x, y, w, h, radius, 0.5f, 0.8f, 0, color);
    }

    void circle(float cx, float cy, float r, int color) {
        Draw.roundRect(graphics, cx - r, cy - r, 2 * r, 2 * r, r, color);
    }

    void glow(float cx, float cy, float radius, int color) {
        Draw.radialGlow(graphics, cx, cy, radius, color);
    }

    void fill(float x, float y, float w, float h, int color) {
        Draw.rect(graphics, x, y, w, h, color);
    }

    /** A dark container, as the list and the search bar sit in. */
    void container(float x, float y, float w, float h, float a) {
        rect(x, y, w, h, 5, argb(0x0A0B0E, 150 * a));
        outline(x, y, w, h, 5, argb(0xFFFFFF, 20 * a));
    }

    /** A light container, as the header and the rail are. */
    void containerLight(float x, float y, float w, float h, float a) {
        rect(x, y, w, h, 5, argb(0xFFFFFF, 9 * a));
        outline(x, y, w, h, 5, argb(0xFFFFFF, 22 * a));
    }

    /** A short dash between the rail's icons. */
    void tick(float cx, float y, float a) {
        fill(cx - 3, y, 6, 0.6f, argb(0xD9D9D9, 23 * a));
    }

    void icon(Icon icon, float cx, float cy, float size, int color) {
        Draw.sprite(graphics, texture(icon), cx - size / 2, cy - size / 2, size, size, color);
    }

    // --- text --------------------------------------------------------------------------------------

    /** {@code text} with its capitals centred on {@code cy}. */
    void text(FontFamily family, float size, String text, float x, float cy, int color) {
        Draw.text(graphics, family, size, text, x, top(family, size, cy), color);
    }

    void centred(FontFamily family, float size, String text, float cx, float cy, int color) {
        text(family, size, text, cx - width(family, size, text) / 2, cy, color);
    }

    static float top(FontFamily family, float size, float cy) {
        return cy + 0.35f * size - Fonts.ascent(family, size);
    }

    static float width(FontFamily family, float size, String text) {
        return Fonts.width(family, size, text);
    }

    /** {@code text} cut with an ellipsis to {@code room}. */
    static String fit(FontFamily family, float size, String text, float room) {
        if (text == null) {
            return "";
        }
        if (width(family, size, text) <= room) {
            return text;
        }
        int end = text.length();
        while (end > 0 && width(family, size, text.substring(0, end) + "…") > room) {
            end--;
        }
        return end == 0 ? "" : text.substring(0, end).stripTrailing() + "…";
    }

    // --- controls ----------------------------------------------------------------------------------

    /** A switch 14 by 8, its knob {@code on} of the way across. */
    void pill(float x, float y, float on, float a) {
        float w = 14;
        float h = 8;
        rect(x, y, w, h, h / 2, argb(mix(0x2A2C33, accent, on), (150 + on * 95) * a));
        float knob = h - 3;
        circle(x + 1.5f + knob / 2 + on * (w - 3 - knob), y + h / 2, knob / 2,
            argb(mix(0x8A8D96, 0xFFFFFF, on), (205 + on * 50) * a));
    }

    /** A rounded box 10 wide with a tick drawn in as it fills. */
    void check(float x, float y, float on, float a) {
        float size = 10;
        rect(x, y, size, size, 3, argb(mix(0x000000, accent, on), (80 + on * 70) * a));
        outline(x, y, size, size, 3, argb(mix(0xFFFFFF, accent, on), (28 + on * 150) * a));
        if (on <= 0.02f) {
            return;
        }
        int ink = argb(0xFFFFFF, 250 * a);
        float first = Math.min(1, on / 0.45f);
        float second = Math.max(0, (on - 0.35f) / 0.65f);
        float sx = x + 2.6f;
        float sy = y + 5.2f;
        float mx = x + 4.3f;
        float my = y + 7.0f;
        Draw.line(graphics, sx, sy, sx + (mx - sx) * first, sy + (my - sy) * first, 1.4f, ink);
        if (second > 0.02f) {
            float ex = x + 7.6f;
            float ey = y + 3.0f;
            Draw.line(graphics, mx, my, mx + (ex - mx) * second, my + (ey - my) * second, 1.4f, ink);
        }
    }

    void chevron(float cx, float cy, boolean up, int color) {
        float d = up ? -1.4f : 1.4f;
        Draw.line(graphics, cx - 2.6f, cy - d, cx, cy + d, 1.0f, color);
        Draw.line(graphics, cx, cy + d, cx + 2.6f, cy - d, 1.0f, color);
    }

    void scrollbar(float x, float y, float view, float content, float scroll, float a) {
        if (content <= view + 1 || view <= 0) {
            return;
        }
        float bar = Math.max(14, view * Math.min(1, view / content));
        float at = Math.max(0, Math.min(1, scroll / (content - view)));
        rect(x, y, 1.5f, view, 0.75f, argb(0xFFFFFF, 12 * a));
        rect(x, y + (view - bar) * at, 1.5f, bar, 0.75f, argb(0xFFFFFF, 70 * a));
    }
}
