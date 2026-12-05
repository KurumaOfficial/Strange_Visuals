package dev.kuruma.render.hud;

import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;

/**
 * A line cut to a width with an ellipsis, remembered until the text, the font or the width changes (ADR-0466): a
 * player's title is measured once per track, not once per frame. One instance per drawn line.
 */
public final class FittedText {

    private String source;
    private FontFamily family;
    private float size;
    private float width = -1;
    private String fitted = "";

    /** {@code text} as it fits {@code maxWidth} in {@code family} at {@code size}. */
    public String fit(FontFamily family, float size, String text, float maxWidth) {
        if (text == source && family == this.family && size == this.size && maxWidth == width) {
            return fitted;
        }
        source = text;
        this.family = family;
        this.size = size;
        width = maxWidth;
        fitted = cut(family, size, text, maxWidth);
        return fitted;
    }

    static String cut(FontFamily family, float size, String text, float maxWidth) {
        if (text.isEmpty() || Fonts.width(family, size, text) <= maxWidth) {
            return text;
        }
        int end = text.length();
        while (end > 0) {
            end = text.offsetByCodePoints(end, -1);
            String candidate = text.substring(0, end).stripTrailing() + "…";
            if (Fonts.width(family, size, candidate) <= maxWidth) {
                return candidate;
            }
        }
        return "";
    }
}
