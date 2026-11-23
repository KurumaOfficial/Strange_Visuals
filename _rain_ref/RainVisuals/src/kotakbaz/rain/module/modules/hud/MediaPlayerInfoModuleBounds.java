package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MediaPlayerInfoModuleBounds {
    private float height;
    private float x;
    private float y;
    private float width;

    public final void setX(float var1) {
        this.x = var1;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MediaPlayerInfoModuleBounds var2)) {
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

    public final float component3() {
        return this.width;
    }

    public MediaPlayerInfoModuleBounds() {
        this(0.0F, 0.0F, 0.0F, 0.0F, 15, null);
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public MediaPlayerInfoModuleBounds(float var1, float var2, float var3, float var4) {
        super();
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final float component1() {
        return this.x;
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

    public final float getWidth() {
        return this.width;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    @NotNull
    public final MediaPlayerInfoModuleBounds copy(float var1, float var2, float var3, float var4) {
        return new MediaPlayerInfoModuleBounds(var1, var2, var3, var4);
    }

    public final float getCenterX() {
        return this.x + this.width / 2.0F;
    }

    public final float component2() {
        return this.y;
    }

    public final void set(float var1, float var2, float var3, float var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final void clear() {
        this.x = 0.0F;
        this.y = 0.0F;
        this.width = 0.0F;
        this.height = 0.0F;
    }

    public final float component4() {
        return this.height;
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y + this.width + this.height;
    }

    public final float getX() {
        return this.x;
    }

    public final float getHeight() {
        return this.height;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ MediaPlayerInfoModuleBounds(
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (((n & 1) != 0) ? (f = 0.0f) : f),
                (((n & 2) != 0) ? (f2 = 0.0f) : f2),
                (((n & 4) != 0) ? (f3 = 0.0f) : f3),
                (((n & 8) != 0) ? (f4 = 0.0f) : f4));
    }

    public static /* synthetic */ MediaPlayerInfoModuleBounds copy$default(
            MediaPlayerInfoModuleBounds mediaPlayerInfoModuleBounds,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = mediaPlayerInfoModuleBounds.x;
        }
        if ((n & 2) != 0) {
            f2 = mediaPlayerInfoModuleBounds.y;
        }
        if ((n & 4) != 0) {
            f3 = mediaPlayerInfoModuleBounds.width;
        }
        if ((n & 8) != 0) {
            f4 = mediaPlayerInfoModuleBounds.height;
        }
        return mediaPlayerInfoModuleBounds.copy(f, f2, f3, f4);
    }
}
