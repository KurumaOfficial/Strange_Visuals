package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.KeyBindSetting;
import org.lwjgl.glfw.GLFW;

/**
 * The key that opens the client menu.
 *
 * <p>It is a feature and not a constant so that the key is rebindable in the client's own interface
 * and stored with the rest of the settings. That it is a feature is the only oddity: it has no
 * on/off switch, because a client whose menu key can be switched off cannot be configured again, and
 * it cannot be bound to another key, because the key it carries is the binding.
 *
 * <p>What the press does belongs to the runtime ({@code ClientInput}), not to this class: a feature
 * is data and lifecycle, never input handling.
 */
public final class KeyBindFeature extends Feature {

    /** Stable id; it is also the config key. */
    public static final String ID = "keybind";

    /** Default of {@code openmenu}: GLFW_KEY_0. */
    public static final int DEFAULT_MENU_KEY = GLFW.GLFW_KEY_0;

    private final KeyBindSetting openMenu = settings().keyBind("openmenu", DEFAULT_MENU_KEY);

    public KeyBindFeature() {
        super(ID, FeatureCategory.CLIENT);
    }

    /** The key that opens the menu, as a GLFW code. */
    public KeyBindSetting openMenu() {
        return openMenu;
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean bindable() {
        return false;
    }
}
