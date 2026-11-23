package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.ZoomModule;

import net.minecraft.client.gui.render.GuiRenderer;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GuiRenderer.class)
public class MixinZoomGuiRenderer {
    @ModifyArg(
            method = "renderPreparedDraws",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"),
            index = 0)
    private Matrix4fc rain$applyZoomTransform(Matrix4fc matrix4fc) {
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.mul(matrix4fc);
        matrix4f.mul(ZoomModule.INSTANCE.getRenderTransform());
        return matrix4f;
    }
}
