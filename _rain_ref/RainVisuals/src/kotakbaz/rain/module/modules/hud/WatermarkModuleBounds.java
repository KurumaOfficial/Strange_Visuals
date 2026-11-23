package kotakbaz.rain.module.modules.hud;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WatermarkModuleBounds {
    private float width;
    private float height;
    private float x;
    private float y;

    public final float component1() {
        return this.x;
    }

    @NotNull
    public final WatermarkModuleBounds copy(float var1, float var2, float var3, float var4) {
        return new WatermarkModuleBounds(var1, var2, var3, var4);
    }

    public final float component2() {
        return this.y;
    }

    public final float getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WatermarkModuleBounds var2)) {
            return false;
        } else if (Float.compare(this.x, var2.x) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else {
            return Float.compare(this.width, var2.width) != 0
                    ? false
                    : Float.compare(this.height, var2.height) == 0;
        }
    }

    public WatermarkModuleBounds(float var1, float var2, float var3, float var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final float getCenterX() {
        return this.x + this.width / 2.0F;
    }

    public final float component4() {
        return this.height;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final float component3() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    public final float getHeight() {
        return this.height;
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y + this.width + this.height;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WatermarkModuleBounds copy$default(
            WatermarkModuleBounds watermarkModuleBounds,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = watermarkModuleBounds.x;
        }
        if ((n & 2) != 0) {
            f2 = watermarkModuleBounds.y;
        }
        if ((n & 4) != 0) {
            f3 = watermarkModuleBounds.width;
        }
        if ((n & 8) != 0) {
            f4 = watermarkModuleBounds.height;
        }
        return watermarkModuleBounds.copy(f, f2, f3, f4);
    }
}
