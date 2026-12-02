package dev.kuruma.render;

import java.util.function.UnaryOperator;
import net.minecraft.client.Minecraft;

/**
 * Text metrics and glyph atlases of the shipped faces.
 *
 * <p>Sizes are em sizes in GUI units; style 1's font size {@code n} is size {@code n / 2} here. Widths
 * come from the face metrics alone and never depend on the GUI scale, so layout is stable while
 * glyph images are rasterised for the actual screen: one atlas per face and pixel size, built on
 * first use. Should more than {@value #MAX_ATLASES} accumulate - the GUI scale changed many times -
 * all are released once the frame that used them is drawn, and rebuilt on demand.
 *
 * <p>Measuring may run on any thread; atlases are built and used on the render thread only.
 */
public final class Fonts {

    /** Scales a label down to fit its available space without changing its text. */
    public static float fitSize(float size, float measuredWidth, float availableWidth) {
        return measuredWidth > availableWidth ? size * availableWidth / measuredWidth : size;
    }

    /** The plain text of a styled one while it is measured; reused, render thread only. */
    private static final StringBuilder PLAIN = new StringBuilder();

    private static final int MAX_ATLASES = 32;
    private static final int MIN_PIXELS = 4;
    private static final int MAX_PIXELS = 256;

    private static final FontFace[] FACES = new FontFace[FontFamily.values().length];
    private static final GlyphAtlas[][] ATLASES = new GlyphAtlas[FontFamily.values().length][MAX_PIXELS + 1];
    private static int atlasCount;
    private static boolean releasePending;

    private static volatile UnaryOperator<CharSequence> filter = UnaryOperator.identity();
    private static volatile java.util.function.Supplier<Object> filterState = () -> null;

    private Fonts() {
    }

    /**
     * Sets what every plain text passes through before it is measured or drawn, for example to hide
     * a name; it returns its argument when it changes nothing. Installed by the hooks module.
     */
    public static void textFilter(UnaryOperator<CharSequence> textFilter) {
        filter = java.util.Objects.requireNonNull(textFilter, "textFilter");
    }

    /**
     * Sets what tells that the filter's answers may have changed: an object whose identity changes with the filter's
     * settings. Measured widths that are kept between frames ({@link dev.kuruma.render.hud.WidestText}) are kept for one state only.
     */
    public static void textFilterState(java.util.function.Supplier<Object> state) {
        filterState = java.util.Objects.requireNonNull(state, "state");
    }

    /** The filter's state now; see {@link #textFilterState}. */
    public static Object filterState() {
        return filterState.get();
    }

    /** {@code text} as the installed filter shows it. */
    static CharSequence filtered(CharSequence text) {
        return filter.apply(text);
    }

    /** Width of {@code text} in GUI units. */
    public static float width(FontFamily family, float size, CharSequence text) {
        text = filtered(text);
        FontFace face = face(family);
        float width = 0.0f;
        int previous = -1;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            width += face.kerning(previous, codePoint, size) + face.advance(CharacterSet.slot(codePoint), size);
            previous = codePoint;
        }
        return width;
    }

    /**
     * Width of the ink of {@code text} in GUI units: from the left edge of the first glyph image to
     * the right edge of the last, as rasterised at the current GUI scale. This is how the style 2
     * Legacy HUD measures text. Render thread only.
     */
    public static float inkWidth(FontFamily family, float size, CharSequence text) {
        text = filtered(text);
        if (text.isEmpty()) {
            return 0.0f;
        }
        FontFace face = face(family);
        GlyphAtlas atlas = atlas(family, size);
        float[] glyphs = atlas.glyphs();
        float toGui = size / atlas.pixelSize();
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        float pen = 0.0f;
        int previous = -1;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            pen += face.kerning(previous, codePoint, size);
            int slot = CharacterSet.slot(codePoint);
            int offset = GlyphAtlas.offset(slot);
            min = Math.min(min, pen + glyphs[offset] * toGui);
            max = Math.max(max, pen + glyphs[offset + 2] * toGui);
            pen += face.advance(slot, size);
            previous = codePoint;
        }
        return max > min ? max - min : 0.0f;
    }

    /** Whether {@code family} draws every character of {@code text} itself (none falls back). */
    public static boolean covers(FontFamily family, CharSequence text) {
        FontFace face = face(family);
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            if (!face.covers(codePoint)) {
                return false;
            }
        }
        return true;
    }

    /** Width of styled text; formatting does not change it. */
    public static float width(FontFamily family, float size, net.minecraft.util.FormattedCharSequence text) {
        StringBuilder plain = PLAIN;
        plain.setLength(0);
        text.accept((index, style, codePoint) -> {
            plain.appendCodePoint(codePoint);
            return true;
        });
        return width(family, size, plain);
    }

    /**
     * Where the ink of {@code codePoint} starts below the top of its line, in GUI units, as
     * rasterised at the current GUI scale; with {@link #inkHeight} it centres a glyph such as a digit
     * on a point, as style 6 centres its numbers. Render thread only.
     */
    public static float inkTop(FontFamily family, float size, int codePoint) {
        GlyphAtlas atlas = atlas(family, size);
        return face(family).ascent(size) + atlas.glyphs()[GlyphAtlas.offset(CharacterSet.slot(codePoint)) + 1]
            * (size / atlas.pixelSize());
    }

    /** Height of the ink of {@code codePoint} in GUI units, as rasterised at the current GUI scale. */
    public static float inkHeight(FontFamily family, float size, int codePoint) {
        GlyphAtlas atlas = atlas(family, size);
        int offset = GlyphAtlas.offset(CharacterSet.slot(codePoint));
        float[] glyphs = atlas.glyphs();
        return (glyphs[offset + 3] - glyphs[offset + 1]) * (size / atlas.pixelSize());
    }

    /** Height of one line of text in GUI units. */
    public static float lineHeight(FontFamily family, float size) {
        return face(family).lineHeight(size);
    }

    /** Distance from the top of a line to its baseline in GUI units. */
    public static float ascent(FontFamily family, float size) {
        return face(family).ascent(size);
    }

    static synchronized FontFace face(FontFamily family) {
        FontFace face = FACES[family.ordinal()];
        if (face == null) {
            face = FontFace.load(family);
            FACES[family.ordinal()] = face;
        }
        return face;
    }

    /** The atlas that draws {@code size} sharply at the current GUI scale. Render thread only. */
    static GlyphAtlas atlas(FontFamily family, float size) {
        double scale = Minecraft.getInstance().getWindow().getGuiScale();
        int pixels = (int) Math.max(MIN_PIXELS, Math.min(MAX_PIXELS, Math.round(size * scale)));
        GlyphAtlas[] sizes = ATLASES[family.ordinal()];
        GlyphAtlas atlas = sizes[pixels];
        if (atlas == null) {
            if (atlasCount >= MAX_ATLASES) {
                releasePending = true;
            }
            atlas = GlyphAtlas.build(face(family), pixels);
            sizes[pixels] = atlas;
            atlasCount++;
        }
        return atlas;
    }

    /**
     * Releases the atlases if too many piled up. Called by the render module after a GUI frame was
     * drawn, when no submitted glyph refers to an atlas any more. Render thread only.
     */
    static void frameFinished() {
        if (!releasePending) {
            return;
        }
        releasePending = false;
        for (GlyphAtlas[] sizes : ATLASES) {
            for (int pixels = 0; pixels < sizes.length; pixels++) {
                if (sizes[pixels] != null) {
                    sizes[pixels].close();
                    sizes[pixels] = null;
                }
            }
        }
        atlasCount = 0;
    }
}
