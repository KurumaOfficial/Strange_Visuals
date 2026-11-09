package dev.kuruma.features.client.totempop;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TotemPopFeatureTest {
    @Test
    void mirrorsSoupDefaults() {
        TotemPopFeature feature = new TotemPopFeature(new TestInput(), null);

        assertEquals("totempop", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(4, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertEquals(0.4f, setting(feature, "size").value());
        assertEquals(0.9f, setting(feature, "alpha").value());
        assertEquals(1.0f, setting(feature, "volume").value());
        assertEquals(80, feature.fakeKey());
    }

    @Test
    void registersItsListener() {
        TestInput input = new TestInput();
        TotemPopFeature feature = new TotemPopFeature(input, null);

        feature.onRegister();

        assertEquals(1, input.listeners.size());
        assertTrue(feature.showEnable());
    }

    private static Setting<?> setting(TotemPopFeature feature, String id) {
        List<Setting<?>> settings = feature.settings();
        return settings.stream()
            .filter(setting -> setting.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    private static final class TestInput implements KeyInputService {
        private final List<KeyInputListener> listeners = new java.util.ArrayList<>();

        @Override
        public void addListener(KeyInputListener listener) {
            listeners.add(listener);
        }

        @Override
        public void removeListener(KeyInputListener listener) {
            listeners.remove(listener);
        }

        @Override
        public boolean dispatch(int key, int action) {
            return false;
        }
    }
}
