package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class WatermarkModuleWatermarkLayout {
    private float centerBackgroundX;
    private float leftProgress;
    private float x;
    private float leftX;
    private float centerX;
    private float roleX;
    private float y;
    private float rightX;
    private float pingX;
    private float fpsX;
    private float timeX;
    private float centerWidth;
    private float width;
    private float height;

    public final float getCenterWidth() {
        return this.centerWidth;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    public final float getCenterBackgroundX() {
        return this.centerBackgroundX;
    }

    public final void setCenterBackgroundX(float var1) {
        this.centerBackgroundX = var1;
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final void setRightX(float var1) {
        this.rightX = var1;
    }

    public final void setTimeX(float var1) {
        this.timeX = var1;
    }

    public final float getPingX() {
        return this.pingX;
    }

    public final void setFpsX(float var1) {
        this.fpsX = var1;
    }

    public final float getLeftX() {
        return this.leftX;
    }

    public final void setLeftX(float var1) {
        this.leftX = var1;
    }

    public final float getFpsX() {
        return this.fpsX;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setRoleX(float var1) {
        this.roleX = var1;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getRightX() {
        return this.rightX;
    }

    public final void setCenterX(float var1) {
        this.centerX = var1;
    }

    public final float getY() {
        return this.y;
    }

    public final void setLeftProgress(float var1) {
        this.leftProgress = var1;
    }

    public final float getLeftProgress() {
        return this.leftProgress;
    }

    public WatermarkModuleWatermarkLayout() {
        this(
                0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F,
                16383, null);
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getRoleX() {
        return this.roleX;
    }

    public final float getTimeX() {
        return this.timeX;
    }

    public WatermarkModuleWatermarkLayout(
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
            float var11,
            float var12,
            float var13,
            float var14) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
        this.leftX = var5;
        this.rightX = var6;
        this.centerX = var7;
        this.centerBackgroundX = var8;
        this.centerWidth = var9;
        this.roleX = var10;
        this.pingX = var11;
        this.fpsX = var12;
        this.timeX = var13;
        this.leftProgress = var14;
    }

    public final float getX() {
        return this.x;
    }

    public final void setCenterWidth(float var1) {
        this.centerWidth = var1;
    }

    public final void setPingX(float var1) {
        this.pingX = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ WatermarkModuleWatermarkLayout(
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
            float f12,
            float f13,
            float f14,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (((n & 1) != 0) ? (f = 0.0f) : f),
                (((n & 2) != 0) ? (f2 = 0.0f) : f2),
                (((n & 4) != 0) ? (f3 = 0.0f) : f3),
                (((n & 8) != 0) ? (f4 = 0.0f) : f4),
                (((n & 0x10) != 0) ? (f5 = 0.0f) : f5),
                (((n & 0x20) != 0) ? (f6 = 0.0f) : f6),
                (((n & 0x40) != 0) ? (f7 = 0.0f) : f7),
                (((n & 0x80) != 0) ? (f8 = 0.0f) : f8),
                (((n & 0x100) != 0) ? (f9 = 0.0f) : f9),
                (((n & 0x200) != 0) ? (f10 = 0.0f) : f10),
                (((n & 0x400) != 0) ? (f11 = 0.0f) : f11),
                (((n & 0x800) != 0) ? (f12 = 0.0f) : f12),
                (((n & 0x1000) != 0) ? (f13 = 0.0f) : f13),
                (((n & 0x2000) != 0) ? (f14 = 0.0f) : f14));
    }
}
