package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public final class ItemViewModelModuleProjectedBounds {
    private double maxX;
    private double maxY;
    private double minY;
    private double minX = Double.POSITIVE_INFINITY;

    public final double getCenterX() {
        return (this.minX + this.maxX) * 0.5;
    }

    public final double getMinY() {
        return this.minY;
    }

    public final void setMaxX(double var1) {
        this.maxX = var1;
    }

    public final double getMaxY() {
        return this.maxY;
    }

    public final boolean isValid() {
        return Math.abs(this.minX) <= Double.MAX_VALUE
                && Math.abs(this.minY) <= Double.MAX_VALUE
                && Math.abs(this.maxX) <= Double.MAX_VALUE
                && Math.abs(this.maxY) <= Double.MAX_VALUE;
    }

    public ItemViewModelModuleProjectedBounds() {
        this.minY = Double.POSITIVE_INFINITY;
        this.maxX = Double.NEGATIVE_INFINITY;
        this.maxY = Double.NEGATIVE_INFINITY;
    }

    public final void include(@NotNull Vector3f var1, double var2, double var4, double var6) {
        Intrinsics.checkNotNullParameter(var1, "point");
        if (!(var1.z >= -0.01F)) {
            double var8 = var4 / (-var1.z * var6);
            double var10 = var2 + var1.x * var8;
            double var12 = var4 - var1.y * var8;
            if (Math.abs(var10) <= Double.MAX_VALUE && Math.abs(var12) <= Double.MAX_VALUE) {
                this.minX = Math.min(this.minX, var10);
                this.minY = Math.min(this.minY, var12);
                this.maxX = Math.max(this.maxX, var10);
                this.maxY = Math.max(this.maxY, var12);
            }
        }
    }

    public final double getCenterY() {
        return (this.minY + this.maxY) * 0.5;
    }

    public final void reset() {
        this.minX = Double.POSITIVE_INFINITY;
        this.minY = Double.POSITIVE_INFINITY;
        this.maxX = Double.NEGATIVE_INFINITY;
        this.maxY = Double.NEGATIVE_INFINITY;
    }

    public final double getMaxX() {
        return this.maxX;
    }

    public final void setMinX(double var1) {
        this.minX = var1;
    }

    public final void setMinY(double var1) {
        this.minY = var1;
    }

    public final void setMaxY(double var1) {
        this.maxY = var1;
    }

    public final double getMinX() {
        return this.minX;
    }
}
