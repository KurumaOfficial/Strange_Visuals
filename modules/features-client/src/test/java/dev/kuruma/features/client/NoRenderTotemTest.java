package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.Setting;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class NoRenderTotemTest {

    @Test
    void leavesTheCurrentDefaultsAndSystemsEffectsInPlace() {
        NoRenderFeature feature = new NoRenderFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        BooleanSetting totem = (BooleanSetting) feature.setting("hidetotemanimation").orElseThrow();

        feature.onEnable(services);
        HiddenOverlays custom = overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        assertFalse(totem.defaultValue());
        assertTrue(custom.effects().isEmpty());
        totem.set(true);
        assertEquals(Set.of(OverlayEffect.TOTEM_ACTIVATION), overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects());

        selectSystem(feature);
        HiddenOverlays system = overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        assertTrue(system.effects().contains(OverlayEffect.TOTEM_ACTIVATION));
        assertTrue(system.effects().contains(OverlayEffect.BOSS_BARS));
        totem.set(false);
        assertFalse(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.TOTEM_ACTIVATION));
        assertTrue(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.BOSS_BARS));

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.HIDDEN_OVERLAYS));
    }

    @Test
    void linkensParticleArmourAndBackgroundSwitchesStartOffAndActInBothVariants() {
        NoRenderFeature feature = new NoRenderFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        for (String id : new String[] {"particles", "armor", "containerbackground"}) {
            assertFalse(((BooleanSetting) feature.setting(id).orElseThrow()).defaultValue());
            ((BooleanSetting) feature.setting(id).orElseThrow()).set(true);
        }
        Set<OverlayEffect> linken = Set.of(OverlayEffect.PARTICLES, OverlayEffect.ARMOR, OverlayEffect.CONTAINER_BACKGROUND);
        assertEquals(linken, overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects());

        selectSystem(feature);
        assertTrue(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().containsAll(linken));
        ((BooleanSetting) feature.setting("armor").orElseThrow()).set(false);
        assertFalse(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.ARMOR));
        feature.onDisable(services);
    }

    @SuppressWarnings("unchecked")
    private static void selectSystem(NoRenderFeature feature) {
        Setting<NoRenderFeature.Variant> variant = (Setting<NoRenderFeature.Variant>) feature.setting("variant").orElseThrow();
        variant.set(NoRenderFeature.Variant.SYSTEM);
    }
}
