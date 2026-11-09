package dev.kuruma.features.client.handtweaks;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HandTweaksSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HandTweaksSettings settings = new HandTweaksSettings();

        assertEquals(26, settings.all().size());
        assertFalse(settings.enableSwing());
        assertEquals(SwingType.VANILLA, settings.swingType());
        assertEquals(1.0f, settings.swingSpeed());
        assertEquals(0.56f, settings.customTranslateX());
        assertEquals(-0.32f, settings.customTranslateY());
        assertEquals(-0.72f, settings.customTranslateZ());
        assertEquals(-60.0f, settings.customSwingRotateX());
        assertEquals(0.0f, settings.mainHandX());
        assertEquals(1.0f, settings.mainHandScale());
        assertEquals(0.0f, settings.offHandZ());
        assertEquals(1.0f, settings.offHandScale());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HandTweaksSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "enableswing",
                "swingtype",
                "swingspeed",
                "customtranslatex",
                "customtranslatey",
                "customtranslatez",
                "customrotatex",
                "customrotatey",
                "customrotatez",
                "customswingrotatex",
                "customswingrotatey",
                "customswingrotatez",
                "mainhandx",
                "mainhandy",
                "mainhandz",
                "mainhandpitch",
                "mainhandyaw",
                "mainhandroll",
                "mainhandscale",
                "offhandx",
                "offhandy",
                "offhandz",
                "offhandpitch",
                "offhandyaw",
                "offhandroll",
                "offhandscale"
            ),
            ids
        );
    }

    @Test
    void swingVisibilityFollowsSoup() {
        HandTweaksSettings settings = new HandTweaksSettings();
        Setting<?> enable = setting(settings, "enableswing");
        Setting<?> type = setting(settings, "swingtype");
        Setting<?> customX = setting(settings, "customtranslatex");
        Setting<?> mainX = setting(settings, "mainhandx");

        assertFalse(type.isVisible());
        assertFalse(customX.isVisible());
        assertTrue(mainX.isVisible());

        set(enable, true);
        assertTrue(type.isVisible());
        assertFalse(customX.isVisible());

        set(type, SwingType.CUSTOM);
        assertTrue(customX.isVisible());

        set(enable, false);
        assertFalse(type.isVisible());
        assertFalse(customX.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        HandTweaksSettings settings = new HandTweaksSettings();

        assertEquals(0.5, setting(settings, "swingspeed").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "swingspeed").maximum(), 1.0e-6);
        assertEquals(-2.0, setting(settings, "customtranslatex").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "customtranslatex").maximum(), 1.0e-6);
        assertEquals(-180.0, setting(settings, "customrotatex").minimum(), 1.0e-6);
        assertEquals(180.0, setting(settings, "customrotatex").maximum(), 1.0e-6);
        assertEquals(-1.0, setting(settings, "mainhandx").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "mainhandx").maximum(), 1.0e-6);
        assertEquals(-2.5, setting(settings, "mainhandz").minimum(), 1.0e-6);
        assertEquals(2.5, setting(settings, "mainhandz").maximum(), 1.0e-6);
        assertEquals(0.1, setting(settings, "mainhandscale").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "mainhandscale").maximum(), 1.0e-6);
    }

    private static Setting<?> setting(HandTweaksSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
