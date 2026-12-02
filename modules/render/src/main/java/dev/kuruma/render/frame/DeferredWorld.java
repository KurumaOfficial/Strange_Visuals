package dev.kuruma.render.frame;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.WorldRender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PerspectiveProjectionMatrixBuffer;
import org.joml.Matrix4f;

/**
 * Puts back the state the main pass draws the world with, so that the mod's own world drawing can be done later in
 * the frame, after the late blur (ADR-0379): the view matrix on the model-view stack, the world's projection and the
 * world's fog. The matrices and the fog are noted while the world's main pass runs, and only while somebody holds the
 * drawing back; a frame without a request copies nothing and creates nothing.
 */
public final class DeferredWorld implements AutoCloseable {

    private static final DeferredWorld INSTANCE = new DeferredWorld();

    private final Matrix4f view = new Matrix4f();
    private final Matrix4f projection = new Matrix4f();
    private final PoseStack pose = new PoseStack();
    private GpuBufferSlice fog;
    private boolean noted;
    private PerspectiveProjectionMatrixBuffer projectionBuffer;

    private DeferredWorld() {
    }

    public static DeferredWorld instance() {
        return INSTANCE;
    }

    /** Notes the world's matrices as the frame starts. Called only while the drawing is held back. */
    public void matrices(Matrix4f view, Matrix4f projection) {
        this.view.set(view);
        this.projection.set(projection);
        noted = true;
    }

    /** Notes the fog the main pass draws with; called from the main pass, where it is set. */
    public void fog() {
        fog = RenderSystem.getShaderFog();
    }

    /**
     * Draws the frame {@code world} holds with the world's state and puts the state back as it was.
     *
     * @return {@code false} when nothing was held or the matrices of the frame were not noted
     */
    public boolean draw(WorldRender world) {
        if (!noted) {
            world.dropHeld();
            return false;
        }
        noted = false;
        if (projectionBuffer == null) {
            projectionBuffer = new PerspectiveProjectionMatrixBuffer("Kuruma deferred world");
        }
        GpuBufferSlice savedProjection = RenderSystem.getProjectionMatrixBuffer();
        ProjectionType savedType = RenderSystem.getProjectionType();
        GpuBufferSlice savedFog = RenderSystem.getShaderFog();
        RenderSystem.getModelViewStack().pushMatrix().mul(view);
        RenderSystem.setProjectionMatrix(projectionBuffer.getBuffer(projection), ProjectionType.PERSPECTIVE);
        if (fog != null) {
            RenderSystem.setShaderFog(fog);
        }
        try {
            return world.renderHeld(pose, Minecraft.getInstance().renderBuffers().bufferSource());
        } finally {
            RenderSystem.getModelViewStack().popMatrix();
            if (savedProjection != null) {
                RenderSystem.setProjectionMatrix(savedProjection, savedType);
            }
            if (savedFog != null) {
                RenderSystem.setShaderFog(savedFog);
            }
        }
    }

    /** Frees the projection buffer; it is made again when a frame is next held. */
    @Override
    public void close() {
        if (projectionBuffer != null) {
            projectionBuffer.close();
            projectionBuffer = null;
        }
        fog = null;
        noted = false;
    }
}
