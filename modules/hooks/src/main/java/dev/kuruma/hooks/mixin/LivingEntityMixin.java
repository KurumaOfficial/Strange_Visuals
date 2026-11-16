package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

/** Reports the local player's jumps and lets a feature lengthen its swings. */
@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {

    @Inject(method = "jumpFromGround", at = @At("HEAD"))
    private void kuruma$jump(CallbackInfo callbackInfo) {
        if ((Object) this == Minecraft.getInstance().player) {
            RuntimeBridge.jumped();
        }
    }

    @ModifyReturnValue(method = "getCurrentSwingDuration", at = @At("RETURN"))
    private int kuruma$swingDuration(int duration) {
        if ((Object) this != Minecraft.getInstance().player) {
            return duration;
        }
        dev.kuruma.api.client.HandTransform transform = RuntimeBridge.override(dev.kuruma.api.client.OverrideSlots.HAND_TRANSFORM);
        return transform == null ? duration : (int) (duration * transform.swingDuration());
    }
}
