package dev.kuruma.api.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

/**
 * A pose of the whole body set through {@link OverrideSlots#BODY_POSE} (ADR-0474): a forward lean of the player, which
 * every layer drawn on the body follows (cape, armour, held items, worn cosmetics), and changes to the model's parts.
 * Called on the render thread.
 */
public interface BodyPose {

    /**
     * How far the player of {@code state} leans forward about the hips, in radians; zero leaves it upright. Asked once
     * per draw of a player, right after the body is turned to its facing.
     */
    float lean(AvatarRenderState state);

    /**
     * Poses the parts of a humanoid model drawn for {@code state} (the player's own model, its armour and cape models),
     * after vanilla and the arm pose; leave models it is not meant for alone.
     */
    void pose(HumanoidRenderState state, HumanoidModel<?> model);
}
