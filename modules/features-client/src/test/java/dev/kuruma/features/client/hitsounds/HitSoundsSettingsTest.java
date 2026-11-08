package dev.kuruma.features.client.hitsounds;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitSoundsSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HitSoundsSettings settings = new HitSoundsSettings();

        assertEquals(8, settings.all().size());
        assertFalse(settings.customSound());
        assertEquals(HitSoundType.HIT, settings.soundType());
        assertEquals(1.0f, settings.volume());
        assertEquals(1.0f, settings.pitch());
        assertFalse(settings.onlyCrits());
        assertEquals(1.0f, settings.sweepVolume());
        assertEquals(1.0f, settings.critVolume());
        assertEquals(1.0f, settings.knockbackVolume());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HitSoundsSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "enablecustomsound",
                "soundtype",
                "volume",
                "pitch",
                "onlycrits",
                "sweepvolume",
                "critvolume",
                "knockbackvolume"
            ),
            ids
        );
    }

    @Test
    void customSoundSettingsFollowToggle() {
        HitSoundsSettings settings = new HitSoundsSettings();
        Setting<?> enabled = setting(settings, "enablecustomsound");
        Setting<?> type = setting(settings, "soundtype");
        Setting<?> volume = setting(settings, "volume");
        Setting<?> pitch = setting(settings, "pitch");
        Setting<?> onlyCrits = setting(settings, "onlycrits");

        assertFalse(type.isVisible());
        assertFalse(volume.isVisible());
        assertFalse(pitch.isVisible());
        assertFalse(onlyCrits.isVisible());

        set(enabled, true);
        assertTrue(type.isVisible());
        assertTrue(volume.isVisible());
        assertTrue(pitch.isVisible());
        assertTrue(onlyCrits.isVisible());

        set(enabled, false);
        assertFalse(type.isVisible());
        assertFalse(volume.isVisible());
        assertFalse(pitch.isVisible());
        assertFalse(onlyCrits.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        HitSoundsSettings settings = new HitSoundsSettings();

        assertEquals(0.1, setting(settings, "volume").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "volume").maximum());
        assertEquals(0.5, setting(settings, "pitch").minimum());
        assertEquals(2.0, setting(settings, "pitch").maximum());
        assertEquals(0.0, setting(settings, "sweepvolume").minimum());
        assertEquals(2.0, setting(settings, "sweepvolume").maximum());
        assertEquals(0.0, setting(settings, "critvolume").minimum());
        assertEquals(2.0, setting(settings, "critvolume").maximum());
        assertEquals(0.0, setting(settings, "knockbackvolume").minimum());
        assertEquals(2.0, setting(settings, "knockbackvolume").maximum());
    }

    @Test
    void soundPaletteMatchesSoup() {
        assertEquals(16, HitSoundType.values().length);
        assertEquals("setting.hitsounds.soundtype.hit.name", HitSoundType.HIT.translationKey());
        assertEquals("minecraft:trinket_hit", HitSoundType.HIT.soundEvent().location().toString());
        assertEquals("minecraft:8bit", HitSoundType.EIGHT_BIT.soundEvent().location().toString());
        assertEquals("minecraft:squish", HitSoundType.SQUISH.soundEvent().location().toString());
    }

    private static Setting<?> setting(HitSoundsSettings settings, String id) {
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
