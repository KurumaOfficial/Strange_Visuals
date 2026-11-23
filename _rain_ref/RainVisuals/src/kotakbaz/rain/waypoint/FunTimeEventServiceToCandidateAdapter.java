package kotakbaz.rain.waypoint;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class FunTimeEventServiceToCandidateAdapter extends FunctionReferenceImpl
        implements Function1 {
    public final EventCandidate invoke(FunTimeEventServiceRawEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "p0");
        return FunTimeEventService.access$toCandidate((FunTimeEventService) this.receiver, var1);
    }

    public FunTimeEventServiceToCandidateAdapter(Object var1) {
        super(
                1,
                var1,
                FunTimeEventService.class,
                "toCandidate",
                "toCandidate(Lkotakbaz/rain/ui/menu/FunTimeEventsApi$RawEvent;)Lkotakbaz/rain/ui/menu/FunTimeEventsApi$Candidate;",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((kotakbaz.rain.waypoint.FunTimeEventServiceRawEvent) p0));
    }
}
