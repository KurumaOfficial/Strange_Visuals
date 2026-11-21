package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.HandEffects;
import org.junit.jupiter.api.Test;

class HandsShaderFeatureTest {

    @Test
    void systemControlsFollowTheEffectAndDualSwitch() {
        HandsShaderFeature feature = new HandsShaderFeature();
        @SuppressWarnings("unchecked")
        Setting<HandsShaderFeature.Variant> variant =
            (Setting<HandsShaderFeature.Variant>) feature.setting("variant").orElseThrow();
        @SuppressWarnings("unchecked")
        Setting<HandEffects.SystemEffect> effect =
            (Setting<HandEffects.SystemEffect>) feature.setting("systemeffect").orElseThrow();
        BooleanSetting dual = (BooleanSetting) feature.setting("systemdual").orElseThrow();
        Setting<?> mix = feature.setting("systemmix").orElseThrow();
        Setting<?> color = feature.setting("systemcolor1").orElseThrow();
        Setting<?> blur = feature.setting("systemblur").orElseThrow();
        Setting<?> group = effect.group().orElseThrow();
        assertEquals(HandsShaderFeature.Variant.SOUP, variant.value());
        assertFalse(group.isVisible());

        variant.set(HandsShaderFeature.Variant.SYSTEM);
        assertEquals(HandEffects.SystemEffect.LIQUID_GLASS, effect.value());
        assertTrue(group.isVisible());
        assertTrue(blur.isVisible());
        assertTrue(dual.isVisible());
        assertFalse(mix.isVisible());
        dual.set(true);
        assertTrue(mix.isVisible());
        assertTrue(color.isVisible());

        effect.set(HandEffects.SystemEffect.SOLID);
        assertFalse(dual.isVisible());
        assertFalse(mix.isVisible());
        assertFalse(blur.isVisible());
        assertTrue(color.isVisible());
    }
}
