package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.api.client.PlayerOutlines;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.lwjgl.system.MemoryStack;

/** Captures rendered player depth and composites a silhouette against final world depth. */
public final class PlayerOutlineEffect {

    private static final String UNIFORMS = "PlayerOutline";
    private static final int UNIFORM_SIZE = 32;
    private static final RenderPipeline COMPOSITE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/player_outline"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/player_outline"))
        .withSampler("PlayerDepth")
        .withSampler("WorldDepth")
        .withUniform(UNIFORMS, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static TextureTarget mask;
    private static ByteBufferBuilder geometry;
    private static MultiBufferSource.BufferSource buffers;
    private static GpuBuffer uniform;
    private static PlayerOutlines.Look uploaded;
    private static boolean worldFrame;
    private static boolean rendered;

    private PlayerOutlineEffect() {
    }

    /** Marks the next world frame, leaving mask allocation until it receives a model. */
    public static void beginFrame() {
        worldFrame = true;
        rendered = false;
    }

    /** Copies already-animated and textured geometry with its original cutouts and depth rules. */
    public static void capture(SubmitNodeStorage.ModelSubmit<?> submit, RenderType type, PoseStack pose) {
        if (!worldFrame) {
            return;
        }
        if (!rendered) {
            var main = Minecraft.getInstance().getMainRenderTarget();
            if (main.getDepthTextureView() == null) {
                return;
            }
            if (mask == null) {
                mask = new TextureTarget("kuruma player silhouette", main.width, main.height, true);
                geometry = new ByteBufferBuilder(48 * 1024);
                buffers = MultiBufferSource.immediate(geometry);
            } else if (mask.width != main.width || mask.height != main.height) {
                mask.resize(main.width, main.height);
            }
            RenderSystem.getDevice().createCommandEncoder()
                .clearColorAndDepthTextures(mask.getColorTexture(), 0, mask.getDepthTexture(), 1.0);
            rendered = true;
        }

        var previousColor = RenderSystem.outputColorTextureOverride;
        var previousDepth = RenderSystem.outputDepthTextureOverride;
        try {
            RenderSystem.outputColorTextureOverride = mask.getColorTextureView();
            RenderSystem.outputDepthTextureOverride = mask.getDepthTextureView();
            var vertices = buffers.getBuffer(type);
            var sprite = submit.sprite();
            submit.model().renderToBuffer(pose, sprite == null ? vertices : sprite.wrap(vertices),
                submit.lightCoords(), submit.overlayCoords(), submit.tintedColor());
            // Flush while the original world projection, light and render type are active.
            buffers.endBatch(type);
        } finally {
            RenderSystem.outputColorTextureOverride = previousColor;
            RenderSystem.outputDepthTextureOverride = previousDepth;
        }
    }

    /** Draws the visible silhouette, or the mask glow of ADR-0210, before the world depth buffer is cleared for first-person hands. */
    public static void composite(PlayerOutlines.Look look) {
        worldFrame = false;
        if (!rendered || look == null) {
            return;
        }
        rendered = false;
        var main = Minecraft.getInstance().getMainRenderTarget();
        if (main.getDepthTextureView() == null || main.getColorTextureView() == null) {
            return;
        }
        if (look.glow()) {
            PlayerGlowPass.draw(mask.getDepthTextureView(), look.color(), look.intensity());
            return;
        }
        var device = RenderSystem.getDevice();
        var encoder = device.createCommandEncoder();
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma player outline uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        if (!look.equals(uploaded)) {
            int color = look.color();
            try (MemoryStack stack = MemoryStack.stackPush()) {
                var data = Std140Builder.onStack(stack, UNIFORM_SIZE)
                    .putVec4((color >>> 16 & 255) / 255.0f, (color >>> 8 & 255) / 255.0f, (color & 255) / 255.0f,
                        (color >>> 24) / 255.0f)
                    .putVec4(look.radius(), look.intensity(), look.sharpness(), 0f);
                encoder.writeToBuffer(uniform.slice(), data.get());
            }
            uploaded = look;
        }
        var sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        try (var pass = encoder.createRenderPass(() -> "kuruma visible player outlines", main.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(COMPOSITE);
            pass.bindTexture("PlayerDepth", mask.getDepthTextureView(), sampler);
            pass.bindTexture("WorldDepth", main.getDepthTextureView(), sampler);
            pass.setUniform(UNIFORMS, uniform);
            pass.draw(0, 3);
        }
    }

    /** Releases the effect when it is turned off. Render thread only. */
    public static void release() {
        worldFrame = false;
        rendered = false;
        PlayerGlowPass.release();
        if (mask != null) {
            mask.destroyBuffers();
            mask = null;
            geometry.close();
            geometry = null;
            buffers = null;
        }
        if (uniform != null) {
            uniform.close();
            uniform = null;
            uploaded = null;
        }
    }
}
