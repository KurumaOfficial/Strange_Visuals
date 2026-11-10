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
     * Dispatches one input event to all listeners.
     *
     * <p>Keyboard events use GLFW key codes and mouse events use GLFW mouse button codes
     * {@code 0..7}, matching Soup's shared key/mouse bind space.</p>
     *
     * @param key    GLFW key or mouse button code
     * @param action GLFW action
     * @return {@code true} when a listener consumed the event
     */
    boolean dispatch(int key, int action);
}
