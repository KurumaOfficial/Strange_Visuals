package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;

import dev.kuruma.render.Argb;
import dev.kuruma.render.SurfaceLook;

/**
 * The reference's dark palette and the derived colours its HUD uses.
 *
 * <p>Values are the reference's {@code DarkPalette}; the derived ones follow its colour helpers:
 * {@code getRect(a)} and {@code getText(a)} multiply the alpha; {@code getOutline(a, b)} also
 * divides every colour channel by {@code b} (the reference's {@code multBright}), so {@code b < 1}
 * brightens: {@code getOutline(0.75, 0.5)} is {@code 0xBF747484}.
 */
final class SoupPalette {

    private static final Palette DARK = new Palette(0xFF1A1A20, 0xFF1E1E24, 0xFF22222A, 0xFF1C1C22, 0xFF181820,
        0xFFD4D4D8, 0xFF878894, 0xFF3A3A42, 0xFF4ADE80, true);
    private static Palette palette = DARK;
    private static SurfaceLook look = SurfaceLook.SOUP;
    private static ClientTheme.LinkenHudVariant linkenVariant = ClientTheme.LinkenHudVariant.CARD;
    private static ClientTheme.LinkenHudShape linkenShape = ClientTheme.LinkenHudShape.ROUNDED;
    private static int lookAccent;

    private SoupPalette() {
    }

    /** The client's palette for what is drawn next; renderers set it before they draw. */
    static void use(ClientTheme theme) {
        look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.SOUP);
        palette = look.palette(theme.palette());
        linkenVariant = theme.linkenHudVariant();
        linkenShape = theme.linkenHudShape();
        lookAccent = look.accent(theme);
    }

    static SurfaceLook look() {
        return look;
    }

    /** The Linken HUD style picked in the theme, for panels in the Linken design. */
    static ClientTheme.LinkenHudVariant linkenVariant() {
        return linkenVariant;
    }

    static ClientTheme.LinkenHudShape linkenShape() {
        return linkenShape;
    }

    /** The design's accent for this frame, as {@link #use} found it. */
    static int lookAccent() {
        return lookAccent;
    }

    static int accent(ClientTheme theme, int offset) {
        return SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.SOUP).accent(theme, offset);
    }

    static int accent(ClientTheme theme) {
        return accent(theme, 0);
    }

    /** The reference's {@code getRect(alpha)}. */
    static int rect(float alpha) {
        return Argb.fade(palette.rect(), alpha);
    }

    /** The reference's {@code getRectDarker(alpha)}. */
    static int rectDarker(float alpha) {
        return Argb.fade(palette.rectDarker(), alpha);
    }

    static int mainGui() {
        return palette.mainGui();
    }

    static int description() {
        return palette.description();
    }

    /** The reference's {@code getText(alpha)}. */
    static int text(float alpha) {
        return Argb.fade(palette.text(), alpha);
    }

    /** The reference's {@code getOutline(alpha, brightness)}. */
    static int outline(float alpha, float brightness) {
        int r = Math.min(255, Math.round((palette.outline() >> 16 & 0xFF) / brightness));
        int g = Math.min(255, Math.round((palette.outline() >> 8 & 0xFF) / brightness));
        int b = Math.min(255, Math.round((palette.outline() & 0xFF) / brightness));
        return Argb.fade(0xFF000000 | r << 16 | g << 8 | b, alpha);
    }
}
