package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.NoFluidModule;

import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class MixinNoFluidFogRenderer {
    @Inject(method = "getCameraSubmersionType", at = @At("RETURN"), cancellable = true)
    private void rain$clearFluidFog(
            Camera camera, CallbackInfoReturnable<CameraSubmersionType> callbackinforeturnable) {
        CameraSubmersionType camerasubmersiontype =
                (CameraSubmersionType) callbackinforeturnable.getReturnValue();
        boolean flag =
                camerasubmersiontype == CameraSubmersionType.WATER
                        && NoFluidModule.INSTANCE.shouldClearWaterFog();
        boolean flag1 =
                camerasubmersiontype == CameraSubmersionType.LAVA
                        && NoFluidModule.INSTANCE.shouldClearLavaFog();
        if (flag || flag1) {
            callbackinforeturnable.setReturnValue(CameraSubmersionType.ATMOSPHERIC);
        }
    }
}
