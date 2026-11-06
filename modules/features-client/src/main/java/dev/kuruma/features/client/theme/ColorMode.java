package dev.kuruma.features.client.theme;

/**
 * Number of client colors used by gradients and effects.
 */
public enum ColorMode {
    SOLO,
    DUO,
    TRIPLE,
    QUARTET;

    /**
     * Returns the Soup-compatible display name.
     *
     * @return display name
     */
    public String displayName() {
        return switch (this) {
            case SOLO -> "Solo";
            case DUO -> "Duo";
            case TRIPLE -> "Triple";
            case QUARTET -> "Quartet";
        };
    }
}
