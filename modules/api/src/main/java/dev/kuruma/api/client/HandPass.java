package dev.kuruma.api.client;

/**
 * The moment vanilla draws the first-person hand: just before it (the depth buffer is about to be
 * cleared for the hand) and just after (the depth buffer holds the hand alone, the screen holds the
 * world and the hand). Screen effects on the hand hook in here. Every frame of a world, the hand
 * shown or not; listeners run in the order they were added; render thread.
 *
 * <p>A listener that paints each hand on its own asks for {@linkplain Listener#splitHands split
 * hands}: then each hand vanilla draws is drawn to the screen at once, and {@link Listener#handDrawn}
 * follows it, before the next hand is drawn.
 */
public interface HandPass {

    interface Listener {

        /** Before the hand is drawn: the screen holds the world without the hand. */
        default void beforeHand() {
        }

        /** After the hand is drawn. */
        void afterHand();

        /** Asked as the hands are about to be drawn: whether each hand should be drawn and reported on its own. */
        default boolean splitHands() {
            return false;
        }

        /**
         * One hand has just been drawn to the screen, its item {@code item} (empty for a bare hand);
         * only while split hands were asked for this frame.
         */
        default void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item) {
        }

        /**
         * Whether this listener filters the whole frame (ADR-0484): it is called before every other listener ahead
         * of the hand and after every other one behind it, so a hand pass that keeps and puts back a picture of the
         * scene never loses the filter, whichever of them was turned on first.
         */
        default boolean wholeFrame() {
            return false;
        }
    }

    void add(Listener listener);

    void remove(Listener listener);

    /** Called by the hooks module just before vanilla clears the depth buffer for the hand. */
    void beforeHand();

    /** Called by the hooks module once vanilla has drawn the hand and the screen effects with it. */
    void afterHand();

    /** Called by the hooks module as the hands are about to be drawn: whether a listener asks for split hands. */
    boolean splitHands();

    /** Called by the hooks module after it drew one hand to the screen, when split hands were asked for. */
    void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item);
}
