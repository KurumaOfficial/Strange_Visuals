package kotakbaz.rain.ui.menu;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ClickGuiScreenAvatarPopupMetrics {
    private final float cornerRadius;
    private final float rowHeight;
    private final float settingHeight;
    private final float height;
    private final float glowLevelProgress;
    private final float headerHeight;
    private final float width;
    private final float headerTextSize;
    @NotNull private final List<Integer> settingIndices;
    private final float scale;
    private final float rowTextSize;
    private final float margin;
    private final float settingGap;
    private final float headerCornerRadius;

    public final float component3() {
        return this.height;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.scale);
        var1 = var1 * 31 + Float.hashCode(this.width);
        var1 = var1 * 31 + Float.hashCode(this.height);
        var1 = var1 * 31 + Float.hashCode(this.headerHeight);
        var1 = var1 * 31 + Float.hashCode(this.rowHeight);
        var1 = var1 * 31 + Float.hashCode(this.margin);
        var1 = var1 * 31 + Float.hashCode(this.headerTextSize);
        var1 = var1 * 31 + Float.hashCode(this.rowTextSize);
        var1 = var1 * 31 + Float.hashCode(this.settingHeight);
        var1 = var1 * 31 + Float.hashCode(this.settingGap);
        var1 = var1 * 31 + this.settingIndices.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.glowLevelProgress);
        var1 = var1 * 31 + Float.hashCode(this.cornerRadius);
        return var1 * 31 + Float.hashCode(this.headerCornerRadius);
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getRowHeight() {
        return this.rowHeight;
    }

    public final float getHeaderTextSize() {
        return this.headerTextSize;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getSettingGap() {
        return this.settingGap;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClickGuiScreenAvatarPopupMetrics var2)) {
            return false;
        } else if (Float.compare(this.scale, var2.scale) != 0) {
            return false;
        } else if (Float.compare(this.width, var2.width) != 0) {
            return false;
        } else if (Float.compare(this.height, var2.height) != 0) {
            return false;
        } else if (Float.compare(this.headerHeight, var2.headerHeight) != 0) {
            return false;
        } else if (Float.compare(this.rowHeight, var2.rowHeight) != 0) {
            return false;
        } else if (Float.compare(this.margin, var2.margin) != 0) {
            return false;
        } else if (Float.compare(this.headerTextSize, var2.headerTextSize) != 0) {
            return false;
        } else if (Float.compare(this.rowTextSize, var2.rowTextSize) != 0) {
            return false;
        } else if (Float.compare(this.settingHeight, var2.settingHeight) != 0) {
            return false;
        } else if (Float.compare(this.settingGap, var2.settingGap) != 0) {
            return false;
        } else if (!Intrinsics.areEqual(this.settingIndices, var2.settingIndices)) {
            return false;
        } else if (Float.compare(this.glowLevelProgress, var2.glowLevelProgress) != 0) {
            return false;
        } else {
            return Float.compare(this.cornerRadius, var2.cornerRadius) != 0
                    ? false
                    : Float.compare(this.headerCornerRadius, var2.headerCornerRadius) == 0;
        }
    }

    public final float getWidth() {
        return this.width;
    }

    public final float component5() {
        return this.rowHeight;
    }

    public final float rowDividerWidth() {
        return this.scaled(1.2F);
    }

    public final float getScale() {
        return this.scale;
    }

    public final float component6() {
        return this.margin;
    }

    public final float component2() {
        return this.width;
    }

    public final float rowLeadingSize() {
        return this.rowTextSize + this.scaled(1.0F);
    }

    @NotNull
    public final ClickGuiScreenAvatarPopupMetrics copy(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            @NotNull List<Integer> var11,
            float var12,
            float var13,
            float var14) {
        Intrinsics.checkNotNullParameter(var11, "settingIndices");
        return new ClickGuiScreenAvatarPopupMetrics(
                var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13,
                var14);
    }

    public final float component8() {
        return this.rowTextSize;
    }

    public final float settingsBlockHeight() {
        float var1 = 10.0F + this.glowLevelProgress;
        return this.settingHeight * var1
                + this.settingGap * (var1 - 1.0F)
                + ClickGuiScreen.access$getAvatarPopupGroupStarts$p().length * this.scaled(9.0F);
    }

    public final float component12() {
        return this.glowLevelProgress;
    }

    public final float component10() {
        return this.settingGap;
    }

    public final float scaled(float var1) {
        return var1 * this.scale;
    }

    public final float component9() {
        return this.settingHeight;
    }

    @NotNull
    public String toString() {
        return "AvatarPopupMetrics(scale="
                + this.scale
                + ", width="
                + this.width
                + ", height="
                + this.height
                + ", headerHeight="
                + this.headerHeight
                + ", rowHeight="
                + this.rowHeight
                + ", margin="
                + this.margin
                + ", headerTextSize="
                + this.headerTextSize
                + ", rowTextSize="
                + this.rowTextSize
                + ", settingHeight="
                + this.settingHeight
                + ", settingGap="
                + this.settingGap
                + ", settingIndices="
                + this.settingIndices
                + ", glowLevelProgress="
                + this.glowLevelProgress
                + ", cornerRadius="
                + this.cornerRadius
                + ", headerCornerRadius="
                + this.headerCornerRadius
                + ")";
    }

    public final float component7() {
        return this.headerTextSize;
    }

    @NotNull
    public final List<Integer> component11() {
        return this.settingIndices;
    }

    public final float getHeaderCornerRadius() {
        return this.headerCornerRadius;
    }

    public final float getRowTextSize() {
        return this.rowTextSize;
    }

    public final float getHeaderHeight() {
        return this.headerHeight;
    }

    public final float rowLeadingGap() {
        return this.scaled(6.0F);
    }

    public final float component14() {
        return this.headerCornerRadius;
    }

    public final float component1() {
        return this.scale;
    }

    public final float component13() {
        return this.cornerRadius;
    }

    @NotNull
    public final List<Integer> getSettingIndices() {
        return this.settingIndices;
    }

    public ClickGuiScreenAvatarPopupMetrics(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            @NotNull List<Integer> var11,
            float var12,
            float var13,
            float var14) {
        this(
                prepareConstructor1(
                        var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12,
                        var13, var14),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7,
                var8,
                var9,
                var10,
                var11,
                var12,
                var13,
                var14);
    }

    public final float getMargin() {
        return this.margin;
    }

    public final float component4() {
        return this.headerHeight;
    }

    public final float getGlowLevelProgress() {
        return this.glowLevelProgress;
    }

    public final float getSettingHeight() {
        return this.settingHeight;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            @NotNull List<Integer> var11,
            float var12,
            float var13,
            float var14) {

        Intrinsics.checkNotNullParameter(var11, "settingIndices");

        return null;
    }

    private ClickGuiScreenAvatarPopupMetrics(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            @NotNull List<Integer> var11,
            float var12,
            float var13,
            float var14) {
        super();
        this.scale = var1;
        this.width = var2;
        this.height = var3;
        this.headerHeight = var4;
        this.rowHeight = var5;
        this.margin = var6;
        this.headerTextSize = var7;
        this.rowTextSize = var8;
        this.settingHeight = var9;
        this.settingGap = var10;
        this.settingIndices = var11;
        this.glowLevelProgress = var12;
        this.cornerRadius = var13;
        this.headerCornerRadius = var14;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClickGuiScreenAvatarPopupMetrics copy$default(
            ClickGuiScreenAvatarPopupMetrics clickGuiScreenAvatarPopupMetrics,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            List list,
            float f11,
            float f12,
            float f13,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = clickGuiScreenAvatarPopupMetrics.scale;
        }
        if ((n & 2) != 0) {
            f2 = clickGuiScreenAvatarPopupMetrics.width;
        }
        if ((n & 4) != 0) {
            f3 = clickGuiScreenAvatarPopupMetrics.height;
        }
        if ((n & 8) != 0) {
            f4 = clickGuiScreenAvatarPopupMetrics.headerHeight;
        }
        if ((n & 0x10) != 0) {
            f5 = clickGuiScreenAvatarPopupMetrics.rowHeight;
        }
        if ((n & 0x20) != 0) {
            f6 = clickGuiScreenAvatarPopupMetrics.margin;
        }
        if ((n & 0x40) != 0) {
            f7 = clickGuiScreenAvatarPopupMetrics.headerTextSize;
        }
        if ((n & 0x80) != 0) {
            f8 = clickGuiScreenAvatarPopupMetrics.rowTextSize;
        }
        if ((n & 0x100) != 0) {
            f9 = clickGuiScreenAvatarPopupMetrics.settingHeight;
        }
        if ((n & 0x200) != 0) {
            f10 = clickGuiScreenAvatarPopupMetrics.settingGap;
        }
        if ((n & 0x400) != 0) {
            list = clickGuiScreenAvatarPopupMetrics.settingIndices;
        }
        if ((n & 0x800) != 0) {
            f11 = clickGuiScreenAvatarPopupMetrics.glowLevelProgress;
        }
        if ((n & 0x1000) != 0) {
            f12 = clickGuiScreenAvatarPopupMetrics.cornerRadius;
        }
        if ((n & 0x2000) != 0) {
            f13 = clickGuiScreenAvatarPopupMetrics.headerCornerRadius;
        }
        return clickGuiScreenAvatarPopupMetrics.copy(
                f, f2, f3, f4, f5, f6, f7, f8, f9, f10, list, f11, f12, f13);
    }
}
