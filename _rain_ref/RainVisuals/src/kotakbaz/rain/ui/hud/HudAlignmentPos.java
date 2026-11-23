package kotakbaz.rain.ui.hud;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudAlignmentPos {
    private final float x;
    private final float y;

    public final float getX() {
        return this.x;
    }

    public final float component1() {
        return this.x;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HudAlignmentPos var2)) {
            return false;
        } else {
            return Float.compare(this.x, var2.x) != 0 ? false : Float.compare(this.y, var2.y) == 0;
        }
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y;
    }

    @NotNull
    public final HudAlignmentPos copy(float var1, float var2) {
        return new HudAlignmentPos(var1, var2);
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x);
        return var1 * 31 + Float.hashCode(this.y);
    }

    public final float getY() {
        return this.y;
    }

    public final float component2() {
        return this.y;
    }

    public HudAlignmentPos(float var1, float var2) {
        this.x = var1;
        this.y = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HudAlignmentPos copy$default(
            HudAlignmentPos hudAlignmentPos, float f, float f2, int n, Object object) {
        if ((n & 1) != 0) {
            f = hudAlignmentPos.x;
        }
        if ((n & 2) != 0) {
            f2 = hudAlignmentPos.y;
        }
        return hudAlignmentPos.copy(f, f2);
    }
}
