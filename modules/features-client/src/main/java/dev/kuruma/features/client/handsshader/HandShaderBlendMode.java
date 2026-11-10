package dev.kuruma.features.client.handsshader;

/**
 * Blend operation used by the dual-shader mode.
 *
 * <p>The ordinal matches Soup's integer uniform; the renderer depends on that order.</p>
 */
public enum HandShaderBlendMode {
    MIX("Mix"),
    ADD("Add"),
    MULTIPLY("Multiply"),
    SCREEN("Screen"),
    OVERLAY("Overlay"),
    DIFFERENCE("Difference");

    private final String displayName;

    HandShaderBlendMode(String displayName) {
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
