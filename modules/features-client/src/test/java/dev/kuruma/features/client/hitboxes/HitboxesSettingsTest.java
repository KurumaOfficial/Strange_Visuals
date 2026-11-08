package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitboxesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HitboxesSettings settings = new HitboxesSettings();

        assertEquals(5, settings.all().size());
        assertEquals(HitboxRenderMode.BOTH, settings.renderMode());
        assertFalse(settings.eyesLine());
        assertEquals(HitboxColorMode.SYNC, settings.colorMode());
        assertEquals(0xFFFFFFFF, settings.color());
        assertEquals(0xFF00FF00, settings.friendColor());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HitboxesSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of("rendermode", "eyesline", "colormode", "color", "friendcolor"),
            ids
        );
    }

    @Test
    void customColorsFollowColorMode() {
        HitboxesSettings settings = new HitboxesSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> color = setting(settings, "color");
        Setting<?> friendColor = setting(settings, "friendcolor");

        assertFalse(color.isVisible());
        assertFalse(friendColor.isVisible());

        set(mode, HitboxColorMode.CUSTOM);
        assertTrue(color.isVisible());
        assertTrue(friendColor.isVisible());

        set(mode, HitboxColorMode.SYNC);
        assertFalse(color.isVisible());
        assertFalse(friendColor.isVisible());
    }

    @Test
    void renderModesMapToFillAndOutline() {
        assertTrue(HitboxRenderMode.BOTH.fill());
        assertTrue(HitboxRenderMode.BOTH.outline());
        assertTrue(HitboxRenderMode.FILL.fill());
        assertFalse(HitboxRenderMode.FILL.outline());
        assertFalse(HitboxRenderMode.OUTLINE.fill());
        assertTrue(HitboxRenderMode.OUTLINE.outline());
    }

    private static Setting<?> setting(HitboxesSettings settings, String id) {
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
