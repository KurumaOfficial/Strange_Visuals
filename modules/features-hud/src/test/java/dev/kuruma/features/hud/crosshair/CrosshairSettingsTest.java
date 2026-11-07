package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CrosshairSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        CrosshairSettings settings = new CrosshairSettings();

        assertEquals(31, settings.all().size());
        assertEquals(CrosshairStyle.CROSS, settings.style());
        assertEquals(CrosshairAnimation.EASE_OUT, settings.animationType());
        assertEquals(4.0f, settings.width());
        assertEquals(1.0f, settings.height());
        assertEquals(0.0f, settings.indent());
        assertEquals(10.0f, settings.attackIndent());
        assertEquals(CrosshairColorMode.SYNC, settings.colorMode());
        assertEquals(0xFFFF0000, settings.targetColor());
        assertFalse(settings.dynamic());
        assertFalse(settings.invertColor());
        assertEquals(0.5f, settings.fillMaxAlpha());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new CrosshairSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "style", "animationtype", "width", "height", "blobsize", "blobthickness",
                "outlinethickness", "ringsize", "ringthickness", "ringroundness", "attackindent",
                "indent", "dynamic", "dynamicinvert", "dynamicrange", "dynamicspeed",
                "dynamicbackspeed", "invertcolor", "colormode", "targetcolor", "colorcount",
                "gradientcolors", "coloranimation", "attacksizemultiplier",
                "entitywidthmultiplier", "entityheightmultiplier", "hitstretchmultiplier",
                "coloranimationspeed", "hitanimationspeed", "enablefill", "fillmaxalpha"
            ),
            ids
        );
    }

    @Test
    void styleVisibilityFollowsSoupGroups() {
        CrosshairSettings settings = new CrosshairSettings();
        Setting<?> style = settings.all().get(0);
        Setting<?> width = settings.all().get(2);
        Setting<?> blobSize = settings.all().get(4);
        Setting<?> ringSize = settings.all().get(7);
        Setting<?> fillAlpha = settings.all().get(30);

        assertTrue(width.isVisible());
        assertFalse(blobSize.isVisible());
        assertFalse(ringSize.isVisible());
        assertFalse(fillAlpha.isVisible());

        set(style, CrosshairStyle.BLOB);
        assertFalse(width.isVisible());
        assertTrue(blobSize.isVisible());
        assertTrue(fillAlpha.isVisible());
        assertFalse(ringSize.isVisible());

        set(style, CrosshairStyle.RING);
        assertFalse(blobSize.isVisible());
        assertTrue(ringSize.isVisible());
    }

    @Test
    void customColorsOnlyVisibleForCustomMode() {
        CrosshairSettings settings = new CrosshairSettings();
        Setting<?> colorMode = settings.all().get(18);
        Setting<?> colorCount = settings.all().get(20);

        assertFalse(colorCount.isVisible());
        set(colorMode, CrosshairColorMode.CUSTOM);
        assertTrue(colorCount.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
