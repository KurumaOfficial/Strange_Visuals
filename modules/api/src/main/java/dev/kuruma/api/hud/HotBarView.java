package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * The hotbar drawn in place of vanilla's, with the experience level, the held item's name, the
 * action bar and, in the Bars mode, the player's status as bars.
 */
public interface HotBarView extends HudView {

    /** How health, armour, food and air are shown. */
    enum StatusMode { DEFAULT, BARS }

    StatusMode statusMode();

    /** Whether the item slots and adjacent hotbar attack indicator are visible. */
    default boolean showSlots() {
        return true;
    }

    boolean showBinds();

    /**
     * Whether the items that matter in a fight pulse in their slots: enchanted golden apples
     * yellow, golden apples white, potions of healing red (style 5's {@code ItemHelper}).
     */
    boolean highlightItems();

    boolean barsGlow();

    boolean barsText();

    boolean experienceBar();

    int selectedSlot();

    ItemStack slot(int index);

    ItemStack offhand();

    boolean rightHanded();

    /** The key of hotbar slot {@code index}, or an empty string. */
    String bind(int index);

    /** Whether the game mode has experience and status bars (not creative or spectator). */
    boolean survival();

    int experienceLevel();

    float experienceProgress();

    /** The held item's name while it is shown after switching, with its fade 0..1; else {@code null}. */
    Component heldName();

    float heldNameAlpha();

    /** The action bar message while it is shown, else {@code null}. */
    Component actionBar();

    float actionBarAlpha();

    float health();

    float maxHealth();

    float absorption();

    float maxAbsorption();

    float armor();

    float food();

    float saturation();

    float air();

    float maxAir();
}
