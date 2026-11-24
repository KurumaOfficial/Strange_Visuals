package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/**
 * A soft glow on every part of a living entity's posed model (Player Outlines, the sixth style's
 * Body Glow, ADR-0122): a camera-facing glow at each cuboid's centre, as large as the cuboid's
 * diagonal times {@link #size()}, added onto the scene and depth tested.
 */
public interface BodyGlow {

    /** Whether the entity of {@code state} glows. */
    boolean allows(LivingEntityRenderState state);

    /** The glow's colour, ARGB; the alpha is its opacity. */
    int color();

    /** The glow's size, times each cuboid's diagonal. */
    float size();
}
