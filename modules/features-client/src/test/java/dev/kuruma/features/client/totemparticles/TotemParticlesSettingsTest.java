package dev.kuruma.features.client.totemparticles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TotemParticlesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TotemParticlesSettings settings = new TotemParticlesSettings();

        assertEquals(12, settings.all().size());
        assertEquals(ParticleColorMode.VANILLA, settings.colorMode());
        assertEquals(ParticleColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(ParticleColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(List.of(ParticleMode.BLOOM), settings.mode().selected());
        assertEquals(List.of(ParticlePhysics.FLY), settings.physics().selected());
        assertEquals(30.0f, settings.particleCount());
        assertEquals(30.0f, settings.emitterDuration());
        assertEquals(3.0f, settings.lifeTime());
        assertEquals(0.5f, settings.speed());
        assertEquals(1.5f, settings.scale());
        assertEquals(1.0f, settings.linkDistance());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new TotemParticlesSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "mode",
                "physics",
                "particlecount",
                "emitterduration",
                "lifetime",
                "speed",
                "scale",
                "linkdistance"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSoup() {
        TotemParticlesSettings settings = new TotemParticlesSettings();
        Setting<?> colorMode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> link = setting(settings, "linkdistance");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(link.isVisible());

        set(colorMode, ParticleColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());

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
    void numericRangesMatchSoup() {
        TotemParticlesSettings settings = new TotemParticlesSettings();

        assertEquals(10.0, setting(settings, "particlecount").minimum());
        assertEquals(70.0, setting(settings, "particlecount").maximum());
        assertEquals(10.0, setting(settings, "emitterduration").minimum());
        assertEquals(60.0, setting(settings, "emitterduration").maximum());
        assertEquals(1.0, setting(settings, "lifetime").minimum());
        assertEquals(10.0, setting(settings, "lifetime").maximum());
        assertEquals(0.1, setting(settings, "speed").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "speed").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "scale").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "scale").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "linkdistance").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "linkdistance").maximum(), 1.0e-6);
    }

    private static Setting<?> setting(TotemParticlesSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
