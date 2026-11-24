package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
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
import net.minecraft.client.gui.render.TextureSetup;
import org.lwjgl.system.MemoryStack;

/**
 * The style 7 style's blurred scene: what its panels mix in under their colour.
 *
 * <p>Written from style 7's {@code KawaseRenderer}: four textures of half the screen's size
 * (rounded up), linear and clamped; the scene is taken into the first with the downscale shader,
 * then three more downscale passes each into the next and three upscale passes back, the result
 * left in the first. Pass {@code i} of three moves its taps {@code 25 * 0.5 * i / 3} texels of its
 * input, times the input's width over the screen's (one half from the second pass on). The scene
 * is the screen as it is when vanilla starts drawing the GUI - the world alone - as style 7 takes it
 * before its GUI passes; style 7 refreshes it at most 30 times a second, here every frame a style 7 panel
 * is drawn, which only keeps it current. Render thread only.
 */
public final class Style7Blur {

    private static final int PASSES = 3;
    private static final float OFFSET = 25.0f;
    private static final RenderPipeline DOWN = pipeline("style7_kawase_down");
    private static final RenderPipeline UP = pipeline("style7_kawase_up");

    private static final GpuTexture[] textures = new GpuTexture[PASSES + 1];
    private static final GpuTextureView[] views = new GpuTextureView[PASSES + 1];
    private static final GpuBuffer[] uniforms = new GpuBuffer[PASSES * 2 + 1];
    private static TextureSetup setup;
    private static int width;
    private static int height;
    private static boolean requested;

    private Style7Blur() {
    }

    private static RenderPipeline pipeline(String shader) {
        return RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
            .withSampler("Sampler0")
            .withUniform("Style7Kawase", UniformType.UNIFORM_BUFFER)
            .build();
    }

    /** Style 7's half size: {@code max((n + 1) / 2, 1)}. */
    static int half(int size) {
        return Math.max((size + 2 - 1) / 2, 1);
    }

    /**
     * The offset uniform of a pass, as style 7 sets it: the offset times a half, times the pass's index
     * over the count, times the input's width over the screen's (at most one).
     */
    static float passOffset(int index, int inputWidth, int screenWidth) {
        float resolutionScale = Math.min((float) inputWidth / Math.max(screenWidth, 1), 1.0f);
        return OFFSET * 0.5f * ((float) index / PASSES) * resolutionScale;
    }

    /** The blurred scene, linear and clamped; marks the blur as needed this frame. Render thread only. */
    static TextureSetup request() {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        fit(half(target.width), half(target.height));
        requested = true;
        return setup;
    }

    /**
     * Blurs the screen into the textures if a style 7 panel asked for it. Called when vanilla starts
     * drawing the GUI, before any GUI element reaches the screen. Render thread only.
     */
    static void capture() {
        if (!requested) {
            return;
        }
        requested = false;
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView scene = target.getColorTextureView();
        if (scene == null || width != half(target.width) || height != half(target.height)) {
            return;
        }
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        int slot = 0;
        pass(DOWN, scene, target.width, target.height, views[0], 0, target.width, sampler, slot++);
        for (int i = 0; i < PASSES; i++) {
            pass(DOWN, views[i], width, height, views[i + 1], i + 1, target.width, sampler, slot++);
        }
        for (int i = PASSES; i > 0; i--) {
            pass(UP, views[i], width, height, views[i - 1], i, target.width, sampler, slot++);
        }
    }

    private static void pass(RenderPipeline pipeline, GpuTextureView input, int inputWidth, int inputHeight,
                             GpuTextureView output, int index, int screenWidth, GpuSampler sampler, int slot) {
        GpuDevice device = RenderSystem.getDevice();
        if (uniforms[slot] == null) {
            uniforms[slot] = device.createBuffer(() -> "kuruma style7 blur uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 32);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, 32);
            builder.putVec4(1.0f / inputWidth, 1.0f / inputHeight, 1.0f / width, 1.0f / height);
            builder.putVec4(passOffset(index, inputWidth, screenWidth), 0, 0, 0);
            device.createCommandEncoder().writeToBuffer(uniforms[slot].slice(), builder.get());
        }
        try (RenderPass pass = device.createCommandEncoder().createRenderPass(() -> "kuruma style7 blur", output,
            OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.bindTexture("Sampler0", input, sampler);
            pass.setUniform("Style7Kawase", uniforms[slot]);
            pass.draw(0, 3);
        }
    }

    private static void fit(int w, int h) {
        if (setup != null && w == width && h == height) {
            return;
        }
        for (int i = 0; i < textures.length; i++) {
            if (textures[i] != null) {
                views[i].close();
                textures[i].close();
            }
        }
        GpuDevice device = RenderSystem.getDevice();
        for (int i = 0; i < textures.length; i++) {
            int level = i;
            textures[i] = device.createTexture(() -> "kuruma style7 blur " + level,
                GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, w, h, 1, 1);
            views[i] = device.createTextureView(textures[i]);
        }
        width = w;
        height = h;
        setup = TextureSetup.singleTexture(views[0], RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
    }
}
