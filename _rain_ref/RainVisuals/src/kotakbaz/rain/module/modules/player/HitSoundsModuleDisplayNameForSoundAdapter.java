package kotakbaz.rain.module.modules.player;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class HitSoundsModuleDisplayNameForSoundAdapter extends FunctionReferenceImpl
        implements Function1 {

    public final String invoke(String string) {
        Intrinsics.checkNotNullParameter(string, "p0");
        return HitSoundsModule.access$displayNameForSound((HitSoundsModule) this.receiver, string);
    }

    public HitSoundsModuleDisplayNameForSoundAdapter(Object object) {
        super(
                1,
                object,
                HitSoundsModule.class,
                "displayNameForSound",
                "displayNameForSound(Ljava/lang/String;)Ljava/lang/String;",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.String) p0));
    }
}
