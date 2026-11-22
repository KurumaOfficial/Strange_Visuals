package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/** Settings and eligibility for the depth-tested player outline. */
public interface PlayerOutlines {

    boolean allows(AvatarRenderState avatar);

    Look look();

    record Look(int color, float radius, float intensity, float sharpness) {
    }
}
