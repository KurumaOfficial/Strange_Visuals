package dev.kuruma.api.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.world.phys.Vec3;

/**
 * End-crystal rendering bridge shared between the EndCrystal feature and the hooks.
 *
 * <p>The feature owns the settings, model snapshots and break phantoms; the hooks mixin cancels
 * the vanilla crystal submission and delegates to this service.</p>
 */
public interface EndCrystalService {
    boolean active();

    /**
     * Submits one custom end-crystal model.
     *
     * @param state     extracted crystal render state
     * @param pose      current world pose
     * @param collector submit collector for the current entity pass
     * @param model     vanilla crystal model
     */
    void renderCrystal(
        EndCrystalRenderState state,
        PoseStack pose,
        SubmitNodeCollector collector,
        EndCrystalModel model
    );

    /**
     * Submits all active break phantoms.
     *
     * @param pose      current world pose
     * @param collector submit collector for the current entity pass
     * @param cameraPos current camera position
     * @param light     packed light coordinates
     */
    void renderPhantoms(
        PoseStack pose,
        SubmitNodeCollector collector,
        Vec3 cameraPos,
        int light
    );

    /**
     * Records a removed crystal so a break phantom can start at its position.
     *
     * @param x crystal x
     * @param y crystal y
     * @param z crystal z
     */
    void crystalRemoved(double x, double y, double z);

    /**
     * Clears all tracked crystals and phantoms.
     */
    void clearTracking();
}
