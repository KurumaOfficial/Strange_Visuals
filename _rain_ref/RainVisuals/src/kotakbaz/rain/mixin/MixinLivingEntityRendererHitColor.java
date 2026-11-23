package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import kotakbaz.rain.module.modules.render.HitColorModule;
import kotakbaz.rain.render.access.EntityIdRenderStateAccess;
import kotakbaz.rain.render.access.EquipmentOverlayAccess;
import kotakbaz.rain.render.state.ArmorOverlayState;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRendererHitColor {
    @Unique private int rain$currentEntityId = Integer.MIN_VALUE;

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$endRender(
            LivingEntityRenderState livingentityrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            CameraRenderState camerarenderstate,
            CallbackInfo callbackinfo) {
        this.rain$currentEntityId = Integer.MIN_VALUE;
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$beginRender(
            LivingEntityRenderState livingentityrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            CameraRenderState camerarenderstate,
            CallbackInfo callbackinfo) {
        this.rain$currentEntityId =
                ((EntityIdRenderStateAccess) livingentityrenderstate).rain$getEntityId();
    }

    @Shadow
    protected abstract float getAnimationCounter(LivingEntityRenderState livingentityrenderstate);

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void rain$captureEntityId(
            LivingEntity livingentity,
            LivingEntityRenderState livingentityrenderstate,
            float f,
            CallbackInfo callbackinfo) {
        ((EntityIdRenderStateAccess) livingentityrenderstate)
                .rain$setEntityId(livingentity.getId());
    }

    @ModifyArg(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"),
            index = 5)
    private int rain$replaceEntityOverlay(int i) {
        return HitColorModule.INSTANCE.resolveOverlay(this.rain$currentEntityId, i);
    }

    @WrapOperation(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/entity/feature/FeatureRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/EntityRenderState;FF)V"))
    private void rain$passOverlayToEveryFeature(
            FeatureRenderer<?, ?> featurerenderer,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            EntityRenderState entityrenderstate,
            float f,
            float f1,
            Operation<Void> operation,
            LivingEntityRenderState livingentityrenderstate) {
        boolean flag = ArmorOverlayState.isArmorOverlayActive();
        int j = ArmorOverlayState.getArmorOverlay();
        int k =
                getOverlay(
                        livingentityrenderstate, this.getAnimationCounter(livingentityrenderstate));
        int l = HitColorModule.INSTANCE.resolveOverlay(this.rain$currentEntityId, k);
        if (featurerenderer instanceof EquipmentOverlayAccess equipmentOverlayAccess) {
            equipmentOverlayAccess.rain$setOverlayCoords(l);
        }

        ArmorOverlayState.setArmorOverlay(l);

        try {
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
        } finally {
            ArmorOverlayState.restoreArmorOverlay(flag, j);
        }
    }

    @Shadow
    public static int getOverlay(LivingEntityRenderState livingentityrenderstate, float f) {
        throw new AssertionError();
    }
}
