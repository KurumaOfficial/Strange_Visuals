package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's procedural sky (ADR-0179, ADR-0201): one of eight skies painted over the whole screen
 * just after vanilla's sky disc, from the camera's axes and the world projection's field of view.
 * The black hole is then bloomed: the screen is copied, its bright parts taken at half size, taken
 * down to 1/32 and back up with tent filters, and added back at 0.85. Render thread.
 */
public final class ProceduralSky {

    /** The skies, in the reference's order: the index is the shader's mode. */
    public enum Mode { NEBULA, AURORA, GALAXY, SUNSET, LAVA, COSMOS, BLACK_HOLE, HALLOWEEN }

    private static final int SKY_UNIFORM_SIZE = 64;
    private static final int BLOOM_UNIFORM_SIZE = 16;
    /** How strongly the black hole's bloom is added back. */
    static final float BLOOM_STRENGTH = 0.85f;

    private static final RenderPipeline SKY = pass("style6_sky").withUniform("Sky", UniformType.UNIFORM_BUFFER).build();
    private static final int STYLE8_UNIFORM_SIZE = 64;
    private static final RenderPipeline STYLE8 = pass("style8_sky").withBlend(BlendFunction.TRANSLUCENT)
        .withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withUniform("Rig", UniformType.UNIFORM_BUFFER).build();
    private static final RenderPipeline BRIGHT = pass("style6_sky_bright").withSampler("InSampler").build();
    private static final RenderPipeline DOWN = pass("style6_sky_down").withSampler("InSampler").build();
    private static final RenderPipeline UP = pass("style6_sky_up").withSampler("LowSampler").withSampler("HighSampler").build();
    private static final RenderPipeline COMPOSITE = pass("style6_sky_composite").withSampler("InSampler")
        .withSampler("BloomSampler").withUniform("Params", UniformType.UNIFORM_BUFFER).build();

    /** The copy of the screen, then the pyramid down (half to 1/32) and up (1/16 to half). */
    private static final TextureTarget[] TARGETS = new TextureTarget[10];
    private static final int[] DIVISORS = {1, 2, 4, 8, 16, 32, 2, 4, 8, 16};
    private static final Vector3f FORWARD = new Vector3f();
    private static final Vector3f RIGHT = new Vector3f();
    private static final Vector3f UP_AXIS = new Vector3f();
    /** The game's sun angle, radians, as its sky last drew the sun; NaN before it did. */
    private static float sunAngle = Float.NaN;
    private static float projectionYScale;
    private static float projectionXScale;
    private static GpuBuffer skyUniform;
    private static GpuBuffer bloomUniform;
    private static GpuBuffer style8Uniform;
    private static GpuBuffer style8Rig;

    private ProceduralSky() {
    }

    private static RenderPipeline.Builder pass(String shader) {
        return RenderPipeline.builder().withoutBlend()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withColorWrite(true, true)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
    }

    /** Takes the game's sun angle as its sky draws the sun; called by the hooks module. */
    public static void sunAngle(float radians) {
        sunAngle = radians;
    }

    /** Whether sky {@code mode} paints a sun of its own, so the game's sun, moon and stars are left out (ADR-0496). */
    public static boolean ownsSun(int mode) {
        return mode == Mode.SUNSET.ordinal();
    }

    /**
     * Where the game's sun is for {@code radians}, a unit vector in the world's axes, into {@code out}: the sky turns it
     * a quarter about y and then about x by the angle, so it rises in the east (+x), stands overhead at noon and sets in
     * the west.
     */
    static Vector3f sunDirection(float radians, Vector3f out) {
        return out.set((float) -Math.sin(radians), (float) Math.cos(radians), 0.0f);
    }

    private static final Vector3f SUN = new Vector3f();

    /** Takes the projection the world is drawn with this frame; called by the hooks module. */
    public static void worldProjection(Matrix4f projection) {
        projectionYScale = projection.m11();
        projectionXScale = projection.m00();
    }

    /** The world projection's vertical scale this frame ({@code m11}), 0 before one was taken. */
    static float projectionYScale() {
        return projectionYScale;
    }

    /** The world projection's horizontal scale this frame ({@code m00}), 0 before one was taken. */
    static float projectionXScale() {
        return projectionXScale;
    }

    /**
     * Paints {@code mode} at {@code time} over the main target, and blooms the black hole.
     * Nothing is drawn before a world projection was taken.
     */
    public static void draw(int mode, float time) {
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft.getMainRenderTarget();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        GpuTextureView view = main.getColorTextureView();
        if (camera == null || view == null) {
            return;
        }
        if (projectionYScale != 0.0f && projectionXScale != 0.0f) {
            Quaternionf rotation = camera.rotation();
            rotation.transform(0.0f, 0.0f, -1.0f, FORWARD);
            rotation.transform(1.0f, 0.0f, 0.0f, RIGHT);
            rotation.transform(0.0f, 1.0f, 0.0f, UP_AXIS);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (skyUniform == null) {
                skyUniform = RenderSystem.getDevice().createBuffer(() -> "kuruma sky uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, SKY_UNIFORM_SIZE);
            }
            try (MemoryStack stack = MemoryStack.stackPush()) {
                Std140Builder builder = Std140Builder.onStack(stack, SKY_UNIFORM_SIZE);
                // The axes' fourth components carry the game's sun for a sky with its own sun (ADR-0496); zero without.
                if (Float.isNaN(sunAngle)) {
                    SUN.zero();
                } else {
                    sunDirection(sunAngle, SUN);
                }
                builder.putVec4(time, mode, 1.0f / projectionYScale, projectionYScale / projectionXScale);
                builder.putVec4(FORWARD.x, FORWARD.y, FORWARD.z, SUN.x);
                builder.putVec4(RIGHT.x, RIGHT.y, RIGHT.z, SUN.y);
                builder.putVec4(UP_AXIS.x, UP_AXIS.y, UP_AXIS.z, SUN.z);
                encoder.writeToBuffer(skyUniform.slice(), builder.get());
            }
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky", view, OptionalInt.empty())) {
                pass.setPipeline(SKY);
                pass.setUniform("Sky", skyUniform);
                pass.draw(0, 3);
            }
        }
        if (mode == Mode.BLACK_HOLE.ordinal()) {
            bloom(main);
        }
    }

    /**
     * Paints the eighth style's sky (ADR-0216): {@code look} (0 to 10) at {@code time}, over the main
     * target, blended in at {@code opacity}. Nothing is drawn before a world projection was taken.
     *
     * @param stars how many stars show, 0 to 1
     * @param scale the pattern's size
     * @param rgb the chosen colour, {@code 0xRRGGBB}: kept at least 45 % bright, with a second colour
     *            beside it on the colour wheel derived from it
     */
    public static void drawStyle8(int look, float time, float opacity, float stars, float scale, int rgb) {
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft.getMainRenderTarget();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        GpuTextureView view = main.getColorTextureView();
        if (camera == null || view == null || projectionYScale == 0.0f || projectionXScale == 0.0f) {
            return;
        }
        Quaternionf rotation = camera.rotation();
        rotation.transform(0.0f, 0.0f, -1.0f, FORWARD);
        rotation.transform(1.0f, 0.0f, 0.0f, RIGHT);
        rotation.transform(0.0f, 1.0f, 0.0f, UP_AXIS);
        int accent = style8Accent(rgb);
        int secondary = style8Secondary(accent);
        if (style8Uniform == null) {
            style8Uniform = block("kuruma style 8 sky uniforms");
            style8Rig = block("kuruma style 8 sky rig");
        }
        // The shader's own block: size, time; opacity, stars, look, pattern size; the two colours.
        fill(style8Uniform, builder -> {
            builder.putVec4(main.width, main.height, time, 0.0f);
            builder.putVec4(opacity, stars, look, scale);
            putColour(builder, accent);
            putColour(builder, secondary);
        });
        // The camera's: how far the screen's edge looks from the centre, and its axes.
        fill(style8Rig, builder -> {
            builder.putVec4(1.0f / projectionYScale, projectionYScale / projectionXScale, 0.0f, 0.0f);
            builder.putVec4(FORWARD.x, FORWARD.y, FORWARD.z, 0.0f);
            builder.putVec4(RIGHT.x, RIGHT.y, RIGHT.z, 0.0f);
            builder.putVec4(UP_AXIS.x, UP_AXIS.y, UP_AXIS.z, 0.0f);
        });
        try (RenderPass pass = RenderSystem.getDevice().createCommandEncoder()
            .createRenderPass(() -> "kuruma style 8 sky", view, OptionalInt.empty())) {
            pass.setPipeline(STYLE8);
            pass.setUniform("Uniforms", style8Uniform);
            pass.setUniform("Rig", style8Rig);
            pass.draw(0, 3);
        }
    }

    private static GpuBuffer block(String label) {
        return RenderSystem.getDevice().createBuffer(() -> label, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
            STYLE8_UNIFORM_SIZE);
    }

    private static void fill(GpuBuffer block, java.util.function.Consumer<Std140Builder> contents) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, STYLE8_UNIFORM_SIZE);
            contents.accept(builder);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(block.slice(), builder.get());
        }
    }

    private static void putColour(Std140Builder builder, int rgb) {
        builder.putVec4((rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f, 1.0f);
    }

    /** The darkest value the eighth style's sky colour is allowed. */
    static final float STYLE8_MIN_VALUE = 0.45f;

    /** The chosen colour as the eighth style's sky uses it: never darker than a value of 0.45. */
    static int style8Accent(int rgb) {
        return HsvColor.atLeastValue(rgb & 0xFFFFFF, STYLE8_MIN_VALUE);
    }

    /** The eighth style's second sky colour: the accent's hue moved on by 0.085 of a turn, saturation times 0.9, value times 1.02. */
    static int style8Secondary(int accent) {
        return HsvColor.neighbour(accent, 0.085f, 0.9f, 1.02f);
    }

    private static void bloom(RenderTarget main) {
        int width = Math.max(main.width, 1);
        int height = Math.max(main.height, 1);
        for (int i = 0; i < TARGETS.length; i++) {
            int w = Math.max(width / DIVISORS[i], 1);
            int h = Math.max(height / DIVISORS[i], 1);
            if (TARGETS[i] == null) {
                TARGETS[i] = new TextureTarget("kuruma sky bloom " + i, w, h, false);
            } else if (TARGETS[i].width != w || TARGETS[i].height != h) {
                TARGETS[i].resize(w, h);
            }
        }
        if (main.getColorTexture() == null || TARGETS[0].getColorTexture() == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        GpuSampler linear = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        encoder.copyTextureToTexture(main.getColorTexture(), TARGETS[0].getColorTexture(), 0, 0, 0, 0, 0, width, height);
        single(encoder, "kuruma sky bloom bright", TARGETS[1], BRIGHT, TARGETS[0], linear);
        for (int level = 2; level <= 5; level++) {
            single(encoder, "kuruma sky bloom down", TARGETS[level], DOWN, TARGETS[level - 1], linear);
        }
        // Up: 1/32 onto 1/16 into the 1/16 target, then each result onto the next larger level.
        up(encoder, TARGETS[9], TARGETS[5], TARGETS[4], linear);
        up(encoder, TARGETS[8], TARGETS[9], TARGETS[3], linear);
        up(encoder, TARGETS[7], TARGETS[8], TARGETS[2], linear);
        up(encoder, TARGETS[6], TARGETS[7], TARGETS[1], linear);
        if (bloomUniform == null) {
            bloomUniform = RenderSystem.getDevice().createBuffer(() -> "kuruma sky bloom uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, BLOOM_UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, BLOOM_UNIFORM_SIZE);
            builder.putVec4(BLOOM_STRENGTH, 0.0f, 0.0f, 0.0f);
            encoder.writeToBuffer(bloomUniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky bloom composite", main.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(COMPOSITE);
            pass.setUniform("Params", bloomUniform);
            pass.bindTexture("InSampler", TARGETS[0].getColorTextureView(), linear);
            pass.bindTexture("BloomSampler", TARGETS[6].getColorTextureView(), linear);
            pass.draw(0, 3);
        }
    }

    private static void single(CommandEncoder encoder, String label, TextureTarget into, RenderPipeline pipeline,
                               TextureTarget from, GpuSampler sampler) {
        try (RenderPass pass = encoder.createRenderPass(() -> label, into.getColorTextureView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.bindTexture("InSampler", from.getColorTextureView(), sampler);
            pass.draw(0, 3);
        }
    }

    private static void up(CommandEncoder encoder, TextureTarget into, TextureTarget low, TextureTarget high, GpuSampler sampler) {
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma sky bloom up", into.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(UP);
            pass.bindTexture("LowSampler", low.getColorTextureView(), sampler);
            pass.bindTexture("HighSampler", high.getColorTextureView(), sampler);
            pass.draw(0, 3);
        }
    }
}
