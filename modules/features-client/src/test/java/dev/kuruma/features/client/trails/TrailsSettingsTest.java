package dev.kuruma.features.client.trails;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrailsSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TrailsSettings settings = new TrailsSettings();

        assertEquals(16, settings.all().size());
        assertEquals(TrailColorMode.SYNC, settings.colorMode());
        assertEquals(TrailColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(TrailColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(TrailPlayers.TRAIL, settings.players());
        assertFalse(settings.friends());
        assertFalse(settings.onlyF5());
        assertEquals(TrailStyle.SOLID, settings.style());
        assertFalse(settings.renderHalf());
        assertEquals(50.0f, settings.alphaFactor());
        assertEquals(100.0f, settings.trailAlpha());
        assertEquals(0.0f, settings.down());
        assertEquals(100.0f, settings.height());
        assertEquals(1.5f, settings.trailDuration());
        assertFalse(settings.debugLines());
        assertEquals(3.0f, settings.lineWidth());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new TrailsSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "players",
                "friends",
                "onlyf5",
                "style",
                "renderhalf",
                "alphafactor",
                "alpha",
                "down",
                "height",
                "duration",
                "debuglines",
                "linewidth"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSoup() {
        TrailsSettings settings = new TrailsSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> players = setting(settings, "players");
        Setting<?> style = setting(settings, "style");
        Setting<?> onlyF5 = setting(settings, "onlyf5");
        Setting<?> half = setting(settings, "renderhalf");
        Setting<?> alphaFactor = setting(settings, "alphafactor");
        Setting<?> lines = setting(settings, "debuglines");
        Setting<?> width = setting(settings, "linewidth");

        assertFalse(count.isVisible());
        assertTrue(style.isVisible());
        assertTrue(onlyF5.isVisible());
        assertTrue(half.isVisible());
        assertFalse(alphaFactor.isVisible());
        assertFalse(width.isVisible());

        set(mode, TrailColorMode.CUSTOM);
        assertTrue(count.isVisible());
        set(style, TrailStyle.INVERT);
        assertTrue(alphaFactor.isVisible());
        set(lines, true);
        assertTrue(width.isVisible());

        set(players, TrailPlayers.NONE);
        assertFalse(style.isVisible());
        assertFalse(onlyF5.isVisible());
        assertFalse(half.isVisible());
        assertFalse(alphaFactor.isVisible());

        set(players, TrailPlayers.TAIL);
        assertFalse(style.isVisible());
        assertFalse(onlyF5.isVisible());
        assertFalse(alphaFactor.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        TrailsSettings settings = new TrailsSettings();

        assertEquals(0.0, setting(settings, "alphafactor").minimum());
        assertEquals(100.0, setting(settings, "alphafactor").maximum());
        assertEquals(0.0, setting(settings, "alpha").minimum());
        assertEquals(100.0, setting(settings, "alpha").maximum());
        assertEquals(-1.0, setting(settings, "down").minimum());
        assertEquals(1.0, setting(settings, "down").maximum());
        assertEquals(10.0, setting(settings, "height").minimum());
        assertEquals(100.0, setting(settings, "height").maximum());
        assertEquals(1.0, setting(settings, "duration").minimum());
        assertEquals(4.0, setting(settings, "duration").maximum());
        assertEquals(1.5, setting(settings, "linewidth").minimum());
        assertEquals(5.0, setting(settings, "linewidth").maximum());
    }

    private static Setting<?> setting(TrailsSettings settings, String id) {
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
