package kotakbaz.rain.ui.animation;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnimatedTextLayer {
    private final float offsetY;
    @NotNull private final String text;
    private final float alpha;

    public final float component3() {
        return this.offsetY;
    }

    @NotNull
    public String toString() {
        return this.text + this.alpha + this.offsetY;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AnimatedTextLayer var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.text, var2.text)) {
            return false;
        } else {
            return Float.compare(this.alpha, var2.alpha) != 0
                    ? false
                    : Float.compare(this.offsetY, var2.offsetY) == 0;
        }
    }

    @NotNull
    public final String component1() {
        return this.text;
    }

    @NotNull
    public final AnimatedTextLayer copy(@NotNull String var1, float var2, float var3) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return new AnimatedTextLayer(var1, var2, var3);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float component2() {
        return this.alpha;
    }

    public int hashCode() {
        int var1 = this.text.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.alpha);
        return var1 * 31 + Float.hashCode(this.offsetY);
    }

    public AnimatedTextLayer(@NotNull String var1, float var2, float var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, float var2, float var3) {

        Intrinsics.checkNotNullParameter(var1, "text");

        return null;
    }

    private AnimatedTextLayer(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, float var2, float var3) {
        super();
        this.text = var1;
        this.alpha = var2;
        this.offsetY = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AnimatedTextLayer copy$default(
            AnimatedTextLayer animatedTextLayer,
            String string,
            float f,
            float f2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = animatedTextLayer.text;
        }
        if ((n & 2) != 0) {
            f = animatedTextLayer.alpha;
        }
        if ((n & 4) != 0) {
            f2 = animatedTextLayer.offsetY;
        }
        return animatedTextLayer.copy(string, f, f2);
    }
}
