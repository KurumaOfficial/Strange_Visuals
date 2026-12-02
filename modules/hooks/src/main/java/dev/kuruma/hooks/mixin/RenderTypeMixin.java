package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.render.GlintShader;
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
        RuntimeBridge.prepareGlintShader((RenderType) (Object) this);
    }

    /** The glint's own shader replaces vanilla's pipeline in the draw (ADR-0263). */
    @WrapOperation(method = "draw(Lcom/mojang/blaze3d/vertex/MeshData;)V", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"))
    private void kuruma$glintPipeline(RenderPass pass, RenderPipeline pipeline, Operation<Void> original) {
        if (RuntimeBridge.glintShaderMode() == 1) {
            original.call(pass, GlintShader.pipeline());
            pass.setUniform(GlintShader.BLOCK, RuntimeBridge.glintBlock());
        } else {
            original.call(pass, pipeline);
        }
    }

    /** With the glint laid over vanilla's, the same quads are drawn a second time with the shader. */
    @WrapOperation(method = "draw(Lcom/mojang/blaze3d/vertex/MeshData;)V", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V"))
    private void kuruma$glintOver(RenderPass pass, int baseVertex, int firstIndex, int count, int instances,
                                  Operation<Void> original) {
        original.call(pass, baseVertex, firstIndex, count, instances);
        if (RuntimeBridge.glintShaderMode() == 2) {
            pass.setPipeline(GlintShader.pipeline());
            pass.setUniform(GlintShader.BLOCK, RuntimeBridge.glintBlock());
            pass.drawIndexed(baseVertex, firstIndex, count, instances);
        }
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
