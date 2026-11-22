package dev.kuruma.api.setting;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import java.util.Objects;
import org.lwjgl.glfw.GLFW;

/** A key or mouse button, stored as a GLFW code. */
public final class KeyBindSetting extends AbstractSetting<Integer> implements Setting<Integer> {

    /** The code of a setting with no key assigned. */
    public static final int UNBOUND = GLFW.GLFW_KEY_UNKNOWN;

    private final Integer defaultValue;
    private int value;
    private Integer boxedValue;

    KeyBindSetting(SettingSpec spec, int defaultKey) {
        super(spec);
        requireValid(spec.id(), defaultKey);
        this.defaultValue = defaultKey;
        this.value = defaultKey;
        this.boxedValue = this.defaultValue;
    }

    /**
     * Whether {@code code} is {@link #UNBOUND}, a mouse button ({@code 0..7}) or a GLFW keyboard key.
     * Mouse buttons and keyboard keys do not overlap: the first keyboard code is {@code 32}.
     */
    public static boolean isValidCode(int code) {
        return code == UNBOUND
            || (code >= GLFW.GLFW_MOUSE_BUTTON_1 && code <= GLFW.GLFW_MOUSE_BUTTON_LAST)
            || (code >= GLFW.GLFW_KEY_SPACE && code <= GLFW.GLFW_KEY_LAST);
    }

    public int get() {
        return value;
    }

    public boolean isBound() {
        return value != UNBOUND;
    }

    /** Whether the assigned key or mouse button is currently held in this window. */
    public boolean isDown(Window window) {
        if (!isBound()) {
            return false;
        }
        return value <= GLFW.GLFW_MOUSE_BUTTON_LAST
            ? GLFW.glfwGetMouseButton(window.handle(), value) == GLFW.GLFW_PRESS
            : InputConstants.isKeyDown(window, value);
    }

    /** @throws IllegalArgumentException if {@code code} is not {@linkplain #isValidCode(int) valid} */
    public void set(int code) {
        requireValid(id(), code);
        if (code != this.value) {
            this.value = code;
            this.boxedValue = code;
            notifyListeners(boxedValue);
        }
    }

    @Override
    public Integer value() {
        return boxedValue;
    }

    @Override
    public Integer defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(Integer value) {
        set(Objects.requireNonNull(value, "value").intValue());
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue.intValue();
    }

    private static void requireValid(String id, int code) {
        if (!isValidCode(code)) {
            throw new IllegalArgumentException("Setting '" + id + "': " + code + " is not a key or mouse button code");
        }
    }
}
