package dev.kuruma.api.hud;

/**
 * Bridge used by the feature catalog to publish module state changes.
 */
public interface NotificationService {
    /**
     * Publishes a runtime feature toggle.
     *
     * @param featureId stable feature identifier
     * @param enabled   new enabled state
     */
    void onFeatureToggled(String featureId, boolean enabled);
}
