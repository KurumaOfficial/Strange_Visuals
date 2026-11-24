package dev.kuruma.core.client;

import dev.kuruma.api.client.WorldProjection;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

/** Projects with the view and projection matrices of the last world frame, set by the hooks module. */
public final class WorldProjectionImpl implements WorldProjection {

    private final Matrix4f combined = new Matrix4f();
    private final Matrix4f inverse = new Matrix4f();
    private final Vector4f point = new Vector4f();
    private Vec3 camera;
    private boolean inverseReady;

    @Override
    public void frame(Matrix4f view, Matrix4f projection, Vec3 camera) {
        combined.set(projection).mul(view);
        this.camera = camera;
        inverseReady = false;
    }

    @Override
    public boolean lastFrame(Matrix4f viewProjection, org.joml.Vector3d cameraOut) {
        if (camera == null) {
            return false;
        }
        viewProjection.set(combined);
        cameraOut.set(camera.x, camera.y, camera.z);
        return true;
    }

    @Override
    public boolean project(double x, double y, double z, Vector3f out) {
        if (camera == null) {
            return false;
        }
        point.set((float) (x - camera.x), (float) (y - camera.y), (float) (z - camera.z), 1).mul(combined);
        if (point.w <= 0) {
            return false;
        }
        var window = Minecraft.getInstance().getWindow();
        float ndcX = point.x / point.w;
        float ndcY = point.y / point.w;
        out.set((ndcX + 1) / 2 * window.getGuiScaledWidth(), (1 - ndcY) / 2 * window.getGuiScaledHeight(),
            (point.z / point.w + 1) / 2);
        return true;
    }

    @Override
    public boolean unprojectRelative(float x, float y, float depth, Vector3f out) {
        if (camera == null) {
            return false;
        }
        if (!inverseReady) {
            combined.invert(inverse);
            inverseReady = true;
        }
        var window = Minecraft.getInstance().getWindow();
        point.set(2 * x / window.getGuiScaledWidth() - 1, 1 - 2 * y / window.getGuiScaledHeight(),
            2 * depth - 1, 1).mul(inverse);
        if (!(point.w > 0) || !point.isFinite()) {
            return false;
        }
        out.set(point.x / point.w, point.y / point.w, point.z / point.w);
        return out.isFinite();
    }
}
