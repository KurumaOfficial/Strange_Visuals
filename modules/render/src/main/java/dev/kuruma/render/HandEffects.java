package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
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
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;

/**
 * Screen effects on the first-person hand, as the reference's hand shaders: drawn over the whole
 * screen right after vanilla draws the hand and kept to it by the depth buffer, which then holds
 * the hand alone (vanilla clears it just before). Each effect reads a copy of the scene; two
 * effects can be drawn on their own and blended into the hand. Render thread only.
 *
 * <p>Textures are made on first use and follow the size of the main render target. Style 1 samples
 * nearest, style 4 samples linearly, and both clamp at the edges.
 */
public final class HandEffects {

    /** The effects, in the reference's order. */
    public enum Effect { SOLID, CHROMA, BALATRO, SMOKE, STRIPES, GLOW, GLASS, SNOW }

    /** How two effects combine, in the reference's order. */
    public enum Mix { MIX, ADD, MULTIPLY, SCREEN, OVERLAY, DIFFERENCE }

    public enum Style4Effect { LIQUID_GLASS, SOLID, GLASS, BALATRO }

    public enum Style4Mix { MIX, ADD, MULTIPLY, DIFFERENCE }

    /**
     * What one pass of an effect reads: four colours (ARGB), eight numbers and flag bits, each
     * effect's shader saying what they mean, and the time in seconds (already scaled by the
     * effect's speed where the effect has one).
     */
    public static final class Params {
        public final int[] colors = new int[4];
        public final float[] values = new float[8];
        public int flags;
        public float time;
    }

    private static final int UNIFORM_SIZE = 4 * 16 + 16 + 16 + 16;
    private static final Map<Effect, RenderPipeline> BLENDED = new EnumMap<>(Effect.class);
    private static final RenderPipeline GLASS_OPAQUE = pipeline("glass", "glass_opaque", null, false);
    private static final RenderPipeline COPY = pipeline("copy", "copy", null, false);
    private static final RenderPipeline ERASE = pipeline("erase", "erase", null, false);
    private static final RenderPipeline COMBINE = pipeline("blend", "blend", BlendFunction.TRANSLUCENT, true);
    private static final RenderPipeline STYLE4 = pipeline("style4", "style4", null, false);
    private static final RenderPipeline STYLE4_COMBINE = pipeline("style4_blend", "style4_blend", null, true);
    private static final Params STYLE4_BLEND_PARAMS = new Params();
    private static final OptionalInt CLEAR = OptionalInt.of(0);

    static {
        for (Effect effect : Effect.values()) {
            String name = effect.name().toLowerCase(Locale.ROOT);
            BLENDED.put(effect, pipeline(name, name, BlendFunction.TRANSLUCENT, false));
        }
    }

    private static Copy scene;
    private static Copy withoutHand;
    private static Copy first;
    private static Copy second;
    private static GpuBuffer[] uniforms;
    private static boolean withoutHandTaken;

    private HandEffects() {
    }

    private static RenderPipeline pipeline(String shader, String name, BlendFunction blend, boolean combine) {
        boolean style4 = shader.startsWith("style4");
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/hand_" + name))
            .withFragmentShader(GuiPipelines.id("core/hand_" + shader))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false);
        if (style4) {
            builder.withVertexShader(GuiPipelines.id("core/hand_style4"))
                .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLE_STRIP);
        } else {
            builder.withVertexShader("core/screenquad")
                .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
        }
        if (combine) {
            builder.withSampler("FirstSampler").withSampler("SecondSampler").withSampler("DepthSampler");
        } else {
            builder.withSampler("SceneSampler");
            if (!"copy".equals(shader)) {
                builder.withSampler("DepthSampler");
            }
        }
        if (!"copy".equals(shader) && !"erase".equals(shader)) {
            builder.withUniform("HandEffect", UniformType.UNIFORM_BUFFER);
        }
        if (blend == null) {
            builder.withoutBlend();
        } else {
            builder.withBlend(blend);
        }
        return builder.build();
    }

    /**
     * Keeps the scene as it is before the hand is drawn, for an effect that hides the hand. Call
     * it just before vanilla draws the hand, in the frames that need it.
     */
    public static void keepSceneWithoutHand() {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        withoutHand = Copy.fit(withoutHand, "kuruma hand: scene without hand", target, false);
        RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(
            target.getColorTexture(), withoutHand.texture, 0, 0, 0, 0, 0, target.width, target.height);
        withoutHandTaken = true;
    }

    /**
     * Draws one effect on the hand. {@code hideHand}: the effect sees the scene kept by
     * {@link #keepSceneWithoutHand()} this frame instead of the hand, so the hand itself is gone.
     */
    public static void apply(Effect effect, Params params, boolean hideHand) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView source = source(target, hideHand);
        if (source == null) {
            return;
        }
        RenderPipeline pipeline = effect == Effect.GLASS ? GLASS_OPAQUE : BLENDED.get(effect);
        draw("kuruma hand effect", pipeline, target.getColorTextureView(), OptionalInt.empty(), source, null,
            target.getDepthTextureView(), uniform(0, params, target));
    }

    /**
     * Draws two effects on their own (an absent one leaves the scene as it is) and blends them into
     * the hand with {@code mix}: {@code amount} of the blend over the first, each first scaled by its
     * strength.
     */
    public static void applyTwo(Effect firstEffect, Params firstParams, Effect secondEffect, Params secondParams,
                                Mix mix, float amount, float firstStrength, float secondStrength, boolean hideHand) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView source = source(target, hideHand);
        if (source == null) {
            return;
        }
        first = Copy.fit(first, "kuruma hand: first effect", target, true);
        second = Copy.fit(second, "kuruma hand: second effect", target, true);
        GpuTextureView depth = target.getDepthTextureView();
        alone(firstEffect, firstParams, first, source, depth, 1, target);
        alone(secondEffect, secondParams, second, source, depth, 2, target);
        Params blend = new Params();
        blend.values[0] = amount;
        blend.values[1] = firstStrength;
        blend.values[2] = secondStrength;
        blend.flags = mix.ordinal();
        draw("kuruma hand blend", COMBINE, target.getColorTextureView(), OptionalInt.empty(), first.view, second.view,
            depth, uniform(3, blend, target));
    }

    public static void applyStyle4(Style4Effect effect, Params params, boolean usesWorld) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView depth = target.getDepthTextureView();
        if (depth == null || target.getColorTextureView() == null || usesWorld && !withoutHandTaken) {
            return;
        }
        GpuTextureView input = switch (effect) {
            case LIQUID_GLASS, GLASS -> usesWorld ? withoutHand.view : copyScene(target);
            // This sampler is unused in both colour-only branches.
            case SOLID, BALATRO -> depth;
        };
        params.flags = effect.ordinal();
        draw("kuruma System hand", STYLE4, target.getColorTextureView(), OptionalInt.empty(), input, null, depth,
            uniform(0, params, target), FilterMode.LINEAR);
    }

    /** Style 4 blends the quantized LiquidGlass and Solid results, with LiquidGlass as the base. */
    public static void applyStyle4Dual(Params liquid, Params solid, Style4Mix mix, float amount,
                                       float liquidStrength, float solidStrength) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTextureView depth = target.getDepthTextureView();
        if (!withoutHandTaken || depth == null || target.getColorTextureView() == null) {
            return;
        }
        first = Copy.fit(first, "kuruma hand: first effect", target, true);
        second = Copy.fit(second, "kuruma hand: second effect", target, true);
        liquid.flags = Style4Effect.LIQUID_GLASS.ordinal();
        solid.flags = Style4Effect.SOLID.ordinal();
        draw("kuruma System hand liquid glass", STYLE4, first.view, CLEAR, withoutHand.view, null,
            depth, uniform(1, liquid, target), FilterMode.LINEAR);
        draw("kuruma System hand solid", STYLE4, second.view, CLEAR, depth, null, depth,
            uniform(2, solid, target), FilterMode.LINEAR);
        STYLE4_BLEND_PARAMS.values[0] = amount;
        STYLE4_BLEND_PARAMS.values[1] = liquidStrength;
        STYLE4_BLEND_PARAMS.values[2] = solidStrength;
        STYLE4_BLEND_PARAMS.flags = mix.ordinal();
        draw("kuruma System hand blend", STYLE4_COMBINE, target.getColorTextureView(), OptionalInt.empty(),
            first.view, second.view, depth, uniform(3, STYLE4_BLEND_PARAMS, target), FilterMode.LINEAR);
    }

    /** Ends the frame: the kept scene is good for this frame only. */
    public static void endFrame() {
        withoutHandTaken = false;
    }

    private static void alone(Effect effect, Params params, Copy into, GpuTextureView source, GpuTextureView depth,
                              int slot, RenderTarget target) {
        if (effect == null) {
            draw("kuruma hand copy", COPY, into.view, OptionalInt.of(0), source, null, null, null);
        } else {
            // On a cleared texture, as the reference: blended passes leave colour times coverage.
            draw("kuruma hand effect alone", BLENDED.get(effect), into.view, OptionalInt.of(0), source, null, depth,
                uniform(slot, params, target));
        }
    }

    /** The scene the effects read: a fresh copy of the screen, or the scene kept without the hand. */
    private static GpuTextureView source(RenderTarget target, boolean hideHand) {
        if (target.getColorTexture() == null || target.getDepthTexture() == null) {
            return null;
        }
        if (hideHand) {
            if (!withoutHandTaken) {
                return null;
            }
            // Every pixel the hand drew goes back to the scene first, the parts too far for the
            // effects' coverage included.
            draw("kuruma hand erase", ERASE, target.getColorTextureView(), OptionalInt.empty(), withoutHand.view, null,
                target.getDepthTextureView(), null);
            return withoutHand.view;
        }
        return copyScene(target);
    }

    private static GpuTextureView copyScene(RenderTarget target) {
        scene = Copy.fit(scene, "kuruma hand: scene", target, false);
        RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(
            target.getColorTexture(), scene.texture, 0, 0, 0, 0, 0, target.width, target.height);
        return scene.view;
    }

    private static GpuBuffer uniform(int slot, Params params, RenderTarget target) {
        GpuDevice device = RenderSystem.getDevice();
        if (uniforms == null) {
            uniforms = new GpuBuffer[4];
            for (int i = 0; i < uniforms.length; i++) {
                uniforms[i] = device.createBuffer(() -> "kuruma hand effect uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
            }
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, UNIFORM_SIZE);
            for (int color : params.colors) {
                builder.putVec4((color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f,
                    (color >>> 24) / 255f);
            }
            float[] v = params.values;
            builder.putVec4(v[0], v[1], v[2], v[3]);
            builder.putVec4(v[4], v[5], v[6], v[7]);
            builder.putVec2(target.width, target.height);
            builder.putFloat(params.time);
            builder.putInt(params.flags);
            ByteBuffer data = builder.get();
            device.createCommandEncoder().writeToBuffer(uniforms[slot].slice(), data);
        }
        return uniforms[slot];
    }

    private static void draw(String label, RenderPipeline pipeline, GpuTextureView output, OptionalInt clear,
                             GpuTextureView sceneOrFirst, GpuTextureView second, GpuTextureView depth, GpuBuffer uniform) {
        draw(label, pipeline, output, clear, sceneOrFirst, second, depth, uniform, FilterMode.NEAREST);
    }

    private static void draw(String label, RenderPipeline pipeline, GpuTextureView output, OptionalInt clear,
                             GpuTextureView sceneOrFirst, GpuTextureView second, GpuTextureView depth, GpuBuffer uniform,
                             FilterMode filter) {
        GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(filter);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        try (RenderPass pass = encoder.createRenderPass(() -> label, output, clear)) {
            pass.setPipeline(pipeline);
            if (second != null) {
                pass.bindTexture("FirstSampler", sceneOrFirst, sampler);
                pass.bindTexture("SecondSampler", second, sampler);
            } else {
                pass.bindTexture("SceneSampler", sceneOrFirst, sampler);
            }
            if (depth != null) {
                pass.bindTexture("DepthSampler", depth, sampler);
            }
            if (uniform != null) {
                pass.setUniform("HandEffect", uniform);
            }
            pass.draw(0, pipeline == STYLE4 || pipeline == STYLE4_COMBINE ? 4 : 3);
        }
    }

    /** A texture the size of the main target, remade when that size changes. */
    private record Copy(GpuTexture texture, GpuTextureView view) {

        static Copy fit(Copy current, String label, RenderTarget target, boolean drawnInto) {
            if (current != null && current.texture.getWidth(0) == target.width && current.texture.getHeight(0) == target.height) {
                return current;
            }
            if (current != null) {
                current.view.close();
                current.texture.close();
            }
            GpuDevice device = RenderSystem.getDevice();
            int usage = GpuTexture.USAGE_TEXTURE_BINDING
                | (drawnInto ? GpuTexture.USAGE_RENDER_ATTACHMENT : GpuTexture.USAGE_COPY_DST);
            GpuTexture texture = device.createTexture(() -> label, usage, TextureFormat.RGBA8, target.width, target.height, 1, 1);
            return new Copy(texture, device.createTextureView(texture));
        }
    }
}
