package kotakbaz.rain.render.pipeline;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.function.LongSupplier;

public final class FrameGate {
    @NotNull private final LongSupplier timeSource;
    private long lastRunNanos;

    public FrameGate(@NotNull LongSupplier var1) {
        this(prepareConstructor1(var1), var1);
    }

    public final void reset() {
        this.lastRunNanos = 0L;
    }

    public FrameGate() {
        this(null, 1, null);
    }

    public final boolean shouldExecute(int var1) {
        if (var1 <= 0) {
            return true;
        } else {
            long var2 = 1000000000L / var1;
            long var4 = this.timeSource.getAsLong();
            if (var4 - this.lastRunNanos >= var2) {
                this.lastRunNanos = var4;
                return true;
            } else {
                return false;
            }
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull LongSupplier var1) {

        Intrinsics.checkNotNullParameter(var1, "timeSource");

        return null;
    }

    private FrameGate(ConstructorPrelude1 constructorPrelude, @NotNull LongSupplier var1) {
        super();
        this.timeSource = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ FrameGate(
            LongSupplier longSupplier, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (longSupplier = System::nanoTime) : longSupplier));
    }
}
