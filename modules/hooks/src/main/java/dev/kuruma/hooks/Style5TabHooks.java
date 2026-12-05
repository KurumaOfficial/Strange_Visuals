package dev.kuruma.hooks;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.render.Draw;
import dev.kuruma.render.HudBlur;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 5's own player list (ADR-0463): the vanilla rows and texts stay, but the many background rectangles of the
 * list are swallowed and one rounded panel in the chosen colour is drawn under the whole list instead, and the list
 * slides down from above the screen when it opens.
 *
 * <p>The panel needs the list's bounds before the list draws, so it uses the bounds gathered in the frame before
 * (one frame late, which cannot be seen). Only while the style 5 design has the setting on; otherwise nothing here
 * runs past one check. No allocation.
 */
public final class Style5TabHooks {

    static final float OPEN_MILLIS = 280;
    /** A list not drawn for this long has been closed: the next one slides in again. */
    static final long REOPEN_GAP_MILLIS = 200;
    static final float PAD = 2;
    static final float RADIUS = 6;
    /** How strong the blur layer under the panel is, before the opening (the reference's alpha x0.6). */
    private static final float BLUR = 0.6f;
    /** How far above its place the list starts when its bounds are not known yet. */
    static final float FIRST_SLIDE = 90;

    private static boolean active;
    private static boolean pushed;
    private static long lastDrawn = Long.MIN_VALUE / 2;
    private static long openedAt;
    private static boolean known;
    private static float minX;
    private static float minY;
    private static float maxX;
    private static float maxY;
    private static boolean caught;
    private static float caughtMinX;
    private static float caughtMinY;
    private static float caughtMaxX;
    private static float caughtMaxY;

    private Style5TabHooks() {
    }

    /** Before the list draws: the slide, then the panel at the last frame's bounds. */
    public static void begin(GuiGraphics graphics) {
        ClientTheme theme = KurumaRuntime.isReady() ? KurumaRuntime.services().require(ClientTheme.class) : null;
        active = theme != null && theme.style5CustomTab();
        caught = false;
        if (!active) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastDrawn > REOPEN_GAP_MILLIS) {
            openedAt = now;
        }
        lastDrawn = now;
        float open = easeOutCubic((now - openedAt) / OPEN_MILLIS);
        graphics.pose().pushMatrix();
        pushed = true;
        graphics.pose().translate(0, -slide(open, known, maxY));
        if (known) {
            int color = theme.style5TabColor();
            int alpha = Math.round((color >>> 24) * open);
            if (alpha > 0) {
                float x = minX - PAD;
                float y = minY - PAD;
                float width = maxX - minX + PAD * 2;
                float height = maxY - minY + PAD * 2;
                // The reference's blur under the panel, its layer at 0.6 of the opening (ADR-0470); the HUD's own
                // cascade, which the cards of style 6 share in the same GUI pass.
                HudBlur.panel(graphics, x, y, width, height, RADIUS, BLUR * open);
                Draw.roundRect(graphics, x, y, width, height, RADIUS, alpha << 24 | color & 0xFFFFFF);
            }
        }
    }

    /**
     * One background rectangle of the list.
     *
     * @return whether it is swallowed (the panel replaces it); {@code false} draws it as vanilla does
     */
    public static boolean fill(int x1, int y1, int x2, int y2) {
        if (!active) {
            return false;
        }
        float left = Math.min(x1, x2);
        float top = Math.min(y1, y2);
        float right = Math.max(x1, x2);
        float bottom = Math.max(y1, y2);
        if (!caught) {
            caughtMinX = left;
            caughtMinY = top;
            caughtMaxX = right;
            caughtMaxY = bottom;
            caught = true;
        } else {
            caughtMinX = Math.min(caughtMinX, left);
            caughtMinY = Math.min(caughtMinY, top);
            caughtMaxX = Math.max(caughtMaxX, right);
            caughtMaxY = Math.max(caughtMaxY, bottom);
        }
        return true;
    }

    /** After the list drew: undo the slide and keep this frame's bounds for the next panel. */
    public static void end(GuiGraphics graphics) {
        if (pushed) {
            graphics.pose().popMatrix();
            pushed = false;
        }
        if (active && caught) {
            minX = caughtMinX;
            minY = caughtMinY;
            maxX = caughtMaxX;
            maxY = caughtMaxY;
            known = true;
        }
    }

    /** Cubic ease-out of {@code t}, clamped to 0..1. */
    static float easeOutCubic(float t) {
        float clamped = Math.max(0, Math.min(1, t));
        float rest = 1 - clamped;
        return 1 - rest * rest * rest;
    }

    /** How far up the list is drawn at {@code open}: from just above the screen (its bottom plus 8) to its place. */
    static float slide(float open, boolean boundsKnown, float bottom) {
        return (boundsKnown ? bottom + 8 : FIRST_SLIDE) * (1 - open);
    }
}
