package dev.kuruma.core.module;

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

    /** One module's contribution. The mod id names the jar the provider came from, for logs. */
    /** Ids of every Kuruma module that is loaded, the core first. */
    List<String> moduleIds();

    record Entry<T>(String modId, T provider) {

        public Entry {
            Objects.requireNonNull(modId, "modId");
            Objects.requireNonNull(provider, "provider");
        }
    }
}
