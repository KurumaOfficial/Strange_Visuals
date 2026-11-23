package kotakbaz.rain.ui.animation;

import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public final class ScrollingText {
    private float paddingBetweenTexts;
    private long durationMs;
    @Deprecated public static final float EPSILON = 0.001F;
    private long pauseMs;
    @NotNull private static final ScrollingTextCompanion Companion;
    private long lastCleanupMs;
    @Deprecated public static final long RETURN_ANIMATION_MS = 220L;
    @NotNull private final HashMap<Integer, ScrollingTextScrollState> states;
    @Deprecated public static final long CLEANUP_INTERVAL_MS = 2000L;
    @NotNull private final Vector3f scratchPos;
    private long fadeTransitionMs;
    @Deprecated public static final long STATE_TTL_MS = 15000L;

    private final float toTransformedX(float var1) {
        this.scratchPos.set(var1, 0.0F, 0.0F);
        RenderMatrices.INSTANCE.transformPosition(this.scratchPos);
        return this.scratchPos.x;
    }

    private final int stateKey(String var1, float var2, float var3, float var4, float var5) {
        int var6 = var1.hashCode();
        var6 = 31 * var6 + Float.floatToIntBits(var2);
        var6 = 31 * var6 + Float.floatToIntBits(var3);
        var6 = 31 * var6 + Float.floatToIntBits(var4);
        return 31 * var6 + Float.floatToIntBits(var5);
    }

    public final void setDurationMs(long var1) {
        this.durationMs = var1;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    private final float updateOffset(
            ScrollingTextScrollState var1, boolean var2, float var3, long var4, float var6) {
        long var7 = var1.getLastUpdateNs();
        var1.setLastUpdateNs(var4);
        var1.setWrappedThisFrame(false);
        if (var3 <= 0.0F) {
            var1.setOffset(0.0F);
            var1.setHovered(var2);
            return 0.0F;
        }

        float var9 = var7 == 0L ? 0.0F : Math.max(0.0F, (float) (var4 - var7) / 1.0E9F);
        float var10 = RangesKt.coerceAtLeast((float) this.durationMs * var6, 1.0F) / 1000.0F;
        float var11 = var10 <= 0.0F ? var3 : var3 / var10;
        if (var2) {
            if (!var1.getHovered()) {
                var1.getReturnAnimation().snap(var1.getOffset());
                if (this.pauseMs > 0L && var1.getOffset() <= 0.001F) {
                    var1.setPauseUntilNs(var4 + this.pauseMs * 1000000L);
                }
            }

            if (var4 >= var1.getPauseUntilNs()) {
                var1.setPauseUntilNs(0L);
                var1.setOffset(var1.getOffset() + var11 * var9);

                while (var1.getOffset() >= var3) {
                    var1.setOffset(var1.getOffset() - var3);
                    var1.setWrappedThisFrame(true);
                    if (this.pauseMs > 0L) {
                        var1.setOffset(0.0F);
                        var1.setPauseUntilNs(var4 + this.pauseMs * 1000000L);
                        break;
                    }
                }
            }
        } else {
            if (var1.getHovered()) {
                var1.getReturnAnimation().snap(var1.getOffset());
                var1.getReturnAnimation().run(0.0, 220L, LegacyEasing.SINE_OUT);
            }

            var1.getReturnAnimation().update();
            var1.setOffset(var1.getReturnAnimation().get());
            if (Math.abs(var1.getOffset()) < 0.001F) {
                var1.setOffset(0.0F);
            }
        }

        float var10001;
        if (var1.getOffset() <= 0.001F) {
            var10001 = 0.0F;
        } else if (this.fadeTransitionMs <= 0L) {
            var10001 = 1.0F;
        } else {
            float var12 =
                    RangesKt.coerceAtLeast(var11 * (float) this.fadeTransitionMs / 1000.0F, 0.001F);
            float var13 = var1.getOffset() / var12;
            float var14 = RangesKt.coerceAtLeast(var3 - var1.getOffset(), 0.0F) / var12;
            var10001 = RangesKt.coerceIn(Math.min(var13, var14), 0.0F, 1.0F);
        }

        var1.setLeftFadeBlend(var10001);
        var1.setHovered(var2);
        return var1.getOffset();
    }

    public final long getFadeTransitionMs() {
        return this.fadeTransitionMs;
    }

    public ScrollingText() {
        this(0L, 0L, 0L, 7, null);
    }

    public final void draw(
            @NotNull MsdfFont var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            boolean var7,
            @NotNull String var8,
            float var9,
            @NotNull Function1<? super Float, Unit> var10) {
        Intrinsics.checkNotNullParameter(var1, "font");
        Intrinsics.checkNotNullParameter(var8, "key");
        Intrinsics.checkNotNullParameter(var10, "renderer");
        if (!(var2 <= 0.0F) && !(var6 <= 0.0F)) {
            if (var2 <= var6) {
                var1.resetFade();
                var10.invoke(var3);
            } else {
                float var11 = RangesKt.coerceAtLeast(var9, 0.01F);
                long var12 = System.nanoTime();
                long var14 = var12 / 1000000L;
                float var16 = var2 + Math.max(var5, this.paddingBetweenTexts * var11);
                ScrollingTextScrollState var17 = this.getState(var8, var3, var4, var6, var5, var14);
                float var18 = this.updateOffset(var17, var7, var16, var12, var11);
                float var19 = var17.getLeftFadeBlend();
                boolean var20 = var19 > 0.001F;
                float var21 = var3;
                float var22 = var3 + var6;
                float var23 = Math.max(var5, this.paddingBetweenTexts * var11);
                float var24 = var3 - var18;
                if (this.intersects(var24, var2, var21, var22, var23)) {
                    ScrollingText var25 = this;
                    MsdfFont var26 = var1;
                    float var27 = var3;
                    float var28 = var6;
                    boolean var29 = var20;
                    float var30 = var19;
                    float var31 = var11;
                    boolean var32 = false;
                    float var33 = var25.toTransformedX(var27);
                    float var34 = var25.toTransformedX(var27 + var28);
                    if (var33 > var34) {
                        float var35 = var33;
                        var33 = var34;
                        var34 = var35;
                    }

                    float var58 = var34 - var33;
                    float var36 = 3.0F * var31;
                    float var37 = 10.0F * var31;
                    float var38 = Math.max(var36, Math.min(var58 * 0.14F, var37));
                    float var39 = var29 ? var38 * var30 : 0.0F;
                    if (var29) {
                        var26.setFade(var33, var34, var39, var38);
                    } else {
                        var26.setFade(var33, var34, 0.0F, var38);
                    }

                    try {
                        boolean var40 = false;
                        var10.invoke(var24);
                    } finally {
                        var26.resetFade();
                    }
                }

                if (var7 && var16 > 0.0F) {
                    float var48 = var24 + var16;
                    if (this.intersects(var48, var2, var21, var22, var23)) {
                        ScrollingText var49 = this;
                        MsdfFont var50 = var1;
                        float var51 = var3;
                        float var52 = var6;
                        boolean var53 = var20;
                        float var54 = var19;
                        float var55 = var11;
                        boolean var56 = false;
                        float var57 = var49.toTransformedX(var51);
                        float var59 = var49.toTransformedX(var51 + var52);
                        if (var57 > var59) {
                            float var60 = var57;
                            var57 = var59;
                            var59 = var60;
                        }

                        float var61 = var59 - var57;
                        float var62 = 3.0F * var55;
                        float var63 = 10.0F * var55;
                        float var64 = Math.max(var62, Math.min(var61 * 0.14F, var63));
                        float var65 = var53 ? var64 * var54 : 0.0F;
                        if (var53) {
                            var50.setFade(var57, var59, var65, var64);
                        } else {
                            var50.setFade(var57, var59, 0.0F, var64);
                        }

                        try {
                            boolean var41 = false;
                            var10.invoke(var48);
                        } finally {
                            var50.resetFade();
                        }
                    }
                }

                this.cleanupStates(var14);
            }
        }
    }

    private final boolean intersects(float var1, float var2, float var3, float var4, float var5) {
        return var1 < var4 + var5 && var1 + var2 > var3 - var5;
    }

    public ScrollingText(long var1, long var3, long var5) {
        this.durationMs = var1;
        this.pauseMs = var3;
        this.fadeTransitionMs = var5;
        this.states = new HashMap();
        this.scratchPos = new Vector3f();
        this.paddingBetweenTexts = 12.0F;
    }

    public final long getPauseMs() {
        return this.pauseMs;
    }

    public final void draw(
            @NotNull MsdfFont var1,
            @NotNull String var2,
            float var3,
            float var4,
            float var5,
            @NotNull Color var6,
            float var7,
            boolean var8,
            float var9) {
        Intrinsics.checkNotNullParameter(var1, "font");
        Intrinsics.checkNotNullParameter(var2, "text");
        Intrinsics.checkNotNullParameter(var6, "color");
        if (((CharSequence) var2).length() != 0 && !(var7 <= 0.0F)) {
            float var10 = MsdfFont.getWidth$default(var1, var2, var5, 0.0F, 4, null);
            if (!(var10 <= var7) && !(var7 <= 0.0F)) {
                float var11 = RangesKt.coerceAtLeast(var9, 0.01F);
                long var12 = System.nanoTime();
                long var14 = var12 / 1000000L;
                float var16 = var10 + Math.max(var5, this.paddingBetweenTexts * var11);
                ScrollingTextScrollState var17 = this.getState(var2, var3, var4, var7, var5, var14);
                float var18 = this.updateOffset(var17, var8, var16, var12, var11);
                float var19 = var17.getLeftFadeBlend();
                boolean var20 = var19 > 0.001F;
                float var21 = var3;
                float var22 = var3 + var7;
                float var23 = Math.max(var5, this.paddingBetweenTexts * var11);
                float var24 = var3 - var18;
                if (this.intersects(var24, var10, var21, var22, var23)) {
                    this.drawSingle(
                            var1, var2, var24, var4, var5, var6, var3, var7, var20, var19, var11);
                }

                if (var8 && var16 > 0.0F) {
                    float var25 = var24 + var16;
                    if (this.intersects(var25, var10, var21, var22, var23)) {
                        this.drawSingle(
                                var1, var2, var25, var4, var5, var6, var3, var7, var20, var19,
                                var11);
                    }
                }

                this.cleanupStates(var14);
            } else {
                var1.resetFade();
                MsdfFont.drawText$default(
                        var1, var2, var3, var4, var5, var6, 0.0F, 0.0F, 0.0F, 0, 0.0F, 992, null);
            }
        }
    }

    public final void setFadeTransitionMs(long var1) {
        this.fadeTransitionMs = var1;
    }

    private final void drawSingle(
            MsdfFont var1,
            String var2,
            float var3,
            float var4,
            float var5,
            Color var6,
            float var7,
            float var8,
            boolean var9,
            float var10,
            float var11) {
        ScrollingText var12 = this;
        MsdfFont var13 = var1;
        float var14 = var7;
        float var15 = var8;
        boolean var16 = var9;
        float var17 = var10;
        float var18 = var11;
        boolean var19 = false;
        float var20 = var12.toTransformedX(var14);
        float var21 = var12.toTransformedX(var14 + var15);
        if (var20 > var21) {
            float var22 = var20;
            var20 = var21;
            var21 = var22;
        }

        float var30 = var21 - var20;
        float var23 = 3.0F * var18;
        float var24 = 10.0F * var18;
        float var25 = Math.max(var23, Math.min(var30 * 0.14F, var24));
        float var26 = var16 ? var25 * var17 : 0.0F;
        if (var16) {
            var13.setFade(var20, var21, var26, var25);
        } else {
            var13.setFade(var20, var21, 0.0F, var25);
        }

        try {
            boolean var27 = false;
            MsdfFont.drawText$default(
                    var1, var2, var3, var4, var5, var6, 0.0F, 0.0F, 0.0F, 0, 0.0F, 992, null);
        } finally {
            var13.resetFade();
        }
    }

    public final void setPauseMs(long var1) {
        this.pauseMs = var1;
    }

    private final void drawWithFade(
            MsdfFont var1,
            float var2,
            float var3,
            boolean var4,
            float var5,
            float var6,
            Function0<Unit> var7) {
        boolean var8 = false;
        float var9 = this.toTransformedX(var2);
        float var10 = this.toTransformedX(var2 + var3);
        if (var9 > var10) {
            float var11 = var9;
            var9 = var10;
            var10 = var11;
        }

        float var19 = var10 - var9;
        float var12 = 3.0F * var6;
        float var13 = 10.0F * var6;
        float var14 = Math.max(var12, Math.min(var19 * 0.14F, var13));
        float var15 = var4 ? var14 * var5 : 0.0F;
        if (var4) {
            var1.setFade(var9, var10, var15, var14);
        } else {
            var1.setFade(var9, var10, 0.0F, var14);
        }

        try {
            var7.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            var1.resetFade();
            InlineMarker.finallyEnd(1);
        }
    }

    private final void cleanupStates(long var1) {
        if (!this.states.isEmpty()) {
            if (var1 - this.lastCleanupMs >= 2000L) {
                this.lastCleanupMs = var1;
                Iterator var3 = this.states.entrySet().iterator();

                while (var3.hasNext()) {
                    Object var10000 = var3.next();
                    Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
                    Entry var4 = (Entry) var10000;
                    if (var1 - ((ScrollingTextScrollState) var4.getValue()).getLastSeenMs()
                            > 15000L) {
                        var3.remove();
                    }
                }
            }
        }
    }

    private final ScrollingTextScrollState getState(
            String var1, float var2, float var3, float var4, float var5, long var6) {
        int var8 = this.stateKey(var1, var2, var3, var4, var5);
        Map var10 = (Map) this.states;
        Integer var11 = var8;
        boolean var12 = false;
        Object var13 = var10.get(var11);
        Object var10000;
        if (var13 == null) {
            boolean var14 = false;
            ScrollingTextScrollState var15 = new ScrollingTextScrollState();
            var10.put(var11, var15);
            var10000 = var15;
        } else {
            var10000 = var13;
        }

        ScrollingTextScrollState var9 = (ScrollingTextScrollState) var10000;
        var9.setLastSeenMs(var6);
        return var9;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void draw$default(
            ScrollingText scrollingText,
            MsdfFont msdfFont,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl,
            String string,
            float f6,
            Function1 function1,
            int n,
            Object object) {
        if ((n & 0x100) != 0) {
            f6 = 1.0f;
        }
        scrollingText.draw(msdfFont, f, f2, f3, f4, f5, bl, string, f6, function1);
    }

    public static /* synthetic */ void draw$default(
            ScrollingText scrollingText,
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            Color color,
            float f4,
            boolean bl,
            float f5,
            int n,
            Object object) {
        if ((n & 0x100) != 0) {
            f5 = 1.0f;
        }
        scrollingText.draw(msdfFont, string, f, f2, f3, color, f4, bl, f5);
    }

    public /* synthetic */ ScrollingText(
            long l, long l2, long l3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (((n & 1) != 0) ? (l = 3000L) : l),
                (((n & 2) != 0) ? (l2 = 0L) : l2),
                (((n & 4) != 0) ? (l3 = 0L) : l3));
    }

    static {
        Companion = new ScrollingTextCompanion(null);
    }
}
