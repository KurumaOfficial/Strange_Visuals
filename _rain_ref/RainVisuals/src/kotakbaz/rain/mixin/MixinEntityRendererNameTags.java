package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.hud.RainUserDirectory;
import kotakbaz.rain.render.entity.SocialMarkerRenderer;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public class MixinEntityRendererNameTags {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void rain$addSocialMarker(
            Entity entity, CallbackInfoReturnable<Text> callbackinforeturnable) {
        if (entity instanceof PlayerEntity
                && RainUserDirectory.INSTANCE.isRainUser(entity.getUuid())) {
            callbackinforeturnable.setReturnValue(
                    SocialMarkerRenderer.mark((Text) callbackinforeturnable.getReturnValue()));
        }
    }

    @Redirect(
            method = "renderLabelIfPresent",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitLabel(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/math/Vec3d;ILnet/minecraft/text/Text;ZIDLnet/minecraft/client/render/state/CameraRenderState;)V"))
    private void rain$redirectLabelDraw(
            OrderedRenderCommandQueue orderedrendercommandqueue,
            MatrixStack matrixstack,
            Vec3d vec3d,
            int i,
            Text text,
            boolean flag,
            int j,
            double d0,
            CameraRenderState camerarenderstate) {
        orderedrendercommandqueue.submitLabel(
                matrixstack, vec3d, i, text, flag, j, d0, camerarenderstate);
    }
}
