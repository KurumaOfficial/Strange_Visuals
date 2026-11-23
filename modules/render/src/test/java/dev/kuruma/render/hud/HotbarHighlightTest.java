package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HotbarHighlightTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void pulsesTheReferencesThreeKindsOfItem() {
        assertEquals(0xFFFF32, HotbarHighlight.color(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE)));
        assertEquals(0xFFFFFF, HotbarHighlight.color(new ItemStack(Items.GOLDEN_APPLE)));
        ItemStack healing = new ItemStack(Items.SPLASH_POTION);
        healing.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.STRONG_HEALING));
        assertEquals(0xFF3232, HotbarHighlight.color(healing));
        ItemStack swiftness = new ItemStack(Items.POTION);
        swiftness.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.SWIFTNESS));
        assertEquals(-1, HotbarHighlight.color(swiftness));
        assertEquals(-1, HotbarHighlight.color(new ItemStack(Items.APPLE)));
        assertEquals(-1, HotbarHighlight.color(ItemStack.EMPTY));
    }
}
