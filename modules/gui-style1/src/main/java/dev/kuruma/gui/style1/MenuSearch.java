package dev.kuruma.gui.style1;

import java.util.Locale;

/** Case-insensitive substring matching used by the menu search. */
final class MenuSearch {

    private MenuSearch() {
    }

    /** Normalises a query once, so a scan does not lowercase every entry. */
    static String normalise(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }

    /** @param haystack already normalised text */
    static boolean matches(String haystack, String normalisedQuery) {
        return normalisedQuery.isEmpty() || haystack.contains(normalisedQuery);
    }
}
