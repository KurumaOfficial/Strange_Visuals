package ru.method.linkenvisuals.utils.world;

import ru.method.linkenvisuals.api.mixins.accessors.IGameRenderer;
import ru.method.linkenvisuals.utils.Wrapper;
import lombok.experimental.UtilityClass;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

import com.mojang.blaze3d.systems.RenderSystem;

import java.util.concurrent.atomic.AtomicReference;

@UtilityClass
public class WorldUtils implements Wrapper {

    public final AtomicReference<Matrix4f> lastWorld = new AtomicReference<>(new Matrix4f());
    public final AtomicReference<Matrix4f> lastProj = new AtomicReference<>(new Matrix4f());
    public final AtomicReference<Matrix4f> lastModelView = new AtomicReference<>(new Matrix4f());

    private static final ThreadLocal<ProjectCache> PROJECT_CACHE = ThreadLocal.withInitial(ProjectCache::new);

    private static final class ProjectCache {
        private final int[] viewport = new int[4];
        private final Vector3f target = new Vector3f();
        private final Vector4f coords = new Vector4f();
        private final Matrix4f combined = new Matrix4f();
        private int viewportWidth = -1;
        private int viewportHeight = -1;
    }

    public Vec3d getPosition(Vec3d pos) {
        RenderSystem.assertOnRenderThread();
        Camera camera = mc.getEntityRenderDispatcher().camera;

        ProjectCache cache = PROJECT_CACHE.get();
        // glGetIntegerv — синхронный запрос к драйверу; вьюпорт равен фреймбуферу, перечитываем только при ресайзе.
        int fbWidth = mc.getWindow().getFramebufferWidth();
        int fbHeight = mc.getWindow().getFramebufferHeight();
        if (cache.viewportWidth != fbWidth || cache.viewportHeight != fbHeight) {
            GL11.glGetIntegerv(GL11.GL_VIEWPORT, cache.viewport);
            cache.viewportWidth = fbWidth;
            cache.viewportHeight = fbHeight;
        }

        double deltaX = pos.x - camera.getPos().x;
        double deltaY = pos.y - camera.getPos().y;
        double deltaZ = pos.z - camera.getPos().z;

        Matrix4f worldMatrix = lastWorld.get();
        Matrix4f projMatrix = lastProj.get();
        Matrix4f modelMatrix = lastModelView.get();

        cache.coords.set((float) deltaX, (float) deltaY, (float) deltaZ, 1f).mul(worldMatrix);
        cache.combined.set(projMatrix).mul(modelMatrix).project(cache.coords.x(), cache.coords.y(), cache.coords.z(), cache.viewport, cache.target);

        double scaleFactor = mc.getWindow().getScaleFactor();
        return new Vec3d(cache.target.x / scaleFactor, (mc.getWindow().getHeight() - cache.target.y) / scaleFactor, cache.target.z);
    }

    public double getScale(Vec3d position, double size) {
        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        double distance = cam.distanceTo(position);
        double fov = ((IGameRenderer) mc.gameRenderer).getFov$drug(mc.gameRenderer.getCamera(), mc.getRenderTickCounter().getTickDelta(true), true);
        return Math.max(10f, 1000 / distance) * (size / 30f) / (fov == 70 ? 1 : fov / 70.0f);
    }
}
