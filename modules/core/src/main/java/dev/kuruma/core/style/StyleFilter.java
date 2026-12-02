package dev.kuruma.core.style;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Which styles of one surface this build offers (ADR-0366). An unrestricted filter allows every
 * style. A restricted one holds the ids the build was asked for, in the order they were asked: a
 * style is allowed when its id is one of them or a layout of one ({@code style2} covers
 * {@code style2} and {@code style2_new}, while {@code style2_new} covers only itself). The first of
 * the list that is installed is the default.
 */
public final class StyleFilter {

    /** The id a build may name: the shape of a style id. */
    static final Pattern TOKEN = Pattern.compile("[a-z][a-z0-9_]*");

    private static final StyleFilter ALL = new StyleFilter(null);
    private static final StyleFilter NONE = new StyleFilter(List.of());

    private final List<String> tokens;

    private StyleFilter(List<String> tokens) {
        this.tokens = tokens;
    }

    /** Every style. */
    public static StyleFilter all() {
        return ALL;
    }

    /** No style at all: what a surface offers when its build record cannot be trusted. */
    public static StyleFilter none() {
        return NONE;
    }

    /**
     * Only the styles of {@code tokens}.
     *
     * @throws IllegalArgumentException for an empty list or an id that is not shaped like a style id
     */
    public static StyleFilter only(List<String> tokens) {
        Objects.requireNonNull(tokens, "tokens");
        if (tokens.isEmpty()) {
            throw new IllegalArgumentException("A restricted style list names at least one style");
        }
        for (String token : tokens) {
            if (token == null || !TOKEN.matcher(token).matches()) {
                throw new IllegalArgumentException("'" + token + "' is not a style id");
            }
        }
        return new StyleFilter(List.copyOf(tokens));
    }

    public boolean restricted() {
        return tokens != null;
    }

    /** The ids the build allows, in order of preference; empty when unrestricted. */
    public List<String> tokens() {
        return tokens == null ? List.of() : tokens;
    }

    public boolean allows(String id) {
        return rank(id) != Integer.MAX_VALUE;
    }

    /**
     * Whether a design that paints in the palette of style {@code styleId} is on offer: the style itself, or a layout
     * of it, is allowed. {@code style2_new} offers the palette of style 2, though it does not offer the layout
     * {@code style2} (ADR-0378).
     */
    public boolean allowsPalette(String styleId) {
        if (tokens == null) {
            return true;
        }
        if (allows(styleId)) {
            return true;
        }
        for (String token : tokens) {
            if (token.startsWith(styleId + "_")) {
                return true;
            }
        }
        return false;
    }

    /**
     * Where {@code id} stands in the list of preference: the index of the first id of the list that covers it;
     * 0 for every style when unrestricted; {@link Integer#MAX_VALUE} when the build does not allow it.
     */
    public int rank(String id) {
        if (tokens == null) {
            return 0;
        }
        for (int index = 0; index < tokens.size(); index++) {
            String token = tokens.get(index);
            if (id.equals(token) || id.startsWith(token + "_")) {
                return index;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public String toString() {
        return tokens == null ? "*" : String.join(",", tokens);
    }
}
