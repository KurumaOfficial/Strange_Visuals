package ru.method.linkenvisuals.api.render.builders.impl;

import ru.method.linkenvisuals.api.render.builders.AbstractBuilder;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltRoundedOutline;
import ru.method.linkenvisuals.api.render.builders.states.QuadColorState;
import ru.method.linkenvisuals.api.render.builders.states.QuadRadiusState;
import ru.method.linkenvisuals.api.render.builders.states.SizeState;

public final class RoundedOutlineBuilder extends AbstractBuilder<BuiltRoundedOutline> {

    private SizeState size;
    private QuadRadiusState radius;
    private QuadColorState color;
    private float thickness;
    private float internalSmoothness;
    private float externalSmoothness;

    public RoundedOutlineBuilder size(SizeState size) {
        this.size = size;
        return this;
    }

    public RoundedOutlineBuilder radius(QuadRadiusState radius) {
        this.radius = radius;
        return this;
    }

    public RoundedOutlineBuilder color(QuadColorState color) {
        this.color = color;
        return this;
    }

    public RoundedOutlineBuilder thickness(float thickness) {
        this.thickness = thickness;
        return this;
    }

    public RoundedOutlineBuilder smoothness(float internalSmoothness, float externalSmoothness) {
        this.internalSmoothness = internalSmoothness;
        this.externalSmoothness = externalSmoothness;
        return this;
    }

    @Override
    protected BuiltRoundedOutline _build() {
        return new BuiltRoundedOutline(
                this.size,
                this.radius,
                this.color,
                this.thickness,
                this.internalSmoothness,
                this.externalSmoothness
        );
    }

    @Override
    protected void reset() {
        this.size = SizeState.NONE;
        this.radius = QuadRadiusState.NO_ROUND;
        this.color = QuadColorState.TRANSPARENT;
        this.thickness = 0.0f;
        this.internalSmoothness = 0.0f;
        this.externalSmoothness = 0.34f;
    }
}

