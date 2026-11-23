package kotakbaz.rain.module.modules.render;

import org.jetbrains.annotations.NotNull;

public final class FrameSyncModuleRenderLimiter {
    private int frameTimeIndex;
    private int monitorHz;
    private long accumulatedTime;
    @NotNull private final long[] frameTimeHistory;
    private boolean enabled;
    private long lastRenderTime;
    private long frameInterval;

    private final boolean canRenderSmooth() {
        long var1 = System.nanoTime();
        long var3 = var1 - this.lastRenderTime;
        this.accumulatedTime += var3;
        if (this.accumulatedTime >= this.frameInterval) {
            this.frameTimeHistory[this.frameTimeIndex] = var3;
            this.frameTimeIndex = (this.frameTimeIndex + 1) % this.frameTimeHistory.length;
            this.accumulatedTime = this.accumulatedTime - this.frameInterval;
            if (this.accumulatedTime > this.frameInterval * 2L) {
                this.accumulatedTime = this.frameInterval;
            }

            this.lastRenderTime = var1;
            return true;
        } else if (var3 > this.frameInterval * 3L) {
            this.lastRenderTime = var1;
            this.accumulatedTime = 0L;
            return true;
        } else {
            return false;
        }
    }

    public FrameSyncModuleRenderLimiter(int var1) {
        this.monitorHz = var1;
        this.lastRenderTime = System.nanoTime();
        this.enabled = true;
        this.frameInterval = 1000000000L / var1;
        this.frameTimeHistory = new long[10];
    }

    public final boolean canRender(boolean var1) {
        if (!this.enabled) {
            return true;
        } else {
            return var1 ? this.canRenderSmooth() : this.canRenderAggressive();
        }
    }

    public final void setMonitorHz(int var1) {
        this.monitorHz = var1 > 0 ? var1 : 60;
        this.frameInterval = 1000000000L / this.monitorHz;
        this.lastRenderTime = System.nanoTime();
        this.accumulatedTime = 0L;
        this.frameTimeIndex = 0;
    }

    private final boolean canRenderAggressive() {
        long var1 = System.nanoTime();
        if (var1 - this.lastRenderTime < this.frameInterval) {
            return false;
        }

        this.frameTimeHistory[this.frameTimeIndex] = var1 - this.lastRenderTime;
        this.frameTimeIndex = (this.frameTimeIndex + 1) % this.frameTimeHistory.length;
        this.lastRenderTime = var1;
        return true;
    }

    public final void setEnabled(boolean var1) {
        this.enabled = var1;
        if (var1) {
            this.lastRenderTime = System.nanoTime();
            this.accumulatedTime = 0L;
            this.frameTimeIndex = 0;
        }
    }
}
