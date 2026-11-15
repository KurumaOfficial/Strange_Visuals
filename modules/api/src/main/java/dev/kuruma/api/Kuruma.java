package dev.kuruma.api;

import net.minecraft.resources.Identifier;

/**
 * Shared Kuruma identity helpers.
 *
 * <p>Every resource shipped by a Kuruma module lives in the {@value #MOD_ID} namespace. Keeping the
 * namespace in one place prevents a module from accidentally creating a second, silently broken
 * resource root.</p>
 */
public final class Kuruma {
    /** Root mod id and resource namespace. */
    public static final String MOD_ID = "kuruma";

    private Kuruma() {
    }

    /**
     * Creates an identifier in the {@value #MOD_ID} namespace.
     *
     * @param path resource path
     * @return namespaced identifier
     */
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
