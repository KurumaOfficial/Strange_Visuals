package kotakbaz.rain.ui.animation;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class AnimatedListState<T> {
    @NotNull private final AnimationUtil positionAnimation;
    private T value;
    private boolean present;
    private float targetPosition;
    @NotNull private final AnimationUtil presenceAnimation;

    public final void setValue(T var1) {
        this.value = (T) var1;
    }

    @NotNull
    public final AnimationUtil getPresenceAnimation() {
        return this.presenceAnimation;
    }

    public final void setTargetPosition(float var1) {
        this.targetPosition = var1;
    }

    public final T getValue() {
        return this.value;
    }

    public AnimatedListState(
            T var1,
            float var2,
            boolean var3,
            @NotNull AnimationUtil var4,
            @NotNull AnimationUtil var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public final boolean getPresent() {
        return this.present;
    }

    public final void setPresent(boolean var1) {
        this.present = var1;
    }

    public final float getTargetPosition() {
        return this.targetPosition;
    }

    @NotNull
    public final AnimationUtil getPositionAnimation() {
        return this.positionAnimation;
    }

    private static final class ConstructorPrelude1 {}

    private static <T> ConstructorPrelude1 prepareConstructor1(
            T var1,
            float var2,
            boolean var3,
            @NotNull AnimationUtil var4,
            @NotNull AnimationUtil var5) {

        Intrinsics.checkNotNullParameter(var4, "presenceAnimation");
        Intrinsics.checkNotNullParameter(var5, "positionAnimation");

        return null;
    }

    private AnimatedListState(
            ConstructorPrelude1 constructorPrelude,
            T var1,
            float var2,
            boolean var3,
            @NotNull AnimationUtil var4,
            @NotNull AnimationUtil var5) {
        super();
        this.value = (T) var1;
        this.targetPosition = var2;
        this.present = var3;
        this.presenceAnimation = var4;
        this.positionAnimation = var5;
    }
}
