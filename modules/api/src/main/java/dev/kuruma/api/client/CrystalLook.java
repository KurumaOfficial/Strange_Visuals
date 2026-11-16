package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.world.entity.Entity;

/**
 * Draws end crystals in place of vanilla's model, set through {@link OverrideSlots#CRYSTAL_LOOK};
 * vanilla's beam and name stay. Render thread.
 */
public interface CrystalLook {

    /**
     * Submits one crystal's model, in vanilla's place.
     *
     * @param pose positioned as vanilla's is before it scales and draws the model
     */
    void submit(EndCrystalRenderState state, PoseStack pose, SubmitNodeCollector collector, EndCrystalModel model, int light);

    /** A crystal left the world (broken or unloaded). */
    default void removed(Entity crystal) {
    }
}
