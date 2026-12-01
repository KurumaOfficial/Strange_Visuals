package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.minecraft.client.Minecraft;
import net.minecraft.data.AtlasIds;

/**
 * The enchantment glint drawn by a shader of its own (ADR-0263): the pipeline is vanilla's glint pipeline (same
 * vertex layout, depth test, blend) with the pattern shader {@code style6_enchant_glint}, and its parameters travel
 * in one uniform block written before the glint's render pass opens. Render thread.
 */
public final class GlintShader {

    /** The name of the block in the shader. */
    public static final String BLOCK = "GlintBlock";
    /** Bytes of the block: four vec4. */
    private static final int SIZE = 64;
    /** The size in texels of the texture an entity's glint draws over (skins and armour are 64 wide). */
    private static final float ENTITY_TEXELS = 64.0f;
    private static final long START = System.nanoTime();

    private static RenderPipeline pipeline;
    private static GpuBuffer buffer;
    private static final ByteBuffer SCRATCH = ByteBuffer.allocateDirect(SIZE).order(ByteOrder.nativeOrder());

    private GlintShader() {
    }

    /** The shader's pipeline, built on first use. */
    public static RenderPipeline pipeline() {
        if (pipeline == null) {
            pipeline = RenderPipeline.builder()
                .withLocation(GuiPipelines.id("pipeline/style6_enchant_glint"))
                .withVertexShader(GuiPipelines.id("core/style6_enchant_glint"))
                .withFragmentShader(GuiPipelines.id("core/style6_enchant_glint"))
                .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                .withUniform("Fog", UniformType.UNIFORM_BUFFER)
                .withUniform("Globals", UniformType.UNIFORM_BUFFER)
                .withUniform(BLOCK, UniformType.UNIFORM_BUFFER)
                .withDepthWrite(false)
                .withCull(false)
                .withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
                .withBlend(BlendFunction.GLINT)
                .withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS)
                .build();
        }
        return pipeline;
    }

    /**
     * The size in texels of the texture under a glint: the item atlas for items in hand and in the world,
     * 64 for an entity's or armour's.
     */
    public static float texels(boolean item) {
        if (!item) {
            return ENTITY_TEXELS;
        }
        var atlas = Minecraft.getInstance().getTextureManager().getTexture(AtlasIds.ITEMS);
        return atlas.getTexture().getWidth(0);
    }

    /** The colour's red, green and blue weakened by its alpha: the glint adds light, a clear colour is less of it. */
    static float channel(int argb, int shift) {
        return (argb >> shift & 0xFF) / 255.0f * ((argb >>> 24) / 255.0f);
    }

    /**
     * Writes the block for the next draw and returns its slice; call it before the render pass opens.
     *
     * @param colorA first colour, ARGB
     * @param colorB second colour, ARGB (the gradient's end)
     * @param mode 0 static, 1 gradient, 2 pearl
     * @param pattern 0 silk, 1 snake, 2 pixels
     * @param speed time multiplier
     * @param scale pattern scale, 1 is the default
     * @param brightness light multiplier
     * @param texels size in texels of the texture under the glint
     */
    public static GpuBufferSlice write(int colorA, int colorB, int mode, int pattern, float speed, float scale,
                                       float brightness, float texels) {
        float seconds = (System.nanoTime() - START) / 1.0e9f * speed;
        ByteBuffer data = SCRATCH;
        data.clear();
        data.putFloat(channel(colorA, 16)).putFloat(channel(colorA, 8)).putFloat(channel(colorA, 0)).putFloat(brightness);
        data.putFloat(channel(colorB, 16)).putFloat(channel(colorB, 8)).putFloat(channel(colorB, 0)).putFloat(0.0f);
        data.putFloat(mode).putFloat(pattern).putFloat(seconds).putFloat(0.0f);
        // Units of pattern per texel: a 16 by 16 item is four at the default scale.
        data.putFloat(texels).putFloat(texels).putFloat(0.25f * scale).putFloat(0.0f);
        data.flip();
        if (buffer == null) {
            buffer = RenderSystem.getDevice().createBuffer(() -> "kuruma glint block",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, SIZE);
        }
        GpuBufferSlice slice = buffer.slice(0, SIZE);
        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(slice, data);
        return slice;
    }
}
