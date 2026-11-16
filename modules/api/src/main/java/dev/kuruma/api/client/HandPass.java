package dev.kuruma.api.client;

/**
 * The moment vanilla draws the first-person hand: just before it (the depth buffer is about to be
 * cleared for the hand) and just after (the depth buffer holds the hand alone, the screen holds the
 * world and the hand). Screen effects on the hand hook in here. Every frame of a world, the hand
 * shown or not; listeners run in the order they were added; render thread.
 */
public interface HandPass {

    interface Listener {

        /** Before the hand is drawn: the screen holds the world without the hand. */
        default void beforeHand() {
        }

        /** After the hand is drawn. */
        void afterHand();
    }

    void add(Listener listener);

    void remove(Listener listener);

    /** Called by the hooks module just before vanilla clears the depth buffer for the hand. */
    void beforeHand();

    /** Called by the hooks module once vanilla has drawn the hand and the screen effects with it. */
    void afterHand();
}
