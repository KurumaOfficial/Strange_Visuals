package dev.kuruma.core.module;

import dev.kuruma.api.client.ClientBranding;
import java.util.List;
import java.util.Objects;

/**
 * Where the composition root finds the modules that contribute to a surface.
 *
 * <p>In the game this reads the entrypoints Fabric collected; a test supplies its own list. The
 * root never learns the class names of the modules, only their mod id and their contract.
 */
public interface ModuleSource {

    /**
     * @param type contract the providers implement
     * @param entrypointKey key the providers are declared under, for example
     *     {@code FeatureProvider.ENTRYPOINT}
     * @return the providers of that key, in load order
     */
    <T> List<Entry<T>> find(Class<T> type, String entrypointKey);

    /** Ids of every Kuruma module that is loaded, the core first. */
    List<String> moduleIds();

    /**
     * The product name the player sees (ADR-0460): the build's {@code product_name}, carried in the core module's
     * metadata. Without it, as in a test, the code name.
     */
    default String productName() {
        return ClientBranding.DEFAULT_NAME;
    }

    /**
     * What the root {@code fabric.mod.json} of the bundle records about the styles of the build (ADR-0366).
     * The default is "no bundle": the modules were found without a root, as in a development run.
     */
    default RootStyles rootStyles() {
        return RootStyles.NOT_BUNDLED;
    }

    /** The style hash of the root metadata; {@code hash} is {@code null} when the bundle carries none. */
    record RootStyles(boolean bundled, String hash) {

        public static final RootStyles NOT_BUNDLED = new RootStyles(false, null);
    }

    /** One module's contribution. The mod id names the jar the provider came from, for logs. */
    record Entry<T>(String modId, T provider) {

        public Entry {
            Objects.requireNonNull(modId, "modId");
            Objects.requireNonNull(provider, "provider");
        }
    }
}
