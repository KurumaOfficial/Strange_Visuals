package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's start screen pieces (ADR-0172): its colours, its three faces at the sizes it uses, the
 * hover fade and the buttons every one of its screens shares. Sizes are style 6's units, two frame
 * pixels each; a face "N" of the reference is {@code N / 2} units here.
 */
final class Style6Kit {

    /** Backdrop and its veil: (17, 17, 23) opaque, at 204 and at 242 of 255. */
    static final int BACKDROP = 0xFF111117;
    static final int VEIL_TOP = 0xCC111117;
    static final int VEIL_BOTTOM = 0xF2111117;
    /** The accent (100, 72, 227). */
    static final int ACCENT = 0xFF6448E3;
    /** Dim text (86, 86, 102), white, light text (223, 223, 243). */
    static final int DIM = 0xFF565666;
    static final int WHITE = 0xFFFFFFFF;
    static final int LIGHT = 0xFFDFDFF3;
    /** Button fills: idle (25, 25, 33) and hovered (38, 38, 49). */
    static final int IDLE = 0xFF191921;
    static final int HOVER = 0xFF262631;
    /** Red (243, 82, 66) and the same at 102 of 255. */
    static final int RED = 0xFFF35242;
    static final int RED_SOFT = 0x66F35242;
    /** The corner mark of the pause and leave screens (38, 38, 49). */
    static final int MARK = 0xFF262631;
    /** The pause and leave screens' dimming: black at 160 of 255. */
    static final int DIM_SCENE = 0xA0000000;

    /**
     * Glyphs of style 6's icon faces: the buttons and the theme picker use the 2.0 face's (ADR-0256), picked by
     * name; the plus (the cross) and the logo stay in the older face, which has them.
     */
    static final String SINGLEPLAYER = "\uE0AE";
    static final String MULTIPLAYER = "\uE0B0";
    static final String OPTIONS = "\uE095";
    static final String LANGUAGE = "\uE043";
    static final String FOLDER = "\uE082";
    static final String QUIT = "\uE037";
    static final String THEMES = "\uE066";
    static final String VANILLA = "\uE0AA";
    static final String PLUS = "";
    /** The reference's logo glyph: its box is where the client mark goes. */
    static final String LOGO = "";

    /** The hover fade: 0.15 s out-quad. */
    static final double HOVER_SECONDS = 0.15000009016662266;

    private Style6Kit() {
    }

    /**
     * Style 6's hover fade ({@code HoverAnim}): a new fade starts only once the running one has
     * ended, so a pointer that leaves half way lets the fade finish before it turns back.
     */
    static final class Hover {
        private final Tween tween = new Tween(0);

        /** The value now, after starting towards {@code on} if no fade is running. */
        float update(boolean on, long now) {
            float value = tween.value(now);
            double target = on ? 1 : 0;
            if (Math.abs(value - target) > 0.0010000000150104443 && tween.settled(now)) {
                tween.to(target, HOVER_SECONDS, Tween.OUT_QUAD, now);
            }
            return value;
        }
    }

    // --- colour ------------------------------------------------------------------------------------

    /** Style 6's colour lerp, every channel rounded, alpha included. */
    static int mix(int from, int to, float t) {
        t = Math.max(0, Math.min(1, t));
        int a = Math.round((from >>> 24) + ((to >>> 24) - (from >>> 24)) * t);
        int r = Math.round((from >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * t);
        int g = Math.round((from >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * t);
        int b = Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    /** {@code color} with its alpha scaled by {@code factor} and cut to a whole step. */
    static int fade(int color, float factor) {
        int alpha = (int) ((color >>> 24) * Math.max(0, Math.min(1, factor)));
        return alpha << 24 | color & 0xFFFFFF;
    }

    /** {@code color} at {@code alpha} of full, rounded: the reference sets the alpha, it does not scale it. */
    static int at(int color, float alpha) {
        int a = Math.max(0, Math.min(255, Math.round(alpha * 255)));
        return a << 24 | color & 0xFFFFFF;
    }

    // --- text ------------------------------------------------------------------------------------

    static float width(FontFamily face, float size, String text) {
        return Fonts.width(face, size, text);
    }

    static float height(FontFamily face, float size) {
        return Fonts.lineHeight(face, size);
    }

    static void text(GuiGraphics graphics, FontFamily face, float size, String text, float x, float top, int color) {
        Draw.text(graphics, face, size, text, x, top, color);
    }

    static void glyph(GuiGraphics graphics, float size, String glyph, float x, float top, int color) {
        Draw.text(graphics, face(glyph), size, glyph, x, top, color);
    }

    /** The icon face a glyph is in: the 2.0 face has U+E000 to U+E0B7, the older one U+E900 on. */
    static FontFamily face(String glyph) {
        return glyph.codePointAt(0) < 0xE900 ? FontFamily.STYLE6_GUI_ICONS : FontFamily.STYLE6_ICONS;
    }

    /**
     * The client mark where the reference draws its logo glyph of {@code size} with the top of its
     * line at {@code top}: a square as tall as the glyph's ink, on the ink's top, tinted.
     */
    static void mark(GuiGraphics graphics, float size, float x, float top, int color) {
        int code = LOGO.codePointAt(0);
        float side = Fonts.inkHeight(FontFamily.STYLE6_ICONS, size, code);
        float width = width(FontFamily.STYLE6_ICONS, size, LOGO);
        Draw.sprite(graphics, BrandMark.GUI, x + (width - side) / 2, top + Fonts.inkTop(FontFamily.STYLE6_ICONS, size, code),
            side, side, color);
    }

    /**
     * Style 6's cross: its plus glyph turned by 45 degrees, {@code size} high, centred on the point.
     */
    static void cross(GuiGraphics graphics, float cx, float cy, float size, int color) {
        float face = size * 32 / height(FontFamily.STYLE6_ICONS, 32);
        float w = width(FontFamily.STYLE6_ICONS, face, PLUS);
        float h = height(FontFamily.STYLE6_ICONS, face);
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(cx, cy).rotate((float) Math.toRadians(45)).translate(-cx, -cy);
        glyph(graphics, face, PLUS, cx - w / 2, cy - h / 2, color);
        pose.popMatrix();
    }

    /**
     * A wide button of style 6's pause and leave screens: {@code w} by 24, radius 8, the fill going
     * from idle to hovered (red when {@code danger}) and the label from dim to white; a glyph, if
     * any, mirrored before the label, the two centred together.
     */
    static void wideButton(GuiGraphics graphics, float x, float y, float w, String label, String glyph, boolean danger,
                           float hover) {
        Draw.roundRect(graphics, x, y, w, 24, 8, mix(IDLE, danger ? RED : HOVER, hover));
        int ink = mix(DIM, WHITE, hover);
        float labelWidth = width(FontFamily.SF_PRO_MEDIUM, 8, label);
        float labelTop = y + (24 - height(FontFamily.SF_PRO_MEDIUM, 8)) / 2;
        if (glyph == null) {
            text(graphics, FontFamily.SF_PRO_MEDIUM, 8, label, x + (w - labelWidth) / 2, labelTop, ink);
            return;
        }
        float glyphWidth = width(face(glyph), 8, glyph);
        float left = x + (w - (glyphWidth + 6 + labelWidth)) / 2;
        float middle = left + glyphWidth / 2;
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(middle, 0).scale(-1, 1).translate(-middle, 0);
        glyph(graphics, 8, glyph, left, y + (24 - height(face(glyph), 8)) / 2, ink);
        pose.popMatrix();
        text(graphics, FontFamily.SF_PRO_MEDIUM, 8, label, left + glyphWidth + 6, labelTop, ink);
    }

    /** A square glyph button 24 by 24, radius 8: fill from idle to {@code fill}, glyph from dim to {@code ink}. */
    static void squareButton(GuiGraphics graphics, float x, float y, String glyph, int fill, int ink, float hover) {
        Draw.roundRect(graphics, x, y, 24, 24, 8, mix(IDLE, fill, hover));
        float w = width(face(glyph), 8, glyph);
        glyph(graphics, 8, glyph, x + (24 - w) / 2, y + (24 - height(face(glyph), 8)) / 2, mix(DIM, ink, hover));
    }

    /** The version line in the bottom left corner: regular 8, dim, 16 from the edges. */
    static void version(GuiGraphics graphics, String text, float high) {
        text(graphics, FontFamily.SF_PRO_REGULAR, 8, text, 16, high - 16 - height(FontFamily.SF_PRO_REGULAR, 8), DIM);
    }
}
