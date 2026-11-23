package kotakbaz.rain.module.modules.render;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class WayPointModuleExtractAnarchyNumberAdapter extends FunctionReferenceImpl
        implements Function1 {

    public final Integer invoke(String string) {
        Intrinsics.checkNotNullParameter(string, "p0");
        return WayPointModule.access$extractAnarchyNumber((WayPointModule) this.receiver, string);
    }

    public WayPointModuleExtractAnarchyNumberAdapter(Object object) {
        super(
                1,
                object,
                WayPointModule.class,
                "extractAnarchyNumber",
                "extractAnarchyNumber(Ljava/lang/String;)Ljava/lang/Integer;",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.String) p0));
    }
}
