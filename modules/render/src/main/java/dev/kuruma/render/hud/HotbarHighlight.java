package dev.kuruma.render.hud;

import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.TooltipDisplay;

/** The shared tint over an item in the player's hotbar or offhand. */
public final class HotbarHighlight {

    private static final int ENCHANTED_APPLE = 0xFFFF32;
    private static final int GOLDEN_APPLE = 0xFFFFFF;
    private static final int HEALING = 0xFF3232;

    private HotbarHighlight() {
    }

    public static void draw(GuiGraphics graphics, HotBarView view, ItemStack stack, float x, float y, long nowMillis) {
        int argb = color(view, stack, nowMillis);
        if (argb >>> 24 > 0) {
            Draw.rect(graphics, x, y, 16, 16, argb);
        }
    }

    static int color(HotBarView view, ItemStack stack, long nowMillis) {
        if (!view.highlightItems() || stack.isEmpty()) {
            return 0;
        }
        long custom = view.individualItemHighlight(stack, nowMillis);
        if (custom >= 0L) {
            return (int) custom;
        }
        int beneficial = view.beneficialPotionColor();
        int harmful = view.harmfulPotionColor();
        int potionAlpha = beneficial >= 0 || harmful >= 0 ? view.potionHighlightAlpha(nowMillis) : 0;
        return color(stack, nowMillis, beneficial, harmful, potionAlpha);
    }

    /** ARGB tint, or zero for a slot without a tint. */
    static int color(ItemStack stack, long millis, int beneficialRgb, int harmfulRgb, int potionAlpha) {
        if (stack.isEmpty()) {
            return 0;
        }
        if (stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            return pulse(ENCHANTED_APPLE, millis);
        }
        if (stack.is(Items.GOLDEN_APPLE)) {
            return pulse(GOLDEN_APPLE, millis);
        }
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        if (contents == null || !stack.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                .shows(DataComponents.POTION_CONTENTS)) {
            return 0;
        }

        boolean classify = (beneficialRgb >= 0 || harmfulRgb >= 0)
            && (stack.is(Items.POTION) || stack.is(Items.SPLASH_POTION) || stack.is(Items.LINGERING_POTION));
        int beneficial = 0;
        int harmful = 0;
        boolean healing = false;
        for (var instance : contents.getAllEffects()) {
            var effect = instance.getEffect().value();
            healing |= effect == MobEffects.INSTANT_HEALTH.value();
            if (!classify) {
                continue;
            }
            switch (effect.getCategory()) {
                case BENEFICIAL -> beneficial++;
                case HARMFUL -> harmful++;
                case NEUTRAL -> { }
            }
        }
        // In a tie, a potion with both kinds takes the beneficial tint.
        int potionRgb = beneficial > 0 && beneficial >= harmful ? beneficialRgb
            : harmful > beneficial ? harmfulRgb : -1;
        if (potionRgb >= 0) {
            return potionAlpha << 24 | potionRgb;
        }
        return healing ? pulse(HEALING, millis) : 0;
    }

    private static int pulse(int rgb, long millis) {
        double wave = (Math.sin(Math.TAU * (millis % 1000L) / 1000.0) + 1) * 0.5;
        return (int) (180 * wave) << 24 | rgb;
    }
}
