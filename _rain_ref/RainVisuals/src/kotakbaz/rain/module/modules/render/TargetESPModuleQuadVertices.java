package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class TargetESPModuleQuadVertices {
    @NotNull private final Color color1;
    private final float z3;
    private final float y4;
    private final float y2;
    private final float x3;
    private final float y3;
    private final float x4;
    private final float z1;
    private final float x1;
    @NotNull private final Color color2;
    @NotNull private final Color color3;
    private final float y1;
    private final float z2;
    private final float x2;
    @NotNull private final Color color4;
    private final float z4;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TargetESPModuleQuadVertices var2)) {
            return false;
        } else if (Float.compare(this.x1, var2.x1) != 0) {
            return false;
        } else if (Float.compare(this.y1, var2.y1) != 0) {
            return false;
        } else if (Float.compare(this.z1, var2.z1) != 0) {
            return false;
        } else if (!Intrinsics.areEqual(this.color1, var2.color1)) {
            return false;
        } else if (Float.compare(this.x2, var2.x2) != 0) {
            return false;
        } else if (Float.compare(this.y2, var2.y2) != 0) {
            return false;
        } else if (Float.compare(this.z2, var2.z2) != 0) {
            return false;
        } else if (!Intrinsics.areEqual(this.color2, var2.color2)) {
            return false;
        } else if (Float.compare(this.x3, var2.x3) != 0) {
            return false;
        } else if (Float.compare(this.y3, var2.y3) != 0) {
            return false;
        } else if (Float.compare(this.z3, var2.z3) != 0) {
            return false;
        } else if (!Intrinsics.areEqual(this.color3, var2.color3)) {
            return false;
        } else if (Float.compare(this.x4, var2.x4) != 0) {
            return false;
        } else if (Float.compare(this.y4, var2.y4) != 0) {
            return false;
        } else {
            return Float.compare(this.z4, var2.z4) != 0
                    ? false
                    : Intrinsics.areEqual(this.color4, var2.color4);
        }
    }

    public final float getX4() {
        return this.x4;
    }

    public final float getY3() {
        return this.y3;
    }

    public final float component2() {
        return this.y1;
    }

    public final float component5() {
        return this.x2;
    }

    @NotNull
    public final Color component12() {
        return this.color3;
    }

    public final float component9() {
        return this.x3;
    }

    public final float getZ4() {
        return this.z4;
    }

    public final float component7() {
        return this.z2;
    }

    public final float getZ1() {
        return this.z1;
    }

    public final float component15() {
        return this.z4;
    }

    public final float getX2() {
        return this.x2;
    }

    @NotNull
    public final Color getColor4() {
        return this.color4;
    }

    @NotNull
    public final Color getColor3() {
        return this.color3;
    }

    public final float getX1() {
        return this.x1;
    }

    public TargetESPModuleQuadVertices(
            float var1,
            float var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6,
            float var7,
            @NotNull Color var8,
            float var9,
            float var10,
            float var11,
            @NotNull Color var12,
            float var13,
            float var14,
            float var15,
            @NotNull Color var16) {
        this(
                prepareConstructor1(
                        var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12,
                        var13, var14, var15, var16),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7,
                var8,
                var9,
                var10,
                var11,
                var12,
                var13,
                var14,
                var15,
                var16);
    }

    @NotNull
    public final Color getColor1() {
        return this.color1;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x1);
        var1 = var1 * 31 + Float.hashCode(this.y1);
        var1 = var1 * 31 + Float.hashCode(this.z1);
        var1 = var1 * 31 + this.color1.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.x2);
        var1 = var1 * 31 + Float.hashCode(this.y2);
        var1 = var1 * 31 + Float.hashCode(this.z2);
        var1 = var1 * 31 + this.color2.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.x3);
        var1 = var1 * 31 + Float.hashCode(this.y3);
        var1 = var1 * 31 + Float.hashCode(this.z3);
        var1 = var1 * 31 + this.color3.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.x4);
        var1 = var1 * 31 + Float.hashCode(this.y4);
        var1 = var1 * 31 + Float.hashCode(this.z4);
        return var1 * 31 + this.color4.hashCode();
    }

    public final float component3() {
        return this.z1;
    }

    public final float getY1() {
        return this.y1;
    }

    public final float getZ2() {
        return this.z2;
    }

    public final float component13() {
        return this.x4;
    }

    public final float getZ3() {
        return this.z3;
    }

    public final float component11() {
        return this.z3;
    }

    public final float getY4() {
        return this.y4;
    }

    public final float component10() {
        return this.y3;
    }

    public final float component14() {
        return this.y4;
    }

    public final float component6() {
        return this.y2;
    }

    @NotNull
    public final TargetESPModuleQuadVertices copy(
            float var1,
            float var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6,
            float var7,
            @NotNull Color var8,
            float var9,
            float var10,
            float var11,
            @NotNull Color var12,
            float var13,
            float var14,
            float var15,
            @NotNull Color var16) {
        Intrinsics.checkNotNullParameter(var4, "color1");
        Intrinsics.checkNotNullParameter(var8, "color2");
        Intrinsics.checkNotNullParameter(var12, "color3");
        Intrinsics.checkNotNullParameter(var16, "color4");
        return new TargetESPModuleQuadVertices(
                var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13,
                var14, var15, var16);
    }

    @NotNull
    public final Color component8() {
        return this.color2;
    }

    @NotNull
    public String toString() {
        return ""
                + this.x1
                + this.y1
                + this.z1
                + this.color1
                + this.x2
                + this.y2
                + this.z2
                + this.color2
                + this.x3
                + this.y3
                + this.z3
                + this.color3
                + this.x4
                + this.y4
                + this.z4
                + this.color4;
    }

    public final float component1() {
        return this.x1;
    }

    @NotNull
    public final Color getColor2() {
        return this.color2;
    }

    @NotNull
    public final Color component16() {
        return this.color4;
    }

    public final float getX3() {
        return this.x3;
    }

    @NotNull
    public final Color component4() {
        return this.color1;
    }

    public final float getY2() {
        return this.y2;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1,
            float var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6,
            float var7,
            @NotNull Color var8,
            float var9,
            float var10,
            float var11,
            @NotNull Color var12,
            float var13,
            float var14,
            float var15,
            @NotNull Color var16) {

        Intrinsics.checkNotNullParameter(var4, "color1");
        Intrinsics.checkNotNullParameter(var8, "color2");
        Intrinsics.checkNotNullParameter(var12, "color3");
        Intrinsics.checkNotNullParameter(var16, "color4");

        return null;
    }

    private TargetESPModuleQuadVertices(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6,
            float var7,
            @NotNull Color var8,
            float var9,
            float var10,
            float var11,
            @NotNull Color var12,
            float var13,
            float var14,
            float var15,
            @NotNull Color var16) {
        super();
        this.x1 = var1;
        this.y1 = var2;
        this.z1 = var3;
        this.color1 = var4;
        this.x2 = var5;
        this.y2 = var6;
        this.z2 = var7;
        this.color2 = var8;
        this.x3 = var9;
        this.y3 = var10;
        this.z3 = var11;
        this.color3 = var12;
        this.x4 = var13;
        this.y4 = var14;
        this.z4 = var15;
        this.color4 = var16;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TargetESPModuleQuadVertices copy$default(
            TargetESPModuleQuadVertices targetESPModuleQuadVertices,
            float f,
            float f2,
            float f3,
            Color color,
            float f4,
            float f5,
            float f6,
            Color color2,
            float f7,
            float f8,
            float f9,
            Color color3,
            float f10,
            float f11,
            float f12,
            Color color4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = targetESPModuleQuadVertices.x1;
        }
        if ((n & 2) != 0) {
            f2 = targetESPModuleQuadVertices.y1;
        }
        if ((n & 4) != 0) {
            f3 = targetESPModuleQuadVertices.z1;
        }
        if ((n & 8) != 0) {
            color = targetESPModuleQuadVertices.color1;
        }
        if ((n & 0x10) != 0) {
            f4 = targetESPModuleQuadVertices.x2;
        }
        if ((n & 0x20) != 0) {
            f5 = targetESPModuleQuadVertices.y2;
        }
        if ((n & 0x40) != 0) {
            f6 = targetESPModuleQuadVertices.z2;
        }
        if ((n & 0x80) != 0) {
            color2 = targetESPModuleQuadVertices.color2;
        }
        if ((n & 0x100) != 0) {
            f7 = targetESPModuleQuadVertices.x3;
        }
        if ((n & 0x200) != 0) {
            f8 = targetESPModuleQuadVertices.y3;
        }
        if ((n & 0x400) != 0) {
            f9 = targetESPModuleQuadVertices.z3;
        }
        if ((n & 0x800) != 0) {
            color3 = targetESPModuleQuadVertices.color3;
        }
        if ((n & 0x1000) != 0) {
            f10 = targetESPModuleQuadVertices.x4;
        }
        if ((n & 0x2000) != 0) {
            f11 = targetESPModuleQuadVertices.y4;
        }
        if ((n & 0x4000) != 0) {
            f12 = targetESPModuleQuadVertices.z4;
        }
        if ((n & 0x8000) != 0) {
            color4 = targetESPModuleQuadVertices.color4;
        }
        return targetESPModuleQuadVertices.copy(
                f, f2, f3, color, f4, f5, f6, color2, f7, f8, f9, color3, f10, f11, f12, color4);
    }
}
