package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.ClientUserService;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TabListFeatureTest {
    private static final FriendService NO_FRIENDS = playerId -> false;
    private static final ClientUserService NO_CLIENTS = name -> false;

    @Test
    void featureExposesSoupMetadata() {
        TabListFeature feature = feature();

        assertEquals("tablist", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(2, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void enableBindsTheDefaultFriendColor() {
        TabListFeature feature = feature();

        feature.onEnable();
        assertEquals(0xAA2ECC71, TabListColors.color());
        assertEquals(0xFFE91E63, TabListColors.badgeColor());

        feature.onDisable();
        assertEquals(0, TabListColors.color());
    }

    @Test
    void customColorUpdatesTheHolder() {
        TabListFeature feature = feature();
        Setting<?> mode = feature.settings().get(0);
        Setting<?> color = feature.settings().get(1);
        set(mode, TabListColorMode.CUSTOM);
        set(color, 0xFF112233);

        feature.onEnable();
        assertEquals(0xFF112233, TabListColors.color());
        feature.onDisable();
    }

    @Test
    void badgeAssetIsPackaged() {
        try (InputStream stream = TabListFeatureTest.class.getResourceAsStream(
            "/assets/kuruma_features_hud/textures/hud/tablist/badge.png"
        )) {
            assertNotNull(stream, "missing tablist badge asset");
        } catch (java.io.IOException exception) {
            throw new AssertionError("cannot read tablist badge asset", exception);
        }
    }

    private static TabListFeature feature() {
        return new TabListFeature(NO_FRIENDS, NO_CLIENTS, new TestTheme());
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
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
        public void apply(
            ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
