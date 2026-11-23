package kotakbaz.rain.ui.animation;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnimatedListItem<T> {
    private final float position;
    private final T value;
    private final float presence;
    private final boolean present;

    public final boolean component4() {
        return this.present;
    }

    public AnimatedListItem(T var1, float var2, float var3, boolean var4) {
        this.value = (T) var1;
        this.position = var2;
        this.presence = var3;
        this.present = var4;
    }

    public final boolean getPresent() {
        return this.present;
    }

    public final T getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "" + this.value + this.position + this.presence + this.present;
    }

    public final float component2() {
        return this.position;
    }

    @NotNull
    public final AnimatedListItem<T> copy(T var1, float var2, float var3, boolean var4) {
        return new AnimatedListItem<>((T) var1, var2, var3, var4);
    }

    public final float getPosition() {
        return this.position;
    }

    public final float getPresence() {
        return this.presence;
    }

    public final T component1() {
        return this.value;
    }

    public int hashCode() {
        int var1 = this.value == null ? 0 : this.value.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.position);
        var1 = var1 * 31 + Float.hashCode(this.presence);
        return var1 * 31 + Boolean.hashCode(this.present);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AnimatedListItem var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.value, var2.value)) {
            return false;
        } else if (Float.compare(this.position, var2.position) != 0) {
            return false;
        } else {
            return Float.compare(this.presence, var2.presence) != 0
                    ? false
                    : this.present == var2.present;
        }
    }

    public final float component3() {
        return this.presence;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AnimatedListItem copy$default(
            AnimatedListItem animatedListItem,
            Object object,
            float f,
            float f2,
            boolean bl,
            int n,
            Object object2) {
        if ((n & 1) != 0) {
            object = animatedListItem.value;
        }
        if ((n & 2) != 0) {
            f = animatedListItem.position;
        }
        if ((n & 4) != 0) {
            f2 = animatedListItem.presence;
        }
        if ((n & 8) != 0) {
            bl = animatedListItem.present;
        }
        return animatedListItem.copy(object, f, f2, bl);
    }
}
