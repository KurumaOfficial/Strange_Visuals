package dev.kuruma.api.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.phys.Vec3;

/**
 * Drawing into the world each frame, after the entities and all terrain layers.
 *
 * <p>Geometry is given relative to the camera: subtract {@link Context#camera()} from world
 * positions. What a listener draws through {@link Context#buffers()} is flushed right after it, so
 * it is depth-tested against the solid world and the entities.
 */
public interface WorldRender {

    /** One frame's drawing state. */
    interface Context {

        PoseStack pose();

        MultiBufferSource buffers();

        /** The camera's position in the world. */
        Vec3 camera();

        float partialTick();

        /** A unique, nonzero number for this world pass, or zero when the caller does not provide one. */
        default long frameId() {
            return 0;
        }

        /** What the camera sees this frame, in world coordinates, for skipping what is off screen. */
        net.minecraft.client.renderer.culling.Frustum frustum();

        /**
         * Draws what was put into {@code type}'s buffer now, rather than after every listener: for an
         * effect that reads the screen right after drawing.
         */
        void flush(net.minecraft.client.renderer.rendertype.RenderType type);
    }

    interface Listener {

        void render(Context context);
    }

    /** A colour-only effect reading the main world's colour and depth before world listeners. */
    @FunctionalInterface
    interface DepthEffect {

        /** Processes the target in place, using this frame's clipping distance and camera angles. */
        void render(RenderTarget target, float far, float yaw, float pitch);
    }

    /** Submits effect models in the world's entity pass, after vanilla's entities are queued. */
    @FunctionalInterface
    interface EntityEffect {

        /** Uses the current world pose, camera and submission queue. */
        void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector);
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    /** Called by the hooks module once per frame. */
    void render(PoseStack pose, MultiBufferSource.BufferSource buffers, Vec3 camera,
                net.minecraft.client.renderer.culling.Frustum frustum, float partialTick);
}
