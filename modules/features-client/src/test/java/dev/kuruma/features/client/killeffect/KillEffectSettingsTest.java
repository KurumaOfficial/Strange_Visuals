package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KillEffectSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        KillEffectSettings settings = new KillEffectSettings();

        assertEquals(19, settings.all().size());
        assertEquals(KillEffectType.PARTICLES, settings.effectType());
        assertEquals(KillEffectType.THUNDER, settings.friendEffectType());
        assertTrue(settings.showForFriends());
        assertEquals(KillTargetType.BOTH, settings.targetType());
        assertEquals(SyncCustomColorMode.SYNC, settings.colorMode());
        assertEquals(ParticleColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(ParticleColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(
            List.of(ParticleMode.STARS, ParticleMode.HEARTS, ParticleMode.BLOOM),
            settings.mode().selected()
        );
        assertEquals(
            List.of(ParticlePhysics.EMERGE),
            settings.physics().selected()
        );
        assertEquals(1.5f, settings.scale());
        assertEquals(3, settings.lifeTime());
        assertEquals(1.0f, settings.speed());
        assertEquals(30, settings.amount());
        assertEquals(1.0f, settings.linkDistance());
        assertFalse(settings.soundEnabled());
        assertEquals(KillSoundType.NEPTUNE, settings.soundType());
        assertEquals(1.0f, settings.soundVolume());
        assertEquals(1.0f, settings.soundPitch());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new KillEffectSettings()
            .all()
            .stream()
            .map(Setting::id)
            .toList();

        assertEquals(
            List.of(
                "effecttype",
                "friendeffecttype",
                "showforfriends",
                "targettype",
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "mode",
                "physics",
                "scale",
                "lifetime",
                "speed",
                "amount",
                "linkdistance",
                "enablesound",
                "soundtype",
                "soundvolume",
                "soundpitch"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsEffectTypeAndFriends() {
        KillEffectSettings settings = new KillEffectSettings();
        Setting<?> effectType = setting(settings, "effecttype");
        Setting<?> friendEffectType = setting(settings, "friendeffecttype");
        Setting<?> showForFriends = setting(settings, "showforfriends");
        Setting<?> mode = setting(settings, "mode");
        Setting<?> link = setting(settings, "linkdistance");
        Setting<?> enableSound = setting(settings, "enablesound");
        Setting<?> soundType = setting(settings, "soundtype");

        assertTrue(mode.isVisible());
        assertFalse(link.isVisible());
        assertFalse(soundType.isVisible());

        set(effectType, KillEffectType.THUNDER);
        set(friendEffectType, KillEffectType.THUNDER);
        assertFalse(mode.isVisible());
        set(friendEffectType, KillEffectType.PARTICLES);
        assertTrue(mode.isVisible());
        set(showForFriends, false);
        assertFalse(mode.isVisible());

        set(showForFriends, true);
        set(effectType, KillEffectType.PARTICLES);
        set(
            mode,
            MultiSelect.of(
                ParticleMode.class,
                List.of(ParticleMode.values()),
                List.of(ParticleMode.NETWORK)
            )
        );
        assertTrue(link.isVisible());

        set(enableSound, true);
        assertTrue(soundType.isVisible());
    }

    @Test
    void customColorsFollowColorMode() {
        KillEffectSettings settings = new KillEffectSettings();
        Setting<?> colorMode = setting(settings, "colormode");
        Setting<?> colorCount = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> animation = setting(settings, "coloranimation");

        assertFalse(colorCount.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());

        set(colorMode, SyncCustomColorMode.CUSTOM);
        assertTrue(colorCount.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());
    }

    @Test
    void numericRangesAndTypesMatchSoup() {
        KillEffectSettings settings = new KillEffectSettings();

        assertEquals(0.5, setting(settings, "scale").minimum(), 1.0e-6);
        assertEquals(5.0, setting(settings, "scale").maximum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "lifetime").minimum());
        assertEquals(10.0, setting(settings, "lifetime").maximum());
        assertEquals(0.1, setting(settings, "speed").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "speed").maximum(), 1.0e-6);
        assertEquals(10.0, setting(settings, "amount").minimum());
        assertEquals(70.0, setting(settings, "amount").maximum());
        assertEquals(0.5, setting(settings, "linkdistance").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "linkdistance").maximum(), 1.0e-6);
        assertEquals(0.1, setting(settings, "soundvolume").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "soundvolume").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "soundpitch").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "soundpitch").maximum(), 1.0e-6);

        assertEquals(SettingType.FLOAT, setting(settings, "scale").type());
        assertEquals(SettingType.INTEGER, setting(settings, "lifetime").type());
        assertEquals(SettingType.FLOAT, setting(settings, "speed").type());
        assertEquals(SettingType.INTEGER, setting(settings, "amount").type());
        assertEquals(SettingType.FLOAT, setting(settings, "linkdistance").type());
        assertEquals(SettingType.FLOAT, setting(settings, "soundvolume").type());
        assertEquals(SettingType.FLOAT, setting(settings, "soundpitch").type());
    }

    private static Setting<?> setting(KillEffectSettings settings, String id) {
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
