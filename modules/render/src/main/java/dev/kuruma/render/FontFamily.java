package dev.kuruma.render;

/**
 * The typefaces the client ships, by TrueType file.
 *
 * <p>All are under the SIL Open Font License (see {@code Docs/THIRD_PARTY_NOTICES.md}), as the
 * reference clients ship them; each style picks the face its reference uses for the same text.
 *
 * <p>SOUP's faces keep SOUP's text model: advances and the ascent rounded to half a unit, no
 * kerning. The Strange faces keep Strange's: exact advances plus the font's pair kerning, as its
 * HarfBuzz shaper places them. The System face keeps System's: exact advances without kerning, as
 * its signed-distance atlas has no pairs.
 */
public enum FontFamily {
    /** Inter Regular. */
    INTER("inter.ttf", true),
    /** Inter Bold: SOUP's default face. */
    INTER_BOLD("inter_bold.ttf", true),
    /** Inter Medium: the face of the Strange Legacy menu. */
    INTER_MEDIUM("inter_medium.ttf", false),
    /** Rubik Medium: the face of the Strange Legacy HUD. */
    RUBIK_MEDIUM("rubik_medium.ttf", false),
    /** Unbounded Medium: the face of the System style. */
    UNBOUNDED_MEDIUM("unbounded_medium.ttf", false, false);

    private final String file;
    private final boolean soupMetrics;
    private final boolean kerned;

    FontFamily(String file, boolean soupMetrics) {
        this(file, soupMetrics, !soupMetrics);
    }

    FontFamily(String file, boolean soupMetrics, boolean kerned) {
        this.file = file;
        this.soupMetrics = soupMetrics;
        this.kerned = kerned;
    }

    /** Whether text in this face follows SOUP's rounded, unkerned metrics. */
    boolean soupMetrics() {
        return soupMetrics;
    }

    /** Whether the face applies the font's pair kerning (from a {@code .kern} table). */
    boolean kerned() {
        return kerned;
    }

    /** Class-path location of the pair-kerning table of a Strange face. */
    String kerningResource() {
        return "/assets/kuruma/fonts/" + file.replace(".ttf", ".kern");
    }

    /** Class-path location of the TrueType file. */
    String resource() {
        return "/assets/kuruma/fonts/" + file;
    }
}
