package dev.kuruma.api.client;

/**
 * Takes the mouse's turns away from the player and the free-look camera while a feature's own
 * pointer is open (a selection wheel), set through {@link OverrideSlots#LOOK_CAPTURE}.
 */
@FunctionalInterface
public interface LookCapture {

    /** A mouse turn, in the units vanilla passes to {@code LocalPlayer.turn}. */
    void turn(double yawDelta, double pitchDelta);
}
