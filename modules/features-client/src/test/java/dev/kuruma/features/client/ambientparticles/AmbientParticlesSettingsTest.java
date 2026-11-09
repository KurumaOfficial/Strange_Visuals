package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AmbientParticlesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        AmbientParticlesSettings settings = new AmbientParticlesSettings();

        assertEquals(17, settings.all().size());
        assertEquals(SyncCustomColorMode.SYNC, settings.colorMode());
        assertEquals(ParticleColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(ParticleColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(
            List.of(AmbientParticleMode.STARS),
            settings.mode().selected()
        );
        assertEquals(List.of(ParticlePhysics.FLY), settings.physics().selected());
        assertEquals(100, settings.regularCount());
        assertEquals(2.5f, settings.regularScale());
        assertEquals(30, settings.fireflyCount());
        assertEquals(1.0f, settings.fireflyScale());
        assertEquals(20, settings.fireflyTrailLength());
        assertEquals(50, settings.geometricsCount());
        assertEquals(2.0f, settings.geometricsScale());
        assertEquals(5, settings.linkDistance());
        assertEquals(5, settings.maxLinks());
        assertEquals(25, settings.spawnRadius());
        assertEquals(4, settings.spawnHeight());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new AmbientParticlesSettings()
            .all()
            .stream()
            .map(Setting::id)
            .toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "mode",
                "physics",
                "regularcount",
                "regularscale",
                "fireflycount",
                "fireflyscale",
                "firefly.traillength",
                "geometricscount",
                "geometricsscale",
                "linkdistance",
                "maxlinks",
                "spawnradius",
                "spawnheight"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSelectedModes() {
        AmbientParticlesSettings settings = new AmbientParticlesSettings();
        Setting<?> colorMode = setting(settings, "colormode");
        Setting<?> colorCount = setting(settings, "colorcount");
        Setting<?> regularCount = setting(settings, "regularcount");
        Setting<?> fireflyCount = setting(settings, "fireflycount");
        Setting<?> geometricsCount = setting(settings, "geometricscount");
        Setting<?> linkDistance = setting(settings, "linkdistance");
        Setting<?> maxLinks = setting(settings, "maxlinks");

        assertFalse(colorCount.isVisible());
        assertTrue(regularCount.isVisible());
        assertFalse(fireflyCount.isVisible());
        assertFalse(geometricsCount.isVisible());
        assertFalse(linkDistance.isVisible());
        assertFalse(maxLinks.isVisible());

        set(colorMode, SyncCustomColorMode.CUSTOM);
        assertTrue(colorCount.isVisible());

        setMode(settings, AmbientParticleMode.FIREFLY);
        assertFalse(regularCount.isVisible());
        assertTrue(fireflyCount.isVisible());
        assertFalse(geometricsCount.isVisible());

        setMode(settings, AmbientParticleMode.CUBE);
        assertFalse(regularCount.isVisible());
        assertFalse(fireflyCount.isVisible());
        assertTrue(geometricsCount.isVisible());

        setMode(settings, AmbientParticleMode.NETWORK);
        assertTrue(regularCount.isVisible());
        assertTrue(linkDistance.isVisible());
        assertTrue(maxLinks.isVisible());
    }

    @Test
    void numericRangesAndTypesMatchSoup() {
        AmbientParticlesSettings settings = new AmbientParticlesSettings();
        assertEquals(20.0, setting(settings, "regularcount").minimum());
        assertEquals(500.0, setting(settings, "regularcount").maximum());
        assertEquals(0.1, setting(settings, "regularscale").minimum(), 1.0e-6);
        assertEquals(15.0, setting(settings, "regularscale").maximum(), 1.0e-6);
        assertEquals(10.0, setting(settings, "fireflycount").minimum());
        assertEquals(100.0, setting(settings, "fireflycount").maximum());
        assertEquals(0.3, setting(settings, "fireflyscale").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "fireflyscale").maximum(), 1.0e-6);
        assertEquals(5.0, setting(settings, "firefly.traillength").minimum());
        assertEquals(60.0, setting(settings, "firefly.traillength").maximum());
        assertEquals(10.0, setting(settings, "geometricscount").minimum());
        assertEquals(200.0, setting(settings, "geometricscount").maximum());
        assertEquals(0.5, setting(settings, "geometricsscale").minimum(), 1.0e-6);
        assertEquals(15.0, setting(settings, "geometricsscale").maximum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "linkdistance").minimum());
        assertEquals(8.0, setting(settings, "linkdistance").maximum());
        assertEquals(1.0, setting(settings, "maxlinks").minimum());
        assertEquals(10.0, setting(settings, "maxlinks").maximum());
        assertEquals(10.0, setting(settings, "spawnradius").minimum());
        assertEquals(40.0, setting(settings, "spawnradius").maximum());
        assertEquals(2.0, setting(settings, "spawnheight").minimum());
        assertEquals(20.0, setting(settings, "spawnheight").maximum());

        assertEquals(SettingType.INTEGER, setting(settings, "regularcount").type());
        assertEquals(SettingType.FLOAT, setting(settings, "regularscale").type());
        assertEquals(SettingType.INTEGER, setting(settings, "fireflycount").type());
        assertEquals(SettingType.FLOAT, setting(settings, "fireflyscale").type());
        assertEquals(SettingType.INTEGER, setting(settings, "firefly.traillength").type());
        assertEquals(SettingType.INTEGER, setting(settings, "geometricscount").type());
        assertEquals(SettingType.FLOAT, setting(settings, "geometricsscale").type());
        assertEquals(SettingType.INTEGER, setting(settings, "linkdistance").type());
        assertEquals(SettingType.INTEGER, setting(settings, "maxlinks").type());
        assertEquals(SettingType.INTEGER, setting(settings, "spawnradius").type());
        assertEquals(SettingType.INTEGER, setting(settings, "spawnheight").type());
    }

    private static void setMode(
        AmbientParticlesSettings settings,
        AmbientParticleMode selected
    ) {
        set(
            setting(settings, "mode"),
            MultiSelect.of(
                AmbientParticleMode.class,
                List.of(AmbientParticleMode.values()),
                List.of(selected)
            )
        );
    }

    private static Setting<?> setting(AmbientParticlesSettings settings, String id) {
        return settings.all()
            .stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
