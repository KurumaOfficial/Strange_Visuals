package kotakbaz.rain.ui.animation;

import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AnimatedList<K, T> {
    private final float moveDuration;
    @NotNull private final LinkedHashMap<K, AnimatedListState<T>> states;
    private final float presenceDuration;

    public final void clear() {
        this.states.clear();
    }

    public /* synthetic */ AnimatedList(
            float f, float f2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 190.0f) : f), (((n & 2) != 0) ? (f2 = 230.0f) : f2));
    }

    public AnimatedList(float f, float f2) {
        super();
        this.presenceDuration = f;
        this.moveDuration = f2;
        this.states = new LinkedHashMap();
    }

    public AnimatedList() {
        this(0.0f, 0.0f, 3, null);
    }

    public final boolean hasItems() {
        return !((Map) this.states).isEmpty();
    }

    @NotNull
    public final List<AnimatedListItem<T>> update(
            @NotNull List<? extends T> list, @NotNull Function1<? super T, ? extends K> function1) {
        int n;
        Intrinsics.checkNotNullParameter(list, "values");
        Intrinsics.checkNotNullParameter(function1, "keyOf");
        Collection<AnimatedListState<T>> collection = this.states.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable iterableStates = collection;
        boolean bl = false;
        for (Object object : iterableStates) {
            AnimatedListState<Object> animatedListState = (AnimatedListState) object;
            n = 0;
            animatedListState.setPresent(false);
        }
        Iterable<? extends T> sourceValues = list;
        bl = false;
        int n2 = 0;
        for (T sourceValue : sourceValues) {
            if ((n = n2++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            T animatedListState2 = sourceValue;
            int n3 = n;
            boolean bl2 = false;
            K k = function1.invoke(animatedListState2);
            float f = n3;
            AnimatedListState<T> animatedListState3 = this.states.get(k);
            if (animatedListState3 == null) {
                ((Map) this.states)
                        .put(
                                k,
                                new AnimatedListState<T>(
                                        animatedListState2,
                                        f,
                                        true,
                                        new AnimationUtil(0.0f, 1, null),
                                        new AnimationUtil(f + 0.16f)));
                continue;
            }
            animatedListState3.setValue(animatedListState2);
            animatedListState3.setTargetPosition(f);
            animatedListState3.setPresent(true);
        }
        ArrayList<AnimatedListItem<T>> arrayList = new ArrayList(this.states.size());
        Iterator<Map.Entry<K, AnimatedListState<T>>> iterator2 = this.states.entrySet().iterator();
        while (iterator2.hasNext()) {
            AnimatedListState<T> animatedListState = iterator2.next().getValue();
            Intrinsics.checkNotNullExpressionValue(animatedListState, "<get-value>(...)");
            Easings easings = Easings.INSTANCE;
            float f =
                    RangesKt.coerceIn(
                            animatedListState
                                    .getPresenceAnimation()
                                    .animate(
                                            animatedListState.getPresent() ? 1.0f : 0.0f,
                                            this.presenceDuration,
                                            new StandardDecelerateEasingAdapter(easings)),
                            0.0f,
                            1.0f);
            Easings easings2 = Easings.INSTANCE;
            float f2 =
                    animatedListState
                            .getPositionAnimation()
                            .animate(
                                    animatedListState.getTargetPosition(),
                                    this.moveDuration,
                                    new EmphasizedDecelerateEasingAdapter(easings2));
            if (!animatedListState.getPresent() && f <= 0.001f) {
                iterator2.remove();
                continue;
            }
            ((Collection) arrayList)
                    .add(
                            new AnimatedListItem<T>(
                                    animatedListState.getValue(),
                                    f2,
                                    f,
                                    animatedListState.getPresent()));
        }
        Comparator comparator = new AnimatedListPositionComparator();
        return CollectionsKt.sortedWith(arrayList, new AnimatedListPresenceComparator(comparator));
    }
}
