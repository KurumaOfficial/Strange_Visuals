package dev.kuruma.hud.style4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.hud.style4.TopRowStart.Card;
import org.junit.jupiter.api.Test;

/** The top row of this layout's cards starts side by side, not on top of each other (ADR-0348). */
final class TopRowStartTest {

    /** Gui scale 1..4 on a 1920 wide window: the screen's width in GUI units and the reference unit's size. */
    private static final int[] SCREENS = {1920, 960, 640, 480};

    private static float scale(int screenWidth) {
        return screenWidth / 1920f;
    }

    @Test
    void cardsDoNotOverlapAtAnyGuiScale() {
        for (int screen : SCREENS) {
            float scale = scale(screen);
            Card[] cards = Card.values();
            for (int i = 0; i < cards.length - 1; i++) {
                float right = TopRowStart.x(cards[i], screen, scale) + TopRowStart.width(cards[i], scale);
                float next = TopRowStart.x(cards[i + 1], screen, scale);
                assertTrue(right <= next, cards[i] + " reaches " + right + " but " + cards[i + 1] + " starts at " + next
                    + " on a screen " + screen + " wide");
            }
        }
    }

    @Test
    void cooldownsKeepTheirSharedFirstPlace() {
        assertEquals(HudElements.COOLDOWNS.defaultX(), TopRowStart.x(Card.COOLDOWNS, 960, 0.5f));
    }

    @Test
    void keyBindsAndInventoryStandRightOfTheCentredBanners() {
        // The greeting and the lag notice are centred and about 120 wide.
        assertTrue(TopRowStart.x(Card.BINDS, 960, 0.5f) >= 480 + 60);
        assertTrue(TopRowStart.x(Card.EFFECTS, 960, 0.5f) + TopRowStart.width(Card.EFFECTS, 0.5f) <= 480 - 60);
    }

    @Test
    void theWholeRowFitsTheScreenAt1080pScaleTwo() {
        float end = TopRowStart.x(Card.INVENTORY, 960, 0.5f) + TopRowStart.width(Card.INVENTORY, 0.5f);
        // The modules list stands 105 from the right edge.
        assertTrue(end <= 960 - 105, "the row ends at " + end);
    }

    @Test
    void aCardIsKeptOnTheScreen() {
        for (int screen : SCREENS) {
            for (Card card : Card.values()) {
                float x = TopRowStart.x(card, screen, scale(screen));
                assertTrue(x >= 0 && x + TopRowStart.width(card, scale(screen)) <= screen + 0.001f, card + " off the screen " + screen);
            }
        }
    }
}
