package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Argb;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * What the small information cards of every layout share (ADR-0229): the layout's design (or the
 * one the user chose for the HUD) lends the panel, the text face and the colours, so one card
 * class serves every layout. Call {@link #resolve} once in each of {@code measure} and
 * {@code draw}; nothing here allocates.
 */
final class InfoPaint {

    /** Text size of the cards. */
    static final float SIZE = 9;
    static final float PAD_X = 6;
    static final float PAD_Y = 4;
    /** Space between two parts of a line. */
    static final float GAP = 6;
    private static final float RADIUS = 4;

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;
    private SurfaceLook design;
    private Palette palette;

    InfoPaint(ClientTheme theme, SurfaceLook nativeLook) {
        this.theme = theme;
        this.nativeLook = nativeLook;
        resolve();
    }

    void resolve() {
        design = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        palette = design.paletteFor(theme);
    }

    float lineHeight() {
        return Fonts.lineHeight(design.font(FontFamily.INTER), SIZE);
    }

    float width(CharSequence text) {
        return design.width(FontFamily.INTER, SIZE, text);
    }

    int text() {
        return palette.text() | 0xFF000000;
    }

    int description() {
        return palette.description() | 0xFF000000;
    }

    int accent() {
        return design.accent(theme) | 0xFF000000;
    }

    void panel(GuiGraphics graphics, float x, float y, float width, float height, float alpha) {
        design.panel(graphics, x, y, width, height, RADIUS, Argb.fade(palette.rect(), alpha),
            Argb.fade(palette.outline(), alpha));
    }

    /** A small filled bar of {@code color} in the layout's surface shape, faded by {@code alpha}. */
    void fill(GuiGraphics graphics, float x, float y, float width, float height, int color, float alpha) {
        if (width > 0) {
            design.panel(graphics, x, y, width, height, Math.min(1, height / 2), Argb.fade(color, alpha), 0);
        }
    }

    /** {@code text} with its line's top at {@code y}. */
    void text(GuiGraphics graphics, CharSequence text, float x, float y, int color, float alpha) {
        design.text(graphics, FontFamily.INTER, SIZE, text, x, y, Argb.fade(color, alpha));
    }
}
