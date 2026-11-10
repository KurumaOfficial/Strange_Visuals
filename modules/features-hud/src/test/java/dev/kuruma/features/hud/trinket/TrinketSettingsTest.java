package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrinketSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TrinketSettings settings = new TrinketSettings();

        assertEquals(30, settings.all().size());
        assertEquals(0.5f, settings.gravity());
        assertEquals(1.0f, settings.weight());
        assertEquals(0.98f, settings.friction());
        assertEquals(0.7f, settings.bounce());
        assertEquals(0.9f, settings.groundFriction());
        assertTrue(settings.trailEnabled());
        assertEquals(TrinketColorMode.SYNC, settings.trailColorMode());
        assertEquals(0xFFFFFFFF, settings.trailColor());
        assertEquals(0.5f, settings.minSpeed());
        assertEquals(15, settings.trailLength());
        assertEquals(1.0f, settings.trailSizeModifier());
        assertEquals(TrinketIconType.ATOM, settings.iconType());
        assertEquals(TrinketColorMode.SYNC, settings.iconColorMode());
        assertEquals(0xFFFFFFFF, settings.iconColor());
        assertEquals(16.0f, settings.iconSize());
        assertEquals(TrinketSoundType.DEFAULT, settings.soundType());
        assertEquals(1.0f, settings.soundVolume());
        assertTrue(settings.particlesEnabled());
        assertEquals(
            List.of(TrinketParticleMode.STARS, TrinketParticleMode.BLOOM),
            settings.particleMode().selected()
        );
        assertEquals(7, settings.particleCount());
        assertEquals(6.0f, settings.particleSize());
        assertEquals(3.0f, settings.particleSpeed());
        assertEquals(50.0f, settings.particleMaxRadius());
        assertEquals(2.0f, settings.particleLifetime());
        assertEquals(TrinketColorMode.SYNC, settings.particleColorMode());
        assertEquals(TrinketColorCount.SOLO, settings.particleColorCount());
        assertEquals(TrinketColorAnimation.WAVE, settings.particleColorAnimation());
        assertEquals(50.0f, settings.linkDistance());
        assertEquals(3, settings.maxLinks());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new TrinketSettings()
            .all()
            .stream()
            .map(Setting::id)
            .toList();

        assertEquals(
            List.of(
                "gravity",
                "weight",
                "friction",
                "bounce",
                "groundfriction",
                "enabletrail",
                "trailcolormode",
                "trailcolor",
                "minspeed",
                "traillength",
                "trailsizemodifier",
                "icontype",
                "iconcolormode",
                "iconcolor",
                "iconsize",
                "soundtype",
                "soundvolume",
                "enableparticles",
                "particlemode",
                "particlecount",
                "particlesize",
                "particlespeed",
                "particlemaxradius",
                "particlelifetime",
                "particlecolormode",
                "particlecolorcount",
                "particlecolors",
                "particlecoloranimation",
                "linkdistance",
                "maxlinks"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSoupGroups() {
        TrinketSettings settings = new TrinketSettings();
        Setting<?> trailColorMode = setting(settings, "trailcolormode");
        Setting<?> minSpeed = setting(settings, "minspeed");
        Setting<?> trailColor = setting(settings, "trailcolor");
        Setting<?> iconColorMode = setting(settings, "iconcolormode");
        Setting<?> iconColor = setting(settings, "iconcolor");
        Setting<?> particleColorMode = setting(settings, "particlecolormode");
        Setting<?> particleColorCount = setting(settings, "particlecolorcount");
        Setting<?> linkDistance = setting(settings, "linkdistance");
        Setting<?> maxLinks = setting(settings, "maxlinks");

        assertTrue(trailColorMode.isVisible());
        assertTrue(minSpeed.isVisible());
        assertFalse(trailColor.isVisible());
        assertFalse(iconColor.isVisible());
        assertFalse(particleColorCount.isVisible());
        assertTrue(linkDistance.isVisible());
        assertTrue(maxLinks.isVisible());

        set(trailColorMode, TrinketColorMode.CUSTOM);
        assertTrue(trailColor.isVisible());
        set(iconColorMode, TrinketColorMode.CUSTOM);
        assertTrue(iconColor.isVisible());
        set(particleColorMode, TrinketColorMode.CUSTOM);
        assertTrue(particleColorCount.isVisible());

        set(setting(settings, "enabletrail"), false);
        assertFalse(trailColorMode.isVisible());
        assertFalse(minSpeed.isVisible());
        set(setting(settings, "enableparticles"), false);
        assertTrue(particleColorMode.isVisible());
        assertTrue(particleColorCount.isVisible());
        assertTrue(linkDistance.isVisible());
        assertTrue(maxLinks.isVisible());
    }

    @Test
    void numericRangesAndTypesMatchSoup() {
        TrinketSettings settings = new TrinketSettings();
        assertEquals(0.0, setting(settings, "gravity").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "gravity").maximum(), 1.0e-6);
        assertEquals(1.5, setting(settings, "weight").maximum(), 1.0e-6);
        assertEquals(0.8, setting(settings, "friction").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "friction").maximum(), 1.0e-6);
        assertEquals(0.0, setting(settings, "bounce").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "bounce").maximum(), 1.0e-6);
        assertEquals(0.7, setting(settings, "groundfriction").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "groundfriction").maximum(), 1.0e-6);
        assertEquals(0.1, setting(settings, "minspeed").minimum(), 1.0e-6);
        assertEquals(5.0, setting(settings, "minspeed").maximum(), 1.0e-6);
        assertEquals(5.0, setting(settings, "traillength").minimum());
        assertEquals(30.0, setting(settings, "traillength").maximum());
        assertEquals(0.5, setting(settings, "trailsizemodifier").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "trailsizemodifier").maximum(), 1.0e-6);
        assertEquals(8.0, setting(settings, "iconsize").minimum());
        assertEquals(32.0, setting(settings, "iconsize").maximum());
        assertEquals(0.0, setting(settings, "soundvolume").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "soundvolume").maximum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "particlecount").minimum());
        assertEquals(20.0, setting(settings, "particlecount").maximum());
        assertEquals(4.0, setting(settings, "particlesize").minimum());
        assertEquals(10.0, setting(settings, "particlesize").maximum());
        assertEquals(1.0, setting(settings, "particlespeed").minimum(), 1.0e-6);
        assertEquals(10.0, setting(settings, "particlespeed").maximum(), 1.0e-6);
        assertEquals(20.0, setting(settings, "particlemaxradius").minimum(), 1.0e-6);
        assertEquals(100.0, setting(settings, "particlemaxradius").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "particlelifetime").minimum(), 1.0e-6);
        assertEquals(5.0, setting(settings, "particlelifetime").maximum(), 1.0e-6);
        assertEquals(10.0, setting(settings, "linkdistance").minimum(), 1.0e-6);
        assertEquals(150.0, setting(settings, "linkdistance").maximum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "maxlinks").minimum());
        assertEquals(10.0, setting(settings, "maxlinks").maximum());

        assertEquals(SettingType.FLOAT, setting(settings, "gravity").type());
        assertEquals(SettingType.FLOAT, setting(settings, "traillength").type());
        assertEquals(SettingType.FLOAT, setting(settings, "iconsize").type());
        assertEquals(SettingType.FLOAT, setting(settings, "particlecount").type());
        assertEquals(SettingType.FLOAT, setting(settings, "particlesize").type());
        assertEquals(SettingType.FLOAT, setting(settings, "maxlinks").type());
    }

    @Test
    void enumPoolsMatchSoup() {
        assertEquals(10, TrinketIconType.values().length);
        assertEquals(8, TrinketSoundType.values().length);
        assertEquals(18, TrinketParticleMode.values().length);
        assertEquals(2, TrinketColorMode.values().length);
        assertEquals(4, TrinketColorCount.values().length);
        assertEquals(2, TrinketColorAnimation.values().length);
        assertEquals(32, TrinketIconType.MCTIERS.sourceSize());
        assertEquals(64, TrinketIconType.ATOM.sourceSize());
        assertEquals(
            "minecraft:trinket_hit",
            TrinketSoundType.DEFAULT.soundEvent().location().toString()
        );
    }

    private static Setting<?> setting(TrinketSettings settings, String id) {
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
