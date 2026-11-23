package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public final class Menu3DModulePlacement {
    @NotNull private final ClientWorld level;
    @NotNull private final Quaternionf rotation;
    private final float width;
    private final float height;
    @NotNull private final Vec3d center;

    @NotNull
    public final Vec3d getCenter() {
        return this.center;
    }

    @NotNull
    public final Quaternionf component3() {
        return this.rotation;
    }

    @NotNull
    public final Menu3DModulePlacement copy(
            @NotNull ClientWorld var1,
            @NotNull Vec3d var2,
            @NotNull Quaternionf var3,
            float var4,
            float var5) {
        Intrinsics.checkNotNullParameter(var1, "level");
        Intrinsics.checkNotNullParameter(var2, "center");
        Intrinsics.checkNotNullParameter(var3, "rotation");
        return new Menu3DModulePlacement(var1, var2, var3, var4, var5);
    }

    public final float component4() {
        return this.width;
    }

    @NotNull
    public String toString() {
        return "" + this.level + this.center + this.rotation + this.width + this.height;
    }

    @NotNull
    public final ClientWorld component1() {
        return this.level;
    }

    public final float getHeight() {
        return this.height;
    }

    public int hashCode() {
        int var1 = this.level.hashCode();
        var1 = var1 * 31 + this.center.hashCode();
        var1 = var1 * 31 + this.rotation.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    @NotNull
    public final Quaternionf getRotation() {
        return this.rotation;
    }

    public final float component5() {
        return this.height;
    }

    @NotNull
    public final ClientWorld getLevel() {
        return this.level;
    }

    @NotNull
    public final Vec3d component2() {
        return this.center;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof Menu3DModulePlacement var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.level, var2.level)) {
            return false;
        } else if (!Intrinsics.areEqual(this.center, var2.center)) {
            return false;
        } else if (!Intrinsics.areEqual(this.rotation, var2.rotation)) {
            return false;
        } else {
            return Float.compare(this.width, var2.width) != 0
                    ? false
                    : Float.compare(this.height, var2.height) == 0;
        }
    }

    public Menu3DModulePlacement(
            @NotNull ClientWorld var1,
            @NotNull Vec3d var2,
            @NotNull Quaternionf var3,
            float var4,
            float var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public final float getWidth() {
        return this.width;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ClientWorld var1,
            @NotNull Vec3d var2,
            @NotNull Quaternionf var3,
            float var4,
            float var5) {

        Intrinsics.checkNotNullParameter(var1, "level");
        Intrinsics.checkNotNullParameter(var2, "center");
        Intrinsics.checkNotNullParameter(var3, "rotation");

        return null;
    }

    private Menu3DModulePlacement(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ClientWorld var1,
            @NotNull Vec3d var2,
            @NotNull Quaternionf var3,
            float var4,
            float var5) {
        super();
        this.level = var1;
        this.center = var2;
        this.rotation = var3;
        this.width = var4;
        this.height = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ Menu3DModulePlacement copy$default(
            Menu3DModulePlacement menu3DModulePlacement,
            ClientWorld clientWorld,
            Vec3d vec3d,
            Quaternionf quaternionf,
            float f,
            float f2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            clientWorld = menu3DModulePlacement.level;
        }
        if ((n & 2) != 0) {
            vec3d = menu3DModulePlacement.center;
        }
        if ((n & 4) != 0) {
            quaternionf = menu3DModulePlacement.rotation;
        }
        if ((n & 8) != 0) {
            f = menu3DModulePlacement.width;
        }
        if ((n & 0x10) != 0) {
            f2 = menu3DModulePlacement.height;
        }
        return menu3DModulePlacement.copy(clientWorld, vec3d, quaternionf, f, f2);
    }
}
