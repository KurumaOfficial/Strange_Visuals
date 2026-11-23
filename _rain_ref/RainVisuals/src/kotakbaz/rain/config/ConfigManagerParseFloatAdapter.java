package kotakbaz.rain.config;

import com.google.gson.JsonElement;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigManagerParseFloatAdapter extends FunctionReferenceImpl
        implements Function1 {
    public ConfigManagerParseFloatAdapter(Object var1) {
        super(
                1,
                var1,
                ConfigManager.class,
                "parseFloat",
                "parseFloat(Lcom/google/gson/JsonElement;)F",
                0);
    }

    public final Float invoke(JsonElement var1) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        return ConfigManager.access$parseFloat((ConfigManager) this.receiver, var1);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((com.google.gson.JsonElement) p0));
    }
}
