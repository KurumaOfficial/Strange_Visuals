package dev.kuruma.features.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The emoji the chat can show: for each one the code of its picture files, the names that can be typed
 * between colons and the private-use character it has in the emoji fonts. Read from
 * {@code assets/kuruma/emoji/catalog.txt}, in palette order. Immutable.
 */
public final class EmojiCatalog {

    /** The first private-use character; entry {@code i} is {@code FIRST_GLYPH + i} in every emoji font. */
    public static final int FIRST_GLYPH = 0xE000;
    /** The sizes of the pictures, in pixels; the font {@code emoji_<size>} holds the ones of that size. */
    public static final int[] SIZES = {12, 14, 19};
    /** The longest name that can be typed between colons. */
    public static final int MAX_NAME = 32;

    private static final String RESOURCE = "/assets/kuruma/emoji/catalog.txt";

    /**
     * One emoji.
     *
     * @param index place in the catalogue; the font character is {@code FIRST_GLYPH + index}
     * @param code the file name of the picture without its extension, code points in hex joined by dashes
     * @param names typed names; the first is the one the palette inserts
     * @param text the emoji as text, the code points of {@code code}
     */
    public record Entry(int index, String code, List<String> names, String text) {

        public String name() {
            return names.get(0);
        }

        /** The code as typed in the chat: the name between colons. */
        public String typed() {
            return ":" + name() + ":";
        }

        /** The character the emoji fonts give this emoji. */
        public char glyph() {
            return (char) (FIRST_GLYPH + index);
        }
    }

    private static EmojiCatalog shared;

    private final List<Entry> entries;
    private final Map<String, Entry> byName = new HashMap<>();
    private final Map<Integer, List<Entry>> byFirst = new HashMap<>();

    private EmojiCatalog(List<Entry> entries) {
        this.entries = List.copyOf(entries);
        for (Entry entry : entries) {
            for (String name : entry.names()) {
                if (byName.putIfAbsent(name, entry) != null) {
                    throw new IllegalArgumentException("Emoji name used twice: " + name);
                }
            }
            byFirst.computeIfAbsent(entry.text().codePointAt(0), key -> new ArrayList<>()).add(entry);
        }
        // Longest first, so that a picture with a skin tone is taken before the bare one.
        byFirst.values().forEach(list -> list.sort((a, b) -> b.text().length() - a.text().length()));
    }

    /** The catalogue of the mod's resources, read once. */
    public static synchronized EmojiCatalog shared() {
        if (shared == null) {
            try (InputStream in = EmojiCatalog.class.getResourceAsStream(RESOURCE)) {
                if (in == null) {
                    throw new IllegalStateException("Missing " + RESOURCE);
                }
                shared = parse(new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)).lines().toList());
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return shared;
    }

    /**
     * Reads catalogue lines: {@code <code> <name>[,<name>...]}; blank lines and lines starting with
     * {@code #} are skipped.
     *
     * @throws IllegalArgumentException for a malformed line, a bad name or a name used twice
     */
    public static EmojiCatalog parse(List<String> lines) {
        List<Entry> entries = new ArrayList<>();
        for (String raw : lines) {
            String line = raw.strip();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] fields = line.split("\\s+");
            if (fields.length != 2) {
                throw new IllegalArgumentException("Bad catalogue line: " + line);
            }
            List<String> names = List.of(fields[1].split(","));
            for (String name : names) {
                if (!validName(name)) {
                    throw new IllegalArgumentException("Bad emoji name: " + name);
                }
            }
            entries.add(new Entry(entries.size(), fields[0], names, textOf(fields[0])));
        }
        return new EmojiCatalog(entries);
    }

    private static String textOf(String code) {
        StringBuilder text = new StringBuilder();
        for (String part : code.split("-")) {
            text.appendCodePoint(Integer.parseInt(part, 16));
        }
        return text.toString();
    }

    /** Whether {@code name} can be typed between colons: 1 to {@link #MAX_NAME} of a-z, 0-9, {@code _ + -}. */
    public static boolean validName(String name) {
        if (name.isEmpty() || name.length() > MAX_NAME) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            if (!nameChar(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /** Whether {@code c} may be in a typed name; capitals are read as lower case. */
    static boolean nameChar(char c) {
        return c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_' || c == '+' || c == '-';
    }

    public List<Entry> entries() {
        return entries;
    }

    public int size() {
        return entries.size();
    }

    /** The emoji with this typed name (any case), or {@code null}. */
    public Entry byName(String name) {
        return byName.get(name.toLowerCase(Locale.ROOT));
    }

    /** The emoji with this file code, or {@code null}. */
    public Entry byCode(String code) {
        for (Entry entry : entries) {
            if (entry.code().equals(code)) {
                return entry;
            }
        }
        return null;
    }

    /** The emoji whose character is {@code glyph}, or {@code null}. */
    public Entry byGlyph(int glyph) {
        int index = glyph - FIRST_GLYPH;
        return index >= 0 && index < entries.size() ? entries.get(index) : null;
    }

    /** The emoji that start with this code point, longest first. */
    List<Entry> startingWith(int codePoint) {
        return byFirst.getOrDefault(codePoint, List.of());
    }
}
