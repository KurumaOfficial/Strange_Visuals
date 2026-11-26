package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.api.client.TargetRings;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's target rings (ADR-0120): the marked target's models are drawn into a mask of
 * their own depth; its visible pixels seed a jump-flood distance field at half resolution, and
 * rings cut from that distance run outwards, fading to the range. Nothing hidden by the world is
 * a seed, so no ring outlines what the player cannot see.
 */
public final class TargetRingsEffect {

    private static final int MAX_STEPS = 12;
    private static final long START = System.nanoTime();

    private static final RenderPipeline MASK = screenPass("target_rings_mask")
        .withSampler("TargetDepth")
        .withSampler("WorldDepth")
        .build();
    private static final RenderPipeline SEED = screenPass("target_rings_seed")
        .withSampler("InSampler")
        .build();
    private static final RenderPipeline JUMP = screenPass("target_rings_jump")
        .withSampler("InSampler")
        .withUniform("Jfa", UniformType.UNIFORM_BUFFER)
        .build();
    private static final RenderPipeline RINGS = screenPass("target_rings")
        .withSampler("InSampler")
        .withSampler("MaskSampler")
        .withUniform("Rings", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
        .build();

    private static final Matrix4f VIEW_PROJECTION = new Matrix4f();
    private static final Vector4f CORNER = new Vector4f();
    private static final int[] SCISSOR = new int[4];

    private static TextureTarget capture;
    private static TextureTarget visible;
    private static final TextureTarget[] FLOOD = new TextureTarget[2];
    private static ByteBufferBuilder geometry;
    private static MultiBufferSource.BufferSource buffers;
    private static final GpuBuffer[] JUMPS = new GpuBuffer[MAX_STEPS];
    private static GpuBuffer ringUniform;
    private static Vec3 camera = Vec3.ZERO;
    private static boolean worldFrame;
    private static boolean rendered;

    private TargetRingsEffect() {
    }

    private static RenderPipeline.Builder screenPass(String shader) {
        return RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
    }

    /** Marks the next world frame and keeps the matrices it is drawn with, for the target's screen box. */
    public static void beginFrame(Matrix4f view, Matrix4f projection, Vec3 cameraPosition) {
        worldFrame = true;
        rendered = false;
        VIEW_PROJECTION.set(projection).mul(view);
        camera = cameraPosition;
    }

    /** Draws a marked target's animated model into the mask, with its own cut-outs and depth. */
    public static void capture(SubmitNodeStorage.ModelSubmit<?> submit, RenderType type, PoseStack pose) {
        if (!worldFrame) {
            return;
        }
        var main = Minecraft.getInstance().getMainRenderTarget();
        if (!rendered) {
            if (main.getDepthTextureView() == null) {
                return;
            }
            if (capture == null) {
                capture = new TextureTarget("kuruma target rings capture", main.width, main.height, true);
                geometry = new ByteBufferBuilder(48 * 1024);
                buffers = MultiBufferSource.immediate(geometry);
            } else if (capture.width != main.width || capture.height != main.height) {
                capture.resize(main.width, main.height);
            }
            RenderSystem.getDevice().createCommandEncoder()
                .clearColorAndDepthTextures(capture.getColorTexture(), 0, capture.getDepthTexture(), 1.0);
            rendered = true;
        }
        var previousColor = RenderSystem.outputColorTextureOverride;
        var previousDepth = RenderSystem.outputDepthTextureOverride;
        try {
            RenderSystem.outputColorTextureOverride = capture.getColorTextureView();
            RenderSystem.outputDepthTextureOverride = capture.getDepthTextureView();
            var vertices = buffers.getBuffer(type);
            var sprite = submit.sprite();
            submit.model().renderToBuffer(pose, sprite == null ? vertices : sprite.wrap(vertices),
                submit.lightCoords(), submit.overlayCoords(), submit.tintedColor());
            buffers.endBatch(type);
        } finally {
            RenderSystem.outputColorTextureOverride = previousColor;
            RenderSystem.outputDepthTextureOverride = previousDepth;
        }
    }

    /** Whether a selected model was captured in this world frame. */
    public static boolean hasCapture() {
        return worldFrame && rendered;
    }

    /**
     * Draws the rings onto the main frame, before its depth is cleared for the first-person hand.
     */
    public static void composite(TargetRings.Look look) {
        worldFrame = false;
        if (!rendered || look == null) {
            return;
        }
        rendered = false;
        var main = Minecraft.getInstance().getMainRenderTarget();
        if (main.getDepthTextureView() == null || main.getColorTextureView() == null) {
            return;
        }
        int width = main.width;
        int height = main.height;
        int halfWidth = (width + 1) / 2;
        int halfHeight = (height + 1) / 2;
        if (visible == null) {
            visible = new TextureTarget("kuruma target rings mask", width, height, false);
        } else if (visible.width != width || visible.height != height) {
            visible.resize(width, height);
        }
        for (int i = 0; i < FLOOD.length; i++) {
            if (FLOOD[i] == null) {
                FLOOD[i] = new TextureTarget("kuruma target rings flood " + i, halfWidth, halfHeight, false);
            } else if (FLOOD[i].width != halfWidth || FLOOD[i].height != halfHeight) {
                FLOOD[i].resize(halfWidth, halfHeight);
            }
        }
        float scale = (float) width / Math.max(1, Minecraft.getInstance().getWindow().getWidth());
        float step = look.step() * scale;
        float ringWidth = look.width() * scale;
        float range = look.range() * scale;
        float reach = range + ringWidth * 0.5f + 2.0f;
        int steps = jumpSteps(reach);
        int[] scissor = look.box() == null ? null : screenBox(look.box(), width, height, reach);
        float phase = (float) ((System.nanoTime() - START) / 1.0e9 * look.speed() / look.step() % 1.0);

        var device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuSampler nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        encoder.clearColorTexture(FLOOD[0].getColorTexture(), -1);
        encoder.clearColorTexture(FLOOD[1].getColorTexture(), -1);
        encoder.clearColorTexture(visible.getColorTexture(), 0);
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma target rings mask", visible.getColorTextureView(),
            OptionalInt.empty())) {
            if (scissor != null) {
                pass.enableScissor(scissor[0], scissor[1], scissor[2], scissor[3]);
            }
            pass.setPipeline(MASK);
            pass.bindTexture("TargetDepth", capture.getDepthTextureView(), nearest);
            pass.bindTexture("WorldDepth", main.getDepthTextureView(), nearest);
            pass.draw(0, 3);
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma target rings seed", FLOOD[0].getColorTextureView(),
            OptionalInt.empty())) {
            halfScissor(pass, scissor);
            pass.setPipeline(SEED);
            pass.bindTexture("InSampler", visible.getColorTextureView(), nearest);
            pass.draw(0, 3);
        }
        int from = 0;
        for (int i = 0; i < steps; i++) {
            GpuBuffer jump = jumpUniform(device, encoder, i, 1 << steps - 1 - i);
            int to = 1 - from;
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma target rings jump",
                FLOOD[to].getColorTextureView(), OptionalInt.empty())) {
                halfScissor(pass, scissor);
                pass.setPipeline(JUMP);
                pass.setUniform("Jfa", jump);
                pass.bindTexture("InSampler", FLOOD[from].getColorTextureView(), nearest);
                pass.draw(0, 3);
            }
            from = to;
        }
        if (ringUniform == null) {
            ringUniform = device.createBuffer(() -> "kuruma target rings", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 32);
        }
        int rgb = look.rgb();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var data = Std140Builder.onStack(stack, 32)
                .putVec4(step, ringWidth, phase, range)
                .putVec4((rgb >>> 16 & 255) / 255.0f, (rgb >>> 8 & 255) / 255.0f, (rgb & 255) / 255.0f, 1.0f);
            encoder.writeToBuffer(ringUniform.slice(), data.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma target rings", main.getColorTextureView(),
            OptionalInt.empty())) {
            if (scissor != null) {
                pass.enableScissor(scissor[0], scissor[1], scissor[2], scissor[3]);
            }
            pass.setPipeline(RINGS);
            pass.setUniform("Rings", ringUniform);
            pass.bindTexture("InSampler", FLOOD[from].getColorTextureView(), nearest);
            pass.bindTexture("MaskSampler", visible.getColorTextureView(), nearest);
            pass.draw(0, 3);
        }
    }

    /** Jump-flood passes for a distance of {@code reach} full pixels: the smallest n with 2^n - 1 >= reach / 2, at most 12. */
    static int jumpSteps(float reach) {
        int steps = 1;
        while ((1 << steps) - 1 < reach / 2.0f && steps < MAX_STEPS) {
            steps++;
        }
        return steps;
    }

    private static GpuBuffer jumpUniform(com.mojang.blaze3d.systems.GpuDevice device, CommandEncoder encoder, int index,
                                         float distance) {
        GpuBuffer buffer = JUMPS[index];
        if (buffer == null) {
            buffer = device.createBuffer(() -> "kuruma target rings jump", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 16);
            JUMPS[index] = buffer;
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            encoder.writeToBuffer(buffer.slice(), Std140Builder.onStack(stack, 16).putVec4(distance, 0, 0, 0).get());
        }
        return buffer;
    }

    private static void halfScissor(RenderPass pass, int[] scissor) {
        if (scissor != null) {
            int x = scissor[0] / 2;
            int y = scissor[1] / 2;
            int right = (scissor[0] + scissor[2] + 1) / 2;
            int top = (scissor[1] + scissor[3] + 1) / 2;
            pass.enableScissor(x, y, right - x, top - y);
        }
    }

    /**
     * The screen rectangle (x, y, width, height from the bottom left) round {@code box} grown by a
     * block, widened by {@code margin} pixels; {@code null} - the whole frame - when a corner is
     * behind the camera or nothing is left on screen.
     */
    static int[] screenBox(AABB box, int width, int height, float margin) {
        AABB grown = box.inflate(1.0);
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        for (int i = 0; i < 8; i++) {
            double x = (i & 1) == 0 ? grown.minX : grown.maxX;
            double y = (i & 2) == 0 ? grown.minY : grown.maxY;
            double z = (i & 4) == 0 ? grown.minZ : grown.maxZ;
            CORNER.set((float) (x - camera.x), (float) (y - camera.y), (float) (z - camera.z), 1.0f).mul(VIEW_PROJECTION);
            if (CORNER.w <= 1.0e-4f) {
                return null;
            }
            float sx = (CORNER.x / CORNER.w * 0.5f + 0.5f) * width;
            float sy = (CORNER.y / CORNER.w * 0.5f + 0.5f) * height;
            minX = Math.min(minX, sx);
            maxX = Math.max(maxX, sx);
            minY = Math.min(minY, sy);
            maxY = Math.max(maxY, sy);
        }
        int x0 = Math.clamp((int) Math.floor(minX - margin), 0, width);
        int y0 = Math.clamp((int) Math.floor(minY - margin), 0, height);
        int x1 = Math.clamp((int) Math.ceil(maxX + margin), 0, width);
        int y1 = Math.clamp((int) Math.ceil(maxY + margin), 0, height);
        if (x1 - x0 <= 0 || y1 - y0 <= 0) {
            return null;
        }
        SCISSOR[0] = x0;
        SCISSOR[1] = y0;
        SCISSOR[2] = x1 - x0;
        SCISSOR[3] = y1 - y0;
        return SCISSOR;
    }

    /** Releases the effect when it is turned off. Render thread only. */
    public static void release() {
        worldFrame = false;
        rendered = false;
        if (capture != null) {
            capture.destroyBuffers();
            capture = null;
            geometry.close();
            geometry = null;
            buffers = null;
        }
        if (visible != null) {
            visible.destroyBuffers();
            visible = null;
        }
        for (int i = 0; i < FLOOD.length; i++) {
            if (FLOOD[i] != null) {
                FLOOD[i].destroyBuffers();
                FLOOD[i] = null;
            }
        }
        for (int i = 0; i < JUMPS.length; i++) {
            if (JUMPS[i] != null) {
                JUMPS[i].close();
                JUMPS[i] = null;
            }
        }
        if (ringUniform != null) {
            ringUniform.close();
            ringUniform = null;
        }
    }
}
