package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.lwjgl.system.MemoryStack;

/**
 * Strange Visuals' shader themes painted into whatever was just drawn white, as its cosmos
 * composite does: the scene is kept, the shape is drawn in {@link #MASK_FILL} (plain white, depth
 * tested, nothing blended), the screen is kept again and put back, the change between the two
 * becomes a soft mask, and the theme is painted through that mask - stars, the theme's field and a
 * glow along the mask's edge. The "pulse" themes are added onto the masked drawing instead.
 *
 * <p>Use: {@link #begin()}, draw the shape into {@link #MASK_FILL} and draw that buffer at once,
 * then {@link #end(Look)} - all within one world pass, on the render thread.
 *
 * <p>For the first-person hand, {@link #begin()} before vanilla draws it and {@link #endHand(Look)}
 * or {@link #endGlass(Glass)} after: the mask is also where the hand's depth (vanilla clears it for
 * the hand) is not the cleared one. Glass is Strange's liquid glass: the scene behind blurred by a
 * dual Kawase blur, its saturation set, tinted, with an edge glow and a slight refraction.
 */
public final class Cosmos {

    /**
     * How the theme is painted: the theme's index in the reference's list, its colours, and the
     * reference's numbers - star density and speed, field intensity, edge glow, pattern scale,
     * sparkle, star mix, pulse alpha (pulse themes only), whether a pulse theme replaces the drawing
     * rather than adding onto it, and how much of the mask is painted.
     */
    public record Look(int theme, int base, int accent, float starDensity, float starSpeed, float intensity,
                       float edgeGlow, float patternScale, float sparkle, float starMix, float pulseAlpha,
                       boolean pulseOnly, float maskAlpha) {
    }

    /** Strange's liquid glass: blur offset and levels, saturation, tint and its strength, edge glow, and the glow's colour and strength. */
    public record Glass(float blurRadius, int blurLevels, float saturation, int tint, float tintStrength, float edgeGlow,
                        int glowColor, float glowStrength) {
    }

    private static final BlendFunction REPLACE = new BlendFunction(SourceFactor.ONE, DestFactor.ZERO,
        SourceFactor.ONE, DestFactor.ZERO);

    /** The shape to paint: plain white, depth tested, replacing what is under it. */
    public static final RenderType MASK_FILL = RenderType.create("kuruma_cosmos_mask_fill",
        RenderSetup.builder(RenderPipeline.builder()
            .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/cosmos_mask_fill"))
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withBlend(REPLACE)
            .withCull(false)
            .withDepthWrite(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
            .build()).createRenderSetup());

    private static final int UNIFORM_SIZE = 6 * 16;
    private static final RenderPipeline MASK = screen("cosmos_mask", false);
    private static final RenderPipeline PAINT = screen("cosmos", true);
    private static final RenderPipeline MASK_HAND = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/cosmos_mask_hand"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/cosmos_mask_hand"))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .withSampler("BeforeSampler").withSampler("AfterSampler").withSampler("DepthSampler")
        .build();
    private static final RenderPipeline BLUR_DOWN = blur("glass_down");
    private static final RenderPipeline BLUR_UP = blur("glass_up");
    private static final RenderPipeline GLASS = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/glass"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/glass"))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .withSampler("SceneSampler").withSampler("BlurSampler").withSampler("MaskSampler")
        .withUniform("Glass", UniformType.UNIFORM_BUFFER)
        .build();
    private static final int LEVELS = 8;
    private static final Copy[] DOWN = new Copy[LEVELS];
    private static final Copy[] UP = new Copy[LEVELS];
    private static Copy blurred;
    private static GpuBuffer glassUniform;
    private static final GpuBuffer[] BLUR_UNIFORMS = new GpuBuffer[LEVELS * 2 + 1];
    private static final long START = System.nanoTime();

    private static Copy scene;
    private static Copy after;
    private static Copy mask;
    private static GpuBuffer uniform;
    private static boolean begun;

    private Cosmos() {
    }

    private static RenderPipeline blur(String shader) {
        return RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
            .withSampler("Sampler0")
            .withUniform("Blur", UniformType.UNIFORM_BUFFER)
            .build();
    }

    private static RenderPipeline screen(String shader, boolean paint) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader("core/screenquad")
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
        if (paint) {
            builder.withSampler("SceneSampler").withSampler("SceneAfterSampler").withSampler("MaskSampler")
                .withUniform("Cosmos", UniformType.UNIFORM_BUFFER);
        } else {
            builder.withSampler("BeforeSampler").withSampler("AfterSampler");
        }
        return builder.build();
    }

    /** Keeps the scene as it is before the shape is drawn white. */
    public static void begin() {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null) {
            begun = false;
            return;
        }
        scene = Copy.fit(scene, "kuruma cosmos: scene", target, false);
        RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(
            target.getColorTexture(), scene.texture, 0, 0, 0, 0, 0, target.width, target.height);
        begun = true;
    }

    /** Turns what changed since {@link #begin()} into the mask, puts the scene back and paints the theme through the mask. */
    public static void end(Look look) {
        RenderTarget target = mask(false);
        if (target != null) {
            paint(look, target);
        }
    }

    /** As {@link #end(Look)}, for the hand drawn since {@link #begin()}. */
    public static void endHand(Look look) {
        RenderTarget target = mask(true);
        if (target != null) {
            paint(look, target);
        }
    }

    /** Strange's liquid glass in place of the hand drawn since {@link #begin()}. */
    public static void endGlass(Glass glass) {
        RenderTarget target = mask(true);
        if (target == null) {
            return;
        }
        GpuTextureView blur = blur(target, Math.max(1, Math.min(LEVELS, glass.blurLevels())), glass.blurRadius());
        GpuDevice device = RenderSystem.getDevice();
        if (glassUniform == null) {
            glassUniform = device.createBuffer(() -> "kuruma glass uniforms", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                4 * 16);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, 4 * 16);
            builder.putVec4(target.width, target.height, glass.saturation(), 1);
            putColor(builder, glass.tint());
            builder.putVec4(glass.tintStrength(), glass.edgeGlow(), glass.glowStrength(), 0);
            putColor(builder, glass.glowColor());
            device.createCommandEncoder().writeToBuffer(glassUniform.slice(), builder.get());
        }
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        // As Strange's textures: the nearest texel when shrinking, blended when growing, wrapping.
        GpuSampler smooth = RenderSystem.getSamplerCache().getSampler(com.mojang.blaze3d.textures.AddressMode.REPEAT,
            com.mojang.blaze3d.textures.AddressMode.REPEAT, FilterMode.NEAREST, FilterMode.LINEAR, false);
        try (RenderPass pass = device.createCommandEncoder().createRenderPass(() -> "kuruma glass", target.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(GLASS);
            pass.bindTexture("SceneSampler", scene.view, sampler);
            pass.bindTexture("BlurSampler", blur, smooth);
            pass.bindTexture("MaskSampler", mask.view, sampler);
            pass.setUniform("Glass", glassUniform);
            pass.draw(0, 3);
        }
    }

    /**
     * The dual Kawase blur of the kept scene: {@code levels} halvings and back, then up to full size,
     * each pass reading its source at the offset in the source's own texels. Sampled as Strange's
     * textures were: the nearest texel when shrinking, blended when growing, wrapping at the edges.
     */
    private static GpuTextureView blur(RenderTarget target, int levels, float offset) {
        GpuDevice device = RenderSystem.getDevice();
        GpuSampler sampler = RenderSystem.getSamplerCache().getSampler(com.mojang.blaze3d.textures.AddressMode.REPEAT,
            com.mojang.blaze3d.textures.AddressMode.REPEAT, FilterMode.NEAREST, FilterMode.LINEAR, false);
        int w = target.width;
        int h = target.height;
        int[] widths = new int[LEVELS];
        int[] heights = new int[LEVELS];
        for (int i = 0; i < LEVELS; i++) {
            w = Math.max(1, w / 2);
            h = Math.max(1, h / 2);
            widths[i] = w;
            heights[i] = h;
            DOWN[i] = Copy.sized(DOWN[i], "kuruma glass: down " + i, w, h);
            UP[i] = Copy.sized(UP[i], "kuruma glass: up " + i, w, h);
        }
        blurred = Copy.sized(blurred, "kuruma glass: blurred", target.width, target.height);
        GpuTextureView source = scene.view;
        int sourceWidth = target.width;
        int sourceHeight = target.height;
        int slot = 0;
        for (int i = 0; i < levels; i++) {
            pass(BLUR_DOWN, DOWN[i].view, source, sampler, sourceWidth, sourceHeight, offset, slot++);
            source = DOWN[i].view;
            sourceWidth = widths[i];
            sourceHeight = heights[i];
        }
        for (int i = levels - 1; i >= 0; i--) {
            pass(BLUR_UP, UP[i].view, source, sampler, sourceWidth, sourceHeight, offset, slot++);
            source = UP[i].view;
            sourceWidth = widths[i];
            sourceHeight = heights[i];
        }
        pass(BLUR_UP, blurred.view, source, sampler, sourceWidth, sourceHeight, offset, slot);
        return blurred.view;
    }

    private static void pass(RenderPipeline pipeline, GpuTextureView output, GpuTextureView source, GpuSampler sampler,
                             int sourceWidth, int sourceHeight, float offset, int slot) {
        GpuDevice device = RenderSystem.getDevice();
        if (BLUR_UNIFORMS[slot] == null) {
            BLUR_UNIFORMS[slot] = device.createBuffer(() -> "kuruma glass blur uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 16);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, 16);
            builder.putVec4(sourceWidth, sourceHeight, offset, 0);
            device.createCommandEncoder().writeToBuffer(BLUR_UNIFORMS[slot].slice(), builder.get());
        }
        try (RenderPass pass = device.createCommandEncoder().createRenderPass(() -> "kuruma glass blur", output,
            OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.bindTexture("Sampler0", source, sampler);
            pass.setUniform("Blur", BLUR_UNIFORMS[slot]);
            pass.draw(0, 3);
        }
    }

    /**
     * Keeps the screen with the shape (or hand), puts the kept scene back and makes the mask of
     * what changed; {@code hand}: the hand's depth counts as a change too. The target, or {@code null}
     * when there is nothing to do.
     */
    private static RenderTarget mask(boolean hand) {
        if (!begun) {
            return null;
        }
        begun = false;
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (target.getColorTexture() == null || hand && target.getDepthTexture() == null) {
            return null;
        }
        after = Copy.fit(after, "kuruma cosmos: scene with the shape", target, false);
        mask = Copy.fit(mask, "kuruma cosmos: mask", target, true);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(target.getColorTexture(), after.texture, 0, 0, 0, 0, 0, target.width, target.height);
        encoder.copyTextureToTexture(scene.texture, target.getColorTexture(), 0, 0, 0, 0, 0, target.width, target.height);
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma cosmos mask", mask.view, OptionalInt.of(0))) {
            pass.setPipeline(hand ? MASK_HAND : MASK);
            pass.bindTexture("BeforeSampler", scene.view, sampler);
            pass.bindTexture("AfterSampler", after.view, sampler);
            if (hand) {
                pass.bindTexture("DepthSampler", target.getDepthTextureView(), sampler);
            }
            pass.draw(0, 3);
        }
        return target;
    }

    private static void paint(Look look, RenderTarget target) {
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        // The target holds the kept scene again; the paint reads the copy of it and writes the target.
        GpuBuffer data = uniform(look, target);
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma cosmos paint", target.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(PAINT);
            pass.bindTexture("SceneSampler", scene.view, sampler);
            pass.bindTexture("SceneAfterSampler", after.view, sampler);
            pass.bindTexture("MaskSampler", mask.view, sampler);
            pass.setUniform("Cosmos", data);
            pass.draw(0, 3);
        }
    }

    private static GpuBuffer uniform(Look look, RenderTarget target) {
        GpuDevice device = RenderSystem.getDevice();
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma cosmos uniforms", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UNIFORM_SIZE);
        }
        float seconds = (float) ((System.nanoTime() - START) / 1_000_000_000.0);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            builder.putVec4(target.width, target.height, seconds, look.starDensity());
            builder.putVec4(look.starSpeed(), look.intensity(), look.edgeGlow(), look.theme());
            putColor(builder, look.base());
            putColor(builder, look.accent());
            builder.putVec4(look.patternScale(), look.sparkle(), look.starMix(), look.pulseAlpha());
            builder.putVec4(look.pulseOnly() ? 1 : 0, look.maskAlpha(), 0, 0);
            ByteBuffer bytes = builder.get();
            device.createCommandEncoder().writeToBuffer(uniform.slice(), bytes);
        }
        return uniform;
    }

    private static void putColor(Std140Builder builder, int color) {
        builder.putVec4((color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f,
            (color >>> 24) / 255f);
    }

    /** A texture the size of the main target, remade when that size changes. */
    private record Copy(GpuTexture texture, GpuTextureView view) {

        /** A texture drawn into and read, {@code width} by {@code height}, remade when that size changes. */
        static Copy sized(Copy current, String label, int width, int height) {
            if (current != null && current.texture.getWidth(0) == width && current.texture.getHeight(0) == height) {
                return current;
            }
            if (current != null) {
                current.view.close();
                current.texture.close();
            }
            GpuDevice device = RenderSystem.getDevice();
            GpuTexture texture = device.createTexture(() -> label,
                GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT, TextureFormat.RGBA8, width, height, 1, 1);
            return new Copy(texture, device.createTextureView(texture));
        }

        static Copy fit(Copy current, String label, RenderTarget target, boolean drawnInto) {
            if (current != null && current.texture.getWidth(0) == target.width && current.texture.getHeight(0) == target.height) {
                return current;
            }
            if (current != null) {
                current.view.close();
                current.texture.close();
            }
            GpuDevice device = RenderSystem.getDevice();
            int usage = GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_SRC
                | (drawnInto ? GpuTexture.USAGE_RENDER_ATTACHMENT : GpuTexture.USAGE_COPY_DST);
            GpuTexture texture = device.createTexture(() -> label, usage, TextureFormat.RGBA8, target.width, target.height, 1, 1);
            return new Copy(texture, device.createTextureView(texture));
        }
    }
}
