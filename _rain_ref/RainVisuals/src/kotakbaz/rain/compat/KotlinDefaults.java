package kotakbaz.rain.compat;

import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import java.util.List;

/** Supplies explicit arguments for Kotlin default-argument entry points hidden from javac. */
public final class KotlinDefaults {
    private KotlinDefaults() {}

    public static boolean contains$default(
            CharSequence s, CharSequence value, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.contains(s, value, (mask & 2) == 0 && ignoreCase);
    }

    public static boolean contains$default(
            CharSequence s, char value, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.contains(s, value, (mask & 2) == 0 && ignoreCase);
    }

    public static boolean startsWith$default(
            String s, String value, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.startsWith(s, value, (mask & 2) == 0 && ignoreCase);
    }

    public static boolean endsWith$default(
            String s, String value, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.endsWith(s, value, (mask & 2) == 0 && ignoreCase);
    }

    public static boolean endsWith$default(
            CharSequence s, char value, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.endsWith(s, value, (mask & 2) == 0 && ignoreCase);
    }

    public static String replace$default(
            String s, String from, String to, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.replace(s, from, to, (mask & 4) == 0 && ignoreCase);
    }

    public static String replace$default(
            String s, char from, char to, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.replace(s, from, to, (mask & 4) == 0 && ignoreCase);
    }

    public static int indexOf$default(
            CharSequence s, String value, int start, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.indexOf(
                s, value, (mask & 2) == 0 ? start : 0, (mask & 4) == 0 && ignoreCase);
    }

    public static int indexOf$default(
            CharSequence s, char value, int start, boolean ignoreCase, int mask, Object unused) {
        return StringsKt.indexOf(
                s, value, (mask & 2) == 0 ? start : 0, (mask & 4) == 0 && ignoreCase);
    }

    public static String substringBefore$default(
            String s, char delimiter, String missing, int mask, Object unused) {
        return StringsKt.substringBefore(s, delimiter, (mask & 2) == 0 ? missing : s);
    }

    public static List<String> split$default(
            CharSequence s,
            char[] delimiters,
            boolean ignoreCase,
            int limit,
            int mask,
            Object unused) {
        return StringsKt.split(
                s, delimiters, (mask & 2) == 0 && ignoreCase, (mask & 4) == 0 ? limit : 0);
    }

    public static List<String> split$default(
            CharSequence s,
            String[] delimiters,
            boolean ignoreCase,
            int limit,
            int mask,
            Object unused) {
        return StringsKt.split(
                s, delimiters, (mask & 2) == 0 && ignoreCase, (mask & 4) == 0 ? limit : 0);
    }

    public static <T> String joinToString$default(
            Iterable<? extends T> values,
            CharSequence separator,
            CharSequence prefix,
            CharSequence postfix,
            int limit,
            CharSequence truncated,
            Function1<? super T, ? extends CharSequence> transform,
            int mask,
            Object unused) {
        return CollectionsKt.joinToString(
                values,
                (mask & 1) == 0 ? separator : ", ",
                (mask & 2) == 0 ? prefix : "",
                (mask & 4) == 0 ? postfix : "",
                (mask & 8) == 0 ? limit : -1,
                (mask & 16) == 0 ? truncated : "...",
                (mask & 32) == 0 ? transform : null);
    }

    public static MatchResult find$default(
            Regex regex, CharSequence input, int start, int mask, Object unused) {
        return regex.find(input, (mask & 2) == 0 ? start : 0);
    }

    public static Sequence<MatchResult> findAll$default(
            Regex regex, CharSequence input, int start, int mask, Object unused) {
        return regex.findAll(input, (mask & 2) == 0 ? start : 0);
    }

    public static void fill$default(
            long[] array, long value, int from, int to, int mask, Object unused) {
        ArraysKt.fill(
                array, value, (mask & 2) == 0 ? from : 0, (mask & 4) == 0 ? to : array.length);
    }
}
