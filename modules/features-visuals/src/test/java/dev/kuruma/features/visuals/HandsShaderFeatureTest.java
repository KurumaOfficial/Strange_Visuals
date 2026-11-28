package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.HandEffects;
import dev.kuruma.render.HandSilhouettes;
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
    @Test
    void style6ShowsEachControlWithTheLayerItChanges() {
        HandsShaderFeature feature = new HandsShaderFeature();
        @SuppressWarnings("unchecked")
        Setting<HandsShaderFeature.Variant> variant =
            (Setting<HandsShaderFeature.Variant>) feature.setting("variant").orElseThrow();
        BooleanSetting pattern = (BooleanSetting) feature.setting("style6pattern").orElseThrow();
        BooleanSetting outline = (BooleanSetting) feature.setting("style6outline").orElseThrow();
        BooleanSetting trail = (BooleanSetting) feature.setting("style6trail").orElseThrow();
        BooleanSetting clientColor = (BooleanSetting) feature.setting("style6clientcolor").orElseThrow();
        Setting<?> type = feature.setting("style6patterntype").orElseThrow();
        Setting<?> speed = feature.setting("style6speed").orElseThrow();
        Setting<?> opacity = feature.setting("style6opacity").orElseThrow();
        Setting<?> only = feature.setting("style6patternonly").orElseThrow();
        Setting<?> length = feature.setting("style6traillength").orElseThrow();
        Setting<?> density = feature.setting("style6traildensity").orElseThrow();
        Setting<?> color = feature.setting("style6color").orElseThrow();
        Setting<?> group = pattern.group().orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HandsShaderFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertFalse(feature.setting("mode").orElseThrow().isVisible());
        assertFalse(pattern.get());
        assertFalse(outline.get());
        assertFalse(trail.get());
        assertTrue(clientColor.get());
        assertEquals(HandSilhouettes.Pattern.NEBULA, type.value());
        assertEquals(1.0f, speed.value());
        assertEquals(0.5f, opacity.value());
        assertEquals(0.9f, length.value());
        assertEquals(0.8f, density.value());
        assertEquals(0xFFFFFFFF, color.value());
        for (Setting<?> hidden : java.util.List.of(type, speed, opacity, only, length, density, clientColor, color)) {
            assertFalse(hidden.isVisible(), hidden.id());
        }
        pattern.set(true);
        assertTrue(type.isVisible() && speed.isVisible() && opacity.isVisible() && only.isVisible());
        assertTrue(clientColor.isVisible());
        assertFalse(color.isVisible());
        assertFalse(length.isVisible());
        pattern.set(false);
        trail.set(true);
        assertTrue(length.isVisible() && density.isVisible() && clientColor.isVisible());
        assertFalse(speed.isVisible());
        trail.set(false);
        outline.set(true);
        clientColor.set(false);
        assertTrue(color.isVisible());
        assertFalse(opacity.isVisible());
    }
}
