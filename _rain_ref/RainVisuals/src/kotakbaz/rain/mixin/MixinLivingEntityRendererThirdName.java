package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.ThirdNameModule;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public class MixinLivingEntityRendererThirdName {
    @Inject(method = "hasLabel", at = @At("HEAD"), cancellable = true)
    private void rain$showThirdName(
            LivingEntity livingentity,
            double d0,
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (ThirdNameModule.INSTANCE.isEnabled()) {
            MinecraftClient minecraftclient = MinecraftClient.getInstance();
            if (livingentity == minecraftclient.player) {
                callbackinforeturnable.setReturnValue(
                        !minecraftclient.options.getPerspective().isFirstPerson());
            }
        }
    }
}
