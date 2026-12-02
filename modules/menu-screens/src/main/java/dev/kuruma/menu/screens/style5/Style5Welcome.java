package dev.kuruma.menu.screens.style5;

import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The hand-written greeting that plays once per run of the game on style 5's main menu (ADR-0280): the
 * stroke is written, then rubbed out from its start, over the art; the buttons wait until it is done.
 * The reference plays a vector animation file through a native renderer; here the same file is read by
 * {@link StrokeAnimation} and drawn as a thick polyline with round ends.
 *
 * <p>Departure: the reference's gradient stroke is black on the dark art, where it cannot be seen; the stroke
 * here is the client's text colour.
 */
final class Style5Welcome {

    private static final String FILE = "/assets/kuruma/textures/start/style5/welcome.json";
    private static final float MAX_SHARE = 0.62f;
    private static final float MAX_SCALE = 2.0f;

    private static boolean played;
    private static long started;
    private static StrokeAnimation animation;

    private Style5Welcome() {
    }

    /** Whether the greeting still has to play or is playing at {@code now}. */
    static boolean active(long now) {
        if (played) {
            return false;
        }
        if (animation == null) {
            try {
                animation = StrokeAnimation.load(FILE);
            } catch (RuntimeException e) {
                played = true;
                return false;
            }
        }
        if (started == 0) {
            started = now;
        }
        if ((now - started) / 1000f >= animation.seconds()) {
            played = true;
            return false;
        }
        return true;
    }

    /** Draws the stroke at {@code now}, centred on a screen {@code wide} by {@code high} units. */
    static void render(GuiGraphics graphics, float wide, float high, long now) {
        if (animation == null) {
            return;
        }
        float seconds = (now - started) / 1000f;
        float[] points = animation.points(seconds);
        if (points.length < 4) {
            return;
        }
        float width = Math.min(wide * MAX_SHARE, animation.width() * MAX_SCALE);
        float scale = width / animation.width();
        float left = (wide - width) / 2;
        float top = high / 2 - animation.height() * scale / 2;
        float stroke = animation.strokeWidth() * scale;
        for (int i = 0; i + 3 < points.length; i += 2) {
            Draw.line(graphics, left + points[i] * scale, top + points[i + 1] * scale, left + points[i + 2] * scale,
                top + points[i + 3] * scale, stroke, Style5Kit.TEXT);
        }
        for (int i = 0; i < points.length; i += 2) {
            float cx = left + points[i] * scale;
            float cy = top + points[i + 1] * scale;
            Draw.roundRect(graphics, cx - stroke / 2, cy - stroke / 2, stroke, stroke, stroke / 2, Style5Kit.TEXT);
        }
    }
}
