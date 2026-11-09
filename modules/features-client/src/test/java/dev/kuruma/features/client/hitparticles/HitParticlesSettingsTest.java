package dev.kuruma.features.client.hitparticles;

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

class HitParticlesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HitParticlesSettings settings = new HitParticlesSettings();

        assertEquals(17, settings.all().size());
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
        assertEquals(List.of(ParticlePhysics.FLY), settings.physics().selected());
        assertEquals(3.0f, settings.scale());
        assertEquals(0xFF2FD940, settings.healColor());
        assertEquals(0xFFF12733, settings.damageColor());
        assertEquals(3.0f, settings.linkDistance());
        assertEquals(HitSpawnLocation.HIT_LOC, settings.spawnLocation());
        assertTrue(settings.showSelf());
        assertFalse(settings.onlyCrits());
        assertEquals(2, settings.amount());
        assertEquals(1, settings.spawnFrequency());
        assertEquals(2, settings.lifeTime());
        assertEquals(2, settings.speed());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HitParticlesSettings()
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
                "scale",
                "healcolor",
                "damagecolor",
                "linkdistance",
                "spawnloc",
                "showself",
                "onlycrits",
                "amount",
                "spawnfrequency",
                "lifetime",
                "speed"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSoup() {
        HitParticlesSettings settings = new HitParticlesSettings();
        Setting<?> colorMode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> animation = setting(settings, "coloranimation");
        Setting<?> link = setting(settings, "linkdistance");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());
        assertFalse(link.isVisible());
        assertFalse(setting(settings, "healcolor").isVisible());
        assertFalse(setting(settings, "damagecolor").isVisible());

        set(colorMode, SyncCustomColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());

        set(
            setting(settings, "mode"),
            MultiSelect.of(
                ParticleMode.class,
                List.of(ParticleMode.values()),
                List.of(ParticleMode.NETWORK)
            )
        );
        assertTrue(link.isVisible());
    }

    @Test
    void numericRangesAndTypesMatchSoup() {
        HitParticlesSettings settings = new HitParticlesSettings();
        Setting<?> scale = setting(settings, "scale");
        Setting<?> link = setting(settings, "linkdistance");
        Setting<?> amount = setting(settings, "amount");
        Setting<?> frequency = setting(settings, "spawnfrequency");
        Setting<?> lifetime = setting(settings, "lifetime");
        Setting<?> speed = setting(settings, "speed");

        assertEquals(1.0, scale.minimum());
        assertEquals(10.0, scale.maximum());
        assertEquals(1.0, link.minimum());
        assertEquals(10.0, link.maximum());
        assertEquals(1.0, amount.minimum());
        assertEquals(5.0, amount.maximum());
        assertEquals(1.0, frequency.minimum());
        assertEquals(10.0, frequency.maximum());
        assertEquals(1.0, lifetime.minimum());
        assertEquals(15.0, lifetime.maximum());
        assertEquals(1.0, speed.minimum());
        assertEquals(20.0, speed.maximum());

        assertEquals(SettingType.FLOAT, scale.type());
        assertEquals(SettingType.FLOAT, link.type());
        assertEquals(SettingType.INTEGER, amount.type());
        assertEquals(SettingType.INTEGER, frequency.type());
        assertEquals(SettingType.INTEGER, lifetime.type());
        assertEquals(SettingType.INTEGER, speed.type());
    }

    @Test
    void colorAndSpawnOptionsMatchSoup() {
        assertEquals(2, SyncCustomColorMode.values().length);
        assertEquals(SyncCustomColorMode.SYNC, SyncCustomColorMode.values()[0]);
        assertEquals(SyncCustomColorMode.CUSTOM, SyncCustomColorMode.values()[1]);
        assertEquals(2, HitSpawnLocation.values().length);
        assertEquals(HitSpawnLocation.CENTER, HitSpawnLocation.values()[0]);
        assertEquals(HitSpawnLocation.HIT_LOC, HitSpawnLocation.values()[1]);
        assertEquals(
            "setting.hitparticles.spawnloc.hitloc.name",
            HitSpawnLocation.HIT_LOC.translationKey()
        );
    }

    private static Setting<?> setting(HitParticlesSettings settings, String id) {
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
