package dev.kuruma.gui.system;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SystemLook;
import dev.kuruma.render.SystemPaint;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

/**
 * The drawing calls of the style, in its units: the reference lays the menu out for a window 1920
 * pixels wide and scales it to the real one, so one unit is a 1920th of the window's width.
 */
final class Ui {

    static final int WHITE = 0xFFFFFFFF;
    /** The reference's secondary text: grey 126 at alpha 100. */
    static final int GREY = 0x647E7E7E;
    /** The reference's unselected list text: grey 105. */
    static final int DIM = 0xFF696969;
    private static final Map<String, GuiTexture> ICONS = new HashMap<>();

    GuiGraphics graphics;
    private final SystemPaint paint = new SystemPaint();

    void prepare(GuiGraphics graphics, ClientTheme theme) {
        this.graphics = graphics;
        paint.prepare(theme, theme.guiDesign());
    }

    int accent(int original) {
        return paint.accent(original);
    }

    static GuiTexture icon(String name) {
        return ICONS.computeIfAbsent(name,
            key -> GuiTexture.classpath("/assets/kuruma/textures/gui/system/icons/" + key + ".png").mipmapped());
    }

    void panel(float x, float y, float width, float height, float radius, float alpha) {
        paint.panel(graphics, x, y, width, height, radius, alpha);
    }

    void control(float x, float y, float width, float height, float radius, float alpha) {
        paint.control(graphics, x, y, width, height, radius, alpha);
    }

    void veil(float x, float y, float width, float height, float radius, float alpha) {
        paint.veil(graphics, x, y, width, height, radius, alpha);
    }

    void bracket(float x, float y, float width, float height, float radius, float alpha) {
        paint.bracket(graphics, x, y, width, height, radius, alpha);
    }

    /** A plain fill, for the few flat parts (a track, a highlight). */
    void fill(float x, float y, float width, float height, float radius, int color, float alpha) {
        Draw.roundRect(graphics, x, y, width, height, radius, Argb.fade(paint.ink(color), alpha));
    }

    void text(float size, CharSequence text, float x, float y, int color, float alpha) {
        paint.text(graphics, size, text, x, y, color, alpha);
    }

    float width(float size, CharSequence text) {
        return paint.width(size, text);
    }

    /** The top of the em box that centres a line of {@code size} on {@code centerY}, as the reference centres. */
    static float centered(float size, float centerY) {
        return centerY - size * 0.995f / 2.0f;
    }

    /**
     * An icon whose drawing fills {@code size} units from ({@code x}, {@code y}), as the reference's
     * icon glyphs fill their em: Lucide draws in the middle 20 of its 24 units.
     */
    void icon(GuiTexture icon, float x, float y, float size, int color, float alpha) {
        float box = size * 1.2f;
        float inset = size * 0.1f;
        Draw.sprite(graphics, icon, x - inset, y - inset, box, box, Argb.fade(paint.ink(color), alpha));
    }

    /** A picture stretched over the box exactly, for shapes drawn to their ink (the slider's triangles). */
    void iconBox(GuiTexture icon, float x, float y, float width, float height, float alpha) {
        Draw.sprite(graphics, icon, x, y, width, height, Argb.fade(paint.ink(WHITE), alpha));
    }

    void swatch(float x, float y, float width, float height, int argb, float alpha) {
        SystemLook.swatch(graphics, x, y, width, height, argb, alpha);
    }

    /**
     * A line one unit thick, white at {@code alpha}, as the reference's separators: a plain quad
     * without smoothed edges, so it covers exactly the pixels whose centres it holds.
     */
    void line(float x, float y, float width, float height, float alpha) {
        paint.flat(graphics, x, y, width, height, WHITE, alpha);
    }

    void push() {
        graphics.pose().pushMatrix();
    }

    void pop() {
        graphics.pose().popMatrix();
    }

    /** Scales what follows by {@code scale} about ({@code centerX}, {@code centerY}). */
    void scaleAbout(float centerX, float centerY, float scale) {
        if (scale != 1.0f) {
            graphics.pose().translate(centerX, centerY).scale(scale).translate(-centerX, -centerY);
        }
    }

    /** Turns what follows by {@code radians} about ({@code centerX}, {@code centerY}). */
    void rotateAbout(float centerX, float centerY, float radians) {
        if (radians != 0.0f) {
            graphics.pose().translate(centerX, centerY).rotate(radians).translate(-centerX, -centerY);
        }
    }

    /**
     * Clips what follows to a box in units. GUI clipping is in whole GUI pixels, which can be
     * coarser than screen pixels, so the box grows outwards to the next GUI pixel: nothing inside
     * is ever cut (a card's edge on the clip's edge stays whole), at most a sliver outside shows.
     */
    void clip(float x, float y, float width, float height) {
        Matrix3x2f pose = graphics.pose();
        Vector2f min = pose.transformPosition(new Vector2f(x, y));
        Vector2f max = pose.transformPosition(new Vector2f(x + width, y + height));
        graphics.pose().pushMatrix();
        graphics.pose().identity();
        graphics.enableScissor((int) Math.floor(min.x + 1e-4f), (int) Math.floor(min.y + 1e-4f),
            (int) Math.ceil(max.x - 1e-4f), (int) Math.ceil(max.y - 1e-4f));
        graphics.pose().popMatrix();
    }

    void unclip() {
        graphics.disableScissor();
    }

}
