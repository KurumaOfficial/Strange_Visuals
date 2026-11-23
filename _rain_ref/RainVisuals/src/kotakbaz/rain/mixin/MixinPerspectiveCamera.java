package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.PerspectiveModule;

import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class MixinPerspectiveCamera {
    @Shadow private float pitch;
    @Shadow private float yaw;

    @Inject(method = "update", at = @At("HEAD"))
    private void rain$updatePerspectiveState(
            World world,
            Entity entity,
            boolean flag,
            boolean flag1,
            float f,
            CallbackInfo callbackinfo) {
        if (PerspectiveModule.INSTANCE.isPerspectiveActive()) {
            this.pitch = PerspectiveModule.INSTANCE.cameraPitch();
            this.yaw = PerspectiveModule.INSTANCE.cameraYaw();
        }
    }

    @ModifyArgs(
            method = "update",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
    private void rain$fixPerspectiveRotation(Args args) {
        if (PerspectiveModule.INSTANCE.isPerspectiveActive()) {
            args.set(0, PerspectiveModule.INSTANCE.cameraYaw());
            args.set(1, PerspectiveModule.INSTANCE.cameraPitch());
        }
    }
}
