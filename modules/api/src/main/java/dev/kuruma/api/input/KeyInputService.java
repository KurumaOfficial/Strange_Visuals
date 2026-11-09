package dev.kuruma.api.input;

/**
 * Client key dispatcher bridge.
 */
public interface KeyInputService {
    /**
     * Registers a key listener.
     *
     * @param listener listener to add
     */
    void addListener(KeyInputListener listener);

    /**
     * Removes a key listener.
     *
     * @param listener listener to remove
     */
    void removeListener(KeyInputListener listener);

    /**
     * Dispatches one GLFW key event to all listeners.
     *
     * @param key    GLFW key code
     * @param action GLFW action
     * @return {@code true} when a listener consumed the event
     */
    boolean dispatch(int key, int action);
}
