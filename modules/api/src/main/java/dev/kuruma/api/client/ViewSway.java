package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;

/**
 * A visual lag of the view behind the camera's turns (SmoothCamera): the world and the hands sway
 * and roll a little, without changing where the player looks. Render thread.
 */
public interface ViewSway {

    /**
     * Takes this frame's camera direction.
     *
     * @param thirdPerson whether the camera is behind or in front of the player
     * @param mirrored whether it looks at the player from the front
     * @param freeLook whether free look holds the camera
     */
    void update(float yaw, float pitch, float partialTick, boolean thirdPerson, boolean mirrored, boolean freeLook);

    /** Applies the sway to the world's view matrix, in place. */
    void applyToWorld(Matrix4f view);

    /** Applies the sway to the first-person hand's pose. */
    void applyToHand(PoseStack pose);
}
