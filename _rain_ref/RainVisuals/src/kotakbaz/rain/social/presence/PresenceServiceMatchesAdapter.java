package kotakbaz.rain.social.presence;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

public final class PresenceServiceMatchesAdapter extends FunctionReferenceImpl
        implements Function1 {
    public PresenceServiceMatchesAdapter(Object object) {
        super(1, object, Regex.class, "matches", "matches(Ljava/lang/CharSequence;)Z", 0);
    }

    public final Boolean invoke(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "p0");
        return ((Regex) this.receiver).matches(charSequence);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.CharSequence) p0));
    }
}
