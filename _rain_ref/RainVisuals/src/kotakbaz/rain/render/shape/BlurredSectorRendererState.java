package kotakbaz.rain.render.shape;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlurredSectorRendererState {
    private final float shadowBlur;
    private final float innerHalfAngle;
    private final float outerRadius;
    private final float centerX;
    private final float shadowSpread;
    private final float centerY;
    private final float outerHalfAngle;
    private final float directionY;
    private final float innerRadius;
    private final float mix;
    private final float directionX;

    public final float getShadowBlur() {
        return this.shadowBlur;
    }

    public BlurredSectorRendererState(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11) {
        this.mix = var1;
        this.centerX = var2;
        this.centerY = var3;
        this.innerRadius = var4;
        this.outerRadius = var5;
        this.directionX = var6;
        this.directionY = var7;
        this.innerHalfAngle = var8;
        this.outerHalfAngle = var9;
        this.shadowBlur = var10;
        this.shadowSpread = var11;
    }

    public final float component4() {
        return this.innerRadius;
    }

    public final float getInnerRadius() {
        return this.innerRadius;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    @NotNull
    public String toString() {
        return ""
                + this.mix
                + this.centerX
                + this.centerY
                + this.innerRadius
                + this.outerRadius
                + this.directionX
                + this.directionY
                + this.innerHalfAngle
                + this.outerHalfAngle
                + this.shadowBlur
                + this.shadowSpread;
    }

    public final float getMix() {
        return this.mix;
    }

    public final float component2() {
        return this.centerX;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.mix);
        var1 = var1 * 31 + Float.hashCode(this.centerX);
        var1 = var1 * 31 + Float.hashCode(this.centerY);
        var1 = var1 * 31 + Float.hashCode(this.innerRadius);
        var1 = var1 * 31 + Float.hashCode(this.outerRadius);
        var1 = var1 * 31 + Float.hashCode(this.directionX);
        var1 = var1 * 31 + Float.hashCode(this.directionY);
        var1 = var1 * 31 + Float.hashCode(this.innerHalfAngle);
        var1 = var1 * 31 + Float.hashCode(this.outerHalfAngle);
        var1 = var1 * 31 + Float.hashCode(this.shadowBlur);
        return var1 * 31 + Float.hashCode(this.shadowSpread);
    }

    public final float getDirectionY() {
        return this.directionY;
    }

    public final float getShadowSpread() {
        return this.shadowSpread;
    }

    public final float component1() {
        return this.mix;
    }

    public final float component6() {
        return this.directionX;
    }

    public final float getOuterHalfAngle() {
        return this.outerHalfAngle;
    }

    public final float component11() {
        return this.shadowSpread;
    }

    public final float component8() {
        return this.innerHalfAngle;
    }

    @NotNull
    public final BlurredSectorRendererState copy(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11) {
        return new BlurredSectorRendererState(
                var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    public final float component9() {
        return this.outerHalfAngle;
    }

    public final float getDirectionX() {
        return this.directionX;
    }

    public final float getOuterRadius() {
        return this.outerRadius;
    }

    public final float getInnerHalfAngle() {
        return this.innerHalfAngle;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof BlurredSectorRendererState var2)) {
            return false;
        } else if (Float.compare(this.mix, var2.mix) != 0) {
            return false;
        } else if (Float.compare(this.centerX, var2.centerX) != 0) {
            return false;
        } else if (Float.compare(this.centerY, var2.centerY) != 0) {
            return false;
        } else if (Float.compare(this.innerRadius, var2.innerRadius) != 0) {
            return false;
        } else if (Float.compare(this.outerRadius, var2.outerRadius) != 0) {
            return false;
        } else if (Float.compare(this.directionX, var2.directionX) != 0) {
            return false;
        } else if (Float.compare(this.directionY, var2.directionY) != 0) {
            return false;
        } else if (Float.compare(this.innerHalfAngle, var2.innerHalfAngle) != 0) {
            return false;
        } else if (Float.compare(this.outerHalfAngle, var2.outerHalfAngle) != 0) {
            return false;
        } else {
            return Float.compare(this.shadowBlur, var2.shadowBlur) != 0
                    ? false
                    : Float.compare(this.shadowSpread, var2.shadowSpread) == 0;
        }
    }

    public final float component10() {
        return this.shadowBlur;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float component3() {
        return this.centerY;
    }

    public final float component5() {
        return this.outerRadius;
    }

    public final float component7() {
        return this.directionY;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ BlurredSectorRendererState copy$default(
            BlurredSectorRendererState blurredSectorRendererState,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = blurredSectorRendererState.mix;
        }
        if ((n & 2) != 0) {
            f2 = blurredSectorRendererState.centerX;
        }
        if ((n & 4) != 0) {
            f3 = blurredSectorRendererState.centerY;
        }
        if ((n & 8) != 0) {
            f4 = blurredSectorRendererState.innerRadius;
        }
        if ((n & 0x10) != 0) {
            f5 = blurredSectorRendererState.outerRadius;
        }
        if ((n & 0x20) != 0) {
            f6 = blurredSectorRendererState.directionX;
        }
        if ((n & 0x40) != 0) {
            f7 = blurredSectorRendererState.directionY;
        }
        if ((n & 0x80) != 0) {
            f8 = blurredSectorRendererState.innerHalfAngle;
        }
        if ((n & 0x100) != 0) {
            f9 = blurredSectorRendererState.outerHalfAngle;
        }
        if ((n & 0x200) != 0) {
            f10 = blurredSectorRendererState.shadowBlur;
        }
        if ((n & 0x400) != 0) {
            f11 = blurredSectorRendererState.shadowSpread;
        }
        return blurredSectorRendererState.copy(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11);
    }
}
