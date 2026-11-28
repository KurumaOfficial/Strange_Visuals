package dev.kuruma.render.hud;

import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.TooltipDisplay;

/**
 * The item highlights of a slot (ADR-0160), in two layers. The tint (an item's own colour, else the
 * colour of its potion's category) lies under the item wherever slots are drawn: the hot bar and the
 * offhand, the Inventory card and open containers. The hot bar alone pulses over apples and healing
 * potions without a tint, above the item and below its count, durability and cooldown.
 */
public final class SlotHighlight {

    private static final int ENCHANTED_APPLE = 0xFFFF32;
    private static final int GOLDEN_APPLE = 0xFFFFFF;
    private static final int HEALING = 0xFF3232;
    private static final int SIZE = 16;

    private SlotHighlight() {
    }

    /** The tint under an item at a HUD point, faded with its card; call before the item. */
    public static void under(GuiGraphics graphics, ItemHighlightView view, ItemStack stack, float x, float y,
                             float opacity, long millis) {
        int argb = Argb.fade(tint(view, stack, millis), opacity);
        if (argb >>> 24 > 0) {
            Draw.rect(graphics, x, y, SIZE, SIZE, argb);
        }
    }

    /** The tint under an item in a container slot, on vanilla's pixel grid; call before the item. */
    public static void underSlot(GuiGraphics graphics, ItemHighlightView view, ItemStack stack, int x, int y, long millis) {
        int argb = tint(view, stack, millis);
        if (argb >>> 24 > 0) {
            graphics.fill(x, y, x + SIZE, y + SIZE, argb);
        }
    }

    /** The hot bar's pulse over an item without a tint; call after the item and before its decorations. */
    public static void over(GuiGraphics graphics, ItemHighlightView view, ItemStack stack, float x, float y, long millis) {
        int argb = pulse(view, stack, millis);
        if (argb >>> 24 > 0) {
            Draw.rect(graphics, x, y, SIZE, SIZE, argb);
        }
    }

    /** ARGB of the tint under the item (its alpha may be zero), or zero without a tint rule. */
    static int tint(ItemHighlightView view, ItemStack stack, long millis) {
        long tint = rule(view, stack, millis);
        return tint < 0L ? 0 : (int) tint;
    }

    /** ARGB of the pulse over the item, or zero; an item with a tint rule never pulses. */
    static int pulse(ItemHighlightView view, ItemStack stack, long millis) {
        if (!view.highlightItems() || stack.isEmpty() || rule(view, stack, millis) >= 0L) {
            return 0;
        }
        return pulse(stack, millis);
    }

    /** The tint as unsigned ARGB, even when transparent, or -1 when no rule tints the item. */
    private static long rule(ItemHighlightView view, ItemStack stack, long millis) {
        if (!view.highlightItems() || stack.isEmpty()) {
            return -1L;
        }
        long custom = view.individualItemHighlight(stack, millis);
        if (custom >= 0L) {
            return custom;
        }
        int beneficial = view.beneficialPotionColor();
        int harmful = view.harmfulPotionColor();
        if (beneficial < 0 && harmful < 0) {
            return -1L;
        }
        return potionTint(stack, beneficial, harmful, view.potionHighlightAlpha(millis));
    }

    /**
     * The tint of a drinkable, splash or lingering potion by the category most of its effects have,
     * a tie going to the beneficial one, as unsigned ARGB; -1 for other items, potions without
     * effects, hidden effects and categories without a colour.
     */
    static long potionTint(ItemStack stack, int beneficialRgb, int harmfulRgb, int alpha) {
        if (!stack.is(Items.POTION) && !stack.is(Items.SPLASH_POTION) && !stack.is(Items.LINGERING_POTION)) {
            return -1L;
        }
        PotionContents contents = shownContents(stack);
        if (contents == null) {
            return -1L;
        }
        int beneficial = 0;
        int harmful = 0;
        for (var instance : contents.getAllEffects()) {
            switch (instance.getEffect().value().getCategory()) {
                case BENEFICIAL -> beneficial++;
                case HARMFUL -> harmful++;
                case NEUTRAL -> { }
            }
        }
        int rgb = beneficial > 0 && beneficial >= harmful ? beneficialRgb
            : harmful > beneficial ? harmfulRgb : -1;
        return rgb < 0 ? -1L : Integer.toUnsignedLong(alpha << 24 | rgb);
    }

    /** The hot bar's pulse for apples and items whose shown effects heal instantly, or zero. */
    static int pulse(ItemStack stack, long millis) {
        if (stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            return pulse(ENCHANTED_APPLE, millis);
        }
        if (stack.is(Items.GOLDEN_APPLE)) {
            return pulse(GOLDEN_APPLE, millis);
        }
        PotionContents contents = shownContents(stack);
        if (contents != null) {
            for (var instance : contents.getAllEffects()) {
                if (instance.getEffect().value() == MobEffects.INSTANT_HEALTH.value()) {
                    return pulse(HEALING, millis);
                }
            }
        }
        return 0;
    }

    /** The potion contents the tooltip shows, or {@code null}: hidden effects reveal nothing. */
    private static PotionContents shownContents(ItemStack stack) {
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        if (contents == null || !stack.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                .shows(DataComponents.POTION_CONTENTS)) {
            return null;
        }
        return contents;
    }

    private static int pulse(int rgb, long millis) {
        double wave = (Math.sin(Math.TAU * (millis % 1000L) / 1000.0) + 1) * 0.5;
        return (int) (180 * wave) << 24 | rgb;
    }
}
