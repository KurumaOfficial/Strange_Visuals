package dev.kuruma.api.input;

/**
 * Client key listener used by menu and fake-input features.
 */
@FunctionalInterface
public interface KeyInputListener {
    /**
     * Handles one GLFW key event.
     *
     * @param key    GLFW key code
     * @param action GLFW action ({@code 0} release, {@code 1} press, {@code 2} repeat)
     * @return {@code true} when the event was consumed
     */
    boolean onKey(int key, int action);
}
