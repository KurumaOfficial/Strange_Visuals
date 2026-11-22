package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class ThemePanelResetTest {

    @Test
    @SuppressWarnings("unchecked")
    void buttonsRestoreOnlyTheirPartOfThePanelTheme() {
        var feature = new ThemeFeature();
        var position = action(feature, "panelresetposition");
        var fill = action(feature, "panelresetfill");
        var border = action(feature, "panelresetborder");
        var glass = action(feature, "panelresetglass");
        var preset = (EnumSetting<ThemeFeature.PanelPreset>) feature.setting("panelpreset").orElseThrow();
        var render = (EnumSetting<ThemeFeature.PanelRender>) feature.setting("panelrender").orElseThrow();
        assertTrue(position.isVisible());
        assertFalse(fill.isVisible());
        assertFalse(border.isVisible());
        assertFalse(glass.isVisible());

        preset.set(ThemeFeature.PanelPreset.CUSTOM);
        assertTrue(fill.isVisible());
        assertTrue(border.isVisible());
        var gradient = new FloatSetting[] {
            number(feature, "panelscalex"), number(feature, "panelscaley"), number(feature, "panelradius"),
            number(feature, "panelcenterx"), number(feature, "panelcentery"), number(feature, "panelnoise")
        };
        var fillColor = color(feature, "panelfill1");
        var transparentBorder = color(feature, "panelborder3");
        var glassBrightness = number(feature, "panelbrightness");
        var fresnel = number(feature, "panelfresnel");
        assertEquals(0.8f, glassBrightness.get());
        for (var value : gradient) {
            value.set(0.5f);
        }
        fillColor.set(0xFFAABBCC);
        transparentBorder.set(0xFFAABBCC);
        glassBrightness.set(1.4f);
        fresnel.set(9.0f);

        position.invoke();
        for (var value : gradient) {
            assertTrue(value.isDefault(), value.id());
        }
        assertEquals(0xFFAABBCC, fillColor.get());
        assertEquals(0xFFAABBCC, transparentBorder.get());

        fill.invoke();
        assertEquals(0xFF2B2E32, fillColor.get());
        assertEquals(0xFFAABBCC, transparentBorder.get());
        border.invoke();
        assertEquals(0x00101010, transparentBorder.get());
        assertEquals(1.4f, glassBrightness.get());

        render.set(ThemeFeature.PanelRender.LIQUID_GLASS);
        assertFalse(position.isVisible());
        assertFalse(fill.isVisible());
        assertFalse(border.isVisible());
        assertTrue(glass.isVisible());
        assertFalse(glass.isPersistent());
        glass.invoke();
        assertEquals(4.5f, fresnel.get());
        assertEquals(0.7f, glassBrightness.get());
        assertEquals(ThemeFeature.PanelPreset.CUSTOM, preset.value());
        assertEquals(ThemeFeature.PanelRender.LIQUID_GLASS, render.value());
    }

    private static ActionSetting action(ThemeFeature feature, String id) {
        return (ActionSetting) feature.setting(id).orElseThrow();
    }

    private static ColorSetting color(ThemeFeature feature, String id) {
        return (ColorSetting) feature.setting(id).orElseThrow();
    }

    private static FloatSetting number(ThemeFeature feature, String id) {
        return (FloatSetting) feature.setting(id).orElseThrow();
    }
}
