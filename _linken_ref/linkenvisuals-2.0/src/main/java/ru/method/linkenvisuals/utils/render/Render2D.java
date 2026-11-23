package ru.method.linkenvisuals.utils.render;

import lombok.experimental.UtilityClass;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.api.render.builders.Builder;
import ru.method.linkenvisuals.api.render.builders.impl.LiquidGlassNewBuilder;
import ru.method.linkenvisuals.api.render.msdf.MsdfFont;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltBlur;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltBorder;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltLiquidGlassNew;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltRectangle;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltRoundedOutline;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltText;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltTexture;
import ru.method.linkenvisuals.api.render.builders.states.QuadColorState;
import ru.method.linkenvisuals.api.render.builders.states.QuadRadiusState;
import ru.method.linkenvisuals.api.render.builders.states.SizeState;
import ru.method.linkenvisuals.screen.clickgui.ClickGui;
import ru.method.linkenvisuals.utils.Wrapper;
import ru.method.linkenvisuals.utils.render.fonts.Instance;
import ru.method.linkenvisuals.utils.render.ClickGuiRenderContext;
import ru.method.linkenvisuals.utils.render.LiquidGlassReflectionCache.ReflectionSource;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import net.minecraft.util.math.RotationAxis;

@UtilityClass
public class Render2D implements Wrapper {

    public static final float DEFAULT_CORNER_RADIUS = 20.0f;
    private static final float DISTORT_REFERENCE_SIZE = 220.0f;
    private static final float LIQUID_SIZE_QUANTUM = 2.0f;
    private static final int RECTANGLE_CACHE_CAPACITY = 512;
    private static final int BORDER_CACHE_CAPACITY = 256;
    private static final int ROUNDED_OUTLINE_CACHE_CAPACITY = 128;
    private static final int BLUR_CACHE_CAPACITY = 128;
    private static final int TEXTURE_CACHE_CAPACITY = 512;
    private static final int LIQUID_CACHE_CAPACITY = 256;
    private static final int TEXT_CACHE_CAPACITY = 768;

    private static final Map<RectangleKey, BuiltRectangle> RECTANGLE_CACHE = createLruCache(RECTANGLE_CACHE_CAPACITY);
    private static final Map<BorderKey, BuiltBorder> BORDER_CACHE = createLruCache(BORDER_CACHE_CAPACITY);
    private static final Map<RoundedOutlineKey, BuiltRoundedOutline> ROUNDED_OUTLINE_CACHE = createLruCache(ROUNDED_OUTLINE_CACHE_CAPACITY);
    private static final Map<BlurKey, BuiltBlur> BLUR_CACHE = createLruCache(BLUR_CACHE_CAPACITY);
    private static final Map<TextureKey, BuiltTexture> TEXTURE_CACHE = createLruCache(TEXTURE_CACHE_CAPACITY);
    private static final Map<LiquidKey, BuiltLiquidGlassNew> LIQUID_CACHE = createLruCache(LIQUID_CACHE_CAPACITY);
    private static final Map<TextKey, BuiltText> TEXT_CACHE = createLruCache(TEXT_CACHE_CAPACITY);

    public void drawRoundedRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0) return;
        radius = clampSimpleRadius(radius, width, height);
        float finalRadius = radius;
        int argb = drawColor.getRGB();
        if (RoundedStrokeBatch.submit(stack.peek().getPositionMatrix(), x, y, width, height, finalRadius, argb)) return;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                finalRadius, finalRadius, finalRadius, finalRadius, 1.0f, argb, argb, argb, argb);
    }

    public void drawCircle(MatrixStack stack, float centerX, float centerY, float radius, Color color) {
        drawCircle(stack, centerX, centerY, radius, 48, color);
    }

    /** Кольцо (контур окружности) сплошной лентой — чистое, без «бисера» из отрезков. */
    public void drawRing(MatrixStack stack, float centerX, float centerY, float radius, float thickness, Color color) {
        color = withClickGuiFade(color);
        if (radius <= 0f || thickness <= 0f || color == null || color.getAlpha() <= 0) return;
        int segments = 72;
        float inner = Math.max(0.05f, radius - thickness * 0.5f);
        float outer = radius + thickness * 0.5f;
        int argb = color.getRGB();

        Matrix4f matrix = stack.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        for (int i = 0; i <= segments; i++) {
            double angle = (Math.PI * 2.0) * i / segments;
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            builder.vertex(matrix, centerX + cos * outer, centerY + sin * outer, 0f).color(argb);
            builder.vertex(matrix, centerX + cos * inner, centerY + sin * inner, 0f).color(argb);
        }
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void drawCircle(MatrixStack stack, float centerX, float centerY, float radius, int segments, Color color) {
        color = withClickGuiFade(color);
        if (radius <= 0f || segments < 3 || color == null || color.getAlpha() <= 0) return;

        Matrix4f matrix = stack.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);

        builder.vertex(matrix, centerX, centerY, 0f).color(color.getRGB());
        for (int i = 0; i <= segments; i++) {
            double angle = (Math.PI * 2.0) * i / segments;
            float x = centerX + (float) (Math.cos(angle) * radius);
            float y = centerY + (float) (Math.sin(angle) * radius);
            builder.vertex(matrix, x, y, 0f).color(color.getRGB());
        }

        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    /**
     * Точечный паттерн области ОДНИМ draw call'ом (квад 2×2 на точку — при низкой альфе неотличим
     * от круга r=1). Замена циклу drawCircle: тот делал свой TRIANGLE_FAN + смену стейта на КАЖДУЮ точку.
     */
    public void drawDotGrid(MatrixStack stack, float x, float y, float width, float height, float step, float inset, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0 || step <= 0f) return;
        if (width <= inset || height <= inset) return; // ни одной точки — пустой BufferBuilder нельзя end()'ить

        Matrix4f matrix = stack.peek().getPositionMatrix();
        int argb = drawColor.getRGB();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        for (float dy = y + inset; dy < y + height; dy += step)
            for (float dx = x + inset; dx < x + width; dx += step) {
                builder.vertex(matrix, dx - 1f, dy - 1f, 0f).color(argb);
                builder.vertex(matrix, dx - 1f, dy + 1f, 0f).color(argb);
                builder.vertex(matrix, dx + 1f, dy + 1f, 0f).color(argb);
                builder.vertex(matrix, dx + 1f, dy - 1f, 0f).color(argb);
            }
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    /**
     * Диагональная штриховка -45° по прямоугольнику ОДНИМ draw call'ом; каждая линия клампится
     * к границам (без scissor). Замена циклу drawLine (draw call на линию).
     */
    public void drawHatch(MatrixStack stack, float x, float y, float width, float height, float step, float thickness, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0 || step <= 0f || thickness <= 0f) return;
        if (width <= 0f || height <= 0f || step >= width + height) return;

        Matrix4f matrix = stack.peek().getPositionMatrix();
        int argb = drawColor.getRGB();
        float half = thickness / 2f;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        for (float d = step; d < width + height; d += step) {
            float x1 = x + Math.min(d, width),  y1 = y + Math.max(0f, d - width);
            float x2 = x + Math.max(0f, d - height), y2 = y + Math.min(d, height);
            float dx = x2 - x1, dy = y2 - y1;
            float len = (float) Math.hypot(dx, dy);
            if (len <= 0.001f) continue;
            float nx = -dy / len * half, ny = dx / len * half;
            builder.vertex(matrix, x1 + nx, y1 + ny, 0f).color(argb);
            builder.vertex(matrix, x1 - nx, y1 - ny, 0f).color(argb);
            builder.vertex(matrix, x2 - nx, y2 - ny, 0f).color(argb);
            builder.vertex(matrix, x2 + nx, y2 + ny, 0f).color(argb);
        }
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void drawRoundedHorizontalGradient(MatrixStack stack, float x, float y, float width, float height, float radius, Color colorLeft, Color colorRight) {
        if (width <= 0f || height <= 0f) return;
        radius = clampSimpleRadius(radius, width, height);
        float finalRadius = radius;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                finalRadius, finalRadius, finalRadius, finalRadius, 1.0f,
                colorLeft.getRGB(), colorLeft.getRGB(), colorRight.getRGB(), colorRight.getRGB());
    }

    public void drawRoundedVerticalGradient(MatrixStack stack, float x, float y, float width, float height, float radius, Color colorTop, Color colorBottom) {
        if (width <= 0f || height <= 0f) return;
        radius = clampSimpleRadius(radius, width, height);
        float finalRadius = radius;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                finalRadius, finalRadius, finalRadius, finalRadius, 1.0f,
                colorTop.getRGB(), colorBottom.getRGB(), colorBottom.getRGB(), colorTop.getRGB());
    }

    public void drawBlurredRect(MatrixStack stack, float x, float y, float width, float height, float radius, float blurRadius, Color color) {
        drawBlurredRect(stack, x, y, width, height, radius, blurRadius, color, ColorUtils.isBlurEnabled());
    }

    /** {@code forceBlur=true} — размывает даже при выключенном тумблере блюра (для фона мира за GUI). */
    public void drawBlurredRect(MatrixStack stack, float x, float y, float width, float height, float radius, float blurRadius, Color color, boolean forceBlur) {
        radius = clampSimpleRadius(radius, width, height);
        if (!forceBlur) {
            // Fallback без блюра сохраняет альфу тинта: solidColor(alpha=255) превращал полупрозрачные
            // панели (rgba ~0.5-0.9, тёмная база) в сплошные непрозрачные «чёрные» блоки.
            drawRoundedRect(stack, x, y, width, height, radius, color);
            return;
        }
        float finalRadius = radius;
        BuiltBlur built = getOrCreateBlur(
                new BlurKey(width, height, finalRadius, finalRadius, finalRadius, finalRadius, color.getRGB(), color.getRGB(), color.getRGB(), color.getRGB(), 1.0f, blurRadius),
                () -> Builder.blur()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(finalRadius))
                        .blurRadius(blurRadius)
                        .color(new QuadColorState(color))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawBorder(MatrixStack stack, float x, float y, float width, float height, float radius, float internalSmoothness, float externalSmoothness, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0) return;
        radius = clampSimpleRadius(radius, width, height);
        float finalRadius = radius;
        BuiltBorder built = getOrCreateBorder(
                new BorderKey(width, height, finalRadius, finalRadius, finalRadius, finalRadius, drawColor.getRGB(), drawColor.getRGB(), drawColor.getRGB(), drawColor.getRGB(), 1.0f, internalSmoothness, externalSmoothness),
                () -> Builder.border()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(finalRadius))
                        .smoothness(internalSmoothness, externalSmoothness)
                        .color(new QuadColorState(drawColor))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    /** DrainWalk-style SDF ring ({@code rounded_outline.fsh}) — never a solid fill. */
    public void drawDrainwalkOutline(
            MatrixStack stack,
            float x,
            float y,
            float width,
            float height,
            float radius,
            float thickness,
            Color color
    ) {
        drawDrainwalkOutline(
                stack,
                x,
                y,
                width,
                height,
                radius,
                thickness,
                StencilOutline.SMOOTH_MIN,
                StencilOutline.SMOOTH_MAX,
                color
        );
    }

    public void drawDrainwalkOutline(
            MatrixStack stack,
            float x,
            float y,
            float width,
            float height,
            float radius,
            float thickness,
            float smoothMin,
            float smoothMax,
            Color color
    ) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0 || width <= 0f || height <= 0f) {
            return;
        }
        radius = clampSimpleRadius(radius, width, height);
        float finalRadius = radius;
        BuiltRoundedOutline built = getOrCreateRoundedOutline(
                new RoundedOutlineKey(
                        width,
                        height,
                        finalRadius,
                        finalRadius,
                        finalRadius,
                        finalRadius,
                        drawColor.getRGB(),
                        drawColor.getRGB(),
                        drawColor.getRGB(),
                        drawColor.getRGB(),
                        thickness,
                        smoothMin,
                        smoothMax
                ),
                () -> Builder.roundedOutline()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(finalRadius))
                        .thickness(thickness)
                        .smoothness(smoothMin, smoothMax)
                        .color(new QuadColorState(drawColor))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawHorizontalGradient(MatrixStack stack, float x, float y, float x2, float y2, Color colorLeft, Color colorRight) {
        float width = x2 - x;
        float height = y2 - y;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                0f, 0f, 0f, 0f, 1.0f,
                colorLeft.getRGB(), colorLeft.getRGB(), colorRight.getRGB(), colorRight.getRGB());
    }

    public void drawVerticalGradient(MatrixStack stack, float x, float y, float x2, float y2, Color colorTop, Color colorBottom) {
        float width = x2 - x;
        float height = y2 - y;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                0f, 0f, 0f, 0f, 1.0f,
                colorTop.getRGB(), colorBottom.getRGB(), colorBottom.getRGB(), colorTop.getRGB());
    }

    public void drawStyledRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, int blurAlpha) {

        drawStyledRect(stack, x, y, width, height, radius, color, blurAlpha, null);

    }

    public void drawStyledRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, int blurAlpha, Consumer<LiquidGlassNewBuilder> customizer) {

        if (!ColorUtils.isLiquidGlassShaderActive()) {
            if (width <= 0f || height <= 0f) return;
            drawRoundedRect(stack, x, y, width, height, radius, solidColor(color));
            return;
        }

        if (width <= 2f || height <= 2f) {

            Color fallback = ColorUtils.getGlassColor(clampChannel(color.getAlpha()));

            drawRoundedRect(stack, x, y, width, height, radius, fallback);

            return;

        }

        float accent = clampFloat(color.getAlpha() / 255.0f, 0.0f, 1.0f);

        float scale = Math.max(width, height);

        int mainBlurAlpha = clampChannel((int) Math.round(50 + accent * 80 + blurAlpha * 0.3f));

        int fillAlpha = clampChannel((int) Math.round(80 + accent * 120 + blurAlpha * 0.25f));

        Color glassBase = ColorUtils.getGlassBase();

        Color blurColor = ColorUtils.alpha(ColorUtils.mix(glassBase, Color.WHITE, 0.45f), mainBlurAlpha);

        Color glassTint = ColorUtils.getGlassColor(fillAlpha);

        Color fresnelColor = ColorUtils.getGlassHighlightColor();

        Color outlineColor = ColorUtils.getGlassOutlineColor();

        float blurRadius = clampFloat(scale * 0.18f, 24f, 44f);

        if (ColorUtils.isBlurEnabled()) {
            drawBlurredRect(

                    stack,

                    x + 0.2f,

                    y + 0.2f,

                    width - 0.4f,

                    height - 0.4f,

                    Math.max(0f, radius - 0.2f),

                    blurRadius,

                    blurColor

            );
        }

        if (!ColorUtils.isLiquidGlassShaderActive()) {
            return;
        }

        float smoothness = clampFloat(1.15f + radius * 0.035f, 0.95f, 2.2f);

        float cornerSmoothness = clampFloat(2.35f + radius * 0.06f, 2.05f, 3.05f);

        float fresnelMix = 0.88f;

        float fresnelAlpha = 0.94f;

        float baseAlpha = 0.22f;

        float outlineAlpha = 0.57f;

        float outlineWidth = 0.68f;

        float outlineFeather = 0.24f;

        float distortStrength = clampFloat(0.0036f + accent * 0.0004f, 0.0034f, 0.0044f);

        drawLiquidGlassRect(stack, x, y, width, height, radius, glassTint, builder -> {
            builder.smoothness(smoothness);
            builder.cornerSmoothness(cornerSmoothness);
            builder.globalAlpha(0.96f);
            builder.baseAlpha(baseAlpha);
            builder.fresnelAlpha(fresnelAlpha);
            builder.fresnelMix(fresnelMix);
            builder.distortStrength(distortStrength);
            builder.fresnelPower(2.7f);
            builder.fresnelInvert(true);
            builder.fresnelColor(fresnelColor);
            if (customizer != null) {
                customizer.accept(builder);
            }
        });

        int outlineAlphaChannel = clampChannel((int) Math.round(outlineAlpha * 255f));
        if (outlineAlphaChannel > 0) {
            Color outlineTint = new Color(
                    outlineColor.getRed(),
                    outlineColor.getGreen(),
                    outlineColor.getBlue(),
                    outlineAlphaChannel
            );
            float borderInflate = Math.max(0.0f, outlineWidth * 0.5f);
            drawBorder(
                    stack,
                    x - borderInflate,
                    y - borderInflate,
                    width + borderInflate * 2.0f,
                    height + borderInflate * 2.0f,
                    radius + outlineWidth,
                    smoothness,
                    smoothness + outlineFeather,
                    outlineTint
            );
        }

    }

    public void drawLiquidGlassRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        drawLiquidGlassRectOther(stack, x, y, width, height, radius, color, null);
    }

    public void drawLiquidGlassRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, Consumer<LiquidGlassNewBuilder> customizer) {
        drawLiquidGlassRectOther(stack, x, y, width, height, radius, color, customizer);
    }

    public void drawLiquidGlassRectOther(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        drawLiquidGlassRectOther(stack, x, y, width, height, radius, color, null);
    }

    public void drawLiquidGlassRectOther(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, Consumer<LiquidGlassNewBuilder> customizer) {
        drawLiquidGlassRectInternal(stack, x, y, width, height, radius, color, ReflectionSource.GAMEPLAY, customizer);
    }

    public void drawLiquidGlassRectMainMenu(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        drawLiquidGlassRectMainMenu(stack, x, y, width, height, radius, color, null);
    }

    public void drawLiquidGlassRectMainMenu(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, Consumer<LiquidGlassNewBuilder> customizer) {
        drawLiquidGlassRectInternal(stack, x, y, width, height, radius, color, ReflectionSource.MAIN_MENU, customizer);
    }

    public void drawLiquidGlassRectNew(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        drawLiquidGlassRectNew(stack, x, y, width, height, radius, color, null);
    }

    public void drawLiquidGlassRectNew(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, Consumer<LiquidGlassNewBuilder> customizer) {
        drawLiquidGlassRectOther(stack, x, y, width, height, radius, color, customizer);
    }

    private void drawLiquidGlassRectInternal(MatrixStack stack, float x, float y, float width, float height, float radius, Color color, ReflectionSource source, Consumer<LiquidGlassNewBuilder> customizer) {
        if (!ColorUtils.isLiquidGlassShaderActive()) {
            if (width <= 0f || height <= 0f) return;
            drawRoundedRect(stack, x, y, width, height, radius, solidColor(color));
            return;
        }
        float cacheWidth = quantizeLiquidDimension(width);
        float cacheHeight = quantizeLiquidDimension(height);
        QuadRadiusState quadRadius = clampRadius(new QuadRadiusState(radius), cacheWidth, cacheHeight);
        float blurRadius = computeBlurRadius(cacheWidth, cacheHeight);
        if (customizer == null) {
            getOrCreateLiquid(
                    new LiquidKey(cacheWidth, cacheHeight, quadRadius.radius1(), quadRadius.radius2(), quadRadius.radius3(), quadRadius.radius4(),
                            color.getRGB(), color.getRGB(), color.getRGB(), color.getRGB(), 1.0f, 2.0f, 1.0f, 2.0f,
                            Color.WHITE.getRGB(), 0.8f, 0.2f, false, 1.0f, 0.03f, blurRadius, source.ordinal()),
                    () -> Builder.liquidGlassNew()
                            .size(new SizeState(cacheWidth, cacheHeight))
                            .radius(quadRadius)
                            .color(new QuadColorState(color))
                            .blurRadius(blurRadius)
                            .reflectionSource(source)
                            .build()
            ).render(stack.peek().getPositionMatrix(), x, y);
            return;
        }

        LiquidGlassNewBuilder builder = Builder.liquidGlassNew()
                .size(new SizeState(width, height))
                .radius(quadRadius)
                .color(new QuadColorState(color))
                .blurRadius(blurRadius)
                .reflectionSource(source);
        customizer.accept(builder);
        builder.build().render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawLiquidRect(
            MatrixStack matrices,
            float x, float y, float width, float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower, float fresnelAlpha,
            float baseAlpha, boolean fresnelInvert,
            float fresnelMix, float distortStrength
    ) {
        Objects.requireNonNull(matrices, "matrices");
        Objects.requireNonNull(borderRadius, "borderRadius");
        Objects.requireNonNull(color, "color");

        if (!ColorUtils.isLiquidGlassShaderActive()) {
            float maxRadius = Math.max(0.0f, Math.min(width, height) * 0.5f);
            float topLeft = clampFloat(borderRadius.topLeftRadius(), 0.0f, maxRadius);
            float bottomLeft = clampFloat(borderRadius.bottomLeftRadius(), 0.0f, maxRadius);
            float bottomRight = clampFloat(borderRadius.bottomRightRadius(), 0.0f, maxRadius);
            float topRight = clampFloat(borderRadius.topRightRadius(), 0.0f, maxRadius);
            drawRect(
                    matrices,
                    x,
                    y,
                    width,
                    height,
                    topLeft,
                    bottomLeft,
                    bottomRight,
                    topRight,
                    solidColor(color)
            );
            return;
        }

        drawLiquidRectAtExactSize(
                matrices,
                x,
                y,
                quantizeLiquidDimension(width),
                quantizeLiquidDimension(height),
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength
        );
    }

    private static final float PRESET_SIZE_EPSILON = 0.35f;
    private static final float LIQUID_PRESET_MIN_SCALE = 0.05f;

    /**
     * Draws liquid glass using fixed preset dimensions for the GPU cache, scaling to the visual size when needed.
     */
    public void drawLiquidRectPreset(
            MatrixStack matrices,
            float x,
            float y,
            float visualWidth,
            float visualHeight,
            float presetWidth,
            float presetHeight,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        Objects.requireNonNull(matrices, "matrices");
        Objects.requireNonNull(borderRadius, "borderRadius");
        Objects.requireNonNull(color, "color");

        if (visualWidth <= 0f || visualHeight <= 0f || presetWidth <= 0f || presetHeight <= 0f) {
            return;
        }

        if (!ColorUtils.isLiquidGlassShaderActive()) {
            float maxRadius = Math.max(0.0f, Math.min(visualWidth, visualHeight) * 0.5f);
            float topLeft = clampFloat(borderRadius.topLeftRadius(), 0.0f, maxRadius);
            float bottomLeft = clampFloat(borderRadius.bottomLeftRadius(), 0.0f, maxRadius);
            float bottomRight = clampFloat(borderRadius.bottomRightRadius(), 0.0f, maxRadius);
            float topRight = clampFloat(borderRadius.topRightRadius(), 0.0f, maxRadius);
            drawRect(
                    matrices,
                    x,
                    y,
                    visualWidth,
                    visualHeight,
                    topLeft,
                    bottomLeft,
                    bottomRight,
                    topRight,
                    solidColor(color)
            );
            return;
        }

        float scaleX = visualWidth / presetWidth;
        float scaleY = visualHeight / presetHeight;
        boolean matchesPreset = Math.abs(scaleX - 1f) <= PRESET_SIZE_EPSILON
                && Math.abs(scaleY - 1f) <= PRESET_SIZE_EPSILON;

        if (matchesPreset) {
            drawLiquidRectAtExactSize(
                    matrices,
                    x,
                    y,
                    presetWidth,
                    presetHeight,
                    borderRadius,
                    color,
                    cornerSmoothness,
                    fresnelPower,
                    fresnelAlpha,
                    baseAlpha,
                    fresnelInvert,
                    fresnelMix,
                    distortStrength
            );
            return;
        }

        if (scaleX < LIQUID_PRESET_MIN_SCALE || scaleY < LIQUID_PRESET_MIN_SCALE) {
            drawLiquidRectAtExactSize(
                    matrices,
                    x,
                    y,
                    presetWidth,
                    presetHeight,
                    borderRadius,
                    color,
                    cornerSmoothness,
                    fresnelPower,
                    fresnelAlpha,
                    baseAlpha,
                    fresnelInvert,
                    fresnelMix,
                    distortStrength
            );
            return;
        }

        matrices.push();
        matrices.translate(x, y, 0f);
        matrices.scale(scaleX, scaleY, 1f);
        drawLiquidRectAtExactSize(
                matrices,
                0f,
                0f,
                presetWidth,
                presetHeight,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength,
                x,
                y,
                visualWidth,
                visualHeight
        );
        matrices.pop();
    }

    // HUD-режим ликвид-стекла: элементы HUD (скорборд и др.) НЕ должны затухать/менять источник отражения
    // при открытом ClickGUI — иначе кастом-скорборд становился прозрачнее под открытым Panel GUI и «дёргался»
    // при закрытии (ловил fade-множитель и CLICK_GUI-фон анимации ClickGui). В HUD-режиме — всегда GAMEPLAY + alpha 1.
    // Не ThreadLocal: set/get только на render-потоке, ThreadLocal.get() дёргался на каждый liquid-квад.
    private static volatile boolean LIQUID_HUD_MODE = false;

    public static boolean isLiquidHudMode() {
        return LIQUID_HUD_MODE;
    }

    public void drawLiquidRectHud(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        boolean prev = isLiquidHudMode();
        LIQUID_HUD_MODE = true;
        try {
            drawLiquidRectPreset(
                    matrices,
                    x,
                    y,
                    width,
                    height,
                    LiquidPanelPresets.snapWidth(width),
                    LiquidPanelPresets.snapHeight(height),
                    borderRadius,
                    color,
                    cornerSmoothness,
                    fresnelPower,
                    fresnelAlpha,
                    baseAlpha,
                    fresnelInvert,
                    fresnelMix,
                    distortStrength
            );
        } finally {
            LIQUID_HUD_MODE = prev;
        }
    }

    public void drawLiquidRectClickGuiPanel(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float panelHeight,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        if (panelHeight <= LiquidPanelPresets.CLICKGUI_PANEL_HEADER + 6f) {
            drawLiquidRectPreset(
                    matrices,
                    x,
                    y,
                    width,
                    panelHeight,
                    LiquidPanelPresets.CLICKGUI_PANEL_WIDTH,
                    LiquidPanelPresets.CLICKGUI_PANEL_HEADER,
                    borderRadius,
                    color,
                    cornerSmoothness,
                    fresnelPower,
                    fresnelAlpha,
                    baseAlpha,
                    fresnelInvert,
                    fresnelMix,
                    distortStrength
            );
        } else {
            drawLiquidRectPreset(
                    matrices,
                    x,
                    y,
                    width,
                    panelHeight,
                    LiquidPanelPresets.CLICKGUI_PANEL_WIDTH,
                    LiquidPanelPresets.CLICKGUI_PANEL_OPEN,
                    borderRadius,
                    color,
                    cornerSmoothness,
                    fresnelPower,
                    fresnelAlpha,
                    baseAlpha,
                    fresnelInvert,
                    fresnelMix,
                    distortStrength
            );
        }
    }

    public void drawLiquidRectClickGuiSearch(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        drawLiquidRectPreset(
                matrices,
                x,
                y,
                width,
                height,
                LiquidPanelPresets.CLICKGUI_SEARCH_WIDTH,
                LiquidPanelPresets.CLICKGUI_SEARCH_HEIGHT,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength
        );
    }

    public void drawLiquidRectClickGuiSettings(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        drawLiquidRectPreset(
                matrices,
                x,
                y,
                width,
                height,
                LiquidPanelPresets.CLICKGUI_SETTINGS_WIDTH,
                LiquidPanelPresets.CLICKGUI_SETTINGS_HEIGHT,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength
        );
    }

    public void drawLiquidRectClickGuiChip(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        drawLiquidRectPreset(
                matrices,
                x,
                y,
                width,
                height,
                LiquidPanelPresets.CLICKGUI_CHIP_WIDTH,
                LiquidPanelPresets.CLICKGUI_CHIP_HEIGHT,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength
        );
    }

    public void drawLiquidRectClickGuiColorPicker(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        drawLiquidRectPreset(
                matrices,
                x,
                y,
                width,
                height,
                LiquidPanelPresets.CLICKGUI_COLOR_PICKER_WIDTH,
                LiquidPanelPresets.CLICKGUI_COLOR_PICKER_HEIGHT,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength
        );
    }

    public void beginClickGuiLiquidBatch() {
        BuiltLiquidGlassNew.beginBatch();
    }

    public void flushClickGuiLiquidBatch() {
        BuiltLiquidGlassNew.flushBatch();
    }

    private void drawLiquidRectAtExactSize(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength
    ) {
        drawLiquidRectAtExactSize(
                matrices,
                x,
                y,
                width,
                height,
                borderRadius,
                color,
                cornerSmoothness,
                fresnelPower,
                fresnelAlpha,
                baseAlpha,
                fresnelInvert,
                fresnelMix,
                distortStrength,
                x,
                y,
                width,
                height
        );
    }

    private void drawLiquidRectAtExactSize(
            MatrixStack matrices,
            float x,
            float y,
            float width,
            float height,
            BorderRadius borderRadius,
            ColorRGBA color,
            float cornerSmoothness,
            float fresnelPower,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength,
            float uvX,
            float uvY,
            float uvWidth,
            float uvHeight
    ) {
        Color awtColor = color.toAwtColor();
        QuadColorState quadColor = new QuadColorState(awtColor);
        QuadRadiusState quadRadius = clampRadius(
                new QuadRadiusState(
                        borderRadius.topLeftRadius(),
                        borderRadius.topRightRadius(),
                        borderRadius.bottomRightRadius(),
                        borderRadius.bottomLeftRadius()
                ),
                width,
                height
        );

        float adjustedDistort = adjustDistortStrength(distortStrength, width, height);
        float blurRadius = computeBlurRadius(width, height);
        boolean hudMode = isLiquidHudMode();
        ReflectionSource reflectionSource = (!hudMode && ClickGuiRenderContext.isClickGuiOpen())
                ? ReflectionSource.CLICK_GUI
                : ReflectionSource.GAMEPLAY;
        float globalAlpha = (!hudMode && ClickGuiRenderContext.isClickGuiOpen())
                ? ClickGuiRenderContext.getFadeMultiplier()
                : 1.0f;
        getOrCreateLiquid(
                new LiquidKey(width, height, quadRadius.radius1(), quadRadius.radius2(), quadRadius.radius3(), quadRadius.radius4(),
                        awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), 1.0f, cornerSmoothness, globalAlpha,
                        fresnelPower, Color.WHITE.getRGB(), fresnelAlpha, baseAlpha, fresnelInvert, fresnelMix, adjustedDistort,
                        blurRadius, reflectionSource.ordinal()),
                () -> Builder.liquidGlassNew()
                        .size(new SizeState(width, height))
                        .radius(quadRadius)
                        .color(quadColor)
                        .smoothness(1.0f)
                        .cornerSmoothness(cornerSmoothness)
                        .globalAlpha(globalAlpha)
                        .baseAlpha(baseAlpha)
                        .fresnelAlpha(fresnelAlpha)
                        .fresnelMix(fresnelMix)
                        .fresnelPower(fresnelPower)
                        .fresnelInvert(fresnelInvert)
                        .distortStrength(adjustedDistort)
                        .blurRadius(blurRadius)
                        .reflectionSource(reflectionSource)
                        .build()
        ).render(matrices.peek().getPositionMatrix(), x, y, 0f, uvX, uvY, uvWidth, uvHeight);
    }

    public void drawFont(MatrixStack stack, Instance instance, String text, float x, float y, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (instance == null || text == null || text.isEmpty() || drawColor == null || drawColor.getAlpha() <= 0) return;
        text = stripObfuscatedFormatting(text);
        // Пустую строку не рисуем. Дорогой промер ширины ради guard'а не нужен:
        // краш от отсутствующих глифов уже ловится try/catch вокруг built.render() ниже.
        if (text.isEmpty()) return;
        final String cachedText = text;
        BuiltText built = getOrCreateText(
                new TextKey(instance.font(), instance.size(), cachedText, drawColor.getRGB(), 0.05f),
                () -> Builder.text()
                        .size(instance.size())
                        .font(instance.font())
                        .text(cachedText)
                        .thickness(0.05f)
                        .color(drawColor)
                        .build()
        );
        try {
            built.render(stack.peek().getPositionMatrix(), x, y);
        } catch (Throwable ignored) {
            // Safeguard against fonts failing to build geometry (e.g., missing glyphs)
        }
    }

    public void drawFontRaw(MatrixStack stack, Instance instance, String text, float x, float y, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (instance == null || text == null || text.isEmpty() || drawColor == null || drawColor.getAlpha() <= 0) return;
        if (instance.getWidth(text) <= 0f) return;
        BuiltText built = Builder.text()
                .size(instance.size())
                .font(instance.font())
                .text(text)
                .thickness(0.05f)
                .color(drawColor)
                .build();
        try {
            built.render(stack.peek().getPositionMatrix(), x, y);
        } catch (Throwable ignored) {
            // Raw text fields must keep formatting markers visible.
        }
    }

    public void drawFont(MatrixStack stack, Instance instance, String text, float x, float y, ColorRGBA color) {
        if (color == null) return;
        drawFont(stack, instance, text, x, y, color.toAwtColor());
    }

    public void drawFontGlow(MatrixStack stack, Instance instance, String text, float x, float y, Color color, Color glowColor, float glowRadius) {
        if (instance == null || text == null || text.isEmpty() || color.getAlpha() <= 0) return;
        text = stripObfuscatedFormatting(text);
        if (text.isEmpty()) return;
        if (instance.getWidth(text) <= 0f) return;
        BuiltText built = Builder.text()
                .size(instance.size())
                .font(instance.font())
                .text(text)
                .thickness(0.05f)
                .color(color)
                .glow(glowColor, glowRadius)
                .build();
        try {
            built.render(stack.peek().getPositionMatrix(), x, y);
        } catch (Throwable ignored) {
            // Safeguard against fonts failing to build geometry (e.g., missing glyphs)
        }
    }

    public void drawFontGradient(MatrixStack stack, Instance instance, String text, float x, float y, Color color, Color startColor, Color endColor, float angleRadians) {
        if (instance == null || text == null || text.isEmpty() || color.getAlpha() <= 0) return;
        text = stripObfuscatedFormatting(text);
        if (text.isEmpty()) return;
        if (instance.getWidth(text) <= 0f) return;
        BuiltText built = Builder.text()
                .size(instance.size())
                .font(instance.font())
                .text(text)
                .thickness(0.05f)
                .color(color)
                .gradient(startColor, endColor, angleRadians)
                .build();
        try {
            built.render(stack.peek().getPositionMatrix(), x, y);
        } catch (Throwable ignored) {
            // Safeguard against fonts failing to build geometry (e.g., missing glyphs)
        }
    }

    public void drawRect(MatrixStack stack, float x, float y, float width, float height, float radius, ColorRGBA color) {
        if (color == null) return;
        drawRoundedRect(stack, x, y, width, height, radius, color.toAwtColor());
    }

    public void drawRect(MatrixStack stack, float x, float y, float width, float height,
                         float radiusTopLeft, float radiusBottomLeft,
                         float radiusBottomRight, float radiusTopRight,
                         ColorRGBA color) {
        if (color == null || width <= 0f || height <= 0f) return;
        QuadRadiusState quadRadius = clampRadius(
                new QuadRadiusState(radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft),
                width,
                height
        );
        Color awtColor = color.toAwtColor();
        int argb = awtColor.getRGB();
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                quadRadius.radius1(), quadRadius.radius2(), quadRadius.radius3(), quadRadius.radius4(), 1.0f,
                argb, argb, argb, argb);
    }

    public void drawRect(MatrixStack stack, float x, float y, float width, float height, float radius,
                         ColorRGBA color1, ColorRGBA color2, ColorRGBA color3, ColorRGBA color4) {
        if (color1 == null || color2 == null || color3 == null || color4 == null || width <= 0f || height <= 0f) return;
        BuiltRectangle.renderDirect(stack.peek().getPositionMatrix(), x, y, 0f, width, height,
                radius, radius, radius, radius, 1.0f,
                color1.toAwtColor().getRGB(), color2.toAwtColor().getRGB(), color3.toAwtColor().getRGB(), color4.toAwtColor().getRGB());
    }

    public void drawBlur(MatrixStack stack, float x, float y, float width, float height, float radius, float blurRadius, ColorRGBA color) {
        if (color == null) return;
        drawBlurredRect(stack, x, y, width, height, radius, blurRadius, color.toAwtColor());
    }

    public void drawBorder(MatrixStack stack, float x, float y, float width, float height, float radius, float thickness, ColorRGBA color) {
        if (color == null || width <= 0f || height <= 0f) return;
        ColorRGBA drawColor = withClickGuiFade(color);
        if (drawColor.getA() <= 0) return;
        Color awtColor = drawColor.toAwtColor();
        BuiltBorder built = getOrCreateBorder(
                new BorderKey(width, height, radius, radius, radius, radius,
                        awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), thickness, 0.4f, 0.4f),
                () -> Builder.border()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(radius))
                        .thickness(thickness)
                        .smoothness(0.4f, 0.4f)
                        .color(new QuadColorState(awtColor))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawLine(MatrixStack stack, float x1, float y1, float x2, float y2, float thickness, ColorRGBA color) {
        drawGlowingLine(stack, x1, y1, x2, y2, thickness, color, null, 0.0f);
    }

    public void drawGlowingLine(MatrixStack stack, float x1, float y1, float x2, float y2, float thickness,
                                ColorRGBA color, ColorRGBA glowColor, float glowRadius) {
        if (stack == null || color == null) return;
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.hypot(dx, dy);
        if (length <= 0.001f) return;

        stack.push();
        stack.translate(x1, y1, 0.0f);
        stack.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.atan2(dy, dx)));

        float halfThickness = thickness / 2.0f;
        float yOffset = -halfThickness;

        if (glowColor != null && glowRadius > 0.0f) {
            drawBlur(stack, 0.0f, yOffset, length, thickness, halfThickness, glowRadius, glowColor);
        }

        drawRect(stack, 0.0f, yOffset, length, thickness, halfThickness, color);
        stack.pop();
    }

    public void drawTexture(MatrixStack stack, float x, float y, float width, float height, float radius, Identifier texture, Color color) {
        drawTexture(stack, x, y, width, height, radius, mc.getTextureManager().getTexture(texture), color);
    }

    public void drawTexture(MatrixStack stack, float x, float y, float width, float height, float radius, AbstractTexture texture, Color color) {
        Color drawColor = withClickGuiFade(color);
        if (drawColor == null || drawColor.getAlpha() <= 0) return;
        if (texture instanceof NativeImageBackedTexture) {
            texture.setFilter(true, false);
        }
        int textureId = texture.getGlId();
        BuiltTexture built = getOrCreateTexture(
                new TextureKey(width, height, radius, radius, radius, radius, drawColor.getRGB(), drawColor.getRGB(), drawColor.getRGB(), drawColor.getRGB(),
                        1.0f, 0f, 0f, 1f, 1f, textureId),
                () -> Builder.texture()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(radius))
                        .texture(0f, 0f, 1f, 1f, textureId)
                        .color(new QuadColorState(drawColor))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawTexture(MatrixStack stack, float x, float y, float width, float height, float radius, float u, float v, float textWidth, float texHeight, Identifier texture, Color color) {
        int textureId = mc.getTextureManager().getTexture(texture).getGlId();
        BuiltTexture built = getOrCreateTexture(
                new TextureKey(width, height, radius, radius, radius, radius, color.getRGB(), color.getRGB(), color.getRGB(), color.getRGB(),
                        1.0f, u, v, textWidth, texHeight, textureId),
                () -> Builder.texture()
                        .size(new SizeState(width, height))
                        .radius(new QuadRadiusState(radius))
                        .texture(u, v, textWidth, texHeight, textureId)
                        .color(new QuadColorState(color))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawTexture(MatrixStack stack, float x, float y, float width, float height, BorderRadius borderRadius, Identifier texture, ColorRGBA color) {
        if (stack == null || borderRadius == null || texture == null || color == null) return;
        drawTexture(
                stack,
                x,
                y,
                width,
                height,
                borderRadius.topLeftRadius(),
                borderRadius.topRightRadius(),
                borderRadius.bottomRightRadius(),
                borderRadius.bottomLeftRadius(),
                0f,
                0f,
                1f,
                1f,
                texture,
                color
        );
    }

    public void drawTexture(MatrixStack stack, float x, float y, float width, float height,
                            float radiusTopLeft, float radiusBottomLeft, float radiusBottomRight, float radiusTopRight,
                            float u, float v, float texWidth, float texHeight,
                            Identifier texture, ColorRGBA color) {
        if (stack == null || texture == null || color == null) return;
        if (width <= 0f || height <= 0f) return;

        ColorRGBA drawColor = withClickGuiFade(color);
        if (drawColor.getA() <= 0) return;

        QuadRadiusState quadRadius = clampRadius(
                new QuadRadiusState(radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft),
                width,
                height
        );
        Color awtColor = drawColor.toAwtColor();
        int textureId = mc.getTextureManager().getTexture(texture).getGlId();
        BuiltTexture built = getOrCreateTexture(
                new TextureKey(width, height, quadRadius.radius1(), quadRadius.radius2(), quadRadius.radius3(), quadRadius.radius4(),
                        awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), awtColor.getRGB(), 1.0f, u, v, texWidth, texHeight, textureId),
                () -> Builder.texture()
                        .size(new SizeState(width, height))
                        .radius(quadRadius)
                        .texture(u, v, texWidth, texHeight, textureId)
                        .color(new QuadColorState(awtColor))
                        .build()
        );
        built.render(stack.peek().getPositionMatrix(), x, y);
    }

    public void drawTexture(MatrixStack stack, Identifier texture, float x, float y, float size, float round, int uvSize, int regionSize, int textureSize, ColorRGBA backgroundColor) {
        drawTexture(stack, texture, x, y, size, round, uvSize, regionSize, textureSize, backgroundColor, null);
    }

    public void drawTexture(MatrixStack stack, Identifier texture, float x, float y, float size, float round, int uvSize, int regionSize, int textureSize, ColorRGBA backgroundColor, ColorRGBA color) {
        if (stack == null || texture == null) return;
        if (size <= 0f) return;

        if (backgroundColor != null && backgroundColor.alpha() > 0) {
            drawRect(stack, x, y, size, size, round, backgroundColor);
        }

        ColorRGBA tint = (color != null) ? color : new ColorRGBA(255, 255, 255, 255);

        // If a sub-region is requested (e.g. head from skin), use UVs.
        if (regionSize > 0 && textureSize > 0 && (uvSize != 0 || regionSize != textureSize)) {
            float texSize = Math.max(1, textureSize);
            float region = Math.max(0, regionSize);
            float uv = Math.max(0, uvSize);

            float u = uv / texSize;
            float v = uv / texSize;
            float tw = region / texSize;
            float th = region / texSize;

            drawTexture(
                    stack,
                    x,
                    y,
                    size,
                    size,
                    round,
                    u,
                    v,
                    tw,
                    th,
                    texture,
                    tint.toAwtColor()
            );
        } else {
            drawTexture(stack, x, y, size, size, new BorderRadius(round), texture, tint);
        }
    }

    public void drawTexture(DrawContext context, Identifier texture, float x, float y, float size, float round, int uvSize, int regionSize, int textureSize, ColorRGBA backgroundColor) {
        if (context == null) return;
        drawTexture(context.getMatrices(), texture, x, y, size, round, uvSize, regionSize, textureSize, backgroundColor, null);
    }

    public void drawTexture(DrawContext context, Identifier texture, float x, float y, float size, float round, int uvSize, int regionSize, int textureSize, ColorRGBA backgroundColor, ColorRGBA color) {
        if (context == null) return;
        drawTexture(context.getMatrices(), texture, x, y, size, round, uvSize, regionSize, textureSize, backgroundColor, color);
    }

    public void startScissor(DrawContext context, float x, float y, float width, float height) {
        if (context == null) return;
        context.enableScissor((int) x, (int) y, (int) (x + width), (int) (y + height));
    }

    public void startMatrixScissor(DrawContext context, float x, float y, float width, float height) {
        startMatrixScissor(context, x, y, width, height, 2);
    }

    public void startMatrixScissor(DrawContext context, float x, float y, float width, float height, int padding) {
        if (context == null) return;
        if (width <= 0f || height <= 0f) {
            startScissor(context, 0f, 0f, 0f, 0f);
            return;
        }

        Matrix4f matrix = context.getMatrices().peek().getPositionMatrix();
        Vector3f p1 = matrix.transformPosition(x, y, 0f, new Vector3f());
        Vector3f p2 = matrix.transformPosition(x + width, y, 0f, new Vector3f());
        Vector3f p3 = matrix.transformPosition(x, y + height, 0f, new Vector3f());
        Vector3f p4 = matrix.transformPosition(x + width, y + height, 0f, new Vector3f());

        float minX = Math.min(Math.min(p1.x, p2.x), Math.min(p3.x, p4.x));
        float minY = Math.min(Math.min(p1.y, p2.y), Math.min(p3.y, p4.y));
        float maxX = Math.max(Math.max(p1.x, p2.x), Math.max(p3.x, p4.x));
        float maxY = Math.max(Math.max(p1.y, p2.y), Math.max(p3.y, p4.y));

        int safePadding = Math.max(0, padding);
        int left = (int) Math.floor(minX) - safePadding;
        int top = (int) Math.floor(minY) - safePadding;
        int right = (int) Math.ceil(maxX) + safePadding;
        int bottom = (int) Math.ceil(maxY) + safePadding;

        context.enableScissor(left, top, Math.max(left, right), Math.max(top, bottom));
    }

    public void stopScissor(DrawContext context) {
        try {
            context.disableScissor();
        } catch (IllegalStateException ignored) {
            // Scissor stack underflow - ignore to prevent crashing the client.
        }
    }

    public void clearScissor(DrawContext context) {
        while (true) {
            try {
                context.disableScissor();
            } catch (IllegalStateException ignored) {
                break;
            }
        }
    }

    public void prepareHudFrame(DrawContext context) {
        if (context != null) {
            clearScissor(context);
        }
        // Gameplay reflection is captured once at InGameHud HEAD — never recapture here.
    }

    private float quantizeLiquidDimension(float value) {
        if (value <= 0f) {
            return value;
        }
        return Math.max(LIQUID_SIZE_QUANTUM, Math.round(value / LIQUID_SIZE_QUANTUM) * LIQUID_SIZE_QUANTUM);
    }

    public String stripObfuscatedFormatting(String text) {
        if (text == null || text.isEmpty()) return "";
        // Быстрый путь: если в строке нет ни одного маркера форматирования (§/&),
        // вырезать нечего — возвращаем исходную строку без аллокации StringBuilder.
        if (text.indexOf('§') < 0 && text.indexOf('&') < 0) return text;
        StringBuilder result = new StringBuilder(text.length());
        boolean skipObfuscated = false;

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if ((current == '\u00a7' || current == '&') && i + 1 < text.length()) {
                char code = Character.toLowerCase(text.charAt(++i));
                if (code == 'k') {
                    skipObfuscated = true;
                    continue;
                }
                if (isMinecraftFormattingCode(code)) {
                    skipObfuscated = false;
                    continue;
                }
                if (!skipObfuscated) {
                    result.append(current).append(code);
                }
                continue;
            }

            if (!skipObfuscated) {
                result.append(current);
            }
        }
        return result.toString();
    }

    private boolean isMinecraftFormattingCode(char code) {
        return (code >= '0' && code <= '9')
                || (code >= 'a' && code <= 'f')
                || code == 'l'
                || code == 'm'
                || code == 'n'
                || code == 'o'
                || code == 'r';
    }

    private <K, V> V getOrCreate(Map<K, V> cache, K key, Supplier<V> factory) {
        V cached = cache.get(key);
        if (cached != null) {
            return cached;
        }
        V created = factory.get();
        cache.put(key, created);
        return created;
    }

    private BuiltRectangle getOrCreateRectangle(RectangleKey key, Supplier<BuiltRectangle> factory) {
        return getOrCreate(RECTANGLE_CACHE, key, factory);
    }

    private BuiltBorder getOrCreateBorder(BorderKey key, Supplier<BuiltBorder> factory) {
        return getOrCreate(BORDER_CACHE, key, factory);
    }

    private BuiltRoundedOutline getOrCreateRoundedOutline(RoundedOutlineKey key, Supplier<BuiltRoundedOutline> factory) {
        return getOrCreate(ROUNDED_OUTLINE_CACHE, key, factory);
    }

    private BuiltBlur getOrCreateBlur(BlurKey key, Supplier<BuiltBlur> factory) {
        return getOrCreate(BLUR_CACHE, key, factory);
    }

    private BuiltTexture getOrCreateTexture(TextureKey key, Supplier<BuiltTexture> factory) {
        return getOrCreate(TEXTURE_CACHE, key, factory);
    }

    private BuiltLiquidGlassNew getOrCreateLiquid(LiquidKey key, Supplier<BuiltLiquidGlassNew> factory) {
        return getOrCreate(LIQUID_CACHE, key, factory);
    }

    private BuiltText getOrCreateText(TextKey key, Supplier<BuiltText> factory) {
        return getOrCreate(TEXT_CACHE, key, factory);
    }

    private <K, V> Map<K, V> createLruCache(int capacity) {
        return new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > capacity;
            }
        };
    }

    public AbstractTexture convert(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        NativeImage img = new NativeImage(width, height, false);
        try {
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    img.setColorArgb(x, y, image.getRGB(x, y));
                }
            }
            NativeImageBackedTexture texture = new NativeImageBackedTexture(img);
            return texture;
        } catch (Exception ex) {
            img.close();
            throw ex;
        }
    }

    private int clampChannel(int value) {
        return Math.max(0, Math.min(255, value));
    }

    private float clampFloat(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private float clampSimpleRadius(float radius, float width, float height) {
        float maxRadius = Math.max(0.0f, Math.min(width, height) * 0.5f);
        return clampFloat(radius, 0.0f, maxRadius);
    }

    private QuadRadiusState clampRadius(QuadRadiusState radius, float width, float height) {
        float safeWidth = Math.max(0.0f, width);
        float safeHeight = Math.max(0.0f, height);
        if (safeWidth <= 0.0f || safeHeight <= 0.0f) {
            return QuadRadiusState.NO_ROUND;
        }

        float maxRadius = Math.min(safeWidth, safeHeight) * 0.5f;
        float r1 = clampFloat(radius.radius1(), 0.0f, maxRadius);
        float r2 = clampFloat(radius.radius2(), 0.0f, maxRadius);
        float r3 = clampFloat(radius.radius3(), 0.0f, maxRadius);
        float r4 = clampFloat(radius.radius4(), 0.0f, maxRadius);

        float scale = 1.0f;
        float top = r1 + r2;
        float bottom = r4 + r3;
        float left = r1 + r4;
        float right = r2 + r3;

        if (top > 0.0f) scale = Math.min(scale, safeWidth / top);
        if (bottom > 0.0f) scale = Math.min(scale, safeWidth / bottom);
        if (left > 0.0f) scale = Math.min(scale, safeHeight / left);
        if (right > 0.0f) scale = Math.min(scale, safeHeight / right);

        if (scale < 1.0f) {
            r1 *= scale;
            r2 *= scale;
            r3 *= scale;
            r4 *= scale;
        }

        return new QuadRadiusState(r1, r2, r3, r4);
    }

    private Color solidColor(Color color) {
        if (color == null) return null;
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    private ColorRGBA solidColor(ColorRGBA color) {
        if (color == null) return null;
        return color.withAlpha(255);
    }

    private float resolveGuiFade() {
        float fade = 1f;
        if (ClickGuiRenderContext.isActive() && ClickGuiRenderContext.isClosing()) {
            fade = ClickGuiRenderContext.getFadeMultiplier();
        }
        float linkFade = LinkGuiRenderContext.getFadeMultiplier();
        if (linkFade < fade) {
            fade = linkFade;
        }
        // КВАНТОВАНИЕ до 1/64: альфа входит в ключи всех LRU-кэшей примитивов (Rectangle/Border/Text/Blur).
        // Непрерывный fade анимаций (открытие GUI, каскад карточек) давал НОВЫЙ ключ каждому примитиву
        // каждый кадр — сотни промахов/кадр, пересборки мешей и вымывание кэшей. Шаг 1/64 (~4/255 альфы)
        // визуально неразличим, а кардинальность ключей становится конечной — кэши снова работают.
        return Math.round(fade * 64f) / 64f;
    }

    private Color withClickGuiFade(Color color) {
        if (color == null) {
            return null;
        }
        float fade = resolveGuiFade();
        if (fade >= 1f) {
            return color;
        }
        int alpha = Math.round(color.getAlpha() * fade);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, alpha)));
    }

    private ColorRGBA withClickGuiFade(ColorRGBA color) {
        if (color == null) {
            return null;
        }
        float fade = resolveGuiFade();
        if (fade >= 1f) {
            return color;
        }
        return color.withAlpha(Math.round(color.getA() * fade));
    }

    private float adjustDistortStrength(float original, float width, float height) {
        float largest = Math.max(width, height);
        if (largest <= 0.0f) return original;

        float scale = DISTORT_REFERENCE_SIZE / Math.max(DISTORT_REFERENCE_SIZE, largest);
        float adjusted = original * scale;
        return Math.max(0.0f, adjusted);
    }

    private float computeBlurRadius(float width, float height) {
        float largest = Math.max(width, height);
        if (largest <= 0.0f) {
            return 0.0f;
        }
        float target = largest * 0.095f;
        return clampFloat(target, 8.0f, 22.0f);
    }

    private record RectangleKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float smoothness
    ) {}

    private record BorderKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float thickness,
            float internalSmoothness,
            float externalSmoothness
    ) {}

    private record RoundedOutlineKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float thickness,
            float internalSmoothness,
            float externalSmoothness
    ) {}

    private record BlurKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float smoothness,
            float blurRadius
    ) {}

    private record TextureKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float smoothness,
            float u,
            float v,
            float textureWidth,
            float textureHeight,
            int textureId
    ) {}

    private record LiquidKey(
            float width,
            float height,
            float radius1,
            float radius2,
            float radius3,
            float radius4,
            int color1,
            int color2,
            int color3,
            int color4,
            float smoothness,
            float cornerSmoothness,
            float globalAlpha,
            float fresnelPower,
            int fresnelColor,
            float fresnelAlpha,
            float baseAlpha,
            boolean fresnelInvert,
            float fresnelMix,
            float distortStrength,
            float blurRadius,
            int reflectionSource
    ) {}

    private record TextKey(
            MsdfFont font,
            float size,
            String text,
            int color,
            float thickness
    ) {}

}
