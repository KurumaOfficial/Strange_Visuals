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
    void style4ControlsFollowTheEffectAndDualSwitch() {
        HandsShaderFeature feature = new HandsShaderFeature();
        @SuppressWarnings("unchecked")
        Setting<HandsShaderFeature.Variant> variant =
            (Setting<HandsShaderFeature.Variant>) feature.setting("variant").orElseThrow();
        @SuppressWarnings("unchecked")
        Setting<HandEffects.Style4Effect> effect =
            (Setting<HandEffects.Style4Effect>) feature.setting("style4effect").orElseThrow();
        BooleanSetting dual = (BooleanSetting) feature.setting("style4dual").orElseThrow();
        Setting<?> mix = feature.setting("style4mix").orElseThrow();
        Setting<?> color = feature.setting("style4color1").orElseThrow();
        Setting<?> blur = feature.setting("style4blur").orElseThrow();
        Setting<?> group = effect.group().orElseThrow();
        assertEquals(HandsShaderFeature.Variant.STYLE1, variant.value());
        assertFalse(group.isVisible());

        variant.set(HandsShaderFeature.Variant.STYLE4);
        assertEquals(HandEffects.Style4Effect.LIQUID_GLASS, effect.value());
        assertTrue(group.isVisible());
        assertTrue(blur.isVisible());
        assertTrue(dual.isVisible());
        assertFalse(mix.isVisible());
        dual.set(true);
        assertTrue(mix.isVisible());
        assertTrue(color.isVisible());

        effect.set(HandEffects.Style4Effect.SOLID);
        assertFalse(dual.isVisible());
        assertFalse(mix.isVisible());
        assertFalse(blur.isVisible());
        assertTrue(color.isVisible());
    }
}
