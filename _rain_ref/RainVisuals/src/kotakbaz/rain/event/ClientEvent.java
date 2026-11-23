package kotakbaz.rain.event;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public abstract class ClientEvent {
    @NotNull private final HashMap<EventKey<?>, Object> data = new HashMap();

    public final <T> void put(@NotNull EventKey<T> var1, @NotNull T var2) {
        Intrinsics.checkNotNullParameter(var1, "key");
        Intrinsics.checkNotNullParameter(var2, "value");
        ((Map) this.data).put(var1, var2);
    }

    @Nullable
    public final <T> T get(@NotNull EventKey<T> var1) {
        Intrinsics.checkNotNullParameter(var1, "key");
        Object var10000 = this.data.get(var1);
        if (var10000 == null) {
            var10000 = null;
        }

        return (T) var10000;
    }
}
