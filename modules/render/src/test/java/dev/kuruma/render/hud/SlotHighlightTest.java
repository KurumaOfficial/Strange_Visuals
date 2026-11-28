package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.hud.ItemHighlightView;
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

class SlotHighlightTest {

    private static final int GREEN = 0x64FF64;
    private static final int RED = 0xFF6464;

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void legacyShimmerStaysOverApplesAndHealingPotionsWithoutTintingTheSlot() {
        var legacy = view(true, -1, -1, 0, -1L);
        ItemStack healing = PotionContents.createItemStack(Items.SPLASH_POTION, Potions.STRONG_HEALING);
        assertEquals(0xB4FFFF32, SlotHighlight.pulse(legacy, new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), 250));
        assertEquals(0xB4FFFFFF, SlotHighlight.pulse(legacy, new ItemStack(Items.GOLDEN_APPLE), 250));
        assertEquals(0xB4FF3232, SlotHighlight.pulse(legacy, healing, 250));
        assertEquals(0, SlotHighlight.pulse(legacy, PotionContents.createItemStack(Items.POTION, Potions.SWIFTNESS), 250));
        assertEquals(0, SlotHighlight.pulse(legacy, new ItemStack(Items.APPLE), 250));
        assertEquals(0, SlotHighlight.pulse(legacy, ItemStack.EMPTY, 250));
        // A profile from before the shared palette only had the pulse: containers and the card stay clear.
        assertEquals(0, SlotHighlight.tint(legacy, new ItemStack(Items.GOLDEN_APPLE), 250));
        assertEquals(0, SlotHighlight.tint(legacy, healing, 250));
    }

    @Test
    void disabledHighlightsAndTheEmptyViewDrawNothing() {
        ItemStack poison = PotionContents.createItemStack(Items.POTION, Potions.POISON);
        ItemStack pearl = new ItemStack(Items.ENDER_PEARL);
        var off = view(false, GREEN, RED, 170, 0xFF00FF96L);
        assertEquals(0, SlotHighlight.tint(off, poison, 250));
        assertEquals(0, SlotHighlight.tint(off, pearl, 250));
        assertEquals(0, SlotHighlight.pulse(off, new ItemStack(Items.GOLDEN_APPLE), 250));
        assertEquals(0, SlotHighlight.tint(ItemHighlightView.NONE, poison, 250));
        assertEquals(0, SlotHighlight.pulse(ItemHighlightView.NONE, new ItemStack(Items.GOLDEN_APPLE), 250));
    }

    @Test
    void anItemsOwnTintComesFirstAndSilencesTheShimmer() {
        var custom = view(true, GREEN, RED, 170, 0x80FFD700L);
        ItemStack apple = new ItemStack(Items.GOLDEN_APPLE);
        assertEquals(0x80FFD700, SlotHighlight.tint(custom, apple, 250));
        assertEquals(0, SlotHighlight.pulse(custom, apple, 250));
        ItemStack poison = PotionContents.createItemStack(Items.SPLASH_POTION, Potions.POISON);
        assertEquals(0x80FFD700, SlotHighlight.tint(custom, poison, 250));
        var transparent = view(true, -1, -1, 0, 0x00FFD700L);
        assertEquals(0, SlotHighlight.tint(transparent, apple, 250) >>> 24);
        assertEquals(0, SlotHighlight.pulse(transparent, apple, 250));
    }

    @Test
    void potionTintUsesIndependentColorsAndAlpha() {
        ItemStack healing = PotionContents.createItemStack(Items.SPLASH_POTION, Potions.STRONG_HEALING);
        ItemStack poison = PotionContents.createItemStack(Items.LINGERING_POTION, Potions.POISON);
        assertEquals(0xAA64FF64, SlotHighlight.tint(view(true, GREEN, RED, 170, -1L), healing, 250));
        assertEquals(0x32FF6464, SlotHighlight.tint(view(true, GREEN, RED, 50, -1L), poison, 250));
        assertEquals(0, SlotHighlight.tint(view(true, GREEN, -1, 170, -1L), poison, 250));
        // A transparent category tint still claims the potion, so the healing pulse stays off.
        var clear = view(true, GREEN, -1, 0, -1L);
        assertEquals(0, SlotHighlight.tint(clear, healing, 250) >>> 24);
        assertEquals(0, SlotHighlight.pulse(clear, healing, 250));
        var harmfulOnly = view(true, -1, RED, 170, -1L);
        assertEquals(0, SlotHighlight.tint(harmfulOnly, healing, 250));
        assertEquals(0xB4FF3232, SlotHighlight.pulse(harmfulOnly, healing, 250));
    }

    @Test
    void mixedPotionsFavorTheMajorityAndThenTheBeneficialEffects() {
        var speed = new MobEffectInstance(MobEffects.SPEED, 100);
        var poison = new MobEffectInstance(MobEffects.POISON, 100);
        var slowness = new MobEffectInstance(MobEffects.SLOWNESS, 100);
        var glowing = new MobEffectInstance(MobEffects.GLOWING, 100);
        assertEquals(0xAA64FF64L, SlotHighlight.potionTint(effects(Items.POTION, speed, poison), GREEN, RED, 170));
        assertEquals(0xAAFF6464L, SlotHighlight.potionTint(effects(Items.POTION, speed, poison, slowness), GREEN, RED, 170));
        assertEquals(0xAAFF6464L, SlotHighlight.potionTint(effects(Items.SPLASH_POTION, poison, glowing), GREEN, RED, 170));
        assertEquals(-1L, SlotHighlight.potionTint(effects(Items.POTION, glowing), GREEN, RED, 170));
        assertEquals(-1L, SlotHighlight.potionTint(PotionContents.createItemStack(Items.POTION, Potions.WATER), GREEN, RED, 170));
        assertEquals(-1L, SlotHighlight.potionTint(effects(Items.APPLE, speed), GREEN, RED, 170));
        assertEquals(-1L, SlotHighlight.potionTint(effects(Items.TIPPED_ARROW, speed), GREEN, RED, 170));
        assertEquals(0xFF64FF64L, SlotHighlight.potionTint(effects(Items.LINGERING_POTION, speed), GREEN, RED, 255));
    }

    @Test
    void hiddenPotionEffectsDoNotExposeTheirCategoryOrTheHealingShimmer() {
        ItemStack healing = PotionContents.createItemStack(Items.POTION, Potions.HEALING);
        healing.set(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.POTION_CONTENTS, true));
        var all = view(true, GREEN, RED, 170, -1L);
        assertEquals(0, SlotHighlight.tint(all, healing, 250));
        assertEquals(0, SlotHighlight.pulse(all, healing, 250));
    }

    /** A view whose individual tint applies to every item, or to none with {@code custom} -1. */
    private static ItemHighlightView view(boolean enabled, int beneficial, int harmful, int alpha, long custom) {
        return new ItemHighlightView() {
            @Override
            public boolean highlightItems() {
                return enabled;
            }

            @Override
            public long individualItemHighlight(ItemStack stack, long millis) {
                return enabled ? custom : -1L;
            }

            @Override
            public int beneficialPotionColor() {
                return beneficial;
            }

            @Override
            public int harmfulPotionColor() {
                return harmful;
            }

            @Override
            public int potionHighlightAlpha(long millis) {
                return alpha;
            }
        };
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
