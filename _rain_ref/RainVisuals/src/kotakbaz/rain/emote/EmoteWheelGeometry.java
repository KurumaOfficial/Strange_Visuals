package kotakbaz.rain.emote;

import kotlin.ranges.RangesKt;

public final class EmoteWheelGeometry {
    private final float innerX;
    private final float innerRadius;
    private final float innerY;
    private final float sideX;
    private final double halfStep;
    private final float innerHalfAngle;
    private final float outerRadius;
    private final int slotCount;
    private final float outerHalfAngle;
    private final float sideY;

    public final int slotAt(float var1, float var2, int var3) {
        float var4 = (float) Math.hypot(var1, var2);
        if (!(var4 < this.innerRadius) && !(var4 > this.outerRadius)) {
            int var5 = RangesKt.coerceIn(var3, 0, this.slotCount);

            for (int var6 = 0; var6 < var5; var6++) {
                int var7 = var6;
                boolean var8 = false;
                double var9 = this.angle(var7);
                float var11 = (float) Math.cos(var9);
                float var12 = (float) Math.sin(var9);
                float var13 = var1 * var11 + var2 * var12;
                float var14 = Math.abs(-var1 * var12 + var2 * var11);
                if ((var14 - this.innerY) * this.sideX - (var13 - this.innerX) * this.sideY
                        <= 0.0F) {
                    return var7;
                }
            }

            return -1;
        } else {
            return -1;
        }
    }

    public final double angle(int var1) {
        return Math.toRadians(-90.0 + var1 * 360.0 / this.slotCount);
    }

    public final float getOuterRadius() {
        return this.outerRadius;
    }

    public final float getOuterHalfAngle() {
        return this.outerHalfAngle;
    }

    public final float getInnerRadius() {
        return this.innerRadius;
    }

    public final int getSlotCount() {
        return this.slotCount;
    }

    public final float getInnerHalfAngle() {
        return this.innerHalfAngle;
    }

    public EmoteWheelGeometry(float var1, float var2, int var3) {
        this.innerRadius = var1;
        this.outerRadius = var2;
        this.slotCount = var3;
        this.innerHalfAngle = (float) Math.toRadians(20.0);
        this.halfStep = Math.PI / this.slotCount;
        this.outerHalfAngle =
                (float)
                        (this.halfStep
                                - Math.asin(
                                        this.innerRadius
                                                / this.outerRadius
                                                * Math.sin(this.halfStep - this.innerHalfAngle)));
        this.innerX = this.innerRadius * (float) Math.cos(this.innerHalfAngle);
        this.innerY = this.innerRadius * (float) Math.sin(this.innerHalfAngle);
        this.sideX = this.outerRadius * (float) Math.cos(this.outerHalfAngle) - this.innerX;
        this.sideY = this.outerRadius * (float) Math.sin(this.outerHalfAngle) - this.innerY;
    }
}
