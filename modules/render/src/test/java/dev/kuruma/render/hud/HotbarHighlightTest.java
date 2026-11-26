package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.TooltipDisplay;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HotbarHighlightTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void legacyTintsStillAnimateForApplesAndHealingPotions() {
        assertEquals(0xB4FFFF32, legacyColor(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE)));
        assertEquals(0xB4FFFFFF, legacyColor(new ItemStack(Items.GOLDEN_APPLE)));
        assertEquals(0xB4FF3232, legacyColor(PotionContents.createItemStack(Items.SPLASH_POTION, Potions.STRONG_HEALING)));
        assertEquals(0, legacyColor(PotionContents.createItemStack(Items.POTION, Potions.SWIFTNESS)));
        assertEquals(0, legacyColor(new ItemStack(Items.APPLE)));
        assertEquals(0, legacyColor(ItemStack.EMPTY));
    }

    @Test
    void potionTintUsesIndependentColorsAndAlpha() {
        ItemStack healing = PotionContents.createItemStack(Items.SPLASH_POTION, Potions.STRONG_HEALING);
        ItemStack poison = PotionContents.createItemStack(Items.LINGERING_POTION, Potions.POISON);
        assertEquals(0xAA64FF64, HotbarHighlight.color(healing, 250, 0x64FF64, 0xFF6464, 170));
        assertEquals(0x32FF6464, HotbarHighlight.color(poison, 250, 0x64FF64, 0xFF6464, 50));
        assertEquals(0, HotbarHighlight.color(poison, 250, 0x64FF64, -1, 170));
        assertEquals(0, HotbarHighlight.color(healing, 250, 0x64FF64, -1, 0) >>> 24);
        assertEquals(0xB4FF3232, HotbarHighlight.color(healing, 250, -1, 0xFF6464, 170));
    }

    @Test
    void mixedPotionsFavorTheMajorityAndThenTheBeneficialEffects() {
        var speed = new MobEffectInstance(MobEffects.SPEED, 100);
        var poison = new MobEffectInstance(MobEffects.POISON, 100);
        var slowness = new MobEffectInstance(MobEffects.SLOWNESS, 100);
        ItemStack tie = effects(Items.POTION, speed, poison);
        ItemStack mostlyHarmful = effects(Items.POTION, speed, poison, slowness);
        ItemStack water = PotionContents.createItemStack(Items.POTION, Potions.WATER);
        ItemStack nonPotion = effects(Items.APPLE, speed);
        assertEquals(0xAA64FF64, HotbarHighlight.color(tie, 250, 0x64FF64, 0xFF6464, 170));
        assertEquals(0xAAFF6464, HotbarHighlight.color(mostlyHarmful, 250, 0x64FF64, 0xFF6464, 170));
        assertEquals(0, HotbarHighlight.color(water, 250, 0x64FF64, 0xFF6464, 170));
        assertEquals(0, HotbarHighlight.color(nonPotion, 250, 0x64FF64, 0xFF6464, 170));
    }

    @Test
    void hiddenPotionEffectsDoNotExposeTheirCategoryOrTheLegacyHealingTint() {
        ItemStack healing = PotionContents.createItemStack(Items.POTION, Potions.HEALING);
        healing.set(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.POTION_CONTENTS, true));
        assertEquals(0, HotbarHighlight.color(healing, 250, 0x64FF64, 0xFF6464, 170));
        assertEquals(0, legacyColor(healing));
    }

    private static int legacyColor(ItemStack stack) {
        return HotbarHighlight.color(stack, 250, -1, -1, 0);
    }

    private static ItemStack effects(Item item, MobEffectInstance... effects) {
        PotionContents contents = PotionContents.EMPTY;
        for (MobEffectInstance effect : effects) {
            contents = contents.withEffectAdded(effect);
        }
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponents.POTION_CONTENTS, contents);
        return stack;
    }
}
