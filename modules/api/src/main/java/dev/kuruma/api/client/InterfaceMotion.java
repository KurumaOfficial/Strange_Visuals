package dev.kuruma.api.client;

import org.joml.Matrix3x2f;

/**
 * Opening and closing motion of vanilla's interface (BetterMinecraft): the player list unfolds and
 * folds, the chat screen rises, new chat lines slide in, and the third-person camera backs off
 * instead of jumping. Client thread.
 */
public interface InterfaceMotion {

    /** Whether the player list is still folding away after its key was let go. */
    boolean tabClosing();

    /** Applies the player list's motion to its pose; leaves it alone once the list is open. */
    void transformTab(Matrix3x2f pose, int screenWidth);

    /** Applies the chat screen's motion to its pose; leaves it alone once the chat is open. */
    void transformChat(Matrix3x2f pose, int screenHeight);

    /** How far left a chat line sits while sliding in, in GUI units, by its age in ticks. */
    int chatLineOffset(int ageTicks, boolean endOfEntry);

    /** The share of the third-person camera distance, 0 to 1, while it backs off. */
    float cameraDistance();
}
