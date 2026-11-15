package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.shaders.ShaderType;
import dev.kuruma.render.KurumaShaders;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Teaches the vanilla shader manager the client's own shaders.
 *
 * <p>Pipelines built by the mod are not in the static registry, so the manager has no source for
 * them and refuses to compile at draw time. For the {@code kuruma:} namespace the source comes from
 * the mod's class path instead; every other lookup is untouched.
 */
@Mixin(ShaderManager.class)
public abstract class ShaderManagerMixin {

    @Inject(method = "getShader", at = @At("HEAD"), cancellable = true)
    private static void kuruma$shaderSource(Identifier id, ShaderType type, CallbackInfoReturnable<String> callbackInfo) {
        if ("kuruma".equals(id.getNamespace())) {
            String source = KurumaShaders.source(id, type);
            if (source != null) {
                callbackInfo.setReturnValue(source);
            }
        }
    }
}
