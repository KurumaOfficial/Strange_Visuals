package dev.kuruma.core.style;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The order of style ids: by the letters, then the number as a number, then the rest, so {@code style2} comes
 * before {@code style2_new}, which comes before {@code style3}, and {@code style9} before {@code style10}.
 */
final class StyleOrder {

    private static final Pattern PARTS = Pattern.compile("^(\\D*)(\\d+)(.*)$");

    private StyleOrder() {
    }

    static int compare(String first, String second) {
        Matcher a = PARTS.matcher(first);
        Matcher b = PARTS.matcher(second);
        if (a.matches() && b.matches()) {
            int letters = a.group(1).compareTo(b.group(1));
            if (letters != 0) {
                return letters;
            }
            int number = Long.compare(Long.parseLong(a.group(2)), Long.parseLong(b.group(2)));
            if (number != 0) {
                return number;
            }
            return a.group(3).compareTo(b.group(3));
        }
        return first.compareTo(second);
    }
}
