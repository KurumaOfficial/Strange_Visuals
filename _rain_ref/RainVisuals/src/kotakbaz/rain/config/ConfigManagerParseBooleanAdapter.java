package kotakbaz.rain.config;

import com.google.gson.JsonElement;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigManagerParseBooleanAdapter extends FunctionReferenceImpl
        implements Function1 {
    public final Boolean invoke(JsonElement var1) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        return ConfigManager.access$parseBoolean((ConfigManager) this.receiver, var1);
    }

    public ConfigManagerParseBooleanAdapter(Object var1) {
        super(
                1,
                var1,
                ConfigManager.class,
                "parseBoolean",
                "parseBoolean(Lcom/google/gson/JsonElement;)Z",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((com.google.gson.JsonElement) p0));
    }
}
