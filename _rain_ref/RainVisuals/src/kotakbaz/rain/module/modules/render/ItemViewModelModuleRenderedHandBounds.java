package kotakbaz.rain.module.modules.render;

import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public final class ItemViewModelModuleRenderedHandBounds {
    private double jacobianXY;
    private double maxX;
    private double minX;
    private double jacobianYY;
    private double minY;
    private double jacobianXX;
    private double centerX;
    private float settingX;
    private double centerY;
    private boolean offsetBaseReady;
    private double jacobianYX;
    @NotNull private final Matrix4f offsetBasePose = new Matrix4f();
    private long updatedAt = Long.MIN_VALUE;
    private float settingY;
    private double maxY;

    public final double getMaxX() {
        return this.maxX;
    }

    public final void setJacobianXX(double var1) {
        this.jacobianXX = var1;
    }

    public final double getMinY() {
        return this.minY;
    }

    public final void setMaxX(double var1) {
        this.maxX = var1;
    }

    public final void update(
            double var1,
            double var3,
            double var5,
            double var7,
            double var9,
            double var11,
            double var13,
            double var15,
            double var17,
            double var19,
            float var21,
            float var22) {
        this.minX = var1;
        this.minY = var3;
        this.maxX = var5;
        this.maxY = var7;
        this.centerX = var9;
        this.centerY = var11;
        this.jacobianXX = var13;
        this.jacobianXY = var15;
        this.jacobianYX = var17;
        this.jacobianYY = var19;
        this.settingX = var21;
        this.settingY = var22;
        this.updatedAt = System.nanoTime();
    }

    public final double getJacobianXX() {
        return this.jacobianXX;
    }

    public final void setJacobianYY(double var1) {
        this.jacobianYY = var1;
    }

    public final double getJacobianXY() {
        return this.jacobianXY;
    }

    public final void setOffsetBaseReady(boolean var1) {
        this.offsetBaseReady = var1;
    }

    public final void setMinY(double var1) {
        this.minY = var1;
    }

    public final void setSettingY(float var1) {
        this.settingY = var1;
    }

    public final void setJacobianXY(double var1) {
        this.jacobianXY = var1;
    }

    public final boolean isFresh() {
        if (this.updatedAt != Long.MIN_VALUE) {
            long var1 = System.nanoTime() - this.updatedAt;
            if (0L <= var1 ? var1 < 250000001L : false) {
                return true;
            }
        }

        return false;
    }

    public final float getSettingX() {
        return this.settingX;
    }

    public final double getJacobianYX() {
        return this.jacobianYX;
    }

    public final void setCenterY(double var1) {
        this.centerY = var1;
    }

    public final double getMaxY() {
        return this.maxY;
    }

    public final double getJacobianYY() {
        return this.jacobianYY;
    }

    public final double getMinX() {
        return this.minX;
    }

    public final void invalidate() {
        this.offsetBaseReady = false;
        this.updatedAt = Long.MIN_VALUE;
    }

    public final void setCenterX(double var1) {
        this.centerX = var1;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final void setUpdatedAt(long var1) {
        this.updatedAt = var1;
    }

    @NotNull
    public final Matrix4f getOffsetBasePose() {
        return this.offsetBasePose;
    }

    public final double getCenterX() {
        return this.centerX;
    }

    public final void setSettingX(float var1) {
        this.settingX = var1;
    }

    public final float getSettingY() {
        return this.settingY;
    }

    public final boolean getOffsetBaseReady() {
        return this.offsetBaseReady;
    }

    public ItemViewModelModuleRenderedHandBounds() {}

    public final void setMinX(double var1) {
        this.minX = var1;
    }

    public final double getCenterY() {
        return this.centerY;
    }

    public final void setMaxY(double var1) {
        this.maxY = var1;
    }

    public final void setJacobianYX(double var1) {
        this.jacobianYX = var1;
    }
}
