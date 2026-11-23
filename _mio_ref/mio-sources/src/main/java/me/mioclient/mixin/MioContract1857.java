package me.mioclient.mixin;

import java.util.Map;
import net.minecraft.client.gl.PostEffectPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PostEffectPass.class)
public interface MioContract1857 {
   @Accessor("uniformBuffers")
   Map mio$getBuffers();
}
