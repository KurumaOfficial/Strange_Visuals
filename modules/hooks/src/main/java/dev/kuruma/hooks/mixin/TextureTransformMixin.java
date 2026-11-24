package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** The enchantment glint pattern's scale ({@link OverrideSlots#GLINT}). */
@Mixin(TextureTransform.class)
abstract class TextureTransformMixin {

    @ModifyArg(method = "setupGlintTexturing(F)Lorg/joml/Matrix4f;",
        at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;scale(F)Lorg/joml/Matrix4f;", remap = false))
    private static float kuruma$glintScale(float scale) {
        return RuntimeBridge.glintScale(scale);
    }
}
