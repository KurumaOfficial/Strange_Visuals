package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;

/** Replaces complete names in one pass, so aliases never participate in a later match. */
final class NameFilter {

    private NameProtectValue compiledFor;
    private Pattern pattern;
    private Map<String, String> aliases = Map.of();

    CharSequence apply(CharSequence text, NameProtectValue value) {
        if (text.isEmpty() || !hasAliases(value)) {
            return text;
        }
        Matcher matcher = pattern.matcher(text);
        if (!matcher.find()) {
            return text;
        }
        StringBuilder output = new StringBuilder(text.length());
        do {
            matcher.appendReplacement(output, Matcher.quoteReplacement(alias(matcher)));
        } while (matcher.find());
        return matcher.appendTail(output).toString();
    }

    FormattedCharSequence apply(FormattedCharSequence text, NameProtectValue value) {
        if (!hasAliases(value) || text == FormattedCharSequence.EMPTY) {
            return text;
        }
        StringBuilder plain = new StringBuilder();
        List<StyledRange> styles = new ArrayList<>();
        text.accept((index, style, codePoint) -> {
            if (styles.isEmpty() || !styles.getLast().style().equals(style)) {
                styles.add(new StyledRange(plain.length(), style));
            }
            plain.appendCodePoint(codePoint);
            return true;
        });
        Matcher matcher = pattern.matcher(plain);
        if (!matcher.find()) {
            return text;
        }
        List<FormattedCharSequence> result = new ArrayList<>();
        int previousEnd = 0;
        int styleIndex = 0;
        do {
            styleIndex = append(plain, styles, result, styleIndex, previousEnd, matcher.start());
            result.add(FormattedCharSequence.forward(alias(matcher), styles.get(styleIndex).style()));
            previousEnd = matcher.end();
        } while (matcher.find());
        append(plain, styles, result, styleIndex, previousEnd, plain.length());
        return FormattedCharSequence.composite(result);
    }

    /** Copies each untouched span with its original style and returns the style index at the end. */
    private static int append(StringBuilder plain, List<StyledRange> styles, List<FormattedCharSequence> result,
                              int styleIndex, int start, int end) {
        while (styleIndex + 1 < styles.size() && styles.get(styleIndex + 1).start() <= end) {
            int next = styles.get(styleIndex + 1).start();
            if (next > start) {
                result.add(FormattedCharSequence.forward(plain.substring(start, next), styles.get(styleIndex).style()));
                start = next;
            }
            styleIndex++;
        }
        if (start < end) {
            result.add(FormattedCharSequence.forward(plain.substring(start, end), styles.get(styleIndex).style()));
        }
        return styleIndex;
    }

    private String alias(Matcher matcher) {
        return aliases.get(matcher.group().toLowerCase(Locale.ROOT));
    }

    private boolean hasAliases(NameProtectValue value) {
        if (value != compiledFor) {
            compile(value);
        }
        return pattern != null;
    }

    private record StyledRange(int start, Style style) {
    }

    private void compile(NameProtectValue value) {
        compiledFor = value;
        if (value == null || value.ownName().isEmpty() && value.friends().isEmpty()) {
            aliases = Map.of();
            pattern = null;
            return;
        }
        Map<String, String> names = new HashMap<>();
        for (String friend : value.friends()) {
            if (!friend.isEmpty()) {
                names.put(friend.toLowerCase(Locale.ROOT), value.friendAlias());
            }
        }
        if (!value.ownName().isEmpty()) {
            names.put(value.ownName().toLowerCase(Locale.ROOT), value.replacement());
        }
        aliases = names;
        String alternatives = names.keySet().stream()
            .sorted(Comparator.comparingInt(String::length).reversed())
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));
        pattern = names.isEmpty() ? null
            : Pattern.compile("(?:(?<![\\p{L}\\p{N}_])|(?<=§[0-9a-fklmnor]))(?:" + alternatives + ")(?![\\p{L}\\p{N}_])",
                Pattern.CASE_INSENSITIVE);
    }
}
