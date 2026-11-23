package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.ui.animation.ValueAnimation;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;

public abstract sealed class NotifyModuleNotificationEntry
        permits NotifyModuleMessageNotification, NotifyModuleModuleStateNotification {
    private boolean widthInitialized;
    @NotNull private final ValueAnimation widthAnimation;
    private long shownAt;
    @NotNull private final ValueAnimation stackOffsetAnimation;
    private boolean stackOffsetInitialized;
    private long hideAt;

    public final void setShownAt(long var1) {
        this.shownAt = var1;
    }

    public final boolean getStackOffsetInitialized() {
        return this.stackOffsetInitialized;
    }

    public final boolean getWidthInitialized() {
        return this.widthInitialized;
    }

    private NotifyModuleNotificationEntry(long var1, long var3) {
        this.shownAt = var1;
        this.hideAt = var3;
        this.widthAnimation = new ValueAnimation();
        this.stackOffsetAnimation = new ValueAnimation();
    }

    public final void setStackOffsetInitialized(boolean var1) {
        this.stackOffsetInitialized = var1;
    }

    public final long getShownAt() {
        return this.shownAt;
    }

    @NotNull
    public final ValueAnimation getWidthAnimation() {
        return this.widthAnimation;
    }

    public final void setWidthInitialized(boolean var1) {
        this.widthInitialized = var1;
    }

    public final long getHideAt() {
        return this.hideAt;
    }

    public final void setHideAt(long var1) {
        this.hideAt = var1;
    }

    @NotNull
    public final ValueAnimation getStackOffsetAnimation() {
        return this.stackOffsetAnimation;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ NotifyModuleNotificationEntry(
            long l, long l2, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2);
    }
}
