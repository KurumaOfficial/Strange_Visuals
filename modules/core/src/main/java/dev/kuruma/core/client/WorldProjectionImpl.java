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
    private final Vector4f point = new Vector4f();
    private Vec3 camera;

    @Override
    public void frame(Matrix4f view, Matrix4f projection, Vec3 camera) {
        combined.set(projection).mul(view);
        this.camera = camera;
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
}
