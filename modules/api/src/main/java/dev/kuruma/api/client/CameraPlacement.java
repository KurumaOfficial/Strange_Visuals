package dev.kuruma.api.client;

import net.minecraft.client.Camera;
import org.joml.Vector3dc;

/** Proposes a third-person camera pose; the vanilla camera clips the displacement before applying it. */
public interface CameraPlacement {

    /** Updates from the vanilla eye position and rotation before any third-person displacement. */
    void update(Camera camera, float vanillaDistance);

    /** Desired position in world coordinates, valid until the next update. */
    Vector3dc position();

    float yaw();

    float pitch();

    /** Forgets the previous third-person camera when the player goes back to first person. */
    void reset();
}
