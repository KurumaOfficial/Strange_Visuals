package dev.kuruma.api.client;

import org.joml.Vector3f;

/**
 * Where a point of the world appears on screen this frame, with the camera and projection the
 * world was drawn with. Render thread.
 */
public interface WorldProjection {

    /**
     * Projects a world point into GUI-scaled screen coordinates.
     *
     * @param out receives x and y in GUI units and z, the depth (0 at the near plane, 1 at the far one)
     * @return {@code false} when the point is behind the camera or no world frame has been drawn
     */
    boolean project(double x, double y, double z, Vector3f out);

    /** Called by the hooks module as the world starts drawing, with that frame's matrices. */
    void frame(org.joml.Matrix4f view, org.joml.Matrix4f projection, net.minecraft.world.phys.Vec3 camera);
}
