package dev.kuruma.hooks;

import dev.kuruma.api.client.HitColor;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;

/** The optional hit colour attached to the entity's render snapshot. */
public interface HitColorRenderState {

    /** The flash captured when Minecraft extracted this state, or null. */
    HitColor.Flash kuruma$hitColor();

    /** Attaches the flash for the living entity represented by this state. */
    void kuruma$hitColor(HitColor.Flash flash);

    /** Uses the exact humanoid snapshot supplied to the visible armor model. */
    static int tintArmor(LayerType layer, Object modelState, int argb) {
        if (layer != LayerType.HUMANOID && layer != LayerType.HUMANOID_LEGGINGS) {
            return argb;
        }
        if (!(modelState instanceof HumanoidRenderState humanoid) || humanoid.isInvisible || humanoid.isInvisibleToPlayer
            || !(humanoid instanceof HitColorRenderState hit)) {
            return argb;
        }
        var flash = hit.kuruma$hitColor();
        return flash == null ? argb : flash.tintArmor(argb);
    }
}
