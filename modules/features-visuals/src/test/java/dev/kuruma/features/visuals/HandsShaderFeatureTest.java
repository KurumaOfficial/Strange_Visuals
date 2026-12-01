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

    @Test
    void style8HasTheReferencesLooksDefaultsAndRanges() {
        HandsShaderFeature feature = new HandsShaderFeature();
        @SuppressWarnings("unchecked")
        Setting<HandsShaderFeature.Variant> variant =
            (Setting<HandsShaderFeature.Variant>) feature.setting("variant").orElseThrow();
        String[] ids = {"style8outline", "style8trail", "style8color", "style8strength", "style8trailstrength"};
        Setting<?> group = feature.setting("style8outline").orElseThrow().group().orElseThrow();
        for (String id : ids) {
            assertEquals(group, feature.setting(id).orElseThrow().group().orElseThrow(), id);
        }
        assertFalse(group.isVisible());
        variant.set(HandsShaderFeature.Variant.STYLE8);
        assertTrue(group.isVisible());
        assertEquals(java.util.List.of("NONE", "LINE", "GLOW", "AURA", "ENERGY"),
            java.util.Arrays.stream(dev.kuruma.render.Style8HandFx.Outline.values()).map(Enum::name).toList());
        assertEquals(java.util.List.of("NONE", "SOFT", "LONG", "SMOKE"),
            java.util.Arrays.stream(dev.kuruma.render.Style8HandFx.Trail.values()).map(Enum::name).toList());
        assertEquals(dev.kuruma.render.Style8HandFx.Outline.ENERGY, feature.setting("style8outline").orElseThrow().value());
        assertEquals(dev.kuruma.render.Style8HandFx.Trail.SMOKE, feature.setting("style8trail").orElseThrow().value());
        assertEquals(0xFFAFC6FF, (int) (Integer) feature.setting("style8color").orElseThrow().value());
        dev.kuruma.api.setting.FloatSetting strength = (dev.kuruma.api.setting.FloatSetting) feature.setting("style8strength").orElseThrow();
        assertEquals(1.2f, strength.get());
        assertEquals(0.2f, strength.min());
        assertEquals(2.5f, strength.max());
        strength.set(0.2f + 0.05f * 1.4f);
        assertEquals(0.25f, strength.get(), 1e-5f);
        dev.kuruma.api.setting.FloatSetting trail = (dev.kuruma.api.setting.FloatSetting) feature.setting("style8trailstrength").orElseThrow();
        assertEquals(1.2f, trail.get());
        assertEquals(0.2f, trail.min());
        assertEquals(3.0f, trail.max());
        trail.set(0.2f + 0.05f * 1.4f);
        assertEquals(0.25f, trail.get(), 1e-5f);
        variant.set(HandsShaderFeature.Variant.STYLE6);
        assertFalse(group.isVisible());
    }
}
