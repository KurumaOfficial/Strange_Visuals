package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's frost jump print (ADR-0203): a six-rayed ice crystal with branches growing out
 * of the jump spot, frost underneath and sparks running along it, then melting away. One flat quad
 * on the ground per print, painted by the 2.0 reference's own fragment shader with its parameters
 * (life share, seconds since the jump, seed, colour) in a uniform block; depth-tested against the
 * world, not written to depth, blended over it. Render thread.
 */
public final class JumpFrostPrints {

    private static final int PARAMS_SIZE = 32;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style6_jump_frost"))
        .withVertexShader(GuiPipelines.id("core/style6_jump_frost"))
        .withFragmentShader(GuiPipelines.id("core/style6_jump_frost"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withUniform("FrostParams", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS)
        .build();
    private static final Vector4f WHITE = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
    private static final Vector3f NO_OFFSET = new Vector3f();
    private static final Matrix4f IDENTITY = new Matrix4f();
    private static ByteBufferBuilder bytes;
    private static GpuBuffer params;

    private JumpFrostPrints() {
    }

    /**
     * Draws one print now, onto the main target.
     *
     * @param pose     the world pose the camera-relative position is given in
     * @param x        the print's centre relative to the camera
     * @param y        its height relative to the camera
     * @param z        its centre relative to the camera
     * @param radius   half the quad's side, in blocks
     * @param progress share of the print's life, 0 to 1
     * @param seconds  seconds since the jump, for the sparks
     * @param seed     0 to 1, the crystal's turn and the frost's pattern
     * @param argb     the colour; its alpha scales the whole print
     */
    public static void draw(Matrix4f pose, float x, float y, float z, float radius, float progress, float seconds,
                            float seed, int argb) {
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView color = RenderSystem.outputColorTextureOverride != null
            ? RenderSystem.outputColorTextureOverride : main.getColorTextureView();
        GpuTextureView depth = RenderSystem.outputDepthTextureOverride != null
            ? RenderSystem.outputDepthTextureOverride : main.getDepthTextureView();
        if (color == null || depth == null) {
            return;
        }
        if (bytes == null) {
            bytes = new ByteBufferBuilder(4 * DefaultVertexFormat.POSITION_TEX.getVertexSize());
        }
        BufferBuilder builder = new BufferBuilder(bytes, VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        builder.addVertex(pose, x - radius, y, z - radius).setUv(0.0f, 0.0f);
        builder.addVertex(pose, x - radius, y, z + radius).setUv(0.0f, 1.0f);
        builder.addVertex(pose, x + radius, y, z + radius).setUv(1.0f, 1.0f);
        builder.addVertex(pose, x + radius, y, z - radius).setUv(1.0f, 0.0f);
        try (MeshData mesh = builder.buildOrThrow()) {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (params == null) {
                params = RenderSystem.getDevice().createBuffer(() -> "kuruma frost print uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, PARAMS_SIZE);
            }
            try (MemoryStack stack = MemoryStack.stackPush()) {
                Std140Builder block = Std140Builder.onStack(stack, PARAMS_SIZE);
                block.putFloat(progress);
                block.putFloat(seconds);
                block.putFloat(seed);
                block.putVec4((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f,
                    (argb >>> 24) / 255.0f);
                encoder.writeToBuffer(params.slice(), block.get());
            }
            GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
                .writeTransform(RenderSystem.getModelViewMatrix(), WHITE, NO_OFFSET, IDENTITY);
            GpuBuffer vertices = DefaultVertexFormat.POSITION_TEX.uploadImmediateVertexBuffer(mesh.vertexBuffer());
            RenderSystem.AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(VertexFormat.Mode.QUADS);
            int count = mesh.drawState().indexCount();
            GpuBuffer indexBuffer = indices.getBuffer(count);
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma frost print", color, OptionalInt.empty(),
                depth, OptionalDouble.empty())) {
                pass.setPipeline(PIPELINE);
                RenderSystem.bindDefaultUniforms(pass);
                pass.setUniform("DynamicTransforms", transforms);
                pass.setUniform("FrostParams", params);
                pass.setVertexBuffer(0, vertices);
                pass.setIndexBuffer(indexBuffer, indices.type());
                pass.drawIndexed(0, 0, count, 1);
            }
        }
    }
}
