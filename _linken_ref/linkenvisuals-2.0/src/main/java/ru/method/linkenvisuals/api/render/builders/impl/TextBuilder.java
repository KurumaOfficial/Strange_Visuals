package ru.method.linkenvisuals.api.render.builders.impl;

import java.awt.Color;

import ru.method.linkenvisuals.api.render.builders.AbstractBuilder;
import ru.method.linkenvisuals.api.render.msdf.MsdfFont;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltText;

public final class TextBuilder extends AbstractBuilder<BuiltText> {

    private MsdfFont font;
	private String text;
    private float size;
    private float thickness;
    private int color;
    private float smoothness;
    private float spacing;
    private int outlineColor;
    private float outlineThickness;
    private int glowColor;
    private float glowRadius;
    private int gradientColorStart;
    private int gradientColorEnd;
    private float gradientAngle;

    public TextBuilder font(MsdfFont font) {
        this.font = font;
        return this;
    }

    public TextBuilder text(String text) {
        this.text = text;
        return this;
    }

    public TextBuilder size(float size) {
        this.size = size;
        return this;
    }

    public TextBuilder thickness(float thickness) {
        this.thickness = thickness;
        return this;
    }

    public TextBuilder color(Color color) {
        return this.color(color.getRGB());
    }

    public TextBuilder color(int color) {
        this.color = color;
        return this;
    }

    public TextBuilder smoothness(float smoothness) {
        this.smoothness = smoothness;
        return this;
    }

    public TextBuilder spacing(float spacing) {
        this.spacing = spacing;
        return this;
    }

    public TextBuilder outline(Color color, float thickness) {
        return this.outline(color.getRGB(), thickness);
    }

    public TextBuilder outline(int color, float thickness) {
        this.outlineColor = color;
        this.outlineThickness = thickness;
        return this;
    }

    public TextBuilder glow(Color color, float radius) {
        return this.glow(color.getRGB(), radius);
    }

    public TextBuilder glow(int color, float radius) {
        this.glowColor = color;
        this.glowRadius = radius;
        return this;
    }

    public TextBuilder gradient(Color startColor, Color endColor, float angleRadians) {
        return this.gradient(startColor.getRGB(), endColor.getRGB(), angleRadians);
    }

    public TextBuilder gradient(int startColor, int endColor, float angleRadians) {
        this.gradientColorStart = startColor;
        this.gradientColorEnd = endColor;
        this.gradientAngle = angleRadians;
        return this;
    }

    @Override
    protected BuiltText _build() {
        return new BuiltText(
            this.font,
            this.text,
            this.size,
            this.thickness,
            this.color,
            this.smoothness,
            this.spacing,
            this.outlineColor,
            this.outlineThickness,
            this.glowColor,
            this.glowRadius,
            this.gradientColorStart,
            this.gradientColorEnd,
            this.gradientAngle
        );
    }

    @Override
    protected void reset() {
        this.font = null;
        this.text = "";
        this.size = 0.0f;
        this.thickness = 0.05f;
        this.color = -1;
        this.smoothness = 0.5f;
        this.spacing = 0.0f;
        this.outlineColor = 0;
        this.outlineThickness = 0.0f;
        this.glowColor = 0;
        this.glowRadius = 0.0f;
        this.gradientColorStart = 0;
        this.gradientColorEnd = 0;
        this.gradientAngle = 0.0f;
    }
}
