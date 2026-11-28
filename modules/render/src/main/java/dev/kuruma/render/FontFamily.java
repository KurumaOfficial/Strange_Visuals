package dev.kuruma.render;

/**
 * The typefaces the client ships, by TrueType file.
 *
 * <p>Inter and Rubik are under the SIL Open Font License; the style 6 faces come from that client's
 * archive by the owner's decision (see {@code Docs/THIRD_PARTY_NOTICES.md}). Each style picks the
 * face its reference uses for the same text.
 *
 * <p>Style 1's faces keep style 1's text model: advances and the ascent rounded to half a unit, no
 * kerning. The style 2 faces keep style 2's: exact advances plus the font's pair kerning, as its
 * HarfBuzz shaper places them.
 */
public enum FontFamily {
    /** Inter Regular. */
    INTER("inter.ttf", true),
    /** Inter Bold: style 1's default face. */
    INTER_BOLD("inter_bold.ttf", true),
    /** Inter Medium: the face of the style 2 menu. */
    INTER_MEDIUM("inter_medium.ttf", false),
    /** Rubik Medium: the face of the style 2 HUD. */
    RUBIK_MEDIUM("rubik_medium.ttf", false),
    /**
     * Style 6's icon face: its glyphs sit in the private use area from U+E900. Its advances are
     * rounded to half a unit as style 6 rounds every glyph it draws.
     */
    STYLE6_ICONS("style6_icons.ttf", true),
    /**
     * Style 6's 2.0 icon face: outline glyphs named by meaning in U+E000-U+E0B7 (search, key, trash,
     * location, users, ...), one em high with no descent. Rounded like the other style 6 faces.
     */
    STYLE6_GUI_ICONS("style6_gui_icons.ttf", true),
    /**
     * SF Pro Display Regular, style 6's text face, with style 6's metrics: advances rounded to
     * half a unit, no kerning (it lays text out glyph by glyph through AWT).
     */
    SF_PRO_REGULAR("sf_pro_display_regular.ttf", true),
    /** SF Pro Display Medium, style 6's face for names and titles, with the same metrics. */
    SF_PRO_MEDIUM("sf_pro_display_medium.ttf", true),
    /**
     * Liberation Sans Regular (SIL OFL 1.1), style 9's face: metric-compatible with the Arial its
     * reference sets by default, which cannot be shipped. Style 9 lays text out glyph by glyph
     * through AWT, so its metrics are style 1's: advances rounded to half a unit, no kerning.
     */
    STYLE9_SANS("style9_sans.ttf", true);

    private final String file;
    private final boolean style1Metrics;

    FontFamily(String file, boolean style1Metrics) {
        this.file = file;
        this.style1Metrics = style1Metrics;
    }

    /** Whether text in this face follows style 1's rounded, unkerned metrics. */
    boolean style1Metrics() {
        return style1Metrics;
    }

    /** Class-path location of the pair-kerning table of a style 2 face. */
    String kerningResource() {
        return "/assets/kuruma/fonts/" + file.replace(".ttf", ".kern");
    }

    /** Class-path location of the TrueType file. */
    String resource() {
        return "/assets/kuruma/fonts/" + file;
    }
}
