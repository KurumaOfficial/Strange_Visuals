package dev.kuruma.hooks;

import dev.kuruma.api.client.HitColor;
import dev.kuruma.api.client.HurtOverlay;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;

/** The optional hit colour attached to the entity's render snapshot. */
public interface HitColorRenderState {

    /** A plain white texture; tinted, it draws a model as one flat colour. */
    Identifier WHITE = Identifier.fromNamespaceAndPath("kuruma", "textures/misc/white.png");

    /** The flash captured when Minecraft extracted this state, or null. */
    HitColor.Flash kuruma$hitColor();

    /** Attaches the flash for the living entity represented by this state. */
    void kuruma$hitColor(HitColor.Flash flash);

    /** How far into a smoothed hurt flash the entity is, 0 to 1; negative when the flash is vanilla's. */
    float kuruma$hurtProgress();

    void kuruma$hurtProgress(float progress);

    /** Translucent entity drawing over the white texture, for a flash that flattens the body. */
    static RenderType solidBody() {
        return RenderTypes.entityTranslucent(WHITE);
    }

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

    /**
     * The overlay a worn armor layer of {@code modelState} is drawn with while a hurt flash recolours the body and is asked to
     * colour the armor too, else {@link OverlayTexture#NO_OVERLAY} (vanilla's: none) - then the layer is vanilla's in every way.
     * It is the entity's own overlay, so a smoothed flash rises and falls on the armor with the body (ADR-0454).
     */
    static int armorOverlay(HurtOverlay hurt, Object modelState) {
        if (hurt == null || !hurt.armor() || !(modelState instanceof LivingEntityRenderState living)
            || living.isInvisible || living.isInvisibleToPlayer) {
            return OverlayTexture.NO_OVERLAY;
        }
        return LivingEntityRenderer.getOverlayCoords(living, 0.0f);
    }
}
