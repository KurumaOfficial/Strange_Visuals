package dev.kuruma.api.client;

/**
 * Raw keyboard input, as {@code hooks} receives it from vanilla.
 *
 * <p>The hook forwards only presses that arrive with no screen open; everything that decides what a
 * key means - the menu key, the toggle key of a feature - belongs to the runtime, which is the only
 * place that knows the settings.
 */
public interface ClientInput {

    /**
     * A key or mouse button was pressed while no screen was open.
     *
     * @param code GLFW code of the key, as stored by {@code KeyBindSetting}
     * @return whether the runtime acted on the press; when {@code false} vanilla handles the key as
     *     if the mod were not installed
     */
    boolean pressed(int code);
}
