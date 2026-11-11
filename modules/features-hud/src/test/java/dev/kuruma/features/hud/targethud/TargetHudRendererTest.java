package dev.kuruma.features.hud.targethud;

import net.minecraft.world.item.ItemUseAnimation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TargetHudRendererTest {
    @Test
    void particleDepthFactorMatchesSoup() {
        assertEquals(1.0f, TargetHudRenderer.particleDepthFactor(0.0f), 1.0e-6);
        assertEquals(0.95f, TargetHudRenderer.particleDepthFactor(0.5f), 1.0e-6);
        assertEquals(0.9f, TargetHudRenderer.particleDepthFactor(1.0f), 1.0e-6);
    }

    @Test
    void itemUseDurationsMatchSoup() {
        assertEquals(32, TargetHudRenderer.baseUseDuration(ItemUseAnimation.EAT));
        assertEquals(32, TargetHudRenderer.baseUseDuration(ItemUseAnimation.DRINK));
        assertEquals(10, TargetHudRenderer.baseUseDuration(ItemUseAnimation.CROSSBOW));
        assertEquals(10, TargetHudRenderer.baseUseDuration(ItemUseAnimation.SPEAR));
        assertEquals(20, TargetHudRenderer.baseUseDuration(ItemUseAnimation.BOW));
        assertEquals(0, TargetHudRenderer.baseUseDuration(ItemUseAnimation.BLOCK));
        assertEquals(-1, TargetHudRenderer.baseUseDuration(ItemUseAnimation.NONE));
    }
}
