package kotakbaz.rain.module.modules.render;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class TimeChangerModuleDisplayNameForTimeAdapter extends FunctionReferenceImpl
        implements Function1 {
    public TimeChangerModuleDisplayNameForTimeAdapter(Object object) {
        super(
                1,
                object,
                TimeChangerModule.class,
                "displayNameForTime",
                "displayNameForTime(Ljava/lang/String;)Ljava/lang/String;",
                0);
    }

    public final String invoke(String string) {
        Intrinsics.checkNotNullParameter(string, "p0");
        return TimeChangerModule.access$displayNameForTime(
                (TimeChangerModule) this.receiver, string);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.String) p0));
    }
}
