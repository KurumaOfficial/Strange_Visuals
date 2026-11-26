package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import java.util.EnumSet;
import org.junit.jupiter.api.Test;

final class NoRenderStyle7Test {

    @Test
    @SuppressWarnings("unchecked")
    void seventhStylesTenSwitchesStartOffAndMapToTheirEffects() {
        NoRenderFeature feature = new NoRenderFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        ((EnumSetting<NoRenderFeature.Variant>) feature.setting("variant").orElseThrow()).set(NoRenderFeature.Variant.STYLE7);
        HiddenOverlays none = overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        assertTrue(none.effects().isEmpty());
        assertFalse(none.hurtTilt());
        assertFalse(overrides.get(OverrideSlots.FIRE_OVERLAY).hidden());
        String[] ids = {"style7hurtcam", "style7handsway", "style7fire", "style7effects", "style7vignette", "style7glow",
            "style7mobs", "style7blackhearts", "style7totem", "style7bossbar"};
        for (String id : ids) {
            BooleanSetting setting = (BooleanSetting) feature.setting(id).orElseThrow();
            assertFalse(setting.defaultValue());
            setting.set(true);
        }
        HiddenOverlays all = overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        assertTrue(all.hurtTilt());
        assertEquals(EnumSet.of(OverlayEffect.HAND_SWAY, OverlayEffect.STATUS_EFFECTS, OverlayEffect.VIGNETTE,
            OverlayEffect.ENTITY_GLOW, OverlayEffect.MOBS, OverlayEffect.WITHER_HEARTS, OverlayEffect.TOTEM_ACTIVATION,
            OverlayEffect.BOSS_BARS), all.effects());
        FireValue fire = overrides.get(OverrideSlots.FIRE_OVERLAY);
        assertTrue(fire.hidden());
        feature.onDisable(services);
    }
}
