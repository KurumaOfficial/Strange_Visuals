package dev.kuruma.render;

import java.util.function.UnaryOperator;
import net.minecraft.client.Minecraft;

/**
 * Text metrics and glyph atlases of the shipped faces.
 *
 * <p>Sizes are em sizes in GUI units; SOUP's font size {@code n} is size {@code n / 2} here. Widths
 * come from the face metrics alone and never depend on the GUI scale, so layout is stable while
 * glyph images are rasterised for the actual screen: one atlas per face and pixel size, built on
 * first use. Should more than {@value #MAX_ATLASES} accumulate - the GUI scale changed many times -
 * all are released once the frame that used them is drawn, and rebuilt on demand.
 *
 * <p>Measuring may run on any thread; atlases are built and used on the render thread only.
 */
public final class Fonts {

    private static final int MAX_ATLASES = 32;
    private static final int MIN_PIXELS = 4;
    private static final int MAX_PIXELS = 256;

    private static final FontFace[] FACES = new FontFace[FontFamily.values().length];
    private static final GlyphAtlas[][] ATLASES = new GlyphAtlas[FontFamily.values().length][MAX_PIXELS + 1];
    private static int atlasCount;
    private static boolean releasePending;

    private static volatile UnaryOperator<CharSequence> filter = UnaryOperator.identity();

    private Fonts() {
    }

    /**
     * Sets what every plain text passes through before it is measured or drawn, for example to hide
     * a name; it returns its argument when it changes nothing. Installed by the hooks module.
     */
    public static void textFilter(UnaryOperator<CharSequence> textFilter) {
        filter = java.util.Objects.requireNonNull(textFilter, "textFilter");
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
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            width += face.advance(CharacterSet.slot(codePoint), size);
        }
        return width;
    }

    /** Width of styled text; formatting does not change it. */
    public static float width(FontFamily family, float size, net.minecraft.util.FormattedCharSequence text) {
        StringBuilder plain = new StringBuilder();
        text.accept((index, style, codePoint) -> {
            plain.appendCodePoint(codePoint);
            return true;
        });
        return width(family, size, plain);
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
