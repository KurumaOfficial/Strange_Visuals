package kotakbaz.rain.ui.menu.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MenuLayout {
    private final float height;
    private final float y;
    private final float topBarHeight;
    private final boolean configMode;
    private final float x;
    private final float panelWidth;
    private final boolean configCloudMode;
    private final boolean pointsMode;
    private final float sidebarPadding;
    private final float width;
    private final int sidebarItemCount;
    private final float uiPadding;

    public final float component2() {
        return this.y;
    }

    public final float getSidebarPadding() {
        return this.sidebarPadding;
    }

    @NotNull
    public final SquareBounds getProfileCardBounds() {
        return new SquareBounds(
                this.x + 7.0F, this.y + this.height - 31.0F, this.panelWidth - 14.0F, 22.0F);
    }

    public final float getContentWidth() {
        return RangesKt.coerceAtLeast(this.getContentRight() - this.getContentLeft(), 0.0F);
    }

    public final float getTopBarInfoWidth() {
        return this.configMode
                ? RangesKt.coerceAtLeast(
                        this.getContentWidth()
                                - this.getTopBarConfigButtonSize()
                                        * this.getTopBarConfigButtonCount()
                                - this.getTopBarInfoToActionsGap()
                                - this.getTopBarConfigButtonsGap()
                                        * RangesKt.coerceAtLeast(
                                                this.getTopBarConfigButtonCount() - 1, 0),
                        0.0F)
                : RangesKt.coerceAtLeast(
                        this.getContentWidth()
                                - this.getTopBarSearchWidth()
                                - this.getTopBarInfoToActionsGap(),
                        0.0F);
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.width);
        var1 = var1 * 31 + Float.hashCode(this.height);
        var1 = var1 * 31 + Float.hashCode(this.panelWidth);
        var1 = var1 * 31 + Float.hashCode(this.uiPadding);
        var1 = var1 * 31 + Float.hashCode(this.topBarHeight);
        var1 = var1 * 31 + Float.hashCode(this.sidebarPadding);
        var1 = var1 * 31 + Integer.hashCode(this.sidebarItemCount);
        var1 = var1 * 31 + Boolean.hashCode(this.configMode);
        var1 = var1 * 31 + Boolean.hashCode(this.pointsMode);
        return var1 * 31 + Boolean.hashCode(this.configCloudMode);
    }

    public final float getPanelWidth() {
        return this.panelWidth;
    }

    public final float component3() {
        return this.width;
    }

    public final float getContentInset() {
        return 8.0F;
    }

    public final float getTopBarConfigAuxButtonX() {
        return this.getTopBarConfigCreateButtonX()
                + this.getTopBarConfigButtonSize()
                + this.getTopBarConfigButtonsGap();
    }

    public final boolean isInsideTopBarConfigCreateAction(float var1, float var2) {
        return this.getTopBarConfigButtonSize() <= 0.0F
                ? false
                : var1 >= this.getTopBarConfigCreateButtonX()
                        && var1
                                <= this.getTopBarConfigCreateButtonX()
                                        + this.getTopBarConfigButtonSize()
                        && var2 >= this.getTopBarY()
                        && var2 <= this.getTopBarY() + this.topBarHeight;
    }

    public MenuLayout(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            int var9,
            boolean var10,
            boolean var11,
            boolean var12) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
        this.panelWidth = var5;
        this.uiPadding = var6;
        this.topBarHeight = var7;
        this.sidebarPadding = var8;
        this.sidebarItemCount = var9;
        this.configMode = var10;
        this.pointsMode = var11;
        this.configCloudMode = var12;
    }

    public final float getTopBarSearchWidth() {
        return this.configMode
                ? 0.0F
                : RangesKt.coerceIn(
                        this.getContentWidth() * this.getTopBarSearchWidthFactor(),
                        0.0F,
                        this.getContentWidth());
    }

    public final float getTopBarInfoToActionsGap() {
        return !(this.getTopBarConfigButtonSize() > 0.0F)
                        && (!(this.getTopBarSearchWidth() > 0.0F)
                                || !(this.getTopBarSearchWidth() < this.getContentWidth()))
                ? 0.0F
                : this.getTopBarGap();
    }

    public final float getScrollBarX() {
        return this.x + this.width - this.uiPadding * 2.0F;
    }

    public final int getTopBarConfigButtonCount() {
        return !this.configMode ? 0 : 2;
    }

    public final boolean getConfigMode() {
        return this.configMode;
    }

    public final float getScrollBarHeight() {
        return this.height - this.getModuleStartOffset() - this.uiPadding * 2.0F;
    }

    public final float getTopBarFolderButtonX() {
        return this.getTopBarConfigAuxButtonX();
    }

    public final boolean isInsideTopBarConfigAuxAction(float var1, float var2) {
        return this.getTopBarConfigButtonSize() <= 0.0F
                ? false
                : var1 >= this.getTopBarConfigAuxButtonX()
                        && var1
                                <= this.getTopBarConfigAuxButtonX()
                                        + this.getTopBarConfigButtonSize()
                        && var2 >= this.getTopBarY()
                        && var2 <= this.getTopBarY() + this.topBarHeight;
    }

    public final float getX() {
        return this.x;
    }

    public final float getTopBarFolderButtonY() {
        return this.getTopBarY();
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getY() {
        return this.y;
    }

    public final float getTopBarSearchX() {
        return this.getTopBarInfoX() + this.getTopBarInfoWidth() + this.getTopBarInfoToActionsGap();
    }

    public final float component5() {
        return this.panelWidth;
    }

    public final float getHeaderHeight() {
        return 24.0F;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MenuLayout var2)) {
            return false;
        } else if (Float.compare(this.x, var2.x) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else if (Float.compare(this.width, var2.width) != 0) {
            return false;
        } else if (Float.compare(this.height, var2.height) != 0) {
            return false;
        } else if (Float.compare(this.panelWidth, var2.panelWidth) != 0) {
            return false;
        } else if (Float.compare(this.uiPadding, var2.uiPadding) != 0) {
            return false;
        } else if (Float.compare(this.topBarHeight, var2.topBarHeight) != 0) {
            return false;
        } else if (Float.compare(this.sidebarPadding, var2.sidebarPadding) != 0) {
            return false;
        } else if (this.sidebarItemCount != var2.sidebarItemCount) {
            return false;
        } else if (this.configMode != var2.configMode) {
            return false;
        } else {
            return this.pointsMode != var2.pointsMode
                    ? false
                    : this.configCloudMode == var2.configCloudMode;
        }
    }

    public final float getLogoSize() {
        return 14.5F;
    }

    @NotNull
    public final MenuLayout copy(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            int var9,
            boolean var10,
            boolean var11,
            boolean var12) {
        return new MenuLayout(
                var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
    }

    public final float getContentLeft() {
        return this.x + this.panelWidth + this.uiPadding;
    }

    @NotNull
    public final SquareBounds getPageSwitcherBounds() {
        return new SquareBounds(this.x + 7.0F, this.y + 36.0F, this.panelWidth - 14.0F, 22.0F);
    }

    @NotNull
    public String toString() {
        return ""
                + this.x
                + this.y
                + this.width
                + this.height
                + this.panelWidth
                + this.uiPadding
                + this.topBarHeight
                + this.sidebarPadding
                + this.sidebarItemCount
                + this.configMode
                + this.pointsMode
                + this.configCloudMode;
    }

    public final float getAvatarX() {
        return this.x + 12.5F;
    }

    public final boolean isInsideTopBarFolderAction(float var1, float var2) {
        return this.getTopBarConfigButtonSize() <= 0.0F
                ? false
                : var1 >= this.getTopBarFolderButtonX()
                        && var1 <= this.getTopBarFolderButtonX() + this.getTopBarConfigButtonSize()
                        && var2 >= this.getTopBarFolderButtonY()
                        && var2 <= this.getTopBarFolderButtonY() + this.topBarHeight;
    }

    public final float getTopBarY() {
        return this.y + this.getContentInset();
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getLogoY() {
        return this.y + 11.5F;
    }

    @NotNull
    public final SquareBounds categorySlot(float var1, float var2, boolean var3) {
        float var4 = 7.0F;
        float var5 = var3 ? 10.0F : 0.0F;
        float var6 = this.panelWidth - var4 * 2.0F - var5;
        float var7 = 20.0F;
        float var8 = 3.0F;
        float var9 = this.y + 66.0F;
        return new SquareBounds(this.x + var4 + var5, var9 + var1 * (var7 + var8), var6, var7);
    }

    public final boolean getConfigCloudMode() {
        return this.configCloudMode;
    }

    public final float getAvatarSize() {
        return 14.0F;
    }

    public final float getTopBarSearchWidthFactor() {
        return 0.36666667F;
    }

    public final boolean isInsideTopBarSearchInput(float var1, float var2) {
        if (!(this.getTopBarSearchWidth() <= 0.0F) && !(this.topBarHeight <= 0.0F)) {
            if (!(var2 < this.getTopBarY()) && !(var2 > this.getTopBarY() + this.topBarHeight)) {
                float var3 = this.getTopBarSearchX();
                return var1 <= this.getTopBarSearchX() + this.getTopBarSearchWidth()
                        ? var3 <= var1
                        : false;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public final int component9() {
        return this.sidebarItemCount;
    }

    public final float getRadius() {
        return this.height * 0.04F;
    }

    public final float getContentRight() {
        return this.x + this.width - 13.333F;
    }

    public final boolean component10() {
        return this.configMode;
    }

    public final float getTopBarConfigButtonsGap() {
        return this.getTopBarConfigButtonSize() > 0.0F ? this.getTopBarGap() : 0.0F;
    }

    public final float getTopBarHeight() {
        return this.topBarHeight;
    }

    public final float component7() {
        return this.topBarHeight;
    }

    public final float getModuleStartOffset() {
        return this.getContentInset() + this.topBarHeight + this.uiPadding;
    }

    public final boolean component11() {
        return this.pointsMode;
    }

    public final float component8() {
        return this.sidebarPadding;
    }

    public final float getAvatarY() {
        return this.y + this.height - 31.0F + 4.0F;
    }

    public final float getUiPadding() {
        return this.uiPadding;
    }

    public final boolean component12() {
        return this.configCloudMode;
    }

    public final float component4() {
        return this.height;
    }

    public final float component6() {
        return this.uiPadding;
    }

    public final float getScrollBarY() {
        return this.y + this.getModuleStartOffset();
    }

    public final float getTopBarConfigButtonSize() {
        return this.configMode
                        && this.getContentWidth()
                                >= this.topBarHeight * this.getTopBarConfigButtonCount()
                                        + this.getTopBarGap() * this.getTopBarConfigButtonCount()
                ? this.topBarHeight
                : 0.0F;
    }

    public final int getSidebarItemCount() {
        return this.sidebarItemCount;
    }

    public final boolean getPointsMode() {
        return this.pointsMode;
    }

    public final float getTopBarInfoX() {
        return this.getContentLeft();
    }

    public final float getTopBarConfigCreateButtonX() {
        return this.getTopBarInfoX() + this.getTopBarInfoWidth() + this.getTopBarInfoToActionsGap();
    }

    public final float getTopBarGap() {
        return this.uiPadding;
    }

    private final float sidebarSlotSize(float var1) {
        float var2 = RangesKt.coerceAtLeast(var1, 0.0F);
        float var3 = RangesKt.coerceAtLeast(this.panelWidth - 12.0F, 0.0F);
        if (this.sidebarItemCount <= 0) {
            return var3;
        }

        float var4 =
                RangesKt.coerceAtLeast(
                        this.height - this.getHeaderHeight() - var2 * (this.sidebarItemCount + 3),
                        0.0F);
        return Math.min(var3, var4 / (this.sidebarItemCount + 0.84F));
    }

    public final float component1() {
        return this.x;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MenuLayout copy$default(
            MenuLayout menuLayout,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            int n,
            boolean bl,
            boolean bl2,
            boolean bl3,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            f = menuLayout.x;
        }
        if ((n2 & 2) != 0) {
            f2 = menuLayout.y;
        }
        if ((n2 & 4) != 0) {
            f3 = menuLayout.width;
        }
        if ((n2 & 8) != 0) {
            f4 = menuLayout.height;
        }
        if ((n2 & 0x10) != 0) {
            f5 = menuLayout.panelWidth;
        }
        if ((n2 & 0x20) != 0) {
            f6 = menuLayout.uiPadding;
        }
        if ((n2 & 0x40) != 0) {
            f7 = menuLayout.topBarHeight;
        }
        if ((n2 & 0x80) != 0) {
            f8 = menuLayout.sidebarPadding;
        }
        if ((n2 & 0x100) != 0) {
            n = menuLayout.sidebarItemCount;
        }
        if ((n2 & 0x200) != 0) {
            bl = menuLayout.configMode;
        }
        if ((n2 & 0x400) != 0) {
            bl2 = menuLayout.pointsMode;
        }
        if ((n2 & 0x800) != 0) {
            bl3 = menuLayout.configCloudMode;
        }
        return menuLayout.copy(f, f2, f3, f4, f5, f6, f7, f8, n, bl, bl2, bl3);
    }

    public static /* synthetic */ SquareBounds categorySlot$default(
            MenuLayout menuLayout, float f, float f2, boolean bl, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return menuLayout.categorySlot(f, f2, bl);
    }

    public /* synthetic */ MenuLayout(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            int n,
            boolean bl,
            boolean bl2,
            boolean bl3,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                f,
                f2,
                f3,
                f4,
                f5,
                f6,
                f7,
                f8,
                n,
                bl,
                bl2,
                (((n2 & 0x800) != 0) ? (bl3 = false) : bl3));
    }
}
