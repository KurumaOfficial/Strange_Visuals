package dev.kuruma.api.feature;

/**
 * Module-level keybind registry consumed by the GUI and the HotKeys HUD.
 *
 * <p>Soup stores one bind per module next to its settings. Kuruma keeps that state in a dedicated
 * service so feature implementations do not have to own input state. Bind values are GLFW key codes
 * for keyboard keys and GLFW mouse button codes for {@code 0..7}, matching Soup's
 * {@code key < 8} mouse convention. A bind toggles its feature on press with no screen open; Soup's
 * {@code ModuleSwitcher} likewise only handles toggle mode. Implementations are client-thread
 * confined.</p>
 */
public interface FeatureBindings {
    /** Bind value used when a feature has no module-level key. */
    int UNBOUND = -1;

    /**
     * Returns the stored bind of a feature.
     *
     * @param featureId stable feature identifier
     * @return GLFW key or mouse button code, or {@link #UNBOUND}
     * @throws IllegalArgumentException when the feature is not registered
     */
    int bind(String featureId);

    /**
     * Returns whether a feature may own a module-level bind.
     *
     * @param featureId stable feature identifier
     * @return {@code true} when the feature is bindable
     * @throws IllegalArgumentException when the feature is not registered
     */
    boolean bindable(String featureId);

    /**
     * Stores a module-level bind.
     *
     * @param featureId stable feature identifier
     * @param key       GLFW key or mouse button code, or {@link #UNBOUND} to clear
     * @throws IllegalArgumentException when the feature is unknown, not bindable or the code is
     *                                  outside the supported GLFW range
     */
    void setBind(String featureId, int key);

    /**
     * Clears a module-level bind.
     *
     * @param featureId stable feature identifier
     */
    default void clearBind(String featureId) {
        setBind(featureId, UNBOUND);
    }
}
