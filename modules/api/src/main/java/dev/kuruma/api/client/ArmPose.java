package dev.kuruma.api.client;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

/**
 * Changes to how a humanoid model's arms are posed, set through {@link OverrideSlots#ARM_POSE}.
 * Called on the render thread after vanilla has posed each humanoid model, players included.
 */
public interface ArmPose {

    /**
     * Poses the arms of the model being drawn for {@code state}; leave them alone for models it is
     * not meant for.
     */
    void pose(HumanoidRenderState state, ModelPart rightArm, ModelPart leftArm);
}
