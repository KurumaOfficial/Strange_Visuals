package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.ui.animation.AnimationUtil;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class EventCategoryComponentEventFilter {
    @NotNull private final List<IntRange> anarchyRanges;
    @NotNull private final String label;
    private float scrollOffset;
    @NotNull private final AnimationUtil hoverAnimation;
    private long lastUpdateNs;
    private boolean active;
    @NotNull private final AnimationUtil selectionAnimation;

    public final long component5() {
        return this.lastUpdateNs;
    }

    public EventCategoryComponentEventFilter(
            @NotNull String var1,
            @NotNull List<IntRange> var2,
            boolean var3,
            float var4,
            long var5,
            @NotNull AnimationUtil var7,
            @NotNull AnimationUtil var8) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var7, var8),
                var1,
                var2,
                var3,
                var4,
                var5,
                var7,
                var8);
    }

    public int hashCode() {
        int var1 = this.label.hashCode();
        var1 = var1 * 31 + this.anarchyRanges.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.active);
        var1 = var1 * 31 + Float.hashCode(this.scrollOffset);
        var1 = var1 * 31 + Long.hashCode(this.lastUpdateNs);
        var1 = var1 * 31 + this.selectionAnimation.hashCode();
        return var1 * 31 + this.hoverAnimation.hashCode();
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EventCategoryComponentEventFilter var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.label, var2.label)) {
            return false;
        } else if (!Intrinsics.areEqual(this.anarchyRanges, var2.anarchyRanges)) {
            return false;
        } else if (this.active != var2.active) {
            return false;
        } else if (Float.compare(this.scrollOffset, var2.scrollOffset) != 0) {
            return false;
        } else if (this.lastUpdateNs != var2.lastUpdateNs) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.selectionAnimation, var2.selectionAnimation)
                    ? false
                    : Intrinsics.areEqual(this.hoverAnimation, var2.hoverAnimation);
        }
    }

    @NotNull
    public final List<IntRange> getAnarchyRanges() {
        return this.anarchyRanges;
    }

    public final float component4() {
        return this.scrollOffset;
    }

    @NotNull
    public final AnimationUtil getSelectionAnimation() {
        return this.selectionAnimation;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final boolean component3() {
        return this.active;
    }

    public final void setScrollOffset(float var1) {
        this.scrollOffset = var1;
    }

    public final void setActive(boolean var1) {
        this.active = var1;
    }

    @NotNull
    public final List<IntRange> component2() {
        return this.anarchyRanges;
    }

    public final void setLastUpdateNs(long var1) {
        this.lastUpdateNs = var1;
    }

    public final float getScrollOffset() {
        return this.scrollOffset;
    }

    @NotNull
    public final AnimationUtil component6() {
        return this.selectionAnimation;
    }

    @NotNull
    public final String component1() {
        return this.label;
    }

    @NotNull
    public final AnimationUtil getHoverAnimation() {
        return this.hoverAnimation;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public String toString() {
        return this.label
                + this.anarchyRanges
                + this.active
                + this.scrollOffset
                + this.lastUpdateNs
                + this.selectionAnimation
                + this.hoverAnimation;
    }

    @NotNull
    public final AnimationUtil component7() {
        return this.hoverAnimation;
    }

    @NotNull
    public final EventCategoryComponentEventFilter copy(
            @NotNull String var1,
            @NotNull List<IntRange> var2,
            boolean var3,
            float var4,
            long var5,
            @NotNull AnimationUtil var7,
            @NotNull AnimationUtil var8) {
        Intrinsics.checkNotNullParameter(var1, "label");
        Intrinsics.checkNotNullParameter(var2, "anarchyRanges");
        Intrinsics.checkNotNullParameter(var7, "selectionAnimation");
        Intrinsics.checkNotNullParameter(var8, "hoverAnimation");
        return new EventCategoryComponentEventFilter(var1, var2, var3, var4, var5, var7, var8);
    }

    public final long getLastUpdateNs() {
        return this.lastUpdateNs;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull List<IntRange> var2,
            boolean var3,
            float var4,
            long var5,
            @NotNull AnimationUtil var7,
            @NotNull AnimationUtil var8) {

        Intrinsics.checkNotNullParameter(var1, "label");
        Intrinsics.checkNotNullParameter(var2, "anarchyRanges");
        Intrinsics.checkNotNullParameter(var7, "selectionAnimation");
        Intrinsics.checkNotNullParameter(var8, "hoverAnimation");

        return null;
    }

    private EventCategoryComponentEventFilter(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull List<IntRange> var2,
            boolean var3,
            float var4,
            long var5,
            @NotNull AnimationUtil var7,
            @NotNull AnimationUtil var8) {
        super();
        this.label = var1;
        this.anarchyRanges = var2;
        this.active = var3;
        this.scrollOffset = var4;
        this.lastUpdateNs = var5;
        this.selectionAnimation = var7;
        this.hoverAnimation = var8;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ EventCategoryComponentEventFilter(
            String string,
            List list,
            boolean bl,
            float f,
            long l,
            AnimationUtil animationUtil,
            AnimationUtil animationUtil2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                (((n & 2) != 0) ? (list = CollectionsKt.emptyList()) : list),
                (((n & 4) != 0) ? (bl = false) : bl),
                (((n & 8) != 0) ? (f = 0.0f) : f),
                (((n & 0x10) != 0) ? (l = 0L) : l),
                (((n & 0x20) != 0)
                        ? (animationUtil = new AnimationUtil(0.0f, 1, null))
                        : animationUtil),
                (((n & 0x40) != 0)
                        ? (animationUtil2 = new AnimationUtil(0.0f, 1, null))
                        : animationUtil2));
    }

    public static /* synthetic */ EventCategoryComponentEventFilter copy$default(
            EventCategoryComponentEventFilter eventCategoryComponentEventFilter,
            String string,
            List list,
            boolean bl,
            float f,
            long l,
            AnimationUtil animationUtil,
            AnimationUtil animationUtil2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = eventCategoryComponentEventFilter.label;
        }
        if ((n & 2) != 0) {
            list = eventCategoryComponentEventFilter.anarchyRanges;
        }
        if ((n & 4) != 0) {
            bl = eventCategoryComponentEventFilter.active;
        }
        if ((n & 8) != 0) {
            f = eventCategoryComponentEventFilter.scrollOffset;
        }
        if ((n & 0x10) != 0) {
            l = eventCategoryComponentEventFilter.lastUpdateNs;
        }
        if ((n & 0x20) != 0) {
            animationUtil = eventCategoryComponentEventFilter.selectionAnimation;
        }
        if ((n & 0x40) != 0) {
            animationUtil2 = eventCategoryComponentEventFilter.hoverAnimation;
        }
        return eventCategoryComponentEventFilter.copy(
                string, list, bl, f, l, animationUtil, animationUtil2);
    }
}
