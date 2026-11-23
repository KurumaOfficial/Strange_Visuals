package kotakbaz.rain.ui.menu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class ClickGuiScreenHandleConfigPageChangedAdapter extends FunctionReferenceImpl
        implements Function1 {
    public final void invoke(boolean var1) {
        ClickGuiScreen.access$handleConfigPageChanged((ClickGuiScreen) this.receiver, var1);
    }

    public ClickGuiScreenHandleConfigPageChangedAdapter(Object var1) {
        super(
                1,
                var1,
                ClickGuiScreen.class,
                "handleConfigPageChanged",
                "handleConfigPageChanged(Z)V",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        this.invoke(((java.lang.Boolean) p0).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
