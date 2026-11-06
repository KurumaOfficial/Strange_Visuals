package dev.kuruma.render.text;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Lazily built font cache for the Kuruma GUI.
 *
 * <p>Sizes use the Soup convention: {@code 14} means a 7-pixel font. The default family is
 * {@link KurumaFontFamily#INTER_BOLD} to match the default GUI theme.</p>
 */
public final class KurumaFonts {
    /** Soup-compatible default GUI text size. */
    public static final int DEFAULT_SIZE = 14;

    private static final Map<FontKey, KurumaFont> FONTS = new HashMap<>();

    private KurumaFonts() {
    }

    /**
     * Returns the default bold font at the requested size.
     *
     * @param guiSize Soup-compatible size
     * @return font atlas
     */
    public static KurumaFont get(int guiSize) {
        return get(guiSize, KurumaFontFamily.INTER_BOLD);
    }

    /**
     * Returns a font at the requested size and family.
     *
     * @param guiSize Soup-compatible size
     * @param family  font family
     * @return font atlas
     */
    public static KurumaFont get(int guiSize, KurumaFontFamily family) {
        Objects.requireNonNull(family, "family");
        FontKey key = new FontKey(guiSize, family);
        KurumaFont cached = FONTS.get(key);
        if (cached != null) {
            return cached;
        }
        KurumaFont created = new KurumaFont(family, guiSize);
        FONTS.put(key, created);
        return created;
    }

    /**
     * Measures a string with the default bold font.
     *
     * @param text    text to measure
     * @param guiSize Soup-compatible size
     * @return width in GUI pixels
     */
    public static float width(String text, int guiSize) {
        return get(guiSize).width(text);
    }

    /**
     * Measures a string with a specific family.
     *
     * @param text    text to measure
     * @param guiSize Soup-compatible size
     * @param family  font family
     * @return width in GUI pixels
     */
    public static float width(String text, int guiSize, KurumaFontFamily family) {
        return get(guiSize, family).width(text);
    }

    private record FontKey(int guiSize, KurumaFontFamily family) {
    }
}
