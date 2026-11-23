package kotakbaz.rain.render.entity;

import kotakbaz.rain.event.RenderEventData;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Box;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class BoxRenderer {
    private static final float MIN_THICKNESS = 0.002F;
    @NotNull public static final BoxRenderer INSTANCE;
    private static final float MIN_SEGMENT_LENGTH = 0.001F;
    private static final float THICKNESS_SCALE = 0.005F;

    private final void drawLineBox(
            RenderEventData var1, VertexConsumer var2, Box var3, Color var4, float var5) {
        Entry var10000 = var1.getMatrices().peek();
        Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
        Entry var6 = var10000;
        float var7 = (float) var3.minX;
        float var8 = (float) var3.minY;
        float var9 = (float) var3.minZ;
        float var10 = (float) var3.maxX;
        float var11 = (float) var3.maxY;
        float var12 = (float) var3.maxZ;
        float var13 = RangesKt.coerceAtLeast(var5, 1.0F);
        this.lineVertexPair(
                var2, var6, var7, var8, var9, var10, var8, var9, 1.0F, 0.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var11, var9, var10, var11, var9, 1.0F, 0.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var8, var12, var10, var8, var12, 1.0F, 0.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var11, var12, var10, var11, var12, 1.0F, 0.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var8, var9, var7, var11, var9, 0.0F, 1.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var10, var8, var9, var10, var11, var9, 0.0F, 1.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var8, var12, var7, var11, var12, 0.0F, 1.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var10, var8, var12, var10, var11, var12, 0.0F, 1.0F, 0.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var8, var9, var7, var8, var12, 0.0F, 0.0F, 1.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var10, var8, var9, var10, var8, var12, 0.0F, 0.0F, 1.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var7, var11, var9, var7, var11, var12, 0.0F, 0.0F, 1.0F, var4, var13);
        this.lineVertexPair(
                var2, var6, var10, var11, var9, var10, var11, var12, 0.0F, 0.0F, 1.0F, var4, var13);
    }

    private final void emitOutline(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9,
            float var10) {
        this.emitLine(var1, var2, var3, var4, var5, var6, var4, var5, var9, var10);
        this.emitLine(var1, var2, var6, var4, var5, var6, var4, var8, var9, var10);
        this.emitLine(var1, var2, var6, var4, var8, var3, var4, var8, var9, var10);
        this.emitLine(var1, var2, var3, var4, var8, var3, var4, var5, var9, var10);
        this.emitLine(var1, var2, var3, var7, var5, var6, var7, var5, var9, var10);
        this.emitLine(var1, var2, var6, var7, var5, var6, var7, var8, var9, var10);
        this.emitLine(var1, var2, var6, var7, var8, var3, var7, var8, var9, var10);
        this.emitLine(var1, var2, var3, var7, var8, var3, var7, var5, var9, var10);
        this.emitLine(var1, var2, var3, var4, var5, var3, var7, var5, var9, var10);
        this.emitLine(var1, var2, var6, var4, var5, var6, var7, var5, var9, var10);
        this.emitLine(var1, var2, var3, var4, var8, var3, var7, var8, var9, var10);
        this.emitLine(var1, var2, var6, var4, var8, var6, var7, var8, var9, var10);
    }

    private BoxRenderer() {}

    public final void draw(
            @NotNull RenderEventData var1,
            @NotNull VertexConsumer var2,
            @Nullable VertexConsumer var3,
            @NotNull Box var4,
            @NotNull Color var5,
            boolean var6,
            boolean var7,
            boolean var8,
            float var9,
            float var10,
            float var11) {
        Intrinsics.checkNotNullParameter(var1, "event");
        Intrinsics.checkNotNullParameter(var2, "buffer");
        Intrinsics.checkNotNullParameter(var4, "box");
        Intrinsics.checkNotNullParameter(var5, "color");
        if (var5.getAlpha() > 0) {
            Entry var10000 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
            Entry var12 = var10000;
            float var13 = (float) var4.minX;
            float var14 = (float) var4.minY;
            float var15 = (float) var4.minZ;
            float var16 = (float) var4.maxX;
            float var17 = (float) var4.maxY;
            float var18 = (float) var4.maxZ;
            if (var6) {
                int var19 =
                        RangesKt.coerceIn(
                                MathKt.roundToInt(var5.getAlpha() * var11),
                                var5.getAlpha() > 0 ? 1 : 0,
                                255);
                this.emitSolidBox(
                        var2,
                        var12,
                        var13,
                        var14,
                        var15,
                        var16,
                        var17,
                        var18,
                        new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), var19));
            }

            if (var7) {
                if (var3 != null) {
                    VertexConsumer var20 = var3;
                    boolean var21 = false;
                    INSTANCE.drawLineBox(var1, var20, var4, var5, var9);
                } else {
                    this.emitOutline(
                            var2, var12, var13, var14, var15, var16, var17, var18, var5, var9);
                }
            }

            if (var8) {
                this.emitStriped(
                        var2, var12, var13, var14, var15, var16, var17, var18, var5, var9, var10);
            }
        }
    }

    private final void emitLine(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9,
            float var10) {
        if (!(var10 <= 0.0F)) {
            float var11 = Math.abs(var6 - var3);
            float var12 = Math.abs(var7 - var4);
            float var13 = Math.abs(var8 - var5);
            if (!(var11 <= 0.001F) || !(var12 <= 0.001F) || !(var13 <= 0.001F)) {
                float var14 = Math.max(var10 * 0.005F, 0.002F);
                this.emitSolidBox(
                        var1,
                        var2,
                        Math.min(var3, var6) - (var11 <= 0.001F ? var14 : 0.0F),
                        Math.min(var4, var7) - (var12 <= 0.001F ? var14 : 0.0F),
                        Math.min(var5, var8) - (var13 <= 0.001F ? var14 : 0.0F),
                        Math.max(var3, var6) + (var11 <= 0.001F ? var14 : 0.0F),
                        Math.max(var4, var7) + (var12 <= 0.001F ? var14 : 0.0F),
                        Math.max(var5, var8) + (var13 <= 0.001F ? var14 : 0.0F),
                        var9);
            }
        }
    }

    private final void lineVertexPair(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            Color var12,
            float var13) {
        var1.vertex(var2, var3, var4, var5)
                .color(var12.getRGB())
                .normal(var2, var9, var10, var11)
                .lineWidth(var13);
        var1.vertex(var2, var6, var7, var8)
                .color(var12.getRGB())
                .normal(var2, var9, var10, var11)
                .lineWidth(var13);
    }

    private final void emitStripedLine(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9,
            float var10,
            float var11) {
        if (var11 <= 0.0F) {
            this.emitLine(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
        } else {
            float var12 = var6 - var3;
            float var13 = var7 - var4;
            float var14 = var8 - var5;
            float var15 = (float) Math.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
            if (!(var15 < 0.001F)) {
                float var16 = RangesKt.coerceAtLeast(var11, 0.01F);
                if (var15 <= var16 * 2.0F) {
                    this.emitLine(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
                } else {
                    byte var18 = 2;
                    int var19 = (int) ((var15 + var16) / (var16 * 2.0F));
                    int var17 = Math.max(var18, var19);
                    float var27 = (var15 - var16 * var17) / (var17 - 1);
                    float var28 = var16 + var27;

                    for (int var20 = 0; var20 < var17; var20++) {
                        int var21 = var20;
                        boolean var22 = false;
                        float var23 = var28 * var21;
                        float var24 = var21 == var17 - 1 ? var15 : var23 + var16;
                        float var25 = var23 / var15;
                        float var26 = var24 / var15;
                        INSTANCE.emitLine(
                                var1,
                                var2,
                                var3 + var12 * var25,
                                var4 + var13 * var25,
                                var5 + var14 * var25,
                                var3 + var12 * var26,
                                var4 + var13 * var26,
                                var5 + var14 * var26,
                                var9,
                                var10);
                    }
                }
            }
        }
    }

    private final void vertexQuad(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13,
            float var14,
            Color var15) {
        var1.vertex(var2, var3, var4, var5)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var6, var7, var8)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var9, var10, var11)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var12, var13, var14)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
    }

    private final void emitSolidBox(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        this.vertexQuad(
                var1, var2, var3, var4, var5, var6, var4, var5, var6, var7, var5, var3, var7, var5,
                var9);
        this.vertexQuad(
                var1, var2, var3, var4, var8, var6, var4, var8, var6, var7, var8, var3, var7, var8,
                var9);
        this.vertexQuad(
                var1, var2, var3, var4, var5, var3, var4, var8, var3, var7, var8, var3, var7, var5,
                var9);
        this.vertexQuad(
                var1, var2, var6, var4, var5, var6, var4, var8, var6, var7, var8, var6, var7, var5,
                var9);
        this.vertexQuad(
                var1, var2, var3, var4, var5, var6, var4, var5, var6, var4, var8, var3, var4, var8,
                var9);
        this.vertexQuad(
                var1, var2, var3, var7, var5, var6, var7, var5, var6, var7, var8, var3, var7, var8,
                var9);
    }

    private final void emitStriped(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9,
            float var10,
            float var11) {
        this.emitStripedLine(var1, var2, var3, var4, var5, var6, var4, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var4, var5, var6, var4, var8, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var4, var8, var3, var4, var8, var9, var10, var11);
        this.emitStripedLine(var1, var2, var3, var4, var8, var3, var4, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var3, var7, var5, var6, var7, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var7, var5, var6, var7, var8, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var7, var8, var3, var7, var8, var9, var10, var11);
        this.emitStripedLine(var1, var2, var3, var7, var8, var3, var7, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var3, var4, var5, var3, var7, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var4, var5, var6, var7, var5, var9, var10, var11);
        this.emitStripedLine(var1, var2, var3, var4, var8, var3, var7, var8, var9, var10, var11);
        this.emitStripedLine(var1, var2, var6, var4, var8, var6, var7, var8, var9, var10, var11);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void draw$default(
            BoxRenderer boxRenderer,
            RenderEventData renderEventData,
            VertexConsumer vertexConsumer,
            VertexConsumer vertexConsumer2,
            Box box,
            Color color,
            boolean bl,
            boolean bl2,
            boolean bl3,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            vertexConsumer2 = null;
        }
        if ((n & 0x400) != 0) {
            f3 = 0.25f;
        }
        boxRenderer.draw(
                renderEventData,
                vertexConsumer,
                vertexConsumer2,
                box,
                color,
                bl,
                bl2,
                bl3,
                f,
                f2,
                f3);
    }

    static {
        INSTANCE = new BoxRenderer();
    }
}
