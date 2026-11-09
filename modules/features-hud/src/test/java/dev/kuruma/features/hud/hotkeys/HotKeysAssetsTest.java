package dev.kuruma.features.hud.hotkeys;

import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class HotKeysAssetsTest {
    @Test
    void keysIconIsPackaged() {
        try (InputStream stream = HotKeysAssetsTest.class.getResourceAsStream(
            "/assets/kuruma_features_hud/textures/hud/hotkeys/keys.png"
        )) {
            assertNotNull(stream, "missing hotkeys icon");
        } catch (java.io.IOException exception) {
            throw new AssertionError("cannot read hotkeys icon", exception);
        }
    }
}
