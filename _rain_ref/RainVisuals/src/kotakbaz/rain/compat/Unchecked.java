package kotakbaz.rain.compat;

/** Retains the original exception object at Java boundaries recovered from Kotlin code. */
public final class Unchecked {
    private Unchecked() {}

    public static RuntimeException rethrow(Throwable error) {
        return Unchecked.<RuntimeException>raise(error);
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException raise(Throwable error) throws E {
        throw (E) error;
    }
}
