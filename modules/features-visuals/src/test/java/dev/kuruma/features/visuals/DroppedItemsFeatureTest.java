package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class DroppedItemsFeatureTest {

    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void marksReferenceValuablesAndShowsCountOnlyForStacks() {
        assertTrue(DroppedItemsFeature.valuable(new ItemStack(Items.DIAMOND)));
        assertTrue(DroppedItemsFeature.valuable(new ItemStack(Items.NETHERITE_CHESTPLATE)));
        assertFalse(DroppedItemsFeature.valuable(new ItemStack(Items.COBBLESTONE)));
        assertEquals("Diamond", DroppedItemsFeature.label("Diamond", 1));
        assertEquals("Diamond ×12", DroppedItemsFeature.label("Diamond", 12));
    }
}
