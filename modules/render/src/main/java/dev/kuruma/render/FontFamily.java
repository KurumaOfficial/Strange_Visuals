package dev.kuruma.render;

/**
 * The typefaces the client ships, by TrueType file.
 *
 * <p>All three are Inter (SIL Open Font License; see {@code Docs/THIRD_PARTY_NOTICES.md}), as the
 * reference clients ship it; each style picks the face its reference uses for the same text.
 */
public enum FontFamily {
    /** Inter Regular. */
    INTER("inter.ttf"),
    /** Inter Bold: SOUP's default face. */
    INTER_BOLD("inter_bold.ttf"),
    /** Inter Medium: the face of the Strange Legacy style. */
    INTER_MEDIUM("inter_medium.ttf");

    private final String file;

    FontFamily(String file) {
        this.file = file;
    }

    /** Class-path location of the TrueType file. */
    String resource() {
        return "/assets/kuruma/fonts/" + file;
    }
}
