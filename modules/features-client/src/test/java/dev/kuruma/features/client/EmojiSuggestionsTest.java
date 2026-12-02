package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.management.ThreadMXBean;
import java.lang.management.ManagementFactory;
import org.junit.jupiter.api.Test;

/** The hint that lists emoji names while a code is typed: when it shows, what it lists, how it moves, what it costs. */
final class EmojiSuggestionsTest {

    private final EmojiCatalog catalog = EmojiCatalog.shared();

    private EmojiSuggestions hintFor(String text) {
        EmojiSuggestions hint = new EmojiSuggestions(catalog);
        hint.update(text, text.length());
        return hint;
    }

    @Test
    void showsOnlyAfterAColonAndOneCharacter() {
        assertFalse(hintFor("hello").visible());
        assertFalse(hintFor("hello :").visible());
        assertFalse(hintFor(":").visible());
        assertTrue(hintFor(":j").visible());
        assertTrue(hintFor("hello :jo").visible());
        assertEquals(6, hintFor("hello :jo").start());
        assertEquals(9, hintFor("hello :jo").end());
    }

    @Test
    void aColonAfterALetterOrDigitIsNotACode() {
        assertFalse(hintFor("12:30").visible());
        assertFalse(hintFor("a:jo").visible());
        assertTrue(hintFor("(:jo").visible());
    }

    @Test
    void aLineThatStartsWithASlashIsLeftToTheGame() {
        assertFalse(hintFor("/msg :jo").visible());
    }

    @Test
    void aFinishedCodeShowsNothing() {
        assertFalse(hintFor(":joy:").visible());
        assertFalse(hintFor(":joy: and ").visible());
    }

    @Test
    void namesThatStartWithTheQueryComeBeforeNamesThatContainIt() {
        EmojiSuggestions hint = hintFor(":hea");
        assertTrue(hint.count() >= 1 && hint.count() <= EmojiSuggestions.MAX);
        boolean containing = false;
        for (int i = 0; i < hint.count(); i++) {
            String name = hint.label(i).substring(1, hint.label(i).length() - 1);
            boolean prefix = name.startsWith("hea");
            assertTrue(name.contains("hea"), name);
            if (!prefix) {
                containing = true;
            }
            assertFalse(containing && prefix, "a prefix match after a containing one: " + name);
        }
    }

    @Test
    void anAliasIsListedByTheNameThatMatched() {
        EmojiCatalog.Entry withAlias = null;
        for (EmojiCatalog.Entry entry : catalog.entries()) {
            if (entry.names().size() > 1) {
                withAlias = entry;
                break;
            }
        }
        String alias = withAlias.names().get(1);
        EmojiSuggestions hint = hintFor(":" + alias);
        boolean found = false;
        for (int i = 0; i < hint.count(); i++) {
            if (hint.entry(i) == withAlias) {
                assertEquals(":" + alias + ":", hint.label(i));
                found = true;
            }
        }
        assertTrue(found);
    }

    @Test
    void anEmojiIsListedOnce() {
        EmojiSuggestions hint = hintFor(":a");
        for (int i = 0; i < hint.count(); i++) {
            for (int j = i + 1; j < hint.count(); j++) {
                assertTrue(hint.entry(i) != hint.entry(j));
            }
        }
        assertEquals(EmojiSuggestions.MAX, hint.count());
    }

    @Test
    void theQueryIsReadInAnyCase() {
        assertEquals(hintFor(":joy").count(), hintFor(":JOY").count());
        assertTrue(hintFor(":JOY").visible());
    }

    @Test
    void anUnknownQueryListsNothing() {
        assertFalse(hintFor(":zzzzqq").visible());
    }

    @Test
    void theCursorInsideANameShowsNothing() {
        EmojiSuggestions hint = new EmojiSuggestions(catalog);
        hint.update(":joy", 3);
        assertFalse(hint.visible());
        hint.update(":joy", 4);
        assertTrue(hint.visible());
    }

    @Test
    void aClosingColonRightAfterTheCursorIsTakenWithTheCode() {
        EmojiSuggestions hint = new EmojiSuggestions(catalog);
        hint.update(":jo:", 3);
        assertTrue(hint.visible());
        assertEquals(0, hint.start());
        assertEquals(4, hint.end());
    }

    @Test
    void theSelectionMovesRoundTheEndsAndStaysWhileTheQueryDoes() {
        EmojiSuggestions hint = hintFor(":a");
        int count = hint.count();
        assertEquals(0, hint.selected());
        hint.move(-1);
        assertEquals(count - 1, hint.selected());
        hint.move(1);
        assertEquals(0, hint.selected());
        hint.move(2);
        assertEquals(2, hint.selected());
        // Cursor moves with the same text and query: the choice stays.
        hint.update(":a", 2);
        assertEquals(2, hint.selected());
        // A longer query starts at the top again.
        hint.update(":ar", 3);
        assertEquals(0, hint.selected());
    }

    @Test
    void escapeHidesTheHintUntilTheTextChanges() {
        EmojiSuggestions hint = hintFor(":jo");
        assertTrue(hint.visible());
        hint.dismiss();
        assertFalse(hint.visible());
        hint.update(":jo", 2);
        assertFalse(hint.visible());
        hint.update(":joy", 4);
        assertTrue(hint.visible());
    }

    @Test
    void clearForgetsEverything() {
        EmojiSuggestions hint = hintFor(":jo");
        hint.clear();
        assertFalse(hint.visible());
        hint.update(":jo", 3);
        assertTrue(hint.visible());
    }

    @Test
    void theSearchRunsOnlyWhenTheTextOrCursorChanged() {
        EmojiSuggestions hint = hintFor(":jo");
        int version = hint.version();
        hint.update(":jo", 3);
        assertEquals(version, hint.version());
        hint.update(":jo ", 4);
        assertTrue(hint.version() > version);
    }

    @Test
    void selectIgnoresPlacesOutsideTheList() {
        EmojiSuggestions hint = hintFor(":jo");
        hint.select(99);
        assertEquals(0, hint.selected());
        hint.select(-1);
        assertEquals(0, hint.selected());
    }

    @Test
    void noGameTextMeansNoCostPerFrame() {
        ThreadMXBean threads = (ThreadMXBean) ManagementFactory.getThreadMXBean();
        long id = Thread.currentThread().threadId();
        EmojiSuggestions hint = hintFor(":ha");
        String text = ":ha";
        // What a frame does: the unchanged text is compared, the lines are read.
        long sum = 0;
        for (int warm = 0; warm < 20000; warm++) {
            sum += frame(hint, text);
        }
        long before = threads.getThreadAllocatedBytes(id);
        for (int i = 0; i < 100000; i++) {
            sum += frame(hint, text);
        }
        long used = threads.getThreadAllocatedBytes(id) - before;
        assertTrue(sum != 0);
        assertTrue(used <= 1024, "a frame allocated " + used + " bytes in 100000 frames");
        assertSame(hint.label(0), hint.label(0));
    }

    private static int frame(EmojiSuggestions hint, String text) {
        hint.update(text, text.length());
        int acc = 0;
        if (hint.visible()) {
            for (int i = 0; i < hint.count(); i++) {
                acc += hint.label(i).length() + hint.entry(i).index() + (i == hint.selected() ? 1 : 0);
            }
        }
        return acc;
    }
}
