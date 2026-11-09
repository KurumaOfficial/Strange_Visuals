package dev.kuruma.features.hud.hotkeys;

import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

/**
 * Soup-compatible GLFW key names shared by the HotKeys rows.
 */
final class HotKeysKeyNames {
    private HotKeysKeyNames() {
    }

    static String name(int key) {
        if (key < 0) {
            return "...";
        }
        if (key >= GLFW.GLFW_KEY_A && key <= GLFW.GLFW_KEY_Z) {
            return String.valueOf((char) ('A' + key - GLFW.GLFW_KEY_A));
        }
        if (key >= GLFW.GLFW_KEY_0 && key <= GLFW.GLFW_KEY_9) {
            return String.valueOf((char) ('0' + key - GLFW.GLFW_KEY_0));
        }
        String glfwName = GLFW.glfwGetKeyName(key, 0);
        if (glfwName != null && !glfwName.isBlank()) {
            return glfwName.toUpperCase(Locale.ROOT);
        }
        return InputConstants.Type.KEYSYM.getOrCreate(key).getDisplayName().getString();
    }
}
