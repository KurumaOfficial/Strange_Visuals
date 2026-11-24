package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The enchantment glint's colour and texture ({@link OverrideSlots#GLINT}) in each glint draw. */
@Mixin(RenderType.class)
abstract class RenderTypeMixin {

    @Inject(method = "draw(Lcom/mojang/blaze3d/vertex/MeshData;)V", at = @At("HEAD"))
    private void kuruma$prepareGlint(com.mojang.blaze3d.vertex.MeshData mesh, CallbackInfo callbackInfo) {
        RuntimeBridge.prepareGlint(((RenderType) (Object) this).pipeline());
    }

    @ModifyArg(method = "draw(Lcom/mojang/blaze3d/vertex/MeshData;)V", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/DynamicUniforms;writeTransform(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"),
        index = 1)
    private Vector4fc kuruma$glintColor(Vector4fc color) {
        return RuntimeBridge.glintColor(((RenderType) (Object) this).pipeline(), (Vector4f) color);
    }

    @ModifyExpressionValue(method = "draw(Lcom/mojang/blaze3d/vertex/MeshData;)V", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/rendertype/RenderSetup$TextureAndSampler;textureView()Lcom/mojang/blaze3d/textures/GpuTextureView;"))
    private GpuTextureView kuruma$glintTexture(GpuTextureView view) {
        return RuntimeBridge.glintTexture(((RenderType) (Object) this).pipeline(), view);
    }
}
