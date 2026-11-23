package kotakbaz.rain.ui.menu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class ClickGuiScreenUpdateExistingConfigAdapter extends FunctionReferenceImpl
        implements Function1 {
    public ClickGuiScreenUpdateExistingConfigAdapter(Object var1) {
        super(
                1,
                var1,
                ClickGuiScreen.class,
                "updateExistingConfig",
                "updateExistingConfig(Ljava/lang/String;)V",
                0);
    }

    public final void invoke(String var1) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        ClickGuiScreen.access$updateExistingConfig((ClickGuiScreen) this.receiver, var1);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        this.invoke(((java.lang.String) p0));
        return kotlin.Unit.INSTANCE;
    }
}
