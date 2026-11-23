package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.ui.animation.ValueAnimation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class NotifyModuleModuleStateNotification extends NotifyModuleNotificationEntry {
    private boolean enabled;
    private boolean previousEnabled;
    @NotNull private final ValueAnimation toggleAnimation;
    private long statusTransitionStartedAt;
    @NotNull private final String moduleName;

    public final void setEnabled(boolean var1) {
        this.enabled = var1;
    }

    @NotNull
    public final ValueAnimation getToggleAnimation() {
        return this.toggleAnimation;
    }

    public final void setPreviousEnabled(boolean var1) {
        this.previousEnabled = var1;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final long getStatusTransitionStartedAt() {
        return this.statusTransitionStartedAt;
    }

    public final boolean getPreviousEnabled() {
        return this.previousEnabled;
    }

    public NotifyModuleModuleStateNotification(
            @NotNull String var1,
            boolean var2,
            long var3,
            long var5,
            @NotNull ValueAnimation var7,
            boolean var8,
            long var9) {
        this(
                prepareConstructor1(var1, var2, var3, var5, var7, var8, var9),
                var1,
                var2,
                var3,
                var5,
                var7,
                var8,
                var9);
    }

    @NotNull
    public final String getModuleName() {
        return this.moduleName;
    }

    public final void setStatusTransitionStartedAt(long var1) {
        this.statusTransitionStartedAt = var1;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            boolean var2,
            long var3,
            long var5,
            @NotNull ValueAnimation var7,
            boolean var8,
            long var9) {

        Intrinsics.checkNotNullParameter(var1, "moduleName");
        Intrinsics.checkNotNullParameter(var7, "toggleAnimation");

        return null;
    }

    private NotifyModuleModuleStateNotification(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            boolean var2,
            long var3,
            long var5,
            @NotNull ValueAnimation var7,
            boolean var8,
            long var9) {
        super(var3, var5, null);
        this.moduleName = var1;
        this.enabled = var2;
        this.toggleAnimation = var7;
        this.previousEnabled = var8;
        this.statusTransitionStartedAt = var9;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ NotifyModuleModuleStateNotification(
            String string,
            boolean bl,
            long l,
            long l2,
            ValueAnimation valueAnimation,
            boolean bl2,
            long l3,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, bl, l, l2, valueAnimation, bl2, (((n & 0x40) != 0) ? (l3 = 0L) : l3));
    }
}
