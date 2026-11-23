package kotakbaz.rain.ui.menu;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class ClickGuiScreenDeleteReceivedCloudConfigAdapter extends FunctionReferenceImpl
        implements Function2 {
    public ClickGuiScreenDeleteReceivedCloudConfigAdapter(Object var1) {
        super(
                2,
                var1,
                ClickGuiScreen.class,
                "deleteReceivedCloudConfig",
                "deleteReceivedCloudConfig(Ljava/lang/String;Ljava/lang/String;)V",
                0);
    }

    public final void invoke(String var1, String var2) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        Intrinsics.checkNotNullParameter(var2, "p1");
        ClickGuiScreen.access$deleteReceivedCloudConfig((ClickGuiScreen) this.receiver, var1, var2);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0, java.lang.Object p1) {
        this.invoke(((java.lang.String) p0), ((java.lang.String) p1));
        return kotlin.Unit.INSTANCE;
    }
}
