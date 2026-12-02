package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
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
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * The eighth style's hand outline and trail (ADR-0218): the hand is found as the pixels where the
 * depth buffer held by the hand is nearer than the one the world left, a trail buffer keeps where
 * it has been (blurred and faded a little more each frame, so it follows the hand like smoke), and
 * a pass over the screen draws the trail's colour and the outline around the hand. Render thread.
 *
 * <p>{@link #beforeHand} runs just before vanilla clears the depth buffer for the hand, {@link
 * #afterHand} once the hand is drawn.
 *
 * <p>The outline's fragment shader takes up to 128 samples at every pixel, far from the hand too, where they are all
 * zero. Before it runs, four small passes find the pixels it cannot change (none of the hand or its trail within the
 * furthest sample) and the outline pass is not run on them (ADR-0390); the pixels it is not run on get, from the pass
 * before, exactly what it would have written there.
 */
public final class Style8HandFx {

    /** The outline looks, in order: the index is the shader's. */
    public enum Outline { NONE, LINE, GLOW, AURA, ENERGY }

    /** The trails, in order. */
    public enum Trail {
        NONE(0.0f, 2.4f, 0.0f, 0.0f), SOFT(0.93f, 2.4f, 0.0f, 0.0f), LONG(0.966f, 2.4f, 0.0f, 0.0f),
        SMOKE(0.975f, 3.1f, 1.4f, 3.2f);

        /** How much of the trail is kept from one frame to the next. */
        final float fade;
        /** How far, in pixels, each frame blurs it. */
        final float blur;
        /** How far, in pixels, it climbs each frame. */
        final float rise;
        /** How far, in pixels, it sways sideways. */
        final float sway;

        Trail(float fade, float blur, float rise, float sway) {
            this.fade = fade;
            this.blur = blur;
            this.rise = rise;
            this.sway = sway;
        }
    }

    /** What to draw: the outline's look and strength, the trail and its strength, and the colour (RGB). */
    public record Look(Outline outline, Trail trail, float outlineStrength, float trailStrength, int rgb) {

        /** Whether anything is drawn at all. */
        public boolean visible() {
            return outline != Outline.NONE || trail != Trail.NONE;
        }
    }

    private static final int TRAIL_UNIFORM_SIZE = 32;
    private static final int OUTLINE_UNIFORM_SIZE = 96;
    /** The longest a frame moves the animation clock, in seconds. */
    static final float MAX_STEP = 0.05f;
    /** The trail's colour is the outline's with the hue moved on this many degrees. */
    static final float TRAIL_HUE_SHIFT = 30.0f;

    /** The block mask is one pixel to 8 x 8 of the screen. */
    static final int BLOCK = 8;
    /** The most blocks the mask is widened by; an outline that reaches further is drawn without culling. */
    static final int MAX_CULL_BLOCKS = 16;
    private static final int GROW_UNIFORM_SIZE = 16;

    private static final RenderPipeline TRAIL = pipeline("style8_hand_trail", 3, true);
    private static final RenderPipeline OUTLINE = pipeline("style8_hand_outline", 2, true);
    private static final RenderPipeline CULL_REDUCE = pipeline("style8_hand_cull_reduce", 1, false);
    private static final RenderPipeline CULL_GROW = pipeline("style8_hand_cull_grow", 1, true);
    /** Writes the culling depth (0 where nothing is near, 1 where something is) and the scene as colour. */
    private static final RenderPipeline CULL_DEPTH = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style8_hand_cull_depth"))
        .withVertexShader(GuiPipelines.id("core/style8_screen"))
        .withFragmentShader(GuiPipelines.id("core/style8_hand_cull_depth"))
        .withDepthWrite(true)
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
        .withCull(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .withSampler("Sampler0")
        .withSampler("Sampler1")
        .build();
    /** The outline pass for the pixels the culling depth lets through: strictly nearer than the depth it is tested against. */
    private static final RenderPipeline OUTLINE_CULLED = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style8_hand_outline_culled"))
        .withVertexShader(GuiPipelines.id("core/style8_screen_depth"))
        .withFragmentShader(GuiPipelines.id("core/style8_hand_outline"))
        .withDepthWrite(false)
        .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
        .withCull(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
        .withSampler("Sampler0")
        .withSampler("Sampler1")
        .build();

    /** The four screen-sized targets and the two uniform blocks, made together and dropped together. */
    private static final class Buffers {
        final int width;
        final int height;
        /** Only its depth is used: the depth the world left. */
        final TextureTarget worldDepth;
        /** The colour and the depth of the frame once the hand is on it. */
        final TextureTarget handFrame;
        /** The trail this frame draws into, and the one it reads, swapped each frame. */
        TextureTarget trailNow;
        TextureTarget trailLast;
        final GpuBuffer trailBlock;
        final GpuBuffer outlineBlock;
        /** The block mask (one pixel to 8 x 8 of the screen) and its widened copy, and the widening's two uniform blocks. */
        final TextureTarget maskA;
        final TextureTarget maskB;
        final GpuBuffer growAcross;
        final GpuBuffer growDown;

        Buffers(int width, int height) {
            this.width = width;
            this.height = height;
            worldDepth = new TextureTarget("kuruma style 8 hand before", width, height, true);
            handFrame = new TextureTarget("kuruma style 8 hand after", width, height, true);
            trailNow = new TextureTarget("kuruma style 8 hand trail a", width, height, false);
            trailLast = new TextureTarget("kuruma style 8 hand trail b", width, height, false);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.clearColorTexture(trailNow.getColorTexture(), 0);
            encoder.clearColorTexture(trailLast.getColorTexture(), 0);
            trailBlock = block("trail", TRAIL_UNIFORM_SIZE);
            outlineBlock = block("outline", OUTLINE_UNIFORM_SIZE);
            int maskWidth = (width + BLOCK - 1) / BLOCK;
            int maskHeight = (height + BLOCK - 1) / BLOCK;
            maskA = new TextureTarget("kuruma style 8 hand mask a", maskWidth, maskHeight, false);
            maskB = new TextureTarget("kuruma style 8 hand mask b", maskWidth, maskHeight, false);
            growAcross = block("grow across", GROW_UNIFORM_SIZE);
            growDown = block("grow down", GROW_UNIFORM_SIZE);
        }

        private static GpuBuffer block(String what, int size) {
            return RenderSystem.getDevice().createBuffer(() -> "kuruma style 8 hand " + what + " uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, size);
        }

        void swapTrails() {
            TextureTarget keep = trailNow;
            trailNow = trailLast;
            trailLast = keep;
        }

        void drop() {
            for (TextureTarget target : List.of(worldDepth, handFrame, trailNow, trailLast, maskA, maskB)) {
                target.destroyBuffers();
            }
            trailBlock.close();
            outlineBlock.close();
            growAcross.close();
            growDown.close();
        }
    }

    private static Buffers buffers;
    private static boolean armed;
    private static float clock;
    private static long lastFrame;

    private Style8HandFx() {
    }

    /** A full-screen pass over {@code samplers} sampler inputs, named Sampler0 and on, and the block "Uniforms". */
    private static RenderPipeline pipeline(String shader, int samplers, boolean uniforms) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader(GuiPipelines.id("core/style8_screen"))
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
        if (uniforms) {
            builder.withUniform("Uniforms", UniformType.UNIFORM_BUFFER);
        }
        for (int unit = 0; unit < samplers; unit++) {
            builder.withSampler("Sampler" + unit);
        }
        return builder.build();
    }

    /** The trail's colour: the outline's with its hue moved on by {@link #TRAIL_HUE_SHIFT} degrees. */
    static int trailColor(int rgb) {
        return HsvColor.turnHue(rgb, TRAIL_HUE_SHIFT);
    }

    /** Just before the hand is drawn: keeps the depth the world left, when {@code wanted}; else frees the buffers. */
    public static void beforeHand(boolean wanted) {
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        armed = false;
        if (!wanted) {
            release();
            return;
        }
        if (main.getDepthTexture() == null || main.width <= 0 || main.height <= 0) {
            return;
        }
        if (buffers != null && (buffers.width != main.width || buffers.height != main.height)) {
            release();
        }
        if (buffers == null) {
            buffers = new Buffers(main.width, main.height);
        }
        copy(main.getDepthTexture(), buffers.worldDepth.getDepthTexture(), buffers);
        armed = true;
    }

    /** Once the hand is drawn: finds it, moves the trail on and draws the trail and the outline over the screen. */
    public static void afterHand(Look look) {
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        boolean ready = armed && buffers != null && main.getColorTextureView() != null && main.getDepthTexture() != null;
        armed = false;
        if (!ready || main.width != buffers.width || main.height != buffers.height || !look.visible()) {
            return;
        }
        Buffers b = buffers;
        long now = System.nanoTime();
        if (lastFrame != 0L) {
            clock += (float) Math.min((now - lastFrame) / 1_000_000_000.0, MAX_STEP);
        }
        lastFrame = now;

        copy(main.getDepthTexture(), b.handFrame.getDepthTexture(), b);
        copy(main.getColorTexture(), b.handFrame.getColorTexture(), b);
        GpuSampler linear = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();

        Trail trail = look.trail();
        write(encoder, b.trailBlock, TRAIL_UNIFORM_SIZE, builder -> {
            builder.putVec4(b.width, b.height, trail.fade, trail.blur);
            builder.putVec4(trail.rise, trail.sway, clock, 0.0f);
        });
        pass(encoder, "trail", b.trailNow.getColorTextureView(), TRAIL, b.trailBlock, linear,
            b.worldDepth.getDepthTextureView(), b.handFrame.getDepthTextureView(), b.trailLast.getColorTextureView());

        float strength = look.outlineStrength();
        write(encoder, b.outlineBlock, OUTLINE_UNIFORM_SIZE, builder -> {
            builder.putVec4(b.width, b.height, clock, look.outline().ordinal());
            builder.putVec4(1.4f + strength * 1.1f, strength, trail == Trail.NONE ? 0.0f : look.trailStrength(),
                10.0f + strength * 14.0f);
            colour(builder, look.rgb());
            colour(builder, trailColor(look.rgb()));
            // The shader's two last blocks pick out a hand in the reference's own editor: unused here.
            builder.putVec4(0.0f, 0.0f, 0.0f, 0.0f);
            builder.putVec4(0.0f, 0.0f, 0.0f, 0.0f);
        });
        int blocks = cullBlocks(look.outline(), strength);
        if (blocks >= 0) {
            cull(encoder, b, main.getColorTextureView(), blocks);
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma style 8 hand outline", main.getColorTextureView(),
                OptionalInt.empty(), b.worldDepth.getDepthTextureView(), OptionalDouble.empty())) {
                pass.setPipeline(OUTLINE_CULLED);
                pass.bindTexture("Sampler0", b.handFrame.getColorTextureView(), linear);
                pass.bindTexture("Sampler1", b.trailNow.getColorTextureView(), linear);
                pass.setUniform("Uniforms", b.outlineBlock);
                pass.draw(0, 3);
            }
        } else {
            pass(encoder, "outline", main.getColorTextureView(), OUTLINE, b.outlineBlock, linear,
                b.handFrame.getColorTextureView(), b.trailNow.getColorTextureView());
        }
        b.swapTrails();
    }

    /**
     * The furthest, in pixels, that the outline shader samples the hand's silhouette from a pixel for this look and
     * strength: the largest ring radius or field reach it uses (the field's jitter is up to 12 %, the aura's reach is 1.6
     * times, the energy ring is 1.2 times the width; the spiral's points are up to 1.0003 from its centre).
     */
    static float sampleReach(Outline outline, float strength) {
        float width = 1.4f + strength * 1.1f;
        float far = 10.0f + strength * 14.0f;
        float reach = switch (outline) {
            case NONE -> 0.0f;
            case LINE -> width;
            case GLOW -> Math.max(width, 1.12f * far);
            case AURA -> Math.max(width, 1.12f * 1.6f * far);
            case ENERGY -> Math.max(1.2f * width, 1.12f * far);
        };
        return reach * 1.001f;
    }

    /**
     * How many blocks of the mask the hand's silhouette is widened by so that a pixel outside the widened mask has no
     * silhouette within the outline's reach (the reach, one pixel for the linear sample's footprint, rounded up to
     * blocks, and one block more); {@code -1} when that is more than {@link #MAX_CULL_BLOCKS}: no culling then.
     */
    static int cullBlocks(Outline outline, float strength) {
        float reach = sampleReach(outline, strength);
        if (!(reach >= 0.0f) || reach > MAX_CULL_BLOCKS * BLOCK) {
            return -1;
        }
        int blocks = (int) Math.ceil((reach + 1.0f) / BLOCK) + 1;
        return blocks <= MAX_CULL_BLOCKS ? blocks : -1;
    }

    /**
     * The four passes that decide where the outline is drawn: the block mask, widened along x and along y by
     * {@code blocks}, and the depth and scene written over the whole screen. After them the outline pass draws only
     * where the depth is 1.
     */
    private static void cull(CommandEncoder encoder, Buffers b, GpuTextureView main, int blocks) {
        GpuSampler nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        pass(encoder, "mask", b.maskA.getColorTextureView(), CULL_REDUCE, null, nearest, b.trailNow.getColorTextureView());
        writeGrow(encoder, b.growAcross, blocks, 1.0f, 0.0f);
        pass(encoder, "mask across", b.maskB.getColorTextureView(), CULL_GROW, b.growAcross, nearest,
            b.maskA.getColorTextureView());
        writeGrow(encoder, b.growDown, blocks, 0.0f, 1.0f);
        pass(encoder, "mask down", b.maskA.getColorTextureView(), CULL_GROW, b.growDown, nearest,
            b.maskB.getColorTextureView());
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma style 8 hand cull depth", main, OptionalInt.empty(),
            b.worldDepth.getDepthTextureView(), OptionalDouble.of(1.0))) {
            pass.setPipeline(CULL_DEPTH);
            pass.bindTexture("Sampler0", b.maskA.getColorTextureView(), nearest);
            pass.bindTexture("Sampler1", b.handFrame.getColorTextureView(), nearest);
            pass.draw(0, 3);
        }
    }

    private static void writeGrow(CommandEncoder encoder, GpuBuffer block, int blocks, float stepX, float stepY) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, GROW_UNIFORM_SIZE);
            builder.putVec4(blocks, stepX, stepY, 0.0f);
            encoder.writeToBuffer(block.slice(), builder.get());
        }
    }

    /** Copies a whole screen-sized texture. */
    private static void copy(com.mojang.blaze3d.textures.GpuTexture from, com.mojang.blaze3d.textures.GpuTexture to,
                             Buffers b) {
        RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(from, to, 0, 0, 0, 0, 0, b.width, b.height);
    }

    /** Writes a uniform block with what {@code fill} puts in it. */
    private static void write(CommandEncoder encoder, GpuBuffer block, int size, Consumer<Std140Builder> fill) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, size);
            fill.accept(builder);
            encoder.writeToBuffer(block.slice(), builder.get());
        }
    }

    /** Draws one full-screen pass into {@code target}, reading {@code inputs} as Sampler0 and on. */
    private static void pass(CommandEncoder encoder, String what, GpuTextureView target, RenderPipeline pipeline,
                             GpuBuffer block, GpuSampler sampler, GpuTextureView... inputs) {
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma style 8 hand " + what, target, OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            for (int unit = 0; unit < inputs.length; unit++) {
                pass.bindTexture("Sampler" + unit, inputs[unit], sampler);
            }
            if (block != null) {
                pass.setUniform("Uniforms", block);
            }
            pass.draw(0, 3);
        }
    }

    private static void colour(Std140Builder builder, int rgb) {
        builder.putVec4((rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f, 1.0f);
    }

    /** Frees the screen-sized targets; the trail starts afresh when the effect is next used. */
    public static void release() {
        armed = false;
        if (buffers != null) {
            buffers.drop();
            buffers = null;
        }
        lastFrame = 0L;
    }
}
