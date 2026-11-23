package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.ui.animation.Easings;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class EmoteSlotComponent extends FunctionReferenceImpl implements Function1 {
    public EmoteSlotComponent(Object object) {
        super(1, object, Easings.class, "standardAccelerate", "standardAccelerate(F)F", 0);
    }

    public final Float invoke(float f) {
        return Float.valueOf(((Easings) this.receiver).standardAccelerate(f));
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.Number) p0).floatValue());
    }
}
