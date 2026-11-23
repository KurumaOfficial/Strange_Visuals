package kotakbaz.rain.module.modules.player;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class PingInChatModuleDisplayNameForSoundAdapter extends FunctionReferenceImpl
        implements Function1 {

    public final String invoke(String string) {
        Intrinsics.checkNotNullParameter(string, "p0");
        return PingInChatModule.access$displayNameForSound(
                (PingInChatModule) this.receiver, string);
    }

    public PingInChatModuleDisplayNameForSoundAdapter(Object object) {
        super(
                1,
                object,
                PingInChatModule.class,
                "displayNameForSound",
                "displayNameForSound(Ljava/lang/String;)Ljava/lang/String;",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((java.lang.String) p0));
    }
}
