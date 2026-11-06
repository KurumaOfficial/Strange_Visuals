package dev.kuruma.api.feature;

import java.util.List;

/**
 * Read-only feature catalog consumed by GUI and HUD themes.
 *
 * <p>The catalog is a live view over the feature runtime. Implementations are client-thread
 * confined.</p>
 */
public interface FeatureCatalog {
    /**
     * Returns an immutable snapshot of registered features.
     *
     * @return feature snapshot
     */
    List<Feature> features();

    /**
     * Returns whether a feature is currently enabled.
     *
     * @param id stable feature identifier
     * @return {@code true} when enabled
     */
    boolean isEnabled(String id);

    /**
     * Enables or disables a feature.
     *
     * @param id      stable feature identifier
     * @param enabled desired state
     * @return {@code true} when the feature is in the requested state after the call
     */
    boolean setEnabled(String id, boolean enabled);
}
