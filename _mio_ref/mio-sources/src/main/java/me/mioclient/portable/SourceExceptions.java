package me.mioclient.portable;

/** Java checked-exception notation; Gradle removes these audited intrinsics from emitted classes. */
public final class SourceExceptions {
    private SourceExceptions() {}

    @SuppressWarnings("unchecked")
    public static <E extends Throwable> RuntimeException propagate(Throwable exception) throws E {
        throw (E) exception;
    }

    public static <E extends Throwable> void declared() throws E {
        // The generic throws clause represents declarations erased from the captured API.
    }
}
