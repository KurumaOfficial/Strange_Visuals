package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.setting.EnumSetting;
import java.util.EnumSet;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The sixth style's Render Tweaks against the reference's choices and defaults. */
final class RenderTweaksStyle6Test {

    @Test
    @SuppressWarnings("unchecked")
    void theDefaultTweaksHideWhatTheReferenceHides() {
        NoRenderFeature feature = new NoRenderFeature();
        var variant = (EnumSetting<NoRenderFeature.Variant>) feature.setting("variant").orElseThrow();
        var tweaks = feature.setting("style6tweaks").orElseThrow();
        assertFalse(tweaks.isVisible());
        variant.set(NoRenderFeature.Variant.STYLE6);
        assertTrue(tweaks.isVisible());
        assertFalse(feature.setting("style4").orElseThrow().isVisible());
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(dev.kuruma.api.client.Overrides.class, overrides);
        feature.onEnable(services);
        var hidden = overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        assertEquals(EnumSet.of(OverlayEffect.WEATHER, OverlayEffect.TOTEM_ACTIVATION, OverlayEffect.WITHER_HEARTS,
            OverlayEffect.UNDERWATER_PARTICLES, OverlayEffect.PLAYER_GLOW), EnumSet.copyOf(hidden.effects()));
        assertTrue(hidden.hurtTilt());
        assertFalse(hidden.scoreboard());
        assertTrue(overrides.get(OverrideSlots.FIRE_OVERLAY).hidden());
        assertEquals(EnumSet.of(OverlayEffect.SCOREBOARD, OverlayEffect.BOSS_BARS),
            NoRenderFeature.style6Effects(EnumSet.of(NoRenderFeature.Tweak.SCOREBOARD, NoRenderFeature.Tweak.BOSS_BAR),
                EnumSet.noneOf(OverlayEffect.class)));
        assertEquals(EnumSet.of(OverlayEffect.STATUS_EFFECTS),
            NoRenderFeature.style6Effects(EnumSet.of(NoRenderFeature.Tweak.STATUS_EFFECTS), EnumSet.noneOf(OverlayEffect.class)));
        assertEquals(10, List.of(NoRenderFeature.Tweak.values()).size());
    }
}
