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

    // P-14: most lines hold no protected name, so the scan reuses one buffer, one style list, one matcher and one
    // sink - on the thread that first used the filter (the render thread); any other thread gets fresh ones.
    private Thread owner;
    private final StringBuilder plainScratch = new StringBuilder();
    private final List<StyledRange> stylesScratch = new ArrayList<>();
    private Matcher matcherScratch;
    private StringBuilder sinkPlain;
    private List<StyledRange> sinkStyles;
    private final net.minecraft.util.FormattedCharSink sink = (index, style, codePoint) -> {
        if (sinkStyles.isEmpty() || !sinkStyles.getLast().style().equals(style)) {
            sinkStyles.add(new StyledRange(sinkPlain.length(), style));
        }
        sinkPlain.appendCodePoint(codePoint);
        return true;
    };

    private boolean owned() {
        Thread current = Thread.currentThread();
        if (owner == null) {
            owner = current;
        }
        return owner == current;
    }

    /** A matcher over {@code text}: the kept one, reset, on the owning thread. */
    private Matcher matcher(CharSequence text, boolean owned) {
        if (!owned) {
            return pattern.matcher(text);
        }
        if (matcherScratch == null || matcherScratch.pattern() != pattern) {
            matcherScratch = pattern.matcher(text);
            return matcherScratch;
        }
        return matcherScratch.reset(text);
    }

    CharSequence apply(CharSequence text, NameProtectValue value) {
        if (text.isEmpty() || !hasAliases(value)) {
            return text;
        }
        Matcher matcher = matcher(text, owned());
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
        boolean owned = owned();
        StringBuilder plain = owned ? plainScratch : new StringBuilder();
        List<StyledRange> styles = owned ? stylesScratch : new ArrayList<>();
        plain.setLength(0);
        styles.clear();
        if (owned) {
            sinkPlain = plain;
            sinkStyles = styles;
            try {
                text.accept(sink);
            } finally {
                sinkPlain = null;
                sinkStyles = null;
            }
        } else {
            text.accept((index, style, codePoint) -> {
                if (styles.isEmpty() || !styles.getLast().style().equals(style)) {
                    styles.add(new StyledRange(plain.length(), style));
                }
                plain.appendCodePoint(codePoint);
                return true;
            });
        }
        Matcher matcher = matcher(plain, owned);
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
