package dev.kuruma.render.menu;

import dev.kuruma.render.Argb;
import dev.kuruma.render.SurfaceLook;

/**
 * The colours of the dock layout (style 6's click menu). In the style 6 design they are that
 * client's own ({@code ClickGuiColors}); in any other design they are drawn from the design's
 * palette in the same roles, so the layout keeps its light and depth.
 */
final class DockTones {

    /** Surfaces: top and bottom of their vertical gradient. */
    int surfaceTop;
    int surfaceBottom;
    /** The half-unit edge band round surfaces: top and bottom. */
    int edgeTop;
    int edgeBottom;
    /** The faint edge of the main panel and of open lists. */
    int hairline;
    /** Text: on (a), white (aa), dim (b), hovered (N), idle hovered category (d). */
    int text;
    int white;
    int dim;
    int hover;
    int dimHover;
    /** The accent fill (y, z), its edge (C, D), its lighter pressed fill (Q, R) and its glow (E). */
    int accentTop;
    int accentBottom;
    int accentEdgeTop;
    int accentEdgeBottom;
    int pressedTop;
    int pressedBottom;
    int accentGlow;
    /** A switch's off track (F, G) and knob shadow (H). */
    int trackEdgeTop;
    int trackEdgeBottom;
    int trackShade;
    /** Slider rail and its hovered colour (b, P). */
    int rail;
    int railHover;
    /** Value badge edge top (m), the search field (S, T), the colour swatch frame (V). */
    int badgeEdge;
    int fieldTop;
    int fieldBottom;
    int swatch;
    /** A hovered option of an open list (U). */
    int option;
    /** The dimmed black of shadows (ad). */
    int shadow;
    /** Light pooled at the top of the panel (y at 25 of 255). */
    int topLight;
    /** The lines of a group's divider row, (20, 20, 28) in the native colours. */
    int divider;
    /** Selected text in a field: the accent at 100 of 255 (A). */
    int selection;

    void update(MenuPaint paint) {
        if (paint.look() == SurfaceLook.STYLE6) {
            surfaceTop = 0xFF111117;
            surfaceBottom = 0xFF0D0D11;
            edgeTop = 0xFF151517;
            edgeBottom = 0xFF1A1A23;
            hairline = 0x0AFFFFFF;
            text = 0xFFDFDFF3;
            white = 0xFFFFFFFF;
            dim = 0xFF313145;
            hover = 0xFF646482;
            dimHover = 0xFF50506E;
            accentTop = 0xFF7353FF;
            accentBottom = 0xFF462EAE;
            accentEdgeTop = 0xFF7E5AFE;
            accentEdgeBottom = 0xFF6A46D7;
            pressedTop = 0xFF8C6EFF;
            pressedBottom = 0xFF5F41C8;
            accentGlow = 0xFF211557;
            trackEdgeTop = 0xFF0E0E13;
            trackEdgeBottom = 0xFF252534;
            trackShade = 0x37000000;
            rail = 0xFF313145;
            railHover = 0xFF3C3C55;
            badgeEdge = 0xFF18181F;
            fieldTop = 0xFF0F0F15;
            fieldBottom = 0xFF121219;
            swatch = 0xFF181820;
            shadow = 0x7D000000;
            option = 0xFF8C8CAA;
            topLight = 0x197353FF;
            divider = 0xFF14141C;
            selection = 0x647353FF;
            return;
        }
        int bg = paint.bg() | 0xFF000000;
        int accent = paint.accent() | 0xFF000000;
        int ink = paint.text() | 0xFF000000;
        surfaceTop = bg;
        surfaceBottom = Argb.mix(bg, 0xFF000000, 0.235f);
        edgeTop = Argb.mix(paint.cardBorder() | 0xFF000000, 0xFF000000, 0.2f);
        edgeBottom = paint.cardBorder() | 0xFF000000;
        hairline = 0x0AFFFFFF;
        text = ink;
        white = ink;
        dim = Argb.mix(ink, bg, 0.75f);
        hover = Argb.mix(ink, bg, 0.5f);
        dimHover = Argb.mix(ink, bg, 0.62f);
        accentTop = accent;
        accentBottom = Argb.mix(accent, 0xFF000000, 0.39f);
        accentEdgeTop = Argb.mix(accent, 0xFFFFFFFF, 0.06f);
        accentEdgeBottom = Argb.mix(accent, 0xFF000000, 0.16f);
        pressedTop = Argb.mix(accent, 0xFFFFFFFF, 0.18f);
        pressedBottom = Argb.mix(accent, 0xFF000000, 0.22f);
        accentGlow = Argb.mix(accent, 0xFF000000, 0.66f);
        trackEdgeTop = Argb.mix(bg, 0xFF000000, 0.18f);
        trackEdgeBottom = Argb.mix(bg, 0xFFFFFFFF, 0.08f);
        trackShade = 0x37000000;
        rail = dim;
        railHover = Argb.mix(ink, bg, 0.7f);
        badgeEdge = Argb.mix(bg, 0xFFFFFFFF, 0.03f);
        fieldTop = Argb.mix(bg, 0xFF000000, 0.12f);
        fieldBottom = Argb.mix(bg, 0xFF000000, 0.04f);
        swatch = Argb.mix(bg, 0xFFFFFFFF, 0.04f);
        shadow = 0x7D000000;
        option = Argb.mix(ink, bg, 0.35f);
        topLight = 0x19000000 | accent & 0xFFFFFF;
        divider = Argb.mix(bg, 0xFFFFFFFF, 0.015f);
        selection = 0x64000000 | accent & 0xFFFFFF;
    }

    /** {@code color} with its alpha scaled by {@code opacity}. */
    static int fade(int color, float opacity) {
        int alpha = Math.round((color >>> 24) * Math.max(0, Math.min(1, opacity)));
        return alpha << 24 | color & 0xFFFFFF;
    }

    /** Style 6's colour lerp, alpha included. */
    static int mix(int from, int to, float t) {
        return Argb.mix(from, to, Math.max(0, Math.min(1, t)));
    }

    /** Style 6's {@code brighter}: every channel raised by {@code amount}, capped. */
    static int lift(int color, int amount) {
        if (amount == 0) {
            return color;
        }
        int r = Math.min(255, (color >> 16 & 0xFF) + amount);
        int g = Math.min(255, (color >> 8 & 0xFF) + amount);
        int b = Math.min(255, (color & 0xFF) + amount);
        return color & 0xFF000000 | r << 16 | g << 8 | b;
    }
}
