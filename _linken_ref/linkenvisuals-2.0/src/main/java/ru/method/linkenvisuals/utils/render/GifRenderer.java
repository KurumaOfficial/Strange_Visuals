package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.utils.Wrapper;

public final class GifRenderer implements Wrapper {
    private GifRenderer() {
    }

    public static void drawGif(MatrixStack ms, GifTexture gif, float x, float y, float width, float height, float alpha) {
        if (gif == null || !gif.isLoaded() || alpha <= 0.01f || ms == null || width <= 0f || height <= 0f) {
            return;
        }

        Identifier texture = gif.getCurrentFrameTexture();
        if (texture == null || mc == null) {
            return;
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, mc.getTextureManager().getTexture(texture).getGlId());
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX);
        RenderSystem.setShaderColor(1f, 1f, 1f, alpha);

        Matrix4f matrix = ms.peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
        buffer.vertex(matrix, x, y + height, 0f).texture(0f, 1f);
        buffer.vertex(matrix, x + width, y + height, 0f).texture(1f, 1f);
        buffer.vertex(matrix, x + width, y, 0f).texture(1f, 0f);
        buffer.vertex(matrix, x, y, 0f).texture(0f, 0f);
        BufferRenderer.drawWithGlobalProgram(buffer.end());

        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        gif.update();
    }
}
