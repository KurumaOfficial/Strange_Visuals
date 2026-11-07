package dev.kuruma.features.hud.targethud;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TargetHudSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TargetHudSettings settings = new TargetHudSettings();

        assertEquals(24, settings.all().size());
        assertEquals(TargetHudStyle.DEFAULT, settings.style());
        assertEquals(TargetHudDisplayMode.TWO_D, settings.displayMode());
        assertEquals(1.0f, settings.liveTime());
        assertEquals(1.0f, settings.scale());
        assertEquals(0.5f, settings.backAlpha());
        assertEquals(TargetHudAnimationType.DECELERATE, settings.animationType());
        assertEquals(TargetHudAnimationMode.BOTH, settings.animationMode());
        assertEquals(200.0f, settings.animationSpeed());
        assertEquals(TargetHudAnchor.HEAD, settings.anchor());
        assertEquals(0.0f, settings.xOffset());
        assertTrue(settings.particles());
        assertEquals(TargetHudSpawnLocation.FACE, settings.particleSpawnLoc());
        assertTrue(settings.particleMode().isEmpty());
        assertEquals(7, settings.particleCount());
        assertEquals(6.0f, settings.particleSize());
        assertEquals(3.0f, settings.particleSpeed());
        assertEquals(50.0f, settings.particleMaxRadius());
        assertEquals(2.0f, settings.particleLifetime());
        assertEquals(TargetHudColorMode.SYNC, settings.particleColorMode());
        assertEquals(TargetHudColorCount.SOLO, settings.particleColorCount());
        assertEquals(TargetHudParticleColorAnimation.WAVE, settings.particleColorAnimation());
        assertEquals(50.0f, settings.linkDistance());
        assertEquals(3, settings.maxLinks());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new TargetHudSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "style", "displaymode", "livetime", "scale", "backalpha", "animationtype",
                "animationmode", "animationspeed", "anchor3d", "xoffset3d", "particles",
                "particlespawnloc", "particlemode", "particlecount", "particlesize",
                "particlespeed", "particlemaxradius", "particlelifetime", "particlecolormode",
                "particlecolorcount", "particlecolors", "particlecoloranimation",
                "linkdistance", "maxlinks"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsSoupGroups() {
        TargetHudSettings settings = new TargetHudSettings();
        Setting<?> displayMode = settings.all().get(1);
        Setting<?> anchor = settings.all().get(8);
        Setting<?> particles = settings.all().get(10);
        Setting<?> spawn = settings.all().get(11);
        Setting<?> colorMode = settings.all().get(18);
        Setting<?> colorCount = settings.all().get(19);
        Setting<?> linkDistance = settings.all().get(22);

        assertFalse(anchor.isVisible());
        assertTrue(spawn.isVisible());
        assertFalse(colorCount.isVisible());
        assertFalse(linkDistance.isVisible());

        set(displayMode, TargetHudDisplayMode.THREE_D);
        assertTrue(anchor.isVisible());

        set(particles, false);
        assertFalse(spawn.isVisible());
        assertFalse(linkDistance.isVisible());

        set(particles, true);
        set(colorMode, TargetHudColorMode.CUSTOM);
        assertTrue(colorCount.isVisible());

        MultiSelect<TargetHudParticleMode> network = MultiSelect.of(
            TargetHudParticleMode.class,
            List.of(TargetHudParticleMode.values()),
            List.of(TargetHudParticleMode.NETWORK_2D)
        );
        set(settings.all().get(12), network);
        assertTrue(linkDistance.isVisible());
    }

    @Test
    void particleModeContainsAllSoupOptionsInOrder() {
        List<TargetHudParticleMode> options = new TargetHudSettings()
            .particleMode()
            .options();

        assertEquals(18, options.size());
        assertEquals(TargetHudParticleMode.STARS, options.get(0));
        assertEquals(TargetHudParticleMode.LEGACY_LOGO, options.get(13));
        assertEquals(TargetHudParticleMode.NETWORK_2D, options.get(17));
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
