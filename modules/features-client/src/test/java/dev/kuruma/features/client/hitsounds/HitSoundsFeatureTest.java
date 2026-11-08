package dev.kuruma.features.client.hitsounds;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitSoundsFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        HitSoundsFeature feature = new HitSoundsFeature();

        assertEquals("hitsounds", feature.id());
        assertEquals(FeatureCategory.OTHER, feature.category());
        assertEquals("module.hitsounds.name", feature.nameKey());
        assertEquals("module.hitsounds.desc", feature.descriptionKey());
        assertEquals(8, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void bridgePublishesMultipliersOnlyWhileEnabled() {
        HitSoundsFeature feature = new HitSoundsFeature();
        set(feature, "sweepvolume", 0.4f);
        set(feature, "critvolume", 0.6f);
        set(feature, "knockbackvolume", 0.8f);

        assertFalse(feature.active());
        assertEquals(1.0f, feature.sweepVolume());
        assertEquals(1.0f, feature.critVolume());
        assertEquals(1.0f, feature.knockbackVolume());

        feature.onEnable();
        assertTrue(feature.active());
        assertEquals(0.4f, feature.sweepVolume());
        assertEquals(0.6f, feature.critVolume());
        assertEquals(0.8f, feature.knockbackVolume());

        feature.onDisable();
        assertFalse(feature.active());
        assertEquals(1.0f, feature.sweepVolume());
        assertEquals(1.0f, feature.critVolume());
        assertEquals(1.0f, feature.knockbackVolume());
    }

    @Test
    void customSoundGateMirrorsSoup() {
        assertFalse(HitSoundsFeature.shouldPlay(false, false, false));
        assertFalse(HitSoundsFeature.shouldPlay(false, true, true));
        assertTrue(HitSoundsFeature.shouldPlay(true, false, false));
        assertTrue(HitSoundsFeature.shouldPlay(true, false, true));
        assertFalse(HitSoundsFeature.shouldPlay(true, true, false));
        assertTrue(HitSoundsFeature.shouldPlay(true, true, true));
    }

    private static void set(HitSoundsFeature feature, String id, Object value) {
        Setting<?> setting = feature.settings().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
        set(setting, value);
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
