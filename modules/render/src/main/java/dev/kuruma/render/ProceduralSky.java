package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's procedural sky (ADR-0179, ADR-0201): one of eight skies painted over the whole screen
 * just after vanilla's sky disc, from the camera's axes and the world projection's field of view.
 * The black hole is then bloomed: the screen is copied, its bright parts taken at half size, taken
 * down to 1/32 and back up with tent filters, and added back at 0.85. Render thread.
 */
public final class ProceduralSky {

    /** The skies, in the reference's order: the index is the shader's mode. */
    public enum Mode { NEBULA, AURORA, GALAXY, SUNSET, LAVA, COSMOS, BLACK_HOLE, HALLOWEEN }

    private static final int SKY_UNIFORM_SIZE = 64;
    private static final int BLOOM_UNIFORM_SIZE = 16;
    /** How strongly the black hole's bloom is added back. */
    static final float BLOOM_STRENGTH = 0.85f;

    private static final RenderPipeline SKY = pass("style6_sky").withUniform("Sky", UniformType.UNIFORM_BUFFER).build();
    private static final RenderPipeline BRIGHT = pass("style6_sky_bright").withSampler("InSampler").build();
    private static final RenderPipeline DOWN = pass("style6_sky_down").withSampler("InSampler").build();
    private static final RenderPipeline UP = pass("style6_sky_up").withSampler("LowSampler").withSampler("HighSampler").build();
    private static final RenderPipeline COMPOSITE = pass("style6_sky_composite").withSampler("InSampler")
        .withSampler("BloomSampler").withUniform("Params", UniformType.UNIFORM_BUFFER).build();

    /** The copy of the screen, then the pyramid down (half to 1/32) and up (1/16 to half). */
    private static final TextureTarget[] TARGETS = new TextureTarget[10];
    private static final int[] DIVISORS = {1, 2, 4, 8, 16, 32, 2, 4, 8, 16};
    private static final Vector3f FORWARD = new Vector3f();
    private static final Vector3f RIGHT = new Vector3f();
    private static final Vector3f UP_AXIS = new Vector3f();
    private static float projectionYScale;
    private static float projectionXScale;
    private static GpuBuffer skyUniform;
    private static GpuBuffer bloomUniform;

    private ProceduralSky() {
    }

    private static RenderPipeline.Builder pass(String shader) {
        return RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withColorWrite(true, true)
            .withCull(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
    }

    /** Takes the projection the world is drawn with this frame; called by the hooks module. */
    public static void worldProjection(Matrix4f projection) {
        projectionYScale = projection.m11();
        projectionXScale = projection.m00();
    }

    /** The world projection's vertical scale this frame ({@code m11}), 0 before one was taken. */
    static float projectionYScale() {
        return projectionYScale;
    }

    /** The world projection's horizontal scale this frame ({@code m00}), 0 before one was taken. */
    static float projectionXScale() {
        return projectionXScale;
    }

    /**
     * Paints {@code mode} at {@code time} over the main target, and blooms the black hole.
     * Nothing is drawn before a world projection was taken.
     */
    public static void draw(int mode, float time) {
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft.getMainRenderTarget();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        GpuTextureView view = main.getColorTextureView();
        if (camera == null || view == null) {
            return;
        }
        if (projectionYScale != 0.0f && projectionXScale != 0.0f) {
            Quaternionf rotation = camera.rotation();
            rotation.transform(0.0f, 0.0f, -1.0f, FORWARD);
            rotation.transform(1.0f, 0.0f, 0.0f, RIGHT);
            rotation.transform(0.0f, 1.0f, 0.0f, UP_AXIS);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (skyUniform == null) {
                skyUniform = RenderSystem.getDevice().createBuffer(() -> "kuruma sky uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, SKY_UNIFORM_SIZE);
            }
            try (MemoryStack stack = MemoryStack.stackPush()) {
                Std140Builder builder = Std140Builder.onStack(stack, SKY_UNIFORM_SIZE);
                builder.putVec4(time, mode, 1.0f / projectionYScale, projectionYScale / projectionXScale);
                builder.putVec4(FORWARD.x, FORWARD.y, FORWARD.z, 0.0f);
                builder.putVec4(RIGHT.x, RIGHT.y, RIGHT.z, 0.0f);
                builder.putVec4(UP_AXIS.x, UP_AXIS.y, UP_AXIS.z, 0.0f);
                encoder.writeToBuffer(skyUniform.slice(), builder.get());
            }
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky", view, OptionalInt.empty())) {
                pass.setPipeline(SKY);
                pass.setUniform("Sky", skyUniform);
                pass.draw(0, 3);
            }
        }
        if (mode == Mode.BLACK_HOLE.ordinal()) {
            bloom(main);
        }
    }

    private static void bloom(RenderTarget main) {
        int width = Math.max(main.width, 1);
        int height = Math.max(main.height, 1);
        for (int i = 0; i < TARGETS.length; i++) {
            int w = Math.max(width / DIVISORS[i], 1);
            int h = Math.max(height / DIVISORS[i], 1);
            if (TARGETS[i] == null) {
                TARGETS[i] = new TextureTarget("kuruma sky bloom " + i, w, h, false);
            } else if (TARGETS[i].width != w || TARGETS[i].height != h) {
                TARGETS[i].resize(w, h);
            }
        }
        if (main.getColorTexture() == null || TARGETS[0].getColorTexture() == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        GpuSampler linear = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        encoder.copyTextureToTexture(main.getColorTexture(), TARGETS[0].getColorTexture(), 0, 0, 0, 0, 0, width, height);
        single(encoder, "kuruma sky bloom bright", TARGETS[1], BRIGHT, TARGETS[0], linear);
        for (int level = 2; level <= 5; level++) {
            single(encoder, "kuruma sky bloom down", TARGETS[level], DOWN, TARGETS[level - 1], linear);
        }
        // Up: 1/32 onto 1/16 into the 1/16 target, then each result onto the next larger level.
        up(encoder, TARGETS[9], TARGETS[5], TARGETS[4], linear);
        up(encoder, TARGETS[8], TARGETS[9], TARGETS[3], linear);
        up(encoder, TARGETS[7], TARGETS[8], TARGETS[2], linear);
        up(encoder, TARGETS[6], TARGETS[7], TARGETS[1], linear);
        if (bloomUniform == null) {
            bloomUniform = RenderSystem.getDevice().createBuffer(() -> "kuruma sky bloom uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, BLOOM_UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, BLOOM_UNIFORM_SIZE);
            builder.putVec4(BLOOM_STRENGTH, 0.0f, 0.0f, 0.0f);
            encoder.writeToBuffer(bloomUniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky bloom composite", main.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(COMPOSITE);
            pass.setUniform("Params", bloomUniform);
            pass.bindTexture("InSampler", TARGETS[0].getColorTextureView(), linear);
            pass.bindTexture("BloomSampler", TARGETS[6].getColorTextureView(), linear);
            pass.draw(0, 3);
        }
    }

    private static void single(CommandEncoder encoder, String label, TextureTarget into, RenderPipeline pipeline,
                               TextureTarget from, GpuSampler sampler) {
        try (RenderPass pass = encoder.createRenderPass(() -> label, into.getColorTextureView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.bindTexture("InSampler", from.getColorTextureView(), sampler);
            pass.draw(0, 3);
        }
    }

    private static void up(CommandEncoder encoder, TextureTarget into, TextureTarget low, TextureTarget high, GpuSampler sampler) {
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky bloom up", into.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(UP);
            pass.bindTexture("LowSampler", low.getColorTextureView(), sampler);
            pass.bindTexture("HighSampler", high.getColorTextureView(), sampler);
            pass.draw(0, 3);
        }
    }
}
