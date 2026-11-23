package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.TimeChangerModule;

import net.minecraft.client.world.ClientWorld.Properties;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Properties.class)
public class MixinTimeChangerClientWorldProperties {
    @Inject(method = "getTimeOfDay", at = @At("RETURN"), cancellable = true)
    private void rain$modifyClientTime(CallbackInfoReturnable<Long> callbackinforeturnable) {
        callbackinforeturnable.setReturnValue(
                TimeChangerModule.INSTANCE.modifyTime(
                        (Long) callbackinforeturnable.getReturnValue()));
    }
}
