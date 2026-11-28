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
import dev.kuruma.api.client.OverrideSlots.AtmosphereValue;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.lwjgl.system.MemoryStack;

/**
 * The atmosphere pass (ADR-0207): over the world image and its depth, before the hand, a
 * procedural sky in ten looks with aurora and clouds replaces the sky pixels, the ground can look
 * wet (puddles with ripples and screen-space reflections) and a volumetric fog layer lies over
 * everything. One full-screen draw into the main target from a copy of it. Render thread only.
 */
public final class AtmospherePass {

    /** Two mat4 and the twelve vec3/float/int values of the {@code Atmosphere} block, std140, rounded up to 16. */
    static final int UNIFORM_SIZE = 224;
    /** The animation time wraps here, in seconds, so the shader's float time keeps its precision. */
    static final float TIME_WRAP = 3600f;
    private static final String BLOCK = "Atmosphere";
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/atmosphere"))
        .withVertexShader(GuiPipelines.id("core/atmosphere"))
        .withFragmentShader(GuiPipelines.id("core/atmosphere"))
        .withSampler("scene")
        .withSampler("depthTex")
        .withUniform(BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private static final Matrix4f INVERSE = new Matrix4f();
    private static final float[] SUN = new float[3];
    private static GpuBuffer uniform;
    private static long startNanos;

    private AtmospherePass() {
    }

    /**
     * Draws the pass over the main target.
     *
     * @param look the atmosphere to draw
     * @param viewProjection this frame's camera-relative projection times view
     * @param camera this frame's camera position in the world
     * @param sunAngle vanilla's sun angle this frame, in radians
     */
    public static void apply(AtmosphereValue look, Matrix4f viewProjection, Vector3d camera, float sunAngle) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView colorView = target.getColorTextureView();
        GpuTextureView depthView = target.getDepthTextureView();
        if (target.getColorTexture() == null || colorView == null || depthView == null || target.width <= 0
            || target.height <= 0) {
            return;
        }
        var device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        GpuTextureView scene = ScreenFilter.copyScene(device, target, encoder);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma atmosphere", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UNIFORM_SIZE);
            startNanos = System.nanoTime();
        }
        float time = seconds(System.nanoTime() - startNanos);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder data = Std140Builder.onStack(stack, UNIFORM_SIZE);
            encoder.writeToBuffer(uniform.slice(),
                write(data, look, viewProjection.invert(INVERSE), viewProjection, camera, sunAngle, time));
        }
        var samplers = RenderSystem.getSamplerCache();
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma atmosphere", colorView, OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("scene", scene, samplers.getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("depthTex", depthView, samplers.getClampToEdge(FilterMode.NEAREST));
            pass.setUniform(BLOCK, uniform);
            pass.draw(0, 3);
        }
    }

    /** The animation time for {@code nanos} since the pass started, wrapped at {@link #TIME_WRAP}. */
    static float seconds(long nanos) {
        return (float) ((Math.max(nanos, 0L) / 1.0e9) % TIME_WRAP);
    }

    /**
     * Vanilla's sun direction for a sun angle: straight up rotated by the angle about X, then by
     * -90 degrees about Y, as the sky renderer places the sun; written into {@code out} as x, y, z.
     */
    static void sunDirection(float angle, float[] out) {
        out[0] = (float) -Math.sin(angle);
        out[1] = (float) Math.cos(angle);
        out[2] = 0f;
    }

    /**
     * Writes the {@code Atmosphere} block in the shader's member order. Each vec3 and the float
     * after it share one 16-byte slot in std140, so they are written as one vec4: the builder's
     * {@code putVec3} pads to 16 bytes and would push the float into the next slot.
     */
    static ByteBuffer write(Std140Builder data, AtmosphereValue look, Matrix4f inverse, Matrix4f viewProjection,
                            Vector3d camera, float sunAngle, float time) {
        float[] sun = SUN;
        sunDirection(sunAngle, sun);
        int horizon = look.horizon();
        int zenith = look.zenith();
        return data.putMat4f(inverse)
            .putMat4f(viewProjection)
            .putVec4((float) camera.x, (float) camera.y, (float) camera.z, time)
            .putVec4(sun[0], sun[1], sun[2], look.sky())
            .putVec4(channel(horizon, 16), channel(horizon, 8), channel(horizon, 0), look.wet())
            .putVec4(channel(zenith, 16), channel(zenith, 8), channel(zenith, 0), look.aurora())
            .putFloat(look.clouds())
            .putFloat(look.fog())
            .putInt(look.look())
            .putFloat(look.fogHeight())
            .putFloat(look.fogTexture())
            .putFloat(look.fogRays())
            .putFloat(look.fogDistance())
            .get();
    }

    private static float channel(int rgb, int shift) {
        return ((rgb >> shift) & 0xFF) / 255f;
    }

    /** Releases the GPU buffer and restarts the animation time; render thread only. */
    public static void release() {
        if (uniform != null) {
            uniform.close();
            uniform = null;
        }
    }
}
