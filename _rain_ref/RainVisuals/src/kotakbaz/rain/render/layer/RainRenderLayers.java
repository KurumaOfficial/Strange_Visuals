package kotakbaz.rain.render.layer;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.LayeringTransform;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class RainRenderLayers {
    private static final RenderPipeline HITBOX_DEPTH_PIPELINE;
    private static final Map<Identifier, RenderLayer> TARGET_ESP_LAYERS;
    private static final RenderPipeline MENU_3D_PIPELINE;
    private static final RenderPipeline HITBOX_NO_DEPTH_PIPELINE;
    private static final Map<Double, RenderLayer> DEBUG_LINE_STRIP_LAYERS;
    private static final Map<Double, RenderLayer> DEPTH_SAFE_HITBOX_LINE_LAYERS;
    private static final RenderLayer HITBOX_DEPTH_LAYER;
    private static final Map<Identifier, RenderLayer> JUMP_CIRCLE_LAYERS;
    private static final RenderPipeline TARGET_ESP_PIPELINE;
    private static final Map<Identifier, RenderLayer> HIT_PARTICLE_LAYERS;
    private static final RenderPipeline JUMP_CIRCLE_PIPELINE;
    private static final Map<Identifier, RenderLayer> TRAIL_SPRITE_LAYERS;
    private static final RenderPipeline HIT_PARTICLE_PIPELINE;
    private static final int WORLD_BOX_BUFFER_SIZE = 1048576;
    private static final int DEBUG_LINE_BUFFER_SIZE = 1536;
    private static final Map<Identifier, RenderLayer> MENU_3D_LAYERS;
    private static final RenderLayer HITBOX_NO_DEPTH_LAYER;
    private static final RenderPipeline HITBOX_LINE_PIPELINE;
    private static final Map<Double, RenderLayer> HITBOX_LINE_LAYERS;
    private static final RenderPipeline DEBUG_LINE_STRIP_PIPELINE;
    private static final int BUFFER_SIZE = 262144;

    public static RenderLayer getDebugLineStrip(double var0) {
        double var2 = Math.max(1.0, Math.min(8.0, Math.round(var0 * 10.0) / 10.0));
        return DEBUG_LINE_STRIP_LAYERS.computeIfAbsent(
                var2,
                var0x ->
                        RenderLayer.of(
                                "rain_debug_line_strip_" + var0x,
                                RenderSetup.builder(DEBUG_LINE_STRIP_PIPELINE)
                                        .expectedBufferSize(1536)
                                        .build()));
    }

    public static RenderLayer getMenu3D(Identifier var0) {
        return MENU_3D_LAYERS.computeIfAbsent(
                var0,
                var0x ->
                        RenderLayer.of(
                                "rain_menu_3d",
                                RenderSetup.builder(MENU_3D_PIPELINE)
                                        .texture("Sampler0", var0x)
                                        .expectedBufferSize(262144)
                                        .build()));
    }

    public static RenderLayer getHitBoxQuad(boolean var0) {
        return var0 ? HITBOX_DEPTH_LAYER : HITBOX_NO_DEPTH_LAYER;
    }

    public static RenderLayer getDepthSafeHitBoxLine(double var0) {
        double var2 = Math.max(1.0, Math.min(8.0, Math.round(var0 * 10.0) / 10.0));
        return DEPTH_SAFE_HITBOX_LINE_LAYERS.computeIfAbsent(
                var2,
                var0x ->
                        RenderLayer.of(
                                "rain_depth_safe_hitbox_line_" + var0x,
                                RenderSetup.builder(HITBOX_LINE_PIPELINE)
                                        .layeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                                        .expectedBufferSize(1048576)
                                        .build()));
    }

    public static RenderLayer getJumpCircle(Identifier var0) {
        return JUMP_CIRCLE_LAYERS.computeIfAbsent(
                var0,
                var0x ->
                        RenderLayer.of(
                                "rain_jump_circle",
                                RenderSetup.builder(JUMP_CIRCLE_PIPELINE)
                                        .texture("Sampler0", var0x)
                                        .expectedBufferSize(262144)
                                        .build()));
    }

    public static RenderLayer getTrailSprite(Identifier var0) {
        return TRAIL_SPRITE_LAYERS.computeIfAbsent(
                var0,
                var0x ->
                        RenderLayer.of(
                                "rain_trail_sprite",
                                RenderSetup.builder(JUMP_CIRCLE_PIPELINE)
                                        .texture("Sampler0", var0x)
                                        .expectedBufferSize(262144)
                                        .build()));
    }

    public static RenderLayer getHitBoxLine(double var0) {
        double var2 = Math.max(1.0, Math.min(8.0, Math.round(var0 * 10.0) / 10.0));
        return HITBOX_LINE_LAYERS.computeIfAbsent(
                var2,
                var0x ->
                        RenderLayer.of(
                                "rain_hitbox_line_" + var0x,
                                RenderSetup.builder(HITBOX_LINE_PIPELINE)
                                        .layeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                                        .outputTarget(OutputTarget.ITEM_ENTITY_TARGET)
                                        .expectedBufferSize(1048576)
                                        .build()));
    }

    private RainRenderLayers() {}

    public static RenderLayer getHitParticle(Identifier var0) {
        return HIT_PARTICLE_LAYERS.computeIfAbsent(
                var0,
                var0x ->
                        RenderLayer.of(
                                "rain_hit_particle",
                                RenderSetup.builder(HIT_PARTICLE_PIPELINE)
                                        .texture("Sampler0", var0x)
                                        .expectedBufferSize(262144)
                                        .build()));
    }

    public static RenderLayer getTargetEsp(Identifier var0) {
        return TARGET_ESP_LAYERS.computeIfAbsent(
                var0,
                var0x ->
                        RenderLayer.of(
                                "rain_target_esp",
                                RenderSetup.builder(TARGET_ESP_PIPELINE)
                                        .texture("Sampler0", var0x)
                                        .expectedBufferSize(262144)
                                        .build()));
    }

    static {
        JUMP_CIRCLE_LAYERS = new ConcurrentHashMap<>();
        TRAIL_SPRITE_LAYERS = new ConcurrentHashMap<>();
        HIT_PARTICLE_LAYERS = new ConcurrentHashMap<>();
        TARGET_ESP_LAYERS = new ConcurrentHashMap<>();
        MENU_3D_LAYERS = new ConcurrentHashMap<>();
        HITBOX_LINE_LAYERS = new ConcurrentHashMap<>();
        DEPTH_SAFE_HITBOX_LINE_LAYERS = new ConcurrentHashMap<>();
        DEBUG_LINE_STRIP_LAYERS = new ConcurrentHashMap<>();
        JUMP_CIRCLE_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(new Snippet[] {RenderPipelines.GUI_SNIPPET})
                                .withLocation("pipeline/rain_jump_circle")
                                .withVertexShader("core/position_tex_color")
                                .withFragmentShader("core/position_tex_color")
                                .withSampler("Sampler0")
                                .withCull(false)
                                .withBlend(BlendFunction.LIGHTNING)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .withVertexFormat(
                                        VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                                .build());
        TARGET_ESP_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(new Snippet[] {RenderPipelines.GUI_SNIPPET})
                                .withLocation("pipeline/rain_target_esp")
                                .withVertexShader("core/position_tex_color")
                                .withFragmentShader("core/position_tex_color")
                                .withSampler("Sampler0")
                                .withCull(false)
                                .withBlend(BlendFunction.LIGHTNING)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                .withVertexFormat(
                                        VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                                .build());
        HIT_PARTICLE_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(new Snippet[] {RenderPipelines.GUI_SNIPPET})
                                .withLocation("pipeline/rain_hit_particle")
                                .withVertexShader("core/position_tex_color")
                                .withFragmentShader("core/position_tex_color")
                                .withSampler("Sampler0")
                                .withCull(false)
                                .withBlend(BlendFunction.TRANSLUCENT)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .withVertexFormat(
                                        VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                                .build());
        MENU_3D_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(new Snippet[] {RenderPipelines.GUI_SNIPPET})
                                .withLocation("pipeline/rain_menu_3d")
                                .withVertexShader("core/position_tex_color")
                                .withFragmentShader("core/position_tex_color")
                                .withSampler("Sampler0")
                                .withCull(false)
                                .withBlend(BlendFunction.TRANSLUCENT)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .withVertexFormat(
                                        VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                                .build());
        HITBOX_DEPTH_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(
                                        new Snippet[] {RenderPipelines.POSITION_COLOR_SNIPPET})
                                .withLocation("pipeline/rain_hitbox_depth")
                                .withVertexShader("core/position_color")
                                .withFragmentShader("core/position_color")
                                .withCull(false)
                                .withBlend(BlendFunction.TRANSLUCENT)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
                                .build());
        HITBOX_NO_DEPTH_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(
                                        new Snippet[] {RenderPipelines.POSITION_COLOR_SNIPPET})
                                .withLocation("pipeline/rain_hitbox_no_depth")
                                .withVertexShader("core/position_color")
                                .withFragmentShader("core/position_color")
                                .withCull(false)
                                .withBlend(BlendFunction.TRANSLUCENT)
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
                                .build());
        HITBOX_LINE_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(
                                        new Snippet[] {RenderPipelines.RENDERTYPE_LINES_SNIPPET})
                                .withLocation("pipeline/rain_hitbox_line")
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .build());
        DEBUG_LINE_STRIP_PIPELINE =
                RenderPipelines.register(
                        RenderPipeline.builder(
                                        new Snippet[] {RenderPipelines.RENDERTYPE_LINES_SNIPPET})
                                .withLocation("pipeline/rain_debug_line_strip")
                                .withDepthWrite(false)
                                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                .withVertexFormat(
                                        VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH,
                                        DrawMode.DEBUG_LINE_STRIP)
                                .build());
        HITBOX_DEPTH_LAYER =
                RenderLayer.of(
                        "rain_hitbox_depth",
                        RenderSetup.builder(HITBOX_DEPTH_PIPELINE)
                                .expectedBufferSize(1048576)
                                .build());
        HITBOX_NO_DEPTH_LAYER =
                RenderLayer.of(
                        "rain_hitbox_no_depth",
                        RenderSetup.builder(HITBOX_NO_DEPTH_PIPELINE)
                                .expectedBufferSize(1048576)
                                .build());
    }
}
