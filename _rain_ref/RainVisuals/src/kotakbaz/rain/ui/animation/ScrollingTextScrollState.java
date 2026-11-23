package kotakbaz.rain.ui.animation;

import org.jetbrains.annotations.NotNull;

public final class ScrollingTextScrollState {
    private float offset;
    private long lastSeenMs;
    private long pauseUntilNs;
    private boolean hovered;
    private float leftFadeBlend;
    private boolean wrappedThisFrame;
    private long lastUpdateNs;
    @NotNull private final ValueAnimation returnAnimation = new ValueAnimation();

    @NotNull
    public final ValueAnimation getReturnAnimation() {
        return this.returnAnimation;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final boolean getHovered() {
        return this.hovered;
    }

    public final void setLastSeenMs(long var1) {
        this.lastSeenMs = var1;
    }

    public final void setHovered(boolean var1) {
        this.hovered = var1;
    }

    public final boolean getWrappedThisFrame() {
        return this.wrappedThisFrame;
    }

    public final void setOffset(float var1) {
        this.offset = var1;
    }

    public final void setLastUpdateNs(long var1) {
        this.lastUpdateNs = var1;
    }

    public final void setWrappedThisFrame(boolean var1) {
        this.wrappedThisFrame = var1;
    }

    public final void setPauseUntilNs(long var1) {
        this.pauseUntilNs = var1;
    }

    public final void setLeftFadeBlend(float var1) {
        this.leftFadeBlend = var1;
    }

    public final long getLastUpdateNs() {
        return this.lastUpdateNs;
    }

    public final long getPauseUntilNs() {
        return this.pauseUntilNs;
    }

    public final float getLeftFadeBlend() {
        return this.leftFadeBlend;
    }

    public ScrollingTextScrollState() {}

    public final long getLastSeenMs() {
        return this.lastSeenMs;
    }
}
