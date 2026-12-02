package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Which stretches of a chat text are emoji. */
final class EmojiTextTest {

    private static final EmojiCatalog CATALOG = EmojiCatalog.shared();

    private static String joined(List<EmojiText.Part> parts) {
        StringBuilder all = new StringBuilder();
        parts.forEach(part -> all.append(part.text()));
        return all.toString();
    }

    private static List<String> emoji(String text, boolean characters) {
        return EmojiText.split(text, CATALOG, characters).stream().filter(EmojiText.Part::isEmoji)
            .map(part -> part.emoji().name()).toList();
    }

    @Test
    void aCodeBetweenColonsIsFoundWhereverItStands() {
        assertEquals(List.of("joy"), emoji(":joy:", false));
        assertEquals(List.of("joy", "fire"), emoji("hi :joy: and :fire:!", false));
        assertEquals(List.of("joy", "joy"), emoji(":joy::joy:", false));
    }

    @Test
    void codesAreReadInAnyCaseAndByAlias() {
        assertEquals(List.of("joy"), emoji(":JoY:", false));
        assertEquals(List.of("joy"), emoji(":lol:", false));
        assertEquals(List.of("thumbsup", "thumbsdown"), emoji(":+1: :-1:", false));
        assertEquals(List.of("100"), emoji("score :100:", false));
    }

    @Test
    void whatIsNotACodeStaysText() {
        assertEquals(List.of(), emoji("12:30:45", false));
        assertEquals(List.of(), emoji("a:100:b", false));
        assertEquals(List.of(), emoji(":nosuchname:", false));
        assertEquals(List.of(), emoji("::", false));
        assertEquals(List.of(), emoji(":joy", false));
        assertEquals(List.of(), emoji(": joy :", false));
        assertEquals(List.of(), emoji(":" + "a".repeat(40) + ":", false));
        assertEquals(List.of(), emoji(":x:joy:", false));
    }

    @Test
    void anUnknownNameBeforeAKnownOneDoesNotHideIt() {
        assertEquals(List.of("fire"), emoji(":nope: :fire:", false));
        assertEquals(List.of("fire"), emoji(":nope::fire:", false));
    }

    @Test
    void partsKeepEveryCharacterInOrder() {
        for (String text : List.of("", "plain", ":joy:", "a :joy: b :fire: c", "x:y:z", "😂 and ❤️", ":joy")) {
            assertEquals(text, joined(EmojiText.split(text, CATALOG, true)));
            assertEquals(text, joined(EmojiText.split(text, CATALOG, false)));
        }
    }

    @Test
    void theEmojiCharactersAreFoundOnlyWhenAsked() {
        assertEquals(List.of("joy"), emoji("😂", true));
        assertEquals(List.of(), emoji("😂", false));
        assertTrue(EmojiText.contains("go 🔥", CATALOG, true));
        assertFalse(EmojiText.contains("go 🔥", CATALOG, false));
    }

    @Test
    void aVariationSelectorAfterTheCharacterIsPartOfIt() {
        List<EmojiText.Part> parts = EmojiText.split("❤️!", CATALOG, true);
        assertEquals(2, parts.size());
        assertEquals("heart", parts.get(0).emoji().name());
        assertEquals("❤️", parts.get(0).text());
        assertEquals("heart", EmojiText.split("❤", CATALOG, true).get(0).emoji().name());
    }

    @Test
    void aSkinToneSequenceIsTakenWholeAndABareOneIsNotGuessed() {
        // The reference has the light-skin pictures only.
        assertEquals(List.of("thumbsup"), emoji("👍🏻", true));
        assertEquals(List.of(), emoji("👍", true));
    }

    @Test
    void sizeFollowsTheLineOnScreen() {
        assertEquals(12, EmojiFeature.sizeFor(1, 1));
        assertEquals(19, EmojiFeature.sizeFor(2, 1));
        assertEquals(19, EmojiFeature.sizeFor(3, 1));
        assertEquals(19, EmojiFeature.sizeFor(6, 1));
        assertEquals(12, EmojiFeature.sizeFor(1, 0.5));
        assertEquals(14, EmojiFeature.sizeFor(1.5, 1));
    }
}
