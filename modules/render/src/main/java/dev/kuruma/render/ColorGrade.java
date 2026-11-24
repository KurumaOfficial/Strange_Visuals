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
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * Colour grading of the finished world image (world and hand, before the GUI): exposure in stops,
 * vibrance and a multiplied tint, through {@code kuruma:core/color_grade}. Neutral values skip
 * the pass. Render thread only.
 */
public final class ColorGrade {

    private static final int UNIFORM_SIZE = 32;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/color_grade"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/color_grade"))
        .withSampler("SceneSampler")
        .withUniform("ColorGrade", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static GpuBuffer uniform;

    private ColorGrade() {
    }

    /** Whether the grade changes nothing: a white tint (alpha included) and no vibrance or exposure. */
    static boolean neutral(int tint, float vibrance, float exposure) {
        return tint == 0xFFFFFFFF && vibrance == 0.0f && exposure == 0.0f;
    }

    /**
     * Grades the main target in place.
     *
     * @param tint ARGB multiplied in; its alpha only counts for whether the tint is neutral
     * @param vibrance -1 to 1
     * @param exposure in stops
     */
    public static void apply(int tint, float vibrance, float exposure) {
        if (neutral(tint, vibrance, exposure)) {
            return;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null || target.getColorTextureView() == null) {
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuTextureView scene = ScreenFilter.copyScene(device, target, encoder);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma colour grade uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            builder.putVec4((tint >> 16 & 0xFF) / 255.0f, (tint >> 8 & 0xFF) / 255.0f, (tint & 0xFF) / 255.0f, 0.0f);
            builder.putVec4(vibrance, exposure, 0.0f, 0.0f);
            encoder.writeToBuffer(uniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma colour grade", target.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("SceneSampler", scene, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform("ColorGrade", uniform);
            pass.draw(0, 3);
        }
    }
}
