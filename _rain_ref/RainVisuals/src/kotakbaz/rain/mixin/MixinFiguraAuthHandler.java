package kotakbaz.rain.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "other/figura/backend2/AuthHandler", remap = false)
public abstract class MixinFiguraAuthHandler {
    @Inject(method = "auth", at = @At("HEAD"), cancellable = true, remap = false)
    private static void rain$blockFiguraAuth(CallbackInfo callbackinfo) {
        callbackinfo.cancel();
    }
}
