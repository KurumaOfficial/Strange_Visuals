package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Replaces protected names in a text as the reference's name protection did: a text that is
 * exactly the name becomes the replacement; otherwise the name is replaced wherever it stands as a
 * whole word, case ignored, and where it touches a formatting code. Patterns are compiled once per
 * set of names.
 */
final class NameFilter {

    private NameProtectValue compiledFor;
    private Pattern[] patterns = new Pattern[0];

    CharSequence apply(CharSequence text, NameProtectValue value) {
        if (value == null || value.names().isEmpty() || text.isEmpty()) {
            return text;
        }
        if (value != compiledFor) {
            compile(value);
        }
        String result = text.toString();
        String replacement = value.replacement();
        for (int i = 0; i < patterns.length; i++) {
            String name = value.names().get(i);
            if (name.isEmpty()) {
                continue;
            }
            if (result.equalsIgnoreCase(name)) {
                return replacement;
            }
            if (!containsIgnoreCase(result, name)) {
                continue;
            }
            result = patterns[i].matcher(result).replaceAll(Matcher.quoteReplacement(replacement));
            result = result.replace("⏏" + name, "⏏" + replacement).replace(name + "§", replacement + "§");
        }
        return result;
    }

    private void compile(NameProtectValue value) {
        patterns = new Pattern[value.names().size()];
        for (int i = 0; i < patterns.length; i++) {
            patterns[i] = Pattern.compile("(?i)\\b" + Pattern.quote(value.names().get(i)) + "\\b");
        }
        compiledFor = value;
    }

    private static boolean containsIgnoreCase(String text, String part) {
        return text.toLowerCase(java.util.Locale.ROOT).contains(part.toLowerCase(java.util.Locale.ROOT));
    }
}
