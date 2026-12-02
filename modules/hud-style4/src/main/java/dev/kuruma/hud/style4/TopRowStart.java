package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElements;
import net.minecraft.client.Minecraft;

/**
 * Where the top row of cards stands until the user moves them (ADR-0348): cooldowns, effects, key binds
 * and the inventory, side by side. The elements' shared first places are 90 apart, which suits the
 * narrow cards of the other layouts; this layout's lists are {@link Look#LIST_WIDTH} reference units
 * wide (122 GUI units at 1080p with scale 2), so they lay over each other and the one drawn last hid the
 * names of the one before. Here each card starts after the one before it, and the key binds, with the
 * inventory after them, begin right of the centre, where the greeting and the lag notice are drawn.
 */
final class TopRowStart {

    /** The cards in the order they stand. */
    enum Card { COOLDOWNS, EFFECTS, BINDS, INVENTORY }

    /** Air between two cards, in GUI units. */
    static final float GAP = 6;
    /** Half the width the centred banners use, plus a little air, in GUI units. */
    static final float BANNER_HALF = 66;
    private TopRowStart() {
    }

    /** Asks for the card's first place (the top of the shared first place, the left edge computed here). */
    static void place(HudBox box, Card card) {
        var window = Minecraft.getInstance().getWindow();
        float top = switch (card) {
            case COOLDOWNS -> HudElements.COOLDOWNS.defaultY();
            case EFFECTS -> HudElements.POTIONS.defaultY();
            case BINDS -> HudElements.HOT_KEYS.defaultY();
            case INVENTORY -> HudElements.INVENTORY.defaultY();
        };
        box.startAt(x(card, window.getGuiScaledWidth(), Look.scale()), top);
    }

    /** A card's width in GUI units; {@code scale} is {@link Look#scale()}. */
    static float width(Card card, float scale) {
        return (card == Card.INVENTORY ? InventoryRenderer.WIDTH : Look.LIST_WIDTH) * scale;
    }

    /** The left edge of a card on a screen {@code screenWidth} GUI units wide; the card is kept on the screen. */
    static float x(Card card, int screenWidth, float scale) {
        float cooldowns = HudElements.COOLDOWNS.defaultX();
        float effects = cooldowns + width(Card.COOLDOWNS, scale) + GAP;
        float binds = Math.max(effects + width(Card.EFFECTS, scale) + GAP, screenWidth / 2f + BANNER_HALF);
        float x = switch (card) {
            case COOLDOWNS -> cooldowns;
            case EFFECTS -> effects;
            case BINDS -> binds;
            case INVENTORY -> binds + width(Card.BINDS, scale) + GAP;
        };
        return Math.max(0, Math.min(x, screenWidth - width(card, scale)));
    }
}
