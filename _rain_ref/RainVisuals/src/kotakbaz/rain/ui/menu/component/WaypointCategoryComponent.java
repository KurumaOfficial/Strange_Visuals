package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.modules.render.WayPointModule;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.render.EmptyStateRenderer;
import kotakbaz.rain.ui.menu.setting.ModuleSettingComponent;
import kotakbaz.rain.ui.menu.setting.SettingComponentFactory;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.ScrollUtil;
import kotakbaz.rain.waypoint.WaypointManager;
import kotakbaz.rain.waypoint.WaypointManagerAddResult;
import kotakbaz.rain.waypoint.WaypointManagerRemoveResult;
import kotakbaz.rain.waypoint.WaypointManagerWayPoint;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.util.math.BlockPos;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

public final class WaypointCategoryComponent extends BaseComponent implements PipelinedRender {
    @NotNull private final AnimationUtil actionButtonHoverAnimation;
    @NotNull private final AnimationUtil settingsPageAnimation;
    private float cachedTotalHeight;
    private final float rowActionButtonGap;
    private final float contentTopOffset;
    private final float createButtonWidth;
    private final float rowNameEditorHeight;
    private final float rowNameEditorBoxTextPadding;
    private final int coordinateFieldMaxLength;
    @NotNull private final AnimationUtil renameWidthAnim;
    @NotNull private final AnimationUtil emptyStateAnimation;
    @NotNull private List<AnimatedListItem<WaypointManagerWayPoint>> renderedWayPoints;
    @NotNull private String normalizedSearch;

    @NotNull
    private final HashMap<WaypointCategoryComponentInputField, AnimationUtil> inputFocusAnimations;

    @NotNull private String renamingWaypointText;
    @NotNull private final AnimationUtil createButtonAnimation;
    @Nullable private WaypointCategoryComponentInputField focusedField;
    @NotNull private String xText;
    @NotNull private String nameText;
    @NotNull private final AnimationUtil createButtonHoverAnimation;
    private final float rowNameEditorTextSize;
    private final float panelWidth;
    private final float footerReservedHeight;
    private final float rowHeight;
    private final float actionButtonSize;
    @NotNull private final HashMap<String, AnimationUtil> rowHoverAnimation;
    private final float rowNameEditorSelectedExpand;
    @Nullable private String renamingWaypointName;
    private final float rowNameEditorMinWidth;
    @NotNull private String zText;
    private final int nameFieldMaxLength;
    @NotNull private final List<ModuleSettingComponent<?>> settingComponents;
    private float lastRenameMaxInputWidth;
    private float lastRenameInputWidth;
    @NotNull private final HashMap<String, AnimationUtil> renameHoverAnimation;
    private float cachedViewHeight;
    private final float rowActionIconSize;
    @NotNull private final HashMap<String, AnimationUtil> deleteHoverAnimation;
    private boolean settingsPageOpen;
    private final float rowActionAreaSize;
    @NotNull private final AnimationUtil renameFocusAnim;
    @NotNull private String yText;
    @NotNull private ScrollUtil scroll;
    private final float inputHeight;
    @NotNull private final AnimatedList<String, WaypointManagerWayPoint> listAnimations;

    // $VF: Unable to simplify switch on enum

    private final void appendKeyName(WaypointCategoryComponentInputField var1, String var2) {
        switch (var1) {
            case NAME:
                if (!this.isAllowedWaypointNameKey(var2)) {
                    return;
                }

                this.appendToField(var1, var2);
                break;
            case X:
            case Y:
            case Z:
                CharSequence var3 = (CharSequence) var2;
                boolean var4 = false;
                int var5 = 0;

                boolean var10000;
                while (true) {
                    if (var5 >= var3.length()) {
                        var10000 = true;
                        break;
                    }

                    char var6 = var3.charAt(var5);
                    char var7 = var6;
                    boolean var8 = false;
                    if (!Character.isDigit(var7)) {
                        var10000 = false;
                        break;
                    }

                    var5++;
                }

                if (var10000) {
                    this.appendToField(var1, var2);
                    return;
                }

                if (Intrinsics.areEqual(var2, "-")
                        && ((CharSequence) this.fieldValue(var1)).length() == 0) {
                    this.appendToField(var1, var2);
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean insideActionButton(
            WaypointCategoryComponentPanelArea var1, float var2, float var3) {
        WaypointCategoryComponentPanelArea var4 = this.actionButtonBounds(var1);
        return this.inside(
                var4.getLeft(), var4.getTop(), var4.getWidth(), var4.getHeight(), var2, var3);
    }

    private final boolean insideRename(float var1, float var2, float var3, float var4, float var5) {
        WaypointCategoryComponentPanelArea var6 = this.renameButtonBounds(var1, var2, var3);
        return this.inside(
                var6.getLeft(), var6.getTop(), var6.getWidth(), var6.getHeight(), var4, var5);
    }

    private final void appendToWaypointRename(String var1) {
        if (((CharSequence) var1).length() != 0) {
            if (this.renamingWaypointText.length() < this.nameFieldMaxLength) {
                this.renamingWaypointText =
                        StringsKt.take(this.renamingWaypointText + var1, this.nameFieldMaxLength);
            }
        }
    }

    public final float scrollContentHeight() {
        return this.cachedTotalHeight;
    }

    private final WaypointCategoryComponentPanelArea rowNameEditorBounds(
            float var1, float var2, float var3) {
        WaypointCategoryComponentPanelArea var4 = this.renameButtonBounds(var1, var2, var3);
        float var5 = var1 + this.getPadding() * 1.5F;
        float var6 = RangesKt.coerceAtLeast(var4.getLeft() - var5 - this.getPadding() * 0.8F, 0.0F);
        CharSequence var8 = (CharSequence) this.renamingWaypointText;
        Object var10000;
        if (var8.length() == 0) {
            boolean var9 = false;
            var10000 = "Text..";
        } else {
            var10000 = var8;
        }

        String var7 = (String) var10000;
        float var16 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(), var7, this.rowNameEditorTextSize, 0.0F, 4, null);
        float var17 = var16 + this.rowNameEditorBoxTextPadding * 2.0F;
        float var10 = var17 + this.rowNameEditorSelectedExpand;
        float var11 = RangesKt.coerceAtMost(this.rowNameEditorMinWidth, var6);
        float var12 = var6 <= 0.0F ? 0.0F : RangesKt.coerceIn(var10, var11, var6);
        float var13 = var12 > this.lastRenameInputWidth ? 70.0F : 240.0F;
        Easings var15 = Easings.INSTANCE;
        float var14 =
                this.renameWidthAnim.animate(
                        var12,
                        var13,
                        new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(var15));
        this.lastRenameInputWidth = var14;
        this.lastRenameMaxInputWidth = var6;
        return new WaypointCategoryComponentPanelArea(
                var5, var2 + this.getPadding() * 1.5F - 1.8F, var14, this.rowNameEditorHeight);
    }

    private final WaypointCategoryComponentPanelArea footerArea(
            WaypointCategoryComponentPanelArea var1) {
        float var2 = RangesKt.coerceAtMost(this.footerReservedHeight, var1.getHeight());
        return new WaypointCategoryComponentPanelArea(
                var1.getLeft(), var1.getTop() + var1.getHeight() - var2, var1.getWidth(), var2);
    }

    public final float scrollOffsetValue() {
        return this.scroll.value();
    }

    private final void renderFooter(WaypointCategoryComponentPanelArea var1, int var2, int var3) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            List var4 = this.inputBounds(var1);
            Iterable var6 = (Iterable) var4;
            boolean var7 = false;

            for (Object var9 : var6) {
                WaypointCategoryComponentFieldBounds var10 =
                        (WaypointCategoryComponentFieldBounds) var9;
                boolean var11 = false;
                if (var10.getField() == WaypointCategoryComponentInputField.NAME) {
                    WaypointCategoryComponentFieldBounds var5 =
                            (WaypointCategoryComponentFieldBounds) var9;
                    Iterable var16 = (Iterable) var4;
                    boolean var18 = false;

                    for (Object var25 : var16) {
                        WaypointCategoryComponentFieldBounds var29 =
                                (WaypointCategoryComponentFieldBounds) var25;
                        boolean var12 = false;
                        if (var29.getField() == WaypointCategoryComponentInputField.X) {
                            WaypointCategoryComponentFieldBounds var15 =
                                    (WaypointCategoryComponentFieldBounds) var25;
                            Iterable var19 = (Iterable) var4;
                            boolean var22 = false;

                            for (Object var30 : var19) {
                                WaypointCategoryComponentFieldBounds var32 =
                                        (WaypointCategoryComponentFieldBounds) var30;
                                boolean var13 = false;
                                if (var32.getField() == WaypointCategoryComponentInputField.Y) {
                                    WaypointCategoryComponentFieldBounds var17 =
                                            (WaypointCategoryComponentFieldBounds) var30;
                                    Iterable var23 = (Iterable) var4;
                                    boolean var27 = false;

                                    for (Object var33 : var23) {
                                        WaypointCategoryComponentFieldBounds var34 =
                                                (WaypointCategoryComponentFieldBounds) var33;
                                        boolean var14 = false;
                                        if (var34.getField()
                                                == WaypointCategoryComponentInputField.Z) {
                                            WaypointCategoryComponentFieldBounds var20 =
                                                    (WaypointCategoryComponentFieldBounds) var33;
                                            WaypointCategoryComponentPanelArea var24 =
                                                    this.actionButtonBounds(var1);
                                            WaypointCategoryComponentPanelArea var28 =
                                                    this.createButtonBounds(var1);
                                            this.renderInputBox(
                                                    var5,
                                                    this.nameText,
                                                    "Название",
                                                    this.focusedField
                                                            == WaypointCategoryComponentInputField
                                                                    .NAME);
                                            this.renderInputBox(
                                                    var15,
                                                    this.xText,
                                                    "X",
                                                    this.focusedField
                                                            == WaypointCategoryComponentInputField
                                                                    .X);
                                            this.renderInputBox(
                                                    var17,
                                                    this.yText,
                                                    "Y",
                                                    this.focusedField
                                                            == WaypointCategoryComponentInputField
                                                                    .Y);
                                            this.renderInputBox(
                                                    var20,
                                                    this.zText,
                                                    "Z",
                                                    this.focusedField
                                                            == WaypointCategoryComponentInputField
                                                                    .Z);
                                            this.renderActionButton(var24, var2, var3);
                                            this.renderCreateButton(var28, var2, var3);
                                            return;
                                        }
                                    }

                                    throw new NoSuchElementException(
                                            "Collection contains no element matching the predicate.");
                                }
                            }

                            throw new NoSuchElementException(
                                    "Collection contains no element matching the predicate.");
                        }
                    }

                    throw new NoSuchElementException(
                            "Collection contains no element matching the predicate.");
                }
            }

            throw new NoSuchElementException(
                    "Collection contains no element matching the predicate.");
        }
    }

    private final void renderActionButton(
            WaypointCategoryComponentPanelArea var1, int var2, int var3) {
        float var10001 = this.settingsPageOpen ? 1.0F : 0.0F;
        Easings var5 = Easings.INSTANCE;
        float var4 =
                RangesKt.coerceIn(
                        this.settingsPageAnimation.animate(
                                var10001,
                                240.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .EmphasizedDecelerateEasingAdapter(var5))),
                        0.0F,
                        1.0F);
        boolean var13 = this.inside(var1, var2, var3);
        var10001 = var13 ? 1.0F : 0.0F;
        Easings var7 = Easings.INSTANCE;
        float var6 =
                RangesKt.coerceIn(
                        this.actionButtonHoverAnimation.animate(
                                var10001,
                                170.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var7))),
                        0.0F,
                        1.0F);
        Color var14 =
                ThemeColors.INSTANCE.surface(
                        (0.01F + 0.04F * Math.max(var4, var6)) * this.getAlpha());
        Color var8 =
                ThemeColors.INSTANCE.title((0.07F + 0.04F * var4 + 0.03F * var6) * this.getAlpha());
        Color var9 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(0.55F * this.getAlpha()),
                        ThemeColors.INSTANCE.title(0.78F * this.getAlpha()),
                        Math.max(var4, var6));
        float var10 = this.inputHeight * 0.32F;
        float var11 = var1.getLeft() + var1.getWidth() * 0.5F;
        float var12 = var1.getTop() + (var1.getHeight() - var10) * 0.5F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(var14)
                .round(4.0F)
                .border(1.0F, var8)
                .draw(var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
        MsdfFont.drawCenteredText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "x",
                var11,
                var12 + var4 * 0.5F,
                var10 * (1.0F - 0.08F * var4),
                RenderColors.INSTANCE.setAlpha(var9, this.getAlpha() * (1.0F - var4)),
                0.0F,
                32,
                null);
        MsdfFont.drawCenteredText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "U",
                var11,
                var12 - (1.0F - var4) * 0.5F,
                var10 * (0.92F + 0.08F * var4),
                RenderColors.INSTANCE.setAlpha(var9, this.getAlpha() * var4),
                0.0F,
                32,
                null);
    }

    private final boolean inside(
            float var1, float var2, float var3, float var4, float var5, float var6) {
        return var5 >= var1 && var5 <= var1 + var3 && var6 >= var2 && var6 <= var2 + var4;
    }

    private final String trimTextToFit(String var1, float var2, float var3) {
        if (var2 <= 0.0F) {
            return "";
        }

        String var4 = var1;

        while (((CharSequence) var4).length() > 0
                && MsdfFont.getWidth$default(this.getDefaultFont(), var4, var3, 0.0F, 4, null)
                        > var2) {
            var4 = StringsKt.dropLast(var4, 1);
        }

        return var4;
    }

    @Override
    public void onKeyPress(int var1, int var2, int var3) {
        super.onKeyPress(var1, var2, var3);
        if (this.settingsPageOpen
                && this.focusedField == null
                && this.renamingWaypointName == null) {
            Iterable var10 = (Iterable) this.settingComponents;
            boolean var11 = false;

            for (Object var7 : var10) {
                ModuleSettingComponent var8 = (ModuleSettingComponent) var7;
                boolean var9 = false;
                var8.onKeyPress(var1, var2, var3);
            }
        } else if (this.renamingWaypointName != null) {
            this.handleWaypointRenameKey(var3);
        } else if (this.focusedField != null) {
            WaypointCategoryComponentInputField var4 = this.focusedField;
            switch (var3) {
                case 32:
                    if (var4 == WaypointCategoryComponentInputField.NAME) {
                        this.appendToField(var4, " ");
                    }

                    return;
                case 257:
                case 335:
                    this.createWaypoint();
                    return;
                case 258:
                    this.focusedField = var4.next();
                    return;
                case 259:
                    this.updateField(var4, StringsKt.dropLast(this.fieldValue(var4), 1));
                    return;
                case 261:
                    this.updateField(var4, "");
                    return;
                default:
                    String var10000 = this.resolveTypedKey(var3);
                    if (var10000 != null) {
                        String var5 = var10000;
                        this.appendKeyName(var4, var5);
                    }
            }
        }
    }

    private final float inputRowTop(WaypointCategoryComponentPanelArea var1) {
        return var1.getTop() + (var1.getHeight() - this.inputHeight) * 0.5F;
    }

    private final boolean inside(WaypointCategoryComponentPanelArea var1, float var2, float var3) {
        return this.inside(
                var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight(), var2, var3);
    }

    public final boolean isSettingsPageOpen() {
        return this.settingsPageOpen;
    }

    private final boolean canRenameWaypoint(String var1, String var2) {
        String var3 = StringsKt.trim((CharSequence) var2).toString();
        return !WaypointManager.INSTANCE.isValidName(var3)
                ? false
                : this.sameWaypointName(var1, var3) || !WaypointManager.INSTANCE.hasWaypoint(var3);
    }

    private final String resolveTypedKey(int var1) {
        boolean var9;

        String var10000 = GLFW.glfwGetKeyName(var1, 0);
        if (var10000 == null) {
            return null;
        }

        String var2 = var10000;
        if (!this.isShiftDown()) {
            return var2;
        }

        if (Intrinsics.areEqual(var2, "-")) {
            return "_";
        }

        CharSequence var3 = (CharSequence) var2;
        boolean var4 = false;
        int var5 = 0;

        while (true) {
            if (var5 >= var3.length()) {
                var9 = true;
                break;
            }

            char var6 = var3.charAt(var5);
            char var7 = var6;
            boolean var8 = false;
            if (!Character.isLetter(var7)) {
                var9 = false;
                break;
            }

            var5++;
        }

        if (var9) {
            var10000 = var2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
        } else {
            var10000 = var2;
        }

        return var10000;
    }

    private final WaypointCategoryComponentPanelArea renameButtonBounds(
            float var1, float var2, float var3) {
        WaypointCategoryComponentPanelArea var4 = this.deleteButtonBounds(var1, var2, var3);
        return new WaypointCategoryComponentPanelArea(
                var4.getLeft() - this.rowActionButtonGap - this.rowActionAreaSize,
                var4.getTop(),
                this.rowActionAreaSize,
                this.rowActionAreaSize);
    }

    public final void resetScroll() {
        this.scroll = new ScrollUtil(0.0F, 1, null);
    }

    private final WaypointCategoryComponentPanelArea createButtonBounds(
            WaypointCategoryComponentPanelArea var1) {
        return new WaypointCategoryComponentPanelArea(
                var1.getLeft() + var1.getWidth() - this.createButtonWidth,
                this.inputRowTop(var1),
                this.createButtonWidth,
                this.inputHeight);
    }

    @Override
    public void onMouseScroll(int var1, int var2, float var3) {
        super.onMouseScroll(var1, var2, var3);
        WaypointCategoryComponentPanelArea var4 = this.contentArea();
        WaypointCategoryComponentPanelArea var5 = this.footerArea(var4);
        WaypointCategoryComponentPanelArea var6 = this.listArea(var4, var5);
        if (this.inside(var6, var1, var2)) {
            if (!this.settingsPageOpen) {
                this.scrollWheel(var3);
            }
        }
    }

    private final float contentHeight(int var1) {
        return var1 <= 0 ? 0.0F : var1 * this.rowHeight + (var1 + -1) * this.getPadding();
    }

    // $VF: Unable to simplify switch on enum

    private final void updateField(WaypointCategoryComponentInputField var1, String var2) {
        switch (var1) {
            case NAME:
                this.nameText = var2;
                break;
            case X:
                this.xText = var2;
                break;
            case Y:
                this.yText = var2;
                break;
            case Z:
                this.zText = var2;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final WaypointCategoryComponentPanelArea listArea(
            WaypointCategoryComponentPanelArea var1, WaypointCategoryComponentPanelArea var2) {
        float var3 =
                RangesKt.coerceAtLeast(var2.getTop() - var1.getTop() - this.getPadding(), 0.0F);
        return new WaypointCategoryComponentPanelArea(
                var1.getLeft(), var1.getTop(), var1.getWidth(), var3);
    }

    private final void renderSettingsPage(
            WaypointCategoryComponentPanelArea var1, int var2, int var3, float var4, float var5) {
        float var6 = this.getAlpha() * var5;
        WaypointCategoryComponentPanelArea var7 = this.settingsPageBounds(var1);
        if (!(var7.getWidth() <= 0.0F) && !(var7.getHeight() <= 0.0F)) {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(ThemeColors.INSTANCE.surface(0.01F * var6))
                    .round(4.0F)
                    .border(1.0F, ThemeColors.INSTANCE.surface(0.06F * var6))
                    .draw(var7.getLeft(), var7.getTop(), var7.getWidth(), var7.getHeight());
            float var8 = this.getPadding() * 0.95F;
            float var9 = this.getPadding() * 0.75F;
            float var10 = this.getPadding() * 0.45F;
            float var11 = var7.getLeft() + var8;
            float var12 = RangesKt.coerceAtLeast(var7.getWidth() - var8 * 2.0F, 0.0F);
            float var13 = 0.0F;
            var13 = var7.getTop() + var9;
            Iterable var14 = (Iterable) this.settingComponents;
            boolean var15 = false;
            Iterable var16 = var14;
            Collection var17 = (Collection) (new ArrayList());
            boolean var18 = false;

            for (Object var20 : var16) {
                ModuleSettingComponent var21 = (ModuleSettingComponent) var20;
                boolean var22 = false;
                if (var21.getSetting().isVisible()) {
                    var17.add(var20);
                }
            }

            var14 = (Iterable & List) var17;
            var15 = false;
            int var26 = 0;

            for (Object var28 : var14) {
                int var29 = var26++;
                if (var29 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }

                ModuleSettingComponent var30 = (ModuleSettingComponent) var28;
                int var31 = var29;
                boolean var32 = false;
                if (var31 > 0) {
                    var13 += var10;
                }

                var30.setAlpha(var6);
                var30.setEnableProgress(1.0F);
                var30.setParentOpenProgress(1.0F);
                var30.setX(var11);
                var30.setY(var13);
                var30.setWidth(var12);
                var30.setHeight(var30.getComponentHeight());
                var30.render(var2, var3, var4);
                var13 += var30.getComponentHeight();
            }
        }
    }

    @Override
    public void onMouseRelease(int var1, int var2, int var3) {
        super.onMouseRelease(var1, var2, var3);
        if (this.settingsPageOpen) {
            Iterable var4 = (Iterable) this.settingComponents;
            boolean var5 = false;

            for (Object var7 : var4) {
                ModuleSettingComponent var8 = (ModuleSettingComponent) var7;
                boolean var9 = false;
                var8.onMouseRelease(var1, var2, var3);
            }
        }
    }

    private static final String render$lambda$0(WaypointManagerWayPoint var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        String var10000 = var0.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        return var10000;
    }

    private final void handleWaypointRenameKey(int var1) {
        switch (var1) {
            case 32:
                this.appendToWaypointRename(" ");
                return;
            case 256:
                this.cancelWaypointRename();
                return;
            case 257:
            case 335:
                this.saveWaypointRename();
                return;
            case 259:
                this.renamingWaypointText = StringsKt.dropLast(this.renamingWaypointText, 1);
                return;
            case 261:
                this.renamingWaypointText = "";
                return;
            default:
                String var10000 = this.resolveTypedKey(var1);
                if (var10000 != null) {
                    String var2 = var10000;
                    if (this.isAllowedWaypointNameKey(var2)) {
                        this.appendToWaypointRename(var2);
                    }
                }
        }
    }

    // $VF: Unable to simplify switch on enum

    private final void saveWaypointRename() {
        if (this.renamingWaypointName != null) {
            String var1 = this.renamingWaypointName;
            String var2 = StringsKt.trim((CharSequence) this.renamingWaypointText).toString();
            switch (WaypointManager.INSTANCE.rename(var1, var2)) {
                case RENAMED:
                case UNCHANGED:
                    this.deleteHoverAnimation.remove(var1);
                    this.renameHoverAnimation.remove(var1);
                    this.cancelWaypointRename();
                    break;
                case NOT_FOUND:
                    this.cancelWaypointRename();
                case ALREADY_EXISTS:
                case INVALID_NAME:
                case SAVE_FAILED:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final WaypointCategoryComponentPanelArea settingsPageBounds(
            WaypointCategoryComponentPanelArea var1) {
        Iterable var3 = (Iterable) this.settingComponents;
        boolean var4 = false;
        Iterable var5 = var3;
        Collection var6 = (Collection) (new ArrayList());
        boolean var7 = false;

        for (Object var9 : var5) {
            ModuleSettingComponent var10 = (ModuleSettingComponent) var9;
            boolean var11 = false;
            if (var10.getSetting().isVisible()) {
                var6.add(var9);
            }
        }

        List var2 = (List) var6;
        float var16 = this.getPadding() * 0.45F;
        float var17 = this.getPadding() * 0.75F;
        float var18 = this.getPadding() * 0.75F;
        Iterable var20 = (Iterable) var2;
        float var22 = 0.0F;
        boolean var23 = false;
        float var24 = var22;

        for (Object var12 : var20) {
            ModuleSettingComponent var13 = (ModuleSettingComponent) var12;
            float var14 = var24;
            boolean var15 = false;
            var24 = var14 + var13.getComponentHeight();
        }

        float var19 = var24 + var16 * RangesKt.coerceAtLeast(var2.size() - 1, 0);
        float var21 = RangesKt.coerceAtMost(var17 + var19 + var18, var1.getHeight());
        return new WaypointCategoryComponentPanelArea(
                var1.getLeft(), var1.getTop(), var1.getWidth(), var21);
    }

    private final void renderRowNameEditor(WaypointCategoryComponentPanelArea var1, float var2) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            Easings var4 = Easings.INSTANCE;
            float var3 =
                    this.renameFocusAnim.animate(
                            1.0F,
                            220.0F,
                            new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(var4));
            Color var21 = ThemeColors.INSTANCE.surface(var2 * 0.05F);
            Color var5 = ThemeColors.INSTANCE.title(var2 * 0.08F);
            Color var6 = ThemeColors.INSTANCE.value(var2 * 0.42F);
            Color var7 = ThemeColors.INSTANCE.value(var2 * (0.82F + 0.1F * var3));
            float var8 = this.rowNameEditorTextSize;
            CharSequence var10 = (CharSequence) this.renamingWaypointText;
            Object var10000;
            if (var10.length() == 0) {
                boolean var11 = false;
                var10000 = "";
            } else {
                var10000 = var10;
            }

            String var9 = (String) var10000;
            boolean var22 = System.currentTimeMillis() / 450L % 2L == 0L;
            float var23 =
                    MsdfFont.getWidth$default(this.getDefaultFont(), "|", var8, 0.0F, 4, null)
                            + 0.5F;
            float var12 =
                    RangesKt.coerceAtLeast(
                            var1.getWidth() - this.rowNameEditorBoxTextPadding * 2.0F - 1.0F, 0.0F);
            boolean var13 = var1.getWidth() >= this.lastRenameMaxInputWidth - 1.0F;
            String var14 = var13 ? this.trimTextToFit(var9, var12, var8) : var9;
            Color var15 = ((CharSequence) this.renamingWaypointText).length() > 0 ? var7 : var6;
            float var16 =
                    MsdfFont.getWidth$default(this.getDefaultFont(), var14, var8, 0.0F, 4, null);
            float var17 = var16 + var23;
            float var18 = var1.getLeft() + (var1.getWidth() - var17) * 0.5F;
            float var19 = var1.getTop() + 1.8F;
            MsdfFont var20 = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .color(var21)
                    .round(2.2F)
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .border(1.0F, var5)
                    .draw(var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
            MsdfFont.drawText$default(
                    var20, var14, var18, var19, var8, var15, 0.0F, 0.0F, 0.0F, 0, 0.0F, 992, null);
            if (var22) {
                MsdfFont.drawText$default(
                        var20,
                        "|",
                        var18 + var16 + 0.5F,
                        var19,
                        var8,
                        var15,
                        0.0F,
                        0.0F,
                        0.0F,
                        0,
                        0.0F,
                        992,
                        null);
            }
        }
    }

    private final boolean insideDelete(float var1, float var2, float var3, float var4, float var5) {
        WaypointCategoryComponentPanelArea var6 = this.deleteButtonBounds(var1, var2, var3);
        return this.inside(
                var6.getLeft(), var6.getTop(), var6.getWidth(), var6.getHeight(), var4, var5);
    }

    private final void renderInputBox(
            WaypointCategoryComponentFieldBounds var1, String var2, String var3, boolean var4) {
        Map var6 = (Map) this.inputFocusAnimations;
        WaypointCategoryComponentInputField var7 = var1.getField();
        boolean var8 = false;
        Object recoveredMapValue_1030 = var6.get(var7);
        Object var10000;
        if (recoveredMapValue_1030 == null) {
            boolean var10 = false;
            AnimationUtil var21 = new AnimationUtil(0.0F, 1, null);
            var6.put(var7, var21);
            var10000 = var21;
        } else {
            var10000 = recoveredMapValue_1030;
        }

        AnimationUtil recoveredMapResult_1030 = (AnimationUtil) var10000;
        float var10001 = var4 ? 1.0F : 0.0F;
        Easings var16 = Easings.INSTANCE;
        float var5 =
                RangesKt.coerceIn(
                        recoveredMapResult_1030.animate(
                                var10001,
                                190.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var16))),
                        0.0F,
                        1.0F);
        Color var17 = ThemeColors.INSTANCE.surface((0.01F + 0.03F * var5) * this.getAlpha());
        Color var18 = ThemeColors.INSTANCE.title((0.07F + 0.04F * var5) * this.getAlpha());
        Color var19 =
                StringsKt.isBlank((CharSequence) var2)
                        ? ThemeColors.INSTANCE.value(0.45F * this.getAlpha())
                        : ThemeColors.INSTANCE.title(0.76F * this.getAlpha());
        float var9 = this.inputHeight * 0.27F;
        CharSequence var11 = (CharSequence) var2;
        Object var26;
        if (StringsKt.isBlank(var11)) {
            boolean var12 = false;
            var26 = var4 ? " " : var3;
        } else {
            var26 = var11;
        }

        String var22 = (String) var26;
        float var23 = var1.getX() + this.getPadding() * 1.2F;
        float var24 = var1.getY() + (var1.getHeight() - var9) * 0.46F;
        MsdfFont var13 = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(var17)
                .round(4.0F)
                .border(1.0F, var18)
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        MsdfFont.drawText$default(
                var13, var22, var23, var24, var9, var19, 0.0F, 0.0F, 0.0F, 0, 0.0F, 992, null);
        boolean var14 = var4 && System.currentTimeMillis() / 450L % 2L == 0L;
        if (var14) {
            float var15 =
                    var23
                            + MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                    var22,
                                    var9,
                                    0.0F,
                                    4,
                                    null)
                            + 1.0F;
            MsdfFont.drawText$default(
                    var13,
                    "|",
                    var15,
                    var24,
                    var9,
                    ThemeColors.INSTANCE.title(0.86F * this.getAlpha()),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    public final void clearInputFocus() {
        this.focusedField = null;
        this.cancelWaypointRename();
    }

    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    @Override
    public void render(int var1, int var2, float var3) {
        super.render(var1, var2, var3);
        WaypointCategoryComponentPanelArea var4 = this.contentArea();
        WaypointCategoryComponentPanelArea var5 = this.footerArea(var4);
        WaypointCategoryComponentPanelArea var6 = this.listArea(var4, var5);
        this.cachedViewHeight = var6.getHeight();
        List var7 = this.filteredWayPoints();
        this.renderedWayPoints =
                this.listAnimations.update(var7, WaypointCategoryComponent::render$lambda$0);
        float var10001 = this.settingsPageOpen ? 1.0F : 0.0F;
        Easings var9 = Easings.INSTANCE;
        float var8 =
                RangesKt.coerceIn(
                        this.settingsPageAnimation.animate(
                                var10001,
                                240.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .EmphasizedDecelerateEasingAdapter(var9))),
                        0.0F,
                        1.0F);
        float var13 = 1.0F - var8;
        this.cachedTotalHeight = this.contentHeight(var7.size()) * var13;
        this.scroll.setMax(
                RangesKt.coerceAtLeast(this.cachedTotalHeight - this.cachedViewHeight, 0.0F));
        this.scroll.update();
        if (var13 > 0.001F) {
            this.renderList(
                    WaypointCategoryComponentPanelArea.copy$default(
                            var6, var6.getLeft() - var8 * 8.0F, 0.0F, 0.0F, 0.0F, 14, null),
                    this.renderedWayPoints,
                    this.scroll.value(),
                    var1,
                    var2,
                    var13);
        }

        if (var8 > 0.001F) {
            this.renderSettingsPage(
                    WaypointCategoryComponentPanelArea.copy$default(
                            var6,
                            var6.getLeft() + (1.0F - var8) * 8.0F,
                            0.0F,
                            0.0F,
                            0.0F,
                            14,
                            null),
                    var1,
                    var2,
                    var3,
                    var8);
        }

        boolean var10 = var7.isEmpty() && !this.settingsPageOpen;
        var10001 = var10 ? 1.0F : 0.0F;
        Easings var12 = Easings.INSTANCE;
        float var11 =
                RangesKt.coerceIn(
                        this.emptyStateAnimation.animate(
                                var10001,
                                190.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var12))),
                        0.0F,
                        1.0F);
        if (var11 > 0.001F) {
            this.renderEmptyState(var6, var11);
        }

        this.renderFooter(var5, var1, var2);
    }

    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    private final WaypointCategoryComponentPanelArea actionButtonBounds(
            WaypointCategoryComponentPanelArea var1) {
        WaypointCategoryComponentPanelArea var2 = this.createButtonBounds(var1);
        return new WaypointCategoryComponentPanelArea(
                var2.getLeft() - this.getPadding() - this.actionButtonSize,
                this.inputRowTop(var1),
                this.actionButtonSize,
                this.inputHeight);
    }

    public final void setSearchQuery(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "query");
        String var10000 = StringsKt.trim((CharSequence) var1).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var2 = var10000;
        if (!Intrinsics.areEqual(var2, this.normalizedSearch)) {
            this.normalizedSearch = var2;
            this.scroll = new ScrollUtil(0.0F, 1, null);
        }
    }

    public final void scrollWheel(float var1) {
        this.scroll.scroll(var1 * 2.5F);
    }

    private final boolean canCreateWaypoint() {
        String var1 = StringsKt.trim((CharSequence) this.nameText).toString();
        return WaypointManager.INSTANCE.isValidName(var1)
                        && !WaypointManager.INSTANCE.hasWaypoint(var1)
                ? StringsKt.toIntOrNull(this.xText) != null
                        && StringsKt.toIntOrNull(this.yText) != null
                        && StringsKt.toIntOrNull(this.zText) != null
                : false;
    }

    public final void setScrollProgress(float var1, boolean var2) {
        float var3 = this.scroll.max();
        if (var3 <= 0.0F) {
            this.scroll.setValue(0.0F).setTargetValue(0.0F);
        } else {
            float var4 = -var3 * RangesKt.coerceIn(var1, 0.0F, 1.0F);
            this.scroll.setTargetValue(var4);
            if (var2) {
                this.scroll.setValue(var4);
            }
        }
    }

    private final void appendToField(WaypointCategoryComponentInputField var1, String var2) {
        if (((CharSequence) var2).length() != 0) {
            String var3 = this.fieldValue(var1);
            int var4 =
                    var1 == WaypointCategoryComponentInputField.NAME
                            ? this.nameFieldMaxLength
                            : this.coordinateFieldMaxLength;
            if (var3.length() < var4) {
                this.updateField(var1, StringsKt.take(var3 + var2, var4));
            }
        }
    }

    private final void cancelWaypointRename() {
        this.renamingWaypointName = null;
        this.renamingWaypointText = "";
    }

    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 == 0) {
            WaypointCategoryComponentPanelArea var4 = this.contentArea();
            if (!this.inside(var4, var1, var2)) {
                this.clearInputFocus();
                if (this.settingsPageOpen) {
                    Iterable var18 = (Iterable) this.settingComponents;
                    boolean var19 = false;

                    for (Object var23 : var18) {
                        ModuleSettingComponent var27 = (ModuleSettingComponent) var23;
                        boolean var31 = false;
                        var27.onMouseClick(var1, var2, var3);
                    }
                }
            } else {
                WaypointCategoryComponentPanelArea var5 = this.footerArea(var4);
                WaypointCategoryComponentPanelArea var6 = this.listArea(var4, var5);
                Iterable var8 = (Iterable) this.inputBounds(var5);
                boolean var9 = false;
                Iterator var10 = var8.iterator();

                Object var10000;
                while (true) {
                    if (var10.hasNext()) {
                        Object var11 = var10.next();
                        WaypointCategoryComponentFieldBounds var12 =
                                (WaypointCategoryComponentFieldBounds) var11;
                        boolean var13 = false;
                        if (!this.inside(
                                var12.getX(),
                                var12.getY(),
                                var12.getWidth(),
                                var12.getHeight(),
                                var1,
                                var2)) {
                            continue;
                        }

                        var10000 = var11;
                        break;
                    }

                    var10000 = null;
                    break;
                }

                WaypointCategoryComponentFieldBounds var7 =
                        (WaypointCategoryComponentFieldBounds) var10000;
                if (var7 != null) {
                    this.cancelWaypointRename();
                    this.focusedField = var7.getField();
                } else if (this.insideCreateButton(var5, var1, var2)) {
                    this.cancelWaypointRename();
                    this.createWaypoint();
                } else if (this.insideActionButton(var5, var1, var2)) {
                    this.settingsPageOpen = !this.settingsPageOpen;
                    this.clearInputFocus();
                } else {
                    this.focusedField = null;
                    if (!this.settingsPageOpen) {
                        if (this.inside(var6, var1, var2)) {
                            float var22 = var6.getLeft();
                            Iterable var25 = (Iterable) this.renderedWayPoints;
                            boolean var29 = false;
                            Iterable var33 = var25;
                            Collection var36 = (Collection) (new ArrayList());
                            boolean var39 = false;

                            for (Object var15 : var33) {
                                AnimatedListItem var16 = (AnimatedListItem) var15;
                                boolean var17 = false;
                                if (var16.getPresent()) {
                                    var36.add(var15);
                                }
                            }

                            var var26 = (Iterable & List) var36;
                            boolean var30 = false;

                            for (Object var37 : var26) {
                                AnimatedListItem var40 = (AnimatedListItem) var37;
                                boolean var41 = false;
                                WaypointManagerWayPoint var42 =
                                        (WaypointManagerWayPoint) var40.getValue();
                                float var43 =
                                        var6.getTop()
                                                - this.scroll.value()
                                                + var40.getPosition()
                                                        * (this.rowHeight + this.getPadding());
                                float var44 = var43 + this.rowHeight;
                                if (var44 > var6.getTop()
                                        && var43 < var6.getTop() + var6.getHeight()) {
                                    if (this.insideDelete(var22, var43, var6.getWidth(), var1, var2)
                                            && WaypointManager.INSTANCE.remove(var42.getName())
                                                    == WaypointManagerRemoveResult.REMOVED) {
                                        this.deleteHoverAnimation.remove(var42.getName());
                                        this.renameHoverAnimation.remove(var42.getName());
                                        this.rowHoverAnimation.remove(var42.getName());
                                        if (Intrinsics.areEqual(
                                                this.renamingWaypointName, var42.getName())) {
                                            this.cancelWaypointRename();
                                        }

                                        return;
                                    }

                                    if (this.insideRename(
                                            var22, var43, var6.getWidth(), var1, var2)) {
                                        this.startWaypointRename(var42);
                                        return;
                                    }

                                    if (this.isRenamingWaypoint(var42)
                                            && this.inside(
                                                    this.rowNameEditorBounds(
                                                            var22, var43, var6.getWidth()),
                                                    var1,
                                                    var2)) {
                                        return;
                                    }
                                }
                            }

                            this.cancelWaypointRename();
                        }
                    } else {
                        this.cancelWaypointRename();
                        var8 = (Iterable) this.settingComponents;
                        var9 = false;

                        for (Object var32 : var8) {
                            ModuleSettingComponent var35 = (ModuleSettingComponent) var32;
                            boolean var38 = false;
                            var35.onMouseClick(var1, var2, var3);
                        }
                    }
                }
            }
        }
    }

    private final boolean insideCreateButton(
            WaypointCategoryComponentPanelArea var1, float var2, float var3) {
        WaypointCategoryComponentPanelArea var4 = this.createButtonBounds(var1);
        return this.inside(
                var4.getLeft(), var4.getTop(), var4.getWidth(), var4.getHeight(), var2, var3);
    }

    private final void renderCreateButton(
            WaypointCategoryComponentPanelArea var1, int var2, int var3) {
        boolean var4 = this.canCreateWaypoint();
        float var10001 = var4 ? 1.0F : 0.0F;
        Easings var6 = Easings.INSTANCE;
        float var5 =
                RangesKt.coerceIn(
                        this.createButtonAnimation.animate(
                                var10001,
                                220.0F,
                                new kotakbaz.rain.ui.animation.easing
                                        .StandardDecelerateEasingAdapter(var6)),
                        0.0F,
                        1.0F);
        AnimationUtil var10000 = this.createButtonHoverAnimation;
        var10001 = this.inside(var1, var2, var3) ? 1.0F : 0.0F;
        Easings var7 = Easings.INSTANCE;
        float var16 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001,
                                170.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var7))),
                        0.0F,
                        1.0F);
        int var17 = RangesKt.coerceIn((int) (this.getAlpha() * 255.0F), 0, 255);
        int var8 = RangesKt.coerceIn((int) (255.0F - 10.0F * var16), 0, 255);
        Color var9 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.01F + 0.025F * var16) * this.getAlpha()),
                        new Color(var8, var8, var8, var17),
                        var5);
        Color var10 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.07F + 0.05F * var16) * this.getAlpha()),
                        new Color(var8, var8, var8, var17),
                        var5);
        Color var11 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.value(0.48F * this.getAlpha()),
                        new Color(0, 0, 0, var17),
                        var5);
        float var12 = this.inputHeight * 0.27F;
        String var13 = "Создать";
        float var14 =
                var1.getLeft()
                        + (var1.getWidth()
                                        - MsdfFont.getWidth$default(
                                                FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                var13,
                                                var12,
                                                0.0F,
                                                4,
                                                null))
                                * 0.5F;
        float var15 = var1.getTop() + (var1.getHeight() - var12) * 0.46F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(var9)
                .round(4.0F)
                .border(1.0F, var10)
                .draw(var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var13,
                var14,
                var15,
                var12,
                var11,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    private final boolean sameWaypointName(String var1, String var2) {
        return StringsKt.equals(
                StringsKt.trim((CharSequence) var1).toString(),
                StringsKt.trim((CharSequence) var2).toString(),
                true);
    }

    private final boolean isShiftDown() {
        long var1 = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(var1, 340) == 1 || GLFW.glfwGetKey(var1, 344) == 1;
    }

    private final void createWaypoint() {
        if (this.canCreateWaypoint()) {
            Integer var10000 = StringsKt.toIntOrNull(this.xText);
            if (var10000 != null) {
                int var1 = var10000;
                var10000 = StringsKt.toIntOrNull(this.yText);
                if (var10000 != null) {
                    int var2 = var10000;
                    var10000 = StringsKt.toIntOrNull(this.zText);
                    if (var10000 != null) {
                        int var3 = var10000;
                        WaypointManagerAddResult var4 =
                                WaypointManager.INSTANCE.add(
                                        StringsKt.trim((CharSequence) this.nameText).toString(),
                                        false,
                                        new BlockPos(var1, var2, var3));
                        if (var4 == WaypointManagerAddResult.ADDED) {
                            this.nameText = "";
                            this.xText = "";
                            this.yText = "";
                            this.zText = "";
                            this.focusedField = null;
                        }
                    }
                }
            }
        }
    }

    private final List<WaypointManagerWayPoint> filteredWayPoints() {
        if (StringsKt.isBlank((CharSequence) this.normalizedSearch)) {
            return WaypointManager.INSTANCE.getWayPoints();
        }

        Iterable var1 = (Iterable) WaypointManager.INSTANCE.getWayPoints();
        boolean var2 = false;
        Iterable var3 = var1;
        Collection var4 = (Collection) (new ArrayList());
        boolean var5 = false;

        for (Object var7 : var3) {
            WaypointManagerWayPoint var8 = (WaypointManagerWayPoint) var7;
            boolean var9 = false;
            String var10000 = var8.getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            if (KotlinDefaults.contains$default(
                            (CharSequence) var10000,
                            (CharSequence) this.normalizedSearch,
                            false,
                            2,
                            null)
                    || KotlinDefaults.contains$default(
                            (CharSequence) ("" + var8.getX() + var8.getY() + var8.getZ()),
                            (CharSequence) this.normalizedSearch,
                            false,
                            2,
                            null)
                    || KotlinDefaults.contains$default(
                            (CharSequence) ("" + var8.getX() + var8.getY() + var8.getZ()),
                            (CharSequence) this.normalizedSearch,
                            false,
                            2,
                            null)) {
                var4.add(var7);
            }
        }

        return (List<WaypointManagerWayPoint>) var4;
    }

    private final List<WaypointCategoryComponentFieldBounds> inputBounds(
            WaypointCategoryComponentPanelArea var1) {
        float var2 = this.inputRowTop(var1);
        float var3 =
                RangesKt.coerceAtLeast(
                        var1.getWidth()
                                - this.createButtonWidth
                                - this.actionButtonSize
                                - this.getPadding() * 5.0F,
                        0.0F);
        float var4 = RangesKt.coerceAtLeast(var3 * 0.42F, 0.0F);
        float var5 = RangesKt.coerceAtLeast((var3 - var4) / 3.0F, 0.0F);
        float var6 = var1.getLeft() + var4 + this.getPadding();
        float var7 = var6 + var5 + this.getPadding();
        float var8 = var7 + var5 + this.getPadding();
        WaypointCategoryComponentFieldBounds[] var9 =
                new WaypointCategoryComponentFieldBounds[] {
                    new WaypointCategoryComponentFieldBounds(
                            WaypointCategoryComponentInputField.NAME,
                            var1.getLeft(),
                            var2,
                            var4,
                            this.inputHeight),
                    new WaypointCategoryComponentFieldBounds(
                            WaypointCategoryComponentInputField.X,
                            var6,
                            var2,
                            var5,
                            this.inputHeight),
                    new WaypointCategoryComponentFieldBounds(
                            WaypointCategoryComponentInputField.Y,
                            var7,
                            var2,
                            var5,
                            this.inputHeight),
                    new WaypointCategoryComponentFieldBounds(
                            WaypointCategoryComponentInputField.Z,
                            var8,
                            var2,
                            var5,
                            this.inputHeight)
                };
        return CollectionsKt.listOf(var9);
    }

    private final void renderRow(
            WaypointManagerWayPoint var1,
            float var2,
            float var3,
            float var4,
            int var5,
            int var6,
            float var7) {
        boolean var8 = this.inside(var2, var3, var4, this.rowHeight, var5, var6);
        boolean var9 = var8 && this.insideDelete(var2, var3, var4, var5, var6);
        boolean var10 = var8 && this.insideRename(var2, var3, var4, var5, var6);
        Map var12 = (Map) this.deleteHoverAnimation;
        String var13 = var1.getName();
        boolean var14 = false;
        Object rain$deleteCached = var12.get(var13);
        Object var10000;
        if (rain$deleteCached == null) {
            boolean var16 = false;
            AnimationUtil var43 = new AnimationUtil(0.0F, 1, null);
            var12.put(var13, var43);
            var10000 = var43;
        } else {
            var10000 = rain$deleteCached;
        }

        AnimationUtil var11 = (AnimationUtil) var10000;
        Map var34 = (Map) this.renameHoverAnimation;
        String var36 = var1.getName();
        boolean rain$renameLookup = false;
        Object rain$renameCached = var34.get(var36);
        if (rain$renameCached == null) {
            boolean var17 = false;
            AnimationUtil var47 = new AnimationUtil(0.0F, 1, null);
            var34.put(var36, var47);
            var10000 = var47;
        } else {
            var10000 = rain$renameCached;
        }

        AnimationUtil var33 = (AnimationUtil) var10000;
        Map var37 = (Map) this.rowHoverAnimation;
        String rain$rowKey = var1.getName();
        boolean rain$rowLookup = false;
        Object rain$rowCached = var37.get(rain$rowKey);
        if (rain$rowCached == null) {
            boolean var18 = false;
            AnimationUtil var51 = new AnimationUtil(0.0F, 1, null);
            var37.put(rain$rowKey, var51);
            var10000 = var51;
        } else {
            var10000 = rain$rowCached;
        }

        AnimationUtil var35 = (AnimationUtil) var10000;
        float var10001 = var9 ? 1.0F : 0.0F;
        Easings var15 = Easings.INSTANCE;
        float var38 =
                var11.animate(
                        var10001,
                        180.0F,
                        new kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter(
                                var15));
        boolean var42 = this.isRenamingWaypoint(var1);
        var10001 = !var10 && !var42 ? 0.0F : 1.0F;
        Easings var48 = Easings.INSTANCE;
        float var44 =
                var33.animate(
                        var10001,
                        180.0F,
                        new kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter(
                                var48));
        var10001 = var8 ? 1.0F : 0.0F;
        Easings var52 = Easings.INSTANCE;
        float var50 =
                RangesKt.coerceIn(
                        var35.animate(
                                var10001,
                                180.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var52))),
                        0.0F,
                        1.0F);
        float var53 = this.getAlpha() * var7;
        Color var19 = ThemeColors.INSTANCE.surface(var53 * (0.03F + 0.02F * var50));
        Color var20 = ThemeColors.INSTANCE.title(var53 * (0.06F + 0.06F * var50));
        Color var21 = ThemeColors.INSTANCE.title(var53 * 0.78F);
        Color var22 = ThemeColors.INSTANCE.value(var53 * 0.48F);
        Color var23 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(var53 * 0.35F),
                        ThemeColors.INSTANCE.title(var53 * 0.72F),
                        var44);
        Color var24 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(var53 * 0.35F),
                        ThemeColors.INSTANCE.title(var53 * 0.72F),
                        var38);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(var19)
                .round(4.0F)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0F, var20)
                .draw(var2, var3, var4, this.rowHeight);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(ThemeColors.INSTANCE.title(var53 * 0.72F))
                .round(0.3F)
                .draw(var2 + var4 - this.getPadding() * 1.5F, var3 + this.getPadding(), 2.5F, 2.5F);
        float var25 = 8.0F;
        float var26 = 5.6F;
        float var27 = var2 + this.getPadding() * 1.5F;
        float var28 = var3 + this.getPadding() * 1.5F;
        float var29 =
                var42
                        ? this.rowNameEditorBounds(var2, var3, var4).getTop()
                                + this.rowNameEditorHeight
                                + 4.0F
                        : var28 + this.getDefaultFont().getHeight(var25) + this.getPadding() / 1.5F;
        if (var42) {
            this.renderRowNameEditor(this.rowNameEditorBounds(var2, var3, var4), var53);
        } else {
            MsdfFont.drawText$default(
                    this.getDefaultFont().priority(this.textPipeline()),
                    var1.getName(),
                    var27,
                    var28,
                    var25,
                    var21,
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }

        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                "" + var1.getX() + var1.getY() + var1.getZ(),
                var27,
                var29,
                var26,
                var22,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        WaypointCategoryComponentPanelArea var30 = this.renameButtonBounds(var2, var3, var4);
        WaypointCategoryComponentPanelArea var31 = this.deleteButtonBounds(var2, var3, var4);
        float var32 = var3 + this.rowHeight * 0.5F - this.rowActionIconSize * 0.5F;
        MsdfFont.drawCenteredText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "J",
                var30.getLeft() + var30.getWidth() * 0.5F,
                var32,
                this.rowActionIconSize,
                var23,
                0.0F,
                32,
                null);
        MsdfFont.drawCenteredText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "i",
                var31.getLeft() + var31.getWidth() * 0.5F,
                var32,
                this.rowActionIconSize,
                var24,
                0.0F,
                32,
                null);
    }

    private final void renderEmptyState(WaypointCategoryComponentPanelArea var1, float var2) {
        String var3 =
                StringsKt.isBlank((CharSequence) this.normalizedSearch)
                        ? "Меток пока нет"
                        : "Ничего не найдено";
        EmptyStateRenderer.render$default(
                EmptyStateRenderer.INSTANCE,
                var3,
                var1.getLeft(),
                var1.getTop(),
                var1.getWidth(),
                var1.getHeight(),
                this.getAlpha() * var2,
                0.0F,
                0.0F,
                192,
                null);
    }

    private final void startWaypointRename(WaypointManagerWayPoint var1) {
        this.focusedField = null;
        if (!Intrinsics.areEqual(this.renamingWaypointName, var1.getName())) {
            this.renamingWaypointName = var1.getName();
            this.renamingWaypointText = var1.getName();
        }
    }

    private final boolean isRenamingWaypoint(WaypointManagerWayPoint var1) {
        return Intrinsics.areEqual(this.renamingWaypointName, var1.getName());
    }

    private final WaypointCategoryComponentPanelArea deleteButtonBounds(
            float var1, float var2, float var3) {
        return new WaypointCategoryComponentPanelArea(
                var1 + var3 - this.getPadding() - this.rowActionAreaSize,
                var2 + (this.rowHeight - this.rowActionAreaSize) * 0.5F,
                this.rowActionAreaSize,
                this.rowActionAreaSize);
    }

    // $VF: Unable to simplify switch on enum

    private final String fieldValue(WaypointCategoryComponentInputField var1) {
        return switch (var1) {
            case NAME -> this.nameText;
            case X -> this.xText;
            case Y -> this.yText;
            case Z -> this.zText;
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    public WaypointCategoryComponent(float var1, float var2) {
        this.panelWidth = var1;
        this.contentTopOffset = var2;
        this.rowHeight = 33.0F;
        this.rowNameEditorHeight = 10.8F;
        this.rowNameEditorTextSize = 5.9F;
        this.rowNameEditorBoxTextPadding = 4.0F;
        this.rowNameEditorSelectedExpand = 6.0F;
        this.rowNameEditorMinWidth = 26.0F;
        this.inputHeight = 22.0F;
        this.footerReservedHeight = 30.0F;
        this.actionButtonSize = this.inputHeight;
        this.createButtonWidth = 80.0F;
        this.rowActionAreaSize = 14.0F;
        this.rowActionButtonGap = 4.0F;
        this.rowActionIconSize = 6.2F;
        this.nameFieldMaxLength = 24;
        this.coordinateFieldMaxLength = 9;
        this.deleteHoverAnimation = new HashMap();
        this.renameHoverAnimation = new HashMap();
        this.rowHoverAnimation = new HashMap();
        this.listAnimations = new AnimatedList(0.0F, 0.0F, 3, null);
        this.inputFocusAnimations = new HashMap();
        this.createButtonAnimation = new AnimationUtil(0.0F, 1, null);
        this.createButtonHoverAnimation = new AnimationUtil(0.0F, 1, null);
        this.settingsPageAnimation = new AnimationUtil(0.0F, 1, null);
        this.actionButtonHoverAnimation = new AnimationUtil(0.0F, 1, null);
        this.emptyStateAnimation = new AnimationUtil(0.0F, 1, null);
        this.renameWidthAnim = new AnimationUtil(0.0F, 1, null);
        this.renameFocusAnim = new AnimationUtil(0.0F, 1, null);
        Iterable var3 = (Iterable) WayPointModule.INSTANCE.getSettings();
        SettingComponentFactory var4 = SettingComponentFactory.INSTANCE;
        WaypointCategoryComponent var19 = this;
        boolean var5 = false;
        Iterable var6 = var3;
        Collection var7 = (Collection) (new ArrayList());
        boolean var8 = false;
        Iterable var9 = var6;
        boolean var10 = false;

        for (Object var12 : var9) {
            Object var13 = var12;
            boolean var14 = false;
            Setting var15 = (Setting) var13;
            boolean var16 = false;
            ModuleSettingComponent var10000 = var4.create(var15);
            if (var10000 != null) {
                ModuleSettingComponent var17 = var10000;
                boolean var18 = false;
                var7.add(var17);
            }
        }

        this.settingComponents = (List<ModuleSettingComponent<?>>) var7;
        this.scroll = new ScrollUtil(0.0F, 1, null);
        this.normalizedSearch = "";
        this.renamingWaypointText = "";
        this.lastRenameInputWidth = this.rowNameEditorMinWidth;
        this.lastRenameMaxInputWidth = this.rowNameEditorMinWidth;
        this.renderedWayPoints = CollectionsKt.emptyList();
        this.nameText = "";
        this.xText = "";
        this.yText = "";
        this.zText = "";
    }

    private final boolean isAllowedWaypointNameKey(String var1) {
        CharSequence var2 = (CharSequence) var1;
        boolean var3 = false;
        int var4 = 0;

        boolean var10000;
        while (true) {
            if (var4 >= var2.length()) {
                var10000 = true;
                break;
            }

            char var5 = var2.charAt(var4);
            char var6 = var5;
            boolean var7 = false;
            if (!Character.isLetterOrDigit(var6) && var6 != '-' && var6 != '_') {
                var10000 = false;
                break;
            }

            var4++;
        }

        return var10000;
    }

    private final void renderList(
            WaypointCategoryComponentPanelArea var1,
            List<AnimatedListItem<WaypointManagerWayPoint>> var2,
            float var3,
            int var4,
            int var5,
            float var6) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            ScissorState.INSTANCE.start(
                    var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
            float var7 = var1.getTop() + var1.getHeight();
            Iterable var8 = (Iterable) var2;
            boolean var9 = false;

            for (Object var11 : var8) {
                AnimatedListItem var12 = (AnimatedListItem) var11;
                boolean var13 = false;
                float var14 =
                        var1.getTop()
                                - var3
                                + var12.getPosition() * (this.rowHeight + this.getPadding())
                                + (1.0F - var12.getPresence()) * 4.0F;
                float var15 = var14 + this.rowHeight;
                boolean var16 = var15 > var1.getTop() && var14 < var7;
                if (var16) {
                    this.renderRow(
                            (WaypointManagerWayPoint) var12.getValue(),
                            var1.getLeft(),
                            var14,
                            var1.getWidth(),
                            var4,
                            var5,
                            var12.getPresence() * var6);
                }
            }

            ScissorState.INSTANCE.end();
        }
    }

    public final float scrollViewHeight() {
        return this.cachedViewHeight;
    }

    private final WaypointCategoryComponentPanelArea contentArea() {
        float var1 = this.getX() + this.panelWidth + this.getPadding();
        float var2 = this.getX() + this.getWidth() - 13.333F;
        float var3 = this.getY() + this.contentTopOffset;
        float var4 = RangesKt.coerceAtLeast(var2 - var1, 0.0F);
        float var5 =
                RangesKt.coerceAtLeast(
                        this.getY() + this.getHeight() - var3 - this.getPadding(), 0.0F);
        return new WaypointCategoryComponentPanelArea(var1, var3, var4, var5);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void setScrollProgress$default(
            WaypointCategoryComponent waypointCategoryComponent,
            float f,
            boolean bl,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        waypointCategoryComponent.setScrollProgress(f, bl);
    }
}
