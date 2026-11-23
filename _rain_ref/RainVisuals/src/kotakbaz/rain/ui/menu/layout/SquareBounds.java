package kotakbaz.rain.ui.menu.layout;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SquareBounds {
    private final float x;
    private final float width;
    private final float height;
    private final float y;

    @NotNull
    public final SquareBounds copy(float var1, float var2, float var3, float var4) {
        return new SquareBounds(var1, var2, var3, var4);
    }

    public final float component3() {
        return this.width;
    }

    public final float getSize() {
        return this.height;
    }

    public SquareBounds(float var1, float var2, float var3, float var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float component4() {
        return this.height;
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y + this.width + this.height;
    }

    public final float getX() {
        return this.x;
    }

    public final float component1() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof SquareBounds var2)) {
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

    public final float getHeight() {
        return this.height;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    public final float component2() {
        return this.y;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ SquareBounds copy$default(
            SquareBounds squareBounds,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = squareBounds.x;
        }
        if ((n & 2) != 0) {
            f2 = squareBounds.y;
        }
        if ((n & 4) != 0) {
            f3 = squareBounds.width;
        }
        if ((n & 8) != 0) {
            f4 = squareBounds.height;
        }
        return squareBounds.copy(f, f2, f3, f4);
    }
}
