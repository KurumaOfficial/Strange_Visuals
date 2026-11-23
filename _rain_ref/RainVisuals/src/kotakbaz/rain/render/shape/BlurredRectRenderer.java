package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.TextureSampler;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.color.QuadColor;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class BlurredRectRenderer {
    private float cachedBorderWidth;
    @NotNull public static final BlurredRectRendererCompanion Companion;
    @NotNull private final KawaseRenderer kawase;
    @NotNull private final QuadColor cachedColor;
    private boolean cachedRadialGradient;
    private float cachedMix;
    @NotNull private Color cachedBorderColor;
    @NotNull private ClientRenderPipeline currentPipeline;
    @NotNull private static final Color TRANSPARENT;
    @NotNull private final Vector4f cachedRadius;
    @NotNull private final TextureSampler blurSampler;
    @NotNull private final TextureRectRenderer textureRect;

    @NotNull
    public final BlurredRectRenderer color(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedColor.set(color);
        return this;
    }

    public final void draw(float f, float f2, float f3, float f4, float f5) {
        this.cachedRadius.set(f5, f5, f5, f5);
        this.draw(
                f,
                f2,
                f3,
                f4,
                this.cachedRadius,
                this.cachedColor,
                this.cachedMix,
                this.cachedBorderWidth,
                this.cachedBorderColor);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
    }

    @NotNull
    public final BlurredRectRenderer borderWidth(float f) {
        this.cachedBorderWidth = f;
        return this;
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            @NotNull Color color,
            float f5,
            float f6,
            @NotNull Color color2) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(color2, "borderColor");
        this.cachedColor.set(color);
        this.draw(f, f2, f3, f4, vector4f, this.cachedColor, f5, f6, color2);
    }

    @NotNull
    public final BlurredRectRenderer priority(@NotNull ClientRenderPipeline clientRenderPipeline) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        this.currentPipeline = clientRenderPipeline;
        return this;
    }

    public final void draw(float f, float f2, float f3, float f4) {
        this.draw(
                f,
                f2,
                f3,
                f4,
                this.cachedRadius,
                this.cachedColor,
                this.cachedMix,
                this.cachedBorderWidth,
                this.cachedBorderColor);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
    }

    @NotNull
    public final BlurredRectRenderer borderColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedBorderColor = color;
        return this;
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            @NotNull QuadColor quadColor,
            float f5) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(quadColor, "color");
        this.draw(
                f,
                f2,
                f3,
                f4,
                vector4f,
                quadColor,
                f5,
                this.cachedBorderWidth,
                this.cachedBorderColor);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
    }

    public final void draw(
            float f, float f2, float f3, float f4, float f5, @NotNull Color color, float f6) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedColor.set(color);
        this.cachedRadius.set(f5, f5, f5, f5);
        this.draw(f, f2, f3, f4, this.cachedRadius, this.cachedColor, f6);
    }

    @NotNull
    public final BlurredRectRenderer radialGradient() {
        this.cachedRadialGradient = true;
        return this;
    }

    @NotNull
    public final BlurredRectRenderer round(@NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.cachedRadius.set(vector4f);
        return this;
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            @NotNull QuadColor quadColor,
            float f5,
            float f6,
            @NotNull Color color) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(color, "borderColor");
        boolean bl = this.cachedRadialGradient;
        this.cachedRadialGradient = false;
        if (!this.kawase.hasFramebuffer()) {
            return;
        }
        float f7 = MinecraftAccess.getMc().getWindow().getScaleFactor();
        float f8 = (float) MinecraftAccess.getMc().getFramebuffer().textureWidth / f7;
        float f9 = (float) MinecraftAccess.getMc().getFramebuffer().textureHeight / f7;
        float f10 = f / f8;
        float f11 = f3 / f8;
        float f12 = 1.0f - (f2 + f4) / f9;
        float f13 = f4 / f9;
        float f14 = (float) quadColor.getColor1().getAlpha() / 255.0f;
        TextureRectRenderer textureRectRenderer =
                this.textureRect
                        .priority(this.currentPipeline)
                        .texture(this.blurSampler)
                        .border(f6, color);
        if (bl) {
            textureRectRenderer.radialGradient();
        }
        textureRectRenderer.draw(f, f2, f3, f4, quadColor, vector4f, f5, f10, f12, f11, f13, f14);
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            @NotNull Color color,
            float f5) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedColor.set(color);
        this.draw(f, f2, f3, f4, vector4f, this.cachedColor, f5);
    }

    public BlurredRectRenderer(
            @NotNull TextureRectRenderer textureRectRenderer,
            @NotNull KawaseRenderer kawaseRenderer) {
        this(
                prepareConstructor1(textureRectRenderer, kawaseRenderer),
                textureRectRenderer,
                kawaseRenderer);
    }

    public final void drawWithBorder(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            @NotNull Color color,
            float f6,
            float f7,
            @NotNull Color color2) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(color2, "borderColor");
        this.cachedColor.set(color);
        this.cachedRadius.set(f5, f5, f5, f5);
        this.draw(f, f2, f3, f4, this.cachedRadius, this.cachedColor, f6, f7, color2);
    }

    @NotNull
    public final BlurredRectRenderer round(float f) {
        this.cachedRadius.set(f, f, f, f);
        return this;
    }

    private static final int blurSampler$lambda$0(BlurredRectRenderer blurredRectRenderer) {
        return blurredRectRenderer.kawase.texture().texture().getGlId();
    }

    @NotNull
    public final BlurredRectRenderer color(
            @NotNull Color color,
            @NotNull Color color2,
            @NotNull Color color3,
            @NotNull Color color4) {
        Intrinsics.checkNotNullParameter(color, "c1");
        Intrinsics.checkNotNullParameter(color2, "c2");
        Intrinsics.checkNotNullParameter(color3, "c3");
        Intrinsics.checkNotNullParameter(color4, "c4");
        this.cachedColor.set(color, color2, color3, color4);
        return this;
    }

    @NotNull
    public final BlurredRectRenderer mix(float f) {
        this.cachedMix = f;
        return this;
    }

    public final void drawPointer(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            @NotNull Color color,
            float f8) {
        Intrinsics.checkNotNullParameter(color, "color");
        if (!this.kawase.hasFramebuffer()) {
            return;
        }
        float f9 = MinecraftAccess.getMc().getWindow().getScaleFactor();
        float f10 = (float) MinecraftAccess.getMc().getFramebuffer().textureWidth / f9;
        float f11 = (float) MinecraftAccess.getMc().getFramebuffer().textureHeight / f9;
        float f12 = f4 + f6;
        float f13 = f / f10;
        float f14 = f3 / f10;
        float f15 = 1.0f - (f2 + f12) / f11;
        float f16 = f12 / f11;
        this.cachedColor.set(color);
        this.cachedRadius.set(f7, f7, f7, f7);
        this.textureRect
                .priority(this.currentPipeline)
                .texture(this.blurSampler)
                .drawPointer(
                        f,
                        f2,
                        f3,
                        f4,
                        f5,
                        f6,
                        this.cachedColor,
                        this.cachedRadius,
                        f8,
                        f13,
                        f15,
                        f14,
                        f16);
    }

    @NotNull
    public final BlurredRectRenderer border(float f, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedBorderWidth = f;
        this.cachedBorderColor = color;
        return this;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull TextureRectRenderer textureRectRenderer,
            @NotNull KawaseRenderer kawaseRenderer) {

        Intrinsics.checkNotNullParameter(textureRectRenderer, "textureRect");
        Intrinsics.checkNotNullParameter(kawaseRenderer, "kawase");

        return null;
    }

    private BlurredRectRenderer(
            ConstructorPrelude1 constructorPrelude,
            @NotNull TextureRectRenderer textureRectRenderer,
            @NotNull KawaseRenderer kawaseRenderer) {
        super();
        this.textureRect = textureRectRenderer;
        this.kawase = kawaseRenderer;
        this.currentPipeline = ClientRenderPipeline.LOW;
        this.blurSampler = new TextureSampler(() -> BlurredRectRenderer.blurSampler$lambda$0(this));
        this.cachedRadius = new Vector4f();
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.cachedColor = new QuadColor(color);
        this.cachedMix = 0.2f;
        this.cachedBorderColor = TRANSPARENT;
    }

    static {
        Companion = new BlurredRectRendererCompanion(null);
        TRANSPARENT = new Color(0, 0, 0, 0);
    }
}
