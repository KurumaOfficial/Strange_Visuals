package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.CustomFogModule;

import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.awt.Color;

@Mixin(FogRenderer.class)
public class MixinCustomFogRenderer {
    @Inject(
            method = "applyFog",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lcom/mojang/blaze3d/systems/CommandEncoder;mapBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;ZZ)Lcom/mojang/blaze3d/buffers/GpuBuffer$MappedView;"),
            locals = LocalCapture.CAPTURE_FAILHARD)
    private void rain$applyCustomFog(
            Camera camera,
            int i,
            RenderTickCounter rendertickcounter,
            float f,
            ClientWorld clientworld,
            CallbackInfoReturnable<Vector4f> callbackinforeturnable,
            float f1,
            Vector4f vector4f,
            float f2,
            CameraSubmersionType camerasubmersiontype,
            Entity entity,
            FogData fogdata,
            float f3) {
        if (CustomFogModule.INSTANCE.useCustomFog()) {
            Color color = CustomFogModule.INSTANCE.resolvedFogColor();
            vector4f.set(
                    color.getRed() / 255.0F,
                    color.getGreen() / 255.0F,
                    color.getBlue() / 255.0F,
                    color.getAlpha() / 255.0F);
            float f4 = Math.max(32.0F, i * 16.0F);
            float f5 = Math.max(512.0F, f4 * 2.0F);
            float f6 =
                    MathHelper.clamp(
                            (Float) CustomFogModule.INSTANCE.getFogDistance().getValue(),
                            -8.0F,
                            f5);
            float f7 =
                    MathHelper.clamp(
                            f6
                                    + (Float) CustomFogModule.INSTANCE.getFogDensity().getValue()
                                            * 16.0F,
                            0.0F,
                            f5);
            float f8 = Math.max(f7, f4);
            fogdata.environmentalStart = f6;
            fogdata.environmentalEnd = f7;
            fogdata.renderDistanceStart = f6;
            fogdata.renderDistanceEnd = f7;
            fogdata.skyEnd = f8;
            fogdata.cloudEnd = f8;
        }
    }
}
