package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.ZoomModule;
import kotakbaz.rain.render.access.TargetHudAlphaAccess;
import kotakbaz.rain.render.state.RenderAlpha;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;

import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public class MixinZoomDrawContext {
    @Shadow @Final private Matrix3x2fStack matrices;

    @Inject(method = "enableScissor", at = @At("HEAD"))
    private void rain$pushZoomTransform(int i, int j, int k, int l, CallbackInfo callbackinfo) {
        this.matrices.pushMatrix();
        this.matrices.mul(ZoomModule.INSTANCE.getRenderTransform());
    }

    @Inject(method = "enableScissor", at = @At("RETURN"))
    private void rain$popZoomTransform(int i, int j, int k, int l, CallbackInfo callbackinfo) {
        this.matrices.popMatrix();
    }

    @ModifyArg(
            method =
                    "drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;III)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/GuiRenderState;addItem(Lnet/minecraft/client/gui/render/state/ItemGuiElementRenderState;)V"))
    private ItemGuiElementRenderState rain$captureTargetHudItemAlpha(
            ItemGuiElementRenderState itemguielementrenderstate) {
        ((TargetHudAlphaAccess) (Object) itemguielementrenderstate)
                .rain$setTargetHudAlpha(RenderAlpha.currentAlpha());
        return itemguielementrenderstate;
    }
}
