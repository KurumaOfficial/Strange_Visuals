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
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * The style 8 Ambience look of the world image (ADR-0192), before the hand is drawn: a glow from
 * what is brighter than the look's cut-off, taken to half size and halved twice more, added back;
 * then exposure, contrast, saturation, a tint laid into the shadows and an edge darkening.
 *
 * <p>Three textures of 1/2, 1/4 and 1/8 of the screen (RGBA8, linear, clamped) hold the glow; with
 * no glow the cut-off pass goes straight to the eighth and is added at strength 0, as the reference
 * does. {@link #release} frees them. Render thread only.
 */
public final class AmbienceGrade {

    /** The look's numbers: contrast, a shadow tint ({@code 0xRRGGBB}) and its strength, and the glow cut-off. */
    public record Look(float contrast, int tint, float tintStrength, float glowCutoff) {}

    private static final int UNIFORM_SIZE = 64;
    private static final float NO_GLOW = 0.001f;
    private static final RenderPipeline BRIGHT = pipeline("ambience_bright", false);
    private static final RenderPipeline DOWN = pipeline("ambience_down", false);
    private static final RenderPipeline GRADE = pipeline("ambience_grade", true);

    private static final GpuTexture[] glow = new GpuTexture[3];
    private static final GpuTextureView[] glowView = new GpuTextureView[3];
    private static GpuBuffer uniform;
    private static int width;
    private static int height;

    private AmbienceGrade() {
    }

    private static RenderPipeline pipeline(String shader, boolean withGlow) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withSampler("SceneSampler")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
        if (withGlow) {
            builder.withSampler("GlowSampler");
        }
        if (!"ambience_down".equals(shader)) {
            builder.withUniform("AmbienceGrade", UniformType.UNIFORM_BUFFER);
        }
        return builder.build();
    }

    /**
     * Grades the main target in place.
     *
     * @param exposure 0.5 to 1.8, 1 unchanged
     * @param saturation 0 to 2, 1 unchanged
     * @param edge edge darkening, 0 to 1
     * @param glowStrength 0 to 2
     */
    public static void apply(Look look, float exposure, float saturation, float edge, float glowStrength) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null || target.getColorTextureView() == null) {
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        fit(device, target.width, target.height);
        GpuTextureView scene = ScreenFilter.copyScene(device, target, encoder);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            builder.putVec4(exposure, look.contrast(), saturation, edge);
            builder.putVec4((look.tint() >> 16 & 0xFF) / 255.0f, (look.tint() >> 8 & 0xFF) / 255.0f,
                (look.tint() & 0xFF) / 255.0f, look.tintStrength());
            builder.putVec4(look.glowCutoff(), glowStrength, 0.0f, 0.0f);
            builder.putVec4(target.width, target.height, 0.0f, 0.0f);
            encoder.writeToBuffer(uniform.slice(), builder.get());
        }
        GpuSampler linear = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        if (glowStrength > NO_GLOW) {
            draw(encoder, BRIGHT, scene, null, glowView[0], linear);
            draw(encoder, DOWN, glowView[0], null, glowView[1], linear);
            draw(encoder, DOWN, glowView[1], null, glowView[2], linear);
        } else {
            draw(encoder, BRIGHT, scene, null, glowView[2], linear);
        }
        draw(encoder, GRADE, scene, glowView[2], target.getColorTextureView(), linear);
    }

    private static void draw(CommandEncoder encoder, RenderPipeline pipeline, GpuTextureView input, GpuTextureView second,
                             GpuTextureView output, GpuSampler sampler) {
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma ambience", output, OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.bindTexture("SceneSampler", input, sampler);
            if (second != null) {
                pass.bindTexture("GlowSampler", second, sampler);
            }
            if (pipeline != DOWN) {
                pass.setUniform("AmbienceGrade", uniform);
            }
            pass.draw(0, 3);
        }
    }

    private static void fit(GpuDevice device, int screenWidth, int screenHeight) {
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma ambience uniforms", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UNIFORM_SIZE);
        }
        if (glow[0] != null && width == screenWidth && height == screenHeight) {
            return;
        }
        release();
        for (int level = 0; level < glow.length; level++) {
            int shift = level + 1;
            int w = Math.max(1, screenWidth >> shift);
            int h = Math.max(1, screenHeight >> shift);
            glow[level] = device.createTexture(() -> "kuruma ambience glow 1/" + (1 << shift),
                GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, w, h, 1, 1);
            glowView[level] = device.createTextureView(glow[level]);
        }
        width = screenWidth;
        height = screenHeight;
    }

    /** Frees the glow textures (the uniform buffer is a few bytes and stays). */
    public static void release() {
        for (int level = 0; level < glow.length; level++) {
            if (glowView[level] != null) {
                glowView[level].close();
                glowView[level] = null;
            }
            if (glow[level] != null) {
                glow[level].close();
                glow[level] = null;
            }
        }
    }
}
