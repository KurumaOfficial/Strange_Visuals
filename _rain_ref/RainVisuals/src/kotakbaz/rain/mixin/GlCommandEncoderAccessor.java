package kotakbaz.rain.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import net.minecraft.client.gl.GlCommandEncoder;
import net.minecraft.client.gl.ShaderProgram;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GlCommandEncoder.class)
public interface GlCommandEncoderAccessor {
    public @Accessor("currentProgram") void rain$setLastProgram(ShaderProgram shaderprogram);

    public @Accessor("currentPipeline") void rain$setLastPipeline(RenderPipeline renderpipeline);
}
