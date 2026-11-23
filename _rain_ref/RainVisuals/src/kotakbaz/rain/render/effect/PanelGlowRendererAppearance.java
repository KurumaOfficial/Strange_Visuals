package kotakbaz.rain.render.effect;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class PanelGlowRendererAppearance {
    private final float spread;
    private final float blur;
    @NotNull private final Color color;

    public final float getBlur() {
        return this.blur;
    }

    public final float component2() {
        return this.spread;
    }

    public PanelGlowRendererAppearance(float var1, float var2, @NotNull Color var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof PanelGlowRendererAppearance var2)) {
            return false;
        } else if (Float.compare(this.blur, var2.blur) != 0) {
            return false;
        } else {
            return Float.compare(this.spread, var2.spread) != 0
                    ? false
                    : Intrinsics.areEqual(this.color, var2.color);
        }
    }

    @NotNull
    public final PanelGlowRendererAppearance copy(float var1, float var2, @NotNull Color var3) {
        Intrinsics.checkNotNullParameter(var3, "color");
        return new PanelGlowRendererAppearance(var1, var2, var3);
    }

    @NotNull
    public final Color component3() {
        return this.color;
    }

    @NotNull
    public String toString() {
        return "" + this.blur + this.spread + this.color;
    }

    public final float getSpread() {
        return this.spread;
    }

    public final float component1() {
        return this.blur;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.blur);
        var1 = var1 * 31 + Float.hashCode(this.spread);
        return var1 * 31 + this.color.hashCode();
    }

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1, float var2, @NotNull Color var3) {

        Intrinsics.checkNotNullParameter(var3, "color");

        return null;
    }

    private PanelGlowRendererAppearance(
            ConstructorPrelude1 constructorPrelude, float var1, float var2, @NotNull Color var3) {
        super();
        this.blur = var1;
        this.spread = var2;
        this.color = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ PanelGlowRendererAppearance copy$default(
            PanelGlowRendererAppearance panelGlowRendererAppearance,
            float f,
            float f2,
            Color color,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = panelGlowRendererAppearance.blur;
        }
        if ((n & 2) != 0) {
            f2 = panelGlowRendererAppearance.spread;
        }
        if ((n & 4) != 0) {
            color = panelGlowRendererAppearance.color;
        }
        return panelGlowRendererAppearance.copy(f, f2, color);
    }
}
