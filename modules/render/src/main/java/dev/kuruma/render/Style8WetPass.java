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
import dev.kuruma.api.client.OverrideSlots.DownpourLook;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.lwjgl.system.MemoryStack;

/**
 * The eighth style's wet ground in the downpour (ADR-0290): over the world image and its depth, the ground that faces
 * up darkens, puddles collect in the low parts and on pixels that already look like water, rings spread
 * over them (and from the player's own steps), and what is above the ground reflects in them - eight rays
 * march for the fast look, fourteen for the full one. The shader is the reference's, taken as it is
 * (ADR-0219 sets the rule). One full-screen draw into the main target from a copy of it. Render thread only.
 */
public final class Style8WetPass {

    /** std140: four vec4 and two mat4. */
    static final int UNIFORM_SIZE = 4 * 16 + 2 * 64;
    /** A step ripple lives this long, in seconds. */
    static final float STEP_LIFE = 0.8F;
    /** The player must move this far on the ground, in blocks, for the next step ripple. */
    static final double STEP_LENGTH = 0.9D;
    /** How fast the pass fades in and out as the downpour starts and stops, per second. */
    static final float FADE_RATE = 1.4F;
    /** The clock wraps here, in seconds, so the shader's float time keeps its precision (about 18 hours). */
    static final double CLOCK_WRAP = 65_536.0D;
    private static final String BLOCK = "Uniforms";
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style8_wet"))
        .withVertexShader(GuiPipelines.id("core/style8_screen"))
        .withFragmentShader(GuiPipelines.id("core/style8_wet"))
        .withSampler("Sampler0")
        .withSampler("Sampler1")
        .withUniform(BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static final Matrix4f INVERSE = new Matrix4f();
    private static GpuBuffer uniform;
    private static double clock;
    private static long lastNanos = System.nanoTime();
    private static float presence;
    private static double stepX;
    private static double stepZ;
    private static double stepAt = -10.0D;

    private Style8WetPass() {
    }

    /** How present the downpour is now, 0 to 1: it follows what is wanted at {@link #FADE_RATE}. */
    static float follow(float present, float wanted, float seconds) {
        return present + (wanted - present) * Math.min(1.0F, seconds * FADE_RATE);
    }

    /** The age of a step ripple, 0 when it begins and 1 when it is gone. */
    static float stepAge(double clock, double stepAt) {
        return (float) ((clock - stepAt) / STEP_LIFE);
    }

    /**
     * Draws the pass over the main target.
     *
     * @param look the downpour's look
     * @param downpour how much it pours (the gradient the player sees), 0 to 1
     * @param viewProjection this frame's camera-relative projection times view
     * @param camera this frame's camera position in the world
     * @param player the player's position and whether they stand on the ground, for the step ripples; may be {@code null}
     */
    public static void apply(DownpourLook look, float downpour, Matrix4f viewProjection, Vector3d camera, Vector3d player,
                             boolean grounded) {
        long now = System.nanoTime();
        float seconds = (float) Math.min((now - lastNanos) / 1.0e9D, 0.05D);
        lastNanos = now;
        presence = follow(presence, downpour, seconds);
        if (presence < 0.01F) {
            return;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView colorView = target.getColorTextureView();
        GpuTextureView depthView = target.getDepthTextureView();
        if (target.getColorTexture() == null || colorView == null || depthView == null || target.width <= 0
            || target.height <= 0) {
            return;
        }
        clock = (clock + seconds) % CLOCK_WRAP;
        var device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuTextureView scene = ScreenFilter.copyScene(device, target, encoder);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma style 8 downpour", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UNIFORM_SIZE);
        }
        if (player != null && grounded && Math.hypot(player.x - stepX, player.z - stepZ) > STEP_LENGTH) {
            stepX = player.x;
            stepZ = player.z;
            stepAt = clock;
        }
        float age = stepAge(clock, stepAt);
        int tint = look.color();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder data = Std140Builder.onStack(stack, UNIFORM_SIZE);
            data.putVec4(target.width, target.height, (float) clock, presence * look.strength())
                .putVec4((float) camera.x, (float) camera.y, (float) camera.z, 0.0F)
                .putVec4((tint >> 16 & 0xFF) / 255.0F, (tint >> 8 & 0xFF) / 255.0F, (tint & 0xFF) / 255.0F, 1.0F)
                .putVec4((float) stepX, (float) stepZ, age, look.quality() ? 1.0F : 0.0F)
                .putMat4f(viewProjection.invert(INVERSE))
                .putMat4f(viewProjection);
            encoder.writeToBuffer(uniform.slice(), data.get());
        }
        var samplers = RenderSystem.getSamplerCache();
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma style 8 downpour", colorView, OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("Sampler0", scene, samplers.getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("Sampler1", depthView, samplers.getClampToEdge(FilterMode.NEAREST));
            pass.setUniform(BLOCK, uniform);
            pass.draw(0, 3);
        }
    }

    /** The downpour stopped being wanted: forgets the fade and frees the buffer; render thread only. */
    public static void release() {
        presence = 0.0F;
        lastNanos = System.nanoTime();
        if (uniform != null) {
            uniform.close();
            uniform = null;
        }
    }
}
