package dev.kuruma.features.client.keybind;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.MenuService;
import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible KeyBind feature.
 *
 * <p>The always-on module owns the configurable menu key. The key dispatcher calls its listener on
 * every GLFW event; the menu opens only from the world with no screen open.</p>
 */
public final class KeyBindFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "keybind";
    /** GLFW key code of the {@code 0} key. */
    public static final int DEFAULT_MENU_KEY = GLFW.GLFW_KEY_0;

    private final Setting<Integer> openMenu;
    private final KeyInputService keyInput;
    private final MenuService menus;
    private final KeyInputListener listener = this::onKey;

    /**
     * Creates the KeyBind feature.
     *
     * @param keyInput key dispatcher
     * @param menus    menu opener
     */
    public KeyBindFeature(KeyInputService keyInput, MenuService menus) {
        this.openMenu = Settings.keyBind("openmenu", DEFAULT_MENU_KEY);
        this.keyInput = Objects.requireNonNull(keyInput, "keyInput");
        this.menus = Objects.requireNonNull(menus, "menus");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    public boolean isEnabledByDefault() {
        return true;
    }

    @Override
    public boolean showEnable() {
        return false;
    }

    @Override
    public List<Setting<?>> settings() {
        return List.of(openMenu);
    }

    @Override
    public void onRegister() {
        keyInput.addListener(listener);
    }

    private boolean onKey(int key, int action) {
        return handleKey(key, action, Minecraft.getInstance().screen != null);
    }

    boolean handleKey(int key, int action, boolean screenOpen) {
        if (action != GLFW.GLFW_PRESS || key != openMenu.value()) {
            return false;
        }
        if (screenOpen) {
            return false;
        }
        return menus.openMenu();
    }
}
