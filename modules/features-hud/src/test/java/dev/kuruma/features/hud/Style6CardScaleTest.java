package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class Style6CardScaleTest {

    @Test
    void eachExistingFeatureOwnsItsOwnScaleWithTheExpectedDefaultsAndRange() {
        var hotkeys = new HotKeysFeature(null);
        var cooldowns = new CooldownsFeature(null);
        var potions = new PotionsFeature(null);
        assertEquals(1.0f, hotkeys.style6Scale());
        assertEquals(1.0f, cooldowns.style6Scale());
        assertEquals(1.0f, potions.style6Scale());

        scale(hotkeys).set(1.64f);
        scale(cooldowns).set(2.2f);
        scale(potions).set(0.6f);
        assertEquals(1.6f, hotkeys.style6Scale());
        assertEquals(2.0f, cooldowns.style6Scale());
        assertEquals(0.8f, potions.style6Scale());
    }

    private static FloatSetting scale(Feature feature) {
        var setting = (FloatSetting) feature.setting("style6scale").orElseThrow();
        assertFalse(setting.isVisible());
        return setting;
    }
}
