package me.mioclient.mixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(targets = "net.minecraft.client.MinecraftClient")
public abstract class RecoveredStartupMixin {
    @Inject(method = "<clinit>", at = @At("HEAD"))
    private static void recoveredStart(CallbackInfo callback) {
        me.mioclient.portable.NativeBridge.initializeServices();
    }
}
