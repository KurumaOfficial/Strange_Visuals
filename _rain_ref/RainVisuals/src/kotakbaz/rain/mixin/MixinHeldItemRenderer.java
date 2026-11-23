package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import kotakbaz.rain.avatar.AvatarManager;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.HandSwingEvent;
import kotakbaz.rain.event.impl.HeldItemRenderEvent;
import kotakbaz.rain.module.modules.render.ItemViewModelModule;
import kotakbaz.rain.module.modules.render.RenderTweaksModule;
import kotakbaz.rain.module.modules.render.SwingAnimationModule;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class MixinHeldItemRenderer {
    private boolean rain$shouldRemoveHandSway() {
        return RenderTweaksModule.INSTANCE.isEnabled()
                && (Boolean) RenderTweaksModule.INSTANCE.getNoHandSway().getValue();
    }

    @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true)
    private void rain$hideVanillaArmsWhileApplyingAvatar(
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            float f,
            float f1,
            Arm arm,
            CallbackInfo callbackinfo) {
        if (AvatarManager.isApplyingAnyAvatar()) {
            callbackinfo.cancel();
        }
    }

    @ModifyArg(
            method =
                    "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/util/math/RotationAxis;rotationDegrees(F)Lorg/joml/Quaternionf;",
                            ordinal = 1),
            index = 0)
    private float rain$removeHorizontalHandSway(float f) {
        return this.rain$shouldRemoveHandSway() ? 0.0F : f;
    }

    @WrapOperation(
            method = "renderFirstPersonItem",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V"))
    private void rain$scaleFirstPersonItem(
            HeldItemRenderer helditemrenderer,
            LivingEntity livingentity,
            ItemStack itemstack,
            ItemDisplayContext itemdisplaycontext,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            Operation<Void> operation,
            AbstractClientPlayerEntity abstractclientplayerentity,
            float f,
            float f1,
            Hand hand) {
        float f2 = ItemViewModelModule.INSTANCE.animatedScale(hand);
        ItemViewModelModule.INSTANCE.beginItemBoundsCapture(hand, f);

        try {
            if (f2 != 1.0F) {
                matrixstack.push();
                matrixstack.scale(f2, f2, f2);

                try {
                    operation.call(
                            new Object[] {
                                helditemrenderer,
                                livingentity,
                                itemstack,
                                itemdisplaycontext,
                                matrixstack,
                                orderedrendercommandqueue,
                                i
                            });
                    return;
                } finally {
                    matrixstack.pop();
                }
            }

            operation.call(
                    new Object[] {
                        helditemrenderer,
                        livingentity,
                        itemstack,
                        itemdisplaycontext,
                        matrixstack,
                        orderedrendercommandqueue,
                        i
                    });
        } finally {
            ItemViewModelModule.INSTANCE.endItemBoundsCapture(hand);
        }
    }

    @WrapOperation(
            method =
                    "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V"))
    private void rain$captureViewModelItemBounds(
            ItemRenderState itemrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            int j,
            int k,
            Operation<Void> operation) {
        ItemViewModelModule.INSTANCE.captureRenderedBounds(itemrenderstate, matrixstack.peek());
        operation.call(
                new Object[] {itemrenderstate, matrixstack, orderedrendercommandqueue, i, j, k});
    }

    @WrapOperation(
            method = "renderFirstPersonItem",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/item/HeldItemRenderer;swingArm(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)V",
                            ordinal = 2))
    private void rain$dispatchSwingAnimation(
            HeldItemRenderer helditemrenderer,
            float f,
            MatrixStack matrixstack,
            int i,
            Arm arm,
            Operation<Void> operation) {
        HandSwingEvent handSwingEvent = new HandSwingEvent(matrixstack, arm, f, 0.0F);
        EventBus.INSTANCE.post(handSwingEvent);
        if (!handSwingEvent.getCancel()) {
            operation.call(new Object[] {helditemrenderer, f, matrixstack, i, arm});
        }
    }

    @ModifyArg(
            method =
                    "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/util/math/RotationAxis;rotationDegrees(F)Lorg/joml/Quaternionf;",
                            ordinal = 0),
            index = 0)
    private float rain$removeVerticalHandSway(float f) {
        return this.rain$shouldRemoveHandSway() ? 0.0F : f;
    }

    @WrapOperation(
            method = "renderFirstPersonItem",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEquipOffset(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V",
                            ordinal = 4))
    private void rain$skipVanillaEquipOffsetForSwingAnimation(
            HeldItemRenderer helditemrenderer,
            MatrixStack matrixstack,
            Arm arm,
            float f,
            Operation<Void> operation) {
        ClientPlayerEntity clientplayerentity = MinecraftClient.getInstance().player;
        if (!SwingAnimationModule.INSTANCE.isEnabled()
                || clientplayerentity == null
                || !arm.equals(clientplayerentity.getMainArm())) {
            operation.call(new Object[] {helditemrenderer, matrixstack, arm, f});
        }
    }

    @Inject(
            method = "renderFirstPersonItem",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/util/math/MatrixStack;push()V",
                            shift = Shift.AFTER,
                            ordinal = 0))
    private void onRenderFirstPersonItem(
            AbstractClientPlayerEntity abstractclientplayerentity,
            float f,
            float f1,
            Hand hand,
            float f2,
            ItemStack itemstack,
            float f3,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            CallbackInfo callbackinfo) {
        ItemViewModelModule.INSTANCE.captureHandOffsetBase(hand, matrixstack.peek());
        EventBus.INSTANCE.post(new HeldItemRenderEvent(matrixstack, itemstack, hand));
    }
}
