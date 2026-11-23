package kotakbaz.rain.ui.emote;

import kotakbaz.rain.ui.animation.Easings;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class EmoteWheelEmphasizedDecelerateAdapter extends FunctionReferenceImpl
        implements Function1 {
    public EmoteWheelEmphasizedDecelerateAdapter(Object object) {
        super(1, object, Easings.class, "emphasizedDecelerate", "emphasizedDecelerate(F)F", 0);
    }

    public final Float invoke(float f) {
        return Float.valueOf(((Easings) this.receiver).emphasizedDecelerate(f));
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.Number) p0).floatValue());
    }
}
