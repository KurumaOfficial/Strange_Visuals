package dev.kuruma.hooks.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/** The player renderer's layer that hands each player to the client's decorations. */
public final class DecorationLayer extends RenderLayer<AvatarRenderState, PlayerModel> {

    public DecorationLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state,
                       float yRot, float xRot) {
        RuntimeBridge.decoratePlayer(pose, collector, light, state, getParentModel());
    }
}
