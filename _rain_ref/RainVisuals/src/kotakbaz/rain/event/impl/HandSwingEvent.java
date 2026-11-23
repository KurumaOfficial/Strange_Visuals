package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.CancellableEvent;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;

import org.jetbrains.annotations.NotNull;

public final class HandSwingEvent extends CancellableEvent {
    @NotNull private final MatrixStack matrices;
    @NotNull private final Arm arm;
    private final float swingProgress;
    private final float equipProgress;

    public final float getSwingProgress() {
        return this.swingProgress;
    }

    @NotNull
    public final MatrixStack getMatrices() {
        return this.matrices;
    }

    @NotNull
    public final Arm getArm() {
        return this.arm;
    }

    public final float getEquipProgress() {
        return this.equipProgress;
    }

    public HandSwingEvent(@NotNull MatrixStack var1, @NotNull Arm var2, float var3, float var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull MatrixStack var1, @NotNull Arm var2, float var3, float var4) {

        Intrinsics.checkNotNullParameter(var1, "matrices");
        Intrinsics.checkNotNullParameter(var2, "arm");

        return null;
    }

    private HandSwingEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull MatrixStack var1,
            @NotNull Arm var2,
            float var3,
            float var4) {
        super();
        this.matrices = var1;
        this.arm = var2;
        this.swingProgress = var3;
        this.equipProgress = var4;
    }
}
