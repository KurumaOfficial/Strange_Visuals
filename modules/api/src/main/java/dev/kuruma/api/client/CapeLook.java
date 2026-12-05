package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/**
 * Draws a player's cape in place of the game's cape layer ({@link OverrideSlots#CAPE_LOOK}, ADR-0473): asked once per
 * cape layer submission, with the layer's pose (the player's back), before the game's own cape is submitted.
 */
@FunctionalInterface
public interface CapeLook {

    /** Submits the cape of {@code state} and returns {@code true}, or returns {@code false} to leave it to the game. */
    boolean submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state);
}
