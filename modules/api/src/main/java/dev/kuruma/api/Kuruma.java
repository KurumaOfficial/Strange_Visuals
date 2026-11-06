package dev.kuruma.api;

import net.minecraft.resources.Identifier;

/**
 * Shared Kuruma identity helpers.
 */
public final class Kuruma {
    /** Root mod id and resource namespace. */
    public static final String MOD_ID = "kuruma";

    private Kuruma() {
    }

    /**
     * Creates an identifier in the {@code kuruma} namespace.
     *
     * @param path resource path
     * @return namespaced identifier
     */
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
