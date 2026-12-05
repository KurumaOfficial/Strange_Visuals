package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme.Style5HudShape;
import dev.kuruma.api.client.ClientTheme.Style5HudVariant;
import net.minecraft.client.gui.GuiGraphics;

/**
 * HUD panels in the style 5 design, in the style and shape picked in the theme: style 5's
 * {@code LinkHudStyle}, whose eight looks share one theme background, the accent and a lighter
 * second accent. The amounts, sizes and alphas are the reference's; its edge shader is drawn with
 * Kuruma's shape primitive (a crisp ring of the same width instead of the reference's soft one).
 *
 * <p>Element panels take {@link #panel}, the slots and heads inside them {@link #cell}. A corner
 * given as 0 stays square, so an element split into a header and a body keeps its joint.
 */
public final class Style5HudPanel {

    private static final int WHITE = 0xFFFFFF;
    private static final int BLACK = 0x000000;

    private Style5HudPanel() {
    }

    /** The corner radius of the shape: the same for every element, at most half its smaller side. */
    public static float radius(Style5HudShape shape, float width, float height) {
        float cap = Math.max(0, Math.min(width, height)) * 0.5f;
        float radius = switch (shape) {
            case SHARP -> 3;
            case PILL -> 10;
            case ROUNDED -> 5;
        };
        return Math.min(radius, cap);
    }

    /** The second accent: style 5's default pair, the accent toward white. */
    public static int secondary(int accent) {
        return Argb.mix(accent | 0xFF000000, 0xFFFFFFFF, 0.45f) & WHITE;
    }

    /**
     * An element panel.
     *
     * @param base   the theme background, RGB
     * @param accent the accent, RGB
     * @param alpha  the element's opacity, 0 to 1
     */
    public static void panel(GuiGraphics graphics, Style5HudVariant variant, float x, float y, float width,
                             float height, float tl, float tr, float br, float bl, int base, int accent, float alpha) {
        float a = Math.clamp(alpha, 0, 1);
        if (width <= 0 || height <= 0 || a <= 0) {
            return;
        }
        float radius = Math.max(Math.max(tl, tr), Math.max(br, bl));
        int second = secondary(accent);
        boolean light = luminance(base) > 0.6f;
        switch (variant) {
            case CARD -> {
                Draw.outerShadow(graphics, x, y + 1.5f, width, height, radius, 6, argb(BLACK, 46 * a));
                Draw.shape(graphics, x, y, width, height, tl, tr, br, bl, 0, 0,
                    shade(base, accent, 0.05f, 238 * a), shade(base, accent, 0.05f, 238 * a),
                    shade(base, accent, 0.012f, 248 * a), shade(base, accent, 0.012f, 248 * a));
                int aurora = mix(accent, WHITE, 0.22f);
                float auroraHeight = Math.min(height * 0.5f, 15);
                Draw.shape(graphics, x, y, width, auroraHeight, tl, tr, 0, 0, 0, 0,
                    argb(aurora, 30 * a), argb(aurora, 30 * a), argb(aurora, 0), argb(aurora, 0));
                float shadeHeight = Math.min(height * 0.32f, 10);
                Draw.shape(graphics, x, y + height - shadeHeight, width, shadeHeight, 0, 0, br, bl, 0, 0,
                    argb(BLACK, 0), argb(BLACK, 0), argb(BLACK, 58 * a), argb(BLACK, 58 * a));
                int border = mix(mix(base, light ? BLACK : WHITE, 0.14f), accent, 0.35f);
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1, argb(border, 120 * a));
                Draw.roundRect(graphics, x + radius, y + 1, width - radius * 2, 1, 0.5f, argb(WHITE, 16 * a));
            }
            case MINIMAL -> {
                float r = Math.min(radius, 4);
                Draw.shape(graphics, x, y, width, height, cap(tl, r), cap(tr, r), cap(br, r), cap(bl, r), 0, 0,
                    shade(base, accent, 0.02f, 120 * a), shade(base, accent, 0.02f, 120 * a),
                    shade(base, accent, 0.02f, 120 * a), shade(base, accent, 0.02f, 120 * a));
                float inset = Math.min(height * 0.18f, radius + 1);
                bar(graphics, x + 2, y + inset, height - inset * 2, accent, second, 235 * a);
            }
            case NEON -> {
                Draw.outerShadow(graphics, x, y, width, height, radius, 5, argb(accent, 72 * a));
                Draw.shape(graphics, x, y, width, height, tl, tr, br, bl, 0, 0,
                    shade(base, accent, 0.02f, 236 * a), shade(base, accent, 0.02f, 236 * a),
                    shade(base, accent, 0.06f, 248 * a), shade(base, accent, 0.06f, 248 * a));
                Draw.roundRect(graphics, x + radius, y + 1.2f, width - radius * 2, 1, 0.5f, argb(WHITE, 22 * a));
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1.5f, argb(accent, 220 * a));
                ring(graphics, x + 1.2f, y + 1.2f, width - 2.4f, height - 2.4f, inner(tl), inner(tr), inner(br),
                    inner(bl), 0.8f, argb(accent, 60 * a));
            }
            case AURORA -> {
                gradient(graphics, x, y, width, height, tl, tr, br, bl, mix(base, WHITE, 0.07f), 236 * a,
                    mix(base, BLACK, 0.34f), 248 * a);
                float sheen = Math.min(height * 0.30f, 6);
                Draw.roundRect(graphics, x + radius * 0.6f, y + 0.8f, width - radius * 1.2f, sheen, radius * 0.5f,
                    argb(WHITE, 26 * a));
                bar(graphics, x + 1.6f, y + radius * 0.55f, height - radius * 1.1f, accent, second, 240 * a);
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1.5f, argb(accent, 125 * a));
            }
            case SOLID -> {
                float r = Math.min(radius, 2.2f);
                int fill = argb(mix(base, BLACK, 0.10f), 246 * a);
                Draw.roundRect(graphics, x, y, width, height, cap(tl, r), cap(tr, r), cap(br, r), cap(bl, r), fill);
                ring(graphics, x, y, width, height, cap(tl, r), cap(tr, r), cap(br, r), cap(bl, r), 1.2f,
                    argb(accent, 135 * a));
            }
            case GRADIENT -> {
                gradient(graphics, x, y, width, height, tl, tr, br, bl, mix(base, WHITE, 0.06f), 236 * a,
                    mix(base, BLACK, 0.30f), 248 * a);
                float stripe = Math.min(2.5f, height * 0.12f);
                Draw.shape(graphics, x + radius * 0.5f, y, width - radius, stripe,
                    stripe / 2, stripe / 2, stripe / 2, stripe / 2, 0, 0,
                    argb(accent, 220 * a), argb(second, 220 * a), argb(second, 220 * a), argb(accent, 220 * a));
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1.2f, argb(accent, 95 * a));
            }
            case OUTLINE -> {
                Draw.roundRect(graphics, x, y, width, height, tl, tr, br, bl, argb(mix(base, BLACK, 0.12f), 140 * a));
                int bracket = argb(accent, 235 * a);
                float length = Math.min(width, height) * 0.30f;
                float t = 1.4f;
                float round = t * 0.5f;
                Draw.roundRect(graphics, x, y, length, t, round, bracket);
                Draw.roundRect(graphics, x, y, t, length, round, bracket);
                Draw.roundRect(graphics, x + width - length, y, length, t, round, bracket);
                Draw.roundRect(graphics, x + width - t, y, t, length, round, bracket);
                Draw.roundRect(graphics, x, y + height - t, length, t, round, bracket);
                Draw.roundRect(graphics, x, y + height - length, t, length, round, bracket);
                Draw.roundRect(graphics, x + width - length, y + height - t, length, t, round, bracket);
                Draw.roundRect(graphics, x + width - t, y + height - length, t, length, round, bracket);
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1.2f, argb(accent, 80 * a));
            }
            case GLASS -> {
                gradient(graphics, x, y, width, height, tl, tr, br, bl, mix(base, WHITE, 0.05f), 232 * a,
                    mix(base, BLACK, 0.26f), 246 * a);
                ring(graphics, x, y, width, height, tl, tr, br, bl, 1.2f, argb(accent, 115 * a));
            }
        }
    }

    /** A slot or a head inside an element: a lighter (or, on a light theme, darker) inset. */
    public static void cell(GuiGraphics graphics, Style5HudVariant variant, float x, float y, float width,
                            float height, float radius, int base, int accent, float alpha) {
        float a = Math.clamp(alpha, 0, 1);
        if (width <= 0 || height <= 0 || a <= 0) {
            return;
        }
        boolean light = luminance(base) > 0.6f;
        Draw.roundRect(graphics, x, y, width, height, radius, argb(mix(base, light ? BLACK : WHITE, 0.16f), 205 * a));
        if (variant == Style5HudVariant.OUTLINE || variant == Style5HudVariant.GRADIENT) {
            ring(graphics, x, y, width, height, radius, radius, radius, radius, 1, argb(accent, 70 * a));
        } else if (variant == Style5HudVariant.CARD || variant == Style5HudVariant.NEON) {
            ring(graphics, x, y, width, height, radius, radius, radius, radius, 1, argb(light ? BLACK : WHITE, 34 * a));
        }
    }

    private static void bar(GuiGraphics graphics, float x, float y, float height, int top, int bottom, float alpha) {
        float width = 2.2f;
        Draw.shape(graphics, x, y, width, height, width / 2, width / 2, width / 2, width / 2, 0, 0,
            argb(top, alpha), argb(top, alpha), argb(bottom, alpha), argb(bottom, alpha));
    }

    private static void gradient(GuiGraphics graphics, float x, float y, float width, float height,
                                 float tl, float tr, float br, float bl, int top, float topAlpha, int bottom,
                                 float bottomAlpha) {
        Draw.shape(graphics, x, y, width, height, tl, tr, br, bl, 0, 0,
            argb(top, topAlpha), argb(top, topAlpha), argb(bottom, bottomAlpha), argb(bottom, bottomAlpha));
    }

    /**
     * How far a rim fades on both sides, in GUI units (ADR-0470): the reference's {@code border.fsh} blurs its rim in
     * and out, so a 1-unit rim shows about 2.3 pixels wide at the usual GUI scale (the Card); a sharp ring read harder
     * than the reference.
     */
    static final float RIM_SOFTNESS = 0.6f;

    private static void ring(GuiGraphics graphics, float x, float y, float width, float height,
                             float tl, float tr, float br, float bl, float thickness, int color) {
        Draw.shape(graphics, x, y, width, height, tl, tr, br, bl, RIM_SOFTNESS, thickness, color, color, color, color);
    }

    /** The theme background tinted toward the accent by {@code amount}: style 5's {@code hudShade}. */
    private static int shade(int base, int accent, float amount, float alpha) {
        return argb(mix(base, accent, amount), alpha);
    }

    private static float cap(float corner, float limit) {
        return Math.min(corner, limit);
    }

    private static float inner(float corner) {
        return Math.max(0, corner - 1.2f);
    }

    private static int mix(int from, int to, float t) {
        return Argb.mix(from | 0xFF000000, to | 0xFF000000, t) & WHITE;
    }

    private static int argb(int rgb, float alpha) {
        return Math.round(Math.clamp(alpha, 0, 255)) << 24 | rgb & WHITE;
    }

    private static float luminance(int rgb) {
        return (0.299f * (rgb >> 16 & 0xFF) + 0.587f * (rgb >> 8 & 0xFF) + 0.114f * (rgb & 0xFF)) / 255;
    }
}
