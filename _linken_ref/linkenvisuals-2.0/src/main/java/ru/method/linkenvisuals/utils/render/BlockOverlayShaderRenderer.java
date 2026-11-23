package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.modules.impl.render.BlockOverlay;

import java.awt.Color;

final class BlockOverlayShaderRenderer {

    private static final ShaderProgramKey PLASMA_SHADER_KEY = key("block_overlay_plasma");
    private static final ShaderProgramKey COBWEB_SHADER_KEY = key("block_overlay_cobweb");
    private static final ShaderProgramKey FIREWORKS_SHADER_KEY = key("block_overlay_fireworks");
    private static final ShaderProgramKey GALAXY_SHADER_KEY = key("block_overlay_galaxy");
    private static final ShaderProgramKey NEBULA_SHADER_KEY = key("block_overlay_nebula");
    private static final ShaderProgramKey STARFIELD_SHADER_KEY = key("block_overlay_starfield");
    private static final ShaderProgramKey STARS_SHADER_KEY = key("block_overlay_stars");
    private static final ShaderProgramKey AURORA_SHADER_KEY = key("block_overlay_aurora");
    private static final ShaderProgramKey COSMOS_SHADER_KEY = key("block_overlay_cosmos");

    private BlockOverlayShaderRenderer() {}

    static boolean canRender(BlockOverlay.FillMode mode) {
        return mode == BlockOverlay.FillMode.Plasma
                || mode == BlockOverlay.FillMode.Cobweb
                || mode == BlockOverlay.FillMode.Fireworks
                || mode == BlockOverlay.FillMode.Galaxy
                || mode == BlockOverlay.FillMode.Nebula
                || mode == BlockOverlay.FillMode.Starfield
                || mode == BlockOverlay.FillMode.Stars
                || mode == BlockOverlay.FillMode.Aurora
                || mode == BlockOverlay.FillMode.Cosmos;
    }

    static void render(MatrixStack matrices, Box box, int alpha, float animation, BlockOverlay.FillMode mode, Color color) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);

        ShaderProgram shader = RenderSystem.setShader(shaderKey(mode));
        float shaderTime = animation * 4.0f;
        float shaderAlpha = Math.max(0.52f, Math.min(1.0f, alpha / 255.0f));
        MinecraftClient client = MinecraftClient.getInstance();
        int width = Math.max(1, client.getWindow().getFramebufferWidth());
        int height = Math.max(1, client.getWindow().getFramebufferHeight());
        set(shader, "time", shaderTime);
        set(shader, "screenSize", width, height);
        set(shader, "baseColor", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, shaderAlpha);
        set(shader, "alpha", shaderAlpha);
        set(shader, "zoomFactor", 1.0f);

        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        drawFaces(builder, matrices.peek(), box, alpha);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.depthMask(true);
    }

    private static ShaderProgramKey key(String shaderName) {
        return new ShaderProgramKey(ResourceProvider.getShaderIdentifier(shaderName), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);
    }

    private static ShaderProgramKey shaderKey(BlockOverlay.FillMode mode) {
        return switch (mode) {
            case Cobweb -> COBWEB_SHADER_KEY;
            case Fireworks -> FIREWORKS_SHADER_KEY;
            case Galaxy -> GALAXY_SHADER_KEY;
            case Nebula -> NEBULA_SHADER_KEY;
            case Starfield -> STARFIELD_SHADER_KEY;
            case Stars -> STARS_SHADER_KEY;
            case Aurora -> AURORA_SHADER_KEY;
            case Cosmos -> COSMOS_SHADER_KEY;
            default -> PLASMA_SHADER_KEY;
        };
    }

    private static void set(ShaderProgram shader, String name, float value) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(ShaderProgram shader, String name, float x, float y) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y);
        }
    }

    private static void set(ShaderProgram shader, String name, float x, float y, float z, float w) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y, z, w);
        }
    }

    private static void drawFaces(BufferBuilder builder, MatrixStack.Entry entry, Box box, int colorAlpha) {
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        float a = colorAlpha / 255.0f;

        face(builder, entry, box.minX, box.minY, box.minZ, box.maxX, box.minY, box.minZ, box.maxX, box.maxY, box.minZ, box.minX, box.maxY, box.minZ, r, g, b, a);
        face(builder, entry, box.maxX, box.minY, box.maxZ, box.minX, box.minY, box.maxZ, box.minX, box.maxY, box.maxZ, box.maxX, box.maxY, box.maxZ, r, g, b, a);
        face(builder, entry, box.minX, box.minY, box.maxZ, box.minX, box.minY, box.minZ, box.minX, box.maxY, box.minZ, box.minX, box.maxY, box.maxZ, r, g, b, a);
        face(builder, entry, box.maxX, box.minY, box.minZ, box.maxX, box.minY, box.maxZ, box.maxX, box.maxY, box.maxZ, box.maxX, box.maxY, box.minZ, r, g, b, a);
        face(builder, entry, box.minX, box.maxY, box.minZ, box.maxX, box.maxY, box.minZ, box.maxX, box.maxY, box.maxZ, box.minX, box.maxY, box.maxZ, r, g, b, a);
        face(builder, entry, box.minX, box.minY, box.maxZ, box.maxX, box.minY, box.maxZ, box.maxX, box.minY, box.minZ, box.minX, box.minY, box.minZ, r, g, b, a);
    }

    private static void face(
            BufferBuilder builder,
            MatrixStack.Entry entry,
            double x1, double y1, double z1,
            double x2, double y2, double z2,
            double x3, double y3, double z3,
            double x4, double y4, double z4,
            float r, float g, float b, float a
    ) {
        builder.vertex(entry, (float) x1, (float) y1, (float) z1).texture(0.0f, 0.0f).color(r, g, b, a);
        builder.vertex(entry, (float) x2, (float) y2, (float) z2).texture(1.0f, 0.0f).color(r, g, b, a);
        builder.vertex(entry, (float) x3, (float) y3, (float) z3).texture(1.0f, 1.0f).color(r, g, b, a);
        builder.vertex(entry, (float) x4, (float) y4, (float) z4).texture(0.0f, 1.0f).color(r, g, b, a);
    }
}
