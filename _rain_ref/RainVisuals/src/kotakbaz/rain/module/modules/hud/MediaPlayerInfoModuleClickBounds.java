package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MediaPlayerInfoModuleClickBounds {
    private float y;
    private float height;
    private float x;
    private float width;

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final float getY() {
        return this.y;
    }

    public MediaPlayerInfoModuleClickBounds() {
        this(0.0F, 0.0F, 0.0F, 0.0F, 15, null);
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final boolean contains(float var1, float var2) {
        return var1 >= this.x
                && var2 >= this.y
                && var1 <= this.x + this.width
                && var2 <= this.y + this.height;
    }

    public final void set(float var1, float var2, float var3, float var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final float getX() {
        return this.x;
    }

    public MediaPlayerInfoModuleClickBounds(float var1, float var2, float var3, float var4) {
        super();
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ MediaPlayerInfoModuleClickBounds(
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
}
