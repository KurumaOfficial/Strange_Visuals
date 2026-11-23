package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.TextureSampler;
import kotakbaz.rain.render.texture.GlTextureHandle;
import kotakbaz.rain.util.color.QuadColor;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class TextureRectRenderer {
    @NotNull public static final TextureRectRendererCompanion Companion;
    private boolean cachedRadialGradient;
    @NotNull private static final Color TRANSPARENT;
    private float cachedBorderWidth;
    private float cachedPixelGridSize;
    @NotNull private final Vector4f cachedRadius;
    @NotNull private Color cachedBorderColor;
    @NotNull private final AdvancedRectRenderer advanced;
    @NotNull private final QuadColor cachedColor;

    public TextureRectRenderer(@NotNull AdvancedRectRenderer advancedRectRenderer) {
        this(prepareConstructor1(advancedRectRenderer), advancedRectRenderer);
    }

    @NotNull
    public final TextureRectRenderer pixelated(float f) {
        this.cachedPixelGridSize = RangesKt.coerceAtLeast(f, 0.0f);
        return this;
    }

    public static /* synthetic */ void draw$default(
            TextureRectRenderer textureRectRenderer,
            float f,
            float f2,
            float f3,
            float f4,
            Color color,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11,
            int n,
            Object object) {
        if ((n & 0x40) != 0) {
            f6 = 0.0f;
        }
        if ((n & 0x80) != 0) {
            f7 = 0.0f;
        }
        if ((n & 0x100) != 0) {
            f8 = 0.0f;
        }
        if ((n & 0x200) != 0) {
            f9 = 1.0f;
        }
        if ((n & 0x400) != 0) {
            f10 = 1.0f;
        }
        if ((n & 0x800) != 0) {
            f11 = 1.0f;
        }
        textureRectRenderer.draw(f, f2, f3, f4, color, f5, f6, f7, f8, f9, f10, f11);
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Color color,
            @NotNull Vector4f vector4f,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.cachedColor.set(color);
        this.draw(f, f2, f3, f4, this.cachedColor, vector4f, f5, f6, f7, f8, f9, f10);
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Color color,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedColor.set(color);
        this.cachedRadius.set(f5, f5, f5, f5);
        this.draw(f, f2, f3, f4, this.cachedColor, this.cachedRadius, f6, f7, f8, f9, f10, f11);
    }

    @NotNull
    public final TextureRectRenderer radialGradient() {
        this.cachedRadialGradient = true;
        return this;
    }

    @NotNull
    public final TextureRectRenderer texture(@NotNull TextureSampler textureSampler) {
        Intrinsics.checkNotNullParameter(textureSampler, "sampler");
        this.advanced.texture(textureSampler);
        return this;
    }

    @NotNull
    public final TextureRectRenderer border(float f, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedBorderWidth = f;
        this.cachedBorderColor = color;
        return this;
    }

    public static /* synthetic */ void draw$default(
            TextureRectRenderer textureRectRenderer,
            float f,
            float f2,
            float f3,
            float f4,
            Color color,
            Vector4f vector4f,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            int n,
            Object object) {
        if ((n & 0x40) != 0) {
            f5 = 0.0f;
        }
        if ((n & 0x80) != 0) {
            f6 = 0.0f;
        }
        if ((n & 0x100) != 0) {
            f7 = 0.0f;
        }
        if ((n & 0x200) != 0) {
            f8 = 1.0f;
        }
        if ((n & 0x400) != 0) {
            f9 = 1.0f;
        }
        if ((n & 0x800) != 0) {
            f10 = 1.0f;
        }
        textureRectRenderer.draw(f, f2, f3, f4, color, vector4f, f5, f6, f7, f8, f9, f10);
    }

    @NotNull
    public final TextureRectRenderer priority(@NotNull ClientRenderPipeline clientRenderPipeline) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        this.advanced.priority(clientRenderPipeline);
        return this;
    }

    @NotNull
    public final TextureRectRenderer texture(int n) {
        this.advanced.texture(n);
        return this;
    }

    @NotNull
    public final TextureRectRenderer texture(@NotNull GlTextureHandle glTextureHandle) {
        Intrinsics.checkNotNullParameter(glTextureHandle, "glTex");
        this.advanced.texture(glTextureHandle);
        return this;
    }

    public final void drawPointer(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            @NotNull QuadColor quadColor,
            @NotNull Vector4f vector4f,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.advanced.drawPointerTexture(
                f, f2, f3, f4, f5, f6, quadColor, vector4f, f7, f8, f9, f10, f11);
    }

    public final void draw(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull QuadColor quadColor,
            @NotNull Vector4f vector4f,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        AdvancedRectRenderer advancedRectRenderer =
                this.advanced
                        .pixelated(this.cachedPixelGridSize)
                        .border(this.cachedBorderWidth, this.cachedBorderColor);
        if (this.cachedRadialGradient) {
            advancedRectRenderer.radialGradient();
        }
        advancedRectRenderer.drawTexture(
                f, f2, f3, f4, quadColor, f5, f10, f6, f7, f8, f9, vector4f);
        this.advanced.pixelated(0.0f);
        this.advanced.border(0.0f, TRANSPARENT);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
        this.cachedPixelGridSize = 0.0f;
        this.cachedRadialGradient = false;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull AdvancedRectRenderer advancedRectRenderer) {

        Intrinsics.checkNotNullParameter(advancedRectRenderer, "advanced");

        return null;
    }

    private TextureRectRenderer(
            ConstructorPrelude1 constructorPrelude,
            @NotNull AdvancedRectRenderer advancedRectRenderer) {
        super();
        this.advanced = advancedRectRenderer;
        this.cachedBorderColor = TRANSPARENT;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.cachedColor = new QuadColor(color);
        this.cachedRadius = new Vector4f();
    }

    static {
        Companion = new TextureRectRendererCompanion(null);
        TRANSPARENT = new Color(0, 0, 0, 0);
    }
}
