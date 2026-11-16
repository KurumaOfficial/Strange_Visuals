package dev.kuruma.api.client;

import java.util.function.IntPredicate;

/**
 * Key presses in the game while no screen is open, for features that act on a key of their own.
 * A listener gets the GLFW code of each fresh press after the menu key and the feature toggle keys
 * have had their turn, and returns whether it acted on it; the first that does takes the press away
 * from vanilla and from the listeners after it.
 */
public interface KeyPresses {

    void addListener(IntPredicate listener);

    void removeListener(IntPredicate listener);
}
