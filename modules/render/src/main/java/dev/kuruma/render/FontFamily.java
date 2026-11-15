package dev.kuruma.render;

/**
 * The typefaces the client ships, by TrueType file.
 *
 * <p>The files are SOUP's own (see {@code Docs/THIRD_PARTY_NOTICES.md}); the GUI and HUD styles pick
 * the face SOUP uses for the same text.
 */
public enum FontFamily {
    /** Inter Regular. */
    INTER("inter.ttf"),
    /** Inter Bold: SOUP's default face. */
    INTER_BOLD("inter_bold.ttf");

    private final String file;

    FontFamily(String file) {
        this.file = file;
    }

    /** Class-path location of the TrueType file. */
    String resource() {
        return "/assets/kuruma/fonts/" + file;
    }
}
