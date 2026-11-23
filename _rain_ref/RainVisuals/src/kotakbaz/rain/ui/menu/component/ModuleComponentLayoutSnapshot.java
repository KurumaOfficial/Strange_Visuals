package kotakbaz.rain.ui.menu.component;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

public final class ModuleComponentLayoutSnapshot {
    private final float contentVisibility;
    private final float bindProgress;
    private final float moduleHeight;
    @NotNull private final float[] settingHeights;
    @NotNull private final float[] settingVisibility;
    private final float effectiveOpenProgress;
    private final float settingsHeight;

    @NotNull
    public String toString() {
        return ""
                + this.bindProgress
                + this.contentVisibility
                + this.effectiveOpenProgress
                + this.settingsHeight
                + this.moduleHeight
                + Arrays.toString(this.settingVisibility)
                + Arrays.toString(this.settingHeights);
    }

    public final float component3() {
        return this.effectiveOpenProgress;
    }

    public final float component5() {
        return this.moduleHeight;
    }

    @NotNull
    public final float[] getSettingHeights() {
        return this.settingHeights;
    }

    @NotNull
    public final float[] component7() {
        return this.settingHeights;
    }

    public final float getEffectiveOpenProgress() {
        return this.effectiveOpenProgress;
    }

    public final float component2() {
        return this.contentVisibility;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ModuleComponentLayoutSnapshot var2)) {
            return false;
        } else if (Float.compare(this.bindProgress, var2.bindProgress) != 0) {
            return false;
        } else if (Float.compare(this.contentVisibility, var2.contentVisibility) != 0) {
            return false;
        } else if (Float.compare(this.effectiveOpenProgress, var2.effectiveOpenProgress) != 0) {
            return false;
        } else if (Float.compare(this.settingsHeight, var2.settingsHeight) != 0) {
            return false;
        } else if (Float.compare(this.moduleHeight, var2.moduleHeight) != 0) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.settingVisibility, var2.settingVisibility)
                    ? false
                    : Intrinsics.areEqual(this.settingHeights, var2.settingHeights);
        }
    }

    @NotNull
    public final float[] getSettingVisibility() {
        return this.settingVisibility;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.bindProgress);
        var1 = var1 * 31 + Float.hashCode(this.contentVisibility);
        var1 = var1 * 31 + Float.hashCode(this.effectiveOpenProgress);
        var1 = var1 * 31 + Float.hashCode(this.settingsHeight);
        var1 = var1 * 31 + Float.hashCode(this.moduleHeight);
        var1 = var1 * 31 + Arrays.hashCode(this.settingVisibility);
        return var1 * 31 + Arrays.hashCode(this.settingHeights);
    }

    @NotNull
    public final ModuleComponentLayoutSnapshot copy(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull float[] var6,
            @NotNull float[] var7) {
        Intrinsics.checkNotNullParameter(var6, "settingVisibility");
        Intrinsics.checkNotNullParameter(var7, "settingHeights");
        return new ModuleComponentLayoutSnapshot(var1, var2, var3, var4, var5, var6, var7);
    }

    public final float getModuleHeight() {
        return this.moduleHeight;
    }

    @NotNull
    public final float[] component6() {
        return this.settingVisibility;
    }

    public final float getContentVisibility() {
        return this.contentVisibility;
    }

    public final float getSettingsHeight() {
        return this.settingsHeight;
    }

    public final float getBindProgress() {
        return this.bindProgress;
    }

    public final float component4() {
        return this.settingsHeight;
    }

    public final float component1() {
        return this.bindProgress;
    }

    public ModuleComponentLayoutSnapshot(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull float[] var6,
            @NotNull float[] var7) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull float[] var6,
            @NotNull float[] var7) {

        Intrinsics.checkNotNullParameter(var6, "settingVisibility");
        Intrinsics.checkNotNullParameter(var7, "settingHeights");

        return null;
    }

    private ModuleComponentLayoutSnapshot(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull float[] var6,
            @NotNull float[] var7) {
        super();
        this.bindProgress = var1;
        this.contentVisibility = var2;
        this.effectiveOpenProgress = var3;
        this.settingsHeight = var4;
        this.moduleHeight = var5;
        this.settingVisibility = var6;
        this.settingHeights = var7;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ModuleComponentLayoutSnapshot copy$default(
            ModuleComponentLayoutSnapshot moduleComponentLayoutSnapshot,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float[] fArray,
            float[] fArray2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = moduleComponentLayoutSnapshot.bindProgress;
        }
        if ((n & 2) != 0) {
            f2 = moduleComponentLayoutSnapshot.contentVisibility;
        }
        if ((n & 4) != 0) {
            f3 = moduleComponentLayoutSnapshot.effectiveOpenProgress;
        }
        if ((n & 8) != 0) {
            f4 = moduleComponentLayoutSnapshot.settingsHeight;
        }
        if ((n & 0x10) != 0) {
            f5 = moduleComponentLayoutSnapshot.moduleHeight;
        }
        if ((n & 0x20) != 0) {
            fArray = moduleComponentLayoutSnapshot.settingVisibility;
        }
        if ((n & 0x40) != 0) {
            fArray2 = moduleComponentLayoutSnapshot.settingHeights;
        }
        return moduleComponentLayoutSnapshot.copy(f, f2, f3, f4, f5, fArray, fArray2);
    }
}
