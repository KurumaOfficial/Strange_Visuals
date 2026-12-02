package dev.kuruma.api.client;

import com.mojang.blaze3d.pipeline.RenderTarget;

/**
 * The late world stage of a frame (ADR-0359): the whole world is on the main target, the sky, terrain, entities,
 * translucent layers, clouds, precipitation and particles included (with Improved Transparency, its composite too),
 * and vanilla has not yet cleared the depth buffer for the hand. A pass added here draws over the world as a
 * full-screen effect; the hand, the screen filters, the entity outlines and the interface come after it.
 *
 * <p>Passes run in {@link Stage} order, and in the order they were added within a stage. A feature adds its pass
 * while it is on and removes it when it is off: with no pass added nothing runs and nothing is allocated. Render
 * thread only; the target's depth holds the world's depth, and a pass writes colour only.
 */
public interface LatePasses {

    /** Where in the late stage a pass runs; a stage runs before the one declared after it. */
    enum Stage {
        /** Layers that belong to the world and that the blur below blurs with it: volumetric weather, volumetric fire. */
        LAYERS,
        /** The distance blur of the world (Fog Blur, depth of field). */
        BLUR,
        /**
         * What stays sharp over the blurred world: the mod's own world drawing, which Fog Blur leaves unblurred
         * unless told to blur it (ADR-0379). Runs after {@link #BLUR}; added passes draw on top of the blurred world.
         */
        AFTER_BLUR
    }

    /** Adds {@code pass} to {@code stage}; the same pass is not added twice. */
    void add(Stage stage, WorldRender.DepthEffect pass);

    void remove(WorldRender.DepthEffect pass);

    /** Whether any pass is added to {@code stage}. */
    boolean wanted(Stage stage);

    /**
     * Called by the hooks module once per world frame, before the hand: runs every added pass in order. Not called
     * in a panoramic shot or while a feature has asked screen shaders to be skipped.
     */
    void run(RenderTarget target, float far, float yaw, float pitch);
}
