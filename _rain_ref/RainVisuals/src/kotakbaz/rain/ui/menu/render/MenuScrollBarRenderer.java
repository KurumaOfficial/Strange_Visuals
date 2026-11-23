package kotakbaz.rain.ui.menu.render;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

import java.io.File;

public final class MenuScrollBarRenderer extends FunctionReferenceImpl implements Function1 {
    public static final MenuScrollBarRenderer INSTANCE;

    public final String invoke(File var1) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        return var1.getName();
    }

    public MenuScrollBarRenderer() {
        super(1, File.class, "getName", "getName()Ljava/lang/String;", 0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.io.File) p0));
    }

    static {
        INSTANCE = new MenuScrollBarRenderer();
    }
}
