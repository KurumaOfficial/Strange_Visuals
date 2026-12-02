package dev.kuruma.features.client;

import java.util.Locale;

/**
 * The hint that lists emoji names while a code is being typed: with {@code :jo} before the cursor it lists the names that
 * start with {@code jo} (then those that only contain it). Pure text and state, no game classes.
 *
 * <p>The search runs in {@link #update}, which the chat screen calls when the text or the cursor changes, never in the frame:
 * the frame only reads {@link #visible}, {@link #count}, {@link #entry}, {@link #label} and {@link #selected}, and those
 * return what {@code update} stored (the arrays and the label strings are made then, once per change). Nothing here is
 * allocated while the text stays as it is.
 *
 * <p>A code is being typed when the colon before the cursor does not follow a letter or digit (so {@code 12:30} is not
 * one) and at least one name character follows it up to the cursor. The hint is off for a line that starts with a slash
 * (the game suggests command arguments there), when the cursor is inside a name, and after {@link #dismiss} until the
 * text changes.
 */
final class EmojiSuggestions {

    /** The most names the hint lists. */
    static final int MAX = 8;

    private final EmojiCatalog catalog;
    private final EmojiCatalog.Entry[] entries = new EmojiCatalog.Entry[MAX];
    private final String[] labels = new String[MAX];
    private int count;
    private int selected;
    private int start;
    private int end;
    private String lastText = "";
    private int lastCursor = -1;
    private String query = "";
    private boolean dismissed;
    private int version;

    EmojiSuggestions(EmojiCatalog catalog) {
        this.catalog = catalog;
    }

    /**
     * Looks at the text and the cursor and, if they differ from last time, searches again. Equal text and cursor cost a
     * comparison and nothing else.
     */
    void update(String text, int cursor) {
        if (cursor == lastCursor && text.equals(lastText)) {
            return;
        }
        if (!text.equals(lastText)) {
            dismissed = false;
        }
        lastText = text;
        lastCursor = cursor;
        search(text, cursor);
        version++;
    }

    /** Forgets the text, so the next {@link #update} searches and the hint is off until then. */
    void clear() {
        lastText = "";
        lastCursor = -1;
        query = "";
        count = 0;
        selected = 0;
        dismissed = false;
        version++;
    }

    private void search(String text, int cursor) {
        String before = query;
        count = 0;
        query = "";
        if (dismissed || cursor < 2 || cursor > text.length() || text.charAt(0) == '/') {
            finish(before);
            return;
        }
        if (cursor < text.length() && EmojiCatalog.nameChar(text.charAt(cursor))) {
            finish(before);
            return;
        }
        int from = cursor;
        while (from > 0 && cursor - from <= EmojiCatalog.MAX_NAME && EmojiCatalog.nameChar(text.charAt(from - 1))) {
            from--;
        }
        if (from == cursor || from == 0 || text.charAt(from - 1) != ':') {
            finish(before);
            return;
        }
        int colon = from - 1;
        if (colon > 0 && Character.isLetterOrDigit(text.codePointBefore(colon))) {
            finish(before);
            return;
        }
        start = colon;
        end = cursor < text.length() && text.charAt(cursor) == ':' ? cursor + 1 : cursor;
        query = text.substring(from, cursor).toLowerCase(Locale.ROOT);
        collect(query);
        finish(before);
    }

    /** Keeps the selection when the same query still lists something; starts at the top for a new one. */
    private void finish(String before) {
        if (count == 0 || !query.equals(before) || selected >= count) {
            selected = 0;
        }
    }

    /** Names that start with the query first, then names that contain it; palette order within each; one line per emoji. */
    private void collect(String wanted) {
        for (int pass = 0; pass < 2 && count < MAX; pass++) {
            for (EmojiCatalog.Entry entry : catalog.entries()) {
                if (count == MAX) {
                    break;
                }
                if (listed(entry)) {
                    continue;
                }
                for (String name : entry.names()) {
                    boolean hit = pass == 0 ? name.startsWith(wanted) : name.contains(wanted);
                    if (hit) {
                        entries[count] = entry;
                        labels[count] = ":" + name + ":";
                        count++;
                        break;
                    }
                }
            }
        }
    }

    private boolean listed(EmojiCatalog.Entry entry) {
        for (int i = 0; i < count; i++) {
            if (entries[i] == entry) {
                return true;
            }
        }
        return false;
    }

    // --- what the frame reads -------------------------------------------------------------------------

    boolean visible() {
        return count > 0;
    }

    int count() {
        return count;
    }

    int selected() {
        return selected;
    }

    EmojiCatalog.Entry entry(int index) {
        return entries[index];
    }

    /** The listed name between colons, as it is inserted. */
    String label(int index) {
        return labels[index];
    }

    /** Where the code being typed starts in the text (its colon). */
    int start() {
        return start;
    }

    /** Where the text the pick replaces ends: the cursor, or after a closing colon that is already there. */
    int end() {
        return end;
    }

    /** Changes with every search; the frame uses it to know when to measure the labels again. */
    int version() {
        return version;
    }

    // --- picking ---------------------------------------------------------------------------------------

    /** Moves the selection by {@code step} lines, round the ends. */
    void move(int step) {
        if (count > 0) {
            selected = ((selected + step) % count + count) % count;
        }
    }

    void select(int index) {
        if (index >= 0 && index < count) {
            selected = index;
        }
    }

    /** Hides the hint until the text changes. */
    void dismiss() {
        dismissed = true;
        count = 0;
        selected = 0;
        version++;
    }
}
