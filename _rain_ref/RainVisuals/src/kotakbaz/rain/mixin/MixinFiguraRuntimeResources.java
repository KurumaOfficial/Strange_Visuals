package kotakbaz.rain.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Pseudo
@Mixin(targets = "other/figura/resources/FiguraRuntimeResources", remap = false)
public abstract class MixinFiguraRuntimeResources {
    @ModifyConstant(
            method = "<clinit>",
            constant = @Constant(stringValue = "Figura Runtime Resources"),
            remap = false)
    private static String rain$renameRuntimePackTitle(String s) {
        return "Rain Runtime Resources";
    }

    @ModifyConstant(
            method = "<clinit>",
            constant = @Constant(stringValue = "Figura runtime resource pack"),
            remap = false)
    private static String rain$renameRuntimePackId(String s) {
        return "Rain runtime resource pack";
    }

    @Inject(method = "init", at = @At("HEAD"), cancellable = true, remap = false)
    private static void rain$skipFiguraBackendResources(
            CallbackInfoReturnable<CompletableFuture<Void>> callbackinforeturnable) {
        callbackinforeturnable.setReturnValue(CompletableFuture.completedFuture(null));
    }
}
