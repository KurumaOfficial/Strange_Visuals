package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;

/** Batches only consecutive round-ended icon strokes, in their original drawing order. */
public final class RoundedStrokeBatch {
    private static final ShaderProgramKey SHADER = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("rounded_stroke_batch"),
            VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);
    private static boolean active;
    private static BufferBuilder builder;

    private RoundedStrokeBatch() {}

    public static void begin() {
        RenderSystem.assertOnRenderThread();
        active = RenderSystem.setShader(SHADER) != null;
    }

    public static boolean submit(Matrix4f matrix, float x, float y, float width, float height,
                                 float radius, int color) {
        if (!active) return false;
        // The shader reproduces rectangle.fsh for round-ended strokes only.
        if (width <= 0f || height <= 0f || radius != Math.min(width, height) * 0.5f) {
            flush();
            return false;
        }
        if (builder == null) {
            builder = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS,
                    VertexFormats.POSITION_TEXTURE_COLOR);
        }
        // UV carries the exact, unquantized Size formerly supplied as a uniform.
        builder.vertex(matrix, x, y, 0f).texture(width, height).color(color);
        builder.vertex(matrix, x, y + height, 0f).texture(width, height).color(color);
        builder.vertex(matrix, x + width, y + height, 0f).texture(width, height).color(color);
        builder.vertex(matrix, x + width, y, 0f).texture(width, height).color(color);
        return true;
    }

    public static void flush() {
        if (builder == null) return;
        BufferBuilder pending = builder;
        builder = null;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(SHADER);
        try {
            BufferRenderer.drawWithGlobalProgram(pending.end());
        } finally {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void end() {
        try {
            flush();
        } finally {
            active = false;
        }
    }
}
