package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.FreeLookCamera;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Turns the camera on its own while free look holds it ({@link OverrideSlots#FREE_LOOK}). */
@Mixin(Camera.class)
abstract class CameraMixin {

    @WrapOperation(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getViewYRot(F)F"))
    private float kuruma$yaw(Entity entity, float partialTick, Operation<Float> original) {
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        return free != null && entity == Minecraft.getInstance().player ? free.yaw() : original.call(entity, partialTick);
    }

    @WrapOperation(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getViewXRot(F)F"))
    private float kuruma$pitch(Entity entity, float partialTick, Operation<Float> original) {
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        return free != null && entity == Minecraft.getInstance().player ? free.pitch() : original.call(entity, partialTick);
    }

    /** Backs the third-person camera off gradually (BetterMinecraft). */
    @org.spongepowered.asm.mixin.injection.ModifyArg(method = "setup",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"))
    private float kuruma$distance(float distance) {
        dev.kuruma.api.client.InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        return motion == null ? distance : Math.max(0.05f, distance * motion.cameraDistance());
    }
}
