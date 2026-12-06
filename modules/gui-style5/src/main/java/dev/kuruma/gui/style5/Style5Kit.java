package dev.kuruma.gui.style5;

import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.ARGB;

/**
 * Style 5's drawing kit (ADR-0489): the colours, type and small parts of its menu - dark tiles graded top to bottom
 * with a hairline edge, accent glows, switches, value chips, key caps and line icons - drawn with the client's own
 * primitives. Sizes are in the menu's units, a third of the reference's 1920 by 1080 canvas, so its 640 by 360
 * canvas sits at about the GUI's own scale and text keeps its atlas sharp. Every colour is multiplied by the opening
 * share {@link #fade}.
 */
final class Style5Kit {

    static final FontFamily BOLD = FontFamily.INTER_BOLD;
    static final FontFamily MEDIUM = FontFamily.INTER_MEDIUM;
    static final FontFamily REGULAR = FontFamily.INTER;
    /** The reference's default accent, a mint green, used while the theme's accent has no colour of its own. */
    static final int DEFAULT_ACCENT = 0x7EDFB4;
    /** The reference's default background, a green-black. */
    static final int DEFAULT_BACKGROUND = 0x0F1217;

    static final int TEXT = 0xEEF2EF;
    static final int TEXT2 = 0xDFE5E1;
    static final int TEXT3 = 0xC3CCC7;
    static final int MUTED = 0x8B968F;
    static final int MUTED2 = 0x78837D;
    static final int MUTED3 = 0x5D6862;
    static final int INK = 0x0B120E;
    static final int DANGER = 0xE08C8C;

    GuiGraphics graphics;
    int accent = DEFAULT_ACCENT;
    int background = DEFAULT_BACKGROUND;
    float fade = 1;

    // --- colour ------------------------------------------------------------------------------------

    /** {@code rgb} at {@code alpha} (0 to 255), times the fade. */
    int a(int rgb, float alpha) {
        return ARGB.color(Math.clamp(Math.round(alpha * fade), 0, 255), rgb & 0xFFFFFF);
    }

    int acc(float alpha) {
        return a(accent, alpha);
    }

    /** A hairline: white at {@code alpha}. */
    int hl(float alpha) {
        return a(0xFFFFFF, alpha);
    }

    /** {@code from} towards {@code to} by {@code t}, both {@code 0xRRGGBB}. */
    static int mix(int from, int to, float t) {
        return ARGB.srgbLerp(Math.clamp(t, 0f, 1f), 0xFF000000 | from, 0xFF000000 | to) & 0xFFFFFF;
    }

    /** Two ARGB colours mixed channel by channel, alpha too. */
    static int mixArgb(int from, int to, float t) {
        return ARGB.srgbLerp(Math.clamp(t, 0f, 1f), from, to);
    }

    /** The background towards white by {@code amount}. */
    int lite(float amount) {
        return mix(background, 0xFFFFFF, amount);
    }

    /** The background towards black by {@code amount}. */
    int dark(float amount) {
        return mix(background, 0x000000, amount);
    }

    /** The theme's accent when it has colour of its own, else the reference's mint. */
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

    /** A box graded from {@code top} to {@code bottom}. */
    void vertical(float x, float y, float w, float h, float radius, int top, int bottom) {
        Draw.shape(graphics, x, y, w, h, radius, radius, radius, radius, 0, 0, top, top, bottom, bottom);
    }

    /** A hairline edge, {@code thickness} screen pixels. */
    void outline(float x, float y, float w, float h, float radius, float thickness, int color) {
        Draw.bordered(graphics, x, y, w, h, radius, thickness, 0.8f, 0, color);
    }

    void outline(float x, float y, float w, float h, float radius, int color) {
        outline(x, y, w, h, radius, 0.5f, color);
    }

    void circle(float cx, float cy, float r, int color) {
        Draw.roundRect(graphics, cx - r, cy - r, 2 * r, 2 * r, r, color);
    }

    void fill(float x, float y, float w, float h, int color) {
        Draw.rect(graphics, x, y, w, h, color);
    }

    /** A soft light round a box, fading over {@code spread}; {@code alpha} at {@code t} of the way on. */
    void glow(float x, float y, float w, float h, float radius, float spread, float alpha, float t) {
        float shown = alpha * Math.clamp(t, 0f, 1f) * 0.45f;
        if (shown <= 1) {
            return;
        }
        int c = acc(shown);
        Draw.glow(graphics, x, y, w, h, radius, spread, c, c, c, c);
    }

    void line(float x1, float y1, float x2, float y2, float width, int color) {
        Draw.line(graphics, x1, y1, x2, y2, width, color);
    }

    /** A tile: graded from a little lighter to a little darker than the background, a hairline edge and a top sheen. */
    void card(float x, float y, float w, float h, float r) {
        vertical(x, y, w, h, r, a(lite(0.05f), 245), a(dark(0.06f), 245));
        outline(x, y, w, h, r, hl(23));
        fill(x + r, y + 0.34f, w - 2 * r, 0.34f, hl(13));
    }

    /** A recessed group of controls. */
    void group(float x, float y, float w, float h) {
        rect(x, y, w, h, 3.3f, hl(8));
        outline(x, y, w, h, 3.3f, hl(16));
    }

    /** An accent corner bracket: the window's top left ({@code topLeft}) or bottom right. */
    void corner(float cx, float cy, boolean topLeft) {
        float s = 6.67f;
        float th = 0.67f;
        int c = acc(238);
        if (topLeft) {
            glow(cx, cy, s, th, 0.3f, 2, 80, 1);
            glow(cx, cy, th, s, 0.3f, 2, 80, 1);
            rect(cx, cy, s, th, th / 2, c);
            rect(cx, cy, th, s, th / 2, c);
        } else {
            glow(cx - s, cy - th, s, th, 0.3f, 2, 80, 1);
            glow(cx - th, cy - s, th, s, 0.3f, 2, 80, 1);
            rect(cx - s, cy - th, s, th, th / 2, c);
            rect(cx - th, cy - s, th, s, th / 2, c);
        }
    }

    /** Diagonal lines at -45 degrees, {@code step} apart, kept inside the box. */
    void hatch(float x, float y, float w, float h, float step, int color) {
        for (float d = step; d < w + h; d += step) {
            float x1 = x + Math.max(0, d - h);
            float y1 = y + Math.min(h, d);
            float x2 = x + Math.min(w, d);
            float y2 = y + Math.max(0, d - w);
            line(x1, y1, x2, y2, 0.34f, color);
        }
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

    /** {@code text} broken into at most {@code lines} lines of {@code room}, the last cut with an ellipsis. */
    static java.util.List<String> wrap(FontFamily family, float size, String text, float room, int lines) {
        java.util.List<String> out = new java.util.ArrayList<>();
        StringBuilder current = new StringBuilder();
        String[] words = text.split(" ");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String tried = current.isEmpty() ? word : current + " " + word;
            if (width(family, size, tried) <= room || current.isEmpty()) {
                current.setLength(0);
                current.append(tried);
                continue;
            }
            if (out.size() == lines - 1) {
                StringBuilder rest = new StringBuilder(current);
                for (int j = i; j < words.length; j++) {
                    rest.append(' ').append(words[j]);
                }
                out.add(fit(family, size, rest.toString(), room));
                return out;
            }
            out.add(current.toString());
            current.setLength(0);
            current.append(word);
        }
        if (!current.isEmpty() && out.size() < lines) {
            out.add(fit(family, size, current.toString(), room));
        }
        return out;
    }

    // --- controls ----------------------------------------------------------------------------------

    /** A card's switch, 32 by 18 in the reference: a light accent gradient and a dark knob when on. */
    void cardSwitch(float x, float y, float on) {
        float w = 10.67f;
        float h = 6;
        float r = h / 2;
        glow(x, y, w, h, r, 2, 178, on);
        rect(x, y, w, h, r, hl(26));
        if (on > 0.001f) {
            vertical(x, y, w, h, r, a(mix(accent, 0xFFFFFF, 0.13f), 255 * on), a(mix(accent, 0x000000, 0.055f), 255 * on));
            rect(x + 1, y + 0.34f, w - 2, 0.34f, 0.17f, a(0xFFFFFF, 128 * on));
        }
        float knob = 4;
        float kx = x + 1 + (w - 2 - knob) * on;
        rect(kx, y + 1.34f, knob, knob, knob / 2, a(0x000000, 90));
        rect(kx, y + 1, knob, knob, knob / 2, a(mix(0xC3CCC7, INK, on), 255));
    }

    /** A settings switch, 36 by 20 in the reference: the accent track and a dark knob when on. */
    void toggle(float x, float y, float on) {
        float w = 12;
        float h = 6.67f;
        glow(x, y, w, h, h / 2, 2.3f, 140, on);
        rect(x, y, w, h, h / 2, mixArgb(hl(36), acc(255), on));
        float knob = 4.67f;
        float kx = x + 1 + (w - 2 - knob) * on;
        rect(kx, y + 1, knob, knob, knob / 2, a(mix(MUTED, INK, on), 255));
    }

    /** A value chip whose right edge is at {@code right}, centred on {@code cy}; returns its width. */
    float chip(float right, float cy, String value, float hover) {
        float w = chipWidth(value);
        float h = 8.67f;
        float x = right - w;
        rect(x, cy - h / 2, w, h, 2, hl(10));
        outline(x, cy - h / 2, w, h, 2, hl(26 + 34 * hover));
        text(MEDIUM, 3.6f, value, x + 3.33f, cy, a(TEXT2, 255));
        return w;
    }

    static float chipWidth(String value) {
        return width(MEDIUM, 3.6f, value) + 6.67f;
    }

    /** A slider's track across {@code w} at {@code y}, the knob {@code share} of the way, {@code grab} while held. */
    void track(float x, float y, float w, float share, float grab) {
        float th = 1.33f;
        rect(x, y - th / 2, w, th, th / 2, hl(41));
        float inset = 2.67f;
        float knobX = x + inset + (w - 2 * inset) * share;
        rect(x, y - th / 2, knobX - x, th, th / 2, acc(255));
        float r = 1.67f + 0.57f * grab;
        if (grab > 0.01f) {
            circle(knobX, y, r + 0.8f, acc(210 * grab));
        }
        circle(knobX, y, r, a(TEXT, 255));
        Draw.bordered(graphics, knobX - r, y - r, 2 * r, 2 * r, r, 0.6f, 0.8f, 0, acc(110 + 120 * grab));
    }

    /** A number's value in an accent chip whose right edge is at {@code right}, its top at {@code y}. */
    void valueChip(float right, float y, String value) {
        float w = width(MEDIUM, 3.6f, value) + 4;
        rect(right - w, y, w, 6, 1.33f, acc(20));
        outline(right - w, y, w, 6, 1.33f, acc(70));
        text(MEDIUM, 3.6f, value, right - w + 2, y + 3, acc(255));
    }

    void scrollbar(float x, float y, float view, float content, float scroll) {
        if (content <= view + 1 || view <= 0) {
            return;
        }
        float bar = Math.max(10, view * Math.min(1, view / content));
        float at = Math.max(0, Math.min(1, scroll / (content - view)));
        rect(x, y, 0.8f, view, 0.4f, hl(10));
        rect(x, y + (view - bar) * at, 0.8f, bar, 0.4f, hl(60));
    }

    // --- icons -------------------------------------------------------------------------------------

    /** The line icons of the menu, drawn with strokes as the reference's are. */
    enum Icon {
        VISUALS, WORLD, PARTICLES, CLIENT, OTHER, HUD, TIERS, SEARCH, SLIDERS, CLOSE, KEYBOARD, MORE, USERS, GEAR,
        ACTIVITY, PERSON, CHECK, DROPLET, PREVIOUS, PLAY, PAUSE, NEXT, NOTE
    }

    /** {@code icon} centred on {@code cx, cy}, {@code size} across. */
    void icon(Icon icon, float cx, float cy, float size, int color) {
        float s = size / 2;
        float w = Math.max(0.42f, size * 0.09f);
        switch (icon) {
            case VISUALS -> {
                ring(cx, cy, s * 0.95f, s * 0.55f, w, color);
                circle(cx, cy, s * 0.3f, color);
            }
            case WORLD -> {
                ring(cx, cy, s * 0.9f, s * 0.9f, w, color);
                ring(cx, cy, s * 0.4f, s * 0.9f, w, color);
                line(cx - s * 0.9f, cy, cx + s * 0.9f, cy, w, color);
            }
            case PARTICLES -> {
                star(cx - s * 0.15f, cy + s * 0.1f, s * 0.75f, w, color);
                star(cx + s * 0.6f, cy - s * 0.6f, s * 0.3f, w, color);
            }
            case CLIENT -> {
                outlineBox(cx - s * 0.9f, cy - s * 0.7f, s * 1.8f, s * 1.15f, w, color);
                line(cx - s * 0.4f, cy + s * 0.85f, cx + s * 0.4f, cy + s * 0.85f, w, color);
                line(cx, cy + s * 0.45f, cx, cy + s * 0.85f, w, color);
            }
            case OTHER -> {
                float q = s * 0.36f;
                for (int i = 0; i < 4; i++) {
                    float ox = (i % 2 == 0 ? -1 : 1) * s * 0.48f;
                    float oy = (i < 2 ? -1 : 1) * s * 0.48f;
                    outlineBox(cx + ox - q, cy + oy - q, 2 * q, 2 * q, w, color);
                }
            }
            case HUD -> {
                outlineBox(cx - s * 0.9f, cy - s * 0.75f, s * 1.8f, s * 1.5f, w, color);
                line(cx - s * 0.9f, cy - s * 0.25f, cx + s * 0.9f, cy - s * 0.25f, w, color);
                line(cx - s * 0.2f, cy - s * 0.25f, cx - s * 0.2f, cy + s * 0.75f, w, color);
            }
            case TIERS -> {
                line(cx - s * 0.6f, cy - s * 0.8f, cx + s * 0.6f, cy - s * 0.8f, w, color);
                ring(cx, cy - s * 0.25f, s * 0.6f, s * 0.6f, w, color);
                line(cx, cy + s * 0.35f, cx, cy + s * 0.75f, w, color);
                line(cx - s * 0.45f, cy + s * 0.8f, cx + s * 0.45f, cy + s * 0.8f, w, color);
            }
            case SEARCH -> {
                ring(cx - s * 0.15f, cy - s * 0.15f, s * 0.6f, s * 0.6f, w, color);
                line(cx + s * 0.28f, cy + s * 0.28f, cx + s * 0.8f, cy + s * 0.8f, w, color);
            }
            case SLIDERS -> {
                for (int i = 0; i < 3; i++) {
                    float lx = cx + (i - 1) * s * 0.7f;
                    line(lx, cy - s * 0.85f, lx, cy + s * 0.85f, w, color);
                    float ky = cy + (i == 1 ? 0.4f : i == 0 ? -0.35f : -0.1f) * s;
                    line(lx - s * 0.25f, ky, lx + s * 0.25f, ky, w * 1.6f, color);
                }
            }
            case CLOSE -> {
                line(cx - s * 0.6f, cy - s * 0.6f, cx + s * 0.6f, cy + s * 0.6f, w, color);
                line(cx + s * 0.6f, cy - s * 0.6f, cx - s * 0.6f, cy + s * 0.6f, w, color);
            }
            case KEYBOARD -> {
                outlineBox(cx - s * 0.95f, cy - s * 0.6f, s * 1.9f, s * 1.2f, w, color);
                for (int i = 0; i < 4; i++) {
                    fill(cx - s * 0.6f + i * s * 0.4f - w / 2, cy - s * 0.25f, w, w, color);
                }
                line(cx - s * 0.45f, cy + s * 0.25f, cx + s * 0.45f, cy + s * 0.25f, w, color);
            }
            case MORE -> {
                for (int i = -1; i <= 1; i++) {
                    circle(cx + i * s * 0.6f, cy, Math.max(0.35f, s * 0.13f), color);
                }
            }
            case USERS -> {
                ring(cx - s * 0.25f, cy - s * 0.35f, s * 0.35f, s * 0.35f, w, color);
                arc(cx - s * 0.25f, cy + s * 0.75f, s * 0.6f, w, color);
                ring(cx + s * 0.5f, cy - s * 0.3f, s * 0.25f, s * 0.25f, w, color);
                line(cx + s * 0.55f, cy + s * 0.15f, cx + s * 0.9f, cy + s * 0.55f, w, color);
            }
            case GEAR -> {
                ring(cx, cy, s * 0.55f, s * 0.55f, w, color);
                circle(cx, cy, s * 0.18f, color);
                for (int i = 0; i < 8; i++) {
                    double t = i * Math.PI / 4;
                    line(cx + (float) Math.cos(t) * s * 0.6f, cy + (float) Math.sin(t) * s * 0.6f,
                        cx + (float) Math.cos(t) * s * 0.9f, cy + (float) Math.sin(t) * s * 0.9f, w * 1.3f, color);
                }
            }
            case ACTIVITY -> {
                line(cx - s * 0.9f, cy, cx - s * 0.45f, cy, w, color);
                line(cx - s * 0.45f, cy, cx - s * 0.2f, cy - s * 0.7f, w, color);
                line(cx - s * 0.2f, cy - s * 0.7f, cx + s * 0.15f, cy + s * 0.7f, w, color);
                line(cx + s * 0.15f, cy + s * 0.7f, cx + s * 0.4f, cy, w, color);
                line(cx + s * 0.4f, cy, cx + s * 0.9f, cy, w, color);
            }
            case PERSON -> {
                ring(cx, cy - s * 0.35f, s * 0.38f, s * 0.38f, w, color);
                arc(cx, cy + s * 0.85f, s * 0.7f, w, color);
            }
            case CHECK -> {
                line(cx - s * 0.6f, cy, cx - s * 0.15f, cy + s * 0.45f, w * 1.3f, color);
                line(cx - s * 0.15f, cy + s * 0.45f, cx + s * 0.65f, cy - s * 0.45f, w * 1.3f, color);
            }
            case DROPLET -> {
                ring(cx, cy + s * 0.25f, s * 0.55f, s * 0.55f, w, color);
                line(cx - s * 0.45f, cy - s * 0.05f, cx, cy - s * 0.85f, w, color);
                line(cx + s * 0.45f, cy - s * 0.05f, cx, cy - s * 0.85f, w, color);
            }
            case PREVIOUS -> {
                line(cx - s * 0.6f, cy - s * 0.6f, cx - s * 0.6f, cy + s * 0.6f, w * 1.3f, color);
                triangle(cx + s * 0.55f, cy, -s * 1.0f, s * 0.6f, color);
            }
            case NEXT -> {
                line(cx + s * 0.6f, cy - s * 0.6f, cx + s * 0.6f, cy + s * 0.6f, w * 1.3f, color);
                triangle(cx - s * 0.55f, cy, s * 1.0f, s * 0.6f, color);
            }
            case PLAY -> triangle(cx - s * 0.45f, cy, s * 1.1f, s * 0.7f, color);
            case PAUSE -> {
                rect(cx - s * 0.5f, cy - s * 0.65f, s * 0.32f, s * 1.3f, s * 0.08f, color);
                rect(cx + s * 0.18f, cy - s * 0.65f, s * 0.32f, s * 1.3f, s * 0.08f, color);
            }
            case NOTE -> {
                circle(cx - s * 0.35f, cy + s * 0.5f, s * 0.3f, color);
                line(cx - s * 0.08f, cy + s * 0.5f, cx - s * 0.08f, cy - s * 0.75f, w, color);
                line(cx - s * 0.08f, cy - s * 0.75f, cx + s * 0.55f, cy - s * 0.45f, w, color);
            }
        }
    }

    /** An ellipse drawn as a ring of segments. */
    private void ring(float cx, float cy, float rx, float ry, float w, int color) {
        int steps = 20;
        float px = cx + rx;
        float py = cy;
        for (int i = 1; i <= steps; i++) {
            double t = i * 2 * Math.PI / steps;
            float nx = cx + (float) Math.cos(t) * rx;
            float ny = cy + (float) Math.sin(t) * ry;
            line(px, py, nx, ny, w, color);
            px = nx;
            py = ny;
        }
    }

    /** The upper half of a circle standing on {@code cy}. */
    private void arc(float cx, float cy, float r, float w, int color) {
        int steps = 10;
        float px = cx - r;
        float py = cy;
        for (int i = 1; i <= steps; i++) {
            double t = Math.PI + i * Math.PI / steps;
            float nx = cx + (float) Math.cos(t) * r;
            float ny = cy + (float) Math.sin(t) * r;
            line(px, py, nx, ny, w, color);
            px = nx;
            py = ny;
        }
    }

    private void star(float cx, float cy, float r, float w, int color) {
        float k = r * 0.28f;
        line(cx, cy - r, cx + k, cy - k, w, color);
        line(cx + k, cy - k, cx + r, cy, w, color);
        line(cx + r, cy, cx + k, cy + k, w, color);
        line(cx + k, cy + k, cx, cy + r, w, color);
        line(cx, cy + r, cx - k, cy + k, w, color);
        line(cx - k, cy + k, cx - r, cy, w, color);
        line(cx - r, cy, cx - k, cy - k, w, color);
        line(cx - k, cy - k, cx, cy - r, w, color);
    }

    private void outlineBox(float x, float y, float w, float h, float stroke, int color) {
        line(x, y, x + w, y, stroke, color);
        line(x + w, y, x + w, y + h, stroke, color);
        line(x + w, y + h, x, y + h, stroke, color);
        line(x, y + h, x, y, stroke, color);
    }

    /** A filled triangle pointing along {@code length} (negative points left), {@code half} high each way. */
    private void triangle(float baseX, float cy, float length, float half, int color) {
        int steps = Math.max(4, Math.round(Math.abs(length) * 3));
        for (int i = 0; i < steps; i++) {
            float t = i / (float) steps;
            float x = baseX + length * t;
            float hh = half * (1 - t);
            fill(Math.min(x, x + length / steps), cy - hh, Math.abs(length / steps) + 0.1f, 2 * hh, color);
        }
    }
}
