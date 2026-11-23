package kotakbaz.rain.render.shape;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TexturedSectorRendererState {
    private final float directionX;
    private final float innerHalfAngle;
    private final float centerY;
    private final int textureId;
    private final float innerRadius;
    private final float outerRadius;
    private final float centerX;
    private final float outerHalfAngle;
    private final float directionY;

    public final float component4() {
        return this.innerRadius;
    }

    @NotNull
    public final TexturedSectorRendererState copy(
            int var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9) {
        return new TexturedSectorRendererState(
                var1, var2, var3, var4, var5, var6, var7, var8, var9);
    }

    public final int getTextureId() {
        return this.textureId;
    }

    public final float getOuterRadius() {
        return this.outerRadius;
    }

    public final float getOuterHalfAngle() {
        return this.outerHalfAngle;
    }

    public final float component5() {
        return this.outerRadius;
    }

    public final float component6() {
        return this.directionX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final int component1() {
        return this.textureId;
    }

    public final float getInnerRadius() {
        return this.innerRadius;
    }

    public final float component7() {
        return this.directionY;
    }

    public final float component2() {
        return this.centerX;
    }

    public final float getDirectionY() {
        return this.directionY;
    }

    public final float getDirectionX() {
        return this.directionX;
    }

    public TexturedSectorRendererState(
            int var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9) {
        this.textureId = var1;
        this.centerX = var2;
        this.centerY = var3;
        this.innerRadius = var4;
        this.outerRadius = var5;
        this.directionX = var6;
        this.directionY = var7;
        this.innerHalfAngle = var8;
        this.outerHalfAngle = var9;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TexturedSectorRendererState var2)) {
            return false;
        } else if (this.textureId != var2.textureId) {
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
        } else {
            return Float.compare(this.innerHalfAngle, var2.innerHalfAngle) != 0
                    ? false
                    : Float.compare(this.outerHalfAngle, var2.outerHalfAngle) == 0;
        }
    }

    public final float component9() {
        return this.outerHalfAngle;
    }

    @NotNull
    public String toString() {
        return ""
                + this.textureId
                + this.centerX
                + this.centerY
                + this.innerRadius
                + this.outerRadius
                + this.directionX
                + this.directionY
                + this.innerHalfAngle
                + this.outerHalfAngle;
    }

    public final float component3() {
        return this.centerY;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.textureId);
        var1 = var1 * 31 + Float.hashCode(this.centerX);
        var1 = var1 * 31 + Float.hashCode(this.centerY);
        var1 = var1 * 31 + Float.hashCode(this.innerRadius);
        var1 = var1 * 31 + Float.hashCode(this.outerRadius);
        var1 = var1 * 31 + Float.hashCode(this.directionX);
        var1 = var1 * 31 + Float.hashCode(this.directionY);
        var1 = var1 * 31 + Float.hashCode(this.innerHalfAngle);
        return var1 * 31 + Float.hashCode(this.outerHalfAngle);
    }

    public final float component8() {
        return this.innerHalfAngle;
    }

    public final float getInnerHalfAngle() {
        return this.innerHalfAngle;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TexturedSectorRendererState copy$default(
            TexturedSectorRendererState texturedSectorRendererState,
            int n,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = texturedSectorRendererState.textureId;
        }
        if ((n2 & 2) != 0) {
            f = texturedSectorRendererState.centerX;
        }
        if ((n2 & 4) != 0) {
            f2 = texturedSectorRendererState.centerY;
        }
        if ((n2 & 8) != 0) {
            f3 = texturedSectorRendererState.innerRadius;
        }
        if ((n2 & 0x10) != 0) {
            f4 = texturedSectorRendererState.outerRadius;
        }
        if ((n2 & 0x20) != 0) {
            f5 = texturedSectorRendererState.directionX;
        }
        if ((n2 & 0x40) != 0) {
            f6 = texturedSectorRendererState.directionY;
        }
        if ((n2 & 0x80) != 0) {
            f7 = texturedSectorRendererState.innerHalfAngle;
        }
        if ((n2 & 0x100) != 0) {
            f8 = texturedSectorRendererState.outerHalfAngle;
        }
        return texturedSectorRendererState.copy(n, f, f2, f3, f4, f5, f6, f7, f8);
    }
}
