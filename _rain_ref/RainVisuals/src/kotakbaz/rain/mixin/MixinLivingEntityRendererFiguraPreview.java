package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import kotakbaz.rain.avatar.AvatarPreviewRenderer;

import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class MixinLivingEntityRendererFiguraPreview {
    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void rain$freezeFiguraPreviewState(
            LivingEntity livingentity,
            LivingEntityRenderState livingentityrenderstate,
            float f,
            CallbackInfo callbackinfo) {
        if (AvatarPreviewRenderer.isRenderingPreview()) {
            livingentityrenderstate.bodyYaw = 180.0F;
            livingentityrenderstate.relativeHeadYaw = 180.0F;
            livingentityrenderstate.pitch = 0.0F;
            livingentityrenderstate.age = 0.0F;
            livingentityrenderstate.deathTime = 0.0F;
            livingentityrenderstate.limbSwingAnimationProgress = 0.0F;
            livingentityrenderstate.limbSwingAmplitude = 0.0F;
            livingentityrenderstate.timeSinceLastKineticAttack = 0.0F;
            livingentityrenderstate.usingRiptide = false;
            livingentityrenderstate.hurt = false;
            livingentityrenderstate.shaking = false;
            livingentityrenderstate.touchingWater = false;
            livingentityrenderstate.pose = EntityPose.STANDING;
            livingentityrenderstate.displayName = null;
            livingentityrenderstate.nameLabelPos = null;
            livingentityrenderstate.shadowRadius = 0.0F;
            livingentityrenderstate.onFire = false;
            if (livingentityrenderstate instanceof BipedEntityRenderState bipedentityrenderstate) {
                bipedentityrenderstate.leaningPitch = 0.0F;
                bipedentityrenderstate.limbAmplitudeInverse = 0.0F;
                bipedentityrenderstate.itemUseTime = 0.0F;
                bipedentityrenderstate.isInSneakingPose = false;
                bipedentityrenderstate.isGliding = false;
                bipedentityrenderstate.isSwimming = false;
                bipedentityrenderstate.hasVehicle = false;
                bipedentityrenderstate.isUsingItem = false;
                bipedentityrenderstate.equippedHeadStack = ItemStack.EMPTY;
                bipedentityrenderstate.equippedChestStack = ItemStack.EMPTY;
                bipedentityrenderstate.equippedLegsStack = ItemStack.EMPTY;
                bipedentityrenderstate.equippedFeetStack = ItemStack.EMPTY;
            }

            if (livingentityrenderstate instanceof ArmedEntityRenderState armedentityrenderstate) {
                armedentityrenderstate.handSwingProgress = 0.0F;
                armedentityrenderstate.rightArmPose = ArmPose.EMPTY;
                armedentityrenderstate.leftArmPose = ArmPose.EMPTY;
                armedentityrenderstate.rightHandItem = ItemStack.EMPTY;
                armedentityrenderstate.leftHandItem = ItemStack.EMPTY;
            }

            if (livingentityrenderstate
                    instanceof PlayerEntityRenderState playerentityrenderstate) {
                playerentityrenderstate.stuckArrowCount = 0;
                playerentityrenderstate.stingerCount = 0;
                playerentityrenderstate.capeVisible = false;
                playerentityrenderstate.glidingTicks = 0.0F;
                playerentityrenderstate.applyFlyingRotation = false;
                playerentityrenderstate.flyingRotation = 0.0F;
                playerentityrenderstate.playerName = null;
                playerentityrenderstate.leftShoulderParrotVariant = null;
                playerentityrenderstate.rightShoulderParrotVariant = null;
            }
        }
    }

    @WrapOperation(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"))
    private void rain$skipBaseModelInFiguraPreview(
            OrderedRenderCommandQueue orderedrendercommandqueue,
            Model model,
            Object object,
            MatrixStack matrixstack,
            RenderLayer renderlayer,
            int i,
            int j,
            int k,
            Sprite sprite,
            int l,
            CrumblingOverlayCommand crumblingoverlaycommand,
            Operation<Void> operation) {
        if (!AvatarPreviewRenderer.isRenderingPreview()) {
            operation.call(
                    new Object[] {
                        orderedrendercommandqueue,
                        model,
                        object,
                        matrixstack,
                        renderlayer,
                        i,
                        j,
                        k,
                        sprite,
                        l,
                        crumblingoverlaycommand
                    });
        }
    }

    @WrapOperation(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/entity/feature/FeatureRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/EntityRenderState;FF)V"))
    private void rain$skipVanillaLayersInFiguraPreview(
            FeatureRenderer<?, ?> featurerenderer,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            EntityRenderState entityrenderstate,
            float f,
            float f1,
            Operation<Void> operation) {
        if (!AvatarPreviewRenderer.isRenderingPreview()
                || featurerenderer.getClass().getName().startsWith("other.figura")) {
            operation.call(
                    new Object[] {
                        featurerenderer,
                        matrixstack,
                        orderedrendercommandqueue,
                        i,
                        entityrenderstate,
                        f,
                        f1
                    });
        }
    }
}
