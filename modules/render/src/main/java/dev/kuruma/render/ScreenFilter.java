package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * Strange Visuals' screen filters over the finished world image (world and hand, before the GUI):
 * the image is copied aside and drawn back through {@code kuruma:core/screen_filter}, replacing
 * it. Render thread only.
 */
public final class ScreenFilter {

    /** The filter's settings; the neutral values change nothing and skip the pass. */
    public static final class Params {
        public float brightness;
        public float contrast = 1;
        public float saturation = 1;
        public float exposure = 1;
        public float gamma = 1;
        public float vignette;
        public float grain;
        /** ARGB; the alpha weighs the tint as the reference does. */
        public int tint = 0xFFFFFFFF;
        public float tintStrength;

        /** Whether any setting differs from neutral, as the reference decides whether to filter. */
        boolean visible() {
            float e = 0.0001f;
            return Math.abs(brightness) > e || Math.abs(contrast - 1) > e || Math.abs(saturation - 1) > e
                || Math.abs(exposure - 1) > e || Math.abs(gamma - 1) > e || Math.abs(vignette) > e
                || Math.abs(grain) > e || Math.abs(tintStrength) > e;
        }
    }

    private static final int UNIFORM_SIZE = 64;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/screen_filter"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/screen_filter"))
        .withSampler("SceneSampler")
        .withUniform("ScreenFilter", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();
    private static final long START = System.nanoTime();

    private static GpuTexture scene;
    private static GpuTextureView sceneView;
    private static GpuBuffer uniform;

    private ScreenFilter() {
    }

    /** Filters the main target in place; does nothing while every setting is neutral. */
    public static void apply(Params params) {
        apply(params, null, 0f);
    }

    /** Grades the image after optional temporal accumulation, before its presentation to the HUD. */
    public static void apply(Params params, ScreenMotionBlur motion, float strength) {
        boolean grade = params.visible();
        if (!grade && motion == null) {
            return;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null || target.getColorTextureView() == null) {
            if (motion != null) {
                motion.close();
            }
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuTextureView blurred = motion == null ? null : motion.accumulate(device, encoder, target, strength);
        if (grade) {
            GpuTextureView sample = blurred == null ? copyScene(device, target, encoder) : blurred;
            grade(params, target, device, encoder, sample);
        } else if (motion != null) {
            motion.present(encoder, target, blurred);
        }
    }

    private static void grade(Params params, RenderTarget target, GpuDevice device, CommandEncoder encoder,
                              GpuTextureView sample) {
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma screen filter uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            builder.putVec4(params.brightness, params.contrast, params.saturation, params.exposure);
            builder.putVec4(params.gamma, params.vignette, params.grain, params.tintStrength);
            int tint = params.tint;
            builder.putVec4((tint >> 16 & 0xFF) / 255f, (tint >> 8 & 0xFF) / 255f, (tint & 0xFF) / 255f,
                (tint >>> 24) / 255f);
            builder.putFloat((System.nanoTime() - START) / 1_000_000_000f);
            encoder.writeToBuffer(uniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma screen filter", target.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("SceneSampler", sample, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform("ScreenFilter", uniform);
            pass.draw(0, 3);
        }
    }

    /** Captures the target for immediate consumption by a fullscreen pass on the render thread. */
    static GpuTextureView copyScene(GpuDevice device, RenderTarget target, CommandEncoder encoder) {
        fit(device, target);
        encoder.copyTextureToTexture(target.getColorTexture(), scene, 0, 0, 0, 0, 0, target.width, target.height);
        return sceneView;
    }

    private static void fit(GpuDevice device, RenderTarget target) {
        if (scene != null && scene.getWidth(0) == target.width && scene.getHeight(0) == target.height) {
            return;
        }
        release();
        scene = device.createTexture(() -> "kuruma screen filter: scene",
            GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8,
            target.width, target.height, 1, 1);
        sceneView = device.createTextureView(scene);
    }

    /** Frees the shared scene copy when a filter is switched off. */
    public static void release() {
        if (sceneView != null) {
            sceneView.close();
            sceneView = null;
        }
        if (scene != null) {
            scene.close();
            scene = null;
        }
    }
}
