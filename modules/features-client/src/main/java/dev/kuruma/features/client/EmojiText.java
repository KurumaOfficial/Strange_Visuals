package dev.kuruma.features.client;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds emoji in a text: a typed code, the name between colons ({@code :joy:}), and, when asked, the
 * emoji itself as the characters players send. Pure text; {@link EmojiFeature} turns the finds into
 * pictures.
 *
 * <p>A code counts when its opening colon does not follow a letter or digit (so {@code 12:30:45} is
 * not one), its name is in the catalogue and its closing colon is there. Names are read in any case.
 * The emoji as characters is read without a variation selector (U+FE0F) after it.
 */
public final class EmojiText {

    private static final int VARIATION_SELECTOR = 0xFE0F;

    /** A stretch of the text: plain text, or an emoji and the text it was written as. */
    public record Part(String text, EmojiCatalog.Entry emoji) {

        public boolean isEmoji() {
            return emoji != null;
        }
    }

    private EmojiText() {
    }

    /** Whether {@code text} holds at least one emoji. */
    public static boolean contains(String text, EmojiCatalog catalog, boolean characters) {
        for (Part part : split(text, catalog, characters)) {
            if (part.isEmoji()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Cuts {@code text} into plain stretches and emoji, in order, without losing a character: the texts of
     * the parts joined are {@code text}.
     *
     * @param characters whether the emoji as characters count as well as the codes between colons
     */
    public static List<Part> split(String text, EmojiCatalog catalog, boolean characters) {
        List<Part> parts = new ArrayList<>();
        int plainFrom = 0;
        int i = 0;
        int length = text.length();
        while (i < length) {
            int end = -1;
            EmojiCatalog.Entry found = null;
            char c = text.charAt(i);
            if (c == ':' && (i == 0 || !Character.isLetterOrDigit(text.codePointBefore(i)))) {
                int j = i + 1;
                while (j < length && j - i - 1 <= EmojiCatalog.MAX_NAME && EmojiCatalog.nameChar(text.charAt(j))) {
                    j++;
                }
                if (j < length && j > i + 1 && text.charAt(j) == ':') {
                    found = catalog.byName(text.substring(i + 1, j));
                    end = j + 1;
                }
            } else if (characters && c >= 0x80) {
                int first = text.codePointAt(i);
                for (EmojiCatalog.Entry entry : catalog.startingWith(first)) {
                    if (text.startsWith(entry.text(), i)) {
                        found = entry;
                        end = i + entry.text().length();
                        if (end < length && text.codePointAt(end) == VARIATION_SELECTOR) {
                            end += 1;
                        }
                        break;
                    }
                }
            }
            if (found == null) {
                i += Character.charCount(text.codePointAt(i));
                continue;
            }
            if (plainFrom < i) {
                parts.add(new Part(text.substring(plainFrom, i), null));
            }
            parts.add(new Part(text.substring(i, end), found));
            i = end;
            plainFrom = end;
        }
        if (plainFrom < length) {
            parts.add(new Part(text.substring(plainFrom), null));
        }
        return parts;
    }
}
