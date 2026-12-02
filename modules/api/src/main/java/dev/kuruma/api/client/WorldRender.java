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

    // --- drawing after the late blur (ADR-0379) ------------------------------------------------

    /**
     * Asks that the listeners draw after the late blur of the frame, over the blurred world, instead of in the main
     * pass where the blur would take them with the world. {@code owner} is the feature that asks; every owner that
     * asked must have taken the request back for the listeners to draw in the main pass again. The owner must run a
     * pass in {@link LatePasses.Stage#AFTER_BLUR} that calls {@link #renderHeld}.
     */
    default void deferToLate(Object owner, boolean wanted) {
    }

    /** Whether the listeners are held back to the late stage; the hooks module asks it once per frame. */
    default boolean deferred() {
        return false;
    }

    /**
     * Called by the hooks module in the main pass instead of {@link #render} while {@link #deferred()}: only notes
     * the frame, nothing is drawn.
     */
    default void hold(Vec3 camera, net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
    }

    /**
     * Draws what {@link #hold} noted, with the world's own matrices set up by the caller, and forgets it.
     *
     * @return {@code false} when no frame was held
     */
    default boolean renderHeld(PoseStack pose, MultiBufferSource.BufferSource buffers) {
        return false;
    }

    /** Forgets a held frame that was not drawn. */
    default void dropHeld() {
    }
}
