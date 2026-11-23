package kotakbaz.rain.ui.animation;

import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class Easings {
    @NotNull public static final Easings INSTANCE;

    public final float emphasizedDecelerate(float var1) {
        return this.cubicBezier(var1, 0.05F, 0.7F, 0.1F, 1.0F);
    }

    private final float solveCurveX(float var1, float var2, float var3) {
        float var4 = 0.0F;
        var4 = var1;
        byte var5 = 6;

        for (int var6 = 0; var6 < var5; var6++) {
            boolean var8 = false;
            float var9 = INSTANCE.sampleCurveX(var4, var2, var3) - var1;
            if (Math.abs(var9) < 1.0E-5F) {
                return var4;
            }

            float var10 = INSTANCE.sampleCurveDerivativeX(var4, var2, var3);
            if (!(Math.abs(var10) < 1.0E-6F)) {
                var4 -= var9 / var10;
            }
        }

        float var12 = 0.0F;
        float var13 = 1.0F;

        float var7;
        for (var7 = var1; var12 < var13; var7 = (var13 + var12) * 0.5F) {
            float var14 = this.sampleCurveX(var7, var2, var3);
            if (Math.abs(var14 - var1) < 1.0E-5F) {
                return var7;
            }

            if (var1 > var14) {
                var12 = var7;
            } else {
                var13 = var7;
            }
        }

        return var7;
    }

    private final float sampleCurveY(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var1 * var2
                + 3.0F * var4 * var1 * var1 * var3
                + var1 * var1 * var1;
    }

    public final float cubicBezier(float var1, float var2, float var3, float var4, float var5) {
        float var6 = RangesKt.coerceIn(var1, 0.0F, 1.0F);
        float var7 = this.solveCurveX(var6, var2, var4);
        return RangesKt.coerceIn(this.sampleCurveY(var7, var3, var5), 0.0F, 1.0F);
    }

    public final float standardDecelerate(float var1) {
        return this.cubicBezier(var1, 0.0F, 0.0F, 0.0F, 1.0F);
    }

    public final float emphasized(float var1) {
        return this.cubicBezier(var1, 0.2F, 0.0F, 0.0F, 1.0F);
    }

    public final float emphasizedAccelerate(float var1) {
        return this.cubicBezier(var1, 0.3F, 0.0F, 0.8F, 0.15F);
    }

    private final float sampleCurveDerivativeX(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var2
                + 6.0F * var4 * var1 * (var3 - var2)
                + 3.0F * var1 * var1 * (1.0F - var3);
    }

    private final float sampleCurveX(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var1 * var2
                + 3.0F * var4 * var1 * var1 * var3
                + var1 * var1 * var1;
    }

    public final float standard(float var1) {
        return this.cubicBezier(var1, 0.2F, 0.0F, 0.0F, 1.0F);
    }

    public final float linear(float var1) {
        return RangesKt.coerceIn(var1, 0.0F, 1.0F);
    }

    public final float standardAccelerate(float var1) {
        return this.cubicBezier(var1, 0.3F, 0.0F, 1.0F, 1.0F);
    }

    private Easings() {}

    static {
        INSTANCE = new Easings();
    }
}
