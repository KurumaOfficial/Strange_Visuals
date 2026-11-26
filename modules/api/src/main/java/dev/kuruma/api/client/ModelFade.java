package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/**
 * The opacity of a living model's body that a feature submits itself (a soul rising from a fallen
 * player), read by the hooks module as the body's colour is chosen. Render thread.
 */
@FunctionalInterface
public interface ModelFade {

    /** The body's opacity for {@code state}, 0..1, or a negative value to leave its colour as it is. */
    float alpha(LivingEntityRenderState state);
}
