package dev.kuruma.features.client.handsshader;

/**
 * Hand shader effect selected by a Soup {@code SelectSetting}.
 */
public enum HandShaderMode {
    NONE("None"),
    SOLID("Solid"),
    CHROMA("Chroma"),
    BALATRO("Balatro"),
    SMOKE("Smoke"),
    STRIPES("Stripes"),
    GLOW("Glow"),
    GLASS("Glass"),
    SNOW("Snow");

    private final String displayName;

    HandShaderMode(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the Soup display name.
     *
     * @return English display name
     */
    public String displayName() {
        return displayName;
    }
}
