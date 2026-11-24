package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.api.client.OverrideSlots.WorldTintValue;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/** Multiplies the finished level image just before the hand, preserving its alpha and depth. */
public final class WorldTint {

    /** The style 4 colour formula, with HSV saturation as the tint strength. */
    public static WorldTintValue fromRgb(int rgb) {
        float red = (rgb >>> 16 & 255) / 255.0f;
        float green = (rgb >>> 8 & 255) / 255.0f;
        float blue = (rgb & 255) / 255.0f;
        float max = Math.max(red, Math.max(green, blue));
        float min = Math.min(red, Math.min(green, blue));
        if (max == min) {
            return WorldTintValue.NEUTRAL;
        }
        float saturation = (max - min) / max;
        float neutralStrength = 1.0f - saturation;
        return new WorldTintValue(neutralStrength + saturation * red,
            neutralStrength + saturation * green, neutralStrength + saturation * blue);
    }

    private static final String BLOCK = "WorldTint";
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/world_tint"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/world_tint"))
        .withSampler("SceneSampler")
        .withUniform(BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static GpuBuffer uniform;
    private static WorldTintValue uploaded;

    private WorldTint() {
    }

    /** Applies the tint using the same GPU scene copy as the screen filters. Render thread only. */
    public static void apply(WorldTintValue factors) {
        if (WorldTintValue.NEUTRAL.equals(factors)) {
            return;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null || target.getColorTextureView() == null) {
            return;
        }

        var device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuTextureView scene = ScreenFilter.copyScene(device, target, encoder);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma world tint", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 16);
        }
        if (!factors.equals(uploaded)) {
            try (MemoryStack stack = MemoryStack.stackPush()) {
                var data = Std140Builder.onStack(stack, 16).putVec4(factors.red(), factors.green(), factors.blue(), 1.0f);
                encoder.writeToBuffer(uniform.slice(), data.get());
                uploaded = factors;
            }
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma world tint", target.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("SceneSampler", scene, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform(BLOCK, uniform);
            pass.draw(0, 3);
        }
    }

    /** Releases GPU resources; render thread only. */
    public static void release() {
        if (uniform != null) {
            ScreenFilter.release();
            uniform.close();
            uniform = null;
            uploaded = null;
        }
    }
}
