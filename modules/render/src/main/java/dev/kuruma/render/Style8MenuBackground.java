package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * The eighth style's main menu background (ADR-0220): one of the fifteen shader presets painted over
 * the whole window, the first being the cosmos. The shader is the reference's, taken as it is
 * (ADR-0219). Render thread.
 */
public final class Style8MenuBackground {

    /** The preset the menu opens with. */
    public static final int COSMOS = 0;
    private static final int BLOCK_SIZE = 48;
    private static final long STARTED = System.nanoTime();

    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style8_menu_background"))
        .withVertexShader(GuiPipelines.id("core/style8_screen"))
        .withFragmentShader(GuiPipelines.id("core/style8_menu_background"))
        .withUniform("MenuBackgroundData", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static GpuBuffer block;

    private Style8MenuBackground() {
    }

    /**
     * Paints the background over the window.
     *
     * @param opened how far the menu has opened, 0 to 1: the shader sweeps a light across while it is below 1
     * @param preset 0 to 14
     * @param intensity the shader's strength, 1 as the reference draws it
     * @param darkening how much the picture is darkened, 0 to 1
     * @param opacity how much of what is below shows through, 1 for none
     * @param accent the accent, {@code 0xRRGGBB}
     */
    public static void draw(float opened, int preset, float intensity, float darkening, float opacity, int accent) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTextureView() == null) {
            return;
        }
        if (block == null) {
            block = RenderSystem.getDevice().createBuffer(() -> "kuruma style 8 menu background",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, BLOCK_SIZE);
        }
        float seconds = (System.nanoTime() - STARTED) / 1_000_000_000.0f;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, BLOCK_SIZE);
            builder.putVec4(target.width, target.height, 0.0f, darkening);
            builder.putVec4(seconds, opened, preset, intensity);
            builder.putVec4((accent >> 16 & 0xFF) / 255.0f, (accent >> 8 & 0xFF) / 255.0f, (accent & 0xFF) / 255.0f,
                opacity);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(block.slice(), builder.get());
        }
        try (RenderPass pass = RenderSystem.getDevice().createCommandEncoder()
            .createRenderPass(() -> "kuruma style 8 menu background", target.getColorTextureView(), OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.setUniform("MenuBackgroundData", block);
            pass.draw(0, 3);
        }
    }
}
