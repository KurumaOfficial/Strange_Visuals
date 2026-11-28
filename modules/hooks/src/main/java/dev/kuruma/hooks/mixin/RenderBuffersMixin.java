package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the render types that must be drawn after vanilla's own fixed buffers to the end of the
 * fixed buffer list: the sixth style's item patterns draw over the item sheets they cover
 * (ADR-0178), as the shared buffer would draw them under the items.
 */
@Mixin(RenderBuffers.class)
abstract class RenderBuffersMixin {

    @Inject(method = "method_54639", at = @At("RETURN"))
    private void kuruma$lateFixedBuffers(Object2ObjectLinkedOpenHashMap<RenderType, ByteBufferBuilder> buffers,
                                         CallbackInfo callbackInfo) {
        for (RenderType type : dev.kuruma.render.HandSilhouettes.lateFixedTypes()) {
            buffers.put(type, new ByteBufferBuilder(type.bufferSize()));
        }
    }
}
