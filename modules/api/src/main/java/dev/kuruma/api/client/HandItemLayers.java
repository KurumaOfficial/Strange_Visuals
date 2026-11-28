package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Layers drawn with the first-person item (HandsShader): around each item vanilla draws in a hand,
 * with the pose and collector vanilla draws it with, and once the frame's world is on the screen.
 * Render thread.
 */
public interface HandItemLayers {

    /** Just before vanilla submits {@code stack} held in {@code hand}: what goes under the item. */
    void beforeItem(LivingEntity holder, ItemStack stack, ItemDisplayContext context, PoseStack pose,
                    SubmitNodeCollector collector, InteractionHand hand);

    /** Whether vanilla's own item is drawn this frame; asked between the two calls around it. */
    boolean drawsItem();

    /** Just after vanilla submitted the item (or would have): what goes over it. */
    void afterItem(LivingEntity holder, ItemStack stack, ItemDisplayContext context, PoseStack pose,
                   SubmitNodeCollector collector, InteractionHand hand);

    /**
     * Called by the hooks module once the world, the hand and the entity outlines of this frame are
     * on the screen, before the GUI.
     */
    void worldFinished();
}
