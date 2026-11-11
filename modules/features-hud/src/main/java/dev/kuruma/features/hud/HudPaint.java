package dev.kuruma.features.hud;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Shared HUD drawing helpers.
 *
 * <p>Soup draws HUD panels and separators through its shape renderer. Kuruma composes the same
 * rounded outline and 70% fill from two SDF rectangles, matching the existing Armor panel path.</p>
 */
public final class HudPaint {
    private static final float PANEL_SOFTNESS = 0.5f;
    private static final float PANEL_THICKNESS = 1.0f;
    private static final int PANEL_RADIUS = 3;
    private static final float PANEL_FILL_ALPHA = 0.7f;
    private static final double BRIGHTER_FACTOR = 1.0 / 0.7;
    private static final double DARKER_FACTOR = 0.7;

    private HudPaint() {
    }

    /**
     * Draws a Soup-style panel: a rounded outline over a translucent fill.
     *
     * <p>The outline is a real SDF ring, not a filled outer rectangle, so the panel interior keeps
     * the 70% fill alpha instead of becoming opaque.</p>
     *
     * @param graphics target GUI graphics
     * @param x        left edge
     * @param y        top edge
     * @param width    panel width
     * @param height   panel height
     * @param palette  active theme palette
     */
    public static void panel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette
    ) {
        panel(graphics, x, y, width, height, PANEL_RADIUS, palette);
    }

    /**
     * Draws a Soup-style panel with an explicit corner radius.
     *
     * @param graphics target GUI graphics
     * @param x        left edge
     * @param y        top edge
     * @param width    panel width
     * @param height   panel height
     * @param radius   corner radius in GUI pixels
     * @param palette  active theme palette
     */
    public static void panel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        ThemePalette palette
    ) {
        panel(graphics, x, y, width, height, radius, palette, 1.0f);
    }

    /**
     * Draws a Soup-style panel with an opacity multiplier and the default corner radius.
     *
     * @param graphics target GUI graphics
     * @param x        left edge
     * @param y        top edge
     * @param width    panel width
     * @param height   panel height
     * @param palette  active theme palette
     * @param alpha    opacity multiplier in {@code [0, 1]}
     */
    public static void panel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette,
        float alpha
    ) {
        panel(graphics, x, y, width, height, PANEL_RADIUS, palette, alpha);
    }

    /**
     * Draws a Soup-style panel with an explicit corner radius and opacity multiplier.
     *
     * <p>ModulesList fades every row in and out, so the panel fill and outline must follow the same
     * animation alpha as the text. A multiplier of {@code 1} matches the unanimated panel.</p>
     *
     * @param graphics target GUI graphics
     * @param x        left edge
     * @param y        top edge
     * @param width    panel width
     * @param height   panel height
     * @param radius   corner radius in GUI pixels
     * @param palette  active theme palette
     * @param alpha    opacity multiplier in {@code [0, 1]}
     */
    public static void panel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        ThemePalette palette,
        float alpha
    ) {
        float opacity = Math.max(0.0f, Math.min(1.0f, alpha));
        int fill = withAlpha(palette.rectColor(), PANEL_FILL_ALPHA * opacity);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            PANEL_SOFTNESS,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            PANEL_THICKNESS,
            withAlpha(palette.outlineColor(), opacity)
        );
    }

    /**
     * Draws a 1 px vertical divider.
     *
     * @param graphics target GUI graphics
     * @param x        left edge
     * @param y        top edge
     * @param height   divider height
     * @param color    ARGB color
     */
    public static void divider(GuiGraphics graphics, float x, float y, float height, int color) {
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            0.5f,
            height,
            0,
            0.5f,
            color,
            color,
            color,
            color
        );
    }

    public static int withAlpha(int argb, float alpha) {
        int value = Math.max(0, Math.min(255, Math.round(((argb >>> 24) & 0xFF) * alpha)));
        return (value << 24) | (argb & 0x00FFFFFF);
    }

    /**
     * Returns Soup's geometric bloom size in GUI pixels.
     *
     * <p>Both TargetHud and Trinket draw the cube/pyramid glow at five times the particle edge.</p>
     *
     * @param particleSize cube/pyramid edge in GUI pixels
     * @return five times the particle size, at least one pixel
     */
    public static int geometricBloomSize(float particleSize) {
        return Math.max(1, Math.round(particleSize * 5.0f));
    }

    public static int replaceAlpha(int argb, int alpha) {
        return ((alpha & 0xFF) << 24) | (argb & 0x00FFFFFF);
    }

    public static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return Math.round(start + (end - start) * progress);
    }

    /**
     * Returns Soup's animated client-color gradient value.
     *
     * <p>Soup's {@code ColorUtil.fade(8)} alternates between the brighter and darker variants of the
     * primary client color on a 360-step cycle folded at 180 degrees.</p>
     *
     * @param argb primary client color
     * @return animated color
     */
    public static int fadeClientColor(int argb) {
        return fadeClientColor(argb, 0);
    }

    /**
     * Returns Soup's animated client-color gradient value with a line index offset.
     *
     * <p>Matches {@code ColorUtil.fade(index, indexMultiplier)}: the base cycle is 8 ms per step,
     * folded at 180 degrees, and the index shifts the phase for per-line gradients.</p>
     *
     * @param argb  primary client color
     * @param index phase offset
     * @return animated color
     */
    public static int fadeClientColor(int argb, int index) {
        int angle = (int) (((System.currentTimeMillis() / 8L) + index) % 360L);
        if (angle < 0) {
            angle += 360;
        }
        if (angle >= 180) {
            angle = 360 - angle;
        }
        return mix(brighter(argb), darker(argb), angle / 180.0f);
    }

    /**
     * Matches {@code java.awt.Color#brighter()}: each component is divided by 0.7, with a minimum
     * of 3 for non-black colors.
     *
     * @param argb ARGB color
     * @return brighter color
     */
    public static int brighter(int argb) {
        int r = (argb >>> 16) & 0xFF;
        int g = (argb >>> 8) & 0xFF;
        int b = argb & 0xFF;
        if (r == 0 && g == 0 && b == 0) {
            return (argb & 0xFF000000) | 0x00030303;
        }
        r = brighterChannel(r);
        g = brighterChannel(g);
        b = brighterChannel(b);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    private static int brighterChannel(int channel) {
        int value = channel;
        if (value > 0 && value < 3) {
            value = 3;
        }
        return Math.min(255, (int) (value * BRIGHTER_FACTOR));
    }

    /**
     * Matches {@code java.awt.Color#darker()}: each component is multiplied by 0.7.
     *
     * @param argb ARGB color
     * @return darker color
     */
    public static int darker(int argb) {
        int r = (int) (((argb >>> 16) & 0xFF) * DARKER_FACTOR);
        int g = (int) (((argb >>> 8) & 0xFF) * DARKER_FACTOR);
        int b = (int) ((argb & 0xFF) * DARKER_FACTOR);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    /**
     * Matches Soup's {@code ColorUtil.multBright}: divides each channel by the factor and clamps.
     *
     * @param argb   ARGB color
     * @param factor positive factor
     * @return adjusted color
     */
    public static int multBright(int argb, float factor) {
        int r = Math.min(255, Math.round(((argb >>> 16) & 0xFF) / factor));
        int g = Math.min(255, Math.round(((argb >>> 8) & 0xFF) / factor));
        int b = Math.min(255, Math.round((argb & 0xFF) / factor));
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    /**
     * Matches Soup's {@code ColorUtil.multDark}: multiplies each channel by the factor.
     *
     * @param argb   ARGB color
     * @param factor multiplier in {@code [0, 1]}
     * @return adjusted color
     */
    public static int multDark(int argb, float factor) {
        int r = Math.round(((argb >>> 16) & 0xFF) * factor);
        int g = Math.round(((argb >>> 8) & 0xFF) * factor);
        int b = Math.round((argb & 0xFF) * factor);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }
}
