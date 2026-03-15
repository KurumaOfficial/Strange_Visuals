/**
 * CrossHairFeature — кастомный прицел (Cross / Blob / Ring).
 *
 * <p>1:1 порт {@code modules/hud/CrossHair.java} + {@code CrosshairRenderer.java}
 * из оригинального Holo_Visuals.</p>
 *
 * <h2>Стили:</h2>
 * <ul>
 *   <li><b>Cross</b>  — классический прицел 4 линиями (+ режим Invert-blend).</li>
 *   <li><b>Blob</b>   — динамичный «blob» со скруглёнными углами, анимацией атаки
 *       и заливкой через {@link Holo.Project.rendering.util.ShapeRenderer}.</li>
 *   <li><b>Ring</b>   — дуговой прогресс атаки, тесселяция inline.</li>
 * </ul>
 *
 * <h2>Зависимости из RECODE:</h2>
 * <ul>
 *   <li>{@code ShapeRenderer.drawRoundedRectOutline} — для Blob.</li>
 *   <li>{@code Interpolations.getByName} — easing для Blob атаки.</li>
 *   <li>{@code ColorUtil.overCol / multAlpha / replAlpha} — цветовые операции.</li>
 *   <li>{@code MultiColorSettingImpl} — 4-цветный градиент.</li>
 *   <li>{@code ThemeColorService} — sync-цвет клиента.</li>
 * </ul>
 *
 * <h2>Vanilla cancel:</h2>
 * {@code MixinInGameHud.holo$suppressVanillaCrosshair} — HEAD cancel {@code renderCrosshair}
 * когда эта фича включена.
 *
 * @author Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.features.part4;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.settings.CrossHairSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.rendering.animation.Interpolation;
import Holo.Project.rendering.animation.Interpolations;
import Holo.Project.rendering.util.ColorUtil;
import Holo.Project.rendering.util.ShapeRenderer;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.Arrays;
import java.util.List;

public final class CrossHairFeature implements Feature {

    // ═══════════════════════════════════════════════════════════════════════════
    // CONSTANTS
    // ═══════════════════════════════════════════════════════════════════════════

    /** Чёрный ARGB для обводки Cross. */
    private static final int BLACK = 0xFF000000;

    /** Красный по-умолчанию для target-цвета. */
    private static final int DEFAULT_TARGET_COLOR = 0xFFFF5555;

    /**
     * RenderLayer с invert-blend (ONE_MINUS_DST_COLOR) для Cross Invert режима.
     * 1:1: CROSSHAIR_INVERT_LAYER из оригинала.
     */
    private static final RenderLayer CROSSHAIR_INVERT_LAYER = RenderLayer.of(
        "holo_crosshair_invert",
        VertexFormats.POSITION_COLOR,
        VertexFormat.DrawMode.QUADS,
        1536,
        RenderLayer.MultiPhaseParameters.builder()
            .program(RenderPhase.POSITION_COLOR_PROGRAM)
            .transparency(new RenderPhase.Transparency(
                "holo_crosshair_transparency",
                () -> {
                    RenderSystem.enableBlend();
                    RenderSystem.blendFuncSeparate(
                        GlStateManager.SrcFactor.ONE_MINUS_DST_COLOR,
                        GlStateManager.DstFactor.ONE_MINUS_SRC_COLOR,
                        GlStateManager.SrcFactor.ONE,
                        GlStateManager.DstFactor.ZERO
                    );
                },
                () -> {
                    RenderSystem.disableBlend();
                    RenderSystem.defaultBlendFunc();
                }
            ))
            .build(false)
    );

    // ═══════════════════════════════════════════════════════════════════════════
    // PER-FRAME STATE (1:1 с полями CrossHair.java)
    // ═══════════════════════════════════════════════════════════════════════════

    /** 1:1: CrossHair.prevPitch — предыдущий pitch для dynamic-анимации. */
    private float prevPitch  = 0.0f;

    /** 1:1: CrossHair.xAnim — текущая X-позиция прицела (сглаженная). */
    private float xAnim = 0.0f;

    /** 1:1: CrossHair.yAnim — текущая Y-позиция прицела (сглаженная). */
    private float yAnim = 0.0f;

    /** 1:1: CrosshairRenderer.colorAnimation — интерполяция к EntityHitResult [0..1]. */
    private float colorAnimation = 0.0f;

    /** 1:1: CrosshairRenderer.hitAnimation — анимация при хите [0..1]. */
    private float hitAnimation   = 0.0f;

    /** 1:1: CrosshairRenderer.lastAttackProgress — для детектирования удара. */
    private float lastAttackProgress = 1.0f;

    // ═══════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ═══════════════════════════════════════════════════════════════════════════

    private final CrossHairFeatureSettings settings = new CrossHairFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String         id()          { return "crosshair"; }
    @Override @NotNull public String         displayName() { return "CrossHair"; }
    @Override @NotNull public String         description() { return "Custom crosshair (Cross, Blob, Ring styles)"; }
    @Override @NotNull public FeatureCategory category()   { return FeatureCategory.HUD; }
    @Override @NotNull public FeatureSettings settings()   { return settings; }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        ctx.services().register(CrossHairSettings.class, settings);
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        if (!settings.isEnabled()) return;
        MinecraftClient mc = ctx.client();
        if (mc.player == null || mc.world == null) return;
        renderCrosshair(ctx.drawContext(), mc, ctx.tickDelta(), ctx);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // MAIN RENDER (1:1: CrosshairRenderer.render)
    // ═══════════════════════════════════════════════════════════════════════════

    private void renderCrosshair(DrawContext context, MinecraftClient mc,
                                 float tickDelta, RenderContext renderCtx) {
        // 1:1: colorAnimation smooth lerp toward EntityHitResult target
        float colorSpeed = "Blob".equals(settings.getStyle())
            ? settings.getColorAnimationSpeed() : 2.0f;
        float entityTarget = mc.crosshairTarget instanceof EntityHitResult ? 1.0f : 0.0f;
        colorAnimation = smoothLerp(colorAnimation, entityTarget, colorSpeed);

        int mainColor = getCrosshairColor(mc, renderCtx);

        float centerX = mc.getWindow().getScaledWidth()  / 2.0f;
        float centerY = mc.getWindow().getScaledHeight() / 2.0f;

        // 1:1: dynamic position update
        if (settings.isDynamic()) {
            updateDynamicPosition(mc, centerX, centerY);
            centerX = xAnim;
            centerY = yAnim;
        } else {
            xAnim = centerX;
            yAnim = centerY;
        }

        float cooldown = settings.getAttackIndent()
            - settings.getAttackIndent() * mc.player.getAttackCooldownProgress(tickDelta);

        String style = settings.getStyle();
        MatrixStack matrices = context.getMatrices();

        switch (style) {
            case "Cross" -> renderCross(matrices, mc, centerX, centerY, cooldown, mainColor, tickDelta);
            case "Blob"  -> renderBlob(matrices, mc, centerX, centerY, mainColor, tickDelta);
            case "Ring"  -> renderRing(matrices, mc, centerX, centerY, mainColor, tickDelta, renderCtx);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // CROSS STYLE (1:1: renderCross + renderCrosshairLines)
    // ═══════════════════════════════════════════════════════════════════════════

    private void renderCross(MatrixStack matrices, MinecraftClient mc,
                             float cx, float cy, float cooldown, int mainColor, float tickDelta) {
        float width  = settings.getCrossWidth();
        float height = settings.getCrossHeight();
        float offset = height / 2.0f;
        float indent = settings.getIndent() + cooldown;

        if (settings.isInvertColor()) {
            // 1:1: invertColor mode — draw white with invert blend
            VertexConsumerProvider.Immediate immediate = mc.getBufferBuilders().getEntityVertexConsumers();
            VertexConsumer vc = immediate.getBuffer(CROSSHAIR_INVERT_LAYER);
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            int white = 0xFFFFFFFF;
            renderQuadVC(vc, matrix, cx - offset, cy - width - indent, height, width, white);
            renderQuadVC(vc, matrix, cx - offset, cy + indent, height, width, white);
            renderQuadVC(vc, matrix, cx - width - indent, cy - offset, width, height, white);
            renderQuadVC(vc, matrix, cx + indent, cy - offset, width, height, white);
            immediate.draw();
        } else {
            // 1:1: normal mode — outline (black, padding=1), then fill (mainColor, padding=0)
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            renderCrosshairLines(matrix, cx, cy, width, height, 1.0f, indent, offset, BLACK);
            renderCrosshairLines(matrix, cx, cy, width, height, 0.0f, indent, offset, mainColor);
        }
    }

    /**
     * 1:1: renderCrosshairLines — рисует 4 линии прицела.
     *
     * @param padding  0.0f для fill, 1.0f для outline
     */
    private void renderCrosshairLines(Matrix4f matrix,
                                      float x, float y, float width, float height,
                                      float padding, float indent, float offset, int color) {
        float p2 = padding / 2.0f;
        drawQuad(matrix, x - offset - p2, y - width - indent - p2, height + padding, width + padding, color);
        drawQuad(matrix, x - offset - p2, y + indent - p2, height + padding, width + padding, color);
        drawQuad(matrix, x - width - indent - p2, y - offset - p2, width + padding, height + padding, color);
        drawQuad(matrix, x + indent - p2, y - offset - p2, width + padding, height + padding, color);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // BLOB STYLE (1:1: renderBlob)
    // ═══════════════════════════════════════════════════════════════════════════

    private void renderBlob(MatrixStack matrices, MinecraftClient mc,
                            float cx, float cy, int mainColor, float tickDelta) {
        float baseSize    = settings.getBlobSize();
        float outlineThk  = settings.getOutlineThickness();
        float fillMaxA    = settings.getFillMaxAlpha();
        boolean enableFill = settings.isEnableFill();

        float attackProgress = 1.0f - mc.player.getAttackCooldownProgress(tickDelta);

        // 1:1: hit detection — detect hit when cooldown was high and suddenly resets
        float hitDetectThresh = 0.9f;
        float hitResetThresh  = 0.1f;
        if (lastAttackProgress > hitDetectThresh && attackProgress < hitResetThresh
                && mc.crosshairTarget instanceof EntityHitResult) {
            hitAnimation = 1.0f;
        }
        lastAttackProgress = attackProgress;

        // 1:1: hit animation decay
        float hitSpeed = settings.getHitAnimationSpeed();
        hitAnimation = smoothLerp(hitAnimation, 0.0f, hitSpeed);

        // 1:1: easing via animationType
        Interpolation interp = Interpolations.getByName(settings.getAnimationType());
        float easedProgress = (float) interp.interpolate(attackProgress);

        // 1:1: size computation
        float animatedSize = baseSize + baseSize * settings.getAttackSizeMultiplier() * easedProgress;
        float width   = animatedSize * (1.0f + colorAnimation * settings.getEntityWidthMultiplier());
        float height  = baseSize * (1.0f - colorAnimation * settings.getEntityHeightMultiplier());
        float rounded = baseSize / 2.0f * (1.0f - colorAnimation * settings.getEntityHeightMultiplier());
        float hitMult = 1.0f + hitAnimation * settings.getHitStretchMultiplier();
        width  *= hitMult;
        height /= hitMult;

        // 1:1: fillColor = replAlpha(mainColor, easedProgress * fillMaxAlpha) or 0
        int fillColor = enableFill
            ? ColorUtil.replAlpha(mainColor, (int)(easedProgress * fillMaxA * 255))
            : ColorUtil.replAlpha(mainColor, 0);

        // 1:1: ShapeProperties.create(...).round(rounded).thickness(outlineThickness).outlineColor(mainColor).color(fillColor)
        ShapeRenderer.drawRoundedRectOutline(
            matrices,
            cx - width / 2.0f, cy - height / 2.0f, width, height,
            rounded, outlineThk,
            fillColor, mainColor
        );
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // RING STYLE (1:1: renderRing — inline arc via Tessellator)
    // ═══════════════════════════════════════════════════════════════════════════

    private void renderRing(MatrixStack matrices, MinecraftClient mc,
                            float cx, float cy, int mainColor, float tickDelta,
                            RenderContext renderCtx) {
        float ringSize  = settings.getRingSize();
        float thickness = settings.getRingThickness();
        float roundness = settings.getRingRoundness();

        // 1:1: attackProgress in degrees [0..360]
        float attackProgress = mc.player.getAttackCooldownProgress(tickDelta) * 360.0f;

        // 1:1: 4-corner colors for ring gradient
        int color1 = getRingVertexColor(0,   mc, renderCtx);   // at 0°
        int color2 = getRingVertexColor(90,  mc, renderCtx);   // at 90°
        int color3 = getRingVertexColor(180, mc, renderCtx);   // at 180°
        int color4 = getRingVertexColor(270, mc, renderCtx);   // at 270°

        drawArc(
            matrices.peek().getPositionMatrix(),
            cx - ringSize / 2.0f, cy - ringSize / 2.0f, ringSize, ringSize,
            0.0f, attackProgress, thickness, roundness,
            color1, color2, color3, color4
        );
    }

    /**
     * Рисует дугу (arc) с 4-угловым цветовым градиентом.
     *
     * <p>1:1: {@code renderArcTriangles()} из оригинала.</p>
     *
     * @param x, y, width, height  — bounding box кольца
     * @param startAngle           — начальный угол (deg)
     * @param endAngle             — конечный угол (deg)
     * @param thickness            — толщина кольца (px если >1, иначе относительная)
     * @param roundness            — дополнительный "roundness" offset (вычтется из radiusX)
     * @param c1,c2,c3,c4          — ARGB цвета при 0°, 90°, 180°, 270° соответственно
     */
    private static void drawArc(Matrix4f matrix,
                                float x, float y, float width, float height,
                                float startAngle, float endAngle,
                                float thickness, float roundness,
                                int c1, int c2, int c3, int c4) {
        if (endAngle <= 0.0f) return;

        int segments = 64;
        float cx = x + width  / 2.0f;
        float cy = y + height / 2.0f;
        float outerRx = width  / 2.0f;
        float outerRy = height / 2.0f;

        // 1:1: если thickness < 1, воспринимать как относительную
        float actualThk = thickness < 1.0f ? outerRx * thickness : thickness;

        // roundness: небольшой вычет внутреннего радиуса для плавности
        float roundOffset = roundness * outerRx;
        float innerRx = Math.max(0.1f, outerRx - actualThk - roundOffset);
        float innerRy = Math.max(0.1f, outerRy - actualThk - roundOffset);

        int actualSegs = Math.max(4, (int)(segments * endAngle / 360.0f));
        float angleStep = endAngle / actualSegs;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        var buffer = Tessellator.getInstance()
            .begin(VertexFormat.DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < actualSegs; i++) {
            float a1 = (float) Math.toRadians(startAngle + i       * angleStep);
            float a2 = (float) Math.toRadians(startAngle + (i + 1) * angleStep);

            float cos1 = (float) Math.cos(a1), sin1 = (float) Math.sin(a1);
            float cos2 = (float) Math.cos(a2), sin2 = (float) Math.sin(a2);

            // outer ring
            float x1o = cx + cos1 * outerRx, y1o = cy + sin1 * outerRy;
            float x2o = cx + cos2 * outerRx, y2o = cy + sin2 * outerRy;
            // inner ring
            float x1i = cx + cos1 * innerRx, y1i = cy + sin1 * innerRy;
            float x2i = cx + cos2 * innerRx, y2i = cy + sin2 * innerRy;

            // mid-angle for color interpolation
            float midAngleDeg = startAngle + (i + 0.5f) * angleStep;

            int colO1 = interpolateArcColor(c1, c2, c3, c4, midAngleDeg);
            int colO2 = interpolateArcColor(c1, c2, c3, c4, midAngleDeg);
            int colI   = colO1;

            // Triangle 1: inner1, outer1, outer2
            buffer.vertex(matrix, x1i, y1i, 0).color(colI);
            buffer.vertex(matrix, x1o, y1o, 0).color(colO1);
            buffer.vertex(matrix, x2o, y2o, 0).color(colO2);
            // Triangle 2: inner1, outer2, inner2
            buffer.vertex(matrix, x1i, y1i, 0).color(colI);
            buffer.vertex(matrix, x2o, y2o, 0).color(colO2);
            buffer.vertex(matrix, x2i, y2i, 0).color(colI);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
    }

    /**
     * Интерполирует цвет на кольце по углу, используя 4 опорных цвета (0°,90°,180°,270°).
     *
     * <p>1:1: {@code getRingVertexColor(module, angle)} из оригинала (упрощено до биллинейного).</p>
     */
    private static int interpolateArcColor(int c1, int c2, int c3, int c4, float angleDeg) {
        float a = ((angleDeg % 360.0f) + 360.0f) % 360.0f;
        if (a < 90.0f)  return ColorUtil.overCol(c1, c2, a / 90.0f);
        if (a < 180.0f) return ColorUtil.overCol(c2, c3, (a - 90.0f) / 90.0f);
        if (a < 270.0f) return ColorUtil.overCol(c3, c4, (a - 180.0f) / 90.0f);
        return ColorUtil.overCol(c4, c1, (a - 270.0f) / 90.0f);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // DYNAMIC POSITION (1:1: updateDynamicPosition)
    // ═══════════════════════════════════════════════════════════════════════════

    private void updateDynamicPosition(MinecraftClient mc, float midX, float midY) {
        if (mc.player == null) return;

        float yawDelta   = mc.player.prevHeadYaw - mc.player.getHeadYaw();
        float pitchDelta = prevPitch - mc.player.getPitch();
        prevPitch = mc.player.getPitch();

        float inv  = settings.isDynamicInvert() ? -1.0f : 1.0f;
        float spd  = settings.getDynamicSpeed() * 0.05f;
        xAnim += yawDelta   * spd * inv;
        yAnim += pitchDelta * spd * inv;

        float offX = xAnim - midX;
        float offY = yAnim - midY;
        double dist   = Math.sqrt(offX * offX + offY * offY);
        float  range  = settings.getDynamicRange();
        double attrF  = Math.min(dist / range, 1.0);
        float  maxSmF = settings.getDynamicBackSpeed() * 0.1f;
        float  smF    = (float)(maxSmF * attrF);
        smF = Math.min(smF, 0.8f);
        xAnim = xAnim + (midX - xAnim) * smF;
        yAnim = yAnim + (midY - yAnim) * smF;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // COLOR COMPUTATION (1:1: getCrosshairColor / getBaseColor)
    // ═══════════════════════════════════════════════════════════════════════════

    /** 1:1: getCrosshairColor — lerp base→target по colorAnimation. */
    private int getCrosshairColor(MinecraftClient mc, RenderContext renderCtx) {
        int base   = getBaseColor(renderCtx);
        int target = ColorUtil.multAlpha(settings.getTargetColor(), 1.0f);
        return ColorUtil.overCol(base, target, colorAnimation);
    }

    /** 1:1: getBaseColor — цвет из colorMode. */
    private int getBaseColor(RenderContext renderCtx) {
        if ("Custom".equals(settings.getColorMode())) {
            int[] colors = settings.getResolvedCustomColors();
            if (colors.length > 0) {
                if ("Wave".equals(settings.getColorAnimation())) {
                    return ColorUtil.multAlpha(getWaveColor(colors), 1.0f);
                }
                return ColorUtil.multAlpha(colors[0], 1.0f);
            }
        }
        // Sync — theme client color
        return ColorUtil.multAlpha(getClientColor(renderCtx), 1.0f);
    }

    /** 1:1: getRingVertexColor(module, angle) — lerp base@angle→target. */
    private int getRingVertexColor(int vertexAngle, MinecraftClient mc, RenderContext renderCtx) {
        int base   = getBaseColorAtAngle(vertexAngle, renderCtx);
        int target = ColorUtil.multAlpha(settings.getTargetColor(), 1.0f);
        return ColorUtil.overCol(base, target, colorAnimation);
    }

    /** 1:1: getBaseColorAtAngle. */
    private int getBaseColorAtAngle(int angle, RenderContext renderCtx) {
        if ("Custom".equals(settings.getColorMode())) {
            int[] colors = settings.getResolvedCustomColors();
            if (colors.length > 0) {
                if ("Wave".equals(settings.getColorAnimation())) {
                    return ColorUtil.multAlpha(getWaveColorAtAngle(colors, angle), 1.0f);
                }
                return ColorUtil.multAlpha(colors[0], 1.0f);
            }
        }
        return ColorUtil.multAlpha(getClientColor(renderCtx), 1.0f);
    }

    /**
     * 1:1: getWaveColor — анимированный цвет для всего прицела (не позиционно).
     */
    private static int getWaveColor(int[] colors) {
        if (colors.length == 1) return colors[0];
        if (colors.length == 2) {
            int angle = (int)(System.currentTimeMillis() / 8L % 360L);
            angle = angle >= 180 ? 360 - angle : angle;
            return ColorUtil.overCol(colors[0], colors[1], angle / 180.0f);
        }
        float timeProgress = (float)(System.currentTimeMillis() / 10L % ((long)colors.length * 360L)) / 360.0f;
        int idx1 = (int)Math.floor(timeProgress) % colors.length;
        int idx2 = (idx1 + 1) % colors.length;
        float lerp = timeProgress - (int)Math.floor(timeProgress);
        return ColorUtil.overCol(colors[idx1], colors[idx2], lerp);
    }

    /**
     * 1:1: getWaveColorAtAngle — позиционный wave для Ring.
     */
    private static int getWaveColorAtAngle(int[] colors, int angle) {
        if (colors.length == 1) return colors[0];
        long time = System.currentTimeMillis() / 10L;
        float totalAngle  = (float)((angle + time) % 360L);
        float degPerColor = 360.0f / colors.length;
        float colorProg   = totalAngle / degPerColor;
        int idx1 = (int)Math.floor(colorProg) % colors.length;
        int idx2 = (idx1 + 1) % colors.length;
        float lerp = colorProg - (int)Math.floor(colorProg);
        return ColorUtil.overCol(colors[idx1], colors[idx2], lerp);
    }

    /** Получает клиентский тема-цвет через ThemeColorService, fallback = белый. */
    private int getClientColor(RenderContext renderCtx) {
        return renderCtx.services()
            .get(ThemeColorService.class)
            .map(tcs -> tcs.getClientColor(ThemeType.HUD, "theme1"))
            .orElse(0xFFFFFFFF);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // RENDER HELPERS
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Рисует прямоугольник (float-координаты) через Tessellator.
     * Замена {@code Render2DUtil.drawQuad(x, y, w, h, color)} из оригинала.
     */
    private static void drawQuad(Matrix4f matrix,
                                 float x, float y, float w, float h, int color) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        var buffer = Tessellator.getInstance()
            .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x,     y,     0).color(color);
        buffer.vertex(matrix, x,     y + h, 0).color(color);
        buffer.vertex(matrix, x + w, y + h, 0).color(color);
        buffer.vertex(matrix, x + w, y,     0).color(color);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
    }

    /**
     * Добавляет quad в VertexConsumer (для invert-blend режима).
     * 1:1: renderQuad() из CrosshairRenderer.
     */
    private static void renderQuadVC(VertexConsumer vc, Matrix4f matrix,
                                     float x, float y, float w, float h, int color) {
        vc.vertex(matrix, x,     y,     0).color(color);
        vc.vertex(matrix, x,     y + h, 0).color(color);
        vc.vertex(matrix, x + w, y + h, 0).color(color);
        vc.vertex(matrix, x + w, y,     0).color(color);
    }

    /**
     * Плавный lerp по скорости.
     * Аппроксимация оригинального {@code MathUtil.interpolateSmooth(speed, current, target)}.
     */
    private static float smoothLerp(float current, float target, float speed) {
        return current + (target - current) * Math.min(1.0f, speed * 0.05f);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // SETTINGS INNER CLASS
    // ═══════════════════════════════════════════════════════════════════════════

    private static final class CrossHairFeatureSettings
            extends AbstractFeatureSettings
            implements CrossHairSettings {

        // ── Appearance ──────────────────────────────────────────────────────────
        private final SelectSettingImpl<String> style;
        private final SelectSettingImpl<String> animationType;

        // ── Cross size ──────────────────────────────────────────────────────────
        private final FloatSettingImpl crossWidth;
        private final FloatSettingImpl crossHeight;

        // ── Blob size ───────────────────────────────────────────────────────────
        private final FloatSettingImpl blobSize;
        private final FloatSettingImpl blobThickness;
        private final FloatSettingImpl outlineThickness;

        // ── Blob multipliers ────────────────────────────────────────────────────
        private final FloatSettingImpl attackSizeMultiplier;
        private final FloatSettingImpl entityWidthMultiplier;
        private final FloatSettingImpl entityHeightMultiplier;
        private final FloatSettingImpl hitStretchMultiplier;

        // ── Blob fill ───────────────────────────────────────────────────────────
        private final BooleanSettingImpl enableFill;
        private final FloatSettingImpl   fillMaxAlpha;

        // ── Blob speeds ─────────────────────────────────────────────────────────
        private final FloatSettingImpl colorAnimationSpeed;
        private final FloatSettingImpl hitAnimationSpeed;

        // ── Ring ────────────────────────────────────────────────────────────────
        private final FloatSettingImpl ringSize;
        private final FloatSettingImpl ringThickness;
        private final FloatSettingImpl ringRoundness;

        // ── Position ────────────────────────────────────────────────────────────
        private final FloatSettingImpl attackIndent;
        private final FloatSettingImpl indent;

        // ── Dynamic ─────────────────────────────────────────────────────────────
        private final BooleanSettingImpl dynamic;
        private final BooleanSettingImpl dynamicInvert;
        private final FloatSettingImpl   dynamicRange;
        private final FloatSettingImpl   dynamicSpeed;
        private final FloatSettingImpl   dynamicBackSpeed;

        // ── Colors ──────────────────────────────────────────────────────────────
        private final BooleanSettingImpl       invertColor;
        private final SelectSettingImpl<String> colorMode;
        private final ColorSettingImpl         targetColor;
        private final SelectSettingImpl<String> customColorsCount;
        private final MultiColorSettingImpl    customColors;
        private final SelectSettingImpl<String> colorAnimation;

        CrossHairFeatureSettings() {

            // ── Appearance ─────────────────────────────────────────────────────
            this.style = register(new SelectSettingImpl<>(
                "style", "Style", null,
                "Cross", List.of("Cross", "Blob", "Ring")
            ));
            this.animationType = register(new SelectSettingImpl<>(
                "animation_type", "Animation Type", null,
                "Ease Out",
                Arrays.asList(Interpolations.getAllNames())
            ));
            this.animationType.visibleWhen(() -> "Blob".equals(style.value()));

            // ── Cross size ─────────────────────────────────────────────────────
            this.crossWidth  = register(new FloatSettingImpl("cross_width",  "Width",  4.0f, 2.0f, 10.0f));
            this.crossHeight = register(new FloatSettingImpl("cross_height", "Height", 1.0f, 1.0f,  4.0f));
            this.crossWidth.visibleWhen(() -> "Cross".equals(style.value()));
            this.crossHeight.visibleWhen(() -> "Cross".equals(style.value()));

            // ── Blob size ──────────────────────────────────────────────────────
            this.blobSize        = register(new FloatSettingImpl("blob_size",         "Blob Size",         6.0f, 4.0f, 16.0f));
            this.blobThickness   = register(new FloatSettingImpl("blob_thickness",    "Blob Thickness",    2.0f, 1.0f,  5.0f));
            this.outlineThickness= register(new FloatSettingImpl("outline_thickness", "Outline Thickness", 3.5f, 0.0f, 10.0f));
            this.blobSize.visibleWhen(()       -> "Blob".equals(style.value()));
            this.blobThickness.visibleWhen(()  -> "Blob".equals(style.value()));
            this.outlineThickness.visibleWhen(()-> "Blob".equals(style.value()));

            // ── Blob multipliers ───────────────────────────────────────────────
            this.attackSizeMultiplier    = register(new FloatSettingImpl("atk_size_mult",    "Attack Size Multiplier",    0.9f, 0.0f, 2.0f));
            this.entityWidthMultiplier   = register(new FloatSettingImpl("entity_w_mult",    "Entity Width Multiplier",   0.7f, 0.0f, 2.0f));
            this.entityHeightMultiplier  = register(new FloatSettingImpl("entity_h_mult",    "Entity Height Multiplier",  0.2f, 0.0f, 1.0f));
            this.hitStretchMultiplier    = register(new FloatSettingImpl("hit_stretch_mult", "Hit Stretch Multiplier",    3.0f, 0.0f, 5.0f));
            this.attackSizeMultiplier.visibleWhen(()   -> "Blob".equals(style.value()));
            this.entityWidthMultiplier.visibleWhen(()  -> "Blob".equals(style.value()));
            this.entityHeightMultiplier.visibleWhen(() -> "Blob".equals(style.value()));
            this.hitStretchMultiplier.visibleWhen(()   -> "Blob".equals(style.value()));

            // ── Blob fill ──────────────────────────────────────────────────────
            this.enableFill  = register(new BooleanSettingImpl("enable_fill",   "Enable Fill",    true));
            this.fillMaxAlpha= register(new FloatSettingImpl  ("fill_max_alpha","Fill Max Alpha", 0.5f, 0.0f, 1.0f));
            this.enableFill.visibleWhen(()    -> "Blob".equals(style.value()));
            this.fillMaxAlpha.visibleWhen(()  -> "Blob".equals(style.value()) && enableFill.value());

            // ── Blob speeds ────────────────────────────────────────────────────
            this.colorAnimationSpeed = register(new FloatSettingImpl("color_anim_speed", "Color Animation Speed", 2.0f, 1.0f, 10.0f));
            this.hitAnimationSpeed   = register(new FloatSettingImpl("hit_anim_speed",   "Hit Animation Speed",   5.0f, 1.0f, 10.0f));
            this.colorAnimationSpeed.visibleWhen(() -> "Blob".equals(style.value()));
            this.hitAnimationSpeed.visibleWhen(()   -> "Blob".equals(style.value()));

            // ── Ring ───────────────────────────────────────────────────────────
            this.ringSize      = register(new FloatSettingImpl("ring_size",      "Ring Size",      18.0f, 15.0f, 30.0f));
            this.ringThickness = register(new FloatSettingImpl("ring_thickness", "Ring Thickness",  0.3f,  0.1f,  0.5f));
            this.ringRoundness = register(new FloatSettingImpl("ring_roundness", "Ring Roundness",  0.15f, 0.0f,  0.3f));
            this.ringSize.visibleWhen(()      -> "Ring".equals(style.value()));
            this.ringThickness.visibleWhen(() -> "Ring".equals(style.value()));
            this.ringRoundness.visibleWhen(() -> "Ring".equals(style.value()));

            // ── Position ───────────────────────────────────────────────────────
            this.attackIndent = register(new FloatSettingImpl("attack_indent", "Attack Indent", 10.0f, 0.0f, 20.0f));
            this.indent       = register(new FloatSettingImpl("indent",        "Indent",         0.0f, 0.0f,  5.0f));
            this.attackIndent.visibleWhen(() -> "Cross".equals(style.value()));
            this.indent.visibleWhen(()       -> "Cross".equals(style.value()));

            // ── Dynamic ────────────────────────────────────────────────────────
            this.dynamic         = register(new BooleanSettingImpl("dynamic",          "Dynamic",           false));
            this.dynamicInvert   = register(new BooleanSettingImpl("dynamic_invert",   "Dynamic Invert",    true));
            this.dynamicRange    = register(new FloatSettingImpl  ("dynamic_range",    "Dynamic Range",    15.0f, 5.0f, 30.0f));
            this.dynamicSpeed    = register(new FloatSettingImpl  ("dynamic_speed",    "Dynamic Speed",     3.0f, 1.0f, 10.0f));
            this.dynamicBackSpeed= register(new FloatSettingImpl  ("dynamic_back_spd", "Dynamic Back Speed",5.0f, 1.0f, 10.0f));
            this.dynamicInvert.visibleWhen(()    -> dynamic.value());
            this.dynamicRange.visibleWhen(()     -> dynamic.value());
            this.dynamicSpeed.visibleWhen(()     -> dynamic.value());
            this.dynamicBackSpeed.visibleWhen(() -> dynamic.value());

            // ── Colors ─────────────────────────────────────────────────────────
            this.invertColor = register(new BooleanSettingImpl("invert_color", "Invert Color", false));
            this.invertColor.visibleWhen(() -> "Cross".equals(style.value()));

            this.colorMode = register(new SelectSettingImpl<>(
                "color_mode", "Color Mode", null,
                "Sync", List.of("Sync", "Custom")
            ));
            // 1:1: visible when NOT (invertColor && Cross)
            this.colorMode.visibleWhen(() ->
                !invertColor.value() || !"Cross".equals(style.value())
            );

            this.targetColor = register(new ColorSettingImpl(
                "target_color", "Target Color", null,
                DEFAULT_TARGET_COLOR, false
            ));
            this.targetColor.visibleWhen(() ->
                !invertColor.value() || !"Cross".equals(style.value())
            );

            this.customColorsCount = register(new SelectSettingImpl<>(
                "custom_colors_count", "Colors Count", null,
                "Solo", List.of("Solo", "Duo", "Triple", "Quartet")
            ));
            this.customColors = register(new MultiColorSettingImpl(
                "custom_colors", "Gradient Colors",
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" }
            ));
            this.colorAnimation = register(new SelectSettingImpl<>(
                "color_animation", "Color Animation", null,
                "Wave", List.of("Wave", "Static")
            ));

            // All custom color settings visible only when colorMode=Custom AND NOT (invertColor AND Cross)
            java.util.function.Supplier<Boolean> customVisible = () ->
                "Custom".equals(colorMode.value())
                && (!invertColor.value() || !"Cross".equals(style.value()));
            this.customColorsCount.visibleWhen(customVisible);
            this.customColors.visibleWhen(customVisible);
            this.colorAnimation.visibleWhen(customVisible);

            // ── Groups (1:1 с оригиналом) ──────────────────────────────────────
            register(new GroupSettingImpl(
                "appearance_group", "Appearance", false, false,
                List.of(style, animationType)
            ));
            register(new GroupSettingImpl(
                "cross_size_group", "Cross Size", false, false,
                List.of(crossWidth, crossHeight)
            )).visibleWhen(() -> "Cross".equals(style.value()));
            register(new GroupSettingImpl(
                "blob_size_group", "Blob Size", false, false,
                List.of(blobSize, blobThickness, outlineThickness)
            )).visibleWhen(() -> "Blob".equals(style.value()));
            register(new GroupSettingImpl(
                "ring_size_group", "Ring Size", false, false,
                List.of(ringSize, ringThickness, ringRoundness)
            )).visibleWhen(() -> "Ring".equals(style.value()));
            register(new GroupSettingImpl(
                "position_group", "Position", false, false,
                List.of(attackIndent, indent)
            )).visibleWhen(() -> "Cross".equals(style.value()));
            register(new GroupSettingImpl(
                "dynamic_group", "Dynamic", false, false,
                List.of(dynamic, dynamicInvert, dynamicRange, dynamicSpeed, dynamicBackSpeed)
            ));
            register(new GroupSettingImpl(
                "basic_colors_group", "Basic Colors", false, false,
                List.of(invertColor, colorMode, targetColor)
            ));
            register(new GroupSettingImpl(
                "custom_colors_group", "Custom Colors", false, false,
                List.of(customColorsCount, customColors, colorAnimation)
            )).visibleWhen(() ->
                "Custom".equals(colorMode.value())
                && (!invertColor.value() || !"Cross".equals(style.value()))
            );
            register(new GroupSettingImpl(
                "blob_multipliers_group", "Blob Multipliers", false, false,
                List.of(attackSizeMultiplier, entityWidthMultiplier,
                        entityHeightMultiplier, hitStretchMultiplier)
            )).visibleWhen(() -> "Blob".equals(style.value()));
            register(new GroupSettingImpl(
                "blob_speeds_group", "Blob Speeds", false, false,
                List.of(colorAnimationSpeed, hitAnimationSpeed)
            )).visibleWhen(() -> "Blob".equals(style.value()));
            register(new GroupSettingImpl(
                "fill_group", "Fill", false, false,
                List.of(enableFill, fillMaxAlpha)
            )).visibleWhen(() -> "Blob".equals(style.value()));
        }

        // ── CrossHairSettings getters ──────────────────────────────────────────

        @Override public boolean isEnabled() { return enabled().value(); }

        @Override @NotNull public String getStyle()          { return style.value(); }
        @Override @NotNull public String getAnimationType()  { return animationType.value(); }

        @Override public float getCrossWidth()  { return crossWidth.value(); }
        @Override public float getCrossHeight() { return crossHeight.value(); }

        @Override public float getBlobSize()        { return blobSize.value(); }
        @Override public float getBlobThickness()   { return blobThickness.value(); }
        @Override public float getOutlineThickness(){ return outlineThickness.value(); }

        @Override public float getAttackSizeMultiplier()   { return attackSizeMultiplier.value(); }
        @Override public float getEntityWidthMultiplier()  { return entityWidthMultiplier.value(); }
        @Override public float getEntityHeightMultiplier() { return entityHeightMultiplier.value(); }
        @Override public float getHitStretchMultiplier()   { return hitStretchMultiplier.value(); }

        @Override public boolean isEnableFill() { return enableFill.value(); }
        @Override public float getFillMaxAlpha(){ return fillMaxAlpha.value(); }

        @Override public float getColorAnimationSpeed() { return colorAnimationSpeed.value(); }
        @Override public float getHitAnimationSpeed()   { return hitAnimationSpeed.value(); }

        @Override public float getRingSize()      { return ringSize.value(); }
        @Override public float getRingThickness() { return ringThickness.value(); }
        @Override public float getRingRoundness() { return ringRoundness.value(); }

        @Override public float getAttackIndent() { return attackIndent.value(); }
        @Override public float getIndent()        { return indent.value(); }

        @Override public boolean isDynamic()         { return dynamic.value(); }
        @Override public boolean isDynamicInvert()   { return dynamicInvert.value(); }
        @Override public float getDynamicRange()     { return dynamicRange.value(); }
        @Override public float getDynamicSpeed()     { return dynamicSpeed.value(); }
        @Override public float getDynamicBackSpeed() { return dynamicBackSpeed.value(); }

        @Override public boolean isInvertColor()        { return invertColor.value(); }
        @Override @NotNull public String getColorMode() { return colorMode.value(); }
        @Override public int getTargetColor()           { return targetColor.value(); }

        @Override @NotNull public String getCustomColorsCount()  { return customColorsCount.value(); }
        @Override @NotNull public MultiColorSetting getCustomColors() { return customColors; }
        @Override @NotNull public String getColorAnimation()     { return colorAnimation.value(); }
    }
}
