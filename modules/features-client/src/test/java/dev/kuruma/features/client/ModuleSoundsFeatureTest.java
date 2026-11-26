package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

final class ModuleSoundsFeatureTest {

    @Test
    void worldEventsHaveIndependentVolumesAcrossInterfaceProfiles() {
        var services = new TestServices();
        var overrides = new FakeOverrides();
        services.put(Overrides.class, overrides);
        var feature = new ModuleSoundsFeature();
        feature.onEnable(services);
        assertNull(overrides.get(OverrideSlots.WORLD_SOUND_VOLUMES));

        toggle(feature, "goathorn", true);
        toggle(feature, "bottlesplash", true);
        toggle(feature, "fireworks", true);
        ((IntSetting) feature.setting("bottlesplashvolume").orElseThrow()).set(25);
        variant(feature).set(ModuleSoundsFeature.Variant.STYLE4);

        var volumes = overrides.get(OverrideSlots.WORLD_SOUND_VOLUMES);
        for (int horn = 0; horn < 8; horn++) {
            assertEquals(0.0f, volumes.multiplier("item.goat_horn.sound." + horn));
        }
        assertEquals(0.5f, volumes.multiplier("entity.firework_rocket.blast_far"));
        assertEquals(0.5f, volumes.multiplier("entity.firework_rocket.launch"));
        assertEquals(0.25f, volumes.multiplier("entity.splash_potion.break"));
        assertEquals(1.0f, volumes.multiplier("entity.experience_bottle.throw"));
        assertEquals(1.0f, volumes.multiplier("entity.experience_orb.pickup"));
        assertEquals(1.0f, volumes.multiplier("entity.player.attack.crit"));
        toggle(feature, "goathorn", false);
        assertEquals(1.0f, overrides.get(OverrideSlots.WORLD_SOUND_VOLUMES).multiplier("item.goat_horn.sound.0"));
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.WORLD_SOUND_VOLUMES));
    }

    @Test
    void style4ProfileUpdatesImmediatelyAndReturnsToTheSavedStandardProfile() {
        var services = new TestServices();
        var overrides = new FakeOverrides();
        services.put(Overrides.class, overrides);
        var feature = new ModuleSoundsFeature();
        feature.onEnable(services);

        assertEquals("function_on", overrides.get(OverrideSlots.TOGGLE_SOUND).on());
        assertNull(overrides.get(OverrideSlots.INTERFACE_SOUNDS));
        var variant = variant(feature);
        variant.set(ModuleSoundsFeature.Variant.STYLE4);
        assertNull(overrides.get(OverrideSlots.TOGGLE_SOUND));
        assertEquals(0.2f, overrides.get(OverrideSlots.INTERFACE_SOUNDS).volume());
        assertEquals(InterfaceEvent.values().length, overrides.get(OverrideSlots.INTERFACE_SOUNDS).events().size());

        cues(feature).toggle(InterfaceEvent.MENU_CLOSE);
        ((FloatSetting) feature.setting("interfacevolume").orElseThrow()).set(35);
        assertFalse(overrides.get(OverrideSlots.INTERFACE_SOUNDS).events().contains(InterfaceEvent.MENU_CLOSE));
        assertEquals(0.35f, overrides.get(OverrideSlots.INTERFACE_SOUNDS).volume());

        ((BooleanSetting) feature.setting("interfaceenabled").orElseThrow()).set(false);
        assertEquals(0, overrides.get(OverrideSlots.INTERFACE_SOUNDS).events().size());
        variant.set(ModuleSoundsFeature.Variant.STANDARD);
        assertNull(overrides.get(OverrideSlots.INTERFACE_SOUNDS));
        assertEquals(0.65f, overrides.get(OverrideSlots.TOGGLE_SOUND).volume());
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.TOGGLE_SOUND));
    }

    @SuppressWarnings("unchecked")
    private static Setting<ModuleSoundsFeature.Variant> variant(ModuleSoundsFeature feature) {
        return (Setting<ModuleSoundsFeature.Variant>) feature.setting("variant").orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static MultiSelectSetting<InterfaceEvent> cues(ModuleSoundsFeature feature) {
        return (MultiSelectSetting<InterfaceEvent>) feature.setting("cues").orElseThrow();
    }

    private static void toggle(ModuleSoundsFeature feature, String id, boolean value) {
        ((BooleanSetting) feature.setting(id).orElseThrow()).set(value);
    }
}
