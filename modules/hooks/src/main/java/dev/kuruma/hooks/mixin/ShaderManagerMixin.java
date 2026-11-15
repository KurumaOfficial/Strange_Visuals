package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.shaders.ShaderType;
import dev.kuruma.render.GuiPipelines;
import dev.kuruma.render.GuiShaders;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Gives vanilla's shader manager the source of the client's own shaders.
 *
 * <p>Without Fabric API the mod's assets are not in the resource manager, so a {@code kuruma:}
 * shader would have no source when vanilla compiles a pipeline - on first use and after every
 * resource reload. For that namespace the source comes from the render module; every other lookup
 * is untouched.
 */
@Mixin(ShaderManager.class)
public abstract class ShaderManagerMixin {

    @Inject(method = "getShader", at = @At("HEAD"), cancellable = true)
    private void kuruma$shaderSource(Identifier id, ShaderType type, CallbackInfoReturnable<String> callbackInfo) {
        if (GuiPipelines.NAMESPACE.equals(id.getNamespace())) {
            String source = GuiShaders.SOURCE.get(id, type);
            if (source != null) {
                callbackInfo.setReturnValue(source);
            }
        }
    }
}
