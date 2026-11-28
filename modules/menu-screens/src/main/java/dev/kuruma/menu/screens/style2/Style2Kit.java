package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * What the screens of style 2's start screens share (ADR-0232): its three theme colours, its text
 * (Inter Medium, placed by the baseline and measured by its ink, as the reference's text renderer
 * does) and the colour helpers. All sizes are GUI pixels, as the reference draws.
 */
final class Style2Kit {

    private static final FontFamily FACE = FontFamily.INTER_MEDIUM;

    private Style2Kit() {
    }

    /** The palette of the style's menus: the window and card colour, the bar colour, the text colour. */
    static Palette palette(ClientTheme theme) {
        return SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE1).paletteFor(theme);
    }

    /** {@code color} with its alpha channel replaced by {@code alpha} (0-255). */
    static int replace(int color, int alpha) {
        return Math.max(0, Math.min(255, alpha)) << 24 | color & 0xFFFFFF;
    }

    /** {@code rgb} at {@code alpha} of full, 0 to 1, rounded. */
    static int at(int rgb, float alpha) {
        return Math.max(0, Math.min(255, Math.round(alpha * 255.0f))) << 24 | rgb & 0xFFFFFF;
    }

    /** The reference's text: {@code size} high, standing on {@code baseline}. */
    static void text(GuiGraphics graphics, float size, String text, float x, float baseline, int color) {
        Draw.baselineText(graphics, FACE, size, text, x, baseline, color);
    }

    static float width(float size, String text) {
        return Fonts.inkWidth(FACE, size, text);
    }

    static void centered(GuiGraphics graphics, float size, String text, float centreX, float baseline, int color) {
        text(graphics, size, text, centreX - width(size, text) / 2.0f, baseline, color);
    }

    /** A rounded box and its hairline, as the reference's round and border calls. */
    static void panel(GuiGraphics graphics, float x, float y, float w, float h, float radius, float stroke,
                      int fill, int border) {
        Draw.roundRect(graphics, x, y, w, h, radius, fill);
        Draw.outline(graphics, x, y, w, h, radius, stroke, border);
    }

    static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && px <= x + w && py >= y && py <= y + h;
    }
}
