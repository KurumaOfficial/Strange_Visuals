package dev.kuruma.api.feature;

import java.util.List;
import java.util.Optional;

/**
 * The registered features and their state. This is the only way to turn a feature on or off or to
 * change its toggle key. Methods taking an id throw {@link IllegalArgumentException} for an id that
 * is not registered; use {@link #find} when absence is expected.
 */
public interface FeatureCatalog {

    /** Every feature in registration order. Read-only. */
    List<Feature> all();

    Optional<Feature> find(String id);

    boolean isEnabled(String id);

    /**
     * Whether the client turned the feature off because its code failed, while the user's choice is
     * still on. {@link #isEnabled} is then {@code false}; what is stored is on, and turning the
     * feature on or off again ends the suspension.
     */
    boolean isSuspended(String id);

    /**
     * Turns a feature on or off.
     *
     * @return whether the feature is in the requested state afterwards; {@code false} when it is
     *     always enabled and was asked to turn off, or when it failed to turn on
     */
    boolean setEnabled(String id, boolean enabled);

    /** @return the state after the toggle */
    boolean toggle(String id);

    /** The toggle key as a GLFW code, or {@code -1} when none is assigned. */
    int bind(String id);

    /** @throws IllegalArgumentException if the code is not a key or mouse button, or the feature is not bindable */
    void setBind(String id, int code);

    void addListener(FeatureListener listener);

    void removeListener(FeatureListener listener);
}
