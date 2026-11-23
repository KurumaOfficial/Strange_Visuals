package kotakbaz.rain.util.color;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class QuadColor {
    @NotNull private Color color2;
    @NotNull private Color color3;
    @NotNull private Color color1;
    @NotNull private Color color4;

    @NotNull
    public final Color getColor3() {
        return this.color3;
    }

    public final void setColor3(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.color3 = var1;
    }

    @NotNull
    public final Color getColor4() {
        return this.color4;
    }

    public QuadColor(@NotNull Color var1) {
        this(prepareConstructor2(var1), var1);
    }

    public final void setColor1(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.color1 = var1;
    }

    @NotNull
    public final Color getColor2() {
        return this.color2;
    }

    @NotNull
    public final Color getColor1() {
        return this.color1;
    }

    public final void setColor2(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.color2 = var1;
    }

    public final void set(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "color");
        this.color1 = var1;
        this.color2 = var1;
        this.color3 = var1;
        this.color4 = var1;
    }

    public QuadColor(
            @NotNull Color var1, @NotNull Color var2, @NotNull Color var3, @NotNull Color var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    public final void setColor4(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.color4 = var1;
    }

    public final void set(
            @NotNull Color var1, @NotNull Color var2, @NotNull Color var3, @NotNull Color var4) {
        Intrinsics.checkNotNullParameter(var1, "c1");
        Intrinsics.checkNotNullParameter(var2, "c2");
        Intrinsics.checkNotNullParameter(var3, "c3");
        Intrinsics.checkNotNullParameter(var4, "c4");
        this.color1 = var1;
        this.color2 = var2;
        this.color3 = var3;
        this.color4 = var4;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Color var1, @NotNull Color var2, @NotNull Color var3, @NotNull Color var4) {

        Intrinsics.checkNotNullParameter(var1, "color1");
        Intrinsics.checkNotNullParameter(var2, "color2");
        Intrinsics.checkNotNullParameter(var3, "color3");
        Intrinsics.checkNotNullParameter(var4, "color4");

        return null;
    }

    private QuadColor(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Color var1,
            @NotNull Color var2,
            @NotNull Color var3,
            @NotNull Color var4) {
        super();
        this.color1 = var1;
        this.color2 = var2;
        this.color3 = var3;
        this.color4 = var4;
    }

    private static final class ConstructorPrelude2 {}

    private static ConstructorPrelude2 prepareConstructor2(@NotNull Color var1) {

        Intrinsics.checkNotNullParameter(var1, "color");

        return null;
    }

    private QuadColor(ConstructorPrelude2 constructorPrelude, @NotNull Color var1) {
        this(var1, var1, var1, var1);
    }
}
