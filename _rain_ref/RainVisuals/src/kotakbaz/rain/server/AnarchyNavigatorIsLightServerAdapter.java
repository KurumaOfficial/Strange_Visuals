package kotakbaz.rain.server;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class AnarchyNavigatorIsLightServerAdapter extends FunctionReferenceImpl
        implements Function1 {

    public final Boolean invoke(AnarchyNavigatorMenuEntry anarchyNavigatorMenuEntry) {
        Intrinsics.checkNotNullParameter(anarchyNavigatorMenuEntry, "p0");
        return AnarchyNavigator.access$isLightServer(
                (AnarchyNavigator) this.receiver, anarchyNavigatorMenuEntry);
    }

    public AnarchyNavigatorIsLightServerAdapter(Object object) {
        super(
                1,
                object,
                AnarchyNavigator.class,
                "isLightServer",
                "isLightServer(Lkotakbaz/rain/ui/inventory/HwAnarchyHelperController$MenuEntry;)Z",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((kotakbaz.rain.server.AnarchyNavigatorMenuEntry) p0));
    }
}
