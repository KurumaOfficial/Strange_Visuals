package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The colours and drawing calls of the style, as the reference: three theme colours (the window
 * and card colour, the bar and control colour, the text colour) that ease over about a fifth of
 * a second when the palette changes, and shapes measured from the box shrunk by one unit.
 */
final class Paint {

    /** The reference eases a theme change by 0.08 a frame at 60 frames a second. */
    private static final float CHANGE_MILLIS = 1000f / 60f / 0.08f;

    GuiGraphics graphics;
    private Palette current;
    private Palette previous;
    private long changedAt;
    private int bg;
    private int main;
    private int text;

    /** Takes this frame's palette; a new one starts the ease from the colours shown before. */
    void update(Palette palette, long now) {
        if (current == null) {
            current = palette;
            previous = palette;
            changedAt = now - (long) CHANGE_MILLIS;
        } else if (!palette.equals(current)) {
            previous = current;
            current = palette;
            changedAt = now;
        }
        float t = Math.min(1, (now - changedAt) / CHANGE_MILLIS);
        bg = mix(previous.mainGui(), current.mainGui(), t);
        main = mix(previous.guiRect(), current.guiRect(), t);
        text = mix(previous.text(), current.text(), t);
    }

    int bg() {
        return bg;
    }

    int main() {
        return main;
    }

    int text() {
        return text;
    }

    /** The reference's see-through themes: a translucent window or bar colour. */
    boolean seeThrough() {
        return current.mainGui() >>> 24 < 255 || current.guiRect() >>> 24 < 255;
    }

    /** The reference's "pink" and "purple": a translucent window colour. */
    boolean tinted() {
        return current.mainGui() >>> 24 < 255;
    }

    /** The reference's transparent white and black: an opaque window under a translucent bar. */
    boolean glass() {
        return seeThrough() && !tinted();
    }

    /** The reference's black theme: dark and opaque. */
    boolean black() {
        return current.dark() && !seeThrough();
    }

    /** The colour of controls inside cards: the bar colour, half see-through in see-through themes. */
    int control() {
        return seeThrough() ? alpha(main, 125) : main;
    }

    /** The outline of cards: faint white on black, faint black otherwise. */
    int cardBorder() {
        return black() ? alpha(0xFFFFFF, 80) : alpha(0x000000, seeThrough() ? 40 : 80);
    }

    /** {@code color} with its alpha replaced, as the reference's replAlpha. */
    static int alpha(int color, int alpha) {
        return alpha << 24 | color & 0xFFFFFF;
    }

    static int mix(int from, int to, float t) {
        int a = channel(from >>> 24, to >>> 24, t);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, t);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, t);
        int b = channel(from & 0xFF, to & 0xFF, t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float t) {
        return Math.round(from + (to - from) * t);
    }

    // --- drawing ---------------------------------------------------------------------------------

    void rect(float x, float y, float width, float height, float radius, int color) {
        Draw.insetRect(graphics, x, y, width, height, radius, 1, color);
    }

    void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, color);
    }

    void image(GuiTexture texture, float x, float y, float width, float height, int color) {
        Draw.sprite(graphics, texture, x, y, width, height, color);
    }

    /** Text standing on {@code y}, in Inter Medium of em size {@code size}, as the reference. */
    void text(float size, String value, float x, float y, int color) {
        Draw.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
    }

    /** The ink width, as the reference's text renderer measures. */
    static float width(float size, String value) {
        return Fonts.inkWidth(FontFamily.INTER_MEDIUM, size, value);
    }

    static GuiTexture texture(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/gui/strange_legacy/" + name + ".png");
    }
}
