package dev.kuruma.api.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/**
 * A player model that plays an animation drawn by a feature, set through
 * {@link OverrideSlots#AVATAR_ANIMATION}. While it plays, vanilla does not draw the model's own
 * body and the items in its hands; the layers drawn on its parts (armour, cape) follow the pose the
 * feature gives the parts. Render thread.
 */
public interface AvatarAnimation {

    /** Whether the model drawn for {@code state} plays the animation now. */
    boolean animates(LivingEntityRenderState state);

    /** Poses the parts of {@code model}, after vanilla posed it, when it is drawn for a state that animates. */
    void pose(HumanoidRenderState state, HumanoidModel<?> model);
}
