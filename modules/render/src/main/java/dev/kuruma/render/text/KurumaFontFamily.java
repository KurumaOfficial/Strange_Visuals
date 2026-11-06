package dev.kuruma.render.text;

/**
 * Font families bundled with Kuruma.
 *
 * <p>The enum names are part of the render module only. Feature code selects a family through
 * {@link KurumaFonts} and never touches raw asset paths.</p>
 */
public enum KurumaFontFamily {
    /** Inter regular. */
    INTER("inter"),
    /** Inter semibold, used by the default GUI theme. */
    INTER_BOLD("inter_bold");

    private final String assetName;

    KurumaFontFamily(String assetName) {
        this.assetName = assetName;
    }

    String assetName() {
        return assetName;
    }
}
