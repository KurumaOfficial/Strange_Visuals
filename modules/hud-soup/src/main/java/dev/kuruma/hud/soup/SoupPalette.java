package dev.kuruma.hud.soup;

import dev.kuruma.render.Argb;

/**
 * The reference's dark palette and the derived colours its HUD uses.
 *
 * <p>Values are the reference's {@code DarkPalette}; the derived ones follow its colour helpers:
 * {@code getRect(a)} and {@code getText(a)} multiply the alpha; {@code getOutline(a, b)} also
 * divides every colour channel by {@code b} (the reference's {@code multBright}), so {@code b < 1}
 * brightens: {@code getOutline(0.75, 0.5)} is {@code 0xBF747484}.
 */
final class SoupPalette {

    static final int RECT = 0xFF1C1C22;
    static final int TEXT = 0xFFD4D4D8;
    static final int OUTLINE = 0xFF3A3A42;

    private SoupPalette() {
    }

    /** The reference's {@code getRect(alpha)}. */
    static int rect(float alpha) {
        return Argb.fade(RECT, alpha);
    }

    /** The reference's {@code getText(alpha)}. */
    static int text(float alpha) {
        return Argb.fade(TEXT, alpha);
    }

    /** The reference's {@code getOutline(alpha, brightness)}. */
    static int outline(float alpha, float brightness) {
        int r = Math.min(255, Math.round((OUTLINE >> 16 & 0xFF) / brightness));
        int g = Math.min(255, Math.round((OUTLINE >> 8 & 0xFF) / brightness));
        int b = Math.min(255, Math.round((OUTLINE & 0xFF) / brightness));
        return Argb.fade(0xFF000000 | r << 16 | g << 8 | b, alpha);
    }
}
