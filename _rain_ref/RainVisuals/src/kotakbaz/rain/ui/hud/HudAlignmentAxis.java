package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudAlignmentAxis {
    private final float pos;
    @Nullable private final Float guide;

    public final float component1() {
        return this.pos;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.pos);
        return var1 * 31 + (this.guide == null ? 0 : this.guide.hashCode());
    }

    @NotNull
    public String toString() {
        return "" + this.pos + this.guide;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HudAlignmentAxis var2)) {
            return false;
        } else {
            return Float.compare(this.pos, var2.pos) != 0
                    ? false
                    : Intrinsics.areEqual(this.guide, var2.guide);
        }
    }

    public final float getPos() {
        return this.pos;
    }

    @Nullable
    public final Float getGuide() {
        return this.guide;
    }

    @Nullable
    public final Float component2() {
        return this.guide;
    }

    @NotNull
    public final HudAlignmentAxis copy(float var1, @Nullable Float var2) {
        return new HudAlignmentAxis(var1, var2);
    }

    public HudAlignmentAxis(float var1, @Nullable Float var2) {
        this.pos = var1;
        this.guide = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HudAlignmentAxis copy$default(
            HudAlignmentAxis hudAlignmentAxis, float f, Float f2, int n, Object object) {
        if ((n & 1) != 0) {
            f = hudAlignmentAxis.pos;
        }
        if ((n & 2) != 0) {
            f2 = hudAlignmentAxis.guide;
        }
        return hudAlignmentAxis.copy(f, f2);
    }
}
