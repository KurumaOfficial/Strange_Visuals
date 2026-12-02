package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** A chat message with codes becomes the same message with pictures. */
final class EmojiRewriteTest {

    private static final EmojiCatalog CATALOG = EmojiCatalog.shared();

    @BeforeAll
    static void boot() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private record Piece(String text, Style style) {
    }

    private static List<Piece> pieces(Component message) {
        List<Piece> out = new ArrayList<>();
        message.visit((style, text) -> {
            out.add(new Piece(text, style));
            return java.util.Optional.empty();
        }, Style.EMPTY);
        return out;
    }

    @Test
    void aMessageWithoutEmojiIsReturnedAsItIs() {
        Component message = Component.literal("<a> hello 12:30:45").withStyle(ChatFormatting.RED);
        assertSame(message, EmojiFeature.rewrite(message, CATALOG, true, 19));
    }

    @Test
    void aCodeBecomesOneGlyphOfTheEmojiFontOfTheSize() {
        Component message = Component.literal("hi :joy:!");
        Component shown = EmojiFeature.rewrite(message, CATALOG, false, 19);
        List<Piece> pieces = pieces(shown);
        assertEquals(List.of("hi ", String.valueOf(CATALOG.byName("joy").glyph()), "!"), pieces.stream().map(Piece::text).toList());
        FontDescription font = pieces.get(1).style().getFont();
        assertEquals("kuruma:emoji_19", ((FontDescription.Resource) font).id().toString());
        assertEquals(FontDescription.DEFAULT, pieces.get(0).style().getFont());
        assertEquals(FontDescription.DEFAULT, pieces.get(2).style().getFont());
        // The message itself, which the chat keeps and copies, is not touched.
        assertEquals("hi :joy:!", message.getString());
    }

    @Test
    void theStyleAroundACodeStaysOnTheTextAndTheGlyphIsPlain() {
        Component message = Component.literal("go :fire: now").setStyle(Style.EMPTY.withColor(ChatFormatting.RED).withBold(true)
            .withClickEvent(new ClickEvent.OpenUrl(java.net.URI.create("https://example.invalid/"))));
        List<Piece> pieces = pieces(EmojiFeature.rewrite(message, CATALOG, false, 12));
        assertEquals(3, pieces.size());
        for (Piece text : new Piece[] {pieces.get(0), pieces.get(2)}) {
            assertEquals(ChatFormatting.RED.getColor(), text.style().getColor().getValue());
            assertTrue(text.style().isBold());
            assertNotNull(text.style().getClickEvent());
        }
        Style glyph = pieces.get(1).style();
        assertFalse(glyph.isBold());
        assertEquals(0xFFFFFF, glyph.getColor().getValue());
        assertEquals(Style.NO_SHADOW, glyph.getShadowColor());
        assertEquals("kuruma:emoji_12", ((FontDescription.Resource) glyph.getFont()).id().toString());
        assertNotNull(glyph.getClickEvent());
    }

    @Test
    void codesInSeveralPartsOfAMessageAreAllReplaced() {
        Component message = Component.literal("<a> ").append(Component.literal(":tada:").withStyle(ChatFormatting.GOLD))
            .append(Component.literal(" and ")).append(Component.literal(":heart:"));
        String shown = EmojiFeature.rewrite(message, CATALOG, false, 14).getString();
        assertEquals("<a> " + CATALOG.byName("tada").glyph() + " and " + CATALOG.byName("heart").glyph(), shown);
    }

    @Test
    void sentCharactersAreReplacedOnlyWhenAsked() {
        Component message = Component.literal("a 🔥 b");
        assertEquals("a " + CATALOG.byName("fire").glyph() + " b", EmojiFeature.rewrite(message, CATALOG, true, 19).getString());
        assertSame(message, EmojiFeature.rewrite(message, CATALOG, false, 19));
    }
}
