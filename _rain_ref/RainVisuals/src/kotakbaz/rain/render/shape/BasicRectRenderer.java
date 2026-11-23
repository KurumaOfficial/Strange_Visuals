package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.RectType;
import kotakbaz.rain.util.color.QuadColor;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class BasicRectRenderer {
    private float cachedBorderWidth;
    @NotNull private final AdvancedRectRenderer advanced;
    @NotNull private final QuadColor cachedColor;
    @NotNull public static final BasicRectRendererCompanion Companion;
    @NotNull private static final Color TRANSPARENT;
    @NotNull private final Vector4f cachedRadius;
    @NotNull private Color cachedBorderColor;

    @NotNull
    public final BasicRectRenderer type(@NotNull RectType rectType) {
        Intrinsics.checkNotNullParameter((Object) rectType, "type");
        this.advanced.type(rectType);
        return this;
    }

    @NotNull
    public final BasicRectRenderer borderWidth(float f) {
        this.cachedBorderWidth = f;
        return this;
    }

    @NotNull
    public final BasicRectRenderer priority(@NotNull ClientRenderPipeline clientRenderPipeline) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        this.advanced.priority(clientRenderPipeline);
        return this;
    }

    @NotNull
    public final BasicRectRenderer round(@NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(vector4f, "r");
        this.advanced.round(vector4f);
        this.cachedRadius.set(vector4f);
        return this;
    }

    @NotNull
    public final BasicRectRenderer round(float f) {
        this.advanced.round(f);
        this.cachedRadius.set(f, f, f, f);
        return this;
    }

    public final void draw(float f, float f2, float f3, float f4, float f5, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedColor.set(color);
        this.cachedRadius.set(f5, f5, f5, f5);
        this.advanced.type(RectType.BASIC);
        this.advanced.drawRect(
                f,
                f2,
                f3,
                f4,
                this.cachedColor,
                this.cachedRadius,
                this.cachedBorderWidth,
                this.cachedBorderColor);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
    }

    public BasicRectRenderer(@NotNull AdvancedRectRenderer advancedRectRenderer) {
        this(prepareConstructor1(advancedRectRenderer), advancedRectRenderer);
    }

    @NotNull
    public final BasicRectRenderer color(
            @NotNull Color color,
            @NotNull Color color2,
            @NotNull Color color3,
            @NotNull Color color4) {
        Intrinsics.checkNotNullParameter(color, "c1");
        Intrinsics.checkNotNullParameter(color2, "c2");
        Intrinsics.checkNotNullParameter(color3, "c3");
        Intrinsics.checkNotNullParameter(color4, "c4");
        this.advanced.color(color, color2, color3, color4);
        this.cachedColor.set(color, color2, color3, color4);
        return this;
    }

    @NotNull
    public final BasicRectRenderer color(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.advanced.color(color);
        this.cachedColor.set(color);
        return this;
    }

    @NotNull
    public final BasicRectRenderer border(float f, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedBorderWidth = f;
        this.cachedBorderColor = color;
        return this;
    }

    public final void draw(float f, float f2, float f3, float f4) {
        this.advanced.type(RectType.BASIC);
        this.advanced.drawRect(
                f,
                f2,
                f3,
                f4,
                this.cachedColor,
                this.cachedRadius,
                this.cachedBorderWidth,
                this.cachedBorderColor);
        this.cachedBorderWidth = 0.0f;
        this.cachedBorderColor = TRANSPARENT;
    }

    @NotNull
    public final BasicRectRenderer borderColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.cachedBorderColor = color;
        return this;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull AdvancedRectRenderer advancedRectRenderer) {

        Intrinsics.checkNotNullParameter(advancedRectRenderer, "advanced");

        return null;
    }

    private BasicRectRenderer(
            ConstructorPrelude1 constructorPrelude,
            @NotNull AdvancedRectRenderer advancedRectRenderer) {
        super();
        this.advanced = advancedRectRenderer;
        this.cachedRadius = new Vector4f();
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.cachedColor = new QuadColor(color);
        this.cachedBorderColor = TRANSPARENT;
    }

    static {
        Companion = new BasicRectRendererCompanion(null);
        TRANSPARENT = new Color(0, 0, 0, 0);
    }
}
