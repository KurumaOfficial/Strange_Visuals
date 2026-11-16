package dev.kuruma.api.client;

/**
 * A camera that looks around on its own while the player keeps its direction (FreeLook): mouse
 * turns go to the camera instead of the player. Client thread.
 */
public interface FreeLookCamera {

    /** The camera's yaw, degrees. */
    float yaw();

    /** The camera's pitch, degrees, -90 to 90. */
    float pitch();

    /** A mouse turn, in the units vanilla passes to {@code LocalPlayer.turn}. */
    void turn(double yawDelta, double pitchDelta);
}
