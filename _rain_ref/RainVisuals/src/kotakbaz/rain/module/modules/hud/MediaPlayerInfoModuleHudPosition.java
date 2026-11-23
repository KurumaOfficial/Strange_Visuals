package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MediaPlayerInfoModuleHudPosition {
    private float y;
    private float x;

    public MediaPlayerInfoModuleHudPosition(float var1, float var2) {
        this.x = var1;
        this.y = var2;
    }

    public MediaPlayerInfoModuleHudPosition() {
        this(0.0F, 0.0F, 3, null);
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ MediaPlayerInfoModuleHudPosition(
            float f, float f2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 0.0f) : f), (((n & 2) != 0) ? (f2 = 0.0f) : f2));
    }
}
