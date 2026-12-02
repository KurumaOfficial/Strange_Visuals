package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/** The worn armour, boots first, placed beside the hotbar on the side of the free hand. */
public interface ArmorView extends HudView {

    int SLOTS = 4;

    /** How style 6 shows what is left of a piece: the item bar, the points left, the percentage or nothing. */
    enum Durability { BAR, NUMBERS, PERCENT, HIDDEN }

    default Durability style6Durability() {
        return Durability.BAR;
    }

    /** Whether style 7 writes the points left of each piece over it, in green, yellow or red. */
    default boolean showDamage() {
        return true;
    }

    /** Whether the four pieces stand in a column instead of a row. */
    default boolean vertical() {
        return false;
    }

    /** Whether the panel or the hotbar slices behind the pieces are drawn. */
    default boolean background() {
        return true;
    }

    /** Armour in slot {@code index}: 0 boots, 1 leggings, 2 chestplate, 3 helmet. */
    ItemStack stack(int index);

    /** Whether the player's main hand is the right one; the armour goes on the other side. */
    boolean rightHanded();

    /** Whether the hotbar is the client's own; the armour then sits in a panel level with it. */
    boolean styledHotbar();

    @Override
    default boolean hasContent() {
        for (int i = 0; i < SLOTS; i++) {
            if (!stack(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
