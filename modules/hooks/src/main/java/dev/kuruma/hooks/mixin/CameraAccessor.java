package dev.kuruma.hooks.mixin;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Vanilla's camera collision solver and pose mutators. */
@Mixin(Camera.class)
public interface CameraAccessor {

    @Invoker("getMaxZoom")
    float kuruma$maxZoom(float distance);

    @Invoker("setPosition")
    void kuruma$setPosition(double x, double y, double z);

    @Invoker("setRotation")
    void kuruma$setRotation(float yaw, float pitch);
}
