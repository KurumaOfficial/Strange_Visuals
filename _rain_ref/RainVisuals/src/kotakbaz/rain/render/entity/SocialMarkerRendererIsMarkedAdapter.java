package kotakbaz.rain.render.entity;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.text.Text;

public final class SocialMarkerRendererIsMarkedAdapter extends FunctionReferenceImpl
        implements Function1 {
    public SocialMarkerRendererIsMarkedAdapter(Object object) {
        super(
                1,
                object,
                SocialMarkerRenderer.class,
                "isMarked",
                "isMarked(Lnet/minecraft/network/chat/Component;)Z",
                0);
    }

    public final Boolean invoke(Text text) {
        Intrinsics.checkNotNullParameter(text, "p0");
        return SocialMarkerRenderer.isMarked(text);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((net.minecraft.text.Text) p0));
    }
}
