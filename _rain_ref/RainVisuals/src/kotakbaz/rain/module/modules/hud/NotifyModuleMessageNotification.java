package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class NotifyModuleMessageNotification extends NotifyModuleNotificationEntry {
    private float actionX;
    @Nullable private final String actionUrl;
    private boolean actionHovered;
    private float actionHeight;
    @NotNull private final String icon;
    @NotNull private final String moduleName;
    @Nullable private final String actionLabel;
    @NotNull private List<NotifyModuleMessageSegment> segments;
    private long textTransitionStartedAt;
    private float actionY;
    @NotNull private List<NotifyModuleMessageSegment> previousSegments;
    private float actionWidth;

    public final float getActionY() {
        return this.actionY;
    }

    public NotifyModuleMessageNotification(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull List<NotifyModuleMessageSegment> var3,
            @NotNull List<NotifyModuleMessageSegment> var4,
            long var5,
            long var7,
            long var9,
            @Nullable String var11,
            @Nullable String var12) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var7, var9, var11, var12),
                var1,
                var2,
                var3,
                var4,
                var5,
                var7,
                var9,
                var11,
                var12);
    }

    public final void setActionWidth(float var1) {
        this.actionWidth = var1;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final float getActionX() {
        return this.actionX;
    }

    public final void clearActionBounds() {
        this.actionX = 0.0F;
        this.actionY = 0.0F;
        this.actionWidth = 0.0F;
        this.actionHeight = 0.0F;
        this.actionHovered = false;
    }

    public final void setPreviousSegments(@NotNull List<NotifyModuleMessageSegment> var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.previousSegments = var1;
    }

    @NotNull
    public final List<NotifyModuleMessageSegment> getSegments() {
        return this.segments;
    }

    public final float getActionWidth() {
        return this.actionWidth;
    }

    public final void setActionHovered(boolean var1) {
        this.actionHovered = var1;
    }

    public final void setActionY(float var1) {
        this.actionY = var1;
    }

    public final void setActionX(float var1) {
        this.actionX = var1;
    }

    @NotNull
    public final List<NotifyModuleMessageSegment> getPreviousSegments() {
        return this.previousSegments;
    }

    public final float getActionHeight() {
        return this.actionHeight;
    }

    public final void setActionHeight(float var1) {
        this.actionHeight = var1;
    }

    @Nullable
    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final void setTextTransitionStartedAt(long var1) {
        this.textTransitionStartedAt = var1;
    }

    public final long getTextTransitionStartedAt() {
        return this.textTransitionStartedAt;
    }

    public final void setSegments(@NotNull List<NotifyModuleMessageSegment> var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.segments = var1;
    }

    public final boolean getActionHovered() {
        return this.actionHovered;
    }

    @NotNull
    public final String getModuleName() {
        return this.moduleName;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull List<NotifyModuleMessageSegment> var3,
            @NotNull List<NotifyModuleMessageSegment> var4,
            long var5,
            long var7,
            long var9,
            @Nullable String var11,
            @Nullable String var12) {

        Intrinsics.checkNotNullParameter(var1, "moduleName");
        Intrinsics.checkNotNullParameter(var2, "icon");
        Intrinsics.checkNotNullParameter(var3, "segments");
        Intrinsics.checkNotNullParameter(var4, "previousSegments");

        return null;
    }

    private NotifyModuleMessageNotification(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull List<NotifyModuleMessageSegment> var3,
            @NotNull List<NotifyModuleMessageSegment> var4,
            long var5,
            long var7,
            long var9,
            @Nullable String var11,
            @Nullable String var12) {
        super(var5, var7, null);
        this.moduleName = var1;
        this.icon = var2;
        this.segments = var3;
        this.previousSegments = var4;
        this.textTransitionStartedAt = var9;
        this.actionLabel = var11;
        this.actionUrl = var12;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ NotifyModuleMessageNotification(
            String string,
            String string2,
            List list,
            List list2,
            long l,
            long l2,
            long l3,
            String string3,
            String string4,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                string2,
                list,
                list2,
                l,
                l2,
                (((n & 0x40) != 0) ? (l3 = 0L) : l3),
                (((n & 0x80) != 0) ? (string3 = null) : string3),
                (((n & 0x100) != 0) ? (string4 = null) : string4));
    }
}
