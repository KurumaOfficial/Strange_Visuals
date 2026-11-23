package kotakbaz.rain.ui.mainmenu;

import kotakbaz.rain.ui.animation.AnimationUtil;

import org.jetbrains.annotations.NotNull;

public final class RainMainMenuScreenAccountCardAnimationState {
    @NotNull private final AnimationUtil selection;
    private long favouritePopStartedAt;
    @NotNull private final AnimationUtil hover;
    @NotNull private final AnimationUtil y;
    private long removalStartedAt;
    private final long appearedAt;
    private long clearDelayMs;
    @NotNull private final AnimationUtil x;

    @NotNull
    public final AnimationUtil getSelection() {
        return this.selection;
    }

    public RainMainMenuScreenAccountCardAnimationState(float f, float f2, long l) {
        super();
        this.appearedAt = l;
        this.x = new AnimationUtil(f);
        this.y = new AnimationUtil(f2);
        this.hover = new AnimationUtil(0.0f, 1, null);
        this.selection = new AnimationUtil(0.0f, 1, null);
    }

    public final long getAppearedAt() {
        return this.appearedAt;
    }

    public final void setClearDelayMs(long l) {
        this.clearDelayMs = l;
    }

    public final long getRemovalStartedAt() {
        return this.removalStartedAt;
    }

    public final long getFavouritePopStartedAt() {
        return this.favouritePopStartedAt;
    }

    @NotNull
    public final AnimationUtil getHover() {
        return this.hover;
    }

    @NotNull
    public final AnimationUtil getY() {
        return this.y;
    }

    public final void setRemovalStartedAt(long l) {
        this.removalStartedAt = l;
    }

    public final void setFavouritePopStartedAt(long l) {
        this.favouritePopStartedAt = l;
    }

    public final long getClearDelayMs() {
        return this.clearDelayMs;
    }

    @NotNull
    public final AnimationUtil getX() {
        return this.x;
    }
}
