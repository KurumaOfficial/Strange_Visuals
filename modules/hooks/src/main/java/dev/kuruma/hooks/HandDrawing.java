package dev.kuruma.hooks;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.HandItemFade;
import dev.kuruma.api.client.HandItemLayers;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.OverrideSlots;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * One first-person hand a transform draws itself ({@link HandTransform#drawHand}) and the item draw that
 * every first-person item goes through: its layers around it and its fade ({@code ItemInHandRendererMixin}).
 */
public final class HandDrawing implements HandTransform.HandDraw {

    /** What draws vanilla's item: its own method, or the one vanilla's call is wrapped around. */
    @FunctionalInterface
    public interface ItemDraw {
        void call(ItemInHandRenderer renderer, LivingEntity entity, ItemStack stack, ItemDisplayContext context,
                  PoseStack pose, SubmitNodeCollector collector, int light);
    }

    private final HandTransform transform;
    private final AbstractClientPlayer player;
    private final InteractionHand hand;
    private final HumanoidArm arm;
    private final ItemStack stack;
    private final float swingProgress;
    private final float equipProgress;
    private final PoseStack pose;
    private final SubmitNodeCollector collector;
    private final int light;
    private final ItemInHandRenderer renderer;

    public HandDrawing(HandTransform transform, AbstractClientPlayer player, InteractionHand hand, HumanoidArm arm,
                       ItemStack stack, float swingProgress, float equipProgress, PoseStack pose,
                       SubmitNodeCollector collector, int light, ItemInHandRenderer renderer) {
        this.transform = transform;
        this.player = player;
        this.hand = hand;
        this.arm = arm;
        this.stack = stack;
        this.swingProgress = swingProgress;
        this.equipProgress = equipProgress;
        this.pose = pose;
        this.collector = collector;
        this.light = light;
        this.renderer = renderer;
    }

    @Override
    public AbstractClientPlayer player() {
        return player;
    }

    @Override
    public InteractionHand hand() {
        return hand;
    }

    @Override
    public HumanoidArm arm() {
        return arm;
    }

    @Override
    public ItemStack stack() {
        return stack;
    }

    @Override
    public float swingProgress() {
        return swingProgress;
    }

    @Override
    public float equipProgress() {
        return equipProgress;
    }

    @Override
    public PoseStack pose() {
        return pose;
    }

    @Override
    public SubmitNodeCollector collector() {
        return collector;
    }

    @Override
    public int light() {
        return light;
    }

    @Override
    public void item(ItemDisplayContext context) {
        item(stack, context);
    }

    @Override
    public void item(ItemStack shown, ItemDisplayContext context) {
        transform.itemPose(pose, hand, shown, arm, player.getUseItem());
        submitItem(renderer, player, shown, context, pose, collector, light, hand, ItemInHandRenderer::renderItem);
    }

    @Override
    public void map() {
        ((dev.kuruma.hooks.mixin.ItemInHandRendererInvoker) renderer).kuruma$renderMap(pose, collector, light, stack);
    }

    /** The item's layers before and after {@code draw}, which is left out when a layer takes the item over. */
    public static void submitItem(ItemInHandRenderer renderer, LivingEntity entity, ItemStack stack,
                                  ItemDisplayContext context, PoseStack pose, SubmitNodeCollector collector, int light,
                                  InteractionHand hand, ItemDraw draw) {
        HandItemLayers layers = RuntimeBridge.override(OverrideSlots.HAND_ITEM_LAYERS);
        if (layers == null) {
            drawItem(renderer, entity, stack, context, pose, collector, light, draw);
            return;
        }
        layers.beforeItem(entity, stack, context, pose, collector, hand);
        if (layers.drawsItem()) {
            drawItem(renderer, entity, stack, context, pose, collector, light, draw);
        }
        layers.afterItem(entity, stack, context, pose, collector, hand);
    }

    /** Vanilla's item, faded when a feature asks for it ({@link OverrideSlots#HAND_ITEM_FADE}). */
    private static void drawItem(ItemInHandRenderer renderer, LivingEntity entity, ItemStack stack,
                                 ItemDisplayContext context, PoseStack pose, SubmitNodeCollector collector, int light,
                                 ItemDraw draw) {
        HandItemFade fade = RuntimeBridge.override(OverrideSlots.HAND_ITEM_FADE);
        float opacity = fade == null ? 1.0f : fade.opacity(stack);
        if (opacity >= 1.0f) {
            draw.call(renderer, entity, stack, context, pose, collector, light);
        } else if (opacity > 0.0f) {
            HeldItemFade.begin(opacity);
            try {
                draw.call(renderer, entity, stack, context, pose, collector, light);
            } finally {
                HeldItemFade.end();
            }
        }
    }
}
