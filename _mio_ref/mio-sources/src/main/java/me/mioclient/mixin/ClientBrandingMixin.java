package me.mioclient.mixin;

import me.mioclient.portable.ClientBranding;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public final class ClientBrandingMixin {
    @Inject(method = "getWindowTitle()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void mio$brandWindow(CallbackInfoReturnable<String> callback) {
        callback.setReturnValue(ClientBranding.WINDOW_TITLE);
    }
}
