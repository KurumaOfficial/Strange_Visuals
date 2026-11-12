package dev.kuruma.features.hud;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.SdfPanelBatchRenderState;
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
        int fill = multiplyAlpha(palette.rectColor(), PANEL_FILL_ALPHA * opacity);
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
            multiplyAlpha(palette.outlineColor(), opacity)
        );
    }

    /**
     * Adds a Soup-style panel with the default corner radius to a batched SDF panel state.
     *
     * @param batch   panel batch builder
     * @param x       left edge
     * @param y       top edge
     * @param width   panel width
     * @param height  panel height
     * @param palette active theme palette
     * @param alpha   opacity multiplier in {@code [0, 1]}
     */
    public static void panel(
        SdfPanelBatchRenderState.Builder batch,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette,
        float alpha
    ) {
        panel(batch, x, y, width, height, PANEL_RADIUS, palette, alpha);
    }

    /**
     * Adds a Soup-style panel to a batched SDF panel state.
     *
     * <p>The fill and ring quads keep the same colors, radius, softness and order as
     * {@link #panel(GuiGraphics, float, float, float, float, int, ThemePalette, float)}, so a
     * multi-row batch merges into one draw without changing a pixel.</p>
     *
     * @param batch   panel batch builder
     * @param x       left edge
     * @param y       top edge
     * @param width   panel width
     * @param height  panel height
     * @param radius  corner radius in GUI pixels
     * @param palette active theme palette
     * @param alpha   opacity multiplier in {@code [0, 1]}
     */
    public static void panel(
        SdfPanelBatchRenderState.Builder batch,
        float x,
        float y,
        float width,
        float height,
        int radius,
        ThemePalette palette,
        float alpha
    ) {
        float opacity = Math.max(0.0f, Math.min(1.0f, alpha));
        int fill = multiplyAlpha(palette.rectColor(), PANEL_FILL_ALPHA * opacity);
        batch.addFill(
            x,
            y,
            x + width,
            y + height,
            fill,
            radius,
            SdfCorners.ALL,
            PANEL_SOFTNESS
        );
        batch.addRing(
            x,
            y,
            x + width,
            y + height,
            multiplyAlpha(palette.outlineColor(), opacity),
            radius,
            SdfCorners.ALL,
            PANEL_THICKNESS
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

    /**
     * Multiplies the existing alpha channel with Soup's {@code ColorUtil.multAlpha} rounding.
     *
     * <p>HUD panels, text and bars keep the original alpha byte and scale it; particle-style drawing
     * that needs Soup's truncating cast uses {@link PaletteColor#withAlpha} instead.</p>
     *
     * @param argb  ARGB color
     * @param alpha multiplier in {@code [0, 1]}
     * @return color with the scaled alpha
     */
    public static int multiplyAlpha(int argb, float alpha) {
        return PaletteColor.multiplyAlpha(argb, alpha);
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
        return PaletteColor.mix(first, second, progress);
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
        return PaletteColor.fade(argb, index, System.currentTimeMillis());
    }

    /**
     * Matches {@code java.awt.Color#brighter()}.
     *
     * @param argb ARGB color
     * @return brighter color
     */
    public static int brighter(int argb) {
        return PaletteColor.brighten(argb);
    }

    /**
     * Matches {@code java.awt.Color#darker()}.
     *
     * @param argb ARGB color
     * @return darker color
     */
    public static int darker(int argb) {
        return PaletteColor.darken(argb);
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
