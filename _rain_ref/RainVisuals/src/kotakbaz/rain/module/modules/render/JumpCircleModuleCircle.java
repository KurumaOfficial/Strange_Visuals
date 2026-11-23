package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ValueAnimation;

import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class JumpCircleModuleCircle {
    private final float size;
    private final double z;
    private final long createdAt;
    private boolean isBack;
    @NotNull private final ValueAnimation alphaAnimation;
    @NotNull private final ValueAnimation sizeAnimation;
    private final long dieDurationMillis;
    private final long lifeTimeMillis;
    private final long spawnDurationMillis;
    private final double y;
    private final double x;

    public final double getX() {
        return this.x;
    }

    public final float alpha() {
        return RangesKt.coerceIn(this.alphaAnimation.get(), 0.0F, 1.0F);
    }

    public final boolean update() {
        this.isBack =
                System.currentTimeMillis() - this.createdAt
                        >= this.spawnDurationMillis + this.lifeTimeMillis;
        return this.isBack && this.alphaAnimation.get() <= 0.0F;
    }

    public final double getY() {
        return this.y;
    }

    public final void updateAnimations() {
        this.alphaAnimation.update();
        this.sizeAnimation.update();
        long var1 =
                RangesKt.coerceAtLeast(
                        this.isBack ? this.dieDurationMillis : this.spawnDurationMillis, 1L);
        double var3 = this.isBack ? 0.0 : 1.0;
        this.alphaAnimation.run(var3, var1, LegacyEasing.SINE_OUT);
        this.sizeAnimation.run(var3, var1, LegacyEasing.SINE_OUT);
    }

    public final double getZ() {
        return this.z;
    }

    public JumpCircleModuleCircle(
            double var1, double var3, double var5, float var7, long var8, long var10, long var12) {
        this.x = var1;
        this.y = var3;
        this.z = var5;
        this.size = var7;
        this.lifeTimeMillis = var8;
        this.spawnDurationMillis = var10;
        this.dieDurationMillis = var12;
        this.createdAt = System.currentTimeMillis();
        this.alphaAnimation = new ValueAnimation();
        this.sizeAnimation = new ValueAnimation();
    }

    public final float getSize() {
        return this.size;
    }

    public final float scale() {
        return RangesKt.coerceIn(this.sizeAnimation.get(), 0.0F, 1.0F);
    }
}
