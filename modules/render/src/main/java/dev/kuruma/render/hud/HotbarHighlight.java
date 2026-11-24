package dev.kuruma.render.hud;

import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

/**
 * Style 5's {@code ItemHelper}: a square over a hot bar item that matters in a fight, pulsing once
 * a second between clear and 180 of 255 - enchanted golden apples yellow, golden apples white,
 * potions of healing (any kind) red. Every HUD style's hot bar draws it after the item.
 */
public final class HotbarHighlight {

    private static final int ENCHANTED_APPLE = 0xFFFF32;
    private static final int GOLDEN_APPLE = 0xFFFFFF;
    private static final int HEALING = 0xFF3232;

    private HotbarHighlight() {
    }

    /** Draws the pulse over the 16-unit item at ({@code x}, {@code y}) when it is one of those items. */
    public static void draw(GuiGraphics graphics, ItemStack stack, float x, float y, long nowMillis) {
        int rgb = color(stack);
        if (rgb < 0) {
            return;
        }
        double wave = (Math.sin(Math.TAU * (nowMillis % 1000L) / 1000.0) + 1) / 2;
        int alpha = (int) (180 * wave);
        if (alpha > 0) {
            Draw.rect(graphics, x, y, 16, 16, alpha << 24 | rgb);
        }
    }

    /** The pulse colour of the item, RGB, or -1 for none. */
    static int color(ItemStack stack) {
        if (stack.isEmpty()) {
            return -1;
        }
        if (stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            return ENCHANTED_APPLE;
        }
        if (stack.is(Items.GOLDEN_APPLE)) {
            return GOLDEN_APPLE;
        }
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        if (contents != null) {
            for (var effect : contents.getAllEffects()) {
                if (effect.getEffect().value() == MobEffects.INSTANT_HEALTH.value()) {
                    return HEALING;
                }
            }
        }
        return -1;
    }
}
