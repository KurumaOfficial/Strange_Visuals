package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

/** The lava switch of NoFluid (ADR-0401): off at first, the fog effect appears with it and goes with it. */
final class NoRenderLavaFogTest {

    @Test
    void lavaFogIsHiddenOnlyWhileItsSwitchIsOn() {
        NoRenderFeature feature = new NoRenderFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        BooleanSetting lava = (BooleanSetting) feature.setting("lavafog").orElseThrow();
        assertFalse(lava.defaultValue());
        assertFalse(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.LAVA_FOG));
        lava.set(true);
        assertTrue(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.LAVA_FOG));
        assertFalse(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.WATER_OVERLAY));
        lava.set(false);
        assertFalse(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.LAVA_FOG));
        feature.onDisable(services);
    }
}
