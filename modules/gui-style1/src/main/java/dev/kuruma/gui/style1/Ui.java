package dev.kuruma.gui.style1;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * What every part of the menu needs while it draws one frame, and the reference's drawing
 * conventions in one place.
 *
 * <p>The reference measures fonts in half pixels and draws a string three units above the given
 * {@code y}; outlines and edge softness are in physical pixels. The helpers here take the
 * reference's numbers and convert, so each part can be written with the reference's geometry.
 * One instance lives as long as the screen and is refreshed at the start of a frame.
 */
final class Ui {

    /** How far above the given {@code y} the reference draws the top of a line. */
    private static final float TEXT_RISE = 3.0f;

    GuiGraphics graphics;
    LocalizationService lang;
    int mouseX;
    int mouseY;
    /** One physical pixel in GUI units. */
    float pixel;
    /** Length of the last frame in game ticks. */
    float frameTicks;
    /** The client's accent colour this frame. */
    int accent;
    int screenWidth;
    int screenHeight;

    /** Width of {@code text} in the reference's font size {@code size} (twice the GUI size). */
    static float width(float size, CharSequence text) {
        return Style1Colors.look().width(FontFamily.INTER_BOLD, size * 0.5f, text);
    }

    /** Height of one line of the reference's font size {@code size}, in the reference's units. */
    static float cell(float size) {
        return Fonts.lineHeight(FontFamily.INTER_BOLD, size * 0.5f) * 2.0f;
    }

    /** Draws like the reference's {@code drawString}: bold Inter, line top at {@code y - 3}. */
    void text(float size, CharSequence text, float x, float y, int color) {
        Style1Colors.look().text(graphics, FontFamily.INTER_BOLD, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    /** As {@link #text}, regular weight. */
    void regularText(float size, CharSequence text, float x, float y, int color) {
        Style1Colors.look().text(graphics, FontFamily.INTER, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    /**
     * A filled box with a border, as the reference draws its panels: {@code thickness} and
     * {@code softness} are in screen pixels.
     */
    void box(float x, float y, float width, float height, float radius, float thickness, float softness,
             int fill, int outline) {
        if (Style1Colors.look() == SurfaceLook.STYLE4 && width >= 20 && height >= 10) {
            Style1Colors.look().panel(graphics, x, y, width, height, radius, fill, outline);
        } else {
            Draw.bordered(graphics, x, y, width, height, radius, thickness, softness, fill, outline);
        }
    }

    void fill(float x, float y, float width, float height, float radius, int color) {
        Draw.roundRect(graphics, x, y, width, height, radius, color);
    }

    void sprite(GuiTexture texture, float x, float y, float width, float height, int color) {
        Draw.sprite(graphics, texture, x, y, width, height, color);
    }

    boolean hovered(float x, float y, float width, float height) {
        return inside(mouseX, mouseY, x, y, width, height);
    }

    static boolean inside(double px, double py, float x, float y, float width, float height) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    /** Pushes a scale of {@code scale} around ({@code cx}, {@code cy}); pop with {@link #pop()}. */
    void pushScale(float cx, float cy, float scale) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(cx, cy);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-cx, -cy);
    }

    /** Pushes a rotation of {@code degrees} around ({@code cx}, {@code cy}). */
    void pushRotation(float cx, float cy, float degrees) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(cx, cy);
        graphics.pose().rotate((float) Math.toRadians(degrees));
        graphics.pose().translate(-cx, -cy);
    }

    void pushTranslation(float dx, float dy) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(dx, dy);
    }

    void pop() {
        graphics.pose().popMatrix();
    }

    /** Clips to the box, given in the current pose; rounded outwards to whole GUI units. */
    void clip(float x, float y, float width, float height) {
        graphics.enableScissor((int) Math.floor(x), (int) Math.floor(y),
            (int) Math.ceil(x + width), (int) Math.ceil(y + height));
    }

    void unclip() {
        graphics.disableScissor();
    }
}
