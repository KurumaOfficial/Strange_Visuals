package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kuruma.api.render.HandTweakService;
import dev.kuruma.api.render.JumpService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Scales the local player's hand swing duration for the HandTweaks swing speed.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "jumpFromGround", at = @At("HEAD"))
    private void kuruma$jumpFromGround(CallbackInfo callbackInfo) {
        if ((Object) this instanceof LocalPlayer player) {
            JumpService service = KurumaCore.jumpService();
            if (service != null) {
                service.onJump(player.getX(), player.getY(), player.getZ());
            }
        }
    }

    @ModifyReturnValue(method = "getCurrentSwingDuration", at = @At("RETURN"))
    private int kuruma$swingDuration(int original) {
        if ((LivingEntity) (Object) this != Minecraft.getInstance().player) {
            return original;
        }
        HandTweakService service = KurumaCore.handTweakService();
        return service == null ? original : service.swingDuration(original);
    }
}
