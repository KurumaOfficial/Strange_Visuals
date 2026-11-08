package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EndCrystalSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        EndCrystalSettings settings = new EndCrystalSettings();

        assertEquals(10, settings.all().size());
        assertEquals(CrystalColorMode.SYNC, settings.colorMode());
        assertEquals(CrystalColorCount.SOLO, settings.customColorsCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.customColors()
        );
        assertEquals(CrystalColorAnimation.WAVE, settings.colorAnimation());
        assertTrue(settings.partVisible(CrystalPart.OUTER_GLASS));
        assertTrue(settings.partVisible(CrystalPart.INNER_GLASS));
        assertTrue(settings.partVisible(CrystalPart.CUBE));
        assertEquals(0.0f, settings.yOffset());
        assertEquals(2.0f, settings.size());
        assertEquals(1.0f, settings.animationSpeed());
        assertEquals(1.0f, settings.breakDuration());
        assertEquals(0.5f, settings.breakScaleMultiplier());
        assertFalse(settings.vertexMode());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new EndCrystalSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "modelparts",
                "yoffset",
                "size",
                "animationspeed",
                "breakduration",
                "breakscalemultiplier"
            ),
            ids
        );
    }

    @Test
    void customColorSettingsFollowColorMode() {
        EndCrystalSettings settings = new EndCrystalSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> animation = setting(settings, "coloranimation");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());

        set(mode, CrystalColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());

        set(mode, CrystalColorMode.SYNC);
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());
    }

    @Test
    void vertexModeRequiresCustomVertexAnimation() {
        EndCrystalSettings settings = new EndCrystalSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> animation = setting(settings, "coloranimation");

        assertFalse(settings.vertexMode());
        set(mode, CrystalColorMode.CUSTOM);
        assertFalse(settings.vertexMode());
        set(animation, CrystalColorAnimation.VERTEX);
        assertTrue(settings.vertexMode());
        set(mode, CrystalColorMode.SYNC);
        assertFalse(settings.vertexMode());
    }

    @Test
    void numericRangesMatchSoup() {
        EndCrystalSettings settings = new EndCrystalSettings();

        assertEquals(-2.0, setting(settings, "yoffset").minimum());
        assertEquals(2.0, setting(settings, "yoffset").maximum());
        assertEquals(0.5, setting(settings, "size").minimum());
        assertEquals(3.0, setting(settings, "size").maximum());
        assertEquals(0.1, setting(settings, "animationspeed").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "animationspeed").maximum());
        assertEquals(0.1, setting(settings, "breakduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "breakduration").maximum());
        assertEquals(0.0, setting(settings, "breakscalemultiplier").minimum());
        assertEquals(2.0, setting(settings, "breakscalemultiplier").maximum());
    }

    private static Setting<?> setting(EndCrystalSettings settings, String id) {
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
