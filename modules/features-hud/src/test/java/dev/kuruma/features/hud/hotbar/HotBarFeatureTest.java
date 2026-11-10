package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotBarFeatureTest {
    @Test
    void enableSuppressesVanillaLayersAndDisableRestoresThem() {
        TestHud hud = new TestHud();
        TestVanillaHud vanillaHud = new TestVanillaHud();
        HotBarFeature feature = new HotBarFeature(hud, vanillaHud, new TestTheme());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertTrue(vanillaHud.hidden.contains(VanillaHudElement.HOTBAR));
        assertTrue(vanillaHud.hidden.contains(VanillaHudElement.EXPERIENCE_LEVEL));
        assertTrue(vanillaHud.hidden.contains(VanillaHudElement.SELECTED_ITEM_NAME));
        assertTrue(vanillaHud.hidden.contains(VanillaHudElement.OVERLAY_MESSAGE));
        assertFalse(vanillaHud.hidden.contains(VanillaHudElement.STATUS_BARS));

        set(feature.settings().get(0), HotBarStatusMode.BARS);
        assertTrue(vanillaHud.hidden.contains(VanillaHudElement.STATUS_BARS));

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
        assertTrue(vanillaHud.hidden.isEmpty());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private static final class TestHud implements HudRenderService {
        private final List<HudElement> elements = new ArrayList<>();

        @Override
        public void register(HudElement element) {
            elements.add(element);
        }

        @Override
        public void unregister(String id) {
            elements.removeIf(element -> element.id().equals(id));
        }

        @Override
        public List<HudElement> elements() {
            return List.copyOf(elements);
        }
    }

    private static final class TestVanillaHud implements VanillaHudService {
        private final Set<VanillaHudElement> hidden = EnumSet.noneOf(VanillaHudElement.class);

        @Override
        public void setHidden(VanillaHudElement element, boolean hidden) {
            if (hidden) {
                this.hidden.add(element);
            } else {
                this.hidden.remove(element);
            }
        }

        @Override
        public boolean isHidden(VanillaHudElement element) {
            return hidden.contains(element);
        }
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        }
    }
}
