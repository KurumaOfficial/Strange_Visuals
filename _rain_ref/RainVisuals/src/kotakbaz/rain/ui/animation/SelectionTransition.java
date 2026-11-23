package kotakbaz.rain.ui.animation;

import kotakbaz.rain.ui.animation.easing.StandardAccelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SelectionTransition<T> {
    @NotNull private final AnimationUtil animation;
    @Nullable private T next;
    private float alpha;
    @Nullable private T current;

    public final void clear() {
        this.current = null;
        this.next = null;
        this.alpha = 0.0f;
        AnimationUtil.animate$default(this.animation, 0.0f, 0.0f, null, 4, null);
    }

    @Nullable
    public final T getNext() {
        return this.next;
    }

    public SelectionTransition(@Nullable T t) {
        super();
        this.current = t;
        this.animation = new AnimationUtil(t != null ? 1.0f : 0.0f);
        this.alpha = t != null ? 1.0f : 0.0f;
    }

    public final boolean isSelected(T t) {
        return Intrinsics.areEqual(this.current, t) || Intrinsics.areEqual(this.next, t);
    }

    public final float alpha() {
        return this.alpha;
    }

    public final float updateAndGetAlpha() {
        float f;
        if (this.next != null) {
            Easings easings = Easings.INSTANCE;
            float f2 =
                    this.animation.animate(
                            0.0f, 70.0f, new StandardAccelerateEasingAdapter(easings));
            if (f2 <= 0.05f) {
                this.current = this.next;
                this.next = null;
            }
            f = f2;
        } else {
            Easings easings = Easings.INSTANCE;
            f = this.animation.animate(1.0f, 90.0f, new StandardDecelerateEasingAdapter(easings));
        }
        this.alpha = f;
        return this.alpha;
    }

    @Nullable
    public final T getCurrent() {
        return this.current;
    }

    public final boolean select(T t) {
        if (Intrinsics.areEqual(this.current, t) || this.next != null) {
            return false;
        }
        this.next = t;
        return true;
    }
}
