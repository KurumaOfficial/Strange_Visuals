package kotakbaz.rain.ui.menu.render;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MenuScrollBarRendererState {
    private final float trackHeight;
    private final float trackWidth;
    private final boolean canScroll;
    private final float thumbY;
    private final float trackY;
    private final float thumbHeight;
    private final float trackX;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MenuScrollBarRendererState var2)) {
            return false;
        } else if (Float.compare(this.trackX, var2.trackX) != 0) {
            return false;
        } else if (Float.compare(this.trackY, var2.trackY) != 0) {
            return false;
        } else if (Float.compare(this.trackWidth, var2.trackWidth) != 0) {
            return false;
        } else if (Float.compare(this.trackHeight, var2.trackHeight) != 0) {
            return false;
        } else if (Float.compare(this.thumbY, var2.thumbY) != 0) {
            return false;
        } else {
            return Float.compare(this.thumbHeight, var2.thumbHeight) != 0
                    ? false
                    : this.canScroll == var2.canScroll;
        }
    }

    public final boolean component7() {
        return this.canScroll;
    }

    public final float component4() {
        return this.trackHeight;
    }

    public final float component5() {
        return this.thumbY;
    }

    public final float getThumbY() {
        return this.thumbY;
    }

    public MenuScrollBarRendererState(
            float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        this.trackX = var1;
        this.trackY = var2;
        this.trackWidth = var3;
        this.trackHeight = var4;
        this.thumbY = var5;
        this.thumbHeight = var6;
        this.canScroll = var7;
    }

    public final float component3() {
        return this.trackWidth;
    }

    public final boolean getCanScroll() {
        return this.canScroll;
    }

    @NotNull
    public final MenuScrollBarRendererState copy(
            float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        return new MenuScrollBarRendererState(var1, var2, var3, var4, var5, var6, var7);
    }

    @NotNull
    public String toString() {
        return ""
                + this.trackX
                + this.trackY
                + this.trackWidth
                + this.trackHeight
                + this.thumbY
                + this.thumbHeight
                + this.canScroll;
    }

    public final float component6() {
        return this.thumbHeight;
    }

    public final boolean thumbContains(float var1, float var2) {
        return var1 >= this.trackX
                && var1 <= this.trackX + this.trackWidth
                && var2 >= this.thumbY
                && var2 <= this.thumbY + this.thumbHeight;
    }

    public final float getTrackY() {
        return this.trackY;
    }

    public final float component1() {
        return this.trackX;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.trackX);
        var1 = var1 * 31 + Float.hashCode(this.trackY);
        var1 = var1 * 31 + Float.hashCode(this.trackWidth);
        var1 = var1 * 31 + Float.hashCode(this.trackHeight);
        var1 = var1 * 31 + Float.hashCode(this.thumbY);
        var1 = var1 * 31 + Float.hashCode(this.thumbHeight);
        return var1 * 31 + Boolean.hashCode(this.canScroll);
    }

    public final boolean contains(float var1, float var2) {
        return var1 >= this.trackX
                && var1 <= this.trackX + this.trackWidth
                && var2 >= this.trackY
                && var2 <= this.trackY + this.trackHeight;
    }

    public final float getTrackX() {
        return this.trackX;
    }

    public final float getTrackHeight() {
        return this.trackHeight;
    }

    public final float getTrackWidth() {
        return this.trackWidth;
    }

    public final float component2() {
        return this.trackY;
    }

    public final float getThumbHeight() {
        return this.thumbHeight;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MenuScrollBarRendererState copy$default(
            MenuScrollBarRendererState menuScrollBarRendererState,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = menuScrollBarRendererState.trackX;
        }
        if ((n & 2) != 0) {
            f2 = menuScrollBarRendererState.trackY;
        }
        if ((n & 4) != 0) {
            f3 = menuScrollBarRendererState.trackWidth;
        }
        if ((n & 8) != 0) {
            f4 = menuScrollBarRendererState.trackHeight;
        }
        if ((n & 0x10) != 0) {
            f5 = menuScrollBarRendererState.thumbY;
        }
        if ((n & 0x20) != 0) {
            f6 = menuScrollBarRendererState.thumbHeight;
        }
        if ((n & 0x40) != 0) {
            bl = menuScrollBarRendererState.canScroll;
        }
        return menuScrollBarRendererState.copy(f, f2, f3, f4, f5, f6, bl);
    }
}
