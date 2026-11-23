package kotakbaz.rain.ui.menu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class ClickGuiScreenRequestEventAnarchyJoinAdapter extends FunctionReferenceImpl
        implements Function1 {
    public final void invoke(int var1) {
        ClickGuiScreen.access$requestEventAnarchyJoin((ClickGuiScreen) this.receiver, var1);
    }

    public ClickGuiScreenRequestEventAnarchyJoinAdapter(Object var1) {
        super(
                1,
                var1,
                ClickGuiScreen.class,
                "requestEventAnarchyJoin",
                "requestEventAnarchyJoin(I)V",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        this.invoke(((java.lang.Number) p0).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
