package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.render.frame.FrameScratch;
import dev.kuruma.render.frame.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;

/**
 * The frame blurred under the cards of style 6's HUD (ADR-0382): the 2.0 reference's "background blur", which
 * its cards ask for one by one.
 *
 * <p>One blur serves every card of the frame. A card that wants the blur calls {@link #panel}, which notes its
 * box and puts the blurred frame under it as a layer cut by the box's rounded shape (the reference's
 * {@code ui_blur}); when vanilla starts drawing the GUI, {@link #capture} blurs the scene - the world as it is
 * before any GUI is drawn - with the reference's dual-Kawase cascade (four levels of half the screen down to a
 * sixteenth, three upward passes back, {@link HudBlurReach}), once, for all the boxes: each pass draws only inside the
 * boxes widened by what the passes after it read, so the cost follows the cards' area and not the screen's.
 *
 * <p>Nothing is done in a frame without a card that asked: no textures are held, no pass is made. The
 * cascade's textures come from {@link FrameScratch} when the first card of a frame asks and go back when the GUI
 * is drawn, so they are the very ones other passes of the frame use in their own turn. Boxes and elements are
 * pooled, so asking allocates nothing. Render thread only.
 */
public final class HudBlur {

    /**
     * How much of its colour a card keeps over the blur: the cards of style 6 are opaque without the blur, and with it
     * let it show through. The reference's value is in code its snapshot lacks; this one is Kuruma's.
     */
    public static final float FILL = 0.8f;

    /** More boxes than any HUD has cards; the ones past it simply go without a blur. */
    static final int MAX_BOXES = 32;

    /** The same switch as the client's timings ({@code -Dkuruma.profile=true}): this class sits below them, so it keeps its own count. */
    private static final boolean PROFILE = Boolean.getBoolean("kuruma.profile");
    private static final com.sun.management.ThreadMXBean THREADS = PROFILE
        ? (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean() : null;
    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("kuruma/profile");
    private static final long REPORT_NANOS = 10_000_000_000L;
    private static long windowStart;
    private static long windowTotal;
    private static long windowMax;
    private static long windowBytes;
    private static int windowCalls;
    private static long windowBoxes;

    private static final Supplier<String> LABEL = () -> "kuruma style6 hud blur";
    private static final RenderPipeline DOWN = cascade("style6_blur_down");
    private static final RenderPipeline UP = cascade("style6_blur_up");

    private static final float[] boxes = new float[MAX_BOXES * 4];
    private static final float[] margins = new float[HudBlurReach.PASSES];
    private static final int[] scissor = new int[4];
    private static final Surface[] levels = new Surface[HudBlurReach.LEVELS];
    private static final GpuBuffer[] uniforms = new GpuBuffer[HudBlurReach.PASSES];
    private static final GpuBufferSlice[] slices = new GpuBufferSlice[HudBlurReach.PASSES];
    private static final ByteBuffer uniformData = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    private static boolean held;
    private static int count;
    private static int screenWidth;
    private static int screenHeight;
    private static int configuredWidth;
    private static int configuredHeight;
    private static GpuTextureView setupView;
    private static TextureSetup setup;

    private HudBlur() {
    }

    private static RenderPipeline cascade(String shader) {
        return RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
            .withSampler("Sampler0")
            .withUniform("Style6Blur", UniformType.UNIFORM_BUFFER)
            .build();
    }

    /**
     * Puts the blurred frame under a card: its box at ({@code x}, {@code y}) in the current pose (a scale and a
     * move), its corners rounded by {@code radius}, the layer {@code opacity} strong. Draw the card's own fill
     * after it, with {@link #FILL} of its colour, and the blur shows through.
     *
     * @return whether a blur was put there; {@code false} when the box is too faint to see or the frame already
     *     has {@value #MAX_BOXES} boxes
     */
    public static boolean panel(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                float opacity) {
        return region(graphics, x, y, width, height, opacity) && layer(graphics, x, y, width, height, radius, opacity);
    }

    /**
     * Notes where the blur is wanted without drawing a layer: for a group of small boxes close together (the keys of a
     * keyboard card), which the cascade serves as one, each box then given its layer by {@link #layer}.
     *
     * @return whether the region was taken; see {@link #panel}
     */
    public static boolean region(GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        if (opacity <= 0.004f || width <= 0 || height <= 0 || count == MAX_BOXES) {
            return false;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (!held && !acquire(target)) {
            return false;
        }
        Matrix3x2fc pose = graphics.pose();
        float scale = (float) target.width / Minecraft.getInstance().getWindow().getGuiScaledWidth();
        float x0 = (pose.m00() * x + pose.m20()) * scale;
        float x1 = (pose.m00() * (x + width) + pose.m20()) * scale;
        float y0 = (pose.m11() * y + pose.m21()) * scale;
        float y1 = (pose.m11() * (y + height) + pose.m21()) * scale;
        int at = count * 4;
        boxes[at] = Math.min(x0, x1);
        boxes[at + 1] = target.height - Math.max(y0, y1);
        boxes[at + 2] = Math.max(x0, x1);
        boxes[at + 3] = target.height - Math.min(y0, y1);
        count++;
        return true;
    }

    /**
     * The layer of a box inside a region taken by {@link #region} or {@link #panel} in this frame: the blurred frame cut by
     * the box's rounded shape. {@code false} when nothing is held (no region was taken) or the box is hidden.
     */
    public static boolean layer(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                float opacity) {
        if (!held || opacity <= 0.004f || width <= 0 || height <= 0) {
            return false;
        }
        Element element = GuiFrame.STYLE6_BLURS.next();
        if (element.set(setup, graphics.pose(), GuiFrame.scissor(graphics), x, y, width, height, radius, opacity,
            screenWidth, screenHeight)) {
            GuiFrame.submit(graphics, element);
        }
        return true;
    }

    /** Takes the cascade's textures for the frame and makes ready what depends on the screen's size. */
    private static boolean acquire(RenderTarget target) {
        if (target.width < 16 || target.height < 16) {
            return false;
        }
        for (int i = 0; i < levels.length; i++) {
            levels[i] = FrameScratch.take(HudBlurReach.levelSize(target.width, i + 1),
                HudBlurReach.levelSize(target.height, i + 1), TextureFormat.RGBA8);
        }
        held = true;
        screenWidth = target.width;
        screenHeight = target.height;
        if (configuredWidth != screenWidth || configuredHeight != screenHeight) {
            configure();
        }
        GpuTextureView view = levels[0].view();
        if (view != setupView) {
            setupView = view;
            setup = TextureSetup.singleTexture(view, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        }
        return true;
    }

    /** Writes each pass's uniforms: they depend on the screen's size alone, so they are written when it changes. */
    private static void configure() {
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        float offset = HudBlurReach.offsetFor(screenHeight);
        HudBlurReach.margins(offset, margins);
        for (int pass = 0; pass < HudBlurReach.PASSES; pass++) {
            if (uniforms[pass] == null) {
                uniforms[pass] = device.createBuffer(() -> "kuruma style6 hud blur uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 16);
                slices[pass] = uniforms[pass].slice();
            }
            int level = HudBlurReach.levelOf(pass);
            uniformData.clear();
            uniformData.putFloat(offset)
                .putFloat(1.0f / HudBlurReach.levelSize(screenWidth, level))
                .putFloat(1.0f / HudBlurReach.levelSize(screenHeight, level))
                .putFloat(0.0f);
            uniformData.flip();
            encoder.writeToBuffer(slices[pass], uniformData);
        }
        configuredWidth = screenWidth;
        configuredHeight = screenHeight;
    }

    /**
     * Blurs the scene into the cascade's textures if a card asked, inside the cards' boxes. Called by the hooks module
     * when vanilla starts drawing the GUI, before any GUI element reaches the screen. Render thread only.
     */
    public static void capture() {
        if (!held || count == 0) {
            return;
        }
        long started = PROFILE ? System.nanoTime() : 0;
        long allocated = PROFILE ? THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId()) : 0;
        cascade();
        if (PROFILE) {
            profile(System.nanoTime() - started,
                THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId()) - allocated);
        }
    }

    private static void cascade() {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView scene = target.getColorTextureView();
        if (scene == null || target.width != screenWidth || target.height != screenHeight) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        for (int pass = 0; pass < HudBlurReach.PASSES; pass++) {
            int level = HudBlurReach.levelOf(pass);
            GpuTextureView input = pass == 0 ? scene : levels[inputLevel(pass) - 1].view();
            Surface output = levels[level - 1];
            try (RenderPass draw = encoder.createRenderPass(LABEL, output.view(), OptionalInt.empty())) {
                draw.setPipeline(pass < HudBlurReach.LEVELS ? DOWN : UP);
                draw.bindTexture("Sampler0", input, sampler);
                draw.setUniform("Style6Blur", slices[pass]);
                for (int box = 0; box < count; box++) {
                    if (HudBlurReach.scissor(boxes, box * 4, margins[pass], output.width(), output.height(),
                        screenWidth, screenHeight, scissor)) {
                        draw.enableScissor(scissor[0], scissor[1], scissor[2], scissor[3]);
                        draw.draw(0, 3);
                    }
                }
            }
        }
    }

    private static void profile(long nanos, long bytes) {
        long now = System.nanoTime();
        if (windowStart == 0) {
            windowStart = now;
        }
        windowTotal += nanos;
        windowMax = Math.max(windowMax, nanos);
        windowBytes += bytes;
        windowBoxes += count;
        windowCalls++;
        if (now - windowStart >= REPORT_NANOS) {
            LOGGER.info("gui/hud-blur (cascade, CPU side): {} frames with cards, mean {} us, worst {} us, {} cards a frame, "
                + "{} bytes allocated a frame", windowCalls, windowTotal / windowCalls / 1000, windowMax / 1000,
                String.format(java.util.Locale.ROOT, "%.1f", windowBoxes / (double) windowCalls), windowBytes / windowCalls);
            windowStart = now;
            windowTotal = 0;
            windowMax = 0;
            windowBytes = 0;
            windowBoxes = 0;
            windowCalls = 0;
        }
    }

    /** The level pass {@code pass} reads: the one below it going down, the one above it coming up. */
    private static int inputLevel(int pass) {
        return pass < HudBlurReach.LEVELS ? pass : HudBlurReach.levelOf(pass) + 1;
    }

    /** Gives the textures back and forgets the frame's boxes. Called when the GUI has been drawn, and at the next frame's start. */
    public static void release() {
        count = 0;
        if (!held) {
            return;
        }
        held = false;
        for (int i = 0; i < levels.length; i++) {
            if (levels[i] != null) {
                FrameScratch.give(levels[i]);
                levels[i] = null;
            }
        }
    }

    /** The boxes asked for in the frame so far (for tests and measuring). */
    static int boxes() {
        return count;
    }

    /** The blurred card backing in the GUI render state: one quad of exactly the box; pooled per frame, {@link #set} fills every field. */
    static final class Element implements GuiElementRenderState {

        private final Matrix3x2f pose = new Matrix3x2f();
        private final Vector2f point = new Vector2f();
        private TextureSetup texture;
        private float x;
        private float y;
        private float width;
        private float height;
        private float radius;
        private float opacity;
        private int size;
        private int screen;
        private ScreenRectangle scissor;
        private ScreenRectangle bounds;

        boolean set(TextureSetup texture, Matrix3x2fc pose, ScreenRectangle scissor, float x, float y, float width,
                    float height, float radius, float opacity, int screenWidth, int screenHeight) {
            this.texture = texture;
            this.pose.set(pose);
            this.scissor = scissor;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.radius = radius;
            this.opacity = opacity;
            this.size = Style6Effects.Element.steps(width) | Style6Effects.Element.steps(height) << 16;
            this.screen = screenWidth | screenHeight << 16;
            this.bounds = ElementBounds.of(this.pose, x, y, x + width, y + height, scissor, bounds);
            return bounds != null;
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            vertex(consumer, 0, 0);
            vertex(consumer, 0, height);
            vertex(consumer, width, height);
            vertex(consumer, width, 0);
        }

        /** The layer's opacity rides in the depth, which the vertex shader replaces with 0; the tint (none: alpha 0) in the colour. */
        private void vertex(VertexConsumer consumer, float dx, float dy) {
            pose.transformPosition(x + dx, y + dy, point);
            consumer.addVertex(point.x, point.y, opacity)
                .setColor(0)
                .setUv(dx, dy)
                .setUv1(size & 0xFFFF, size >>> 16)
                .setUv2(screen & 0xFFFF, screen >>> 16)
                .setNormal(0, 0, 0)
                .setLineWidth(radius);
        }

        @Override
        public RenderPipeline pipeline() {
            return GuiPipelines.STYLE6_BLUR;
        }

        @Override
        public TextureSetup textureSetup() {
            return texture;
        }

        @Override
        public ScreenRectangle scissorArea() {
            return scissor;
        }

        @Override
        public ScreenRectangle bounds() {
            return bounds;
        }
    }
}
