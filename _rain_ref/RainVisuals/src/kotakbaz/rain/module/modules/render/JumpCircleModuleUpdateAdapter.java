package kotakbaz.rain.module.modules.render;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class JumpCircleModuleUpdateAdapter extends FunctionReferenceImpl
        implements Function1 {
    public static final JumpCircleModuleUpdateAdapter INSTANCE;

    public JumpCircleModuleUpdateAdapter() {
        super(1, JumpCircleModuleCircle.class, "update", "update()Z", 0);
    }

    public final Boolean invoke(JumpCircleModuleCircle jumpCircleModuleCircle) {
        Intrinsics.checkNotNullParameter(jumpCircleModuleCircle, "p0");
        return jumpCircleModuleCircle.update();
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((kotakbaz.rain.module.modules.render.JumpCircleModuleCircle) p0));
    }

    static {
        INSTANCE = new JumpCircleModuleUpdateAdapter();
    }
}
