package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ParticleLooks;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ParticleTweaksFeatureTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void amountBelowOneThinsAndAboveOneCopies() {
        assertFalse(ParticleLooks.dropped(1.0f, 0.99f));
        assertTrue(ParticleLooks.dropped(0.5f, 0.5f));
        assertFalse(ParticleLooks.dropped(0.5f, 0.49f));
        assertTrue(ParticleLooks.dropped(0.0f, 0.0f));
        assertEquals(0, ParticleLooks.copies(1.0f, 0.0f));
        assertEquals(1, ParticleLooks.copies(2.0f, 0.99f));
        assertEquals(1, ParticleLooks.copies(1.5f, 0.2f));
        assertEquals(0, ParticleLooks.copies(1.5f, 0.6f));
        assertEquals(ParticleLooks.MAX_COPIES, ParticleLooks.copies(9.0f, 0.0f));
    }

    @Test
    void aNeutralLookChangesNothing() {
        assertTrue(new ParticleLooks.Look(-1, 1, 1, 1).neutral());
        assertFalse(new ParticleLooks.Look(0, 1, 1, 1).neutral());
        assertFalse(new ParticleLooks.Look(-1, 1.2f, 1, 1).neutral());
    }

    @Test
    void onlyChangedKindsReachTheHook() {
        ParticleLooks.Look portal = new ParticleLooks.Look(0x8844FF, 1, 1, 1);
        var map = ParticleTweaksFeature.looks(
            List.of(ParticleTweaksFeature.Kind.TOTEM, ParticleTweaksFeature.Kind.PORTAL, ParticleTweaksFeature.Kind.ASH),
            java.util.Arrays.asList(new ParticleLooks.Look(-1, 1, 1, 1), portal, null));
        assertNull(map.get(ParticleTypes.TOTEM_OF_UNDYING));
        assertNull(map.get(ParticleTypes.ASH));
        assertSame(portal, map.get(ParticleTypes.PORTAL));
        assertSame(portal, map.get(ParticleTypes.REVERSE_PORTAL));
    }

    @Test
    void everyKindHasItsSettingsAndIsOffByDefault() {
        ParticleTweaksFeature feature = new ParticleTweaksFeature();
        var groups = feature.settingList().stream()
            .filter(setting -> setting instanceof dev.kuruma.api.setting.GroupSetting).toList();
        assertEquals(ParticleTweaksFeature.Kind.values().length, groups.size());
        for (var group : groups) {
            assertFalse(((dev.kuruma.api.setting.GroupSetting) group).get());
        }
    }
}
