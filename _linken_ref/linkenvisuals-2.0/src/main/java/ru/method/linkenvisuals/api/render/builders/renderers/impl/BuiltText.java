package ru.method.linkenvisuals.api.render.builders.renderers.impl;

import org.joml.Matrix4f;

import com.mojang.blaze3d.systems.RenderSystem;

import ru.method.linkenvisuals.api.render.msdf.MsdfFont;
import ru.method.linkenvisuals.api.render.providers.ColorProvider;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.api.render.builders.renderers.IRenderer;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;

public record BuiltText(
        MsdfFont font,
        String text,
    	float size,
        float thickness,
        int color,
		float smoothness,
        float spacing,
		int outlineColor,
		float outlineThickness,
        int glowColor,
        float glowRadius,
        int gradientColorStart,
        int gradientColorEnd,
        float gradientAngle
    ) implements IRenderer {

	private static final ShaderProgramKey MSDF_FONT_SHADER_KEY = new ShaderProgramKey(ResourceProvider.getShaderIdentifier("msdf_font"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);
	
	@Override
    public void render(Matrix4f matrix, float x, float y, float z) {
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.disableCull();
		this.font.ensureLinearFiltering();
		RenderSystem.setShaderTexture(0, this.font.getTextureId());
		
		boolean outlineEnabled = (this.outlineThickness > 0.0f);
        boolean glowEnabled = (this.glowRadius > 0.0f);
        boolean gradientEnabled = (this.gradientColorStart != 0 || this.gradientColorEnd != 0);

		ShaderProgram shader = RenderSystem.setShader(MSDF_FONT_SHADER_KEY);
		shader.getUniform("Range").set(this.font.getAtlas().range());
		shader.getUniform("Thickness").set(this.thickness);
		shader.getUniform("Smoothness").set(this.smoothness);
		shader.getUniform("Outline").set(outlineEnabled ? 1 : 0);

		if (outlineEnabled) {
			shader.getUniform("OutlineThickness").set(this.outlineThickness);
			float[] outlineComponents = ColorProvider.normalize(this.outlineColor);
			shader.getUniform("OutlineColor").set(outlineComponents[0], outlineComponents[1], outlineComponents[2], outlineComponents[3]);
		}

        shader.getUniform("Glow").set(glowEnabled ? 1 : 0);
        if (glowEnabled) {
            float[] glow = ColorProvider.normalize(this.glowColor);
            shader.getUniform("GlowColor").set(glow[0], glow[1], glow[2], glow[3]);
            shader.getUniform("GlowRadius").set(this.glowRadius);
        } else {
            shader.getUniform("GlowColor").set(0f, 0f, 0f, 0f);
            shader.getUniform("GlowRadius").set(0f);
        }

        shader.getUniform("Gradient").set(gradientEnabled ? 1 : 0);
        if (gradientEnabled) {
            float[] startColor = ColorProvider.normalize(this.gradientColorStart);
            float[] endColor = ColorProvider.normalize(this.gradientColorEnd);
            shader.getUniform("GradientColorStart").set(startColor[0], startColor[1], startColor[2], startColor[3]);
            shader.getUniform("GradientColorEnd").set(endColor[0], endColor[1], endColor[2], endColor[3]);

            float textHeight = this.font.getMetrics().baselineHeight() * this.size;
            float textWidth = this.font.getWidth(this.text, this.size);

            float cosAngle = (float) Math.cos(this.gradientAngle);
            float sinAngle = (float) Math.sin(this.gradientAngle);

            float yBaseline = y + textHeight;

            float topLeft = x * sinAngle + y * cosAngle;
            float topRight = (x + textWidth) * sinAngle + y * cosAngle;
            float bottomLeft = x * sinAngle + yBaseline * cosAngle;
            float bottomRight = (x + textWidth) * sinAngle + yBaseline * cosAngle;

            float gradientStart = Math.min(Math.min(topLeft, topRight), Math.min(bottomLeft, bottomRight));
            float gradientEnd = Math.max(Math.max(topLeft, topRight), Math.max(bottomLeft, bottomRight));
            if (Math.abs(gradientEnd - gradientStart) < 1.0e-5f) {
                gradientStart = 0.0f;
                gradientEnd = 1.0f;
            }

            shader.getUniform("GradientBounds").set(gradientStart, gradientEnd);
            shader.getUniform("GradientAngle").set(this.gradientAngle);
        } else {
            shader.getUniform("GradientColorStart").set(0f, 0f, 0f, 0f);
            shader.getUniform("GradientColorEnd").set(0f, 0f, 0f, 0f);
            shader.getUniform("GradientBounds").set(0f, 0f);
            shader.getUniform("GradientAngle").set(0f);
        }
		
		BufferBuilder builder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
		this.font.applyGlyphs(matrix, builder, this.text, this.size, (this.thickness + this.outlineThickness * 0.5f) * 0.5f * this.size, this.spacing, x, y + this.font.getMetrics().baselineHeight() * this.size, z, this.color);
		BufferRenderer.drawWithGlobalProgram(builder.end());
		// setShaderTexture(0,0) чистит только managed-массив; сам atlas остаётся ФИЗИЧЕСКИ на юните 0.
		// bindTexture(0) реально снимает его (кэш GlStateManager после дро == atlasId, поэтому бинд не
		// схлопывается guard'ом) — иначе ванильный рендер (небо/карты) сэмплит шрифт-атлас.
		RenderSystem.setShaderTexture(0, 0);
		RenderSystem.bindTexture(0);
		RenderSystem.enableCull();
		RenderSystem.disableBlend();
	}
}
