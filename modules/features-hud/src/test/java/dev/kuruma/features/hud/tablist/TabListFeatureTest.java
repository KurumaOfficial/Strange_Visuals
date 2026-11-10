package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TabListFeatureTest {
    private static final FriendService NO_FRIENDS = playerId -> false;

    @Test
    void featureExposesSoupMetadata() {
        TabListFeature feature = new TabListFeature(NO_FRIENDS);

        assertEquals("tablist", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(2, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void enableBindsTheDefaultFriendColor() {
        TabListFeature feature = new TabListFeature(NO_FRIENDS);

        feature.onEnable();
        assertEquals(0xAA2ECC71, TabListColors.color());

        feature.onDisable();
        assertEquals(0, TabListColors.color());
    }

    @Test
    void customColorUpdatesTheHolder() {
        TabListFeature feature = new TabListFeature(NO_FRIENDS);
        Setting<?> mode = feature.settings().get(0);
        Setting<?> color = feature.settings().get(1);
        set(mode, TabListColorMode.CUSTOM);
        set(color, 0xFF112233);

        feature.onEnable();
        assertEquals(0xFF112233, TabListColors.color());
        feature.onDisable();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
