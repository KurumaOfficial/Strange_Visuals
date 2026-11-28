package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;

/**
 * The seventh style's skies (ADR-0211): one of four skies painted over the whole screen instead of
 * vanilla's sky pass, sun, moon, stars, clouds and weather included, from the camera's axes and
 * the world projection's field of view (taken by {@link ProceduralSky#worldProjection}). Render thread.
 */
public final class Style7Sky {

    /** The skies, in the reference's order: the index is the mode. */
    public enum Mode { SKY, CINEMATIC, NIGHTFALL, THEMED }

    private static final int UNIFORM_SIZE = new Std140SizeCalculator().putFloat().putVec3().putVec3().putVec3()
        .putVec3().putVec3().putFloat().putFloat().putFloat().putFloat().putFloat().putVec3().putFloat().get();
    private static final RenderPipeline[] SKIES = new RenderPipeline[Mode.values().length];
    private static GpuBuffer uniform;

    static {
        for (Mode mode : Mode.values()) {
            String shader = "style7_sky_" + mode.name().toLowerCase(java.util.Locale.ROOT);
            SKIES[mode.ordinal()] = RenderPipeline.builder()
                .withLocation(GuiPipelines.id("pipeline/" + shader))
                .withVertexShader(GuiPipelines.id("core/style7_sky"))
                .withFragmentShader(GuiPipelines.id("core/" + shader))
                .withUniform("Style7Sky", UniformType.UNIFORM_BUFFER)
                .withDepthWrite(false)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withColorWrite(true, true)
                .withCull(false)
                .withoutBlend()
                .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
                .build();
        }
    }

    private Style7Sky() {
    }

    /** The sun's direction the skies are lit from, for vanilla's sun angle: x, y, z. */
    static float sunX(float sunAngle) {
        return -(float) Math.sin(sunAngle);
    }

    static float sunY(float sunAngle) {
        return (float) Math.cos(sunAngle);
    }

    /** The time of day the skies see: the sun angle as a share of a full turn, 0 to 1. */
    static float dayTime(float sunAngle) {
        float turn = (float) (Math.PI * 2);
        float angle = sunAngle % turn;
        if (angle < 0.0f) {
            angle += turn;
        }
        return angle / turn;
    }

    static float clamp01(float value) {
        return Math.max(0.0f, Math.min(value, 1.0f));
    }

    /**
     * Paints sky {@code mode} at {@code time} over the main target. Returns {@code false}, painting
     * nothing, before a world projection was taken or without a camera; the caller then leaves
     * vanilla's sky in place.
     *
     * @param skyColor vanilla's sky colour this frame, RGB
     * @param sunAngle the sun's angle in radians, as vanilla's sky has it
     * @param rain the rain level, 0 to 1
     * @param thunder the thunder level, 0 to 1
     * @param fogColor the fog's colour, RGB
     * @param fogStrength how strongly the fog covers the horizon, 0 for none
     */
    public static boolean draw(int mode, float time, int skyColor, float sunAngle, float rain, float thunder,
                               int fogColor, float fogStrength) {
        Minecraft minecraft = Minecraft.getInstance();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        GpuTextureView view = minecraft.getMainRenderTarget().getColorTextureView();
        float projectionYScale = ProceduralSky.projectionYScale();
        float projectionXScale = ProceduralSky.projectionXScale();
        if (camera == null || !camera.isInitialized() || view == null || projectionYScale == 0.0f
            || projectionXScale == 0.0f || mode < 0 || mode >= SKIES.length) {
            return false;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        if (uniform == null) {
            uniform = RenderSystem.getDevice().createBuffer(() -> "kuruma style 7 sky uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        int sky = skyColor;
        int fog = fogColor;
        Vector3fc forward = camera.forwardVector();
        Vector3fc left = camera.leftVector();
        Vector3fc up = camera.upVector();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            builder.putFloat(time);
            builder.putVec3((sky >> 16 & 0xFF) / 255.0f, (sky >> 8 & 0xFF) / 255.0f, (sky & 0xFF) / 255.0f);
            builder.putVec3(forward);
            builder.putVec3(left);
            builder.putVec3(up);
            builder.putVec3(sunX(sunAngle), sunY(sunAngle), 0.0f);
            builder.putFloat(1.0f / projectionYScale);
            builder.putFloat(projectionYScale / projectionXScale);
            builder.putFloat(dayTime(sunAngle));
            builder.putFloat(clamp01(rain));
            builder.putFloat(clamp01(thunder));
            builder.putVec3((fog >> 16 & 0xFF) / 255.0f, (fog >> 8 & 0xFF) / 255.0f, (fog & 0xFF) / 255.0f);
            builder.putFloat(clamp01(fogStrength));
            encoder.writeToBuffer(uniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma style 7 sky", view, OptionalInt.empty())) {
            pass.setPipeline(SKIES[mode]);
            pass.setUniform("Style7Sky", uniform);
            pass.draw(0, 3);
        }
        return true;
    }
}
