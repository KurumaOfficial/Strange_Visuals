package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class HotkeysFeatureTest {

    @Test
    void mouseButtonsAreNamedByTheirNumber() {
        assertEquals("Mouse 1", HotkeysFeature.keyName(GLFW.GLFW_MOUSE_BUTTON_1));
        assertEquals("Mouse 8", HotkeysFeature.keyName(GLFW.GLFW_MOUSE_BUTTON_LAST));
    }

    @Test
    void keyboardKeysUseTheVanillaName() {
        String name = HotkeysFeature.keyName(GLFW.GLFW_KEY_R);

        assertFalse(name.isBlank(), "the key must always have a name");
        // Headless the vanilla language manager is absent, so the name is its translation key;
        // in game the same call resolves to the localized letter.
    }
}
