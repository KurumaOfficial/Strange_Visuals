package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class UseProgressFeatureTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void fullUseTimesFollowTheItem() {
        assertEquals(32, UseProgressFeature.fullTicks(new ItemStack(Items.GOLDEN_APPLE), null));
        assertEquals(16, UseProgressFeature.fullTicks(new ItemStack(Items.DRIED_KELP), null));
        assertEquals(40, UseProgressFeature.fullTicks(new ItemStack(Items.HONEY_BOTTLE), null));
        assertEquals(32, UseProgressFeature.fullTicks(new ItemStack(Items.POTION), null));
        assertEquals(20, UseProgressFeature.fullTicks(new ItemStack(Items.BOW), null));
        assertEquals(10, UseProgressFeature.fullTicks(new ItemStack(Items.TRIDENT), null));
        assertEquals(5, UseProgressFeature.fullTicks(new ItemStack(Items.SHIELD), null));
    }

    @Test
    void progressIsTheShareOfTheFullUseAndAUseWithoutLengthIsFull() {
        assertEquals(0, UseProgressFeature.fraction(0, 32));
        assertEquals(0.5f, UseProgressFeature.fraction(10, 20));
        assertEquals(1, UseProgressFeature.fraction(40, 20));
        assertEquals(1, UseProgressFeature.fraction(3, 0));
    }

    @Test
    void theFlashRisesToOneAndThenEnds() {
        assertTrue(UseProgressFeature.flashAt(0) > 0);
        assertEquals(0.5f, UseProgressFeature.flashAt((long) (UseProgressFeature.FLASH * 500)), 1e-4f);
        assertEquals(0, UseProgressFeature.flashAt((long) (UseProgressFeature.FLASH * 1000)));
        assertEquals(0, UseProgressFeature.flashAt(10_000));
    }

    @Test
    void theScaleIsTheReferenceRangeAndNothingShowsBeforeAUse() {
        var feature = new UseProgressFeature();
        var scale = (FloatSetting) feature.setting("scale").orElseThrow();
        assertEquals(1.0f, scale.get());
        assertEquals(0.8f, scale.min());
        assertEquals(2.0f, scale.max());
        assertFalse(feature.hasContent());
        assertTrue(feature.item().isEmpty());
        assertEquals("useprogress", HudElements.USE_PROGRESS.id());
    }
}
