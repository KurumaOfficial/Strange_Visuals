package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class SpiritKillEffectTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theSpiritRisesFourBlocksSlowingDown() {
        assertEquals(0f, SpiritKillEffect.rise(0f));
        assertEquals(3f, SpiritKillEffect.rise(0.5f), 1e-6f);
        assertEquals(4f, SpiritKillEffect.rise(1f));
    }

    @Test
    void theSpiritFadesInOverATenthThenOutFromFourTenths() {
        assertEquals(0f, SpiritKillEffect.alpha(0f));
        assertEquals(0.5f * 0.95f * 0.4f, SpiritKillEffect.alpha(0.05f), 1e-6f);
        assertEquals(0.9f * 0.4f, SpiritKillEffect.alpha(0.1f), 1e-6f);
        assertEquals(0f, SpiritKillEffect.alpha(1f));
        assertEquals(1.04f, SpiritKillEffect.scale(1f), 1e-6f);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSpiritVariantShowsOnlyItsTargetsPlayersByDefault() {
        var feature = new KillEffectFeature();
        var variant = (EnumSetting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        var targets = (MultiSelectSetting<SpiritKillEffect.Target>) feature.setting("spirittargets").orElseThrow();
        var group = feature.setting("spirit").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(KillEffectFeature.Variant.SPIRIT);
        assertTrue(group.isVisible());
        assertEquals(group, targets.group().orElseThrow());
        assertFalse(feature.setting("effect").orElseThrow().isVisible());
        assertEquals(List.of(SpiritKillEffect.Target.PLAYERS), targets.value().selected());
    }
}
