package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.ui.animation.AnimationUtil;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AvatarCategoryComponentModuleLayoutState {
    private float targetY;
    private float preparedHeight;
    private boolean present;
    @NotNull private final ModuleSettingsPanel component;
    private float targetColumn;
    @NotNull private final AnimationUtil presenceAnimation;

    public int hashCode() {
        int var1 = this.component.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.present);
        var1 = var1 * 31 + Float.hashCode(this.targetColumn);
        var1 = var1 * 31 + Float.hashCode(this.targetY);
        var1 = var1 * 31 + Float.hashCode(this.preparedHeight);
        return var1 * 31 + this.presenceAnimation.hashCode();
    }

    public final float getTargetY() {
        return this.targetY;
    }

    public final float getTargetColumn() {
        return this.targetColumn;
    }

    public final float getPreparedHeight() {
        return this.preparedHeight;
    }

    public final void setPreparedHeight(float var1) {
        this.preparedHeight = var1;
    }

    public AvatarCategoryComponentModuleLayoutState(
            @NotNull ModuleSettingsPanel var1,
            boolean var2,
            float var3,
            float var4,
            float var5,
            @NotNull AnimationUtil var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final void setTargetY(float var1) {
        this.targetY = var1;
    }

    public final boolean getPresent() {
        return this.present;
    }

    @NotNull
    public final AnimationUtil component6() {
        return this.presenceAnimation;
    }

    public final float component4() {
        return this.targetY;
    }

    public final float component3() {
        return this.targetColumn;
    }

    @NotNull
    public String toString() {
        return "ModuleLayoutState(component="
                + this.component
                + ", present="
                + this.present
                + ", targetColumn="
                + this.targetColumn
                + ", targetY="
                + this.targetY
                + ", preparedHeight="
                + this.preparedHeight
                + ", presenceAnimation="
                + this.presenceAnimation
                + ")";
    }

    @NotNull
    public final ModuleSettingsPanel component1() {
        return this.component;
    }

    @NotNull
    public final AnimationUtil getPresenceAnimation() {
        return this.presenceAnimation;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AvatarCategoryComponentModuleLayoutState var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.component, var2.component)) {
            return false;
        } else if (this.present != var2.present) {
            return false;
        } else if (Float.compare(this.targetColumn, var2.targetColumn) != 0) {
            return false;
        } else if (Float.compare(this.targetY, var2.targetY) != 0) {
            return false;
        } else {
            return Float.compare(this.preparedHeight, var2.preparedHeight) != 0
                    ? false
                    : Intrinsics.areEqual(this.presenceAnimation, var2.presenceAnimation);
        }
    }

    @NotNull
    public final ModuleSettingsPanel getComponent() {
        return this.component;
    }

    public final void setTargetColumn(float var1) {
        this.targetColumn = var1;
    }

    public final void setPresent(boolean var1) {
        this.present = var1;
    }

    public final boolean component2() {
        return this.present;
    }

    public final float component5() {
        return this.preparedHeight;
    }

    @NotNull
    public final AvatarCategoryComponentModuleLayoutState copy(
            @NotNull ModuleSettingsPanel var1,
            boolean var2,
            float var3,
            float var4,
            float var5,
            @NotNull AnimationUtil var6) {
        Intrinsics.checkNotNullParameter(var1, "component");
        Intrinsics.checkNotNullParameter(var6, "presenceAnimation");
        return new AvatarCategoryComponentModuleLayoutState(var1, var2, var3, var4, var5, var6);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ModuleSettingsPanel var1,
            boolean var2,
            float var3,
            float var4,
            float var5,
            @NotNull AnimationUtil var6) {

        Intrinsics.checkNotNullParameter(var1, "component");
        Intrinsics.checkNotNullParameter(var6, "presenceAnimation");

        return null;
    }

    private AvatarCategoryComponentModuleLayoutState(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ModuleSettingsPanel var1,
            boolean var2,
            float var3,
            float var4,
            float var5,
            @NotNull AnimationUtil var6) {
        super();
        this.component = var1;
        this.present = var2;
        this.targetColumn = var3;
        this.targetY = var4;
        this.preparedHeight = var5;
        this.presenceAnimation = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AvatarCategoryComponentModuleLayoutState copy$default(
            AvatarCategoryComponentModuleLayoutState avatarCategoryComponentModuleLayoutState,
            ModuleSettingsPanel moduleSettingsPanel,
            boolean bl,
            float f,
            float f2,
            float f3,
            AnimationUtil animationUtil,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            moduleSettingsPanel = avatarCategoryComponentModuleLayoutState.component;
        }
        if ((n & 2) != 0) {
            bl = avatarCategoryComponentModuleLayoutState.present;
        }
        if ((n & 4) != 0) {
            f = avatarCategoryComponentModuleLayoutState.targetColumn;
        }
        if ((n & 8) != 0) {
            f2 = avatarCategoryComponentModuleLayoutState.targetY;
        }
        if ((n & 0x10) != 0) {
            f3 = avatarCategoryComponentModuleLayoutState.preparedHeight;
        }
        if ((n & 0x20) != 0) {
            animationUtil = avatarCategoryComponentModuleLayoutState.presenceAnimation;
        }
        return avatarCategoryComponentModuleLayoutState.copy(
                moduleSettingsPanel, bl, f, f2, f3, animationUtil);
    }

    public /* synthetic */ AvatarCategoryComponentModuleLayoutState(
            ModuleSettingsPanel moduleSettingsPanel,
            boolean bl,
            float f,
            float f2,
            float f3,
            AnimationUtil animationUtil,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                moduleSettingsPanel,
                (((n & 2) != 0) ? (bl = false) : bl),
                (((n & 4) != 0) ? (f = 0.0f) : f),
                (((n & 8) != 0) ? (f2 = 0.0f) : f2),
                (((n & 0x10) != 0) ? (f3 = 0.0f) : f3),
                (((n & 0x20) != 0)
                        ? (animationUtil = new AnimationUtil(0.0f, 1, null))
                        : animationUtil));
    }
}
