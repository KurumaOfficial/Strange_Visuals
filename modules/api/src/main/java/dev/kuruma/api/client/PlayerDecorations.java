package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/**
 * Extra parts drawn on players, as a layer of vanilla's player renderer: they follow the model's
 * pose (the head turns a hat with it) and show wherever the player model does, the inventory
 * preview included. Decorations run in the order they were added; client thread.
 */
public interface PlayerDecorations {

    interface Decoration {

        /**
         * Submits the decoration's geometry for one player.
         *
         * @param pose the model's pose, as vanilla's layers get it
         * @param light packed light at the player
         */
        void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model);
    }

    void add(Decoration decoration);

    void remove(Decoration decoration);

    /** Called by the hooks module from the player renderer's layer. */
    void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model);
}
