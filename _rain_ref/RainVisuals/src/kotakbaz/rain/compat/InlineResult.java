package kotakbaz.rain.compat;

/** Java access to the erased representation used by Kotlin's Result inline class. */
public final class InlineResult {
    private InlineResult() {}

    public static Object constructor_impl(Object value) {
        return value;
    }

    public static boolean isFailure_impl(Object value) {
        return value instanceof kotlin.Result.Failure;
    }

    public static boolean isSuccess_impl(Object value) {
        return !isFailure_impl(value);
    }

    public static Throwable exceptionOrNull_impl(Object value) {
        return value instanceof kotlin.Result.Failure failure ? failure.exception : null;
    }
}
