package dev.kuruma.render;

/**
 * The typefaces the client ships, by TrueType file.
 *
 * <p>Inter and Rubik are under the SIL Open Font License; the Pulse faces come from that client's
 * archive by the owner's decision (see {@code Docs/THIRD_PARTY_NOTICES.md}). Each style picks the
 * face its reference uses for the same text.
 *
 * <p>SOUP's faces keep SOUP's text model: advances and the ascent rounded to half a unit, no
 * kerning. The Strange faces keep Strange's: exact advances plus the font's pair kerning, as its
 * HarfBuzz shaper places them.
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
    /**
     * Pulse's icon face: its glyphs sit in the private use area from U+E900. Its advances are
     * rounded to half a unit as Pulse rounds every glyph it draws.
     */
    PULSE_ICONS("pulse_icons.ttf", true),
    /**
     * SF Pro Display Regular, Pulse Visuals' text face, with Pulse's metrics: advances rounded to
     * half a unit, no kerning (it lays text out glyph by glyph through AWT).
     */
    SF_PRO_REGULAR("sf_pro_display_regular.ttf", true),
    /** SF Pro Display Medium, Pulse's face for names and titles, with the same metrics. */
    SF_PRO_MEDIUM("sf_pro_display_medium.ttf", true);

    private final String file;
    private final boolean soupMetrics;

    FontFamily(String file, boolean soupMetrics) {
        this.file = file;
        this.soupMetrics = soupMetrics;
    }

    /** Whether text in this face follows SOUP's rounded, unkerned metrics. */
    boolean soupMetrics() {
        return soupMetrics;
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
