package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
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
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * The mask glow of the player outlines (ADR-0210). Three draws over the main target, before the
 * hand: a coverage mask that is white only where a captured player pixel passes the depth test
 * against the world, the mip chain of that mask, and the glow program, which adds a halo from the
 * mask's mips and a rim on the mask itself. The program never sees a player pixel the world
 * hides, so a player behind a wall has no mask and no glow. Render thread only.
 */
public final class PlayerGlowPass {

    /** The glow program reads the levels 0 to 6 of the mask. */
    static final int LEVELS = 7;
    /** The {@code PlayerGlow} block: a vec3 and the float after it share one 16-byte slot. */
    static final int UNIFORM_SIZE = 16;
    private static final String BLOCK = "PlayerGlow";
    private static final String MASK_LABEL = "kuruma player glow mask";

    private static final RenderPipeline MASK = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/player_glow_mask"))
        .withVertexShader(GuiPipelines.id("core/player_glow"))
        .withFragmentShader(GuiPipelines.id("core/player_glow_mask"))
        .withSampler("PlayerDepth")
        .withSampler("WorldDepth")
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();
    private static final RenderPipeline DOWN = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/player_glow_down"))
        .withVertexShader(GuiPipelines.id("core/player_glow"))
        .withFragmentShader(GuiPipelines.id("core/player_glow_down"))
        .withSampler("Source")
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();
    /** Adds the glow to the picture; the target's alpha is left alone. */
    private static final RenderPipeline GLOW = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/player_glow"))
        .withVertexShader(GuiPipelines.id("core/player_glow"))
        .withFragmentShader(GuiPipelines.id("core/player_glow"))
        .withSampler("mask")
        .withUniform(BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE))
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static GpuTexture texture;
    private static GpuTextureView whole;
    private static GpuTextureView[] levels;
    private static GpuBuffer uniform;
    private static float red = Float.NaN;
    private static float green;
    private static float blue;
    private static float strength;

    private PlayerGlowPass() {
    }

    /** How many mask levels a target of this size can hold, at most {@link #LEVELS}. */
    static int levelCount(int width, int height) {
        int largest = Math.max(1, Math.max(width, height));
        return Math.min(LEVELS, 32 - Integer.numberOfLeadingZeros(largest));
    }

    /**
     * Draws the glow over the main target.
     *
     * @param playerDepth the depth of the captured players, 1 where there is none
     * @param argb the tint; its alpha scales the strength
     * @param amount the glow strength
     */
    public static void draw(GpuTextureView playerDepth, int argb, float amount) {
        var main = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView colorView = main.getColorTextureView();
        GpuTextureView worldDepth = main.getDepthTextureView();
        if (colorView == null || worldDepth == null || playerDepth == null || main.width <= 0 || main.height <= 0) {
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        ensureMask(device, main.width, main.height);
        CommandEncoder encoder = device.createCommandEncoder();
        var samplers = RenderSystem.getSamplerCache();

        try (RenderPass pass = encoder.createRenderPass(() -> MASK_LABEL, levels[0], OptionalInt.empty())) {
            pass.setPipeline(MASK);
            pass.bindTexture("PlayerDepth", playerDepth, samplers.getClampToEdge(FilterMode.NEAREST));
            pass.bindTexture("WorldDepth", worldDepth, samplers.getClampToEdge(FilterMode.NEAREST));
            pass.draw(0, 3);
        }
        for (int level = 1; level < levels.length; level++) {
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma player glow mip", levels[level],
                OptionalInt.empty())) {
                pass.setPipeline(DOWN);
                pass.bindTexture("Source", levels[level - 1], samplers.getClampToEdge(FilterMode.LINEAR));
                pass.draw(0, 3);
            }
        }

        float a = (argb >>> 24) / 255.0f;
        float r = (argb >>> 16 & 255) / 255.0f;
        float g = (argb >>> 8 & 255) / 255.0f;
        float b = (argb & 255) / 255.0f;
        float scale = Math.max(amount, 0f) * a;
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma player glow uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
            red = Float.NaN;
        }
        if (r != red || g != green || b != blue || scale != strength) {
            try (MemoryStack stack = MemoryStack.stackPush()) {
                encoder.writeToBuffer(uniform.slice(), write(Std140Builder.onStack(stack, UNIFORM_SIZE), r, g, b, scale));
            }
            red = r;
            green = g;
            blue = b;
            strength = scale;
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma player glow", colorView, OptionalInt.empty())) {
            pass.setPipeline(GLOW);
            pass.bindTexture("mask", whole, samplers.getClampToEdge(FilterMode.LINEAR, true));
            pass.setUniform(BLOCK, uniform);
            pass.draw(0, 3);
        }
    }

    /** The {@code PlayerGlow} block: {@code tint} and, in the slot's last float, {@code strength}. */
    static ByteBuffer write(Std140Builder data, float r, float g, float b, float scale) {
        return data.putVec4(r, g, b, scale).get();
    }

    private static void ensureMask(GpuDevice device, int width, int height) {
        if (texture != null && texture.getWidth(0) == width && texture.getHeight(0) == height) {
            return;
        }
        release();
        int count = levelCount(width, height);
        texture = device.createTexture(() -> MASK_LABEL,
            GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, width, height,
            1, count);
        whole = device.createTextureView(texture);
        levels = new GpuTextureView[count];
        for (int level = 0; level < count; level++) {
            levels[level] = device.createTextureView(texture, level, 1);
        }
    }

    /** Frees the mask and the uniform. Render thread only. */
    public static void release() {
        if (levels != null) {
            for (GpuTextureView view : levels) {
                view.close();
            }
            levels = null;
        }
        if (whole != null) {
            whole.close();
            whole = null;
        }
        if (texture != null) {
            texture.close();
            texture = null;
        }
        if (uniform != null) {
            uniform.close();
            uniform = null;
            red = Float.NaN;
        }
    }
}
