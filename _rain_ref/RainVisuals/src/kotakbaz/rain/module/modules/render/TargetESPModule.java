package kotakbaz.rain.module.modules.render;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ValueAnimation;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;
import kotakbaz.rain.util.entity.HudTargetTracker;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;
import org.lwjgl.opengl.GL11;

import java.awt.Color;
import java.util.List;

public final class TargetESPModule extends ClientModule {
    private static final long MARKER_HIT_ANIMATION_MILLIS = 520L;
    private static final float RING_BRIGHT_ALPHA = 0.88F;
    @NotNull private static final SliderSetting speedMod;
    @NotNull private static final ColorSetting espColor;
    @NotNull private static final SliderSetting ghostsSpeed;
    @NotNull private static Vec3d lastTargetPos;
    private static boolean flip;
    private static long markerHitStartedAt;
    private static final int STYLE_GHOSTS = 4;
    private static float circleStep;
    private static final double RING_SWEEP_DURATION_MILLIS = 2000.0;
    private static final float RING_OUTLINE_ALPHA = 0.16F;
    private static final float MARKER_HIT_RED_BLEND = 0.85F;
    private static float rotationSpeed;
    @NotNull public static final TargetESPModule INSTANCE;
    @NotNull private static final SliderSetting ghostsSize;
    @NotNull private static final SliderSetting ghostsRadius;
    private static final long LEGACY_ANIMATION_MILLIS = 120L;
    private static final int RING_SEGMENTS = 360;
    private static float lastTargetHeight;
    @NotNull private static final Identifier circleTexture;
    @Nullable private static PlayerEntity displayTarget;
    @NotNull private static final BooleanSetting useClientColor;
    private static float prevCircleStep;
    @NotNull private static final SliderSetting markerSize;
    private static float lastTargetWidth;
    @NotNull private static final Identifier modernTexture;
    @NotNull private static final BooleanSetting hitAnimation;
    private static final int STYLE_CIRCLE = 0;
    private static final float MARKER_HIT_SHRINK = 0.28F;
    private static float prevRotation;
    private static final int STYLE_RING = 2;
    private static final int STYLE_DIAMOND = 1;
    private static final long RING_ANIMATION_MILLIS = 500L;
    @NotNull private static final SliderSetting ghostsAlpha;
    private static float rotation;
    @NotNull private static final Identifier diamondTexture;
    private static final float RING_FADE_ALPHA = 0.01F;
    private static final int BUFFER_SIZE = 262144;
    @NotNull private static final ValueAnimation showAnimation;
    @NotNull private static final Identifier ghostsTexture;
    @NotNull private static final Color DAMAGE_RED;
    private static final double RING_OUTLINE_WIDTH = 1.5;
    private static final int STYLE_MODERN = 3;
    @NotNull private static final ModeSetting style;
    private static final long MARKER_HIT_SHRINK_IN_MILLIS = 70L;
    private static final float RING_RADIUS_MULTIPLIER = 0.8F;
    @NotNull private static final SliderSetting ghostsCount;
    @NotNull private static final SliderSetting ghostsLength;

    private final Color selectedEspColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) espColor.getValue();
    }

    private static final boolean ghostsSpeed$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final Color[] resolveRingColors(int var1) {
        Color var2 = this.selectedEspColor();
        int var3 = 0;
        int var4 = var1 + 1;
        Color[] var5 = new Color[var4];

        while (var3 < var4) {
            int var6 = var3;
            var5[var6] = var2;
            var3++;
        }

        return var5;
    }

    private final PlayerEntity resolveLiveTarget() {
        PlayerEntity var10000 = HudTargetTracker.INSTANCE.currentTarget();
        if (var10000 == null) {
            return null;
        }

        PlayerEntity var1 = var10000;
        return !this.isUsableTarget(var1) ? null : var1;
    }

    private final float smoothStep(float var1) {
        return var1 * var1 * (3.0F - 2.0F * var1);
    }

    private final boolean isMarkerStyle() {
        return style.getSelectedIndex() == 0
                || style.getSelectedIndex() == 1
                || style.getSelectedIndex() == 3;
    }

    private final void updateLegacyAnimation() {
        if (showAnimation.get() > 0.8F) {
            rotation = rotation + rotationSpeed;
            if (rotation >= 360.0F) {
                rotation -= 360.0F;
                prevRotation -= 360.0F;
            } else if (rotation <= -360.0F) {
                rotation += 360.0F;
                prevRotation += 360.0F;
            }

            if (rotationSpeed > 25.0F) {
                flip = true;
            }

            if (rotationSpeed < -25.0F) {
                flip = false;
            }
        }

        rotationSpeed = (flip ? rotationSpeed - 0.5F : rotationSpeed + 0.5F) * showAnimation.get();
    }

    private final void renderGhosts(Render3DEvent var1, Immediate var2) {
        float var3 = RangesKt.coerceIn(showAnimation.get(), 0.0F, 1.0F);
        if (!(var3 <= 0.0F)) {
            Color var4 = this.selectedEspColor();
            GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
            Vec3d var5 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
            VertexConsumer var43 = var2.getBuffer(RainRenderLayers.getTrailSprite(ghostsTexture));
            Intrinsics.checkNotNullExpressionValue(var43, "getBuffer(...)");
            VertexConsumer var6 = var43;
            double var7 =
                    System.currentTimeMillis()
                            * 0.0016
                            * ((Number) ghostsSpeed.getValue()).doubleValue();
            int var9 =
                    RangesKt.coerceIn((int) ((Number) ghostsCount.getValue()).floatValue(), 1, 12);
            int var10 =
                    RangesKt.coerceIn(
                            (int) ((Number) ghostsLength.getValue()).floatValue(), 1, 128);
            float var11 = ((Number) ghostsSize.getValue()).floatValue() / 0.13F;
            Float var14 = lastTargetWidth;
            float var15 = ((Number) var14).floatValue();
            boolean var16 = false;
            float var12 =
                    ((var15 > 0.0F ? var14 : null) != null ? var15 > 0.0F ? var14 : null : 0.6F)
                            * 1.5F;
            float var13 = Math.max(0.5F, 1.2F - 0.5F * var3);
            float var41 = ((Number) ghostsRadius.getValue()).floatValue() / 0.6F;
            double var42 = var12 * var13 * var41;
            double var17 = 1.0;
            float var19 =
                    RangesKt.coerceIn(((Number) ghostsAlpha.getValue()).floatValue(), 0.0F, 100.0F)
                            / 100.0F;
            double var20 = (Math.PI * 2) / var9;
            double var22 = Math.toRadians(2.0);

            for (int var24 = 0; var24 < var9; var24++) {
                double var25 = var24 * var20;

                for (int var27 = 0; var27 < var10; var27++) {
                    float var28 = var27 * 2.0F;
                    double var29 = var7 + var25 + var27 * var22;
                    double var31 = lastTargetHeight;
                    double var33 =
                            var31 / 1.5
                                    + var31
                                            / 3.0
                                            * Math.sin(
                                                    var27 * var22 * 0.5 + var7 * 0.2 + var25 * 0.5);
                    double var35 = var31 * 0.5 + (var33 - var31 * 0.5) * var17;
                    float var37 = (0.13F + 0.005F * var28) * var11;
                    float var38 = (0.7F + 0.005F * var28) * var11;
                    int var39 = RangesKt.coerceIn((int) (var4.getAlpha() * var3 * var19), 0, 255);
                    int var40 = RangesKt.coerceIn((int) (var39 * 0.05F), 0, 255);
                    if (var39 > 0) {
                        var1.getMatrices().push();
                        var1.getMatrices()
                                .translate(
                                        lastTargetPos.x - var5.x + Math.sin(var29) * var42,
                                        lastTargetPos.y - var5.y + var35,
                                        lastTargetPos.z - var5.z - Math.cos(var29) * var42);
                        MatrixStack var44 = var1.getMatrices();
                        GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
                        Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
                        var44.multiply(
                                (Quaternionfc) EntityUtils.getCamera(var10001).getRotation());
                        var1.getMatrices()
                                .multiply(
                                        (Quaternionfc)
                                                RotationAxis.POSITIVE_Z.rotationDegrees(
                                                        var27 * 17.0F));
                        if (var40 > 0) {
                            Entry var10002 = var1.getMatrices().peek();
                            Intrinsics.checkNotNullExpressionValue(var10002, "last(...)");
                            this.emitSprite(var6, var10002, var38 * 0.5F, var4, var40);
                        }

                        Entry var45 = var1.getMatrices().peek();
                        Intrinsics.checkNotNullExpressionValue(var45, "last(...)");
                        this.emitSprite(var6, var45, var37 * 0.5F, var4, var39);
                        var1.getMatrices().pop();
                    }
                }
            }
        }
    }

    private final void updateTrackedPosition(float var1) {
        if (displayTarget != null) {
            PlayerEntity var2 = displayTarget;
            if (this.isUsableTarget(var2)) {
                Vec3d var10000 = var2.getLerpedPos(var1);
                Intrinsics.checkNotNullExpressionValue(var10000, "getPosition(...)");
                lastTargetPos = var10000;
                lastTargetHeight = EntityUtils.getHeight((Entity) var2);
                lastTargetWidth = EntityUtils.getWidth((Entity) var2);
            }
        }
    }

    private final boolean isUsableTarget(PlayerEntity var1) {
        return !var1.isRemoved() && var1.isAlive() && !var1.isInvisible();
    }

    private static final boolean markerSize$lambda$0() {
        return !INSTANCE.isRingStyle() && !INSTANCE.isGhostsStyle();
    }

    private final void drawColoredQuad(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            Color var6,
            float var7,
            float var8,
            float var9,
            Color var10,
            float var11,
            float var12,
            float var13,
            Color var14,
            float var15,
            float var16,
            float var17,
            Color var18) {
        var1.vertex(var2, var3, var4, var5)
                .color(var6.getRed(), var6.getGreen(), var6.getBlue(), var6.getAlpha());
        var1.vertex(var2, var7, var8, var9)
                .color(var10.getRed(), var10.getGreen(), var10.getBlue(), var10.getAlpha());
        var1.vertex(var2, var11, var12, var13)
                .color(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha());
        var1.vertex(var2, var15, var16, var17)
                .color(var18.getRed(), var18.getGreen(), var18.getBlue(), var18.getAlpha());
    }

    private final double easeInOutQuad(double var1) {
        return var1 < 0.5 ? 2.0 * var1 * var1 : 1.0 - Math.pow(-2.0 * var1 + 2.0, 2.0) * 0.5;
    }

    private final TargetESPModuleRingSweepState resolveRingSweep(long var1, double var3) {
        double var5 =
                RangesKt.coerceAtLeast(2000.0 / ((Number) speedMod.getValue()).floatValue(), 350.0);
        double var7 = var5 * 0.5;
        double var9 = var1 % (long) var5;
        boolean var11 = var9 > var7;
        double var12 = var9 / var7;
        var12 = var11 ? var12 - 1.0 : 1.0 - var12;
        var12 = this.easeInOutQuad(RangesKt.coerceIn(var12, 0.0, 1.0));
        double var14 = var3 / 1.2 * (var12 > 0.5 ? 1.0 - var12 : var12) * (var11 ? -1.0 : 1.0);
        return new TargetESPModuleRingSweepState(var3 * var12, var14);
    }

    @Override
    public void onDisable() {
        displayTarget = null;
        Vec3d var10000 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "ZERO");
        lastTargetPos = var10000;
        lastTargetHeight = 0.0F;
        lastTargetWidth = 0.0F;
        this.resetAnimations();
        showAnimation.snap(0.0);
    }

    private final void renderRing(
            Render3DEvent var1, Immediate var2, RenderLayer var3, RenderLayer var4) {
        if (displayTarget != null) {
            PlayerEntity var5 = displayTarget;
            if (this.isUsableTarget(var5)) {
                float var6 = RangesKt.coerceIn(showAnimation.get(), 0.0F, 1.0F);
                if (!(var6 <= 0.0F)) {
                    float var7 = EntityUtils.getWidth((Entity) var5) * 0.8F;
                    long var8 = System.currentTimeMillis();
                    TargetESPModuleRingSweepState var10 =
                            this.resolveRingSweep(var8, lastTargetHeight);
                    GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                    Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
                    Vec3d var11 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
                    double var12 = lastTargetPos.x - var11.x;
                    double var14 = lastTargetPos.y - var11.y;
                    double var16 = lastTargetPos.z - var11.z;
                    Entry var44 = var1.getMatrices().peek();
                    Intrinsics.checkNotNullExpressionValue(var44, "last(...)");
                    Entry var18 = var44;
                    Color[] var19 = this.resolveRingColors(360);
                    VertexConsumer var45 = var2.getBuffer(var3);
                    Intrinsics.checkNotNullExpressionValue(var45, "getBuffer(...)");
                    VertexConsumer var20 = var45;
                    float var21 = (float) (var14 + var10.getLeadingEdgeY());
                    float var22 = (float) (var21 + var10.getTrailOffset());

                    for (int var23 = 0; var23 < 360; var23++) {
                        Vec3d var24 = this.ringPoint(var23, 360, var7);
                        Vec3d var25 = this.ringPoint(var23 + 1, 360, var7);
                        Color var26 = var19[var23];
                        Color var27 = var19[var23 + 1];
                        this.drawColoredQuad(
                                var20,
                                var18,
                                (float) (var12 + var24.x),
                                var21,
                                (float) (var16 + var24.z),
                                RenderColors.INSTANCE.setAlpha(var26, 0.88F * var6),
                                (float) (var12 + var24.x),
                                var22,
                                (float) (var16 + var24.z),
                                RenderColors.INSTANCE.setAlpha(var26, 0.01F * var6),
                                (float) (var12 + var25.x),
                                var22,
                                (float) (var16 + var25.z),
                                RenderColors.INSTANCE.setAlpha(var27, 0.01F * var6),
                                (float) (var12 + var25.x),
                                var21,
                                (float) (var16 + var25.z),
                                RenderColors.INSTANCE.setAlpha(var27, 0.88F * var6));
                    }

                    Immediate var33 = var2;
                    RenderLayer var35 = var3;
                    boolean var38 = false;
                    var33.draw(var35);
                    VertexConsumer var46 = var2.getBuffer(var4);
                    Intrinsics.checkNotNullExpressionValue(var46, "getBuffer(...)");
                    VertexConsumer var34 = var46;

                    for (int var36 = 0; var36 < 361; var36++) {
                        Vec3d var39 = this.ringPoint(var36, 360, var7);
                        Color var41 = RenderColors.INSTANCE.setAlpha(var19[var36], 0.16F * var6);
                        VertexConsumer var47 =
                                var34.vertex(
                                                var18,
                                                (float) (var12 + var39.x),
                                                var21,
                                                (float) (var16 + var39.z))
                                        .color(
                                                var41.getRed(),
                                                var41.getGreen(),
                                                var41.getBlue(),
                                                var41.getAlpha());
                        Intrinsics.checkNotNullExpressionValue(var47, "setColor(...)");
                        VertexConsumer var43 = var47;
                        Entry var28 = var18;
                        float var29 = 0.0F;
                        float var30 = 1.0F;
                        float var31 = 0.0F;
                        boolean var32 = false;
                        VertexConsumer var48 = var43.normal(var28, var29, var30, var31);
                        Intrinsics.checkNotNullExpressionValue(var48, "setNormal(...)");
                        var48.lineWidth(1.5F);
                    }

                    Immediate var37 = var2;
                    RenderLayer var40 = var4;
                    boolean var42 = false;
                    var37.draw(var40);
                }
            }
        }
    }

    private static final boolean espColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    private static final boolean ghostsCount$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final Color blendColor(Color var1, Color var2, float var3) {
        float var4 = RangesKt.coerceIn(var3, 0.0F, 1.0F);
        float var5 = 1.0F - var4;
        return new Color(
                RangesKt.coerceIn((int) (var1.getRed() * var5 + var2.getRed() * var4), 0, 255),
                RangesKt.coerceIn((int) (var1.getGreen() * var5 + var2.getGreen() * var4), 0, 255),
                RangesKt.coerceIn((int) (var1.getBlue() * var5 + var2.getBlue() * var4), 0, 255),
                var1.getAlpha());
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            Entity var3 = var1.getEntity();
            PlayerEntity var10000 = var3 instanceof PlayerEntity ? (PlayerEntity) var3 : null;
            if ((var3 instanceof PlayerEntity ? (PlayerEntity) var3 : null) != null) {
                PlayerEntity var2 = var10000;
                if (this.isUsableTarget(var2)) {
                    HudTargetTracker.INSTANCE.track(var2);
                    if (this.isMarkerStyle() && (Boolean) hitAnimation.getValue()) {
                        markerHitStartedAt = System.currentTimeMillis();
                    }
                }
            }
        }
    }

    private TargetESPModule() {
        super("TargetESP", ModuleCategories.getRENDER(), "Метка на вашей цели", "TargetEspModule");
    }

    private static final boolean hitAnimation$lambda$0() {
        return INSTANCE.isMarkerStyle();
    }

    private static final boolean speedMod$lambda$0() {
        return INSTANCE.isRingStyle();
    }

    private static final boolean ghostsLength$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final boolean isRingStyle() {
        return style.getSelectedIndex() == 2;
    }

    private final Vec3d ringPoint(int var1, int var2, double var3) {
        int var5 = Math.min(var1, var2);
        double var6 = var5 * (Math.PI * 2) / var2;
        return new Vec3d(Math.cos(var6) * var3, 0.0, -Math.sin(var6) * var3);
    }

    private static final boolean ghostsRadius$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final void emitSprite(
            VertexConsumer var1, Entry var2, float var3, Color var4, int var5) {
        var1.vertex(var2, -var3, var3, 0.0F)
                .color(var4.getRed(), var4.getGreen(), var4.getBlue(), var5)
                .texture(0.0F, 0.0F);
        var1.vertex(var2, var3, var3, 0.0F)
                .color(var4.getRed(), var4.getGreen(), var4.getBlue(), var5)
                .texture(1.0F, 0.0F);
        var1.vertex(var2, var3, -var3, 0.0F)
                .color(var4.getRed(), var4.getGreen(), var4.getBlue(), var5)
                .texture(1.0F, 1.0F);
        var1.vertex(var2, -var3, -var3, 0.0F)
                .color(var4.getRed(), var4.getGreen(), var4.getBlue(), var5)
                .texture(0.0F, 1.0F);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            showAnimation.update();
            if (!(showAnimation.get() <= 0.0F)) {
                this.updateTrackedPosition(var1.getPartialTicks());
                var var2 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
                Throwable var3 = null;

                try {
                    BufferAllocator var4 = (BufferAllocator) var2;
                    boolean var5 = false;
                    Immediate var10000 = VertexConsumerProvider.immediate(var4);
                    Intrinsics.checkNotNullExpressionValue(var10000, "immediate(...)");
                    Immediate var6 = var10000;
                    if (INSTANCE.isRingStyle()) {
                        RenderLayer var7 = RainRenderLayers.getHitBoxQuad(true);
                        RenderLayer var8 = RainRenderLayers.getHitBoxLine(1.5);
                        GlStateManager._enableBlend();
                        GlStateManager._blendFuncSeparate(770, 1, 1, 0);
                        GlStateManager._enableDepthTest();
                        GlStateManager._disableCull();
                        GL11.glEnable(2848);
                        GL11.glHint(3154, 4354);

                        try {
                            TargetESPModule var22 = INSTANCE;
                            Intrinsics.checkNotNull(var7);
                            Intrinsics.checkNotNull(var8);
                            var22.renderRing(var1, var6, var7, var8);
                        } finally {
                            GL11.glDisable(2848);
                            GlStateManager._enableCull();
                            GlStateManager._enableDepthTest();
                            GlStateManager._disableBlend();
                        }
                    } else {
                        if (style.getSelectedIndex() == 4) {
                            INSTANCE.renderGhosts(var1, var6);
                        } else {
                            INSTANCE.renderMarker(var1, var6);
                        }

                        Immediate var20 = var6;
                        boolean var21 = false;
                        var20.draw();
                    }

                    Unit var19 = Unit.INSTANCE;
                } catch (Throwable var17) {
                    var3 = var17;
                    throw var17;
                } finally {
                    AutoCloseableKt.closeFinally(var2, var3);
                }
            }
        }
    }

    private final void renderMarker(Render3DEvent var1, Immediate var2) {
        float var3 = RangesKt.coerceIn(showAnimation.get(), 0.0F, 1.0F);
        if (!(var3 <= 0.0F)) {
            Color var4 = this.selectedEspColor();
            int var5 = RangesKt.coerceIn((int) (var4.getAlpha() * var3), 0, 255);
            if (var5 > 0) {
                float var6 = this.markerHitPulse();
                Color var7 = this.blendColor(var4, DAMAGE_RED, var6 * 0.85F);
                float var8 = prevRotation + (rotation - prevRotation) * var1.getPartialTicks();
                float var9 = 1.0F - 0.28F * var6;
                float var10 =
                        ((Number) markerSize.getValue()).floatValue()
                                * (1.0F + 0.5F * (1.0F - var3))
                                * var9;
                float var11 = var10 * 0.5F;
                GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
                Vec3d var12 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
                RenderLayer var13 = RainRenderLayers.getTargetEsp(this.selectedTexture());
                var1.getMatrices().push();
                var1.getMatrices()
                        .translate(
                                lastTargetPos.x - var12.x,
                                lastTargetPos.y - var12.y + lastTargetHeight * 0.5F,
                                lastTargetPos.z - var12.z);
                MatrixStack var16 = var1.getMatrices();
                GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
                Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
                var16.multiply((Quaternionfc) EntityUtils.getCamera(var10001).getRotation());
                var1.getMatrices()
                        .multiply((Quaternionfc) RotationAxis.POSITIVE_Z.rotationDegrees(var8));
                var1.getMatrices().translate(-var11, -var11, 0.0);
                Entry var17 = var1.getMatrices().peek();
                Intrinsics.checkNotNullExpressionValue(var17, "last(...)");
                Entry var14 = var17;
                VertexConsumer var18 = var2.getBuffer(var13);
                Intrinsics.checkNotNullExpressionValue(var18, "getBuffer(...)");
                VertexConsumer var15 = var18;
                var15.vertex(var14, 0.0F, 0.0F, 0.0F)
                        .color(var7.getRed(), var7.getGreen(), var7.getBlue(), var5)
                        .texture(0.0F, 1.0F);
                var15.vertex(var14, var10, 0.0F, 0.0F)
                        .color(var7.getRed(), var7.getGreen(), var7.getBlue(), var5)
                        .texture(1.0F, 1.0F);
                var15.vertex(var14, var10, var10, 0.0F)
                        .color(var7.getRed(), var7.getGreen(), var7.getBlue(), var5)
                        .texture(1.0F, 0.0F);
                var15.vertex(var14, 0.0F, var10, 0.0F)
                        .color(var7.getRed(), var7.getGreen(), var7.getBlue(), var5)
                        .texture(0.0F, 0.0F);
                var1.getMatrices().pop();
            }
        }
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    private final void resetAnimations() {
        rotation = 1.0F;
        prevRotation = 0.0F;
        rotationSpeed = 1.0F;
        flip = false;
        circleStep = 0.0F;
        prevCircleStep = 0.0F;
        markerHitStartedAt = 0L;
    }

    private static final boolean ghostsSize$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final boolean isGhostsStyle() {
        return style.getSelectedIndex() == 4;
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        HudTargetTracker.INSTANCE.update();
        PlayerEntity var2 = this.resolveLiveTarget();
        if (var2 != null) {
            displayTarget = var2;
        }

        prevRotation = rotation;
        prevCircleStep = circleStep;
        boolean var3 = var2 != null;
        showAnimation.run(
                var3 ? 1.0 : 0.0, this.isRingStyle() ? 500L : 120L, LegacyEasing.SINE_OUT, true);
        if (!var3 && showAnimation.get() <= 0.0F) {
            displayTarget = null;
            this.resetAnimations();
        } else if (displayTarget != null && !(showAnimation.get() <= 0.0F)) {
            if (this.isRingStyle()) {
                circleStep = circleStep + 0.15F * ((Number) speedMod.getValue()).floatValue();
            } else {
                this.updateLegacyAnimation();
            }
        }
    }

    private static final boolean ghostsAlpha$lambda$0() {
        return INSTANCE.isGhostsStyle();
    }

    private final Identifier selectedTexture() {
        return switch (style.getSelectedIndex()) {
            case 0 -> circleTexture;
            case 1 -> diamondTexture;
            default -> circleTexture;
            case 3 -> modernTexture;
        };
    }

    private final float markerHitPulse() {
        if (!(Boolean) hitAnimation.getValue()) {
            markerHitStartedAt = 0L;
            return 0.0F;
        } else if (markerHitStartedAt <= 0L) {
            return 0.0F;
        } else {
            long var1 = System.currentTimeMillis() - markerHitStartedAt;
            if (var1 >= 520L) {
                markerHitStartedAt = 0L;
                return 0.0F;
            } else if (var1 <= 70L) {
                float var6 = (float) var1 / (float) 70L;
                return this.smoothStep(RangesKt.coerceIn(var6, 0.0F, 1.0F));
            } else {
                long var3 = 450L;
                float var5 = (float) (var1 - 70L) / (float) var3;
                return 1.0F - this.smoothStep(RangesKt.coerceIn(var5, 0.0F, 1.0F));
            }
        }
    }

    static {
        INSTANCE = new TargetESPModule();
        ClientModule var10000 = INSTANCE;
        String var10001 = "Стиль";
        String[] var0 = new String[] {"Кругляшок", "Квадрат", "Кольцо", "Современный", "Призраки"};
        List var10002 = CollectionsKt.listOf(var0);
        String var10004 = "style";
        var0 = new String[] {"circle", "square", "ring", "modern", "ghosts"};
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(TargetESPModule::useClientColor$lambda$0);
        espColor =
                TargetESPModule.INSTANCE
                        .color("Цвет", new Color(255, 255, 255, 255), "espColor")
                        .setVisible(TargetESPModule::espColor$lambda$0);
        style =
                ClientModule.mode$default(
                        var10000,
                        var10001,
                        var10002,
                        0,
                        var10004,
                        CollectionsKt.listOf(var0),
                        4,
                        null);
        Identifier var2 = Identifier.of("rain", "textures/world/target_esp/marker.png");
        Intrinsics.checkNotNullExpressionValue(var2, "fromNamespaceAndPath(...)");
        markerSize =
                INSTANCE.slider("Размер", 0.9F, 0.5F, 1.0F, 0.05F, "markerSize")
                        .setVisible(TargetESPModule::markerSize$lambda$0);
        hitAnimation =
                INSTANCE.booleanSetting("Анимация удара", false, "hitAnimation")
                        .setVisible(TargetESPModule::hitAnimation$lambda$0);
        speedMod =
                TargetESPModule.INSTANCE
                        .slider("Скорость", 1.5F, 0.5F, 2.0F, 0.05F, "ringSpeed")
                        .setVisible(TargetESPModule::speedMod$lambda$0);
        ghostsCount =
                INSTANCE.slider("Количество", 2.0F, 1.0F, 2.0F, 1.0F, "ghostsCount")
                        .setVisible(TargetESPModule::ghostsCount$lambda$0);
        ghostsSize =
                INSTANCE.slider("Размер", 0.08F, 0.05F, 0.1F, 0.01F, "ghostSize")
                        .setVisible(TargetESPModule::ghostsSize$lambda$0);
        ghostsLength =
                INSTANCE.slider("Длина", 40.0F, 16.0F, 45.0F, 1.0F, "ghostsLength")
                        .setVisible(TargetESPModule::ghostsLength$lambda$0);
        ghostsSpeed =
                TargetESPModule.INSTANCE
                        .slider("Скорость", 5.0F, 0.2F, 5.0F, 0.05F, "ghostSpeed")
                        .setVisible(TargetESPModule::ghostsSpeed$lambda$0);
        ghostsRadius =
                INSTANCE.slider("Радиус", 0.8F, 0.6F, 1.0F, 0.01F, "ghostsRadius")
                        .setVisible(TargetESPModule::ghostsRadius$lambda$0);
        ghostsAlpha =
                INSTANCE.slider("Прозрачность", 60.0F, 5.0F, 80.0F, 1.0F, "ghostsAlpha")
                        .setVisible(TargetESPModule::ghostsAlpha$lambda$0);
        circleTexture = var2;
        Identifier var3 = Identifier.of("rain", "textures/world/target_esp/diamond.png");
        Intrinsics.checkNotNullExpressionValue(var3, "fromNamespaceAndPath(...)");
        diamondTexture = var3;
        Identifier var4 = Identifier.of("rain", "textures/world/target_esp/modern.png");
        Intrinsics.checkNotNullExpressionValue(var4, "fromNamespaceAndPath(...)");
        modernTexture = var4;
        Identifier var5 = Identifier.of("rain", "textures/world/target_esp/ghosts.png");
        Intrinsics.checkNotNullExpressionValue(var5, "fromNamespaceAndPath(...)");
        ghostsTexture = var5;
        Vec3d var6 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "ZERO");
        showAnimation = new ValueAnimation();
        lastTargetPos = var6;
        rotation = 1.0F;
        rotationSpeed = 1.0F;
        DAMAGE_RED = new Color(255, 35, 35, 255);
    }
}
