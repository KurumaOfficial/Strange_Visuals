package kotakbaz.rain.mixin;

import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.JumpEvent;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class MixinLivingEntity {
    @Inject(method = "jump", at = @At("HEAD"))
    public void hookJumpEvent(CallbackInfo callbackinfo) {
        if ((Object) this == MinecraftClient.getInstance().player) {
            EventBus.INSTANCE.post(new JumpEvent());
        }
    }
}
