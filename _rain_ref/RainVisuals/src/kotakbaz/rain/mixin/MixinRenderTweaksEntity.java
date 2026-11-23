package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.RenderTweaksModule;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class MixinRenderTweaksEntity {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void rain$cancelEntityGlow(CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (RenderTweaksModule.INSTANCE.isEnabled()
                && (Boolean) RenderTweaksModule.INSTANCE.getNoGlow().getValue()) {
            callbackinforeturnable.setReturnValue(false);
        }
    }

    @Inject(method = "isOnFire", at = @At("HEAD"), cancellable = true)
    private void rain$cancelPlayerFireOverlay(
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if ((Object) this instanceof ClientPlayerEntity) {
            if (RenderTweaksModule.INSTANCE.isEnabled()
                    && (Boolean) RenderTweaksModule.INSTANCE.getNoFire().getValue()) {
                callbackinforeturnable.setReturnValue(false);
            }
        }
    }
}
