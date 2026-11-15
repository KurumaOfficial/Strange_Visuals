package dev.kuruma.api.feature;

/** Observer of user-visible feature state. Not notified while the client starts or shuts down. */
public interface FeatureListener {

    default void onEnabledChanged(Feature feature, boolean enabled) {
    }

    default void onBindChanged(Feature feature, int code) {
    }
}
